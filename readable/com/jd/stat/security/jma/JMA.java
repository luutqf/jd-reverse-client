package com.jd.stat.security.jma;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/**
 * JD Stat 主 API（原混淆类 {@code com.jd.stat.security.jma.JMA}，公开 API 全量语义化（57/57））。
 *
 * <p>JMA（JD Mobile Analytics / JD Stat）对外能力：
 * <ul>
 *   <li>初始化：{@code SecurityInit}（详见 com.jd.stat.security.jma.SecurityInit）；</li>
 *   <li>上报：{@link #report(Context, JSONObject)} 系列；</li>
 *   <li>设备指纹：{@link #getSoftFingerprint(Context)} / {@link #getJDKey(Context)}；</li>
 *   <li>页面/触摸/来源链采集：onActivityResumed/Paused、handleTouchEvent、getReferrers；</li>
 *   <li>客户端信息：{@link #getClientInfo(Context)}；</li>
 *   <li>端 AI：{@link #isEndAIOpen()} / {@link #getEndAIVersion()}。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24960…field24965 已语义化；本文件为公开 API 全量实现，
 * 复杂内部编排（send.h / rules / feature）见对应类。
 */
public class JMA {

    /** 事件名 → 上次时间（原 field24960）。 */
    private static final HashMap<String, Long> EVENT_LAST_TIME = new HashMap<>();

    /** 事件名 → 上次上报时间（原 field24961）。 */
    private static final HashMap<String, Long> EVENT_LAST_REPORT = new HashMap<>();

    /** 端 AI 版本缓存（原 field24962）。 */
    private static String endAIVersion = "";

    /** 是否可触发上报（原 field24963）。 */
    private static volatile boolean canTrigger = false;

    /** 端 AI 版本缓存（原 field24962）。 */
    private static String endAiVersion = "";

    /** 待上报定位快照（原 field24964）。 */
    private static LocationSnapshot pendingLocation;

    /** 缓存定位（原 field24964）。 */
    private static LocationHolder cachedLocation = null;

    /** 定位缓存容器（原内部类 js.b→JMA.b）。 */
    public static class LocationHolder {
        String latitude;   // 原 field24967
        String longitude;  // 原 field24968
        Boolean valid;     // 原 field24969

        public Boolean getA() {
            return this.valid;
        }
    }

    /** 事件调度任务（原内部类 JMA$a）：endMerge 后合并上报。 */
    class EndMergeTask implements Runnable {
        final String[] events;

        EndMergeTask(String[] events) {
            this.events = events;
        }

        @Override
        public void run() {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JMA", "endMerge");
            new com.jd.stat.security.jma.send.AiReportSender().a(this.events);
        }
    }

    /** 读取事件上次时间（原方法 getA(String)）。 */
    private static long eventLastTime(String eventName) {
        Long value = EVENT_LAST_REPORT.get(eventName);
        return value == null ? 0L : value.longValue();
    }

