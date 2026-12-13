package com.jd.security.jdguard.dynamic;

import com.jd.aips.verify.tracker.VerifyTracker;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import com.jd.security.jdguard.config.InvokeConfig;
import org.json.JSONArray;
import org.json.JSONObject;
import com.jd.security.jdguard.provider.PeriodicTask;

/**
 * JEN 事件上报客户端（原混淆类 {@code ns.c}，实现 {@code ms.c}，继承 {@link ps.PeriodicTask}）。
 *
 * <p>职责：
 * <ul>
 *   <li>{@link #reportJENEvent(String, JSONObject)}：上报一条 JEN 事件（外层字段 "0"=key、"11"=[]）；</li>
 *   <li>{@link #reportJSEEvent(js.e, JSONObject)}：上报 js.e 关联事件；</li>
 *   <li>{@link #reportMELTDOWN(js.f, vs.JdgReportNetty.ReportCallback)}：上报 meltdown（"__MELTDOWN__"）；</li>
 *   <li>{@link #collectReport(js.d)}：收集待上报错误，周期批量上报（{@link #getBatchReportReport()}）。</li>
 * </ul>
 *
 * <p>开关：`os.a.x()`（dynRptEnable）控制事件上报；`os.a.v()`（alertRptEnable）控制错误批量上报；
 * 批量条件：待上报数 ≥100 或距上次 >60s。
 *
 * <p>可读化说明：原字段 field63630/field63631、方法 A/B/C/u/D/a/d/g/l/m/o/q/t 已语义化。

 * <p><b>版本说明</b>：本文件为第 68 号早期语义化版本（原类 ns.c），
 * 最新/完整版见 {@code readable/ns/DynamicReportTask.java}（#262）。
 */
public class JenReportClient extends ps.i implements ms.c {

    /** 待上报错误列表（原 field63630）。 */
    private List<js.d> pendingErrors;

    /** 是否正在批量上报（原 field63631）。 */
    private AtomicBoolean reporting;

    /** 批量上报回调（原内部类 ns.c$a）。 */
    class BatchCallback implements vs.JdgReportNetty.ReportCallback {
        @Override
        public void reportJSEEvent(int code, JSONObject json) {
            JenReportClient.this.s(System.currentTimeMillis());
            JenReportClient.this.reporting.set(false);
        }

        @Override
        public void onFailed(String message) {
            JenReportClient.this.A();
            JenReportClient.this.s(System.currentTimeMillis());
            JenReportClient.this.reporting.set(false);
        }

        @Override
        public void onSuccess(JSONObject json) {
            JenReportClient.this.A();
            JenReportClient.this.s(System.currentTimeMillis());
            JenReportClient.this.reporting.set(false);
        }
    }

    /** 单例持有者（原内部类 ns.c$d）。 */
    private static final class Holder {
        static final JenReportClient INSTANCE = new JenReportClient();
    }

    JenReportClient() {
        super(60000L, 2, os.JdGuardManager.report2());
        this.pendingErrors = new CopyOnWriteArrayList<>();
        this.reporting = new AtomicBoolean(false);
    }

    /** 清空待上报列表（原方法 A）。 */
    private void reportList() {
        try {
            if (this.pendingErrors.isEmpty()) {
                return;
            }
            this.pendingErrors.clear();
        } catch (Throwable unused) {
        }
    }

    /** 批量上报待上报错误（原方法 B）。 */
    private void getBatchReportReport() {
        try {
            JSONArray array = new JSONArray();
            for (int i = 0; i < this.pendingErrors.size(); i++) {
                JSONObject item = new JSONObject();
                item.put("code", i + "");
                item.put("msg", this.pendingErrors.get(i).a());
                item.put("other", "");
                array.put(i, item);
            }
            vs.JdgReportNetty.reportAlert(array, 0L, new BatchCallback());
        } catch (Throwable unused) {
            this.reporting.set(false);
        }
    }

    /** 单例（原方法 C）。 */
    public static JenReportClient getInstance() {
        return Holder.INSTANCE;
    }

    /** 触发批量上报（原方法 u）。 */
    private void getBatchReport() {
        if (this.reporting.compareAndSet(false, true)) {
            getBatchReportReport();
        }
    }

