package com.jd.stat.common.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * ELF 32 位文件头（原混淆类 {@code com.jd.stat.common.relinker.elf.g}，42 行）。
 *
 * <p>从 ELF 文件偏移读取 32 位头：
 * <pre>
 * 16  → programHeaderCount
 * 28  → programHeaderOffset
 * 32  → sectionHeaderOffset
 * 42  → programHeaderSize
 * 44  → sectionHeaderCount
 * </pre>
 *
 * <p>节头/程序头/动态段分别用 {@link ElfSectionHeader32}（a）、j、l 解析。
 */
public class Elf32Header extends ElfHeader {

    private final ElfParser parser;

    public Elf32Header(boolean bigEndian, ElfParser parser) throws IOException {
        this.bigEndian = bigEndian;
        this.parser = parser;
        ByteBuffer buffer = ByteBuffer.allocate(4);
        buffer.order(bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.programHeaderCount = parser.readUnsignedShort(buffer, 16L);
        this.programHeaderOffset = parser.readUnsignedInt(buffer, 28L);
        this.sectionHeaderOffset = parser.readUnsignedInt(buffer, 32L);
        this.programHeaderSize = parser.readUnsignedShort(buffer, 42L);
        this.sectionHeaderCount = parser.readUnsignedShort(buffer, 44L);
    }

    @Override
    public ElfSectionHeader getAByInt2(long offset, int index) throws IOException {
        return new ElfSectionHeader32(this.parser, this,
                offset + ((long) index * 8));
    }

    @Override
    public ElfProgramHeader getAByInt2(int index) throws IOException {
        return new Elf32ProgramHeader(this.parser, this,
                this.programHeaderOffset + ((long) index * this.programHeaderSize));
    }

    @Override
    public ElfDynamic getAByInt2(int index) throws IOException {
        return new Elf32Dynamic(this.parser, this, index);
    }
}
