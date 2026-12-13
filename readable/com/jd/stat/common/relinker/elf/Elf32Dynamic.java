package com.jd.stat.common.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * ELF 32 位动态段（原混淆类 {@code com.jd.stat.common.relinker.elf.l}，14 行）。
 *
 * <p>条目基址 = sectionHeaderOffset + index*sectionHeaderSize + 28，读 4 字节 tag。
 */
public class Elf32Dynamic extends ElfDynamic {

    public Elf32Dynamic(ElfParser parser, ElfHeader header, int index)
            throws IOException {
        ByteBuffer buffer = ByteBuffer.allocate(4);
        buffer.order(header.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.tag = parser.readUnsignedInt(buffer,
                header.sectionHeaderOffset
                        + ((long) index * header.sectionHeaderSize) + 28);
    }
}
