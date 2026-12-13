package com.jd.stat.common.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * ELF 32 位程序头（原混淆类 {@code com.jd.stat.common.relinker.elf.j}，18 行）。
 *
 * <p>条目基址 = programHeaderOffset + index*programHeaderSize；
 * 字段偏移：+0 type、+4 offset、+8 vaddr、+20 filesz。
 */
public class Elf32ProgramHeader extends ElfProgramHeader {

    public Elf32ProgramHeader(ElfParser parser, ElfHeader header, long base)
            throws IOException {
        ByteBuffer buffer = ByteBuffer.allocate(4);
        buffer.order(header.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.segmentType = parser.readUnsignedInt(buffer, base);
        this.fileOffset = parser.readUnsignedInt(buffer, base + 4);
        this.virtualAddress = parser.readUnsignedInt(buffer, base + 8);
        this.fileSize = parser.readUnsignedInt(buffer, base + 20);
    }
}
