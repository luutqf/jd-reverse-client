package com.jd.stat.common.relinker.elf;

/**
 * 动态段基类（原混淆类 {@code com.jd.stat.common.relinker.elf.f}，8 行）。
 *
 * <p>字段 {@link #tag}：动态标签（1=DT_NEEDED、5=DT_STRTAB…）。
 * 子类：{@link Elf32Dynamic}（l）、{@link Elf64Dynamic}（m）。
 */
public abstract class ElfDynamic {

    /** 动态标签（原 field24574）。 */
    public long tag;
}
