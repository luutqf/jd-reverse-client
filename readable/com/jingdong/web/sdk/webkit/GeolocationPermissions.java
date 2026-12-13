package com.jingdong.web.sdk.webkit;

import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.e.JsNativeInvoker;
import com.jingdong.web.sdk.f.FeatureGroupAdapter;
import java.util.HashMap;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/GeolocationPermissions.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>allow</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>clear</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>clearAll</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getAllowed</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onReceiveValue</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getOrigins</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class GeolocationPermissions {

    public interface Callback {
        void invoke(String text, boolean flag, boolean flag12);
    }

    public static GeolocationPermissions getInstance() {
        return b.field48156;
    }

    public void allow(String text) {
        if (DongSdkManager.isDongCore()) {
            m.a();
        } else {
            android.webkit.GeolocationPermissions.getInstance().allow(text);
        }
    }

    public void clear(String text) {
        if (DongSdkManager.isDongCore()) {
            m.a();
        } else {
            android.webkit.GeolocationPermissions.getInstance().clear(text);
        }
    }

    public void clearAll() {
        if (!DongSdkManager.isDongCore()) {
            android.webkit.GeolocationPermissions.getInstance().clearAll();
            return;
        }
        HashMap map = m.field48152;
        try {
            throw null;
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    public void getAllowed(String text, final ValueCallback<Boolean> valueCallback) {
        if (DongSdkManager.isDongCore()) {
            m.a();
        } else {
            android.webkit.GeolocationPermissions.getInstance().getAllowed(text, valueCallback != null ? new android.webkit.ValueCallback() { // from class: rh0.e
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    valueCallback.onReceiveValue((Boolean) obj);
                }
            } : null);
        }
    }

    public void getOrigins(final ValueCallback<Set<String>> valueCallback) {
        if (DongSdkManager.isDongCore()) {
            m.a();
        } else {
            android.webkit.GeolocationPermissions.getInstance().getOrigins(valueCallback != null ? new android.webkit.ValueCallback() { // from class: rh0.d
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    valueCallback.onReceiveValue((Set) obj);
                }
            } : null);
        }
    }
}
