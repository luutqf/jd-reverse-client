package com.jd.stat.security.jma.send;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/**
 * JD Stat 上报频率控制（原混淆类 {@code com.jd.stat.security.jma.send.SendController}）。
 *
 * <p>控制两类上报的最小间隔：
 * <ul>
 *   <li><BusinessEventSender>FixInfo</BusinessEventSender>（修复信息）：间隔 = 配置键 `fixedinfo`（默认 1440 分钟）；</li>
 *   <li><BusinessEventSender>AlterInfo</BusinessEventSender>（变更信息）：间隔 = 配置键 `y()` 对应值（分钟）；</li>
 *   <li>按场景（scene）分别记录上次时间，持久化到 prefs：
 *       `lastFixReportSceneMap` / `lastAlterReportSceneMap`；</li>
 *   <li>FixInfo 额外要求 UniqueId 一致（`b0.c()`）或已过间隔。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field25171…field25174、方法 EventSenderBase~g 已语义化。
 */
public class SendController {

    /** 上次 AlterInfo 上报时间（原 field25171）。 */
    public static long lastAlterReportTime;

    /** 上次 FixInfo 上报时间（原 field25172）。 */
    public static long lastFixReportTime;

    /** 各场景 FixInfo 上报时间（原 field25173）。 */
    private static final ConcurrentHashMap<String, Long> FIX_SCENE_TIMES = new ConcurrentHashMap<>();

    /** 各场景 AlterInfo 上报时间（原 field25174）。 */
    private static final ConcurrentHashMap<String, Long> ALTER_SCENE_TIMES = new ConcurrentHashMap<>();

