package com.jingdong.web.sdk.external.interfaces;

import android.content.Context;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/web/sdk/external/interfaces/IDongPluginCreator.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DONG_PLUGIN_TYPE_SURFACE`、`DONG_PLUGIN_TYPE_VIEW`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IDongPluginCreator {
    public static final int DONG_PLUGIN_TYPE_SURFACE = 0;
    public static final int DONG_PLUGIN_TYPE_VIEW = 1;

    IDongPluginModule createPlugin(String text, Map<String, String> map, IDongPluginCaller iDongPluginCaller);

    Context getContext();

    int getPluginType();
}
