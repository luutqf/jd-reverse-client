package com.jd.security.ccc;

import androidx.profileinstaller.ProfileVerifier;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jd/security/ccc/v.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onError</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onFinished</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>b</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>newThread</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>c</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>d</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>e</code></td><td>1</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class RunningAppsJsonParser {

    /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
    static volatile boolean field23351 = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static volatile boolean field23352 = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static volatile boolean field23353 = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile long longField = 130000;

    public class CcErrorCallback implements CcInvokeCallback {

        /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
        final /* synthetic */ int field23355;

        public CcErrorCallback(int index) {
            this.field23355 = index;
        }

        @Override // com.jd.security.ccc.CcInvokeCallback
        public void onError(int index, String text) {
            StringBuilder sb2;
            HashMap map = new HashMap(1);
            JSONObject json2 = new JSONObject();
            try {
                json2.put("event", this.field23355);
                json2.put("errorCode", "0x" + Integer.toHexString(index));
                json2.put("message", text);
                json2.put("version", CcManager.getVersion(CcManager.mContext));
                map.put("data", json2.toString());
                if (v.field23353) {
                    JdgEventReporter.getCByString("ccc-runningapps", json2);
                }
                VarSendSysDataInvoker.a(map);
            } catch (Error error11) {
                error = error11;
                sb2 = new StringBuilder("error to get json values: ");
                sb2.append(error.getMessage());
            } catch (Exception error12) {
                error = error12;
                sb2 = new StringBuilder("json exception: ");
                sb2.append(error.getMessage());
            }
        }

        @Override // com.jd.security.ccc.CcInvokeCallback
        public void onFinished(byte[] bytes) {
            StringBuilder sb2;
            HashMap map = new HashMap(1);
            JSONObject json2 = new JSONObject();
            try {
                String text = new String(bytes, StandardCharsets.UTF_8);
                json2.put("event", this.field23355);
                json2.put("result", text);
                json2.put("version", CcManager.getVersion(CcManager.mContext));
                map.put("data", json2.toString());
                if (v.field23353) {
                    JdgEventReporter.getCByString("ccc-runningapps", json2);
                }
                VarSendSysDataInvoker.a(map);
            } catch (Error error11) {
                error = error11;
                sb2 = new StringBuilder("error to get json values: ");
                sb2.append(error.getMessage());
            } catch (Exception error12) {
                error = error12;
                sb2 = new StringBuilder("json exception: ");
                sb2.append(error.getMessage());
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
        static final DelayedTaskExecutor field23356 = new DelayedTaskExecutor(getB());

        private static ScheduledExecutorService getB() {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: com.jd.security.ccc.w
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return v.b.c(runnable);
                }
            });
            scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
            return scheduledThreadPoolExecutor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Thread getCByFinal(Runnable runnable) {
            Thread thread = new Thread(runnable, "ccc-dmp-delayed");
            thread.setDaemon(true);
            return thread;
        }
    }

    public static void getCByFinal(final int index) {
        if (field23351) {
            long value = longField;
            if (value <= 0) {
                return;
            }
            b.field23356.f(value, new Runnable() { // from class: com.jd.security.ccc.u
                @Override // java.lang.Runnable
                public final void run() {
                    v.e(index);
                }
            });
        }
    }

    public static void getDByLong(long value) {
        longField = value;
    }

    public static void getEByInt(int index) {
        if (field23351) {
            CcErrorCallback aVar = new CcErrorCallback(index);
            if (CcManager.isInitSuccessInternal()) {
                CcManager.invokeAsync(aVar, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_NO_PROFILE_EMBEDDED, new byte[0]);
            }
        }
    }
}
