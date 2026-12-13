package com.jingdong.common.utils.monitor.core;

import android.app.Activity;
import android.content.Context;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.app.mall.performance.PerformanceReporter;
import com.jingdong.app.mall.performance.TaroNativeExceptionReporter;
import com.jingdong.common.XView2.common.XView2Constants;
import com.jingdong.common.corepage.core.log.JDCLogUtils;
import com.jingdong.common.utils.PersonalCrashReportHelper;
import com.jingdong.common.utils.PersonalSwitchManager;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.ResolveException;
import com.jingdong.sdk.bmode.util.JDBModeUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * 逆向注释：`com/jingdong/common/utils/monitor/core/CoreMonitor.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CARD_DETACH_DATA`、`ERR_MSG_DEGRADE_DATA`、`ERR_MSG_DETACH`、`ERR_MSG_FLOOR_DATA`、`ERR_MSG_PERSONAL_MULTI_PAGE`、`EXCEPTION_TYPE_BUILD_VIEW_ERROR`、`EXCEPTION_TYPE_DATA_ERROR`、`EXCEPTION_TYPE_JANK_ERROR`、`EXCEPTION_TYPE_LOAD_ERROR`、`EXCEPTION_TYPE_NON_DEGRADE_ERROR`、`EXCEPTION_TYPE_PARSE_ERROR`、`EXCEPTION_TYPE_VIEW_ADD_ERROR`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>handleAPIRequestExceptionReport</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>handleActivityJumpReport</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>handleCommonReport</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>handleFirstFloorNotUserInfoReport</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>handleFloorParseExceptionReport</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>handleFloorRenderCollection</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>handleTNCException</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>handleTNExceptionReport</code></td><td>5</td></tr>
 * <tr><td>9</td><td>public</td><td><code>handleTNRequestExceptionReport</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>handleTaroExceptionReport</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>handleUserResponseCacheReport</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class CoreMonitor extends BaseCoreMonitor {

    @NotNull
    public static final String CARD_DETACH_DATA = "tn card detach msg";

    @NotNull
    private static final String ERR_MSG_ACTIVITY_CLICK = "activity click error";

    @NotNull
    private static final String ERR_MSG_API_REQUEST = "api request error";

    @NotNull
    private static final String ERR_MSG_COMMON = "common_error";

    @NotNull
    public static final String ERR_MSG_DEGRADE_DATA = "tn floor data degrade";

    @NotNull
    public static final String ERR_MSG_DETACH = "floor detach error";

    @NotNull
    private static final String ERR_MSG_FIRST_FLOOR_NOT_USER_INFO = "first floor not user info";

    @NotNull
    public static final String ERR_MSG_FLOOR_DATA = "floor data error";

    @NotNull
    private static final String ERR_MSG_FLOOR_PARSER = "core floor error";

    @NotNull
    private static final String ERR_MSG_FLOOR_RENDER_COLLECTION = "floor render collection";

    @NotNull
    private static final String ERR_MSG_GET_USER_RESPONSE_CACHE = "get user response cache";

    @NotNull
    public static final String ERR_MSG_PERSONAL_MULTI_PAGE = "personal multi page error";

    @NotNull
    private static final String ERR_MSG_TARO_REQUEST = "taro load error";

    @NotNull
    private static final String ERR_MSG_TNC = "tnc error";

    @NotNull
    private static final String ERR_MSG_TN_REQUEST = "tn load error";

    @NotNull
    public static final String EXCEPTION_TYPE_BUILD_VIEW_ERROR = "3";

    @NotNull
    public static final String EXCEPTION_TYPE_DATA_ERROR = "1";

    @NotNull
    public static final String EXCEPTION_TYPE_JANK_ERROR = "5";

    @NotNull
    public static final String EXCEPTION_TYPE_LOAD_ERROR = "4";

    @NotNull
    public static final String EXCEPTION_TYPE_NON_DEGRADE_ERROR = "7";

    @NotNull
    public static final String EXCEPTION_TYPE_PARSE_ERROR = "2";

    @NotNull
    public static final String EXCEPTION_TYPE_VIEW_ADD_ERROR = "6";

    @NotNull
    private static final String SUB_TAG = "CoreMonitor";

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleAPIRequestExceptionReport$default(CoreMonitor coreMonitor, Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        coreMonitor.handleAPIRequestExceptionReport(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleActivityJumpReport$default(CoreMonitor coreMonitor, Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        coreMonitor.handleActivityJumpReport(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleCommonReport$default(CoreMonitor coreMonitor, Context context, Map map, int index, Object obj) {
        if ((index & 2) != 0) {
            map = null;
        }
        coreMonitor.handleCommonReport(context, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleFirstFloorNotUserInfoReport$default(CoreMonitor coreMonitor, Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        coreMonitor.handleFirstFloorNotUserInfoReport(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleFloorParseExceptionReport$default(CoreMonitor coreMonitor, JsonObject jsonObject, Map map, Throwable error2, int index, Object obj) {
        if ((index & 2) != 0) {
            map = null;
        }
        if ((index & 4) != 0) {
            error2 = null;
        }
        coreMonitor.handleFloorParseExceptionReport(jsonObject, map, error2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleFloorRenderCollection$default(CoreMonitor coreMonitor, Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        coreMonitor.handleFloorRenderCollection(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleTNCException$default(CoreMonitor coreMonitor, Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        coreMonitor.handleTNCException(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleTNRequestExceptionReport$default(CoreMonitor coreMonitor, Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        coreMonitor.handleTNRequestExceptionReport(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleTaroExceptionReport$default(CoreMonitor coreMonitor, Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        coreMonitor.handleTaroExceptionReport(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleUserResponseCacheReport$default(CoreMonitor coreMonitor, Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        coreMonitor.handleUserResponseCacheReport(map);
    }

    public final void handleAPIRequestExceptionReport(@Nullable Map<String, String> dataEx) {
        try {
            if (canReport()) {
                HashMap<String, String> map = new HashMap<>();
                if (dataEx != null) {
                    map.putAll(dataEx);
                }
                if (map.get("errMsg") == null) {
                    map.put("errMsg", ERR_MSG_API_REQUEST);
                }
                if (OKLog.D) {
                    OKLog.d(SUB_TAG, "handleAPIRequestExceptionReport do report");
                }
                doReport(map);
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(SUB_TAG, new IllegalArgumentException("CoreMonitor handleAPIRequestExceptionReport error.", error2));
            }
            PersonalCrashReportHelper.postCaughtException(new IllegalArgumentException("CoreMonitor handleAPIRequestExceptionReport error.", error2));
        }
    }

    public final void handleActivityJumpReport(@Nullable Map<String, String> dataEx) {
        String string;
        try {
            if (canReport()) {
                HashMap<String, String> map = new HashMap<>();
                if (dataEx == null || (string = dataEx.toString()) == null) {
                    string = "";
                }
                if (map.get("errMsg") == null) {
                    map.put("errMsg", ERR_MSG_ACTIVITY_CLICK);
                }
                if (map.get("exception") == null && string.length() != 0) {
                    map.put("exception", string);
                }
                if (OKLog.D) {
                    OKLog.d(SUB_TAG, "handleActivityJumpReport do report");
                }
                doReport(map);
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(SUB_TAG, new IllegalArgumentException("CoreMonitor handleActivityJumpReport error.", error2));
            }
            PersonalCrashReportHelper.postCaughtException(new IllegalArgumentException("CoreMonitor handleActivityJumpReport error.", error2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x0006, B:6:0x000d, B:8:0x0014, B:11:0x001b, B:14:0x002f, B:19:0x0039, B:21:0x0041, B:23:0x0045, B:26:0x004b, B:30:0x005e, B:34:0x0080, B:36:0x0088, B:37:0x008b, B:39:0x009a, B:32:0x0075, B:20:0x003f), top: B:46:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0075 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x0006, B:6:0x000d, B:8:0x0014, B:11:0x001b, B:14:0x002f, B:19:0x0039, B:21:0x0041, B:23:0x0045, B:26:0x004b, B:30:0x005e, B:34:0x0080, B:36:0x0088, B:37:0x008b, B:39:0x009a, B:32:0x0075, B:20:0x003f), top: B:46:0x0006 }] */
    public final void handleCommonReport(@Nullable Context context, @Nullable Map<String, String> dataEx) {
        String simpleName;
        try {
            if (canReport()) {
                HashMap map = new HashMap();
                if (dataEx != null) {
                    map.putAll(dataEx);
                }
                BizMonitorParam bizMonitorParam = new BizMonitorParam();
                bizMonitorParam.bizId = "404";
                String text = (String) map.get("eventName");
                if (text == null) {
                    bizMonitorParam.eventName = ERR_MSG_COMMON;
                } else {
                    if (text.length() <= 0) {
                        text = null;
                    }
                    if (text != null) {
                        bizMonitorParam.eventName = text;
                        map.put("eventName", null);
                    } else {
                        bizMonitorParam.eventName = ERR_MSG_COMMON;
                    }
                }
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    if ((Intrinsics.areEqual(activity.getClass().getSimpleName(), XView2Constants.MAIN_FRAME_ACTIVITY_TAG) ? activity : null) != null) {
                        simpleName = "JDPersonalFragment_" + JDBModeUtils.getCurrentMode();
                        if (simpleName == null) {
                            simpleName = activity.getClass().getSimpleName();
                        }
                    } else {
                        simpleName = activity.getClass().getSimpleName();
                    }
                } else {
                    simpleName = "MyJD_UNKNOWN";
                }
                bizMonitorParam.page = simpleName;
                if (map.get("errorMsg") == null) {
                    map.put("errorMsg", ERR_MSG_COMMON);
                }
                PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, (HashMap<String, String>) map);
                if (OKLog.D) {
                    OKLog.d(SUB_TAG, "handleCommonReport do report");
                }
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(SUB_TAG, new IllegalArgumentException("CoreMonitor handleCommonReport error.", error2));
            }
            PersonalCrashReportHelper.postCaughtException(new IllegalArgumentException("CoreMonitor handleCommonReport error.", error2));
        }
    }

    public final void handleFirstFloorNotUserInfoReport(@Nullable Map<String, String> dataEx) {
        try {
            if (canReport()) {
                HashMap<String, String> map = new HashMap<>();
                if (dataEx != null) {
                    map.putAll(dataEx);
                }
                if (map.get("errMsg") == null) {
                    map.put("errMsg", ERR_MSG_FIRST_FLOOR_NOT_USER_INFO);
                }
                if (OKLog.D) {
                    OKLog.d(SUB_TAG, "handleFirstFloorNotUserInfoReport do report");
                }
                doReport(map);
                if (PersonalSwitchManager.printLogDegrade()) {
                    return;
                }
                boolean flag = OKLog.I;
                Boolean boolValueOf = Boolean.valueOf(flag);
                if (!flag) {
                    boolValueOf = null;
                }
                if (boolValueOf != null) {
                    OKLog.i(SUB_TAG, "handleFirstFloorNotUserInfoReport do report, info: " + map);
                }
                if (PersonalSwitchManager.logXDegrade()) {
                    return;
                }
                try {
                    JDCLogUtils.log(2, SUB_TAG, "handleFirstFloorNotUserInfoReport do report, info: " + map);
                } catch (Throwable error2) {
                    CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                }
            }
        } catch (Throwable error3) {
            if (OKLog.D) {
                OKLog.d(SUB_TAG, new IllegalArgumentException("CoreMonitor handleFirstFloorNotUserInfoReport error.", error3));
            }
            PersonalCrashReportHelper.postCaughtException(new IllegalArgumentException("CoreMonitor handleFirstFloorNotUserInfoReport error.", error3));
        }
    }

    public final void handleFloorParseExceptionReport(@Nullable JsonObject jsonObject, @Nullable Map<String, String> dataEx, @Nullable Throwable throwable) {
        String asString;
        String asString2;
        String asString3;
        try {
            if (canReport()) {
                if (jsonObject == null && dataEx == null && throwable == null) {
                    return;
                }
                HashMap<String, String> map = new HashMap<>();
                String strResolve = throwable != null ? ResolveException.resolve(throwable) : null;
                if (jsonObject != null) {
                    JsonElement jsonElement = jsonObject.get("mId");
                    if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                        asString = "";
                    }
                    JsonElement jsonElement2 = jsonObject.get("bId");
                    if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
                        asString2 = "";
                    }
                    JsonElement jsonElement3 = jsonObject.get("refId");
                    if (jsonElement3 == null || (asString3 = jsonElement3.getAsString()) == null) {
                        asString3 = "";
                    }
                    String text = jsonObject.get("data") != null ? "1" : "";
                    if (throwable == null && asString.length() > 0 && asString2.length() > 0 && asString3.length() > 0 && text.length() > 0) {
                        if (OKLog.D) {
                            OKLog.d(SUB_TAG, "handleFloorParseExceptionReport block report");
                            return;
                        }
                        return;
                    }
                    if (OKLog.D) {
                        OKLog.d(SUB_TAG, "handleFloorParseExceptionReport do report");
                    }
                    map.put("function", (throwable != null || asString3.length() <= 0) ? "others" : asString3);
                    map.put("response", jsonObject.toString());
                    if (throwable == null) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        strResolve = String.format("{\"refId\":\"%s\",\"mId\":\"%s\",\"data\":\"%s\",\"bId\":\"%s\"}", Arrays.copyOf(new Object[]{asString3, asString, text, asString2}, 4));
                        Intrinsics.checkNotNullExpressionValue(strResolve, "format(...)");
                    }
                    if (OKLog.D) {
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        String text2 = String.format("entity mId: %s bId: %s refId: %s data: %s", Arrays.copyOf(new Object[]{asString, asString2, asString3, text}, 4));
                        Intrinsics.checkNotNullExpressionValue(text2, "format(...)");
                        OKLog.d(SUB_TAG, text2);
                    }
                }
                if (map.get("errMsg") == null) {
                    map.put("errMsg", ERR_MSG_FLOOR_PARSER);
                }
                if (dataEx != null) {
                    map.putAll(dataEx);
                }
                if (map.get("exception") == null && strResolve != null && strResolve.length() != 0) {
                    map.put("exception", strResolve);
                }
                try {
                    doReport(map);
                } catch (Throwable error2) {
                    error = error2;
                    if (OKLog.D) {
                        OKLog.d(SUB_TAG, new IllegalArgumentException("CoreMonitor handleFloorParseExceptionReport error.", error));
                    }
                    PersonalCrashReportHelper.postCaughtException(new IllegalArgumentException("CoreMonitor handleFloorParseExceptionReport error.", error));
                }
            }
        } catch (Throwable error3) {
            error = error3;
        }
    }

    public final void handleFloorRenderCollection(@Nullable Map<String, String> dataEx) {
        try {
            if (canReport()) {
                HashMap<String, String> map = new HashMap<>();
                if (dataEx != null) {
                    map.putAll(dataEx);
                }
                if (map.get("errMsg") == null) {
                    map.put("errMsg", ERR_MSG_FLOOR_RENDER_COLLECTION);
                }
                if (OKLog.D) {
                    OKLog.d(SUB_TAG, "handleFloorRenderCollection do report");
                }
                doReport(map);
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(SUB_TAG, new IllegalArgumentException("CoreMonitor handleFloorRenderCollection error.", error2));
            }
            PersonalCrashReportHelper.postCaughtException(new IllegalArgumentException("CoreMonitor handleFloorRenderCollection error.", error2));
        }
    }

    public final void handleTNCException(@Nullable Map<String, String> dataEx) {
        try {
            if (canReport()) {
                HashMap<String, String> map = new HashMap<>();
                if (dataEx != null) {
                    map.putAll(dataEx);
                }
                if (map.get("errMsg") == null) {
                    map.put("errMsg", ERR_MSG_TNC);
                }
                doReport(map);
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(SUB_TAG, new IllegalArgumentException("CoreMonitor handleTNCException error.", error2));
            }
            PersonalCrashReportHelper.postCaughtException(new IllegalArgumentException("CoreMonitor handleTNCException error.", error2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004c A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:3:0x0003, B:8:0x000d, B:12:0x0016, B:14:0x001a, B:17:0x0020, B:22:0x0035, B:26:0x0057, B:29:0x0085, B:34:0x0092, B:35:0x00a8, B:41:0x00c7, B:24:0x004c, B:38:0x00af), top: B:48:0x0003, inners: #1 }] */
    public final void handleTNExceptionReport(@Nullable Context context, @Nullable String type, @Nullable String templateId, @Nullable String floorId, @Nullable Throwable throwable) {
        String simpleName;
        try {
            if (canReport()) {
                String strResolve = throwable != null ? ResolveException.resolve(throwable) : null;
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    if ((Intrinsics.areEqual(activity.getClass().getSimpleName(), XView2Constants.MAIN_FRAME_ACTIVITY_TAG) ? activity : null) != null) {
                        simpleName = "JDPersonalFragment_" + JDBModeUtils.getCurrentMode();
                        if (simpleName == null) {
                            simpleName = activity.getClass().getSimpleName();
                        }
                    } else {
                        simpleName = activity.getClass().getSimpleName();
                    }
                } else {
                    simpleName = "MyJD_UNKNOWN";
                }
                TaroNativeExceptionReporter.ExceptionInfo exceptionInfoBuild = new TaroNativeExceptionReporter.ExceptionInfo.Builder().setType(type).setException(strResolve).setFloorId(floorId).setTemplateId(templateId).setExtra(simpleName).setModule(BaseCoreMonitor.MODULE_NAME).build();
                doTNReport(exceptionInfoBuild);
                if (PersonalSwitchManager.printLogDegrade()) {
                    return;
                }
                boolean flag = OKLog.I;
                if ((flag ? Boolean.valueOf(flag) : null) != null) {
                    OKLog.i(SUB_TAG, "handleTNExceptionReport do report, info: " + exceptionInfoBuild.toMap());
                }
                if (PersonalSwitchManager.logXDegrade()) {
                    return;
                }
                try {
                    JDCLogUtils.log(2, SUB_TAG, "handleTNExceptionReport do report, info: " + exceptionInfoBuild.toMap());
                } catch (Throwable error2) {
                    CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                }
            }
        } catch (Throwable error3) {
            if (OKLog.D) {
                OKLog.d(SUB_TAG, new IllegalArgumentException("CoreMonitor handleTNExceptionReport error.", error3));
            }
            PersonalCrashReportHelper.postCaughtException(new IllegalArgumentException("CoreMonitor handleTNExceptionReport error.", error3));
        }
    }

    public final void handleTNRequestExceptionReport(@Nullable Map<String, String> dataEx) {
        try {
            if (canReport()) {
                HashMap<String, String> map = new HashMap<>();
                if (dataEx != null) {
                    map.putAll(dataEx);
                }
                if (map.get("errMsg") == null) {
                    map.put("errMsg", ERR_MSG_TN_REQUEST);
                }
                if (OKLog.D) {
                    OKLog.d(SUB_TAG, "handleTNRequestExceptionReport do report");
                }
                doReport(map);
                if (PersonalSwitchManager.printLogDegrade()) {
                    return;
                }
                boolean flag = OKLog.I;
                Boolean boolValueOf = Boolean.valueOf(flag);
                if (!flag) {
                    boolValueOf = null;
                }
                if (boolValueOf != null) {
                    OKLog.i(SUB_TAG, "handleTNRequestExceptionReport do report, info: " + map);
                }
                if (PersonalSwitchManager.logXDegrade()) {
                    return;
                }
                try {
                    JDCLogUtils.log(2, SUB_TAG, "handleTNRequestExceptionReport do report, info: " + map);
                } catch (Throwable error2) {
                    CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                }
            }
        } catch (Throwable error3) {
            if (OKLog.D) {
                OKLog.d(SUB_TAG, new IllegalArgumentException("CoreMonitor handleTNRequestExceptionReport error.", error3));
            }
            PersonalCrashReportHelper.postCaughtException(new IllegalArgumentException("CoreMonitor handleTNRequestExceptionReport error.", error3));
        }
    }

    public final void handleTaroExceptionReport(@Nullable Map<String, String> dataEx) {
        String string;
        try {
            if (canReport()) {
                HashMap<String, String> map = new HashMap<>();
                if (dataEx == null || (string = dataEx.toString()) == null) {
                    string = "";
                }
                if (map.get("errMsg") == null) {
                    map.put("errMsg", ERR_MSG_TARO_REQUEST);
                }
                if (map.get("exception") == null && string.length() != 0) {
                    map.put("exception", string);
                }
                if (OKLog.D) {
                    OKLog.d(SUB_TAG, "handleTaroExceptionReport do report");
                }
                doReport(map);
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(SUB_TAG, new IllegalArgumentException("CoreMonitor handleTaroExceptionReport error.", error2));
            }
            PersonalCrashReportHelper.postCaughtException(new IllegalArgumentException("CoreMonitor handleTaroExceptionReport error.", error2));
        }
    }

    public final void handleUserResponseCacheReport(@Nullable Map<String, String> dataEx) {
        try {
            if (canReport()) {
                HashMap<String, String> map = new HashMap<>();
                if (dataEx != null) {
                    map.putAll(dataEx);
                }
                if (map.get("errMsg") == null) {
                    map.put("errMsg", ERR_MSG_GET_USER_RESPONSE_CACHE);
                }
                if (OKLog.D) {
                    OKLog.d(SUB_TAG, "handleUserResponseCacheReport do report");
                }
                doReport(map);
                if (PersonalSwitchManager.printLogDegrade()) {
                    return;
                }
                boolean flag = OKLog.I;
                Boolean boolValueOf = Boolean.valueOf(flag);
                if (!flag) {
                    boolValueOf = null;
                }
                if (boolValueOf != null) {
                    OKLog.i(SUB_TAG, "handleUserResponseCacheReport do report, info: " + map);
                }
                if (PersonalSwitchManager.logXDegrade()) {
                    return;
                }
                try {
                    JDCLogUtils.log(2, SUB_TAG, "handleUserResponseCacheReport do report, info: " + map);
                } catch (Throwable error2) {
                    CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                }
            }
        } catch (Throwable error3) {
            if (OKLog.D) {
                OKLog.d(SUB_TAG, new IllegalArgumentException("CoreMonitor handleUserResponseCacheReport error.", error3));
            }
            PersonalCrashReportHelper.postCaughtException(new IllegalArgumentException("CoreMonitor handleUserResponseCacheReport error.", error3));
        }
    }
}
