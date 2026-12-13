package com.jd.security.jdguard.env;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.UserHandle;
import android.text.TextUtils;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * 页面跳转上报器（原混淆类 {@code zs.r0}，366 行）。
 *
 * <p>JDG EVA 的**页面跳转/来源追踪**（JEN 通道）：
 * <ul>
 *   <li>{@link #report(String,Activity)} / {@link #report2(String,Activity,Application)}：延迟 3s 采集后上报；</li>
 *   <li>采集项：launchedFrom（启动来源包）、recentTasks（最近任务）、referrer（Activity.mReferrer）；</li>
 *   <li>{@link #report(...)}：场景配置可用时立即上报（sendEvent），否则入队（≤50 条、TTL 10min）；</li>
 *   <li>{@link #flush()}：队列 flush（60s 定时 scheduleFlush）；</li>
 *   <li>通道：`ns.DynamicReportTask.getInstance().reportSpecifiedEVENTID("SAndroid_" + page, payload2)`（JEN）。</li>
 * </ul>
 *
 * <h3>请求载荷</h3>
 * <pre>
 * payload1 = {"0":page,"1":"android","2":appVersion,"3":recentTasks,"4":referrer,"5":now}
 * payload2 = {"0":is.d.b("SAndroid_"+page,{}),"1":os.a.X(),"2":launchedFrom,
 *             "3":"JEN","4":a0.W().s0(),"5":payload1}
 * </pre>
 *
 * <p>可读化说明：原字段 field75361…field75372、内部类 a/b/c/d、方法 e~t 已语义化。
 */
public class PageJumpReporter {

    /** 待上报队列（原 field75361）。 */
    private static final Queue<PageJump> PENDING = new ConcurrentLinkedQueue<>();

    /** flush 中标记（原 field75362）。 */
    private static final AtomicBoolean FLUSHING = new AtomicBoolean(false);

    /** 定时 flush 标记（原 field75363）。 */
    private static final AtomicBoolean TIMER_ARMED = new AtomicBoolean(false);

    /** 延迟采集任务（原内部类 a/b）。 */
    static class DelayedCollectTask implements Runnable {
        private final WeakReference<Activity> activityRef;
        private final String page;

        DelayedCollectTask(WeakReference<Activity> activityRef, String page) {
            this.activityRef = activityRef;
            this.page = page;
        }

        @Override
        public void run() {
            try {
                String[] info = collect(this.activityRef);
                report(this.page, info[0], info[1], info[2]);
            } catch (Throwable unused) {
            }
        }
    }

    /** 定时 flush 任务（原内部类 c）。 */
    static class FlushTask implements Runnable {
        @Override
        public void run() {
            TIMER_ARMED.set(false);
            try {
                flush();
            } catch (Throwable unused) {
            }
        }
    }

    /** 待上报项（原内部类 d）。 */
    private static class PageJump {
        final String page;
        final String launchedFrom;
        final String recentTasks;
        final String referrer;
        final long timestamp = System.currentTimeMillis();

        PageJump(String page, String launchedFrom, String recentTasks, String referrer) {
            this.page = page;
            this.launchedFrom = launchedFrom;
            this.recentTasks = recentTasks;
            this.referrer = referrer;
        }
    }

    /** 场景配置可用（原私有方法 n）。 */
    private static boolean sceneConfigAvailable() {
        try {
            ys.ScannerContext ctx = EnvironmentScanTask.getInstance().getEngineState();
            return ctx != null && ctx.params != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 立即上报（原私有方法 e）：JEN 通道。 */
    private static boolean sendEvent(String page, String launchedFrom,
                                     String recentTasks, String referrer) {
        try {
            ys.ScannerContext ctx = EnvironmentScanTask.getInstance().getEngineState();
            if (ctx == null || ctx.params == null) {
                return false;
            }
            boolean enabled = false;
            if (ctx.params instanceof us.SceneConfig) {
                us.SceneConfig config = (us.SceneConfig) ctx.params;
                if (!config.o("fzb")) {
                    return false;
                }
                if (config.s("fzb", false)) {
                    enabled = config.r("fzb", "er", false);
                }
            }
            if (!enabled) {
                return true;
            }
            String eventId = "SAndroid_" + page;
            JSONObject payload1 = new JSONObject();
            payload1.put("0", page);
            payload1.put("1", "android");
            payload1.put("2", BaseInfo.getAppVersionName());
            payload1.put("3", recentTasks);
            payload1.put("4", referrer);
            payload1.put("5", System.currentTimeMillis());
            JSONObject payload2 = new JSONObject();
            payload2.put("0", is.d.b(eventId, new JSONObject()));
            payload2.put("1", os.EvaEngineContext.getSDKUUID());
            payload2.put("2", launchedFrom);
            payload2.put("3", "JEN");
            payload2.put("4", EnvironmentScanTask.getInstance().s0());
            payload2.put("5", payload1);
            ns.DynamicReportTask.getInstance().reportSpecifiedEVENTID(eventId, payload2);
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /** 入队（原私有方法 f）：清过期 + 上限 50。 */
    private static void enqueue(String page, String launchedFrom,
                                String recentTasks, String referrer) {
        long now = System.currentTimeMillis();
        while (true) {
            PageJump head = PENDING.peek();
            if (head == null || now - head.timestamp <= 600000) {
                break;
            }
            PENDING.poll();
        }
        while (PENDING.size() >= 50) {
            PENDING.poll();
        }
        PENDING.offer(new PageJump(page, launchedFrom, recentTasks, referrer));
    }

    /** flush 队列（原私有方法 g）。 */
    private static void flush() {
        if (!FLUSHING.compareAndSet(false, true)) {
            return;
        }
        try {
            long now = System.currentTimeMillis();
            while (true) {
                PageJump jump = PENDING.poll();
                if (jump == null) {
                    break;
                }
                boolean expired = now - jump.timestamp > 600000;
                boolean sent = !sceneConfigAvailable()
                        || sendEvent(jump.page, jump.launchedFrom,
                        jump.recentTasks, jump.referrer);
                if (!expired && !sent) {
                    PENDING.offer(jump);
                    break;
                }
            }
        } catch (Throwable error2) {
            FLUSHING.set(false);
            throw error2;
        }
        FLUSHING.set(false);
        scheduleFlush();
    }

    /** 最近任务包名（原私有方法 h，Android<28）。 */
    private static String recentTasksLegacy(Context context, int max, int flags) {
        if (context == null || Build.VERSION.SDK_INT >= 28) {
            return "";
        }
        StringBuffer sb = new StringBuffer();
        try {
            Object nativeManager = Class.forName("android.app.ActivityManagerNative")
                    .getMethod("getDefault", null).invoke(null, null);
            Method myUserId = UserHandle.class.getDeclaredMethod("myUserId", null);
            myUserId.setAccessible(true);
            Object userId = myUserId.invoke(null, null);
            Method getRecentTasks = nativeManager.getClass()
                    .getDeclaredMethod("getRecentTasks", Integer.TYPE, Integer.TYPE,
                            Integer.TYPE);
            getRecentTasks.setAccessible(true);
            List<?> tasks = (List<?>) getRecentTasks.invoke(nativeManager,
                    Integer.valueOf(max), Integer.valueOf(flags), userId);
            if (tasks != null) {
                for (Object task : tasks) {
                    ComponentName component =
                            ((ActivityManager.RecentTaskInfo) task).baseIntent.getComponent();
                    if (component != null) {
                        sb.append(component.getPackageName());
                    }
                    sb.append(",");
                }
            }
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    /** 启动来源 UID（原私有方法 i）。 */
    private static String launchedFromUid(Activity activity) throws Exception {
        Class<?> amNative = Class.forName("android.app.ActivityManagerNative");
        Field mToken = Activity.class.getDeclaredField("mToken");
        mToken.setAccessible(true);
        IBinder token = (IBinder) mToken.get(activity);
        Method getLaunchedFromUid = amNative.getMethod("getLaunchedFromUid", IBinder.class);
        Method getDefault = amNative.getMethod("getDefault", null);
        getDefault.setAccessible(true);
        Object uid = getLaunchedFromUid.invoke(getDefault.invoke(null, null), token);
        String pkg = activity.getPackageManager()
                .getNameForUid(((Integer) uid).intValue());
        return TextUtils.isEmpty(pkg) ? "" + uid : pkg;
    }

    /** Activity.mReferrer（原私有方法 j）。 */
    private static String referrerOf(Activity activity) throws Exception {
        Field mReferrer = Activity.class.getDeclaredField("mReferrer");
        mReferrer.setAccessible(true);
        String referrer = (String) mReferrer.get(activity);
        return referrer == null ? "" : referrer;
    }

    /** RecentTasks 4 条（原私有方法 k）。 */
    private static String recentTasks(Activity activity) {
        List<ActivityManager.RecentTaskInfo> tasks =
                ((ActivityManager) activity.getSystemService("activity"))
                        .getRecentTasks(4, 0);
        StringBuilder sb = new StringBuilder();
        for (ActivityManager.RecentTaskInfo task : tasks) {
            ComponentName component = task.baseIntent.getComponent();
            if (component != null) {
                sb.append(component.getPackageName());
            }
            sb.append(",");
        }
        return sb.toString();
    }

    /** 启动来源串（原方法 l）。 */
    public static String start(Activity activity) {
        if (activity == null) {
            return "";
        }
        try {
            int sdk = Build.VERSION.SDK_INT;
            String value = sdk <= 25 && sdk <= 21
                    ? recentTasks(activity) : referrerOf(activity);
            return (!TextUtils.isEmpty(value) || sdk >= 26) ? value
                    : launchedFromUid(activity);
        } catch (Exception unused) {
            return "";
        }
    }

    /** 采集三元组（原私有方法 m）。 */
    private static String[] collect(WeakReference<Activity> weakReference) {
        Activity activity = weakReference.get();
        if (activity == null) {
            return new String[]{"", "", ""};
        }
        return new String[]{start(activity), recentTasksLegacy(activity, 4, 0),
                launchingPackage(activity)};
    }

    /** 启动包（原私有方法 o）。 */
    private static String launchingPackage(Activity activity) {
        try {
            Object service = ActivityManager.class.getMethod("getService", null)
                    .invoke(null, null);
            Method getLaunchedFromUid = service.getClass()
                    .getMethod("getLaunchedFromUid", IBinder.class);
            IBinder token = (IBinder) Activity.class.getMethod("getActivityToken", null)
                    .invoke(activity, null);
            int uid = ((Integer) getLaunchedFromUid.invoke(service, token)).intValue();
            String[] packages = activity.getPackageManager().getPackagesForUid(uid);
            return packages == null || packages.length <= 0 ? "" : packages[0];
        } catch (Exception unused) {
            return "";
        }
    }

    /** 延迟上报（原方法 p）：3s 后采集。 */
    public static void report(String page, Activity activity) {
        ScheduledExecutorService executor = os.EvaEngineContext.getThread();
        if (executor == null) {
            return;
        }
        executor.schedule(new DelayedCollectTask(new WeakReference<>(activity), page),
                3L, TimeUnit.SECONDS);
    }

    /** 延迟上报（原方法 q）。 */
    public static void report2(String page, Activity activity, Application application) {
        ScheduledExecutorService executor = os.EvaEngineContext.getThread();
        if (executor == null) {
            return;
        }
        executor.schedule(new DelayedCollectTask(new WeakReference<>(activity), page),
                3L, TimeUnit.SECONDS);
    }

    /** 上报入口（原私有方法 r）。 */
    private static void report(String page, String launchedFrom,
                               String recentTasks, String referrer) {
        if (!sceneConfigAvailable()) {
            enqueue(page, launchedFrom, recentTasks, referrer);
            scheduleFlush();
            return;
        }
        flush();
        if (sendEvent(page, launchedFrom, recentTasks, referrer)) {
            return;
        }
        enqueue(page, launchedFrom, recentTasks, referrer);
        scheduleFlush();
    }

    /** 记录空字段事件（原方法 s）。 */
    public static void getEvent(String page) {
        if (TextUtils.isEmpty(page)) {
            return;
        }
        enqueue(page, "", "", "");
    }

    /** 定时 flush（原私有方法 t）：60s。 */
    private static void scheduleFlush() {
        if (PENDING.isEmpty()) {
            return;
        }
        ScheduledExecutorService executor = os.EvaEngineContext.getThread();
        if (executor == null || !TIMER_ARMED.compareAndSet(false, true)) {
            return;
        }
        try {
            executor.schedule(new FlushTask(), 60L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            TIMER_ARMED.set(false);
        }
    }
}
