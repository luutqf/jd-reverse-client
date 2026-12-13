package com.jingdong.common.utils;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jdpay.net.http.HTTP;
import com.jingdong.common.xbridge.AdvertBridge;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.depend.DependUtil;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import okio.BufferedSource;
import okio.Okio;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JDAdsPrivacyUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>requestAdsSwitch</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDAdsPrivacyUtils {
    public static void requestAdsSwitch() {
        String string = SharedPreferencesUtil.getString(AdvertBridge.spKEY, "");
        if (TextUtils.equals(string, "")) {
            return;
        }
        final JDJSONObject object = JDJSON.parseObject(string);
        HashMap map = new HashMap();
        map.put("ud", DependUtil.getInstance().getDepend().getUUID());
        final String strB = wq.e.c(JdSdk.getInstance().getApplication()).b(map, wq.e.b.MODIFIED_BASE64);
        if (OKLog.D) {
            OKLog.d("AdvertSwitch-uuid：", strB);
            OKLog.d("AdvertSwitch-uuid：- ", JDJSON.parseObject(strB).toJSONString());
        }
        ThreadManager.single().post(new Runnable() { // from class: com.jingdong.common.utils.JDAdsPrivacyUtils.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                InputStream errorStream;
                HttpURLConnection httpURLConnection = null;
                try {
                    try {
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL("https://jzt-api.jd.com/adswitch/change").openConnection();
                        try {
                            if (httpURLConnection2 == null) {
                                if (OKLog.D) {
                                    OKLog.d("AdvertSwitch-urlConnection", ": null");
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                    return;
                                }
                                return;
                            }
                            httpURLConnection2.setUseCaches(false);
                            httpURLConnection2.setInstanceFollowRedirects(true);
                            httpURLConnection2.setRequestProperty(HttpHeaders.ACCEPT, HTTP.CONTENT_TYPE_JSON);
                            httpURLConnection2.setRequestProperty("Content-type", "application/json;charset=utf-8");
                            httpURLConnection2.setRequestMethod("POST");
                            StringBuilder sb2 = new StringBuilder();
                            JSONObject json2 = new JSONObject();
                            json2.put("uuid", URLEncoder.encode(strB, "UTF-8"));
                            json2.put("type", object.optInt("type"));
                            json2.put("operate", object.optInt("operate"));
                            json2.put("reqType", object.optInt("reqType"));
                            sb2.append(json2.toString());
                            OutputStream outputStream = httpURLConnection2.getOutputStream();
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                            bufferedWriter.write(sb2.toString());
                            bufferedWriter.flush();
                            bufferedWriter.close();
                            outputStream.close();
                            httpURLConnection2.connect();
                            try {
                                errorStream = httpURLConnection2.getInputStream();
                            } catch (IOException unused) {
                                errorStream = httpURLConnection2.getErrorStream();
                            }
                            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(errorStream));
                            if (OKLog.D) {
                                OKLog.d("AdvertSwitch-urlConnection-onend", ": httpCode：" + httpURLConnection2.getResponseCode() + ": responseContent：" + bufferedSourceBuffer.readUtf8());
                            }
                            httpURLConnection2.disconnect();
                        } catch (Exception error11) {
                            error4 = error11;
                            httpURLConnection = httpURLConnection2;
                            if (OKLog.D) {
                                OKLog.d("AdvertSwitch-urlConnection", error4.toString());
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                        } catch (Throwable error2) {
                            error = error2;
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw error;
                        }
                    } catch (Throwable error3) {
                        error = error3;
                    }
                } catch (Exception error12) {
                    error4 = error12;
                }
            }
        });
    }
}
