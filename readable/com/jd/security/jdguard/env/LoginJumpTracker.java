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
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * 登录跳转来源追踪器（原混淆类 {@code zs.r0}）。
 *
 * <p>JDG 用它在登录/风控场景记录「页面来源链」，用于 JEN 风控上报：
 * <ul>
 *   <li>采集当前 Activity 的 referrer / 最近任务栈 / launchedFromUid（反射 ActivityManagerNative）；</li>
 *   <li>记录 {source, ref1, ref2, ref3} 到队列（最多 50 条，10 分钟过期）；</li>
 *   <li>满足条件时上报到 {@code ns.c.C().D("SAndroid_<source>", payload)}；</li>
 *   <li>由 {@code gs.a.openLogin}（r0.p / r0.q / r0.s）触发，延迟 3s 采集。</li>
 * </ul>
 *
 * <p>上报 payload：
 * <pre>
 * {
 *   "0": source, "1": "android", "2": appVersionName,
 *   "3": ref1, "4": ref2, "5": now
 * }
 * </pre>
 *
 * <p>可读化说明：原字段 field75361…field75363、内部类 a/b/c/d、方法 e~t 已语义化。

 * <p><b>版本说明</b>：本文件为第 50 号早期语义化版本（原类 zs.r0），
 * 最新/完整版见 {@code readable/zs/PageJumpReporter.java}（#378）。
 */
public class LoginJumpTracker {

    /** 跳转记录队列（原 field75361）。 */
    private static final Queue<JumpRecord> RECORDS = new ConcurrentLinkedQueue<>();

    /** 是否正在上报（原 field75362）。 */
    private static final AtomicBoolean REPORTING = new AtomicBoolean(false);

    /** 是否已排定 flush（原 field75363）。 */
    private static final AtomicBoolean FLUSH_SCHEDULED = new AtomicBoolean(false);

    /** 单条跳转记录（原内部类 zs.r0$a）。 */
    private static class JumpRecord {
        final String source;   // 原 field75368
        final String ref1;     // 原 field75369
        final String ref2;     // 原 field75370
        final String ref3;     // 原 field75371
        final long timestamp = System.currentTimeMillis(); // 原 field75372

        JumpRecord(String source, String ref1, String ref2, String ref3) {
            this.source = source;
            this.ref1 = ref1;
            this.ref2 = ref2;
            this.ref3 = ref3;
        }
    }

    /** 采集任务（无 Application）（原内部类 zs.r0$b）。 */
    class CaptureTask implements Runnable {
        final WeakReference<Activity> activityRef;
        final String source;

        CaptureTask(WeakReference<Activity> activityRef, String source) {
            this.activityRef = activityRef;
            this.source = source;
        }

        @Override
        public void run() {
            try {
                String[] refs = capture(this.activityRef);
                reportOrEnqueue(this.source, refs[0], refs[1], refs[2]);
            } catch (Throwable unused) {
            }
        }
    }

    /** 采集任务（含 Application）（原内部类 zs.r0$a）。 */
    class CaptureWithAppTask implements Runnable {
        final WeakReference<Activity> activityRef;
        final String source;

        CaptureWithAppTask(WeakReference<Activity> activityRef, String source) {
            this.activityRef = activityRef;
            this.source = source;
        }

        @Override
        public void run() {
            try {
                String[] refs = capture(this.activityRef);
                reportOrEnqueue(this.source, refs[0], refs[1], refs[2]);
            } catch (Throwable unused) {
            }
        }
    }

    /** 延迟 flush 任务（原内部类 zs.r0$c）。 */
    class FlushTask implements Runnable {
        @Override
        public void run() {
            FLUSH_SCHEDULED.set(false);
            try {
                drainQueue();
            } catch (Throwable unused) {
            }
        }
    }

