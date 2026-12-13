package com.jd.stat.common.relinker.elf;

/**
 * 程序头基类（原混淆类 {@code com.jd.stat.common.relinker.elf.e}，16 行）。
 *
 * <p>字段：
 * <table border="1">
 *   <tr><th>字段</th><th>语义</th></tr>
 *   <tr><td>segmentType</td><td>段类型（1=PT_LOAD、2=PT_DYNAMIC）</td></tr>
 *   <tr><td>fileOffset</td><td>文件偏移</td></tr>
 *   <tr><td>virtualAddress</td><td>虚拟地址（vma）</td></tr>
 *   <tr><td>fileSize</td><td>文件大小</td></tr>
 * </table>
 *
 * <p>子类：{@link Elf32ProgramHeader}（j）、{@link Elf64ProgramHeader}（k）。
 */
public abstract class ElfProgramHeader {

    /** 段类型（原 field24570）。 */
    public long segmentType;

    /** 文件偏移（原 field24571）。 */
    public long fileOffset;

    /** 虚拟地址（原 field24572）。 */
    public long virtualAddress;

    /** 文件大小（原 field24573）。 */
    public long fileSize;
}
