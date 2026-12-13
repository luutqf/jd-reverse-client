package com.jingdong.web.sdk.adapter;

import android.content.Context;
import com.jingdong.web.sdk.external.interfaces.IDongCoreDownloadListener;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/web/sdk/adapter/DongDownLoadAdapter.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DONG_CORE_APK_FILE_NAME`、`DONG_CORE_DOWNLOAD_URL`、`DONG_CORE_NAME_SPACE`、`NAME`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getName</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startDownLoadDongCore</code></td><td>4</td></tr>
 * <tr><td>3</td><td>public</td><td><code>stopDownLoadDongCore</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class DongDownLoadAdapter implements IDongAdapter {
    public static final String DONG_CORE_APK_FILE_NAME = "fileName";
    public static final String DONG_CORE_DOWNLOAD_URL = "url";
    public static final String DONG_CORE_NAME_SPACE = "dongSpace";
    public static final String NAME = "dong_custom_downloader_adapter";

    @Override // com.jingdong.web.sdk.adapter.IDongAdapter
    public String getName() {
        return NAME;
    }

    public abstract void startDownLoadDongCore(Context context, Map<String, Object> map, IDongCoreDownloadListener iDongCoreDownloadListener);

    public abstract void stopDownLoadDongCore(Context context, Map<String, Object> map);
}
