package com.jd.security.jdmp;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Base64;
import com.google.common.net.HttpHeaders;
import com.jingdong.app.mall.bundle.livelink.rtclm.report.LinkDataReportManager;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jd/security/jdmp/b.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>JdmpMessageCallback</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>b</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>c</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JdmpAlertReporter {
    public static void JdmpMessageCallback(String text, Context context) throws Throwable {
        try {
            JSONObject json2 = new JSONObject();
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            json2.put("1", packageName);
            json2.put("2", "pin");
            json2.put("3", packageManager.getPackageInfo(packageName, 0).versionName);
            json2.put("4", "eid");
            json2.put("5", "ip");
            json2.put("6", "javavmp");
            json2.put("7", "0.5.15.jdmall");
            json2.put("8", "2");
            json2.put("9", "" + System.currentTimeMillis());
            json2.put("10", "appkey");
            json2.put("11", LinkDataReportManager.ANCHOR_VERSION_V1);
            json2.put("12", LinkDataReportManager.ANCHOR_VERSION_V1);
            json2.put("13", "reversed");
            json2.put("14", "sign");
            json2.put("15", text);
            performByString("https://dsap.jd.com/api/v1/jdguard/alert/report", getValueByByte(json2.toString().getBytes()));
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    public static void performByString(String text, String text2) throws Throwable {
        HttpsURLConnection httpsURLConnection = null;
        try {
            try {
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) new URL(text).openConnection();
                try {
                    httpsURLConnection2.setRequestMethod("POST");
                    httpsURLConnection2.setRequestProperty("appkey", "lXQgKdTtAHTgoqKH");
                    httpsURLConnection2.setRequestProperty("Content-Type", "text/plain");
                    httpsURLConnection2.setRequestProperty(HttpHeaders.AUTHORIZATION, "c703f56db2486d533f1db466c5ddcbe2");
                    httpsURLConnection2.setDoOutput(true);
                    OutputStream outputStream = httpsURLConnection2.getOutputStream();
                    try {
                        byte[] bytes = text2.getBytes("UTF-8");
                        outputStream.write(bytes, 0, bytes.length);
                        outputStream.close();
                        int responseCode = httpsURLConnection2.getResponseCode();
                        System.out.println("Response Code: " + responseCode);
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection2.getInputStream()));
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                System.out.println("Response Message: " + sb2.toString());
                                httpsURLConnection2.disconnect();
                                return;
                            }
                            sb2.append(line);
                        }
                    } catch (Throwable error2) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable error3) {
                                error2.addSuppressed(error3);
                            }
                        }
                        throw error2;
                    }
                } catch (Exception error11) {
                    error6 = error11;
                    httpsURLConnection = httpsURLConnection2;
                    error6.printStackTrace();
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                } catch (Throwable error4) {
                    error = error4;
                    httpsURLConnection = httpsURLConnection2;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    throw error;
                }
            } catch (Exception error12) {
                error6 = error12;
            }
        } catch (Throwable error5) {
            error = error5;
        }
    }

    public static String getValueByByte(byte[] bytes2) {
        return Base64.encodeToString(XxTeaCipher.a(bytes2, "lXQgKdTtAHTgoqKH".getBytes()), 2);
    }
}
