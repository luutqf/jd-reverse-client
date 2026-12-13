package com.jd.stat.common.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * ELF 64 位文件头（原混淆类 {@code com.jd.stat.common.relinker.elf.h}，42 行）。
 *
 * <p>从 ELF 文件偏移读取 64 位头：
 * <pre>
 * 16  → programHeaderCount
 * 32  → programHeaderOffset
 * 40  → sectionHeaderOffset
 * 54  → programHeaderSize
 * 56  → sectionHeaderCount
 * </pre>
 *
 * <p>节头/程序头/动态段分别用 {@link ElfSectionHeader64}（b）、k、m 解析。
 */
public class Elf64Header extends ElfHeader {

    private final ElfParser parser;

    public Elf64Header(boolean bigEndian, ElfParser parser) throws IOException {
        this.bigEndian = bigEndian;
        this.parser = parser;
        ByteBuffer buffer = ByteBuffer.allocate(8);
        buffer.order(bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.programHeaderCount = parser.readUnsignedShort(buffer, 16L);
        this.programHeaderOffset = parser.readLong(buffer, 32L);
        this.sectionHeaderOffset = parser.readLong(buffer, 40L);
        this.programHeaderSize = parser.readUnsignedShort(buffer, 54L);
        this.sectionHeaderCount = parser.readUnsignedShort(buffer, 56L);
    }

    @Override
    public ElfSectionHeader getAByInt2(long offset, int index) throws IOException {
        return new ElfSectionHeader64(this.parser, this,
                offset + ((long) index * 16));
    }

    @Override
    public ElfProgramHeader getAByInt2(int index) throws IOException {
        return new Elf64ProgramHeader(this.parser, this,
                this.programHeaderOffset + ((long) index * this.programHeaderSize));
    }

    @Override
    public ElfDynamic getAByInt2(int index) throws IOException {
        return new Elf64Dynamic(this.parser, this, index);
    }
}
