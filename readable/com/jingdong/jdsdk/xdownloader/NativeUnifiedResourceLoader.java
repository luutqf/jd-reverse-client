package com.jingdong.jdsdk.xdownloader;

import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.talos.LogX;

/**
 * 逆向注释：`com/jingdong/jdsdk/xdownloader/c.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`booleanField16`、`booleanField17`、`booleanField18`、`booleanField19`、`booleanField20`。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>a</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>NativeResourceHandlerDelegate</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>c</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>d</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>e</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>f</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>g</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>h</code></td><td>1</td></tr>
 * <tr><td>9</td><td>private</td><td><code>i</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class NativeUnifiedResourceLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean booleanField16 = OKLog.V;

    /* JADX INFO: renamed from: NativeResourceHandlerDelegate, reason: collision with root package name */
    public static final boolean booleanField17 = OKLog.D;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean booleanField18 = OKLog.I;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean booleanField19 = OKLog.W;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean booleanField20 = OKLog.E;

    public static void getAByString(String text, String text2) {
        if (OKLog.D) {
            OKLog.d(text, text2);
        }
        getIByInt(3, text, text2, null);
    }

    public static void NativeResourceHandlerDelegate(String text, String text2) {
        if (OKLog.E) {
            OKLog.e(text, text2);
        }
        getIByInt(6, text, text2, null);
    }

    public static void getCByString(String text, String text2, Throwable error2) {
        if (OKLog.E) {
            OKLog.e(text, text2, error2);
        }
        getIByInt(6, text, text2, error2);
    }

    public static void getDByString(String text) {
        NativeResourceHandlerDelegate("NativeUnifiedResource", text);
    }

    public static void getEByString(String text, String text2) {
        if (OKLog.I) {
            OKLog.i(text, text2);
        }
        getIByInt(4, text, text2, null);
    }

    public static void getFByString(String text) {
        getEByString("NativeUnifiedResource", text);
    }

    public static void getGByString(String text, String text2) {
        if (OKLog.W) {
            OKLog.w(text, text2);
        }
        getIByInt(5, text, text2, null);
    }

    public static void getHByString(String text) {
        getGByString("NativeUnifiedResource", text);
    }

    private static void getIByInt(int index, String text, String text2, Throwable error2) {
        try {
            LogX.print(index, text, text2, error2);
        } catch (Throwable unused) {
        }
    }
}
