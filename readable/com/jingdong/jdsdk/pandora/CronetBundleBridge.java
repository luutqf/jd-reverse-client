package com.jingdong.jdsdk.pandora;

import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.AirEarlyWarning;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import okhttp3.HttpUrl;

/**
 * 逆向注释：`com/jingdong/jdsdk/pandora/CronetBundleBridge.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>b</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>c</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>d</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>e</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>f</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>g</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>h</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CronetBundleBridge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a aField2;

    public static class EngineInvokeException extends IOException {
        public EngineInvokeException(String text) {
            super(text);
        }
    }

    public static class EngineNotInitializeException extends IOException {
        public EngineNotInitializeException(String text) {
            super(text);
        }
    }

    public interface a {
        void getA(HttpURLConnection httpURLConnection, Object obj);

        boolean getB();

        void getC(String text, Exception exc);

        boolean getDByURL();

        void getEByString(HttpURLConnection httpURLConnection, int index);

        void initialize();

        HttpURLConnection openConnection(URL url) throws EngineNotInitializeException, EngineInvokeException;
    }

    public static void getA() {
        a aVar = aField2;
        if (aVar != null) {
            aVar.initialize();
        }
    }

    public static boolean getB() {
        a aVar = aField2;
        if (aVar != null) {
            return aVar.b();
        }
        return false;
    }

    public static boolean getC() {
        a aVar = aField2;
        return aVar == null || aVar.d();
    }

    public static HttpURLConnection getDByURL(URL url) throws IOException {
        if (aField2 != null) {
            AirEarlyWarning.getInstance().setWarningState(8, false);
            HttpURLConnection httpURLConnectionOpenConnection = aField2.openConnection(url);
            if (httpURLConnectionOpenConnection != null) {
                return httpURLConnectionOpenConnection;
            }
            throw new EngineInvokeException("Open connection failed");
        }
        try {
            HttpUrl httpUrl = HttpUrl.get(url);
            if (httpUrl != null) {
                String strQueryParameter = httpUrl.queryParameter("functionId");
                AirEarlyWarning.getInstance().record(8, JdSdk.getInstance().getApplicationContext().getString(ae0.a.A) + strQueryParameter);
            }
        } catch (Throwable unused) {
        }
        throw new EngineNotInitializeException("engine bridge not initialized");
    }

    public static void getEByString(String text, Exception exc) {
        a aVar = aField2;
        if (aVar != null) {
            aVar.c(text, exc);
        }
    }

    public static void getFByA(a aVar) {
        aField2 = aVar;
    }

    public static void getGByHttpURLConnection(HttpURLConnection httpURLConnection, int index) {
        if (aField2 == null || !be0.a.d()) {
            return;
        }
        aField2.e(httpURLConnection, index);
    }

    public static void getHByHttpURLConnection(HttpURLConnection httpURLConnection, Object obj) {
        a aVar = aField2;
        if (aVar != null) {
            aVar.a(httpURLConnection, obj);
        }
    }
}
