package com.jingdong.common.utils;

import android.content.Context;
import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.zip.GZIPInputStream;

/**
 * 逆向注释：`com/jingdong/common/utils/SwitchQueryFetcherUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`SWITCH_QUERY_FAILED`、`SWITCH_QUERY_HTTP_ERROR`、`SWITCH_QUERY_HTTP_RESTRICT`、`SWITCH_QUERY_JSON_DIFF`、`SWITCH_QUERY_JSON_INVALID`、`SWITCH_QUERY_JSON_PARSE`、`SWITCH_QUERY_SUCCESS`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>leftLargerOrEqual</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>readGZipFile</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>reportSwitchQueryHttpExp</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>reportSwitchQueryKeyExp</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>sendExpMta</code></td><td>5</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SwitchQueryFetcherUtil {
    private static final String EXP_ERR_CODE = "965";
    private static final String SWITCH_QUERY_EVENT_ID = "switchquery_req_stat";
    public static final String SWITCH_QUERY_FAILED = "2";
    public static final String SWITCH_QUERY_HTTP_ERROR = "http_error";
    public static final String SWITCH_QUERY_HTTP_RESTRICT = "http_restrict_req_fail";
    public static final String SWITCH_QUERY_JSON_DIFF = "diff_invalid";
    public static final String SWITCH_QUERY_JSON_INVALID = "http_json_invalid";
    public static final String SWITCH_QUERY_JSON_PARSE = "parse_invalid";
    public static final String SWITCH_QUERY_SUCCESS = "1";

    static void close(InputStream inputStream) {
        try {
            inputStream.close();
        } catch (Exception unused) {
        }
    }

    public static boolean leftLargerOrEqual(String text2, String text22) {
        if (TextUtils.isEmpty(text22)) {
            return true;
        }
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        String[] strArrSplit = text2.split("\\.");
        String[] strArrSplit2 = text22.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        for (int index = 0; index < iMin; index++) {
            try {
                int index12 = Integer.parseInt(strArrSplit[index]);
                int index13 = Integer.parseInt(strArrSplit2[index]);
                if (index12 != index13) {
                    return index12 > index13;
                }
            } catch (Exception unused) {
                return false;
            }
        }
        return strArrSplit.length >= strArrSplit2.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static JDJSONObject readGZipFile(String text2) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        GZIPInputStream gZIPInputStream;
        Object r11;
        Object bufferedReader;
        StringBuilder sb2 = new StringBuilder();
        GZIPInputStream gZIPInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(text2);
            try {
                gZIPInputStream = new GZIPInputStream(fileInputStream);
                try {
                    inputStreamReader = new InputStreamReader(gZIPInputStream, Charset.forName("UTF-8"));
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb2.append(line);
                            } catch (Exception unused) {
                            } catch (Throwable error2) {
                                error = error2;
                                gZIPInputStream2 = gZIPInputStream;
                                r11 = bufferedReader;
                                close(gZIPInputStream2);
                                close(fileInputStream);
                                close(inputStreamReader);
                                close((Reader) r11);
                                throw error;
                            }
                        }
                    } catch (Exception unused2) {
                        bufferedReader = 0;
                    } catch (Throwable error3) {
                        error = error3;
                        bufferedReader = 0;
                    }
                } catch (Exception unused3) {
                    inputStreamReader = null;
                    bufferedReader = inputStreamReader;
                } catch (Throwable error4) {
                    error = error4;
                    inputStreamReader = null;
                    bufferedReader = 0;
                }
            } catch (Exception unused4) {
                gZIPInputStream = null;
                inputStreamReader = null;
            } catch (Throwable error5) {
                error = error5;
                inputStreamReader = null;
                r11 = inputStreamReader;
                close(gZIPInputStream2);
                close(fileInputStream);
                close(inputStreamReader);
                close((Reader) r11);
                throw error;
            }
        } catch (Exception unused5) {
            gZIPInputStream = null;
            fileInputStream = null;
            inputStreamReader = null;
        } catch (Throwable error6) {
            error = error6;
            fileInputStream = null;
            inputStreamReader = null;
        }
        close(gZIPInputStream);
        close(fileInputStream);
        close(inputStreamReader);
        close((Reader) bufferedReader);
        try {
            if (sb2.length() == 0) {
                return null;
            }
            return JDJSON.parseObject(sb2.toString());
        } catch (Exception unused6) {
            return null;
        }
    }

    public static void reportSwitchQueryHttpExp(String text2, String text22, String text3) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("errCode", EXP_ERR_CODE);
            map.put("function", text2);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            if (TextUtils.isEmpty(text22)) {
                text22 = "";
            }
            map.put("errMsg", text22);
            if (TextUtils.isEmpty(text3)) {
                text3 = "";
            }
            map.put("exception", text3);
            map.put("occurTime", ExceptionReporter.getCurrentMicrosecond());
            ExceptionReporter.sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportSwitchQueryKeyExp(String text2, String text22) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("errCode", EXP_ERR_CODE);
            map.put("function", text2);
            map.put("httpResp", text22);
            map.put("occurTime", ExceptionReporter.getCurrentMicrosecond());
            ExceptionReporter.sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void sendExpMta(Context context, String text2, String text22, String text3, String text4) {
        try {
            JDJSONObject jDJSONObject = new JDJSONObject();
            if (TextUtils.isEmpty(text2)) {
                text2 = "";
            }
            jDJSONObject.put("suc", (Object) text2);
            if (TextUtils.isEmpty(text22)) {
                text22 = "";
            }
            jDJSONObject.put("dv", (Object) text22);
            if (TextUtils.isEmpty(text3)) {
                text3 = "";
            }
            jDJSONObject.put("sc", (Object) text3);
            if (TextUtils.isEmpty(text4)) {
                text4 = "";
            }
            jDJSONObject.put("sc1", (Object) text4);
            JDMtaUtils.sendExposureDataWithExt(context, SWITCH_QUERY_EVENT_ID, "", "", "", "", jDJSONObject.toJSONString(), null);
        } catch (Throwable unused) {
        }
    }

    static void close(Reader reader) {
        try {
            reader.close();
        } catch (Exception unused) {
        }
    }
}
