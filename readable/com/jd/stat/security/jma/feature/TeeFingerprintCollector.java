package com.jd.stat.security.jma.feature;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.jd.stat.common.callback.DataCallback;
import com.jd.stat.security.ICcManager;
import com.jd.stat.security.jma.JMA;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * TEE 指纹采集器（原混淆类 {@code com.jd.stat.security.jma.feature.TeeFingerprintCollector}，186 行，TEEF）。
 *
 * <p>通过 CC 安全 SDK（TEE）异步执行命令 `196608`，采集 TEE 环境指纹：
 * <ul>
 *   <li>{@link #FeatureGroupAdapterDelegate(JSONObject)}：主入口——CC 未初始化则上报 `Tee_Init`（meta 解析），
 *       已初始化则 `invokeAsync(command=196608)`；</li>
 *   <li>结果缓存到 {@link #field25085}（AtomicReference），{@link #FeatureGroupAdapterDelegate()} 取出并按配置
 *       `DeviceDynamicFeatureGroup.Q().d0()` 剔除敏感字段；</li>
 *   <li>{@link #FeatureGroupAdapter()}：是否「用户已触摸」（isUserTouched，`DeviceDynamicFeatureGroup.Q().r0()` 开关）；</li>
 *   <li>上报事件：`Tee_Invoke`（结果/错误）、`Tee_Init`（meta/错误码）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field25083/field25084/field25085、内部类 FeatureGroupAdapterDelegate、方法 FeatureGroupAdapterDelegate/FeatureGroupAdapter/FeatureCollector/FeatureProvider 已语义化。

 * <p><FeatureGroupAdapter>版本说明</FeatureGroupAdapter>：本文件为第 203 号早期语义化版本（原类 feature.n），
 * 最新/完整版见 {@code readable/com/jd/stat/security/jma/feature/TeeResultCollector.java}（#396）。
 */
public class TeeFingerprintCollector {

    /** 是否已调用过（原 field25083）。 */
    public static volatile boolean invoked = false;

    /** 用户是否已触摸（原 field25084）。 */
    private static volatile boolean userTouched = false;

    /** 最近一次结果缓存（原 field25085）。 */
    private static final AtomicReference<JSONObject> RESULT_CACHE = new AtomicReference<>();

    /** CC 异步回调（原内部类 FeatureGroupAdapterDelegate）。 */
    static class CcDataCallback implements DataCallback<byte[], Pair<Integer, String>> {
        @Override
        public void onFailed(Pair<Integer, String> pair) {
            invoked = true;
            reportInvokeError(((Integer) pair.first).intValue(), (String) pair.second);
        }

        @Override
        public void onSuccess(byte[] data) {
            invoked = true;
            handleResult(data);
        }
    }

    /** 取出并清理结果（原方法 FeatureGroupAdapterDelegate()）。 */
    public static String FeatureGroupAdapterDelegate() throws JSONException {
        JSONObject cached = RESULT_CACHE.getAndSet(null);
        if (cached == null) {
            return null;
        }
        JSONObject copy = new JSONObject(cached.toString());
        for (String key : com.jd.stat.security.JdStatConfigFacade.getInstance().d0()) {
            if (copy.has(key)) {
                copy.remove(key);
            }
        }
        return copy.toString();
    }

    /** 是否用户已触摸（原方法 FeatureGroupAdapter()）：开关 `DeviceDynamicFeatureGroup.Q().r0()` 关闭时返回 -1。 */
    public static int FeatureGroupAdapter() {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().r0()) {
            return FeatureCollector() ? 1 : 0;
        }
        return -1;
    }

    /** 读取并重置「已触摸」标记（原方法 FeatureCollector()）。 */
    public static boolean FeatureCollector() {
        boolean value = userTouched;
        userTouched = false;
        return value;
    }

    /** 标记已触摸（原方法 FeatureProvider()）。 */
    public static void FeatureProvider() {
        if (invoked) {
            userTouched = true;
        }
    }

    /** 解析 CC 返回字节（原私有方法 FeatureGroupAdapter(byte[])）。 */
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

    /** 解析 CC meta（原私有方法 FeatureGroupAdapterDelegate(String)）：格式 `code|message`。 */
    private static void reportMeta(String meta) {
        try {
            if (TextUtils.isEmpty(meta)) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF", "empty meta.");
                return;
            }
            if (!meta.contains("|")) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TEEF", "meta error.");
                return;
            }
            String[] parts = meta.split("\\|");
            if (parts.length != 2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF", "meta error.");
                return;
            }
            String code = parts[0];
            String message = parts[1];
            if ("0xffff000a".equalsIgnoreCase(code)) {
                return;
            }
            reportEvent("Tee_Init",
                    com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING("code", code, "message", message));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TEEF", error2);
        }
    }

    /** 上报调用错误（原私有方法 FeatureGroupAdapter(int,String)）。 */
    private static void reportInvokeError(int errorCode, String message) {
        try {
            reportEvent("Tee_Invoke",
                    com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING("errorCode", Integer.valueOf(errorCode),
                            "message", message));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TEEF", error2);
        }
    }

    /** 上报事件（原私有方法 FeatureGroupAdapterDelegate(String,Object)）。 */
    private static void reportEvent(String eventId, Object result) {
        try {
            if (TextUtils.isEmpty(eventId)) {
                return;
            }
            JSONObject json = new JSONObject();
            json.put("eventid", eventId);
            json.put("result", result);
            json.put("manufacturer", BaseInfoForThird.getDeviceManufacture(
                    "com/jd/stat/security/jma/feature/n.a"));
            String model = BaseInfoForThird.getDeviceModel(
                    "com/jd/stat/security/jma/feature/n.a");
            json.put("model", model);
            json.put("platform", model);
            json.put("brand", BaseInfoForThird.getDeviceBrand(
                    "com/jd/stat/security/jma/feature/n.a"));
            json.put("osversion", Build.VERSION.RELEASE);
            json.put("sdklevel", Build.VERSION.SDK_INT);
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF", "report result:", json);
            JMA.report(com.jd.stat.security.JdStatGlobalContext.field24887, json);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TEEF", error2);
        }
    }

    /** 缓存结果（原私有方法 FeatureGroupAdapter(JSONObject)）。 */
    private static void cacheResult(JSONObject json) {
        RESULT_CACHE.set(json);
    }

    /** 主入口：触发 TEE 采集（原方法 FeatureGroupAdapterDelegate(JSONObject)）。 */
    public static void FeatureGroupAdapterDelegate(JSONObject params) {
        ICcManager ccManager = com.jd.stat.security.JdStatGlobalContext.d();
        if (ccManager == null) {
            return;
        }
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().B0()) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF", "tee closed.");
            return;
        }
        if (!ccManager.isInitSuccess()) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF", "init not success.");
            reportMeta(ccManager.getTeeMeta());
        } else {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TEEF", "start invoke!");
            invoked = false;
            ccManager.invokeAsync(new CcDataCallback(), 196608, null);
        }
    }

    /** 处理 CC 返回字节（原方法 FeatureGroupAdapterDelegate(byte[])）。 */
    public static void handleResult(byte[] data) {
        try {
            Object parsed = parseResult(data);
            if (parsed instanceof JSONObject) {
                cacheResult((JSONObject) parsed);
            }
            reportEvent("Tee_Invoke", parsed);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TEEF", error2);
        }
    }
}
