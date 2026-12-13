package com.jingdong.web.sdk.external.plugin;

import android.content.Context;
import android.view.View;
import com.jingdong.web.sdk.external.interfaces.IDongPluginModule;

/**
 * 逆向注释：`com/jingdong/web/sdk/external/plugin/DongPluginViewModule.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onViewCreated</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onViewDestroyed</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onViewShow</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class DongPluginViewModule implements IDongPluginModule {
    public abstract View onViewCreated(Context context);

    public abstract void onViewDestroyed();

    public abstract void onViewShow();
}
