package com.jd.stat.common.relinker.elf;

/**
 * ELF 结构基类（原混淆类 {@code com.jd.stat.common.relinker.elf.c}，11 行）。
 *
 * <p>通用两字段：
 * <ul>
 *   <li>{@link #offset}：结构首字段值（节头类型/动态标签等）；</li>
 *   <li>{@link #size}：结构第二字段值（偏移或大小）。</li>
 * </ul>
 */
public abstract class ElfStructureBase {

    /** 首字段（原 field24559）。 */
    public long offset;

    /** 第二字段（原 field24560）。 */
    public long size;
}
