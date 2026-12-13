package com.jd.security.jdguard.env;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 环境扫描结果上报器（原混淆类 {@code zs.b0}，86 行，implements qs.e）。
 *
 * <p>JDG EVA 环境扫描（zs.a0）的**结果回调上报**：
 * <ul>
 *   <li>实现 qs.e：`getResult(code, message, duration)` 收到扫描结果（message=JSON 串）；</li>
 *   <li>构造上报请求：
 *     <pre>
 *     JSON 数组 requestTypes：
 *       ts.c.d()       → 加 UMT（"umt"）
 *       !os.a.i0()     → 加 SRVTK（"svrtk"）
 *     vs.a.b 请求：f("0", eventId) + f("11", requestTypes)
 *     vs.a.e(result, 0, callback, request)
 *     </pre>
 *   </li>
 *   <li>回调转发到 EnvironmentScanTask（a0.W()）：
 *     onSuccess → d0(json)；onFailed → b0(str)；getResult(code,json) → c0()；</li>
 *   <li>equals 按 eventId 判等（便于扫描任务列表去重）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field75264、内部类 a、方法 a/b/equals/onFailed 已语义化。
 */
public class EnvironmentResultReporter implements qs.e {

    /** 事件 ID（原 field75264）。 */
    private String eventId;

    /** 上报回调（原内部类 a）。 */
    class UploadCallback implements vs.a.d {
        @Override
        public void getResult(int code, JSONObject json) {
            EnvironmentScanTask task = EnvironmentScanTask.getInstance();
            if (task != null) {
                task.c0();
            }
        }

        @Override
        public void onFailed(String message) {
            EnvironmentScanTask task = EnvironmentScanTask.getInstance();
            if (task != null) {
                task.b0(message);
            }
        }

        @Override
        public void onSuccess(JSONObject json) {
            EnvironmentScanTask task = EnvironmentScanTask.getInstance();
            if (task != null) {
                task.d0(json);
            }
        }
    }

    /** 扫描结果回调（原方法 getResult(int,String,long)）：组装上报。 */
    @Override
    public void getResult(int code, String message, long duration) {
        if (TextUtils.isEmpty(message)) {
            return;
        }
        try {
            JSONObject result = new JSONObject(message);
            JSONArray requestTypes = new JSONArray();
            if (ts.UmidManager.d()) {
                requestTypes.put(vs.EvaNetClient.EvaDataType.UMT.getVal());
            }
            if (!os.EvaEngineContext.index0()) {
                requestTypes.put(vs.EvaNetClient.EvaDataType.SRVTK.getVal());
            }
            vs.a.b request = new vs.a.b();
            request.a(vs.a.f.b("0", this.eventId));
            request.a(vs.a.f.b("11", requestTypes));
            vs.a.e(result, 0L, new UploadCallback(), request);
            EnvironmentScanTask.getInstance().G(this);
        } catch (Throwable unused) {
        }
    }

    /** 事件 ID（原方法 b）。 */
    public String getEventID() {
        return this.eventId;
    }

    /** 按 eventId 判等（原方法 equals）。 */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof EnvironmentResultReporter) {
            EnvironmentResultReporter other = (EnvironmentResultReporter) obj;
            if (!TextUtils.isEmpty(other.eventId) && !TextUtils.isEmpty(this.eventId)) {
                if (TextUtils.equals(other.eventId, this.eventId)) {
                    return true;
                }
                return super.equals(obj);
            }
        }
        return false;
    }

    @Override
    public void onFailed(int code, String message) {
    }
}
