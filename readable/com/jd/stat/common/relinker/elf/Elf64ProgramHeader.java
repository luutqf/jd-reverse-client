package com.jd.stat.common.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * ELF 64 位程序头（原混淆类 {@code com.jd.stat.common.relinker.elf.k}，18 行）。
 *
 * <p>条目基址 = programHeaderOffset + index*programHeaderSize；
 * 字段偏移：+0 type、+8 offset、+16 vaddr、+32 filesz。
 */
public class Elf64ProgramHeader extends ElfProgramHeader {

    public Elf64ProgramHeader(ElfParser parser, ElfHeader header, long base)
            throws IOException {
        ByteBuffer buffer = ByteBuffer.allocate(8);
        buffer.order(header.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.segmentType = parser.readUnsignedInt(buffer, base);
        this.fileOffset = parser.readLong(buffer, base + 8);
        this.virtualAddress = parser.readLong(buffer, base + 16);
        this.fileSize = parser.readLong(buffer, base + 32);
    }
}
