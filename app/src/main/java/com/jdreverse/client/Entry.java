package com.jdreverse.client;

/** 一条还原/包记录（与 export_data.py 导出的 JSON 对应）。 */
public class Entry {
    public final String obf;
    public final int classCount;
    public final String semantic;
    public final int restoredJava;
    public final boolean restored;
    public final String desc;

    public Entry(String obf, int classCount, String semantic, int restoredJava,
                 boolean restored, String desc) {
        this.obf = obf;
        this.classCount = classCount;
        this.semantic = semantic;
        this.restoredJava = restoredJava;
        this.restored = restored;
        this.desc = desc;
    }
}
