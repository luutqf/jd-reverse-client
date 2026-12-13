package com.jd.stat.bot;

import android.app.Application;
import android.text.TextUtils;
import com.jd.stat.common.utils.JdStatUtils;
import com.jd.stat.security.JdStatGlobalContext;
import com.jd.stat.security.jma.JMA;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jd/stat/bot/BotDetector.java`
 *
 * <p>模块：JD Stat 模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`SDK_VERSION`。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>b</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getBusinessData</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getCFVersion</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getJoylog</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getRealTimestamp</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getRiskResult</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getSceneId</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>init</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setClogDebug</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>updateRefer</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>a</code></td><td>2</td></tr>
 * <tr><td>14</td><td>private</td><td><code>a</code></td><td>7</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class BotDetector {
    public static final byte SDK_VERSION = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String stringField;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, String> stringField = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b bField = new getB();

    private static class getAByJSONObject {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String field24390;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long field24391;

        private getAByJSONObject() {
            this.field24390 = "1";
            this.field24391 = 0L;
        }
    }

    private static String getAByJSONObject(String text2) {
        String strE = o.e(text2);
        return TextUtils.isEmpty(strE) ? "" : strE;
    }

    private static void getB() {
        try {
            JSONObject json2 = new JSONObject();
            json2.put("eventid", "RJInit");
            getAByJSONObject(json2, getSceneId(), getBusinessData(), "init", o.a((Throwable) null, 1), "");
            JMA.report(g.field24887, json2);
        } catch (Exception unused) {
        }
    }

    public static Map<String, String> getBusinessData() {
        return stringField;
    }

    public static String getCFVersion() {
        return TextUtils.isEmpty(bField.field24390) ? "" : bField.field24390;
    }

    @Deprecated
    public static String getJoylog(String text2) {
        return "D41D8CD98F00B204E9800998ECF8427E*1770603167686~24pnM2VxsRsD41D8CD98F00B204E9800998ECF8427E~z,0~6C54811B35FCA2AF042A2213A8C4AC23~~21~NmY3NDo3ZDQhBA2hggsGBAYGC_eODAEbDQ4bAA6nggY1y53L~1lqmfpn";
    }

    public static long getRealTimestamp() {
        return System.currentTimeMillis() + bField.field24391;
    }

    @Deprecated
    public static JSONObject getRiskResult(String text2, Map<String, String> map) {
        JSONObject json2 = new JSONObject();
        try {
            json2.put("status", "0");
            json2.put("result", "0");
            json2.put("clog", "1770603167626~27Qg1ovjW6XD41D8CD98F00B204E9800998ECF8427E~z,0~DDE98FE8D15B1437979E3D16C0A04F78~~21~NWQ2NDMxNTkjBAz6gA8ABlQDD_CDCA8YDwweCAz6ggY2xsnJ~14yghbo");
        } catch (Throwable unused) {
        }
        return json2;
    }

    public static String getSceneId() {
        String text2 = stringField;
        return text2 == null ? "" : text2;
    }

    public static void init(Application application) {
        try {
            com.jd.stat.network.b.b().a(new Runnable() { // from class: com.jd.stat.bot.a
                @Override // java.lang.Runnable
                public final void run() {
                    BotDetector.a();
                }
            });
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public static void setClogDebug(boolean flag) {
    }

    @Deprecated
    public static void updateRefer(String text2) {
    }

    private static String getAByJSONObject(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        try {
            JSONObject json2 = new JSONObject();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                json2.put(entry.getKey(), entry.getValue());
            }
            return json2.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void getAByJSONObject() {
        try {
            getB();
        } catch (Throwable unused) {
        }
    }

    private static void getAByJSONObject(JSONObject json2, String text2, Map<String, String> map, String text22, String text3, String text4) throws JSONException {
        json2.put("uid", g.q());
        json2.put("appid", g.c());
        json2.put("sceneid", text2);
        json2.put("data", getAByJSONObject(map));
        json2.put("type", 2);
        json2.put("client_time", String.valueOf(System.currentTimeMillis()));
        json2.put("f_name", text22);
        json2.put("call_stack_source", text3);
        json2.put("error_msg", text4);
        json2.put("cf_v", getCFVersion());
        json2.put("cookin_pin", getAByJSONObject(g.q()));
        json2.put("time_correction", String.valueOf(getRealTimestamp()));
        json2.put("is_trust", "2");
        json2.put("index", "");
        json2.put("session_c", "");
        json2.put("real_msg", "");
        json2.put("clientsdkversion", String.valueOf(0));
    }
}
