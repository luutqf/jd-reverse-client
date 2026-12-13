package com.jd.stat.common.relinker.elf;

/**
 * 节头基类（原混淆类 {@code com.jd.stat.common.relinker.elf.c} 语义化）。
 *
 * <p>ELF 节头（32 位 8 字节/64 位 16 字节）：
 * <ul>
 *   <li>{@link #type}：节类型（1=SHT_PROGBITS、2=SHT_SYMTAB、5=SHT_STRTAB…）；</li>
 *   <li>{@link #offset}：节文件偏移。</li>
 * </ul>
 *
 * <p>子类：{@link ElfSectionHeader32}（a）、{@link ElfSectionHeader64}（b）。
 */
public abstract class ElfSectionHeader extends ElfStructureBase {

    /** 节类型（原 field24559 语义）。 */
    public long type;

    /** 节偏移/大小（原 field24560 语义）。 */
    public long value;
}
