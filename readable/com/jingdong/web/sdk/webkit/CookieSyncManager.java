package com.jingdong.web.sdk.webkit;

import android.content.Context;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.e.JsNativeInvoker;
import java.lang.ref.WeakReference;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/CookieSyncManager.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`cookieSyncManagerField`、`cookieSyncManagerField2`、`weakReferenceField2`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createInstance</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>resetSync</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startSync</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>stopSync</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>sync</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class CookieSyncManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static CookieSyncManager cookieSyncManagerField;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.webkit.CookieSyncManager cookieSyncManagerField2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference weakReferenceField2;

    public CookieSyncManager(Context context) {
        this.weakReferenceField2 = new WeakReference(context);
        if (DongSdkManager.isDongCore()) {
            m.a();
        } else {
            this.cookieSyncManagerField2 = android.webkit.CookieSyncManager.createInstance(context);
        }
    }

    public static synchronized CookieSyncManager createInstance(Context context) {
        try {
            if (cookieSyncManagerField == null) {
                cookieSyncManagerField = new CookieSyncManager(context);
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return cookieSyncManagerField;
    }

    public static synchronized CookieSyncManager getInstance() {
        CookieSyncManager cookieSyncManager;
        cookieSyncManager = cookieSyncManagerField;
        if (cookieSyncManager == null) {
            throw new IllegalStateException("CookieSyncManager::createInstance() needs to be called before CookieSyncManager::getInstance()");
        }
        return cookieSyncManager;
    }

    public final void getA() {
        WeakReference weakReference = this.weakReferenceField2;
        if (weakReference == null || weakReference.get() == null || !DongSdkManager.isDongCore()) {
            return;
        }
        this.weakReferenceField2.get();
        m.a();
    }

    @Deprecated
    public void resetSync() {
        getA();
        android.webkit.CookieSyncManager cookieSyncManager = this.cookieSyncManagerField2;
        if (cookieSyncManager != null) {
            cookieSyncManager.resetSync();
        }
    }

    @Deprecated
    public void startSync() {
        getA();
        android.webkit.CookieSyncManager cookieSyncManager = this.cookieSyncManagerField2;
        if (cookieSyncManager != null) {
            cookieSyncManager.startSync();
        }
    }

    @Deprecated
    public void stopSync() {
        getA();
        android.webkit.CookieSyncManager cookieSyncManager = this.cookieSyncManagerField2;
        if (cookieSyncManager != null) {
            cookieSyncManager.stopSync();
        }
    }

    @Deprecated
    public void sync() {
        getA();
        android.webkit.CookieSyncManager cookieSyncManager = this.cookieSyncManagerField2;
        if (cookieSyncManager != null) {
            cookieSyncManager.sync();
        }
    }
}
