package com.jd.security.jdguard.dynamic;

import com.jd.aips.verify.tracker.VerifyTracker;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 动态上报任务（原混淆类 {@code ns.c}，218 行，extends {@link ps.PeriodicTask}，implements ms.c）。
 *
 * <p>JDG 动态配置执行错误/事件上报器：
 * <ul>
 *   <li>{@link #getInstance()}：单例；</li>
 *   <li>{@link #getError(js.d)}：收集错误码（去重），{@link #perform2()} 周期批量上报；</li>
 *   <li>{@link #reportEVENT_CONFIG_EVENT_(js.e,JSONObject)}：上报 event_config_event_ 执行结果（成功 → 更新时间戳）；</li>
 *   <li>{@link #reportSpecifiedEVENTID(String,JSONObject)}：上报指定 eventId 结果；</li>
 *   <li>{@link #reportMELTDOWN(js.f,vs.a.d)}：上报 meltdown（`__MELTDOWN__`）请求。</li>
 * </ul>
 *
 * <p>开关：`os.a.x()`（dynRptEnable，动态上报）。
 * 周期：默认 60000ms，初始延迟 2s（super(60000L, 2, os.a.P())）。
 * 批量上限：{@link #is()} 中 `size < 100` 且距上次 < 周期。
 * 时间戳 key：`error_rp_l_t`。
 *
 * <p>可读化说明：原字段 field63630/field63631、内部类 a/d/b/C1231c、方法 A~u 已语义化。
 */
public class DynamicReportTask extends ps.PeriodicTask implements ms.c {

    /** 待上报错误码（原 field63630）。 */
    private final List<js.d> errors;

    /** 是否上传中（原 field63631）。 */
    private final AtomicBoolean uploading;

    /** 上报回调（原内部类 a）。 */
    class UploadCallback implements vs.a.d {
        @Override
        public void reportEVENT_CONFIG_EVENT_(int code, JSONObject json) {
            DynamicReportTask.this.s(System.currentTimeMillis());
            DynamicReportTask.this.uploading.set(false);
        }

        @Override
        public void onFailed(String message) {
            DynamicReportTask.this.clearErrors();
            DynamicReportTask.this.s(System.currentTimeMillis());
            DynamicReportTask.this.uploading.set(false);
        }

        @Override
        public void onSuccess(JSONObject json) {
            DynamicReportTask.this.clearErrors();
            DynamicReportTask.this.s(System.currentTimeMillis());
            DynamicReportTask.this.uploading.set(false);
        }
    }

    /** 单例持有（原内部类 d）。 */
    private static final class Holder {
        static final DynamicReportTask INSTANCE = new DynamicReportTask();
    }

    DynamicReportTask() {
        super(60000L, 2, os.EvaEngineContext.report2());
        this.errors = new CopyOnWriteArrayList<>();
        this.uploading = new AtomicBoolean(false);
    }

    /** 清空错误码（原方法 A）。 */
    private void clearErrors() {
        try {
            if (this.errors.isEmpty()) {
                return;
            }
            this.errors.clear();
        } catch (Throwable unused) {
        }
    }

    /** 批量上报错误码（原方法 B）：[{code,msg,other}]。 */
    private void getBatchReport() {
        try {
            JSONArray array = new JSONArray();
            for (int i = 0; i < this.errors.size(); i++) {
                JSONObject item = new JSONObject();
                item.put("code", i + "");
                item.put("msg", this.errors.get(i).a());
                item.put("other", "");
                array.put(i, item);
            }
            vs.a.a(array, 0L, new UploadCallback());
        } catch (Throwable unused) {
            this.uploading.set(false);
        }
    }

    /** 单例（原方法 C）。 */
    public static DynamicReportTask getInstance() {
        return Holder.INSTANCE;
    }

    /** 触发上传（原方法 u）：CAS 防并发。 */
    private void perform() {
        if (this.uploading.compareAndSet(false, true)) {
            getBatchReport();
        }
    }

    /** 上报指定 eventId 结果（原方法 D）。 */
    public void reportSpecifiedEVENTID(String eventId, JSONObject result) {
        try {
            if (os.EvaEngineContext.report4() && result != null && result.length() != 0) {
                vs.a.b request = new vs.a.b();
                request.a(vs.a.f.b("0", eventId));
                request.a(vs.a.f.b("11", new JSONArray()));
                vs.a.e(result, 0L, new C1231c(), request);
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    /** 上报 event_config_event_ 执行结果（原方法 a，ms.c）。 */
    @Override
    public void reportEVENT_CONFIG_EVENT_(js.e event, JSONObject result) {
        try {
            if (os.EvaEngineContext.report4() && result != null && result.length() != 0) {
                vs.a.b request = new vs.a.b();
                request.a(vs.a.f.b("0", event.field60958));
                request.a(vs.a.f.b("11", new JSONArray()));
                vs.a.e(result, 0L, new EventReportCallback(event), request);
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    /** 添加错误码（原方法 d，ms.c）。 */
    @Override
    public boolean getError(js.d error) {
        if (this.errors.contains(error)) {
            return false;
        }
        this.errors.add(error);
        return true;
    }

    /** 上报 meltdown（原方法 g，ms.c）。 */
    @Override
    public void reportMELTDOWN(js.f config, vs.a.d callback) {
        try {
            if (os.EvaEngineContext.report4() && config != null) {
                JSONObject json = new JSONObject();
                json.putOpt("meltTime", Long.valueOf(System.currentTimeMillis()));
                json.putOpt(VerifyTracker.KEY_CAUSE, "by invoke");
                json.putOpt("ext", config.toString());
                vs.a.b request = new vs.a.b();
                request.a(vs.a.f.b("0", "__MELTDOWN__"));
                request.a(vs.a.f.b("11", new JSONArray()));
                vs.a.e(json, 0L, callback, request);
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    /** 是否停止（原方法 l）：!os.a.v()（alertRptEnable 关闭）。 */
    @Override
    protected boolean isStop() {
        return !os.EvaEngineContext.report3();
    }

    /** 周期执行（原方法 m）。 */
    @Override
    protected void perform2() {
        perform();
    }

    /** 时间戳 key（原方法 o）。 */
    @Override
    protected String getTimestampKEY() {
        return "error_rp_l_t";
    }

    /** 是否跳过（原方法 q）：无错误或（距上次 < 周期 且 < 100 条）。 */
    @Override
    protected boolean is() {
        if (this.errors.isEmpty()) {
            return true;
        }
        return System.currentTimeMillis() - n(0L) <= getNumberByLong(60000L)
                && this.errors.size() < 100;
    }

    /** 周期（原方法 t，默认 60000ms）。 */
    @Override
    protected long getNumberByLong(long defaultValue) {
        return defaultValue;
    }

    /** 事件上报回调（原内部类 b）：成功更新 event.field60972 并存入 DynamicEventStore。 */
    class EventReportCallback implements vs.a.d {
        private final js.e event;

        EventReportCallback(js.e event) {
            this.event = event;
        }

        @Override
        public void onSuccess(JSONObject json) {
            this.event.field60972 = System.currentTimeMillis();
            ns.DynamicEventStore.getInstance().putEvent(this.event);
        }

        @Override
        public void onFailed(String message) {
        }

        @Override
        public void reportEVENT_CONFIG_EVENT_(int code, JSONObject json) {
        }
    }

    /** 空回调（原内部类 C1231c）。 */
    class C1231c implements vs.a.d {
        @Override
        public void onFailed(String message) {
        }

        @Override
        public void onSuccess(JSONObject json) {
        }

        @Override
        public void reportEVENT_CONFIG_EVENT_(int code, JSONObject json) {
        }
    }
}