    /** 上报单条 JEN 事件（原方法 D）。 */
    public void reportJENEvent(String key, JSONObject payload) {
        try {
            if (os.JdGuardManager.report5() && payload != null && payload.length() != 0) {
                vs.JdgReportNetty.PendingQueue queue = new vs.JdgReportNetty.PendingQueue();
                queue.add(vs.JdgReportNetty.DedupPair.b("0", key));
                queue.add(vs.JdgReportNetty.DedupPair.b("11", new JSONArray()));
                vs.JdgReportNetty.reportWithQueue(payload, 0L, new NoopCallback(), queue);
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    /** 上报 js.e 关联事件（原方法 reportJSEEvent(js.e, JSONObject)）。 */
    @Override
    public void reportJSEEvent(js.e event, JSONObject payload) {
        try {
            if (os.JdGuardManager.report5() && payload != null && payload.length() != 0) {
                vs.JdgReportNetty.PendingQueue queue = new vs.JdgReportNetty.PendingQueue();
                queue.add(vs.JdgReportNetty.DedupPair.b("0", event.field60958));
                queue.add(vs.JdgReportNetty.DedupPair.b("11", new JSONArray()));
                vs.JdgReportNetty.reportWithQueue(payload, 0L, new EventCallback(event), queue);
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    /** 收集待上报错误（原方法 d）。 */
    @Override
    public boolean collectReport(js.d error) {
        if (this.pendingErrors.contains(error)) {
            return false;
        }
        this.pendingErrors.add(error);
        return true;
    }

    /** 上报 meltdown（原方法 g）。 */
    @Override
    public void reportMELTDOWN(js.f meltdown, vs.JdgReportNetty.ReportCallback callback) {
        try {
            if (os.JdGuardManager.report5() && meltdown != null) {
                JSONObject payload = new JSONObject();
                payload.putOpt("meltTime", Long.valueOf(System.currentTimeMillis()));
                payload.putOpt(VerifyTracker.KEY_CAUSE, "by invoke");
                payload.putOpt("ext", meltdown.toString());
                vs.JdgReportNetty.PendingQueue queue = new vs.JdgReportNetty.PendingQueue();
                queue.add(vs.JdgReportNetty.DedupPair.b("0", "__MELTDOWN__"));
                queue.add(vs.JdgReportNetty.DedupPair.b("11", new JSONArray()));
                vs.JdgReportNetty.reportWithQueue(payload, 0L, callback, queue);
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    /** 是否禁用（原方法 l）：仅 alertRptEnable 开启时工作。 */
    @Override
    protected boolean is() {
        return !os.JdGuardManager.report4();
    }

    /** 周期任务体（原方法 m）。 */
    @Override
    protected void getTask() {
        getBatchReport();
    }

    @Override
    protected String getO() {
        return "error_rp_l_t";
    }

    /** 是否跳过本次（原方法 q）：空列表 / 未到 100 条且未超 60s。 */
    @Override
    protected boolean is2() {
        if (this.pendingErrors.isEmpty()) {
            return true;
        }
        return System.currentTimeMillis() - n(0L) <= getTByLong(60000L) && this.pendingErrors.size() < 100;
    }

    @Override
    protected long getTByLong(long defaultValue) {
        return defaultValue;
    }

    /** js.e 事件上报回调（原内部类 ns.c$b）。 */
    class EventCallback implements vs.JdgReportNetty.ReportCallback {
        final js.e event;

        EventCallback(js.e event) {
            this.event = event;
        }

        @Override
        public void onSuccess(JSONObject json) {
            this.event.field60972 = System.currentTimeMillis();
            ns.d.i().A(this.event);
        }

        @Override
        public void onFailed(String message) {
        }

        @Override
        public void reportJSEEvent(int code, JSONObject json) {
        }
    }

    /** 空回调（原内部类 ns.c$c）。 */
    class NoopCallback implements vs.JdgReportNetty.ReportCallback {
        @Override
        public void onFailed(String message) {
        }

        @Override
        public void onSuccess(JSONObject json) {
        }

        @Override
        public void reportJSEEvent(int code, JSONObject json) {
        }
    }
}
