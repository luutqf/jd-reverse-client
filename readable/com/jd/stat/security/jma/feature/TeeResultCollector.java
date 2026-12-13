package com.jd.stat.security.jma.feature;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.jd.stat.common.callback.DataCallback;
import com.jd.stat.security.ICcManager;
import com.jd.stat.security.jma.JMA;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/**
 * TEE 结果采集器（原混淆类 {@code com.jd.stat.security.jma.feature.TeeFingerprintCollector}，186 行）。
 *
 * <p>JD Stat 的 **CC/TEE 安全计算触发与结果收集**：
 * <ul>
 *   <li>{@link #FeatureGroupAdapterDelegate(JSONObject)}：触发 CC 异步调用（`ICcManager.invokeAsync(cb, 196608, null)`）；</li>
 *   <li>成功：byte[] → JSON（追加 `isUserTouched`）→ 存 AtomicReference 并上报 Tee_Invoke；</li>
 *   <li>失败：上报 Tee_Invoke（errorCode/message）；TEE 未初始化：上报 Tee_Init（getTeeMeta 解析）；</li>
 *   <li>{@link #FeatureGroupAdapterDelegate()}：取结果 JSON 并过滤（`DeviceDynamicFeatureGroup.Q().d0()` teeFilterFields，默认 "tee"）；</li>
 *   <li>{@link #FeatureGroupAdapter()}：用户触摸标记（r0 开关）→ FeatureCollector() 读取后复位；FeatureProvider() 标记触摸。</li>
 * </ul>
 *
 * <h3>上报事件</h3>
 * <pre>
 * Tee_Init   : {"code":"0x...","message":"..."}（getTeeMeta 解析，0xffff000a 忽略）
 * Tee_Invoke : {"errorCode":N,"message":"..."} 或 结果对象
 * 公共字段：eventid/result/manufacturer/model/platform/brand/osversion/sdklevel
 * </pre>
 *
 * <p>可读化说明：原字段 field25083/field25084/field25085、内部类 FeatureGroupAdapterDelegate、方法 FeatureGroupAdapterDelegate/FeatureGroupAdapter/FeatureCollector/FeatureProvider 已语义化。
 */
public class TeeResultCollector {

    /** 是否已调用完成（原 field25083）。 */
    public static volatile boolean invoked = false;

    /** 用户触摸标记（原 field25084）。 */
    private static volatile boolean userTouched = false;

    /** 结果缓存（原 field25085）。 */
    private static final AtomicReference<JSONObject> RESULT = new AtomicReference<>();

    /** TEE 回调（原内部类 FeatureGroupAdapterDelegate）：成功/失败处理。 */
    static class TeeCallback implements DataCallback<byte[], Pair<Integer, String>> {
        @Override
        public void onFailed(Pair<Integer, String> error) {
            invoked = true;
            reportInvokeError(((Integer) error.first).intValue(),
                    (String) error.second);
        }

        @Override
        public void onSuccess(byte[] data) {
            invoked = true;
            onResult(data);
        }
    }

    /** 取结果（原方法 FeatureGroupAdapterDelegate()）：过滤 teeFilterFields。 */
    public static String FeatureGroupAdapterDelegate() throws org.json.JSONException {
        JSONObject cached = RESULT.getAndSet(null);
        if (cached == null) {
            return null;
        }
        JSONObject copy = new JSONObject(cached.toString());
        for (String field : com.jd.stat.security.JdStatConfigFacade.getInstance().d0()) {
            if (copy.has(field)) {
                copy.remove(field);
            }
        }
        return copy.toString();
    }

