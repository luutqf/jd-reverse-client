package com.jingdong.jdsdk.mta;

import android.app.Application;
import android.content.pm.PackageInfo;
import com.jingdong.jdsdk.JdSdk;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/b.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>Base64Codec</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>b</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>MtaInfoProvider</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>JDMaInterfaceParseTextOnMobileCheckModeInvoker</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>WebViewTransportRunnable</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MtaSessionTracker {

    /* JADX INFO: renamed from: Base64Codec, reason: collision with root package name */
    private static volatile String stringField14;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile int intField11;

    /* JADX INFO: renamed from: MtaInfoProvider, reason: collision with root package name */
    private static volatile boolean booleanField9;

    /* JADX INFO: renamed from: JDMaInterfaceParseTextOnMobileCheckModeInvoker, reason: collision with root package name */
    private static final AtomicLong atomicLongField = new AtomicLong(0);

    private static void Base64Codec() {
        if (booleanField9) {
            return;
        }
        synchronized (b.class) {
            try {
                if (booleanField9) {
                    return;
                }
                PackageInfo packageInfoB = getB();
                if (packageInfoB != null) {
                    stringField14 = packageInfoB.versionName;
                    intField11 = packageInfoB.versionCode;
                    booleanField9 = true;
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    private static PackageInfo getB() {
        try {
            Application application = JdSdk.getInstance().getApplication();
            return application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String MtaInfoProvider() {
        Base64Codec();
        return intField11 + "";
    }

    public static String JDMaInterfaceParseTextOnMobileCheckModeInvoker() {
        Base64Codec();
        return stringField14 == null ? "" : stringField14;
    }

    public static boolean WebViewTransportRunnable() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicLong atomicLong = atomicLongField;
        long value = atomicLong.get();
        long value12 = jCurrentTimeMillis - value;
        if (value12 <= 0 || value12 >= 1000) {
            return !atomicLong.compareAndSet(value, jCurrentTimeMillis);
        }
        return true;
    }
}
