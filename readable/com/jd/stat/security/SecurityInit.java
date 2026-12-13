package com.jd.stat.security;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.jd.stat.IMobileConfig;
import com.jd.stat.common.DeviceFingerprint;
import com.jd.stat.common.MonitorService;
import com.jd.stat.common.callback.DataCallback;
import com.jd.stat.common.callback.JmaCallback;
import com.jd.stat.common.ScreenShotListenManager;
import com.jd.stat.security.jma.JMA;
import com.jd.stat.security.jma.feature.CollectionFieldHandler;
import com.jd.stat.security.jma.feature.CollectionFieldManager;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleOption;
import com.taro.core.react.devsupport.StackTraceHelper;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JD Stat SDK 初始化入口（原混淆类 {@code com.jd.stat.security.SecurityInit}）。
 *
 * <p>初始化流程：
 * <ol>
 *   <li>{@link #init(Context, String, TrackBaseData, JmaCallback)}：
 *       仅执行一次（{@code initialized}），记录 {@link #sdkInitTime}；</li>
 *   <li><b>normalInit</b>（主线程快路径）：注入 appkey/context/debug/TrackBaseData；</li>
 *   <li><b>subThreadInit</b>（异步）：设备采集 → ATF 指纹 → 规则 → 存储 → 上报频率初始化 →
 *       appid 校验（{@code b.a}）→ 300ms 后回调；</li>
 *   <li>初始化结果以 `initialization` 事件上报（statuscode/stacktrace/agreePP）。</li>
 * </ol>
 *
 * <p>可读化说明：原字段 field24860、内部类 AtMon/b、方法 AtMon~ErrorReportBridge 已语义化。
 */
public class SecurityInit {

    /** 是否已初始化（原 field24860）。 */
    private static boolean initialized = false;

    /** SDK 初始化时间（原 sdkInitTime）。 */
    public static volatile long sdkInitTime;

    /** appid 校验回调（原内部类 AtMon）。 */
    class AppIdCheckCallback implements DataCallback<Integer, Integer> {
        final String stack;
        final JmaCallback callback;

        AppIdCheckCallback(String stack, JmaCallback callback) {
            this.stack = stack;
            this.callback = callback;
        }

        @Override
        public void onFailed(Integer code) {
            int status = code.intValue() < 0 ? 102 : code.intValue();
            reportInitEvent(status, this.stack);
            if (this.callback != null) {
                this.callback.onCheckAppIdResult("101");
            }
        }

        @Override
        public void onSuccess(Integer code) {
            reportInitEvent(code.intValue(), this.stack);
            if (this.callback != null) {
                this.callback.onCheckAppIdResult("100");
            }
        }
    }

    /** 启动 Activity 监听回调（原内部类 b）。 */
    class LaunchMonitorCallback implements w.c {
        final Context context;

        LaunchMonitorCallback(Context context) {
            this.context = context;
        }

        @Override
        public void AtMon() {
            Class<? extends Activity> activityClass = com.jd.stat.common.ActivityLifecycleCallbacksDelegate.b(this.context).c();
            w.a(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH)
                    .format(Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime()),
                    activityClass == null ? "" : activityClass.getName());
        }
    }

    /** 调用栈字符串（原方法 AtMon()）。 */
    private static String stackTrace() {
        StackTraceElement[] stack = new Throwable().getStackTrace();
        StringBuilder sb = new StringBuilder();
        if (stack.length > 1) {
            for (int i = 1; i < stack.length; i++) {
                StackTraceElement element = stack[i];
                sb.append(element.getClassName() + "|" + element.getMethodName());
                if (i == Math.min(stack.length - 1, 3)) {
                    break;
                }
                sb.append("|");
            }
        }
        return sb.toString();
    }

    /** 上报初始化事件（原方法 CollectRule(int,String)）。 */
    private static void reportInitEvent(int statusCode, String stack) {
        try {
            com.jd.stat.common.utils.JdStatLogger.b("reportInitializationEvent", "statusCode=" + statusCode);
            JMA.report(JdStatGlobalContext.ctx, buildInitEvent(statusCode, stack));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("bot", "TokenSender reportEvent error:" + error2.getMessage());
        }
    }

    @Deprecated
    public static String[] getInitAbnormal() {
        return new String[]{"", ""};
    }

    /** 线程池（原方法 getThreadPool）。 */
    public static ExecutorService getThreadPool() {
        return com.jd.stat.network.b.b().a();
    }

    /** 初始化入口（原方法 init）。 */
    public static synchronized void init(final Context context, String appKey,
                                         TrackBaseData trackBaseData, JmaCallback callback) {
        if (!initialized) {
            initialized = true;
            try {
                if (sdkInitTime == 0) {
                    sdkInitTime = System.currentTimeMillis();
                }
                normalInit(context, appKey, trackBaseData);
                submitSubThreadInit(context, appKey, trackBaseData, new Runnable() {
                    @Override
                    public void run() {
                        onInitComplete(context);
                    }
                }, callback);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecurityInit", error2);
            }
        }
    }

    /** 子进程初始化（原方法 initInChildProcess）。 */
    public static synchronized void initInChildProcess(Context context) {
        JdStatGlobalContext.a(context);
    }

    /** 注入 CcManager（原方法 setCcManager）。 */
    public static void setCcManager(ICcManager manager) {
        JdStatGlobalContext.a(manager);
    }

    /** 注入 IMobileConfig（原方法 setMobileConfigImplementation）。 */
    public static void setMobileConfigImplementation(IMobileConfig config) {
        JdStatGlobalContext.a(config);
    }

    /** 构建初始化事件（原方法 b(int,String)）。 */
    private static JSONObject buildInitEvent(int statusCode, String stack) throws JSONException {
        JSONObject json = new JSONObject();
        json.put("extkey", JdStatGlobalContext.h());
        json.put("eventid", "initialization");
        json.put(StackTraceHelper.STACK_KEY, stack);
        json.put("packageName", JdStatGlobalContext.ctx.getPackageName());
        json.put("appid", JdStatGlobalContext.c());
        json.put("agreePP", JdStatGlobalContext.is2() ? 1 : 0);
        json.put("statuscode", statusCode);
        return json;
    }

    /** 是否需要启动监控（bwzi/bazs 字段）（原方法 ErrorReportBridge）。 */
    private static boolean needLaunchCheck() {
        String[] fields = {"bwzi", "bazs"};
        for (int i = 0; i < 2; i++) {
            if (CollectionFieldManager.b(CollectionFieldManager.ReportType.ALTER, fields[i])) {
                return true;
            }
        }
        return false;
    }

    /** 初始化完成回调（原方法 AtMon(Context)）。 */
    private static void onInitComplete(Context context) {
        try {
            MonitorService.g().b(context);
            registerLaunchMonitor(context);
            com.jd.stat.a.a();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecurityInit", error2);
        }
    }

    /** 检查端 AI 配置（原方法 b()）。 */
    private static void checkEndAiConfig() {
        try {
            if (BypassLaunchConfig.d() || !com.jd.stat.security.JdStatConfigFacade.getInstance().t()) {
                return;
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecurityInit", "checkEndAIConfig");
            JMA.getCustomCtrl(new String[]{JDRiskHandleOption.SOURCE_ENDAI});
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SecurityInit",
                    "checkEndAIConfig error=" + error2.getMessage());
        }
    }

    /** 是否已初始化（原方法 CollectRule()）。 */
    protected static boolean CollectRule() {
        return initialized;
    }

    /** 初始化配置（CCF 拉取/离线）（原方法 AtMon(Context, TrackBaseData)）。 */
    private static void initConfig(Context context, TrackBaseData trackBaseData) {
        try {
            if (BypassLaunchConfig.d()) {
                if (BypassLaunchConfig.c()) {
                    com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecurityInit",
                            "initConfig ccfOffline by mPass");
                    return;
                }
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecurityInit",
                        "initConfig ccfRequest by mPass");
                if (trackBaseData.useRemoteConfig()) {
                    SdkRemoteConfig.c().a((SdkRemoteConfig.ConfigListener) null);
                    return;
                }
                SdkRemoteConfig.c().a(false);
                return;
            }
            if (SdkRemoteConfig.c().e()) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecurityInit",
                        "initConfig ccfOffline by bypassinfo");
                TrackConfigManager.a().b();
            } else {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecurityInit",
                        "initConfig ccfRequest by bypassinfo");
                if (trackBaseData.useRemoteConfig()) {
                    SdkRemoteConfig.c().a((SdkRemoteConfig.ConfigListener) null);
                } else {
                    SdkRemoteConfig.c().a(false);
                }
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecurityInit", "initConfig checkEndAIConfig");
            checkEndAiConfig();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SecurityInit",
                    "initConfig error=" + error2.getMessage());
        }
    }

    /** 注册启动监控（原方法 b(Context)）。 */
    private static void registerLaunchMonitor(Context context) {
        if (context != null && needLaunchCheck()) {
            w.a(new LaunchMonitorCallback(context));
        }
    }

    /** 子线程初始化（原方法 AtMon(Context, TrackBaseData, String, JmaCallback, Runnable)）。 */
    private static void runSubThreadInit(Context context, TrackBaseData trackBaseData,
                                         String appKey, JmaCallback callback, Runnable runnable) {
        try {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecurityInit",
                    "SecurityInit.init subThreadInit start");
            com.jd.stat.common.ActivityLifecycleCallbacksDelegate.b(context).m();
            initConfig(context, trackBaseData);
            DeviceFingerprint.get(context);
            CollectionFieldHandler.a();
            com.jd.stat.rules.h.b().d();
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecurityInit",
                    "SecurityInit.init subThreadInit initStorage");
            w.A();
            com.jd.stat.security.jma.send.SendController.a();
            if (!JdStatGlobalContext.a("kuuc")) {
                com.jd.stat.common.ClipboardMonitor.registerListener(context);
            }
            String stack = stackTrace();
            if (appKey == null || appKey.length() == 0) {
                reportInitEvent(101, stack);
                if (callback != null) {
                    callback.onCheckAppIdResult("101");
                }
            } else {
                com.jd.stat.security.BridgeCall.a(context, new AppIdCheckCallback(stack, callback));
            }
            postDelayed(runnable, 300L);
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecurityInit",
                    "SecurityInit.init subThreadInit end");
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecurityInit", error2);
        }
    }

    /** 主线程快路径初始化（原方法 AtMon(Context, String, TrackBaseData)）。 */
    private static void normalInit(Context context, String appKey, TrackBaseData trackBaseData) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a(trackBaseData.isEnableLog());
            if (trackBaseData.isLogS()) {
                com.jd.stat.common.utils.JdStatLogger.b(trackBaseData.isLogS());
            }
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecurityInit",
                    "SecurityInit.init normalInit start");
            JdStatGlobalContext.b(appKey);
            JdStatGlobalContext.a(context);
            JdStatGlobalContext.a(trackBaseData.isDebug());
            JdStatGlobalContext.a(trackBaseData);
            com.jd.stat.common.ActivityLifecycleCallbacksDelegate.b(context).a(JdStatGlobalContext.app);
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecurityInit",
                    "SecurityInit.init normalInit end");
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SecurityInit", error2);
        }
    }

    /** 提交子线程初始化（原方法 AtMon(Context, String, TrackBaseData, Runnable, JmaCallback)）。 */
    private static void submitSubThreadInit(final Context context, final String appKey,
                                            final TrackBaseData trackBaseData, final Runnable runnable,
                                            final JmaCallback callback) {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecurityInit",
                "SecurityInit.init subThreadInit called");
        com.jd.stat.network.b.b().a(new Runnable() {
            @Override
            public void run() {
                runSubThreadInit(context, trackBaseData, appKey, callback, runnable);
            }
        });
    }

    /** 主线程延迟执行（原方法 AtMon(Runnable,long)）。 */
    private static void postDelayed(Runnable runnable, long delayMs) {
        new Handler(Looper.getMainLooper()).postDelayed(runnable, delayMs);
    }
}
