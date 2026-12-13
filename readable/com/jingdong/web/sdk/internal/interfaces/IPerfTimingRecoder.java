package com.jingdong.web.sdk.internal.interfaces;



/**
 * 逆向注释：`com/jingdong/web/sdk/internal/interfaces/IPerfTimingRecoder.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IPerfTimingRecoder {
    Object getValues();

    Object getValues(long value);

    void recordBegin(int index);

    void recordBegin(long value, int index);

    void recordEnd(int index);

    void recordEnd(long value, int index);

    void recordTime(int index);

    void recordTime(long value, int index);

    void recordValue(int index, String text);

    void recordValue(long value, int index, String text);

    void remove(long value);

    void reset();
}
