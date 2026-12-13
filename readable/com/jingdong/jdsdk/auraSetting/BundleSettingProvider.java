package com.jingdong.jdsdk.auraSetting;

import java.util.List;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/jdsdk/auraSetting/d.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface BundleSettingProvider {
    String[] dWrapper3();

    long dWrapper(long value);

    String dWrapper2(long value);

    long d(long value);

    Set<String> error();

    long floatValue();

    long g(int index);

    List<String> getBundleDownloadOrder();

    String getBundleNameFromBundleId(int index);

    String getBundleNameFromUpdateID(String text);

    String getUpdateIdFromBundleName(String text);

    long h(String text);

    long i();
}
