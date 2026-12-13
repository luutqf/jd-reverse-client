package com.jingdong.web.sdk.webkit;

import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.e.JsNativeInvoker;
import com.jingdong.web.sdk.f.WebStorageFactory;
import java.util.HashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/WebStorage.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>deleteAllData</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>deleteOrigin</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getOrigins</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onReceiveValue</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getQuotaForOrigin</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getUsageForOrigin</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setQuotaForOrigin</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WebStorage {

    @Deprecated
    public interface QuotaUpdater {
        void updateQuota(long value);
    }

    public static WebStorage getInstance() {
        return c.webStorageField;
    }

    public void deleteAllData() {
        if (!DongSdkManager.isDongCore()) {
            android.webkit.WebStorage.getInstance().deleteAllData();
            return;
        }
        HashMap map = m.field48152;
        try {
            throw null;
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    public void deleteOrigin(String text) {
        if (DongSdkManager.isDongCore()) {
            m.a();
        } else {
            android.webkit.WebStorage.getInstance().deleteOrigin(text);
        }
    }

    public void getOrigins(final ValueCallback<Map> valueCallback) {
        if (DongSdkManager.isDongCore()) {
            m.a();
        } else {
            android.webkit.WebStorage.getInstance().getOrigins(valueCallback != null ? new android.webkit.ValueCallback() { // from class: rh0.l
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    valueCallback.onReceiveValue((Map) obj);
                }
            } : null);
        }
    }

    public void getQuotaForOrigin(String text, final ValueCallback<Long> valueCallback) {
        if (DongSdkManager.isDongCore()) {
            m.a();
        } else {
            android.webkit.WebStorage.getInstance().getQuotaForOrigin(text, valueCallback != null ? new android.webkit.ValueCallback() { // from class: rh0.m
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    valueCallback.onReceiveValue((Long) obj);
                }
            } : null);
        }
    }

    public void getUsageForOrigin(String text, final ValueCallback<Long> valueCallback) {
        if (DongSdkManager.isDongCore()) {
            m.a();
        } else {
            android.webkit.WebStorage.getInstance().getUsageForOrigin(text, valueCallback != null ? new android.webkit.ValueCallback() { // from class: rh0.n
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    valueCallback.onReceiveValue((Long) obj);
                }
            } : null);
        }
    }

    @Deprecated
    public void setQuotaForOrigin(String text, long value) {
        if (DongSdkManager.isDongCore()) {
            m.a();
        } else {
            android.webkit.WebStorage.getInstance().setQuotaForOrigin(text, value);
        }
    }
}
