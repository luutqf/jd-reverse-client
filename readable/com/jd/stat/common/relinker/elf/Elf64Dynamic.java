package com.jd.stat.common.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * ELF 64 位动态段（原混淆类 {@code com.jd.stat.common.relinker.elf.m}，14 行）。
 *
 * <p>条目基址 = sectionHeaderOffset + index*sectionHeaderSize，读 8 字节 tag。
 */
public class Elf64Dynamic extends ElfDynamic {

    public Elf64Dynamic(ElfParser parser, ElfHeader header, int index)
            throws IOException {
        ByteBuffer buffer = ByteBuffer.allocate(8);
        buffer.order(header.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.tag = parser.readLong(buffer,
                header.sectionHeaderOffset
                        + ((long) index * header.sectionHeaderSize));
    }
}
