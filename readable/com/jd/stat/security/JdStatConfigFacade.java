package com.jd.stat.security;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/**
 * JD Stat 配置门面（原混淆类 {@code com.jd.stat.security.JdStatConfigFacade}，QC 配置）。
 *
 * <p>JD Stat 所有开关都从合并后的配置对象读取：
 * <pre>
 * mAllConfigObj ← 默认配置 + CCF(ccf-) + mPaaS(ccf-)
 * </pre>
 * 完整「方法 → 配置键」映射见本目录 `CONFIG_KEYS.md`。
 *
 * <p>可读化说明：本文件按用途归纳了配置门面中最常被其他 JD Stat 类调用的访问器；
 * 原类中每个 getter 一对一映射到配置键（见 CONFIG_KEYS.md）。

 * <p><BridgeCall>版本说明</BridgeCall>：本文件为第 92 号早期语义化版本（原类 security.f），
 * 最新/完整版见 {@code readable/com/jd/stat/security/CONFIG_FLAGS.md}（#387）。
 */
public class JdStatConfigFacade {

    /** 单例（原字段 field24881）。 */
    private static JdStatConfigFacade instance;

    /** 合并后的全量配置（原 field24882）。 */
    private volatile JSONObject allConfigObj;

    /** CCF 配置（原 field24883）。 */
    private volatile JSONObject ccfConfigObj;

    /** mPaaS 配置（原 field24884）。 */
    private volatile JSONObject mpaasConfigObj;

    /** 备份配置（原 field24885）。 */
    private volatile JSONObject backupConfigObj;

    /** 缓存 map（原 field24886）。 */
    private volatile HashMap<String, Long> cacheMap;

