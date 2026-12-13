package com.jingdong.jdsdk.network.toolbox;



/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/CacheResponseChecker.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface CacheResponseChecker<T> {
    boolean shouldCache(T t11);
}
