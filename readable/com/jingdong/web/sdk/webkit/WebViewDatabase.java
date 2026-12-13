package com.jingdong.web.sdk.webkit;

import android.content.Context;
import android.os.Build;
import androidx.annotation.Nullable;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.e.JsNativeInvoker;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/WebViewDatabase.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`webViewDatabaseField`、`weakReferenceField3`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>clearFormData</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>clearHttpAuthUsernamePassword</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>clearUsernamePassword</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getHttpAuthUsernamePassword</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>hasFormData</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>hasHttpAuthUsernamePassword</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>hasUsernamePassword</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setHttpAuthUsernamePassword</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WebViewDatabase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static WebViewDatabase webViewDatabaseField;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference weakReferenceField3;

    public WebViewDatabase(Context context) {
        this.weakReferenceField3 = new WeakReference(context);
    }

    public static WebViewDatabase getInstance(Context context) {
        if (webViewDatabaseField == null) {
            webViewDatabaseField = new WebViewDatabase(context);
        }
        return webViewDatabaseField;
    }

    public final Context getA() {
        WeakReference weakReference = this.weakReferenceField3;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    @Deprecated
    public void clearFormData() {
        if (!DongSdkManager.isDongCore()) {
            android.webkit.WebViewDatabase.getInstance(getA()).clearFormData();
        } else {
            getA();
            m.a();
        }
    }

    public void clearHttpAuthUsernamePassword() {
        if (!DongSdkManager.isDongCore()) {
            android.webkit.WebViewDatabase.getInstance(getA()).clearHttpAuthUsernamePassword();
        } else {
            getA();
            m.a();
        }
    }

    @Deprecated
    public void clearUsernamePassword() {
        if (!DongSdkManager.isDongCore()) {
            android.webkit.WebViewDatabase.getInstance(getA()).clearUsernamePassword();
        } else {
            getA();
            m.a();
        }
    }

    @Nullable
    public String[] getHttpAuthUsernamePassword(String text, String text2) {
        if (DongSdkManager.isDongCore()) {
            getA();
            m.a();
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return android.webkit.WebViewDatabase.getInstance(getA()).getHttpAuthUsernamePassword(text, text2);
        }
        return null;
    }

    @Deprecated
    public boolean hasFormData() {
        if (!DongSdkManager.isDongCore()) {
            return android.webkit.WebViewDatabase.getInstance(getA()).hasFormData();
        }
        getA();
        HashMap map = m.field48152;
        try {
            throw null;
        } catch (Throwable error2) {
            error2.printStackTrace();
            return false;
        }
    }

    public boolean hasHttpAuthUsernamePassword() {
        if (!DongSdkManager.isDongCore()) {
            return android.webkit.WebViewDatabase.getInstance(getA()).hasHttpAuthUsernamePassword();
        }
        getA();
        HashMap map = m.field48152;
        try {
            throw null;
        } catch (Throwable error2) {
            error2.printStackTrace();
            return false;
        }
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        if (!DongSdkManager.isDongCore()) {
            return android.webkit.WebViewDatabase.getInstance(getA()).hasUsernamePassword();
        }
        getA();
        HashMap map = m.field48152;
        try {
            throw null;
        } catch (Throwable error2) {
            error2.printStackTrace();
            return false;
        }
    }

    public void setHttpAuthUsernamePassword(String text, String text2, String text3, String text4) {
        if (DongSdkManager.isDongCore()) {
            getA();
            m.a();
        } else if (Build.VERSION.SDK_INT >= 26) {
            android.webkit.WebViewDatabase.getInstance(getA()).setHttpAuthUsernamePassword(text, text2, text3, text4);
        }
    }
}
