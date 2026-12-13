package com.jingdong.web.sdk.adapter;

import java.util.Map;

/**
 * 逆向注释：`com/jingdong/web/sdk/adapter/DongMobileConfigAdapter.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`NAME`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getMobileConfig</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getName</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class DongMobileConfigAdapter implements IDongAdapter {
    public static final String NAME = "dong_mobile_config_adapter";

    public abstract Map<String, String> getMobileConfig(String text, String text2);

    @Override // com.jingdong.web.sdk.adapter.IDongAdapter
    public String getName() {
        return NAME;
    }
}
