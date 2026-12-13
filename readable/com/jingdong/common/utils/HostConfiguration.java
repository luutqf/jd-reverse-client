package com.jingdong.common.utils;

import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/HostConfiguration.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getPortalHost</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getWmpHost</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HostConfiguration {
    public static String getPortalHost() {
        return OKLog.D ? "api.m.jd.care" : "api.m.jd.com";
    }

    public static String getWmpHost() {
        return OKLog.D ? "beta-wmp-data.jd.com" : "wmp-data.jd.com";
    }
}
