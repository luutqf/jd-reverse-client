package com.jingdong.common.utils;

import android.os.SystemClock;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.entity.personal.PersonalConstants;
import com.jingdong.common.impl.UtilFactory;
import com.jingdong.common.protocol.ParserModule;
import com.jingdong.common.protocol.parse.IJsonParse;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.perfmonitor.PerfMonitor;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/TraceCustomUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TIME_CONSUMING_TRACE_END`、`TIME_CONSUMING_TRACE_INIT`、`TIME_CONSUMING_TRACE_START`、`TIME_CREATE_HTTP_SETTING`、`TIME_NET_END`、`TIME_NET_END_CALLBACK`、`TIME_STATIC_CONFIG_CACHE`、`TIME_TOTAL`、`INSTANCE`。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>addExtraInfo</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>addExtraStrReport</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>addTraceTime</code></td><td>2</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getExtraInfoMap</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>init</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>stop</code></td><td>2</td></tr>
 * <tr><td>8</td><td>private</td><td><code>timeConsumingTraceDegrade</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class TraceCustomUtil {

    @NotNull
    private static final String ACTION_END = "$2";

    @NotNull
    private static final String ACTION_INIT = "$0";

    @NotNull
    private static final String ACTION_START = "$1";

    @NotNull
    private static final String ACTION_TIME_CONSUMING = "$3";

    @NotNull
    private static final String MENU_SOURCE_TYPE_DYNAMIC = "0";

    @NotNull
    private static final String TAG = "TraceCustomUtil";

    @NotNull
    public static final String TIME_CONSUMING_TRACE_END = "time_consuming_trace_end";

    @NotNull
    public static final String TIME_CONSUMING_TRACE_INIT = "time_consuming_trace_init";

    @NotNull
    public static final String TIME_CONSUMING_TRACE_START = "time_consuming_trace_start";

    @NotNull
    public static final String TIME_CREATE_HTTP_SETTING = "time_create_http_setting";

    @NotNull
    public static final String TIME_NET_END = "time_net_end";

    @NotNull
    public static final String TIME_NET_END_CALLBACK = "time_net_end_callback";

    @NotNull
    public static final String TIME_STATIC_CONFIG_CACHE = "time_static_config_cache";

    @NotNull
    public static final String TIME_TOTAL = "time_total";
    private static boolean blockTimeConsumingTrace = false;

    @NotNull
    private static final String pageKey = "JDPersonalFragment";
    private static long startTime = 0;

    @NotNull
    private static final String timeConsumingTracePageKey = "com.jd.lib.personal.view.fragment.JDPersonalFragment";
    private static long totalStart;

    @NotNull
    public static final TraceCustomUtil INSTANCE = new TraceCustomUtil();

    /* JADX INFO: renamed from: extraInfoMap$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy extraInfoMap = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.jingdong.common.utils.q0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TraceCustomUtil.extraInfoMap_delegate$lambda$0();
        }
    });

    private TraceCustomUtil() {
    }

    @JvmStatic
    public static final void addExtraInfo(@NotNull String customKey, @NotNull String traceType) {
        Map<String, Long> map;
        Long l11;
        LinkedHashMap<String, Map<String, Long>> extraInfoMap2;
        Map<String, Long> mapMutableMapOf;
        Intrinsics.checkNotNullParameter(customKey, "customKey");
        Intrinsics.checkNotNullParameter(traceType, "traceType");
        try {
            TraceCustomUtil traceCustomUtil = INSTANCE;
            if (!traceCustomUtil.timeConsumingTraceDegrade() && !blockTimeConsumingTrace) {
                int iHashCode = traceType.hashCode();
                if (iHashCode == -1370757271) {
                    if (!traceType.equals(TIME_CONSUMING_TRACE_END) || (map = traceCustomUtil.getExtraInfoMap().get(customKey)) == null || (l11 = map.get(ACTION_START)) == null) {
                        return;
                    }
                    long jLongValue = l11.longValue();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    map.put(ACTION_END, Long.valueOf(jElapsedRealtime));
                    map.put(ACTION_TIME_CONSUMING, Long.valueOf(jElapsedRealtime - jLongValue));
                    return;
                }
                if (iHashCode != 456316994) {
                    if (iHashCode != 1270331248 || !traceType.equals(TIME_CONSUMING_TRACE_START) || traceCustomUtil.getExtraInfoMap().get(customKey) != null) {
                        return;
                    }
                    extraInfoMap2 = traceCustomUtil.getExtraInfoMap();
                    mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(ACTION_START, Long.valueOf(SystemClock.elapsedRealtime())));
                } else {
                    if (!traceType.equals(TIME_CONSUMING_TRACE_INIT) || traceCustomUtil.getExtraInfoMap().get(customKey) != null) {
                        return;
                    }
                    extraInfoMap2 = traceCustomUtil.getExtraInfoMap();
                    mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(ACTION_INIT, Long.valueOf(System.currentTimeMillis())));
                }
                extraInfoMap2.put(customKey, mapMutableMapOf);
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, "TraceCustomUtil addExtraInfo exception.", error2);
            }
        }
    }

    public static /* synthetic */ void addExtraInfo$default(String text, String text2, int index, Object obj) {
        if ((index & 2) != 0) {
            text2 = TIME_CONSUMING_TRACE_START;
        }
        addExtraInfo(text, text2);
    }

    @JvmStatic
    public static final void addExtraStrReport() {
        Long l11;
        try {
            TraceCustomUtil traceCustomUtil = INSTANCE;
            if (!traceCustomUtil.timeConsumingTraceDegrade() && !blockTimeConsumingTrace) {
                for (Map.Entry<String, Map<String, Long>> entry : traceCustomUtil.getExtraInfoMap().entrySet()) {
                    IJsonParse jsonParser = UtilFactory.getInstance().getJsonParser(ParserModule.PARSER_GSON);
                    String jsonString = jsonParser != null ? jsonParser.toJsonString(entry.getValue()) : null;
                    if (OKLog.D) {
                        OKLog.d(TAG, "TraceCustomUtil addExtraStrReport " + ((Object) entry.getKey()) + ": " + jsonString);
                    }
                    PerfMonitor.getInstance().addExtraStr(timeConsumingTracePageKey, entry.getKey(), jsonString);
                    Map<String, Long> value = entry.getValue();
                    if (value != null && (l11 = value.get(ACTION_TIME_CONSUMING)) != null) {
                        PerfMonitor.getInstance().addTraceTime("JDPersonalFragment", entry.getKey(), l11.longValue());
                    }
                }
                INSTANCE.getExtraInfoMap().clear();
                return;
            }
            blockTimeConsumingTrace = true;
        } catch (Throwable error2) {
            try {
                if (OKLog.D) {
                    OKLog.d(TAG, "TraceCustomUtil addExtraStrReport exception.", error2);
                }
            } finally {
                blockTimeConsumingTrace = true;
            }
        }
    }

    @JvmStatic
    public static final void addTraceTime(@NotNull String customKey, @Nullable String menuStaticSource) {
        Intrinsics.checkNotNullParameter(customKey, "customKey");
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Intrinsics.areEqual(menuStaticSource, "0")) {
                PerfMonitor.getInstance().addTraceTime("JDPersonalFragment", customKey, jElapsedRealtime - startTime);
                startTime = jElapsedRealtime;
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, "TraceCustomUtil addTraceTime exception: " + error2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkedHashMap extraInfoMap_delegate$lambda$0() {
        return new LinkedHashMap();
    }

    private final LinkedHashMap<String, Map<String, Long>> getExtraInfoMap() {
        return (LinkedHashMap) extraInfoMap.getValue();
    }

    @JvmStatic
    public static final void init() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        startTime = jElapsedRealtime;
        totalStart = jElapsedRealtime;
    }

    @JvmStatic
    public static final void stop(@NotNull String customKey, @Nullable String menuStaticSource) {
        Intrinsics.checkNotNullParameter(customKey, "customKey");
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Intrinsics.areEqual(menuStaticSource, "0")) {
                PerfMonitor.getInstance().addTraceTime("JDPersonalFragment", customKey, jElapsedRealtime - totalStart);
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, "TraceCustomUtil stop exception: " + error2);
            }
        }
    }

    private final boolean timeConsumingTraceDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "timeConsumingTraceDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }
}