    /** 上报单条记录（原方法 e）。 */
    private static boolean reportRecord(String source, String ref1, String ref2, String ref3) {
        qs.i config;
        try {
            ys.b scannerParams = a0.W().X();
            boolean enabled = false;
            if (scannerParams != null && (config = scannerParams.config) != null) {
                if (config instanceof us.EnvScannerConfig) {
                    us.EnvScannerConfig envConfig = (us.EnvScannerConfig) config;
                    if (!envConfig.o("fzb")) {
                        return false;
                    }
                    if (envConfig.s("fzb", false)) {
                        enabled = envConfig.r("fzb", "er", false);
                    }
                }
                if (!enabled) {
                    return true;
                }
                String key = "SAndroid_" + source;
                JSONObject payload = new JSONObject();
                payload.put("0", source);
                payload.put("1", "android");
                payload.put("2", BaseInfo.getAppVersionName());
                payload.put("3", ref2);
                payload.put("4", ref3);
                payload.put("5", System.currentTimeMillis());
                JSONObject wrapper = new JSONObject();
                wrapper.put("0", is.d.b(key, new JSONObject()));
                wrapper.put("1", os.a.X());
                wrapper.put("2", ref1);
                wrapper.put("3", "JEN");
                wrapper.put("4", a0.W().s0());
                wrapper.put("5", payload);
                ns.c.C().D(key, wrapper);
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    /** 入队记录，最多 50 条、10 分钟过期（原方法 f）。 */
    private static void enqueueRecord(String source, String ref1, String ref2, String ref3) {
        long now = System.currentTimeMillis();
        while (true) {
            JumpRecord head = RECORDS.peek();
            if (head == null || now - head.timestamp <= 600000) {
                break;
            }
            RECORDS.poll();
        }
        while (true) {
            if (RECORDS.size() < 50) {
                RECORDS.offer(new JumpRecord(source, ref1, ref2, ref3));
                return;
            }
            RECORDS.poll();
        }
    }

    /** 清空队列并上报（原方法 g）。 */
    private static void drainQueue() {
        if (REPORTING.compareAndSet(false, true)) {
            try {
                long now = System.currentTimeMillis();
                while (true) {
                    JumpRecord record = RECORDS.poll();
                    if (record == null) {
                        break;
                    }
                    if (now - record.timestamp <= 600000
                            && (!isScannerReady() || !reportRecord(record.source, record.ref1, record.ref2, record.ref3))) {
                        RECORDS.offer(record);
                        break;
                    }
                }
                REPORTING.set(false);
                scheduleFlush();
            } catch (Throwable error2) {
                REPORTING.set(false);
                throw error2;
            }
        }
    }

    /** 反射读取最近任务包名（原方法 h）。 */
    private static String getRecentTasksByReflection(Context context, int maxNum, int flags) {
        if (context == null) {
            return "";
        }
        StringBuffer sb = new StringBuffer();
        try {
            Object activityManagerNative = Class.forName("android.app.ActivityManagerNative")
                    .getMethod("getDefault", null).invoke(null, null);
            if (Build.VERSION.SDK_INT >= 28) {
                return "";
            }
            Method myUserId = UserHandle.class.getDeclaredMethod("myUserId", null);
            myUserId.setAccessible(true);
            Object userId = myUserId.invoke(null, null);
            Method getRecentTasks = activityManagerNative.getClass()
                    .getDeclaredMethod("getRecentTasks", Integer.TYPE, Integer.TYPE, Integer.TYPE);
            getRecentTasks.setAccessible(true);
            List tasks = (List) getRecentTasks.invoke(activityManagerNative,
                    Integer.valueOf(maxNum), Integer.valueOf(flags), userId);
            if (tasks != null && tasks.size() != 0) {
                for (int i = 0; i < tasks.size(); i++) {
                    ComponentName component = ((ActivityManager.RecentTaskInfo) tasks.get(i)).baseIntent.getComponent();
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

    /** 反射读取 launchedFromUid 对应包名（原方法 i）。 */
    private static String getLaunchedFromPackage(Activity activity) throws Exception {
        Class<?> amn = Class.forName("android.app.ActivityManagerNative");
        Field tokenField = Activity.class.getDeclaredField("mToken");
        tokenField.setAccessible(true);
        IBinder token = (IBinder) tokenField.get(activity);
        Method getLaunchedFromUid = amn.getMethod("getLaunchedFromUid", IBinder.class);
        Method getDefault = amn.getMethod("getDefault", null);
        getDefault.setAccessible(true);
        Object uid = getLaunchedFromUid.invoke(getDefault.invoke(null, null), token);
        String packageName = activity.getPackageManager().getNameForUid(((Integer) uid).intValue());
        if (!TextUtils.isEmpty(packageName)) {
            return packageName == null ? "" : packageName;
        }
        return "" + uid;
    }

    /** 反射读取 Activity.mReferrer（原方法 j）。 */
    private static String getReferrerField(Activity activity) throws Exception {
        Field referrerField = Activity.class.getDeclaredField("mReferrer");
        referrerField.setAccessible(true);
        String referrer = (String) referrerField.get(activity);
        return referrer == null ? "" : referrer;
    }

    /** 最近任务包名（公开 API）（原方法 k）。 */
    private static String getRecentTaskPackages(Activity activity) {
        List<ActivityManager.RecentTaskInfo> recentTasks =
                ((ActivityManager) activity.getSystemService("activity")).getRecentTasks(4, 0);
        StringBuilder sb = new StringBuilder();
        Iterator<ActivityManager.RecentTaskInfo> it = recentTasks.iterator();
        while (it.hasNext()) {
            ComponentName component = it.next().baseIntent.getComponent();
            if (component != null) {
                sb.append(component.getPackageName());
            }
            sb.append(",");
        }
        return sb.toString();
    }

    /** 获取来源链（原方法 l）：按 SDK 版本选择 mReferrer / 最近任务 / launchedFromUid。 */
    public static String get(Activity activity) {
        if (activity == null) {
            return "";
        }
        try {
            int sdk = Build.VERSION.SDK_INT;
            String referrer = (sdk <= 25 && sdk <= 21) ? getRecentTaskPackages(activity) : getReferrerField(activity);
            return (!TextUtils.isEmpty(referrer) || sdk >= 26) ? referrer : getLaunchedFromPackage(activity);
        } catch (Exception unused) {
            return "";
        }
    }

    /** 采集当前 Activity 的三段来源信息（原方法 m）。 */
    private static String[] capture(WeakReference<Activity> activityRef) {
        Activity activity = activityRef.get();
        return activity == null
                ? new String[]{"", "", ""}
                : new String[]{get(activity), getRecentTasksByReflection(activity, 4, 0), getLaunchedFromUidPackages(activity)};
    }

    /** 扫描器是否就绪（原方法 n）。 */
    private static boolean isScannerReady() {
        try {
            ys.b params = a0.W().X();
            return params != null && params.config != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 通过 ActivityManager.getService 取 launchedFromUid 包名（原方法 o）。 */
    private static String getLaunchedFromUidPackages(Activity activity) {
        try {
            Object service = ActivityManager.class.getMethod("getService", null).invoke(null, null);
            IBinder token = (IBinder) Activity.class.getMethod("getActivityToken", null).invoke(activity, null);
            Integer uid = (Integer) service.getClass()
                    .getMethod("getLaunchedFromUid", IBinder.class).invoke(service, token);
            String[] packages = activity.getPackageManager().getPackagesForUid(uid.intValue());
            return (packages == null || packages.length <= 0) ? "" : packages[0];
        } catch (Exception unused) {
            return "";
        }
    }

    /** 3 秒后采集（无 Application 版）（原方法 p）。 */
    public static void get3(String source, Activity activity) {
        ScheduledExecutorService scheduler = os.a.W();
        if (scheduler == null) {
            return;
        }
        scheduler.schedule(new LoginJumpTracker().new CaptureTask(new WeakReference(activity), source),
                3L, TimeUnit.SECONDS);
    }

    /** 3 秒后采集（含 Application 版）（原方法 q）。 */
    public static void get32(String source, Activity activity, Application application) {
        ScheduledExecutorService scheduler = os.a.W();
        if (scheduler == null) {
            return;
        }
        scheduler.schedule(new LoginJumpTracker().new CaptureWithAppTask(new WeakReference(activity), source),
                3L, TimeUnit.SECONDS);
    }

    /** 上报或入队（原方法 r）。 */
    private static void reportOrEnqueue(String source, String ref1, String ref2, String ref3) {
        if (!isScannerReady()) {
            enqueueRecord(source, ref1, ref2, ref3);
            scheduleFlush();
            return;
        }
        drainQueue();
        if (reportRecord(source, ref1, ref2, ref3)) {
            return;
        }
        enqueueRecord(source, ref1, ref2, ref3);
        scheduleFlush();
    }

    /** 记录简单来源（原方法 s）。 */
    public static void performByString(String source) {
        if (TextUtils.isEmpty(source)) {
            return;
        }
        enqueueRecord(source, "", "", "");
    }

    /** 60 秒后 flush（原方法 t）。 */
    private static void scheduleFlush() {
        ScheduledExecutorService scheduler;
        if (RECORDS.isEmpty() || (scheduler = os.a.W()) == null || !FLUSH_SCHEDULED.compareAndSet(false, true)) {
            return;
        }
        try {
            scheduler.schedule(new LoginJumpTracker().new FlushTask(), 60L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            FLUSH_SCHEDULED.set(false);
        }
    }
}