    /** 用户触摸状态（原方法 FeatureGroupAdapter）：r0 开关 → 1/0/-1。 */
    public static int FeatureGroupAdapter() {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().r0()) {
            return readUserTouched() ? 1 : 0;
        }
        return -1;
    }

    /** 读取并复位触摸标记（原方法 FeatureCollector）。 */
    public static boolean FeatureCollector() {
        boolean value = userTouched;
        userTouched = false;
        return value;
    }

    /** 标记用户触摸（原方法 FeatureProvider）。 */
    public static void FeatureProvider() {
        if (invoked) {
            userTouched = true;
        }
    }

    /** 解析 TEE 结果（原私有方法 FeatureGroupAdapter(byte[])）：JSON 或字符串。 */
    private static Object parseResult(byte[] data) throws Exception {
        try {
            if (data == null) {
                return new JSONObject();
            }
            String text = new String(data);
            try {
                JSONObject json = new JSONObject(text);
                json.put("isUserTouched", FeatureGroupAdapter());
                return json;
            } catch (Throwable unused) {
                return text;
            }
        } catch (Throwable error2) {
            throw new Exception(error2);
        }
    }

    /** 上报 TEE meta（原私有方法 FeatureGroupAdapterDelegate(String)）。 */
    private static void reportMeta(String meta) {
        try {
            if (TextUtils.isEmpty(meta)) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF",
                        "empty meta.");
                return;
            }
            if (!meta.contains("|")) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TEEF",
                        "meta error.");
                return;
            }
            String[] parts = meta.split("\\|");
            if (parts.length != 2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF",
                        "meta error.");
                return;
            }
            String code = parts[0];
            String message = parts[1];
            if ("0xffff000a".equalsIgnoreCase(code)) {
                return;
            }
            report("Tee_Init", com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(
                    "code", code, "message", message));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TEEF", error2);
        }
    }

    /** 上报调用错误（原私有方法 FeatureGroupAdapter(int,String)）。 */
    private static void reportInvokeError(int code, String message) {
        try {
            report("Tee_Invoke", com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(
                    "errorCode", Integer.valueOf(code), "message", message));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TEEF", error2);
        }
    }

    /** 通用上报（原私有方法 FeatureGroupAdapterDelegate(String,Object)）。 */
    private static void report(String event, Object result) {
        try {
            if (TextUtils.isEmpty(event)) {
                return;
            }
            JSONObject json = new JSONObject();
            json.put("eventid", event);
            json.put("result", result);
            json.put("manufacturer", BaseInfoForThird
                    .getDeviceManufacture("com/jd/stat/security/jma/feature/n.a"));
            String model = BaseInfoForThird
                    .getDeviceModel("com/jd/stat/security/jma/feature/n.a");
            json.put("model", model);
            json.put("platform", model);
            json.put("brand", BaseInfoForThird
                    .getDeviceBrand("com/jd/stat/security/jma/feature/n.a"));
            json.put("osversion", Build.VERSION.RELEASE);
            json.put("sdklevel", Build.VERSION.SDK_INT);
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF",
                    "report result:", json);
            JMA.report(com.jd.stat.security.JdStatGlobalContext.field24887, json);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TEEF", error2);
        }
    }

    /** 缓存结果（原私有方法 FeatureGroupAdapter(JSONObject)）。 */
    private static void cache(JSONObject json) {
        RESULT.set(json);
    }

    /** 触发 TEE 调用（原方法 FeatureGroupAdapterDelegate(JSONObject)）。 */
    public static void FeatureGroupAdapterDelegate(JSONObject input) {
        ICcManager manager = com.jd.stat.security.JdStatGlobalContext.d();
        if (manager == null) {
            return;
        }
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().B0()) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF",
                    "tee closed.");
            return;
        }
        if (!manager.isInitSuccess()) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF",
                    "init not success.");
            reportMeta(manager.getTeeMeta());
            return;
        }
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF",
                "start invoke!");
        invoked = false;
        manager.invokeAsync(new TeeCallback(), 196608, null);
    }

    /** 结果处理（原方法 FeatureGroupAdapterDelegate(byte[])）。 */
    public static void FeatureGroupAdapterDelegate(byte[] data) {
        try {
            Object result = parseResult(data);
            if (result instanceof JSONObject) {
                cache((JSONObject) result);
            }
            report("Tee_Invoke", result);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TEEF", error2);
        }
    }
}
