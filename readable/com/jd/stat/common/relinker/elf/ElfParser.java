package com.jd.stat.common.relinker.elf;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * ELF 文件解析器（原混淆类 {@code com.jd.stat.common.relinker.elf.ElfParser}，173 行，implements Closeable）。
 *
 * <p>ReLinker 的 **ELF 版本/ABI 校验**核心：
 * <ul>
 *   <li>构造：FileChannel 打开 .so 文件；</li>
 *   <li>{@link #parseELFHEADER()}：解析 ELF header（magic 0x464C457F、class 1=32 位/2=64 位、data 2=大端）→
 *       {@link Elf32Header}/{@link Elf64Header}；</li>
 *   <li>{@link #parseSOList()}：解析 .dynstr 字符串表（程序头类型 2=PT_DYNAMIC → 段 5=DT_STRTAB、1=DT_NEEDED）；</li>
 *   <li>底层读：parseELFHEADER(1B)/parseSOList(2B)/c(8B)/ElfHeader(字符串)/e(4B 无符号)。</li>
 * </ul>
 *
 * <p>使用场景：ReLinker 判断 APK 内 .so 与 dataDir 已解压版本的差异（决定是否重新解压）。
 *
 * <p>可读化说明：原字段 field24577/field24578、方法 a/b/c/ElfHeader/e 已语义化。
 */
public class ElfParser implements Closeable {

    /** ELF magic（原 field24577）。 */
    private final int elfMagic = MinElf.ELF_MAGIC;

    /** 文件通道（原 field24578）。 */
    private final FileChannel fileChannel;

    public ElfParser(File file) throws IOException {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.fileChannel = new FileInputStream(file).getChannel();
    }

    /** VMA → 文件偏移（原私有方法 parseELFHEADER(ElfHeader,long,long)）。 */
    private long mapVmaToOffset(ElfHeader header, long programHeaderCount, long vma)
            throws IOException {
        for (long i = 0; i < programHeaderCount; i++) {
            ElfProgramHeader program = header.a(i);
            if (program.segmentType == 1) {
                long start = program.virtualAddress;
                if (start <= vma && vma <= program.fileSize + start) {
                    return (vma - start) + program.fileOffset;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    /** 读 2 字节（原方法 b）。 */
    protected int readUnsignedShort(ByteBuffer buffer, long offset) throws IOException {
        read(buffer, offset, 2);
        return buffer.getShort() & 0xFFFF;
    }

    /** 读 8 字节（原方法 c）。 */
    protected long readLong(ByteBuffer buffer, long offset) throws IOException {
        read(buffer, offset, 8);
        return buffer.getLong();
    }

    @Override
    public void close() throws IOException {
        this.fileChannel.close();
    }

    /** 读 C 字符串（原方法 ElfHeader）。 */
    protected String readString(ByteBuffer buffer, long offset) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long current = offset;
            offset = current + 1;
            short value = readByte(buffer, current);
            if (value == 0) {
                return sb.toString();
            }
            sb.append((char) value);
        }
    }

    /** 读 4 字节无符号（原方法 e）。 */
    protected long readUnsignedInt(ByteBuffer buffer, long offset) throws IOException {
        read(buffer, offset, 4);
        return ((long) buffer.getInt()) & 0xFFFFFFFFL;
    }

    /** 解析 ELF header（原方法 a）。 */
    public ElfHeader parseELFHEADER() throws IOException {
        this.fileChannel.position(0L);
        ByteBuffer buffer = ByteBuffer.allocate(8);
        buffer.order(ByteOrder.LITTLE_ENDIAN);
        if (readUnsignedInt(buffer, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short elfClass = readByte(buffer, 4L);
        boolean bigEndian = readByte(buffer, 5L) == 2;
        if (elfClass == 1) {
            return new Elf32Header(bigEndian, this);
        }
        if (elfClass == 2) {
            return new Elf64Header(bigEndian, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    /** 解析依赖的 .so 列表（原方法 b，.dynstr）。 */
    public List<String> parseSOList() throws IOException {
        this.fileChannel.position(0L);
        ArrayList<String> result = new ArrayList<>();
        ElfHeader header = parseELFHEADER();
        ByteBuffer buffer = ByteBuffer.allocate(8);
        buffer.order(header.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long programHeaderCount = header.programHeaderCount;
        int index = 0;
        if (programHeaderCount == 65535) {
            programHeaderCount = header.a(0).programHeaderCount;
        }
        long dynamicOffset = 0;
        for (long i = 0; i < programHeaderCount; i++) {
            ElfProgramHeader program = header.a(i);
            if (program.segmentType == 2) {
                dynamicOffset = program.fileOffset;
                break;
            }
        }
        if (dynamicOffset == 0) {
            return Collections.unmodifiableList(result);
        }
        ArrayList<Long> neededOffsets = new ArrayList<>();
        long stringTableOffset = 0;
        int dynIndex = 0;
        while (true) {
            ElfSectionHeader section = header.a(dynamicOffset, dynIndex);
            long tag = section.offset;
            if (tag == 1) {
                neededOffsets.add(Long.valueOf(section.size));
            } else if (tag == 5) {
                stringTableOffset = section.size;
            }
            dynIndex++;
            if (section.offset == 0) {
                break;
            }
        }
        if (stringTableOffset == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long stringTableBase = mapVmaToOffset(header, programHeaderCount, stringTableOffset);
        Iterator<Long> it = neededOffsets.iterator();
        while (it.hasNext()) {
            result.add(readString(buffer, it.next().longValue() + stringTableBase));
        }
        return result;
    }

    /** 读 1 字节（原方法 parseELFHEADER(ByteBuffer,long)）。 */
    protected short readByte(ByteBuffer buffer, long offset) throws IOException {
        read(buffer, offset, 1);
        return (short) (buffer.get() & 0xFF);
    }

    /** 带重试的读（原方法 parseELFHEADER(ByteBuffer,long,int)）。 */
    protected void read(ByteBuffer buffer, long offset, int length) throws IOException {
        buffer.position(0);
        buffer.limit(length);
        long read = 0;
        while (read < length) {
            int count = this.fileChannel.read(buffer, offset + read);
            if (count == -1) {
                throw new EOFException();
            }
            read += count;
        }
        buffer.position(0);
    }
}
