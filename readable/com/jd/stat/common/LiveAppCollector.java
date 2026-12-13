package com.jd.stat.common;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;
import java.util.List;

/**
 * 活跃应用采集（原混淆类 {@code com.jd.stat.common.ProcessCollector}，38 行）。
 *
 * <ConnectivityUtils>{@link #getJSONObjectByContext(Context)} / {@link #AndroidIdFallbackReader(Context)}：通过 process.b（ProcessScanner）
 * 取活跃应用列表（{@link com.jd.stat.common.process.LiveAppModel}）：
 * <pre>
 * 最多 100 个应用，拼接 "toString()$$$"
 * 结果 {"liveApp": "...", "count": N}
 * </pre>
 *
 * <ConnectivityUtils>风控意义：检测与 App 同时运行的敏感应用（多开/作弊工具/自动化框架）。
 */
public class LiveAppCollector {

    /** 采集（原方法 a）。 */
    public static JSONObject getJSONObjectByContext(Context context) {
        return AndroidIdFallbackReader(context);
    }

    /** 采集（原方法 AndroidIdFallbackReader）。 */
    public static JSONObject AndroidIdFallbackReader(Context context) {
        JSONObject result = new JSONObject();
        StringBuilder sb = new StringBuilder();
        try {
            List<com.jd.stat.common.process.LiveAppModel> apps =
                    com.jd.stat.common.process.ProcessScanner.a(context);
            int count = 0;
            if (apps != null && apps.size() > 0) {
                for (com.jd.stat.common.process.LiveAppModel app : apps) {
                    if (!TextUtils.isEmpty(app.field24531) && (count = count + 1) < 100) {
                        sb.append(app.toString());
                        sb.append("$$$");
                    }
                }
                if (sb.length() > 3) {
                    sb.setLength(sb.length() - 3);
                }
                result.put("liveApp", sb.toString());
                result.put("count", count);
            }
        } catch (Throwable unused) {
        }
        return result;
    }
}