    /** JSON → Map（原方法 EventSenderBase(JSONObject)）。 */
    private static HashMap<String, Long> jsonToMap(JSONObject json) {
        try {
            HashMap<String, Long> map = new HashMap<>();
            Iterator<String> keys = json.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                map.put(key, Long.valueOf(Long.parseLong(json.getString(key))));
            }
            return map;
        } catch (Throwable unused) {
            return new HashMap<>();
        }
    }

    /** Map → JSON（原方法 EventSenderBase(Map)）。 */
    private static JSONObject mapToJson(Map<String, Long> map) {
        try {
            JSONObject json = new JSONObject();
            for (String key : map.keySet()) {
                json.put(key, map.get(key));
            }
            return json;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /** 某场景 AlterInfo 上次时间（原方法 BusinessEventSender(String)）。 */
    private static long getAlterSceneTime(String scene) {
        Long value = ALTER_SCENE_TIMES.get(scene);
        return value == null ? 0L : value.longValue();
    }

    /** 某场景 FixInfo 上次时间（原方法 AiReportSender(String)）。 */
    private static long getFixSceneTime(String scene) {
        Long value = FIX_SCENE_TIMES.get(scene);
        return value == null ? 0L : value.longValue();
    }

    /** 持久化 AlterInfo 场景表（原方法 DeviceDynamicInfoSender）。 */
    private static void saveAlterSceneMap() {
        com.jd.stat.common.utils.JdStatPrefs.c("lastAlterReportSceneMap", mapToJson(ALTER_SCENE_TIMES).toString());
    }

    /** 持久化 FixInfo 场景表（原方法 DeviceFixInfoSender）。 */
    private static void saveFixSceneMap() {
        com.jd.stat.common.utils.JdStatPrefs.c("lastFixReportSceneMap", mapToJson(FIX_SCENE_TIMES).toString());
    }

    /** 是否应该上报 AlterInfo（原方法 JdStatEventSender）。 */
    public static boolean JdStatEventSender() {
        StringBuilder sb;
        String prefix;
        boolean should = System.currentTimeMillis() - lastAlterReportTime
                >= ((long) com.jd.stat.security.JdStatConfigFacade.getInstance().y()) * 60000;
        if (should) {
            lastAlterReportTime = System.currentTimeMillis();
            ALTER_SCENE_TIMES.clear();
            saveAlterSceneMap();
            sb = new StringBuilder();
            prefix = "shouldReportAlterInfo return true. LastReportTime:";
        } else {
            sb = new StringBuilder();
            prefix = "shouldReportAlterInfo return false. LastReportTime:";
        }
        sb.append(prefix);
        sb.append(lastAlterReportTime);
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SendController", sb.toString());
        return should;
    }

    /** 是否应该上报 FixInfo（原方法 g）。 */
    public static boolean isReportFIXINFO() {
        boolean should = System.currentTimeMillis() - lastFixReportTime
                >= ((long) com.jd.stat.security.JdStatConfigFacade.getInstance().K()) * 60000;
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SendController",
                "should = " + should + ",lastFixInfoReportTime = " + lastFixReportTime);
        if (!should) {
            should = !com.jd.stat.common.UniqueIdManager.c();
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SendController",
                    "isSameUniqueId. should = " + should);
        }
        if (should) {
            long now = System.currentTimeMillis();
            lastFixReportTime = now;
            com.jd.stat.common.utils.JdStatPrefs.b("lastfixinfotime", now);
            FIX_SCENE_TIMES.clear();
            saveFixSceneMap();
        }
        return should;
    }

    /** 加载 AlterInfo 场景表（原方法 BusinessEventSender）。 */
    private static void loadAlterSceneMap() {
        ALTER_SCENE_TIMES.clear();
        String cached = com.jd.stat.common.utils.JdStatPrefs.a("lastAlterReportSceneMap", "");
        if (TextUtils.isEmpty(cached)) {
            return;
        }
        try {
            ALTER_SCENE_TIMES.putAll(jsonToMap(new JSONObject(cached)));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("SendController", error2);
        }
    }

    /** 加载 FixInfo 场景表（原方法 AiReportSender）。 */
    private static void loadFixSceneMap() {
        FIX_SCENE_TIMES.clear();
        String cached = com.jd.stat.common.utils.JdStatPrefs.a("lastFixReportSceneMap", "");
        if (TextUtils.isEmpty(cached)) {
            return;
        }
        try {
            FIX_SCENE_TIMES.putAll(jsonToMap(new JSONObject(cached)));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("SendController", error2);
        }
    }

    /** 初始化（原方法 EventSenderBase()）：恢复 FixInfo 时间与场景表。 */
    public static void EventSenderBase() {
        lastFixReportTime = com.jd.stat.common.utils.JdStatPrefs.a("lastfixinfotime", 0L);
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SendController",
                "lastFixInfoReportTime = " + lastFixReportTime);
        loadAlterSceneMap();
        loadFixSceneMap();
    }

    /** 记录 FixInfo 场景时间（原方法 BusinessEventSender(String,long)）。 */
    private static void putFixSceneTime(String scene, long time) {
        FIX_SCENE_TIMES.put(scene, Long.valueOf(time));
        saveFixSceneMap();
    }

    /** 重置 FixInfo 场景（原方法 EventSenderBase(String)）。 */
    public static void EventSenderBase(String scene) {
        if (!TextUtils.isEmpty(scene)) {
            putFixSceneTime(scene, 0L);
        }
        lastFixReportTime = 0L;
        com.jd.stat.common.utils.JdStatPrefs.b("lastfixinfotime", 0L);
    }

    /** 带场景判断是否上报 FixInfo（原方法 BusinessEventSender(String,String)）。 */
    public static boolean BusinessEventSender(String scene, String trigger) {
        StringBuilder sb;
        String suffix;
        if (TextUtils.isEmpty(scene)) {
            return isReportFIXINFO();
        }
        if (isReportFIXINFO()) {
            return true;
        }
        boolean should = System.currentTimeMillis() - getFixSceneTime(scene)
                >= ((long) com.jd.stat.security.JdStatConfigFacade.getInstance().K()) * 60000;
        if (should) {
            long now = System.currentTimeMillis();
            lastFixReportTime = now;
            com.jd.stat.common.utils.JdStatPrefs.b("lastfixinfotime", now);
            putFixSceneTime(scene, lastFixReportTime);
            sb = new StringBuilder();
            sb.append("shouldReportFixInfo scene:");
            sb.append(scene);
            sb.append(" trigger:");
            sb.append(trigger);
            suffix = " true";
        } else {
            sb = new StringBuilder();
            sb.append("shouldReportFixInfo scene:");
            sb.append(scene);
            sb.append(" trigger:");
            sb.append(trigger);
            suffix = " false";
        }
        sb.append(suffix);
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SendController", sb.toString());
        return should;
    }

    /** 记录 AlterInfo 场景时间（原方法 EventSenderBase(String,long)）。 */
    private static void putAlterSceneTime(String scene, long time) {
        ALTER_SCENE_TIMES.put(scene, Long.valueOf(time));
        saveAlterSceneMap();
    }

    /** 带场景判断是否上报 AlterInfo（原方法 EventSenderBase(String,String)）。 */
    public static boolean EventSenderBase(String scene, String trigger) {
        StringBuilder sb;
        String suffix;
        if (TextUtils.isEmpty(scene)) {
            return JdStatEventSender();
        }
        if (JdStatEventSender()) {
            return true;
        }
        boolean should = System.currentTimeMillis() - getAlterSceneTime(scene)
                >= ((long) com.jd.stat.security.JdStatConfigFacade.getInstance().y()) * 60000;
        if (should) {
            long now = System.currentTimeMillis();
            lastAlterReportTime = now;
            putAlterSceneTime(scene, now);
            sb = new StringBuilder();
            sb.append("shouldReportAlterInfo with scene:");
            sb.append(scene);
            sb.append(" trigger:");
            sb.append(trigger);
            suffix = " return true";
        } else {
            sb = new StringBuilder();
            sb.append("shouldReportAlterInfo with scene:");
            sb.append(scene);
            sb.append(" trigger:");
            sb.append(trigger);
            suffix = " return false";
        }
        sb.append(suffix);
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SendController", sb.toString());
        return should;
    }
}