    /** 单例（原方法 Q）。 */
    public static JdStatConfigFacade getInstance() {
        JdStatConfigFacade local = instance;
        if (local != null) {
            return local;
        }
        synchronized (JdStatConfigFacade.class) {
            try {
                if (instance == null) {
                    instance = new JdStatConfigFacade();
                }
                return instance;
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    /** 全量配置对象（原方法 getConfig()）。 */
    public JSONObject getConfig() {
        return this.allConfigObj;
    }

    /** 全量配置对象（内部别名）。 */
    private JSONObject allConfig() {
        return this.allConfigObj;
    }

    /** 写入 CCF 配置并合并（原方法 AtMon(JSONObject)）。 */
    public void AtMon(JSONObject ccfJson) {
        this.ccfConfigObj = ccfJson;
        mergeConfigData("ccf");
    }

    /** 写入 mPaaS 配置并合并（原方法 AtMon(JSONObject, boolean) 简化）。 */
    public void BridgeCall(JSONObject mpaasJson) {
        this.mpaasConfigObj = mpaasJson;
        mergeConfigData("mpaas");
    }

    // ==================== 采集控制 ====================

    /** collectInterval（原方法 F）。 */
    public String collectInterval() {
        return allConfig().optString("collectInterval", "");
    }

    /** 采集规则 V2（原方法 D）。 */
    public String collectRuleV2() {
        return allConfig().optString("collectRuleV2", "");
    }

    /** getPropList → Map（原方法 R）。 */
    public Map<String, String> getPropList() {
        return parseMap(allConfig().optString("getPropList", ""));
    }

    /** getInfoReportKeys（原方法 L）。 */
    public String getInfoReportKeys() {
        return allConfig().optString("getInfoReportKeys", "");
    }

    /** hookkeys → Set（原方法 M）。 */
    public Set<String> hookkeys() {
        return parseSet(allConfig().optString("hookkeys", ""));
    }

    /** hooknum（默认 60，原方法 N）。 */
    public int hooknum() {
        return allConfig().optInt("hooknum", 60);
    }

    /** fixAppendKeys（原方法 I）。 */
    public Set<String> fixAppendKeys() {
        String value = allConfig().optString("fixAppendKeys", "");
        return value != null ? parseSet(value) : new HashSet<>();
    }

    /** fixLaunchKeys（原方法 J）。 */
    public Set<String> fixLaunchKeys() {
        String value = allConfig().optString("fixLaunchKeys", "");
        return value != null ? parseSet(value) : new HashSet<>();
    }

    /** alterAppendKeys（原方法 x）。 */
    public Set<String> alterAppendKeys() {
        return parseSet(allConfig().optString("alterAppendKeys", ""));
    }

    /** alterLaunchKeys（原方法 z）。 */
    public Set<String> alterLaunchKeys() {
        return parseSet(allConfig().optString("alterLaunchKeys", ""));
    }

    /** filter（# 分隔，原方法 H）。 */
    public Set<String> filter() {
        return splitToSet(allConfig().optString("filter", ""), "#");
    }

    /** 关键词集合（原方法 A）。 */
    public Set<String> asKeyWords() {
        return parseSet(allConfig().optString("asKeyWords", ""));
    }

    /** 系统关键词（原方法 b0）。 */
    public Set<String> sysKeyWords() {
        return parseSet(allConfig().optString("sysKeyWords", ""));
    }

    /** 系统服务扩展（原方法 c0）。 */
    public Set<String> sysSevExtList() {
        return parseSet(allConfig().optString("sysSevExtList", ""));
    }

    /** 采集 key 最小耗时（原方法 m）。 */
    public int collectKeyMinCost() {
        return allConfig().optInt("collectKeyMinCost", 0);
    }

    // ==================== 反调试/安全检测 ====================

    /** Frida 检测（原方法 SecuritySoftKeyGetter）。 */
    public boolean checkFridaStatus() {
        return allConfig().optInt("checkFridaStatus", 0) != 0;
    }

    /** inline 函数 hook 检测（原方法 k）。 */
    public boolean checkInlineFuncHook() {
        return allConfig().optInt("checkInlineFuncHook", 0) != 0;
    }

    /** 文件重定向检测（原方法 SdkRemoteConfig）。 */
    public boolean checkFileRedirect() {
        return allConfig().optInt("checkFileRedirect", 0) != 0;
    }

    /** seccomp 架构检测（原方法 l）。 */
    public boolean checkSeccompArch() {
        return allConfig().optInt("checkSeccompArch", 0) != 0;
    }

    /** GOT hook 检测（原方法 TrackConfigManager）。 */
    public boolean checkGotHook() {
        return allConfig().optInt("checkGotHook", 0) != 0;
    }

    /** ptrace 检测（原方法 o）。 */
    public boolean detectTaskTracerPid() {
        return allConfig().optInt("detectTaskTracerPid", 0) != 0;
    }

    /** 注入连接检测（原方法 n0）。 */
    public boolean injectConn() {
        return allConfig().optInt("injectConn", 0) != 0;
    }

    /** LSPosed 检测（原方法 o0）。 */
    public boolean lsposedCheck() {
        return allConfig().optInt("lsposedCheck", 0) != 0;
    }

    /** hidden API（原方法 g0）。 */
    public boolean hiddenApiOpen() {
        return allConfig().optInt("hiddenApiOpen", 0) != 0;
    }

    /** houdini 检测（原方法 O）。 */
    public boolean houdiniCheck() {
        return allConfig().optBoolean("houdiniCheck", false);
    }

    /** 模拟器检测（原方法 a0）。 */
    public boolean simulatorSwitch() {
        return allConfig().optBoolean("simulatorSwitch", false);
    }

    /** IPC 签名检测（原方法 i0）。 */
    public boolean ipcSignCheck() {
        return allConfig().optInt("ipcSignCheck", 0) != 0;
    }

    /** TEE 过滤字段（默认 "tee"，原方法 d0）。 */
    public Set<String> teeFilterFields() {
        return parseSet(allConfig().optString("teeFilterFields", "tee"));
    }

    /** TEE 开关（原方法 B0）。 */
    public boolean openTee() {
        return allConfig().optInt("openTee", 0) != 0;
    }

    // ==================== 上报控制 ====================

    /** 业务上报（原方法 w0）。 */
    public boolean openBizReport() {
        return allConfig().optInt("openBizReport", 0) != 0;
    }

    /** 变更上报（原方法 CollectRule）。 */
    public boolean openAlterReport() {
        return allConfig().optBoolean("openAlterReport", false);
    }

    /** bypass 上报（原方法 f）。 */
    public boolean openBypassReport() {
        return allConfig().optBoolean("openBypassReport", false);
    }

    /** 修复上报（原方法 v）。 */
    public boolean openFixReport() {
        return allConfig().optBoolean("openFixReport", false);
    }

    /** 重试 API（原方法 S）。 */
    public Set<String> retryApi() {
        return parseSet(allConfig().optString("retryApi", ""));
    }

    /** 重试上限（原方法 T）。 */
    public int retryMaxSize() {
        return allConfig().optInt("retryMaxSize", 0);
    }

    /** 处置上报（原方法 q）。 */
    public boolean disposalReportOpen() {
        return allConfig().optBoolean("disposalReportOpen", false);
    }

    /** 处置检查最大时间（原方法 G）。 */
    public int disposalCheckMaxTime() {
        return allConfig().optInt("disposalCheckMaxTime", 0);
    }

    /** 合并最大数（原方法 D0）。 */
    public int bypassMergeMaxNum() {
        return allConfig().optInt("bypassMergeMaxNum", 0);
    }

    /** CDN 调用（原方法 JdStatGlobalContext）。 */
    public boolean cdnCall() {
        return allConfig().optBoolean("cdnCall", false);
    }

    /** TLS 间隔（原方法 e0）。 */
    public int tlsInterval() {
        return allConfig().optInt("tlsInterval", 0);
    }

    // ==================== 环境/设备 ====================

    /** WiFi/基站（原方法 f0）。 */
    public boolean wifiAndStation() {
        return allConfig().optBoolean("wifiAndStation", false);
    }

    /** 环境版本开关（原方法 k0）。 */
    public boolean envVersionEnabled() {
        return allConfig().optBoolean("envVersionEnabled", false);
    }

    /** Android10 环境版本（原方法 l0）。 */
    public boolean envVersionEnabledAndroid10() {
        return allConfig().optBoolean("envVersionEnabledAndroid10", false);
    }

    /** MTA PV 计数（原方法 s0）。 */
    public int mtaPVCount() {
        return allConfig().optInt("mtaPVCount", 0);
    }

    /** MTA PV 标记（原方法 t0）。 */
    public int mtaPVFlag() {
        return allConfig().optInt("mtaPVFlag", 0);
    }

    /** MTA URLS 计数（原方法 u0）。 */
    public int mtaURLSCount() {
        return allConfig().optInt("mtaURLSCount", 0);
    }

    /** MTA URLS 标记（原方法 v0）。 */
    public int mtaURLSFlag() {
        return allConfig().optInt("mtaURLSFlag", 0);
    }

    /** uidf 开关（原方法 G0）。 */
    public boolean uidf() {
        return allConfig().optInt("uidf", 0) != 0;
    }

    /** 信息采集开关（原方法 m0）。 */
    public boolean openInfo() {
        return allConfig().optBoolean("openInfo", false);
    }

    /** 采集缓存（原方法 x0）。 */
    public boolean openCollectCache() {
        return allConfig().optBoolean("openCollectCache", false);
    }

    /** 新特性（原方法 H0）。 */
    public boolean useNewFeature() {
        return allConfig().optInt("useNewFeature", 0) != 0;
    }

    /** 使用数据库（原方法 F0）。 */
    public boolean useDatabase() {
        return allConfig().optInt("useDatabase", 0) != 0;
    }

    /** 固定信息间隔（默认 1440，原方法 K）。 */
    public int fixedinfo() {
        return allConfig().optInt("fixedinfo", 1440);
    }

    /** 初始化后间隔（原方法 h0）。 */
    public long intervalSinceInit() {
        return allConfig().optLong("intervalSinceInit", 0L);
    }

    /** 截屏检测（原方法 p0）。 */
    public boolean shotDetOpen() {
        return allConfig().optBoolean("shotDetOpen", false);
    }

    /** 截屏事件（原方法 A0）。 */
    public boolean openScreenShotEvent() {
        return allConfig().optInt("openScreenShotEvent", 0) != 0;
    }

    /** 传感器开关（原方法 Z）。 */
    public boolean sensorflag() {
        return allConfig().optBoolean("sensorflag", false);
    }

    /** 三指触摸（原方法 r0）。 */
    public boolean triTouch() {
        return allConfig().optBoolean("triTouch", false);
    }

    /** 边缘 AI（原方法 y0）。 */
    public boolean edgeAIflag() {
        return allConfig().optBoolean("edgeAIflag", false);
    }

    /** DRM uuid 表达式（原方法 s）。 */
    public String drmuuidExp() {
        return allConfig().optString("drmuuidExp", "");
    }

    /** 敏感信息关闭等级（原方法 E）。 */
    public int closeSensitive() {
        return allConfig().optInt("closeSensitive", 0);
    }

    /** 启动事件配置（原方法 Q 的 actStartEvts）。 */
    public String actStartEvts() {
        return allConfig().optString("actStartEvts", "");
    }

    /** 启动事件开关（原方法 AtMon）。 */
    public boolean actEventOpen() {
        return allConfig().optBoolean("actEventOpen", false);
    }

    /** 截屏 CECF（原方法 ErrorReportBridge）。 */
    public boolean screenCecf(String key) {
        return parseSet(allConfig().optString("screenCecf", "")).contains(key);
    }

    /** 强制关闭列表（原方法 ErrorReportBridge(String)，默认 ejml,fcgj,nbss,ovwy）。 */
    public boolean forceCloseList(String key) {
        return parseSet(allConfig().optString("forceCloseList", "ejml,fcgj,nbss,ovwy")).contains(key);
    }

    // ==================== 工具方法 ====================

    /** 解析 Set（原方法 JdStatGlobalContext）。 */
    private static Set<String> parseSet(String value) {
        return splitToSet(value, ",");
    }

    /** 按分隔符拆 Set（原方法 AtMon）。 */
    private static Set<String> splitToSet(String value, String separator) {
        try {
            if (TextUtils.isEmpty(value)) {
                return new HashSet<>();
            }
            String[] parts = value.split(separator);
            HashSet<String> set = new HashSet<>();
            for (String part : parts) {
                if (!TextUtils.isEmpty(part)) {
                    set.add(part);
                }
            }
            return set;
        } catch (Throwable unused) {
            return new HashSet<>();
        }
    }

    /** 解析 Map（原方法 f）。 */
    private static Map<String, String> parseMap(String value) {
        Map<String, String> map = new HashMap<>();
        if (TextUtils.isEmpty(value)) {
            return map;
        }
        for (String pair : value.split(";")) {
            String[] kv = pair.split(",");
            if (kv.length == 2) {
                map.put(kv[0], kv[1]);
            }
        }
        return map;
    }

    /**
     * 合并配置（原方法 BypassLaunchConfig）：
     * mAllConfigObj ← CCF(ccf-) ← mPaaS(ccf- JSON 展开)，类型保持。
     */
    private void mergeConfigData(String source) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.QC", "mergeConfigData source=" + source);
            JSONObject merged = new JSONObject();
            if (this.ccfConfigObj != null) {
                Iterator<String> it = this.ccfConfigObj.keys();
                while (it.hasNext()) {
                    String key = it.next();
                    merged.put(key, this.ccfConfigObj.get(key));
                }
            }
            if (this.mpaasConfigObj != null) {
                Iterator<String> it2 = this.mpaasConfigObj.keys();
                while (it2.hasNext()) {
                    String key = it2.next();
                    if (!key.contains("ccf-")) {
                        continue;
                    }
                    String raw = this.mpaasConfigObj.optString(key, "");
                    if (TextUtils.isEmpty(raw)) {
                        continue;
                    }
                    JSONObject inner = new JSONObject(raw);
                    Iterator<String> it3 = inner.keys();
                    while (it3.hasNext()) {
                        String realKey = it3.next();
                        String realValue = inner.optString(realKey, "");
                        if (!merged.has(realKey)) {
                            merged.put(realKey, realValue);
                            continue;
                        }
                        Object old = merged.opt(realKey);
                        if (old instanceof Integer) {
                            merged.put(realKey, Integer.parseInt(realValue));
                        } else if (old instanceof Long) {
                            merged.put(realKey, Long.parseLong(realValue));
                        } else if (old instanceof String) {
                            merged.put(realKey, realValue);
                        } else if (old instanceof JSONObject) {
                            merged.put(realKey, new JSONObject(realValue));
                        }
                    }
                }
            }
            this.allConfigObj = merged;
        } catch (Throwable unused) {
        }
    }
}
