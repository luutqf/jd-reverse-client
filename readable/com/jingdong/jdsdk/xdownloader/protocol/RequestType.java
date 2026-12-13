package com.jingdong.jdsdk.xdownloader.protocol;



/**
 * 逆向注释：`com/jingdong/jdsdk/xdownloader/protocol/RequestType.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`value`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public enum RequestType {
    Normal(0),
    TN(1),
    RN(2),
    Web(3),
    XJ(4),
    XVIEW(5),
    Taro(6),
    DongWorker(7),
    DynamicSo(8),
    A11yTag(9),
    TaroMini(10),
    Hotfix(11),
    BRDict(12),
    TNBatch(13);

    public final int value;

    RequestType(int index) {
        this.value = index;
    }
}
