package com.jingdong.jdsdk.network.utils;

import android.text.TextUtils;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.dependency.INetLogTracer;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/utils/NetLog.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>buildTag</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>d</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>e</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>i</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>w</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class NetLog {
    private static final String MODULE = "NET";

    private NetLog() {
    }

    private static String buildTag(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return MODULE;
        }
        return "NET-" + text2;
    }

    public static void getDByString(String text2, String text22) {
        if (OKLog.D) {
            OKLog.d(buildTag(text2), text22);
        }
    }

    public static void getEByString(String text2, String text22) {
        INetLogTracer netLogTracer;
        String strBuildTag = buildTag(text2);
        if (OKLog.D) {
            OKLog.e(strBuildTag, text22);
        }
        JDHttpTookit.Engine engine = JDHttpTookit.getEngine();
        if (engine == null || (netLogTracer = engine.getNetLogTracer()) == null || !netLogTracer.isEnable()) {
            return;
        }
        netLogTracer.e(strBuildTag, text22);
    }

    public static void getIByString(String text2, String text22) {
        if (OKLog.D) {
            OKLog.i(buildTag(text2), text22);
        }
    }

    public static void getWByString(String text2, String text22) {
        INetLogTracer netLogTracer;
        String strBuildTag = buildTag(text2);
        if (OKLog.D) {
            OKLog.w(strBuildTag, text22);
        }
        JDHttpTookit.Engine engine = JDHttpTookit.getEngine();
        if (engine == null || (netLogTracer = engine.getNetLogTracer()) == null || !netLogTracer.isEnable()) {
            return;
        }
        netLogTracer.w(strBuildTag, text22);
    }
}
