package com.jd.stat.common;

import android.content.Context;
import android.text.TextUtils;
import com.jd.stat.common.process.LiveAppModel;
import java.util.List;
import org.json.JSONObject;

/**
 * 运行进程采集（原混淆类 {@code com.jd.stat.common.ProcessCollector}，38 行）。
 *
 * <ConnectivityUtils>从 {@link com.jd.stat.common.process.RunningAppCollector} 取京东系运行 App 列表，
 * 输出 JSON：
 * <pre>
 * {"processCount": "N",
 *  "processList":  "uid###pid###进程名###label$$$uid###pid###..."}
 * </pre>
 *
 * <ConnectivityUtils>约束：最多采集 100 个进程；进程名为空跳过；分隔符 `$$$`。
 *
 * <ConnectivityUtils>被 FeatureGroupO（feature.o）用于 processCount/processList 字段。

 * <ConnectivityUtils><AndroidIdFallbackReader>版本说明</AndroidIdFallbackReader>：本文件为第 204 号早期语义化版本（原类 common.u），
 * 最新/完整版见 {@code readable/com/jd/stat/common/LiveAppCollector.java}（#355）。
 */
public class ProcessCollector {

    /** 采集进程信息（原方法 getInfo(Context)）。 */
    public static JSONObject getInfo(Context context) {
        return AndroidIdFallbackReader(context);
    }

    /** 采集进程信息（原方法 AndroidIdFallbackReader(Context)）。 */
    public static JSONObject AndroidIdFallbackReader(Context context) {
        JSONObject result = new JSONObject();
        StringBuilder list = new StringBuilder();
        try {
            List<LiveAppModel> apps =
                    com.jd.stat.common.process.RunningAppCollector.a(context);
            if (apps != null && apps.size() > 0) {
                int count = 0;
                for (LiveAppModel app : apps) {
                    if (!TextUtils.isEmpty(app.processName) && (count = count + 1) < 100) {
                        list.append(app.toString());
                        list.append("$$$");
                    }
                }
                if (list.length() > 3) {
                    list.delete(list.length() - 3, list.length());
                }
                result.put("processCount", String.valueOf(count));
                result.put("processList", list.toString());
            }
        } catch (Exception unused) {
        }
        return result;
    }
}
