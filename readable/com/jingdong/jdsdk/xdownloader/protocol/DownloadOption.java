package com.jingdong.jdsdk.xdownloader.protocol;

import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/xdownloader/protocol/DownloadOption.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`cdnTimeout`、`enableEquivalentDomain`、`enableHttpDns`、`headerMap`、`maxDiskSize`、`noAttempts`、`soaDowngrade`、`soaTimeout`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DownloadOption {
    public int cdnTimeout;
    public boolean enableEquivalentDomain;
    public boolean enableHttpDns;
    public Map<String, String> headerMap;
    public int maxDiskSize;
    public boolean noAttempts;
    public boolean soaDowngrade;
    public int soaTimeout;
}
