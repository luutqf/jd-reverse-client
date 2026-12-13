package com.jingdong.common.guard;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.security.jdmp.JdmpViewManager;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.performance.PerformanceReporter;
import com.jingdong.common.AppProperties;
import com.jingdong.common.BaseApplication;
import com.jingdong.common.utils.JDPrivacyHelper;
import com.jingdong.common.utils.XTimeUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.dependency.IJDGuardPlugin;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.network.toolbox.HttpConstant;
import com.jingdong.sdk.oklog.OKLog;
import com.jd.security.jdguard.sdk.JdGuardInitializer;
import java.net.URI;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import qs.b;
import tv.danmaku.ijk.media.ext.report.ReportConstant;

/**
 * 逆向注释：`com/jingdong/common/guard/JDGuardHelper.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`JDG_SWITCHES_KEY`、`KEY_FUNCTION_ID_BLACKLIST`、`KEY_PLUGIN_ENABLE`、`TAG`。
 *
 * <h3>成员方法（26 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>enable</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getAppKey</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDlbValue</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getEvaConfigs</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getEventPushPercentage</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getJDGConfigs</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getJDGuardPlugin</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>genSign</code></td><td>5</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isEnable</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isInWhiteList</code></td><td>1</td></tr>
 * <tr><td>11</td><td>private</td><td><code>getJvmKey</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getPicName</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getSecName</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>initJvm</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isPrivacyAgreed</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isXTime</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>jdstEnable</code></td><td>0</td></tr>
 * <tr><td>18</td><td>private</td><td><code>keyMapping</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>needEventPush</code></td><td>0</td></tr>
 * <tr><td>20</td><td>private</td><td><code>onErrorEvent</code></td><td>4</td></tr>
 * <tr><td>21</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>onJdgInitOrDegrade</code></td><td>0</td></tr>
 * <tr><td>23</td><td>private</td><td><code>onPerformanceEvent</code></td><td>4</td></tr>
 * <tr><td>24</td><td>public</td><td><code>onlyInitInMainProcess</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>pushPerformance</code></td><td>2</td></tr>
 * <tr><td>26</td><td>public</td><td><code>sendStreamData</code></td><td>5</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDGuardHelper {
    private static final boolean DEFAULT_PUSH_ENABLE = true;
    private static final int DEFAULT_PUSH_PERCENTAGE = 5;
    private static final String EVA_CONFIG_KEY = "eva-upload";
    private static final String JDG_CONFIG_KEY = "jdg-configs";
    public static final String JDG_SWITCHES_KEY = "jdg-switches";
    public static final String KEY_FUNCTION_ID_BLACKLIST = "jdguard-function-black-list";
    public static final String KEY_PLUGIN_ENABLE = "enable_jdguard";
    private static final String PERF_CH_ID = "4";
    private static final String PERF_TYPE_ID = "8";
    private static final int PUSH_TYPE_DOWNGRADE = 2;
    private static final int PUSH_TYPE_ERROR = 1;
    private static final int PUSH_TYPE_PERFORMANCE = 0;
    private static final String SPACE_KEY = "Eva-Upload";
    public static final String TAG = "JDGuard";

    public static boolean enable() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig(SPACE_KEY, JDG_SWITCHES_KEY, KEY_PLUGIN_ENABLE, "1"), "1") && TextUtils.equals(JDMobileConfig.getInstance().getConfig(SPACE_KEY, JDG_CONFIG_KEY, "enable", "1"), "1");
    }

    public static String getAppKey() {
        return AppProperties.isWaiMaiApp() ? "3dd1cb59-3e7e-4d46-93ff-8c71e4069939" : "0c96e59e-3c81-4cc9-b1c3-8960cc825fbc";
    }

    public static String getDlbValue() {
        try {
            b bVarF = a.f();
            if (bVarF != null) {
                String text2 = bVarF.get();
                if (OKLog.D) {
                    OKLog.d(TAG, "[3285] getDlb -> " + text2);
                }
                return text2;
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, "get dlb failed: " + error2.getMessage());
            }
        }
        if (!OKLog.D) {
            return null;
        }
        OKLog.d(TAG, "[3285] getDlb -> null");
        return null;
    }

    public static Map<String, String> getEvaConfigs() {
        try {
            return JDMobileConfig.getInstance().getConfigs(SPACE_KEY, EVA_CONFIG_KEY);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getEventPushPercentage() {
        try {
            String config = JDMobileConfig.getInstance().getConfig(SPACE_KEY, JDG_CONFIG_KEY, "eventPushPercentage");
            if (TextUtils.isEmpty(config)) {
                return 5;
            }
            return Integer.parseInt(config);
        } catch (Throwable unused) {
            return 5;
        }
    }

    public static Map<String, String> getJDGConfigs() {
        try {
            return JDMobileConfig.getInstance().getConfigs(SPACE_KEY, JDG_CONFIG_KEY);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static IJDGuardPlugin getJDGuardPlugin() {
        return new IJDGuardPlugin() { // from class: com.jingdong.common.guard.JDGuardHelper.1
            @Override // com.jingdong.jdsdk.network.dependency.IJDGuardPlugin
            public Map<String, String> genSign(URI uri, byte[] bytes, String text2, String text22, boolean flag) throws Exception {
                JDGuardInitializer.ensureJdGuardInitialized();
                Map<String, String> mapB = hs.a.b(uri, bytes, text2, text22, flag);
                if (mapB.isEmpty() && a.c() == null) {
                    mapB.put("jdgs", "-3107");
                }
                return mapB;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IJDGuardPlugin
            public boolean isEnable() {
                return true;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IJDGuardPlugin
            public boolean isInWhiteList(String text2) {
                try {
                    String config = JDMobileConfig.getInstance().getConfig(JDGuardHelper.SPACE_KEY, JDGuardHelper.KEY_FUNCTION_ID_BLACKLIST, JDGuardHelper.KEY_FUNCTION_ID_BLACKLIST, "");
                    if (OKLog.D) {
                        OKLog.d(JDGuardHelper.TAG, "线上functionId黑名单:" + config);
                    }
                    if (!TextUtils.isEmpty(config)) {
                        List array = JDJSON.parseArray(config, String.class);
                        if (array == null || array.isEmpty() || !array.contains(text2)) {
                            return true;
                        }
                        if (!OKLog.D) {
                            return false;
                        }
                        OKLog.d(JDGuardHelper.TAG, "functionId " + text2 + " 命中线上黑名单");
                        return false;
                    }
                    if (OKLog.D) {
                        OKLog.d(JDGuardHelper.TAG, "配置未拉到，默认加签");
                    }
                } catch (Throwable unused) {
                }
                return true;
            }
        };
    }

    private static String getJvmKey() {
        return JDMobileConfig.getInstance().getConfig(SPACE_KEY, JDG_CONFIG_KEY, "jvm", null);
    }

    public static String getPicName() {
        return AppProperties.isWaiMaiApp() ? "3dd1cb59-3e7e-4d46-93ff-8c71e4069939.jdg.jpg" : "0c96e59e-3c81-4cc9-b1c3-8960cc825fbc.jdg.jpg";
    }

    public static String getSecName() {
        return AppProperties.isWaiMaiApp() ? "3dd1cb59-3e7e-4d46-93ff-8c71e4069939.jdg.xbt" : "0c96e59e-3c81-4cc9-b1c3-8960cc825fbc.jdg.xbt";
    }

    public static void initJvm() {
        long jCurrentTimeMillis;
        int index;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            VM.Init(JdSdk.getInstance().getApplicationContext(), "jdg-evn-scnr", getJvmKey());
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            index = 1;
        } catch (Exception unused) {
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            index = 0;
        }
        try {
            HashMap map = new HashMap();
            map.put("r", index + "");
            map.put("s", "0");
            map.put(HttpConstant.REQUEST_PARAM_T, jCurrentTimeMillis + "");
            sendStreamData(map, "jvm", "jvm", 0);
        } catch (Throwable unused2) {
        }
    }

    public static boolean isPrivacyAgreed() {
        return JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplication());
    }

    public static boolean isXTime() {
        boolean zIsXTime = XTimeUtils.isXTime();
        if (OKLog.D) {
            OKLog.d(TAG, "JDGuard isXTime -> " + zIsXTime);
        }
        return zIsXTime;
    }

    public static boolean jdstEnable() {
        boolean zEquals = TextUtils.equals(JDMobileConfig.getInstance().getConfig(SPACE_KEY, JDG_CONFIG_KEY, "dlbEnable", "1"), "1");
        if (OKLog.D) {
            OKLog.d(TAG, "JDGuard jdst Enable -> " + zEquals);
        }
        return zEquals;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    private static String keyMapping(String text2, String text22) {
        byte b11;
        try {
            int iHashCode = text22.hashCode();
            if (iHashCode != 105633) {
                if (iHashCode != 3237136) {
                    if (iHashCode == 3530173 && text22.equals("sign")) {
                        b11 = 1;
                    } else {
                        b11 = -1;
                    }
                } else if (text22.equals("init")) {
                    b11 = 0;
                } else {
                    b11 = -1;
                }
            } else if (text22.equals("jvm")) {
                b11 = 2;
            } else {
                b11 = -1;
            }
            if (b11 == 0) {
                return "-1103".equals(text2) ? "initCost" : "initWorkerCost";
            }
            if (b11 == 1) {
                return "signCost";
            }
            if (b11 != 2) {
                return null;
            }
            return "jvmInitCost";
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean needEventPush() {
        try {
            String config = JDMobileConfig.getInstance().getConfig(SPACE_KEY, JDG_CONFIG_KEY, "eventPushEnable");
            if (TextUtils.isEmpty(config)) {
                return true;
            }
            return config.equals("1");
        } catch (Throwable unused) {
            return true;
        }
    }

    private static void onErrorEvent(HashMap<String, String> map, final String text2, final String text22) {
        try {
            if (!TextUtils.isEmpty(text2) && map != null && !map.isEmpty() && map.containsKey("r")) {
                final String text3 = map.get("r");
                final String jsonString = JDJSON.toJSONString(map);
                if ("init".equals(text2)) {
                    BaseApplication.getHandler().postDelayed(new Runnable() { // from class: com.jingdong.common.guard.JDGuardHelper.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (OKLog.D) {
                                OKLog.d(JDGuardHelper.TAG, "delayed push error with message -> " + jsonString + ", event -> " + text2 + ", errorNum -> " + text3);
                            }
                            ExceptionReporter.reportJDGuardExceptionData(jsonString, text2, text22, text3);
                        }
                    }, 5000L);
                    return;
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "push error with message -> " + jsonString + ", event -> " + text2 + ", errorNum -> " + text3);
                }
                ExceptionReporter.reportJDGuardExceptionData(jsonString, text2, text22, text3);
            }
        } catch (Throwable unused) {
        }
    }

    public static void onJdgInitOrDegrade() {
    }

    private static void onPerformanceEvent(HashMap<String, String> map, String text2, String text22) {
        if (map == null || map.isEmpty() || TextUtils.isEmpty(text2) || !map.containsKey(HttpConstant.REQUEST_PARAM_T) || !map.containsKey("r") || !PerformanceReporter.getIsNeedReport(JdSdk.getInstance().getApplicationContext(), "8", "4")) {
            return;
        }
        try {
            String strKeyMapping = keyMapping(map.get("r"), text2);
            if (TextUtils.isEmpty(strKeyMapping)) {
                return;
            }
            final HashMap map2 = new HashMap();
            map2.put(strKeyMapping, map.get(HttpConstant.REQUEST_PARAM_T));
            if ("init".equals(text2)) {
                BaseApplication.getHandler().postDelayed(new Runnable() { // from class: com.jingdong.common.guard.JDGuardHelper.3
                    @Override // java.lang.Runnable
                    public void run() {
                        JDGuardHelper.pushPerformance(map2);
                    }
                }, 5000L);
            } else {
                pushPerformance(map2);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean onlyInitInMainProcess() {
        boolean zEquals = TextUtils.equals(JDMobileConfig.getInstance().getConfig(SPACE_KEY, JDG_CONFIG_KEY, "onlyInitInMainProcess", "1"), "1");
        if (OKLog.D) {
            OKLog.d(TAG, "JDGuard 只在主进程初始化 -> " + zEquals);
        }
        return zEquals;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pushPerformance(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "push performance with map -> " + map);
                }
                HashMap map2 = new HashMap();
                map2.put(ReportConstant.CommonInfo.TYPE_ID, "8");
                map2.put(ReportConstant.CommonInfo.CH_ID, "4");
                map2.put("occurTime", new DecimalFormat("0.000000").format(System.currentTimeMillis() / 1000));
                map2.putAll(map);
                PerformanceReporter.reportData((HashMap<String, String>) map2);
            } catch (Throwable unused) {
            }
        }
    }

    public static void sendStreamData(HashMap<String, String> map, String text2, String text22, int index) {
        if (map == null || TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            return;
        }
        if ("init".equals(text2) && "0".equals(map.get("r")) && index == 0) {
            if (jdstEnable()) {
                JDSTBroadCastReceiver.getInstance().register(JdSdk.getInstance().getApplication());
            }
            onJdgInitOrDegrade();
            bt.b.a(String.format("[%s]event->%s, with %s type %s", text22, text2, map.toString(), Integer.valueOf(index)));
            bt.b.a(">>>>>>>>>>>>>>>>> JDGuard 初始化完毕 <<<<<<<<<<<<<<<<<");
        }
        if ("init".equals(text2) && index == 1) {
            bt.b.a(">>>>>>>>>>>>>>>>> JDGuard 初始化失败!!!!! <<<<<<<<<<<<<<<<");
            bt.b.a(String.format("[%s]event->%s, with %s type %s", text22, text2, map.toString(), Integer.valueOf(index)));
        }
        try {
            if (index != 0) {
                if (index == 1) {
                    onErrorEvent(map, text2, text22);
                    return;
                } else {
                    if (index != 2) {
                        return;
                    }
                    bt.b.a("JDGuard 降级成功");
                    onJdgInitOrDegrade();
                }
            }
            onPerformanceEvent(map, text2, text22);
        } catch (Throwable error2) {
            bt.b.f(error2);
        }
    }
}
