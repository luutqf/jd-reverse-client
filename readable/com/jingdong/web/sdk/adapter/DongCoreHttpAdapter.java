package com.jingdong.web.sdk.adapter;

import android.content.Context;

/**
 * 逆向注释：`com/jingdong/web/sdk/adapter/DongCoreHttpAdapter.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`NAME`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getName</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>request</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class DongCoreHttpAdapter implements IDongAdapter {
    public static final String NAME = "dong_core_http_request_adapter";

    public interface IHttpCallback<T> {
        void onFail(int index, String text);

        void onSuccess(String text);
    }

    @Override // com.jingdong.web.sdk.adapter.IDongAdapter
    public String getName() {
        return NAME;
    }

    public abstract void request(Context context, IHttpCallback iHttpCallback);
}