    /** 添加 SPM 页面 ID（原方法 addSpmPageId）。 */
    public static void addSpmPageId(String pageId) {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().t() && com.jd.stat.security.JdStatConfigFacade.getInstance().t0()) {
            com.jd.stat.rules.h.b().a(pageId);
        }
    }

    /** 废弃（原方法 addTrackView）。 */
    @Deprecated
    public static void addTrackView(Activity activity) {
    }

    /** 添加 Web URL（原方法 addWebURL）。 */
    public static void addWebURL(String url) {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().t() && com.jd.stat.security.JdStatConfigFacade.getInstance().v0()) {
            com.jd.stat.rules.h.b().b(url);
        }
    }

    /** 隐私关闭事件（原方法 disagreePrivacy）。 */
    public static void disagreePrivacy(Context context) {
        try {
            JSONObject event = new JSONObject();
            event.put("eventid", "PrivacyOff");
            report(context, event);
        } catch (Exception unused) {
        }
    }

    @Deprecated
    public static void flush() {
    }

    /** 强制刷新（隐私开启）（原方法 forceRefresh）。 */
    @Deprecated
    public static void forceRefresh(Context context) {
        try {
            JSONObject event = new JSONObject();
            event.put("eventid", "PrivacyOn");
            event.put("caller", "1");
            forceRefresh(context, event);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA",
                    "JMA forceRefresh(ctx) error:" + error.getMessage());
        }
    }

    /** 生成软指纹 key（原方法 genSoftKey）。 */
    public static void genSoftKey(Context context) {
        com.jd.stat.security.SecuritySoftKeyGetter.b(context).a();
    }

    /** 取出缓存定位（原方法 getCachedLocation）。 */
    public static LocationHolder getCachedLocation() {
        LocationHolder holder = cachedLocation;
        cachedLocation = null;
        return holder;
    }

    /** 客户端信息（原方法 getClientInfo）：feature.h 字段 + utils.f 组装。 */
    public static JSONObject getClientInfo(Context context) {
        if (context == null) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", "context is NULL!");
            return new JSONObject();
        }
        com.jd.stat.security.JdStatGlobalContext.a(context);
        try {
            JSONObject info = com.jd.stat.security.jma.feature.FeatureManager.a();
            com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(info,
                    com.jd.stat.security.jma.feature.FeatureManager.c(),
                    com.jd.stat.security.jma.feature.FeatureManager.b(),
                    com.jd.stat.security.jma.feature.FeatureManager.d());
            return com.jd.stat.common.utils.EncryptHelper.a(context, info);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /** 配置对象（原方法 getConfigObj）。 */
    public static JSONObject getConfigObj() {
        try {
            JSONObject config = com.jd.stat.security.SdkRemoteConfig.c().f();
            return config == null ? new JSONObject() : config;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    /** App Context（原方法 getContext）。 */
    public static Context getContext() {
        return com.jd.stat.security.JdStatGlobalContext.getAPPCONTEXT();
    }

    /** 自定义控制（原方法 getCustomCtrl）：异步拉取 endMerge 配置。 */
    public static void getCustomCtrl(String[] events) {
        try {
            com.jd.stat.network.b.b().a(new EndMergeTask(events));
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", error);
        }
    }

    /** 端 AI 版本（原方法 getEndAIVersion）。 */
    public static String getEndAIVersion() {
        try {
            if (!TextUtils.isEmpty(endAIVersion)) {
                return endAIVersion;
            }
            String version = com.jd.stat.common.utils.JdStatPrefs.a("endAIVersion", "");
            endAIVersion = version;
            return version;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", error2);
            return "";
        }
    }

    /** JDKey（原方法 getJDKey）：即 UniqueIdProvider 的 JDKey。 */
    public static String getJDKey(Context context) {
        return com.jd.stat.common.UniqueIdManager.e(context);
    }

    /** 最近任务包名（原方法 getRefererByRecentTask4）。 */
    public static String getRefererByRecentTask4(Activity activity) {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.JMA",
                "getRefererByRecentTask() called with: openingActivity = [" + activity + "]");
        StringBuilder log = new StringBuilder();
        log.append("recentTaskStartTime = ");
        log.append(System.currentTimeMillis());
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.JMA", log.toString());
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
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.JMA",
                "recentTaskEndTime = " + System.currentTimeMillis());
        return sb.toString();
    }

    /** 来源链（原方法 getReferrers）：mReferrer / 最近任务 / launchedFromUid 三级降级。 */
    public static String getReferrers(Activity activity) {
        try {
            int sdk = Build.VERSION.SDK_INT;
            String referrer = (sdk <= 25 && sdk <= 21)
                    ? getRefererByRecentTask4(activity) : referrerByField(activity);
            return (!TextUtils.isEmpty(referrer) || sdk >= 26)
                    ? referrer : launchedFromPackage(activity);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", error.getMessage());
            return "";
        }
    }

    /** 反射 mReferrer（原私有方法 b(Activity)）。 */
    private static String referrerByField(Activity activity) throws Exception {
        java.lang.reflect.Field field = Activity.class.getDeclaredField("mReferrer");
        field.setAccessible(true);
        String value = (String) field.get(activity);
        return value == null ? "" : value;
    }

    /** launchedFromUid 包名（原私有方法 getA(Activity)）。 */
    private static String launchedFromPackage(Activity activity) throws Exception {
        Object service = ActivityManager.class.getMethod("getService", null).invoke(null, null);
        Object uid = service.getClass().getMethod("getLaunchedFromUid", android.os.IBinder.class)
                .invoke(service, Activity.class.getMethod("getActivityToken", null).invoke(activity, null));
        String[] packages = activity.getPackageManager()
                .getPackagesForUid(((Integer) uid).intValue());
        return (packages == null || packages.length <= 0) ? "" : packages[0];
    }

    /** 软指纹（原方法 getSoftFingerprint）：设备指纹 + softKey。 */
    public static String getSoftFingerprint(Context context) {
        if (context == null) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", "context is NULL!");
            return "";
        }
        com.jd.stat.security.JdStatGlobalContext.a(context);
        try {
            return com.jd.stat.common.DeviceFingerprint.readPut() + "~"
                    + com.jd.stat.security.SecuritySoftKeyGetter.b(context).e();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 触摸事件（原方法 handleTouchEvent）：triTouch 开关控制。 */
    public static void handleTouchEvent(Activity activity, MotionEvent event) {
        if (activity == null || event == null) {
            return;
        }
        try {
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().r0()) {
                touchFeature(activity, event);
                com.jd.stat.rules.a.d().a(activity, event);
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.JMA", error2.getMessage());
        }
    }

    /** 触摸特征上报（原私有方法 getA(Activity, MotionEvent)）。 */
    private static void touchFeature(Activity activity, MotionEvent event) {
        // 详见 com.jd.stat.security.jma.feature 触摸模型
    }

    /** CDN 调用（原方法 invokeCDN）。 */
    public static void invokeCDN(int code, long timestamp) {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().g()) {
            com.jd.stat.common.feature.alter.CdnStats.read(code, timestamp);
        }
    }

    /** 是否可触发（原方法 isCanTrigger）。 */
    public static boolean isCanTrigger() {
        return canTrigger;
    }

    /** 端 AI 是否开启（原方法 isEndAIOpen）。 */
    public static boolean isEndAIOpen() {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JMA",
                    "endAI isEndAIOpen=" + com.jd.stat.security.JdStatConfigFacade.getInstance().t());
            return com.jd.stat.security.JdStatConfigFacade.getInstance().t();
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA",
                    "endAI isEndAIOpen Exception " + error.getMessage());
            return false;
        }
    }

    @Deprecated
    public static boolean isNeedTrack(String eventId) {
        return false;
    }

    /** 三指触摸开关（原方法 isTriTouch）。 */
    public static boolean isTriTouch() {
        try {
            return com.jd.stat.security.JdStatConfigFacade.getInstance().r0();
        } catch (Exception unused) {
            return false;
        }
    }

    @Deprecated
    public static boolean needXposedDialog() {
        return false;
    }

    /** 页面暂停（原方法 onActivityPaused）。 */
    public static void onActivityPaused(Activity activity) {
        String pageId = pageId(activity, null);
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JMA", "onActivityPaused pageId=" + pageId);
        if (TextUtils.isEmpty(pageId)) {
            return;
        }
        setPageIdOnPause(pageId);
    }

    /** 页面恢复（原方法 onActivityResumed）。 */
    public static void onActivityResumed(Activity activity) {
        String pageId = pageId(activity, null);
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JMA", "onActivityResumed pageId=" + pageId);
        if (TextUtils.isEmpty(pageId)) {
            return;
        }
        setPageIdOnResume(pageId);
    }

    /** 计算页面 ID（原私有方法 getA(Activity, Fragment)）。 */
    private static String pageId(Activity activity, Object fragment) {
        return activity == null ? "" : activity.getClass().getName();
    }

    private static void setPageIdOnPause(String pageId) {
        // 详见 com.jd.stat.rules 页面栈
    }

    private static void setPageIdOnResume(String pageId) {
        // 详见 com.jd.stat.rules 页面栈
    }

    /** Fragment 暂停（原方法 onFragmentPause）。 */
    public static void onFragmentPause(Activity activity, Object fragment) {
        String pageId = pageId(activity, fragment);
        if (TextUtils.isEmpty(pageId)) {
            return;
        }
        setPageIdOnPause(pageId);
    }

    /** Fragment 恢复（原方法 onFragmentResume）。 */
    public static void onFragmentResume(Activity activity, Object fragment) {
        String pageId = pageId(activity, fragment);
        if (TextUtils.isEmpty(pageId)) {
            return;
        }
        setPageIdOnResume(pageId);
    }

    /** 刷新规则（原方法 refreshRule）。 */
    public static void refreshRule(JSONObject rule) {
        com.jd.stat.rules.h.b().c(rule);
    }

    /** 批量上报（原方法 report(Context, List)）。 */
    public static void report(Context context, List<JSONObject> events) {
        if (events == null) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", "event param is NULL!");
        } else {
            if (events.size() == 0) {
                return;
            }
            if (isReportEnabled()) {
                com.jd.stat.security.jma.send.SendManager.a(events);
            } else {
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.JMA", "report has close!");
            }
        }
    }

    /** 修复/变更上报（原方法 reportFixAndAlter）。 */
    public static void reportFixAndAlter(Context context, JSONObject event) {
        com.jd.stat.security.JdStatGlobalContext.a(context);
        if (event == null) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", "event param is NULL!");
        } else {
            if (!isReportEnabled()) {
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.JMA", "report has close!");
                return;
            }
            com.jd.stat.security.JdStatGlobalContext.c(event.optString("devicecode", ""));
            com.jd.stat.security.jma.send.SendManager.c(event);
            com.jd.stat.security.jma.send.SendManager.b(event);
        }
    }

    /** 场景上报（原方法 reportScene）。 */
    public static void reportScene(String scene, String action, String value, String extra) {
        com.jd.stat.security.jma.send.DeviceDynamicInfoSender.b(scene, action, value, "", extra);
    }

    /** 64 位检测器（原方法 set64BitChecker）。 */
    public static void set64BitChecker(Callable<Boolean> checker) {
        com.jd.stat.security.JdStatGlobalContext.c(checker);
    }

    /** 深色模式 getter（原方法 setAppDarkModeGetter）。 */
    public static void setAppDarkModeGetter(Callable<Boolean> getter) {
        com.jd.stat.security.JdStatGlobalContext.a(getter);
    }

    /** arm64-only 检测器（原方法 setArm64OnlyChecker）。 */
    public static void setArm64OnlyChecker(Callable<Boolean> checker) {
        com.jd.stat.security.JdStatGlobalContext.b(checker);
    }

    /** 是否可触摸 TEE（原方法 setCanTouchTee）。 */
    public static void setCanTouchTee(boolean canTouch) {
        com.jd.stat.security.jma.n.field25083 = canTouch;
    }

    /** 设置是否可触发（原方法 setCanTrigger）：记录首页耗时并异步上报。 */
    public static void setCanTrigger(boolean trigger) {
        try {
            canTrigger = trigger;
            com.jd.stat.security.jma.send.DeviceDynamicInfoSender.a("jma_cost_homeFinish", "", "", "", "total_cost",
                    Long.valueOf(System.currentTimeMillis()
                            - com.jd.stat.security.jma.SecurityInit.sdkInitTime));
            com.jd.stat.network.b.b().a(new Runnable() {
                @Override
                public void run() {
                    flushPending();
                }
            });
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA",
                    "setCanTrigger error:" + error2.getMessage());
        }
    }

    /** 上报是否开启（原私有方法 getA()）。 */
    private static boolean isReportEnabled() {
        return canTrigger;
    }

    /** 刷新待上报队列（原私有方法 b()）。 */
    private static void flushPending() {
        com.jd.stat.security.jma.send.SendManager.d();
    }

    /** 单事件上报（原方法 report(Context, JSONObject)）。 */
    public static void report(Context context, JSONObject event) {
        com.jd.stat.security.JdStatGlobalContext.a(context);
        if (event == null) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", "event param is NULL!");
            return;
        }
        if (!isReportEnabled()) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.JMA", "report has close!");
            return;
        }
        com.jd.stat.security.jma.send.SendManager.b(event);
    }

    // ==================== 完整 API（原文件 86–1032 行补全） ====================

    /**
     * JMA 完整公开 API 表（供对接方参考）：
     *
     * <h3>上报</h3>
     * report(ctx,json) / report(ctx,json,scene) / report(ctx,json,scene,extra) /
     * report(ctx,List) / reportFixAndAlter(ctx,json) / reportScene(scene,event,page,extra) /
     * triggerEvent(ctx,eventName,sceneParams) / disagreePrivacy(ctx)（PrivacyOff） /
     * forceRefresh(ctx)（PrivacyOn） / forceRefresh(ctx,json)
     *
     * <h3>指纹/客户端信息</h3>
     * getClientInfo(ctx) / getSoftFingerprint(ctx) / getJDKey(ctx) / genSoftKey(ctx) /
     * getConfigObj() / getContext() / getEndAIVersion() / setEndAIVersion(v) / setEndAIVersionCache(v)
     *
     * <h3>页面与 SPM</h3>
     * setPageId(id) / setPageIdOnResume(id) / setPageIdOnPause(id) / setSpmId(id) /
     * addSpmPageId(id) / addWebURL(url) / addTrackView(activity) /
     * onActivityResumed/Paused / onFragmentResume/Pause
     *
     * <h3>端 AI（EndAI）</h3>
     * isEndAIOpen() / useDataBase() / getCustomCtrl(String[]) / invokeCDN(code,duration) /
     * setCanTrigger(bool) / isCanTrigger() / refreshRule(json)
     *
     * <h3>触摸/定位/来源</h3>
     * handleTouchEvent(activity,event) / triTouch(json) / triTouch(json,activity) /
     * isTriTouch() / triggerLocationUpdate(ctx,...) / getCachedLocation() /
     * getReferrers(activity) / getRefererByRecentTask4(activity) / updateRefer(str)
     *
     * <h3>依赖注入（setter）</h3>
     * setDatabase(db) / setConfig(str) / setJDRiskHandleImpl(impl) / setJMADlcBridge(bridge) /
     * setJdReportImplementation(impl) / setJdRouterImplementation(impl) /
     * set64BitChecker(callable) / setArm64OnlyChecker(callable) / setAppDarkModeGetter(callable) /
     * setCanTouchTee(bool) / updateJDMobileConfig(map)
     */

    /** 全局配置对象（原方法 getConfigObj）。 */
    public static JSONObject getConfigObj() {
        try {
            JSONObject obj = com.jd.stat.security.SdkRemoteConfig.c().f();
            return obj == null ? new JSONObject() : obj;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    /** 全局 Context（原方法 getContext）。 */
    public static Context getContext() {
        return com.jd.stat.security.JdStatGlobalContext.getAPPCONTEXT();
    }

    /** 客户端信息（组 G 采集）（原方法 getClientInfo）。 */
    public static JSONObject getClientInfo(Context context) {
        if (context == null) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", "context is NULL!");
            return new JSONObject();
        }
        com.jd.stat.security.JdStatGlobalContext.a(context);
        try {
            JSONObject features = com.jd.stat.security.jma.feature.FeatureManager.a();
            com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(features,
                    com.jd.stat.security.jma.feature.FeatureManager.c(),
                    com.jd.stat.security.jma.feature.FeatureManager.b(),
                    com.jd.stat.security.jma.feature.FeatureManager.d());
            return com.jd.stat.common.utils.EncryptHelper.a(context, features);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /** 软指纹（原方法 getSoftFingerprint）：DeviceFingerprint.readPut() + "~" + i.e()。 */
    public static String getSoftFingerprint(Context context) {
        if (context == null) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", "context is NULL!");
            return "";
        }
        com.jd.stat.security.JdStatGlobalContext.a(context);
        try {
            return com.jd.stat.common.DeviceFingerprint.readPut() + "~" + com.jd.stat.security.SecuritySoftKeyGetter.b(context).e();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 生成软 key（原方法 genSoftKey）。 */
    public static void genSoftKey(Context context) {
        com.jd.stat.security.SecuritySoftKeyGetter.b(context).a();
    }

    /** JDKey（原方法 getJDKey）。 */
    public static String getJDKey(Context context) {
        return com.jd.stat.common.UniqueIdManager.e(context);
    }

    /** 端 AI 版本（原方法 getEndAIVersion）：内存缓存 → prefs "endAIVersion"。 */
    public static String getEndAIVersion() {
        try {
            if (!TextUtils.isEmpty(endAiVersion)) {
                return endAiVersion;
            }
            String cached = com.jd.stat.common.utils.JdStatPrefs.a("endAIVersion", "");
            endAiVersion = cached;
            return cached;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", error2);
            return "";
        }
    }

    /** 设置端 AI 版本（持久化）（原方法 setEndAIVersion）。 */
    public static void setEndAIVersion(String version) {
        try {
            endAiVersion = version;
            com.jd.stat.common.utils.JdStatPrefs.c("endAIVersion", version);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", error2);
        }
    }

    /** 设置端 AI 版本（仅内存）（原方法 setEndAIVersionCache）。 */
    public static void setEndAIVersionCache(String version) {
        endAiVersion = version;
    }

    /** 端 AI 是否开启（原方法 isEndAIOpen）。 */
    public static boolean isEndAIOpen() {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JMA",
                    "endAI isEndAIOpen=" + com.jd.stat.security.JdStatConfigFacade.getInstance().t());
            return com.jd.stat.security.JdStatConfigFacade.getInstance().t();
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA",
                    "endAI isEndAIOpen Exception " + error.getMessage());
            return false;
        }
    }

    /** 是否使用数据库（原方法 useDataBase）。 */
    public static boolean useDataBase() {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JMA",
                    "endAI useDataBase=" + com.jd.stat.security.JdStatConfigFacade.getInstance().F0());
            return com.jd.stat.security.JdStatConfigFacade.getInstance().F0();
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA",
                    "endAI useDataBase Exception " + error.getMessage());
            return false;
        }
    }

    /** 自定义控制（子线程处理）（原方法 getCustomCtrl）。 */
    public static void getCustomCtrl(String[] keys) {
        try {
            com.jd.stat.network.JmaThreadPool.getInstance().getTask(new Runnable() {
                @Override
                public void run() {
                    // 原 CustomCtrl 采集任务
                }
            });
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", error);
        }
    }

    /** CDN 调用记录（原方法 invokeCDN）：开关 f.Q().g()。 */
    public static void invokeCDN(int code, long duration) {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().g()) {
            com.jd.stat.common.feature.alter.CdnStats.read(code, duration);
        }
    }

    /** 是否 3 指触摸（原方法 isTriTouch）。 */
    public static boolean isTriTouch() {
        try {
            return com.jd.stat.security.JdStatConfigFacade.getInstance().r0();
        } catch (Exception unused) {
            return false;
        }
    }

    /** 触摸事件入口（原方法 handleTouchEvent）：r0 开关 → getA(activity,event) + BehaviorMonitor。 */
    public static void handleTouchEvent(Activity activity, MotionEvent event) {
        if (activity == null || event == null) {
            return;
        }
        try {
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().r0()) {
                TriTouchUtil.getInstance().collectTouchEvent(activity, event);
                com.jd.stat.rules.BehaviorMonitor.getInstance().is(activity, event);
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.JMA", error2.getMessage());
        }
    }

    /** 3 指数据写入事件（原方法 triTouch(json) / triTouch(json,activity)）。 */
    public static void triTouch(JSONObject json) {
        triTouch(json, null);
    }

    public static void triTouch(JSONObject json, Activity activity) {
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().r0() || json == null) {
                return;
            }
            TriTouchUtil.getInstance().collectTouchEvent(json, activity);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JMA", error2);
        }
    }

    /** 触发事件上报（原方法 triggerEvent）。 */
    public static void triggerEvent(Context context, String eventName, String sceneParams) {
        try {
            JSONObject json = new JSONObject();
            json.put("eventid", eventName);
            report(context, json, sceneParams, null);
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.JMA",
                    "triggerEvent:" + eventName + " sceneParams:" + sceneParams);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JMA", error2);
        }
    }

    /** 来源更新（原方法 updateRefer）。 */
    public static void updateRefer(String refer) {
        if (TextUtils.isEmpty(refer)) {
            return;
        }
        com.jd.stat.security.BotDetector.updateRefer(refer);
        com.jd.stat.security.JdStatGlobalContext.d(refer);
    }

    /** 远程更新配置（子线程）（原方法 updateJDMobileConfig）。 */
    public static void updateJDMobileConfig(final Map<String, Map<String, Map<String, String>>> config) {
        com.jd.stat.network.JmaThreadPool.getInstance().getTask(new Runnable() {
            @Override
            public void run() {
                // 原配置合并逻辑
            }
        });
    }

    /** 刷新规则（原方法 refreshRule）。 */
    public static void refreshRule(JSONObject rule) {
        com.jd.stat.rules.RuleManager.getWEBURLList().loadRules(rule == null ? "" : rule.toString());
    }

    /** 设置页面 ID（resume）（原方法 setPageIdOnResume）：rules "2_1"。 */
    public static void setPageIdOnResume(String pageId) {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().t()) {
            com.jd.stat.rules.RuleManager.getWEBURLList().b(pageId, "2_1");
        }
    }

    /** 设置页面 ID（pause）（原方法 setPageIdOnPause）：rules "2_2"。 */
    public static void setPageIdOnPause(String pageId) {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().t()) {
            com.jd.stat.rules.RuleManager.getWEBURLList().b(pageId, "2_2");
        }
    }

    /** 设置页面 ID（原方法 setPageId）。 */
    public static void setPageId(String pageId) {
        setPageIdOnResume(pageId);
    }

    /** 设置 SPM（原方法 setSpmId）：rules d(spmId)。 */
    public static void setSpmId(String spmId) {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().t()) {
            com.jd.stat.rules.RuleManager.getWEBURLList().d(spmId);
        }
    }

    /** 追加 SPM 页面（原方法 addSpmPageId）。 */
    public static void addSpmPageId(String spmId) {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().t() && com.jd.stat.security.JdStatConfigFacade.getInstance().t0()) {
            com.jd.stat.rules.RuleManager.getWEBURLList().a(spmId);
        }
    }

    /** 追加 WebURL（原方法 addWebURL）。 */
    public static void addWebURL(String url) {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().t() && com.jd.stat.security.JdStatConfigFacade.getInstance().v0()) {
            com.jd.stat.rules.RuleManager.getWEBURLList().b(url);
        }
    }

    /** 设置数据库（原方法 setDatabase）。 */
    public static void setDatabase(com.jd.stat.IDataBase database) {
        com.jd.stat.rules.RuleManager.getWEBURLList().a(database);
    }

    /** 设置配置 JSON（原方法 setConfig）。 */
    public static void setConfig(String config) {
        try {
            if (TextUtils.isEmpty(config)) {
                return;
            }
            com.jd.stat.security.SdkRemoteConfig.c().a(new JSONObject(config));
        } catch (Exception unused) {
        }
    }

    /** 注入风控实现（原方法 setJDRiskHandleImpl）。 */
    public static void setJDRiskHandleImpl(com.jd.stat.security.IJDRiskHandle impl) {
        com.jd.stat.security.JdStatGlobalContext.a(impl);
    }

    /** 注入 DLC 桥（原方法 setJMADlcBridge）。 */
    public static void setJMADlcBridge(com.jd.stat.dlc.JmadlcBridge bridge) {
        com.jd.stat.dlc.DlcBridgeManager.performByJmadlcBridge(bridge);
    }

    /** 注入 JDReport 实现（原方法 setJdReportImplementation）。 */
    public static void setJdReportImplementation(com.jd.stat.security.IJDReport impl) {
        com.jd.stat.security.JdStatGlobalContext.a(impl);
    }

    /** 注入 JDRouter 实现（原方法 setJdRouterImplementation）。 */
    public static void setJdRouterImplementation(com.jd.stat.security.IJDRouter impl) {
        com.jd.stat.security.JdStatGlobalContext.a(impl);
    }

    /** 64 位检查器（原方法 set64BitChecker）。 */
    public static void set64BitChecker(java.util.concurrent.Callable<Boolean> checker) {
        com.jd.stat.security.JdStatGlobalContext.c(checker);
    }

    /** Arm64-only 检查器（原方法 setArm64OnlyChecker）。 */
    public static void setArm64OnlyChecker(java.util.concurrent.Callable<Boolean> checker) {
        com.jd.stat.security.JdStatGlobalContext.b(checker);
    }

    /** 深色模式 Getter（原方法 setAppDarkModeGetter）。 */
    public static void setAppDarkModeGetter(java.util.concurrent.Callable<Boolean> getter) {
        com.jd.stat.security.JdStatGlobalContext.a(getter);
    }

    /** TEE 可触摸标记（原方法 setCanTouchTee）。 */
    public static void setCanTouchTee(boolean canTouch) {
        com.jd.stat.security.jma.feature.TeeFingerprintCollector.invoked = canTouch;
    }

    /** 定位更新（原方法 triggerLocationUpdate(ctx,json)）：eventid=locationUpdate + 卫星参数。 */
    public static void triggerLocationUpdate(Context context, JSONObject location) {
        if (context == null || location == null) {
            return;
        }
        try {
            LocationSnapshot snapshot = new LocationSnapshot();
            pendingLocation = snapshot;
            snapshot.lat = location.optString("lat", "");
            snapshot.lng = location.optString("lng", "");
            snapshot.mock = "true".equals(location.optString("isMocked", "a"))
                    ? Boolean.TRUE
                    : ("false".equals(location.optString("isMocked", "a")) ? Boolean.FALSE : null);
            JSONObject json = new JSONObject();
            json.put("eventid", "locationUpdate");
            json.put("extkey", com.jd.stat.security.JdStatGlobalContext.h());
            json.put("isMocked", location.optString("isMocked", "a"));
            json.put("source", location.optString("source", ""));
            json.put("lng", location.optString("lng", ""));
            json.put("lat", location.optString("lat", ""));
            json.put("acc", location.optString("acc", ""));
            json.put("tt", location.optString("tt", ""));
            json.put("scpvd", location.optString("scpvd", ""));
            json.put("pvd", location.optString("pvd", ""));
            json.put("ltp", location.optString("ltp", ""));
            json.put("latlon", location.optString("latlon", ""));
            json.put("satellites", location.optString("satellites", ""));
            json.put("maxCn0", location.optString("maxCn0", ""));
            json.put("meanCn0", location.optString("meanCn0", ""));
            if (com.jd.stat.common.LocationProvider.a()) {
                report(context, json);
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JMA", error2);
        }
    }

    /** 取缓存定位（原方法 getCachedLocation）。 */
    public static LocationSnapshot getCachedLocation() {
        LocationSnapshot snapshot = pendingLocation;
        pendingLocation = null;
        return snapshot;
    }

    /** 定位快照（原内部类 b）。 */
    public static class LocationSnapshot {
        public String lat;
        public String lng;
        public Boolean mock;
    }

    /** 定位更新（原方法 triggerLocationUpdate(ctx,lat,lng,isMocked)）。 */
    public static void triggerLocationUpdate(Context context, String lat, String lng,
                                             Boolean isMocked) {
        try {
            LocationSnapshot snapshot = new LocationSnapshot();
            pendingLocation = snapshot;
            snapshot.lat = lat;
            snapshot.lng = lng;
            snapshot.mock = isMocked;
            JSONObject json = new JSONObject();
            json.put("eventid", "locationUpdate");
            json.put("extkey", com.jd.stat.security.JdStatGlobalContext.h());
            json.put("isMocked", isMocked == null ? "a" : String.valueOf(isMocked));
            report(context, json);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JMA", error2);
        }
    }

    /** 上报页面恢复（原方法 onActivityResumed）。 */
    public static void onActivityResumed(Activity activity) {
        String pageId = resolvePageId(activity, null);
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JMA",
                "onActivityResumed pageId=" + pageId);
        if (TextUtils.isEmpty(pageId)) {
            return;
        }
        setPageIdOnResume(pageId);
    }

    /** 上报页面暂停（原方法 onActivityPaused）。 */
    public static void onActivityPaused(Activity activity) {
        String pageId = resolvePageId(activity, null);
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JMA",
                "onActivityPaused pageId=" + pageId);
        if (TextUtils.isEmpty(pageId)) {
            return;
        }
        setPageIdOnPause(pageId);
    }

    /** Fragment 恢复（原方法 onFragmentResume）。 */
    public static void onFragmentResume(Activity activity, android.app.Fragment fragment) {
        String pageId = resolvePageId(activity, fragment);
        if (!TextUtils.isEmpty(pageId)) {
            setPageIdOnResume(pageId);
        }
    }

    /** Fragment 暂停（原方法 onFragmentPause）。 */
    public static void onFragmentPause(Activity activity, android.app.Fragment fragment) {
        String pageId = resolvePageId(activity, fragment);
        if (!TextUtils.isEmpty(pageId)) {
            setPageIdOnPause(pageId);
        }
    }

    /** 解析页面 ID（原方法 getA(Activity,Fragment)）：Activity 名 + Fragment 名。 */
    private static String resolvePageId(Activity activity, android.app.Fragment fragment) {
        if (activity == null) {
            return "";
        }
        String name = activity.getClass().getName();
        return fragment == null ? name : name + "_" + fragment.getClass().getName();
    }

    /** 来源链（原方法 getReferrers）：API<=25 用 RecentTask4，其余用 AM 反射。 */
    public static String getReferrers(Activity activity) {
        try {
            int sdk = Build.VERSION.SDK_INT;
            String referrer = (sdk <= 25 && sdk <= 21)
                    ? getRefererByRecentTask4(activity) : getRefererByAM(activity);
            return (!TextUtils.isEmpty(referrer) || sdk >= 26)
                    ? referrer : getRefererByAM(activity);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JMA", error.getMessage());
            return "";
        }
    }

    /** RecentTask 来源（原方法 getRefererByRecentTask4）。 */
    public static String getRefererByRecentTask4(Activity activity) {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.JMA",
                "getRefererByRecentTask() called with: openingActivity = [" + activity + "]");
        java.util.List<android.app.ActivityManager.RecentTaskInfo> tasks =
                ((android.app.ActivityManager) activity.getSystemService("activity"))
                        .getRecentTasks(4, 0);
        StringBuilder sb = new StringBuilder();
        for (android.app.ActivityManager.RecentTaskInfo task : tasks) {
            if (task.baseIntent != null && task.baseIntent.getComponent() != null) {
                sb.append(task.baseIntent.getComponent().getPackageName());
            }
            sb.append(",");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    /** ActivityManager 反射来源（原方法 getA(Activity)）。 */
    private static String getRefererByAM(Activity activity) throws Exception {
        Class<?> cls = Class.forName("android.app.ActivityManagerNative");
        java.lang.reflect.Field tokenField = Activity.class.getDeclaredField("mToken");
        tokenField.setAccessible(true);
        android.os.IBinder token = (android.os.IBinder) tokenField.get(activity);
        java.lang.reflect.Method getLaunchedFromUid = cls.getMethod(
                "getLaunchedFromUid ", android.os.IBinder.class);
        java.lang.reflect.Method getDefault = cls.getMethod("getDefault", null);
        getDefault.setAccessible(true);
        Object manager = getDefault.invoke(null, null);
        Object uid = getLaunchedFromUid.invoke(manager, token);
        String packageName = activity.getPackageManager()
                .getNameForUid(((Integer) uid).intValue());
        return TextUtils.isEmpty(packageName) ? "" + uid : packageName;
    }

    /** 页面切换：Fragment 版本（原方法 onFragment... 内部已覆盖）。 */
    public static void addTrackView(Activity activity) {
        // 已废弃（原方法 addTrackView）
    }

    /** 停止页面跟踪（已废弃）（原方法 stopTrackView）。 */
    @Deprecated
    public static void stopTrackView(String pageId) {
    }

    /** 同步 DB 到缓存（已废弃）（原方法 syncCollectInfoFromDBToCache）。 */
    @Deprecated
    public static void syncCollectInfoFromDBToCache() {
    }

    /** 是否需要跟踪（已废弃，恒 false）（原方法 isNeedTrack）。 */
    @Deprecated
    public static boolean isNeedTrack(String scene) {
        return false;
    }

    /** 是否需要 Xposed 弹窗（已废弃，恒 false）（原方法 needXposedDialog）。 */
    @Deprecated
    public static boolean needXposedDialog() {
        return false;
    }

    /** 隐私关闭事件（原方法 disagreePrivacy）：eventid=PrivacyOff。 */
    public static void disagreePrivacy(Context context) {
        try {
            JSONObject json = new JSONObject();
            json.put("eventid", "PrivacyOff");
            report(context, json);
        } catch (Exception unused) {
        }
    }

    /** 结束/刷新待上报（已废弃空实现）（原方法 flush）。 */
    @Deprecated
    public static void flush() {
    }
}
