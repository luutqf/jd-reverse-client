package com.jd.security.ccc;

import com.jingdong.sdk.baseinfo.BaseInfo;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jd/security/ccc/a0.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>CcErrorCallback</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onFailed</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>CcErrorCallback</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>b</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>c</code></td><td>2</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
class JdgEventReporter {

    public class CcErrorCallback implements vs.a.d {

        /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
        final /* synthetic */ String field23328;

        public CcErrorCallback(String text) {
            this.field23328 = text;
        }

        @Override // vs.a.d
        public void CcErrorCallback(int index, JSONObject json2) {
            StringBuilder sb2 = new StringBuilder("JDGuard report degraded, event: ");
            sb2.append(this.field23328);
            sb2.append(", code: ");
            sb2.append(index);
        }

        @Override // vs.a.d
        public void onFailed(String text) {
            StringBuilder sb2 = new StringBuilder("JDGuard report failed, event: ");
            sb2.append(this.field23328);
            sb2.append(", message: ");
            sb2.append(text);
        }

        @Override // vs.a.d
        public void onSuccess(JSONObject json2) {
            new StringBuilder("JDGuard report succeeded, event: ").append(this.field23328);
        }
    }

    private static void CcErrorCallback(JSONObject json2) {
        if (json2 == null) {
            return;
        }
        try {
            json2.put("oaid", getB());
        } catch (Exception error11) {
            new StringBuilder("JDGuard report: failed to attach oaid: ").append(error11.getMessage());
        }
    }

    private static String getB() {
        try {
            String oaid = BaseInfo.getOAID();
            return oaid == null ? "" : oaid;
        } catch (Throwable error2) {
            new StringBuilder("JDGuard report: oaid unavailable: ").append(error2.getMessage());
            return "";
        }
    }

    public static void getCByString(String text, JSONObject json2) {
        try {
            if (!os.a.x()) {
                new StringBuilder("JDGuard report skipped: dyn report disabled, event: ").append(text);
                return;
            }
            gs.b.f fVarY = os.a.Y();
            if (fVarY != null && fVarY.isXTime()) {
                new StringBuilder("JDGuard report skipped: xtime window active, event: ").append(text);
                return;
            }
            vs.a.b bVar = new vs.a.b();
            bVar.a(vs.a.f.b("0", text));
            CcErrorCallback(json2);
            vs.a.e(json2, 0L, new CcErrorCallback(text), bVar);
        } catch (Throwable error2) {
            StringBuilder sb2 = new StringBuilder("JDGuard report unavailable, event: ");
            sb2.append(text);
            sb2.append(", error: ");
            sb2.append(error2.getMessage());
        }
    }
}
