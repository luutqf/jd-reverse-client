package com.jingdong.web.sdk.adapter;

import java.net.URI;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/web/sdk/adapter/DongJdGuardAdapter.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`NAME`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>genSign</code></td><td>4</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getDlb</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getName</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isEnable</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class DongJdGuardAdapter implements IDongAdapter {
    public static final String NAME = "dong_jd_guard_adapter";

    public abstract Map<String, String> genSign(URI uri, byte[] bytes, String text, String text2);

    public abstract String getDlb();

    @Override // com.jingdong.web.sdk.adapter.IDongAdapter
    public String getName() {
        return NAME;
    }

    public abstract boolean isEnable();
}
