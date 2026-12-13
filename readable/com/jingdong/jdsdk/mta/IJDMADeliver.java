package com.jingdong.jdsdk.mta;

import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/IJDMADeliver.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IJDMADeliver {
    void deliverData(HashMap<String, String> map);
}
