package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.JSONObject;

/**
 * HTTP 下载器（原混淆类
 * {@code com.jingdong.jdsdk.network.toolbox.HttpDownloader}，152 行）。
 *
 * <p>轻量 URL 下载工具（非 HttpGroup 体系）：
 * <ul>
 *   <li>{@link #download(String, DownloadListener)}：连接（15s 超时）→ 读取 →
 *       回调 onStart/onProgress/onEnd/onError；</li>
 *   <li>{@link #getInputStreamFromURL(String)}：直接返回 InputStream；</li>
 *   <li>静态 Cookie 缓存（cookies/cookiesFlag）供下载请求复用。</li>
 * </ul>
 */
public class HttpDownloader {
    private static final int CONNECTION_TIME_OUT = 15000;
    private static String cookies;
    private static boolean cookiesFlag;
    private URL url = null;

    /** 下载回调（原内部接口 DownloadListener）。 */
    public interface DownloadListener {
        void onDownloadEnd(Object obj);
    }

    public static String getCookies() {
        return cookies;
    }

    public static boolean isCookiesFlag() {
        return cookiesFlag;
    }

    public static void setCookies(String text2) {
        cookies = text2;
    }

    public static void setCookiesFlag(boolean flag) {
        cookiesFlag = flag;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e A[Catch: Exception -> 0x0094, TryCatch #5 {Exception -> 0x0094, blocks: (B:26:0x0071, B:27:0x0074, B:29:0x007e, B:31:0x0091), top: B:45:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0091 A[Catch: Exception -> 0x0094, TRY_LEAVE, TryCatch #5 {Exception -> 0x0094, blocks: (B:26:0x0071, B:27:0x0074, B:29:0x007e, B:31:0x0091), top: B:45:0x0071 }] */
    /** 下载 URL（原方法 download）：返回状态码。 */
    public int download(String text2, DownloadListener downloadListener) throws Throwable {
        JSONObject json2;
        JSONObject json22;
        StringBuffer stringBuffer = new StringBuffer();
        int index = 0;
        BufferedReader bufferedReader = null;
        try {
            try {
                URL url = new URL(text2);
                this.url = url;
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                if (cookiesFlag) {
                    httpURLConnection.setRequestProperty("Cookie", cookies);
                }
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        stringBuffer.append(line);
                    } catch (Exception unused) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (TextUtils.isEmpty(stringBuffer.toString())) {
                            return -1;
                        }
                        json22 = new JSONObject(stringBuffer.toString());
                        if (!"0".equals(json22.getString("code"))) {
                            index = -1;
                        }
                        return index;
                    } catch (Throwable error2) {
                        error = error2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                if (!TextUtils.isEmpty(stringBuffer.toString())) {
                                    json2 = new JSONObject(stringBuffer.toString());
                                    if ("0".equals(json2.getString("code"))) {
                                        downloadListener.onDownloadEnd(json2);
                                    }
                                }
                            } catch (Exception unused2) {
                                throw error;
                            }
                        } else if (!TextUtils.isEmpty(stringBuffer.toString())) {
                            json2 = new JSONObject(stringBuffer.toString());
                            if ("0".equals(json2.getString("code"))) {
                                downloadListener.onDownloadEnd(json2);
                            }
                        }
                        throw error;
                    }
                }
                bufferedReader2.close();
                if (TextUtils.isEmpty(stringBuffer.toString())) {
                    return -1;
                }
                json22 = new JSONObject(stringBuffer.toString());
                if ("0".equals(json22.getString("code"))) {
                    downloadListener.onDownloadEnd(json22);
                } else {
                    index = -1;
                }
                return index;
            } catch (Exception unused3) {
                return -1;
            }
        } catch (Exception unused4) {
        } catch (Throwable error3) {
            error = error3;
        }
    }

    /** 获取 URL 输入流（原方法 getInputStreamFromURL）。 */
    public InputStream getInputStreamFromURL(String text2) {
        try {
            URL url = new URL(text2);
            this.url = url;
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            return httpURLConnection.getInputStream();
        } catch (MalformedURLException | IOException error11) {
            error11.printStackTrace();
            return null;
        }
    }
}
