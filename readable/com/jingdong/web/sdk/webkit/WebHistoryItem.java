package com.jingdong.web.sdk.webkit;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.jingdong.web.sdk.internal.interfaces.IDongWebHistoryItem;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/WebHistoryItem.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`iDongWebHistoryItemField`、`webHistoryItemField`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getFavicon</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getOriginalUrl</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getTitle</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getUrl</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WebHistoryItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IDongWebHistoryItem iDongWebHistoryItemField;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.webkit.WebHistoryItem webHistoryItemField;

    public WebHistoryItem(IDongWebHistoryItem iDongWebHistoryItem, android.webkit.WebHistoryItem webHistoryItem) {
        this.iDongWebHistoryItemField = iDongWebHistoryItem;
        this.webHistoryItemField = webHistoryItem;
    }

    @Nullable
    public Bitmap getFavicon() {
        IDongWebHistoryItem iDongWebHistoryItem = this.iDongWebHistoryItemField;
        if (iDongWebHistoryItem != null) {
            return iDongWebHistoryItem.getFavicon();
        }
        android.webkit.WebHistoryItem webHistoryItem = this.webHistoryItemField;
        if (webHistoryItem != null) {
            return webHistoryItem.getFavicon();
        }
        return null;
    }

    public String getOriginalUrl() {
        IDongWebHistoryItem iDongWebHistoryItem = this.iDongWebHistoryItemField;
        if (iDongWebHistoryItem != null) {
            return iDongWebHistoryItem.getOriginalUrl();
        }
        android.webkit.WebHistoryItem webHistoryItem = this.webHistoryItemField;
        if (webHistoryItem != null) {
            return webHistoryItem.getOriginalUrl();
        }
        return null;
    }

    public String getTitle() {
        IDongWebHistoryItem iDongWebHistoryItem = this.iDongWebHistoryItemField;
        if (iDongWebHistoryItem != null) {
            return iDongWebHistoryItem.getTitle();
        }
        android.webkit.WebHistoryItem webHistoryItem = this.webHistoryItemField;
        if (webHistoryItem != null) {
            return webHistoryItem.getTitle();
        }
        return null;
    }

    public String getUrl() {
        IDongWebHistoryItem iDongWebHistoryItem = this.iDongWebHistoryItemField;
        if (iDongWebHistoryItem != null) {
            return iDongWebHistoryItem.getUrl();
        }
        android.webkit.WebHistoryItem webHistoryItem = this.webHistoryItemField;
        if (webHistoryItem != null) {
            return webHistoryItem.getUrl();
        }
        return null;
    }
}
