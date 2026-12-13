package com.jd.stat.common.relinker.elf;

/**
 * ELF 文件头基类（原混淆类 {@code com.jd.stat.common.relinker.elf.ElfHeader}，40 行）。
 *
 * <p>字段：
 * <table border="1">
 *   <tr><th>字段</th><th>语义</th></tr>
 *   <tr><td>bigEndian</td><td>是否大端</td></tr>
 *   <tr><td>classType</td><td>1=32 位 / 2=64 位</td></tr>
 *   <tr><td>programHeaderOffset</td><td>程序头表偏移</td></tr>
 *   <tr><td>sectionHeaderOffset</td><td>节头表偏移</td></tr>
 *   <tr><td>programHeaderCount</td><td>程序头数量</td></tr>
 *   <tr><td>...g/h/ElfParser</td><td>节头数量/字符串索引等</td></tr>
 * </table>
 *
 * <p>子类：{@link Elf32Header}（g，16/28/32/42/44 偏移）、{@link Elf64Header}（h，16/32/40/54/56 偏移）。
 */
public abstract class ElfHeader {

    /** 是否大端（原 field24561）。 */
    public boolean bigEndian;

    /** 类类型（原 field24562）：1=32 位 2=64 位。 */
    public int classType;

    /** 程序头偏移（原 field24563）。 */
    public long programHeaderOffset;

    /** 节头偏移（原 field24564）。 */
    public long sectionHeaderOffset;

    /** 程序头数量（原 field24565）。 */
    public int programHeaderCount;

    /** 节头数量（原 field24566）。 */
    public int sectionHeaderCount;

    /** 节头字符串表索引（原 field24567）。 */
    public int sectionHeaderStringIndex;

    /** 程序头大小（原 field24568）。 */
    public int programHeaderSize;

    /** 节头大小（原 field24569）。 */
    public int sectionHeaderSize;

    /** 取节头（原方法 get(long,int)）。 */
    public abstract ElfSectionHeader get(long offset, int index)
            throws java.io.IOException;

    /** 取程序头（原方法 get(long)）。 */
    public abstract ElfProgramHeader get(int index) throws java.io.IOException;

    /** 取动态段（原方法 get(int)）。 */
    public abstract ElfDynamic get(int index) throws java.io.IOException;
}
