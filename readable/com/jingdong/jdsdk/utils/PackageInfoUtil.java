package com.jingdong.jdsdk.utils;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/PackageInfoUtil.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCpuModel</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getHarmonyVersionName</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getPackageInfo</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getVersionCode</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getVersionName</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PackageInfoUtil {
    private static String harmonyVersionName;
    private static int versionCode;
    private static String versionName;

    /* JADX WARN: Code duplicated, block: B:40:0x007f A[Catch: IOException -> 0x0082, TRY_LEAVE, TryCatch #5 {IOException -> 0x0082, blocks: (B:38:0x007a, B:40:0x007f), top: B:47:0x007a }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.InputStream] */
    public static String getCpuModel() throws Throwable {
        BufferedReader bufferedReader;
        Exception error11;
        Object inputStream = "cpuModel";
        if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("performanceReporter", "cpuModel", "key", "0"), "0")) {
            return "";
        }
        String strTrim = Build.HARDWARE;
        Object r11 = 0;
        r11 = 0;
        try {
            try {
                try {
                    inputStream = Runtime.getRuntime().exec("cat /proc/cpuinfo").getInputStream();
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                if (line.contains("Hardware")) {
                                    strTrim = line.split(TNConstants.COLON)[1].trim();
                                    break;
                                }
                            } catch (Exception error12) {
                                error11 = error12;
                                error11.printStackTrace();
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStream != 0) {
                                }
                                return strTrim;
                            }
                        }
                        bufferedReader.close();
                        if (inputStream != 0) {
                            inputStream.close();
                        }
                    } catch (Exception error13) {
                        bufferedReader = null;
                        error11 = error13;
                    } catch (Throwable error2) {
                        error = error2;
                        if (r11 != 0) {
                            try {
                                r11.close();
                                if (inputStream != 0) {
                                    inputStream.close();
                                }
                            } catch (IOException unused) {
                                throw error;
                            }
                        } else if (inputStream != 0) {
                            inputStream.close();
                        }
                        throw error;
                    }
                } catch (Throwable error3) {
                    error = error3;
                    r11 = "key";
                }
            } catch (Exception error14) {
                bufferedReader = null;
                error11 = error14;
                inputStream = 0;
            } catch (Throwable error4) {
                error = error4;
                inputStream = 0;
            }
        } catch (IOException unused2) {
        }
        return strTrim;
    }

    public static String getHarmonyVersionName() {
        JdSdk.getInstance();
        if (!JdSdk.isHarmonyOS()) {
            harmonyVersionName = "";
            return "";
        }
        if (TextUtils.isEmpty(harmonyVersionName)) {
            try {
                String oSName = BaseInfoForThird.getOSName("com/jingdong/jdsdk/utils/PackageInfoUtil.getHarmonyVersionName");
                harmonyVersionName = oSName;
                if (TextUtils.isEmpty(oSName)) {
                    harmonyVersionName = "";
                }
                int iIndexOf = harmonyVersionName.indexOf(" ");
                if (iIndexOf != -1) {
                    harmonyVersionName = harmonyVersionName.substring(iIndexOf + 1);
                }
            } catch (Exception unused) {
                harmonyVersionName = "";
            }
        }
        return harmonyVersionName;
    }

    private static PackageInfo getPackageInfo() {
        try {
            Application application = JdSdk.getInstance().getApplication();
            return application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    public static int getVersionCode() {
        if (versionCode == 0) {
            PackageInfo packageInfo = getPackageInfo();
            versionCode = packageInfo == null ? 0 : packageInfo.versionCode;
        }
        return versionCode;
    }

    public static String getVersionName() {
        if (TextUtils.isEmpty(versionName)) {
            PackageInfo packageInfo = getPackageInfo();
            versionName = packageInfo == null ? "" : packageInfo.versionName;
        }
        return versionName;
    }
}
