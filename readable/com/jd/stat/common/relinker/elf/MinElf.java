package com.jd.stat.common.relinker.elf;

/**
 * ELF 常量（原类 {@code MinElf} 的常量镜像）。
 *
 * <p>ELF magic = 0x464C457F（"␗ELF" 小端读作 1179403647）。
 */
public final class MinElf {

    /** ELF magic。 */
    public static final int ELF_MAGIC = 1179403647;

    /** 32 位 class。 */
    public static final short ELF_CLASS_32 = 1;

    /** 64 位 class。 */
    public static final short ELF_CLASS_64 = 2;

    /** 小端。 */
    public static final short ELF_DATA_LSB = 1;

    /** 大端。 */
    public static final short ELF_DATA_MSB = 2;
}
