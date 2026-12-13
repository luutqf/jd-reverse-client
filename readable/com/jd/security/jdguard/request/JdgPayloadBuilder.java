package com.jd.security.jdguard.request;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.jingdong.app.mall.bundle.livelink.rtclm.report.LinkDataReportManager;
import com.jingdong.sdk.baseinfo.BaseInfo;
import org.json.JSONObject;

/**
 * JDG 上报 payload 构建器（原混淆类 {@code xs.g}）。
 *
 * <p>payload 字段表（1–15）：
 * <pre>
 *  1  App 包名            2  场景 appkey（at.c.b）
 *  3  版本名             4  eid
 *  5  （空）             6  "jdg"
 *  7  "3.6.6"            8  "2"
 *  9  时间戳(ms)         10 适配器错误码
 * 11  "[v1]"             12 锚点版本（V1/V3）
 * 13  ""                14  ""
 * 15  业务数据（obj）
 * </pre>
 * 另外会把 {@code vs.a.b} 队列中的自定义字段合并进 1–14（pending）与 15（done）。
 *
 * <p>加密：{@link #encryptPAYLOAD(JSONObject)} = `Base64(gzip(json))` 再交给 gs.a 加密。
 */
class JdgPayloadBuilder {

    /** 构建 payload（原静态方法 a）。 */
    public static JSONObject getPAYLOAD(Object data, vs.JdgReportNetty.PendingQueue queue) throws Throwable {
        JSONObject payload = new JSONObject();
        long now = System.currentTimeMillis();
        payload.put("1", BaseInfo.getAppPackageName());
        payload.put("2", TextUtils.isEmpty(at.DeviceFingerprintUtils.getCurrentPIN()) ? "" : at.DeviceFingerprintUtils.getCurrentPIN());
        payload.put("3", BaseInfo.getAppVersionName());
        payload.put("4", os.JdGuardManager.getEID2());
        payload.put("5", "");
        payload.put("6", "jdg");
        payload.put("7", "3.6.6");
        payload.put("8", "2");
        payload.put("9", "" + now);
        payload.put("10", os.JdGuardManager.getError());
        payload.put("11", "[v1]");
        payload.put("12", LinkDataReportManager.ANCHOR_VERSION_V1);
        payload.put("13", "");
        payload.put("14", "");
        if (queue != null && !queue.isEmpty()) {
            for (vs.JdgReportNetty.DedupPair<String, Object> pair : queue.done()) {
                payload.put(pair.first, pair.second);
            }
            for (vs.JdgReportNetty.DedupPair<String, Object> pair : queue.pending()) {
                if (data instanceof JSONObject) {
                    ((JSONObject) data).put(pair.first, pair.second);
                }
            }
        }
        payload.put("15", data);
        return payload;
    }

    /** 加密 payload（原静态方法 b）：base64(gzip(json))。 */
    public static String encryptPAYLOAD(JSONObject json) throws Throwable {
        return (json == null || TextUtils.isEmpty(json.toString())) ? ""
                : Base64.encodeToString(gs.JdGuardSdk.encrypt(bt.CodecUtils.gzipCompress(json.toString().getBytes())), 2);
    }
}
