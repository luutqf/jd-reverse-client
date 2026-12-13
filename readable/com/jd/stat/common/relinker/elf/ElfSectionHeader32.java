package com.jd.stat.common.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * ELF 32 位节头（原混淆类 {@code com.jd.stat.common.relinker.elf.a}，16 行）。
 *
 * <p>8 字节条目：type（4B）+ value（4B）。
 */
public class ElfSectionHeader32 extends ElfSectionHeader {

    public ElfSectionHeader32(ElfParser parser, ElfHeader header, long offset)
            throws IOException {
        ByteBuffer buffer = ByteBuffer.allocate(4);
        buffer.order(header.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.type = parser.readUnsignedInt(buffer, offset);
        this.value = parser.readUnsignedInt(buffer, offset + 4);
    }
}
