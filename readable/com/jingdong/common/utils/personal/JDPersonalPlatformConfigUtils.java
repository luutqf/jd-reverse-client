package com.jingdong.common.utils.personal;

import android.text.TextUtils;
import com.jd.framework.json.JDJSONObject;
import com.jd.lib.personal.core.common.utils.Revision2026Config;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.entity.LbsAddrInfo;
import com.jingdong.common.entity.personal.PlatformOthers;
import com.jingdong.common.impl.UtilFactory;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.lbs.jdlocation.JDLocationCache;
import com.jingdong.common.lbs.jdlocation.JDLocationCacheOption;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.protocol.parse.IJsonParse;
import com.jingdong.common.utils.CartHttpSetting;
import com.jingdong.common.utils.FloatLayerADUtil;
import com.jingdong.common.utils.NpsTimeUtil;
import com.jingdong.common.utils.PersonalNetDataManager;
import com.jingdong.common.utils.TraceCustomUtil;
import com.jingdong.common.utils.inter.JDOverseasUtil;
import com.jingdong.common.utils.personal.extensions.LogExtensionsKt;
import com.jingdong.common.utils.personal.platform.IPersonalPlatformHttp;
import com.jingdong.common.utils.wm.PersonalWMUtils;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.config.HostConstants;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.pdj.libcore.address.LbsAddressEntity;
import com.jingdong.pdj.libcore.address.LbsAddressSDK;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.platform.floor.entity.BaseTemplateEntity;
import com.taro.api.TaroAppContext;
import java.util.HashSet;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import kotlin.jvm.functions.Function0;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/JDPersonalPlatformConfigUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`LBS_SOURCE`、`MENU_SOURCE_TYPE_DYNAMIC`、`MENU_SOURCE_TYPE_STATIC`。
 *
 * <h3>成员方法（21 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>addTraceTime</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>checkDynamicMenuSource</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>doRequest</code></td><td>6</td></tr>
 * <tr><td>8</td><td>public</td><td><code>fetchPersonInfoBusinessInfo</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getPersonInfoBusinessInfo</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onGetCache</code></td><td>2</td></tr>
 * <tr><td>11</td><td>private</td><td><code>handleCommonRequestParams</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>handleLocationInfo</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>stopTraceTime</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getPersonInfoBusinessInfo</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getPersonInfoBusinessInfo</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getPersonInfoBusinessInfo</code></td><td>3</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getPersonInfoBusinessInfo</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getPersonInfoBusinessInfo</code></td><td>4</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getPersonInfoBusinessInfo</code></td><td>5</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onGetCache</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getPersonInfoBusinessInfo</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDPersonalPlatformConfigUtils {
    private static final String CLOG_DO_FETCH = "Personal.JDPersonalPlatformConfigUtils.fetchPersonInfoBusinessInfo";
    private static final String CLOG_DO_REQUEST = "Personal.JDPersonalPlatformConfigUtils.doRequest";
    private static final String DEFAULT_MENU_TIMESTAMP = "0";
    public static String LBS_SOURCE = "MyJD_LBS";
    public static final String MENU_SOURCE_TYPE_DYNAMIC = "0";
    public static final String MENU_SOURCE_TYPE_STATIC = "1";
    private static final String TAG = "JDPersonalPlatformConfigUtils";
    private static String lastMenuTimeStamp = "0";

    /* JADX INFO: renamed from: com.jingdong.common.utils.personal.JDPersonalPlatformConfigUtils$2, reason: invalid class name */
    class AnonymousClass2 implements HttpGroup.OnCommonListener {
        final /* synthetic */ PersonInfoBusinessCallback val$callback;
        final /* synthetic */ String val$menuStaticSource;

        AnonymousClass2(String text2, PersonInfoBusinessCallback personInfoBusinessCallback) {
            this.val$menuStaticSource = text2;
            this.val$callback = personInfoBusinessCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$onEnd$0() {
            return "request onEnd with error";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Throwable lambda$onEnd$1(Exception exc) {
            return exc;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$onEnd$2() {
            return "request callback success";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$onEnd$3() {
            return "request onEnd with error";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Throwable lambda$onEnd$4(Exception exc) {
            return exc;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$onError$5() {
            return "request end error";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Throwable lambda$onError$6(Exception exc) {
            return exc;
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
        public void onEnd(HttpResponse httpResponse) {
            List<BaseTemplateEntity> list;
            JDPersonalPlatformConfigUtils.addTraceTime(TraceCustomUtil.TIME_NET_END, this.val$menuStaticSource);
            if (httpResponse == null || httpResponse.getCode() != 0) {
                if (this.val$callback != null) {
                    final IllegalArgumentException illegalArgumentException = new IllegalArgumentException(String.format("onEnd get error httpResponse is null: %s, code: %s", Boolean.valueOf(httpResponse == null), Integer.valueOf(httpResponse != null ? httpResponse.getCode() : -1)));
                    this.val$callback.onError(illegalArgumentException);
                    LogExtensionsKt.logD(JDPersonalPlatformConfigUtils.CLOG_DO_REQUEST, new Function0() { // from class: com.jingdong.common.utils.personal.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JDPersonalPlatformConfigUtils.AnonymousClass2.lambda$onEnd$0();
                        }
                    }, new Function0() { // from class: com.jingdong.common.utils.personal.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JDPersonalPlatformConfigUtils.AnonymousClass2.lambda$onEnd$1(illegalArgumentException);
                        }
                    });
                    return;
                }
                return;
            }
            IJsonParse jsonParser = UtilFactory.getInstance().getJsonParser();
            if (jsonParser == null) {
                if (this.val$callback != null) {
                    final IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("onEnd get error jsonParse is null");
                    this.val$callback.onError(illegalArgumentException2);
                    LogExtensionsKt.logD(JDPersonalPlatformConfigUtils.CLOG_DO_REQUEST, new Function0() { // from class: com.jingdong.common.utils.personal.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JDPersonalPlatformConfigUtils.AnonymousClass2.lambda$onEnd$3();
                        }
                    }, new Function0() { // from class: com.jingdong.common.utils.personal.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JDPersonalPlatformConfigUtils.AnonymousClass2.lambda$onEnd$4(illegalArgumentException2);
                        }
                    });
                    return;
                }
                return;
            }
            JDJSONObject jDJSONObjectOptJSONObject = httpResponse.getFastJsonObject().optJSONObject("others");
            if (jDJSONObjectOptJSONObject != null) {
                PlatformOthers platformOthers = (PlatformOthers) jsonParser.parseJsonToObject(jDJSONObjectOptJSONObject.toString(), PlatformOthers.class);
                if (platformOthers != null) {
                    if (!TextUtils.isEmpty(platformOthers.menuTimeStamp) && !TextUtils.equals(platformOthers.menuTimeStamp, "0")) {
                        JDPersonalPlatformConfigUtils.lastMenuTimeStamp = platformOthers.menuTimeStamp;
                    }
                    platformOthers.preProcess();
                }
                if (TextUtils.equals(this.val$menuStaticSource, "0")) {
                    Revision2026Config.updateRevision2026(jDJSONObjectOptJSONObject.optInt(Revision2026Config.KEY_REVISION_2026, 0));
                }
                if (platformOthers != null && (list = platformOthers.floors) != null && !list.isEmpty()) {
                    PersonalStaticConfigCacheHelper.doSave(jDJSONObjectOptJSONObject.toString());
                    PersonalNetDataManager.INSTANCE.setUpdate(true);
                }
            }
            JDPersonalPlatformConfigUtils.addTraceTime(TraceCustomUtil.TIME_NET_END_CALLBACK, this.val$menuStaticSource);
            JDPersonalPlatformConfigUtils.stopTraceTime(TraceCustomUtil.TIME_TOTAL, this.val$menuStaticSource);
            PersonInfoBusinessCallback personInfoBusinessCallback = this.val$callback;
            if (personInfoBusinessCallback != null) {
                personInfoBusinessCallback.onSuccess(httpResponse);
                LogExtensionsKt.logD(JDPersonalPlatformConfigUtils.CLOG_DO_REQUEST, (Function0<String>) new Function0() { // from class: com.jingdong.common.utils.personal.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JDPersonalPlatformConfigUtils.AnonymousClass2.lambda$onEnd$2();
                    }
                });
            }
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
        public void onError(HttpError httpError) {
            final IllegalArgumentException illegalArgumentException = httpError != null ? new IllegalArgumentException(String.format("onError errorCode: %s, errorMessage: %s", httpError.getErrorCodeStr(), httpError.getMessage()), httpError) : null;
            LogExtensionsKt.logD(JDPersonalPlatformConfigUtils.CLOG_DO_REQUEST, new Function0() { // from class: com.jingdong.common.utils.personal.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JDPersonalPlatformConfigUtils.AnonymousClass2.lambda$onError$5();
                }
            }, new Function0() { // from class: com.jingdong.common.utils.personal.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JDPersonalPlatformConfigUtils.AnonymousClass2.lambda$onError$6(illegalArgumentException);
                }
            });
            PersonInfoBusinessCallback personInfoBusinessCallback = this.val$callback;
            if (personInfoBusinessCallback != null) {
                personInfoBusinessCallback.onError(illegalArgumentException);
            }
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
        public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
        }
    }

    /* JADX INFO: renamed from: com.jingdong.common.utils.personal.JDPersonalPlatformConfigUtils$4, reason: invalid class name */
    class AnonymousClass4 implements HttpGroup.OnCommonListener {
        final /* synthetic */ PersonInfoBusinessCallback val$callback;
        final /* synthetic */ IPersonalPlatformHttp val$httpSettingUtil;
        final /* synthetic */ String val$menuStaticSource;

        AnonymousClass4(IPersonalPlatformHttp iPersonalPlatformHttp, String text2, PersonInfoBusinessCallback personInfoBusinessCallback) {
            this.val$httpSettingUtil = iPersonalPlatformHttp;
            this.val$menuStaticSource = text2;
            this.val$callback = personInfoBusinessCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$onEnd$0() {
            return "request new onEnd with error";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Throwable lambda$onEnd$1(Exception exc) {
            return exc;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$onEnd$2() {
            return "request new callback success";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$onEnd$3() {
            return "request new callback error";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Throwable lambda$onEnd$4(Exception exc) {
            return exc;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$onError$5() {
            return "request new end error";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Throwable lambda$onError$6(Exception exc) {
            return exc;
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
        public void onEnd(HttpResponse httpResponse) {
            List<BaseTemplateEntity> list;
            if (JDPersonalPlatformConfigUtils.checkDynamicMenuSource(this.val$httpSettingUtil)) {
                TraceCustomUtil.addExtraInfo("handleRequest1-1", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
                TraceCustomUtil.addExtraInfo("handleRequest2-1", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
            }
            JDPersonalPlatformConfigUtils.addTraceTime(TraceCustomUtil.TIME_NET_END, this.val$menuStaticSource);
            if (httpResponse == null || httpResponse.getCode() != 0) {
                final IllegalArgumentException illegalArgumentException = new IllegalArgumentException(String.format("onEnd get error httpResponse is null: %s, code: %s", Boolean.valueOf(httpResponse == null), Integer.valueOf(httpResponse != null ? httpResponse.getCode() : -1)));
                PersonInfoBusinessCallback personInfoBusinessCallback = this.val$callback;
                if (personInfoBusinessCallback != null) {
                    personInfoBusinessCallback.onError(illegalArgumentException);
                }
                LogExtensionsKt.logD(JDPersonalPlatformConfigUtils.CLOG_DO_FETCH, new Function0() { // from class: com.jingdong.common.utils.personal.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JDPersonalPlatformConfigUtils.AnonymousClass4.lambda$onEnd$0();
                    }
                }, new Function0() { // from class: com.jingdong.common.utils.personal.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JDPersonalPlatformConfigUtils.AnonymousClass4.lambda$onEnd$1(illegalArgumentException);
                    }
                });
                return;
            }
            if (JDPersonalPlatformConfigUtils.checkDynamicMenuSource(this.val$httpSettingUtil)) {
                TraceCustomUtil.addExtraInfo("handleRequest2-2", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
            }
            IJsonParse jsonParser = UtilFactory.getInstance().getJsonParser();
            if (jsonParser == null) {
                if (this.val$callback != null) {
                    final IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("onEnd get error jsonParse is null");
                    this.val$callback.onError(illegalArgumentException2);
                    LogExtensionsKt.logD(JDPersonalPlatformConfigUtils.CLOG_DO_FETCH, new Function0() { // from class: com.jingdong.common.utils.personal.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JDPersonalPlatformConfigUtils.AnonymousClass4.lambda$onEnd$3();
                        }
                    }, new Function0() { // from class: com.jingdong.common.utils.personal.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JDPersonalPlatformConfigUtils.AnonymousClass4.lambda$onEnd$4(illegalArgumentException2);
                        }
                    });
                }
                if (JDPersonalPlatformConfigUtils.checkDynamicMenuSource(this.val$httpSettingUtil)) {
                    TraceCustomUtil.addExtraInfo("handleRequest1-1", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
                    return;
                }
                return;
            }
            JDJSONObject jDJSONObjectOptJSONObject = httpResponse.getFastJsonObject().optJSONObject("others");
            if (jDJSONObjectOptJSONObject != null) {
                PlatformOthers platformOthers = (PlatformOthers) jsonParser.parseJsonToObject(jDJSONObjectOptJSONObject.toString(), PlatformOthers.class);
                if (JDPersonalPlatformConfigUtils.checkDynamicMenuSource(this.val$httpSettingUtil)) {
                    TraceCustomUtil.addExtraInfo("handleRequest2-2", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
                }
                if (platformOthers != null) {
                    if (JDPersonalPlatformConfigUtils.checkDynamicMenuSource(this.val$httpSettingUtil)) {
                        TraceCustomUtil.addExtraInfo("handleRequest2-3", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
                    }
                    if (!TextUtils.isEmpty(platformOthers.menuTimeStamp) && !TextUtils.equals(platformOthers.menuTimeStamp, "0")) {
                        JDPersonalPlatformConfigUtils.lastMenuTimeStamp = platformOthers.menuTimeStamp;
                    }
                    platformOthers.preProcess();
                    if (JDPersonalPlatformConfigUtils.checkDynamicMenuSource(this.val$httpSettingUtil)) {
                        TraceCustomUtil.addExtraInfo("handleRequest2-3", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
                    }
                }
                if (TextUtils.equals(this.val$menuStaticSource, "0")) {
                    Revision2026Config.updateRevision2026(jDJSONObjectOptJSONObject.optInt(Revision2026Config.KEY_REVISION_2026, 0));
                }
                if (platformOthers != null && (list = platformOthers.floors) != null && !list.isEmpty()) {
                    if (JDPersonalPlatformConfigUtils.checkDynamicMenuSource(this.val$httpSettingUtil)) {
                        TraceCustomUtil.addExtraInfo("handleRequest2-4", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
                    }
                    PersonalStaticConfigCacheHelper.doSave(jDJSONObjectOptJSONObject.toString());
                    PersonalNetDataManager.INSTANCE.setUpdate(true);
                    if (JDPersonalPlatformConfigUtils.checkDynamicMenuSource(this.val$httpSettingUtil)) {
                        TraceCustomUtil.addExtraInfo("handleRequest2-4", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
                    }
                }
            }
            JDPersonalPlatformConfigUtils.addTraceTime(TraceCustomUtil.TIME_NET_END_CALLBACK, this.val$menuStaticSource);
            JDPersonalPlatformConfigUtils.stopTraceTime(TraceCustomUtil.TIME_TOTAL, this.val$menuStaticSource);
            PersonInfoBusinessCallback personInfoBusinessCallback2 = this.val$callback;
            if (personInfoBusinessCallback2 != null) {
                personInfoBusinessCallback2.onSuccess(httpResponse);
                LogExtensionsKt.logD(JDPersonalPlatformConfigUtils.CLOG_DO_FETCH, (Function0<String>) new Function0() { // from class: com.jingdong.common.utils.personal.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JDPersonalPlatformConfigUtils.AnonymousClass4.lambda$onEnd$2();
                    }
                });
            }
            if (JDPersonalPlatformConfigUtils.checkDynamicMenuSource(this.val$httpSettingUtil)) {
                TraceCustomUtil.addExtraInfo("handleRequest2-1", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
            }
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
        public void onError(HttpError httpError) {
            final IllegalArgumentException illegalArgumentException = httpError != null ? new IllegalArgumentException(String.format("onError errorCode: %s, errorMessage: %s", httpError.getErrorCodeStr(), httpError.getMessage()), httpError) : null;
            LogExtensionsKt.logD(JDPersonalPlatformConfigUtils.CLOG_DO_REQUEST, new Function0() { // from class: com.jingdong.common.utils.personal.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JDPersonalPlatformConfigUtils.AnonymousClass4.lambda$onError$5();
                }
            }, new Function0() { // from class: com.jingdong.common.utils.personal.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JDPersonalPlatformConfigUtils.AnonymousClass4.lambda$onError$6(illegalArgumentException);
                }
            });
            PersonInfoBusinessCallback personInfoBusinessCallback = this.val$callback;
            if (personInfoBusinessCallback != null) {
                personInfoBusinessCallback.onError(illegalArgumentException);
            }
            if (JDPersonalPlatformConfigUtils.checkDynamicMenuSource(this.val$httpSettingUtil)) {
                TraceCustomUtil.addExtraInfo("handleRequest1-1", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
            }
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
        public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void addTraceTime(String text2, String text22) {
        TraceCustomUtil.addTraceTime(text2, text22);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean checkDynamicMenuSource(IPersonalPlatformHttp iPersonalPlatformHttp) {
        boolean zEquals = iPersonalPlatformHttp == null ? false : TextUtils.equals(iPersonalPlatformHttp.getMenuStaticSourceConfig(), "0");
        if (OKLog.D) {
            OKLog.d(TAG, "checkDynamicMenuSource result:" + zEquals);
        }
        return zEquals;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void doRequest(boolean flag, String text2, String text22, HashSet<String> hashSet, String text3, PersonInfoBusinessCallback personInfoBusinessCallback) {
        LogExtensionsKt.logD(CLOG_DO_REQUEST, (Function0<String>) new Function0() { // from class: com.jingdong.common.utils.personal.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JDPersonalPlatformConfigUtils.lambda$doRequest$0();
            }
        });
        final HttpSetting httpSetting = new HttpSetting();
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setHost(HostConfig.getInstance().getHost(HostConstants.PERSONAL_HOST));
        httpSetting.setFunctionId(PersonalWMUtils.getFunctionId());
        httpSetting.putJsonParam("menuStaticSource", text2);
        httpSetting.putJsonParam("menuTimeStamp", text22);
        httpSetting.putJsonParam("taroSDKVersion", TaroAppContext.getSDKVersion());
        if (NpsTimeUtil.judgeShowNps(NpsTimeUtil.FUNCTION_FLOAT_NPS)) {
            httpSetting.putJsonParam("callNPS", "1");
        } else {
            httpSetting.putJsonParam("callNPS", "0");
        }
        if (NpsTimeUtil.judgeShowNps(NpsTimeUtil.FUNCTION_FLOAT_CJH)) {
            httpSetting.putJsonParam("callCJH", "1");
        } else {
            httpSetting.putJsonParam("callCJH", "0");
        }
        if (!FloatLayerADUtil.getAdFourTypeCloseSuList().isEmpty()) {
            httpSetting.putJsonParam("shieldFucIds", FloatLayerADUtil.getAdFourTypeCloseSuList());
        }
        if (!TextUtils.isEmpty(text3)) {
            httpSetting.putJsonParam("refreshEnable", text3);
        }
        handleLocationInfo(httpSetting);
        handleCommonRequestParams(httpSetting);
        httpSetting.setEffect(0);
        httpSetting.setEnableGatewayQueue(!flag);
        httpSetting.setTopPriority(!flag);
        httpSetting.setListener(new AnonymousClass2(text2, personInfoBusinessCallback));
        addTraceTime(TraceCustomUtil.TIME_CREATE_HTTP_SETTING, text2);
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
        LogExtensionsKt.logD(CLOG_DO_REQUEST, (Function0<String>) new Function0() { // from class: com.jingdong.common.utils.personal.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JDPersonalPlatformConfigUtils.lambda$doRequest$1(httpSetting);
            }
        });
    }

    public static void fetchPersonInfoBusinessInfo(IPersonalPlatformHttp iPersonalPlatformHttp, PersonInfoBusinessCallback personInfoBusinessCallback) {
        LogExtensionsKt.logD(CLOG_DO_FETCH, (Function0<String>) new Function0() { // from class: com.jingdong.common.utils.personal.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JDPersonalPlatformConfigUtils.lambda$fetchPersonInfoBusinessInfo$2();
            }
        });
        if (iPersonalPlatformHttp == null || iPersonalPlatformHttp.getHttpSetting() == null) {
            LogExtensionsKt.logD(CLOG_DO_FETCH, (Function0<String>) new Function0() { // from class: com.jingdong.common.utils.personal.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JDPersonalPlatformConfigUtils.lambda$fetchPersonInfoBusinessInfo$3();
                }
            });
            return;
        }
        if (checkDynamicMenuSource(iPersonalPlatformHttp)) {
            TraceCustomUtil.addExtraInfo("handleRequest1", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
        }
        final HttpSetting httpSetting = iPersonalPlatformHttp.getHttpSetting();
        String menuStaticSource = iPersonalPlatformHttp.getMenuStaticSourceConfig();
        httpSetting.putJsonParam("menuStaticSource", menuStaticSource);
        httpSetting.putJsonParam("menuTimeStamp", lastMenuTimeStamp);
        handleCommonRequestParams(httpSetting);
        httpSetting.setListener(new AnonymousClass4(iPersonalPlatformHttp, menuStaticSource, personInfoBusinessCallback));
        addTraceTime(TraceCustomUtil.TIME_CREATE_HTTP_SETTING, menuStaticSource);
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
        if (checkDynamicMenuSource(iPersonalPlatformHttp)) {
            TraceCustomUtil.addExtraInfo("handleRequest1-1", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
            TraceCustomUtil.addExtraInfo("handleRequest1", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
        }
        LogExtensionsKt.logD(CLOG_DO_REQUEST, (Function0<String>) new Function0() { // from class: com.jingdong.common.utils.personal.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JDPersonalPlatformConfigUtils.lambda$fetchPersonInfoBusinessInfo$4(httpSetting);
            }
        });
    }

    public static void getPersonInfoBusinessInfo(final IPersonalPlatformHttp iPersonalPlatformHttp, final PersonInfoBusinessCallback personInfoBusinessCallback) {
        if (iPersonalPlatformHttp == null) {
            return;
        }
        if (OKLog.D) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getPersonInfoBusinessInfo menu static source:");
            sb2.append(TextUtils.isEmpty(iPersonalPlatformHttp.getMenuStaticSourceConfig()) ? TNConstants.NULL_VALUE : iPersonalPlatformHttp.getMenuStaticSourceConfig());
            OKLog.d(TAG, sb2.toString());
        }
        if (checkDynamicMenuSource(iPersonalPlatformHttp)) {
            TraceCustomUtil.addExtraInfo("handleRequest0", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
        }
        final String menuStaticSource = iPersonalPlatformHttp.getMenuStaticSourceConfig();
        TraceCustomUtil.init();
        if (TextUtils.equals(lastMenuTimeStamp, "0")) {
            if (checkDynamicMenuSource(iPersonalPlatformHttp)) {
                TraceCustomUtil.addExtraInfo("handleRequest0-1", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
            }
            PersonalStaticConfigCacheHelper.getCache(new PersonalStaticConfigCacheHelper.GetCacheCallback() { // from class: com.jingdong.common.utils.personal.JDPersonalPlatformConfigUtils.3
                @Override // com.jingdong.common.utils.personal.PersonalStaticConfigCacheHelper.GetCacheCallback
                public void onGetCache(@Nullable String text2, @Nonnull String text22) {
                    if (JDPersonalPlatformConfigUtils.checkDynamicMenuSource(iPersonalPlatformHttp)) {
                        TraceCustomUtil.addExtraInfo("handleRequest0-1", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
                    }
                    if (OKLog.D) {
                        OKLog.d(JDPersonalPlatformConfigUtils.TAG, String.format("onGetCache menuTimeStamp:%s \njsonString:%s", text22, text2));
                    }
                    JDPersonalPlatformConfigUtils.addTraceTime(TraceCustomUtil.TIME_STATIC_CONFIG_CACHE, menuStaticSource);
                    JDPersonalPlatformConfigUtils.lastMenuTimeStamp = text22;
                    JDPersonalPlatformConfigUtils.fetchPersonInfoBusinessInfo(iPersonalPlatformHttp, personInfoBusinessCallback);
                }
            });
        } else {
            fetchPersonInfoBusinessInfo(iPersonalPlatformHttp, personInfoBusinessCallback);
        }
        TraceCustomUtil.addExtraInfo("handleRequest0", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
    }

    private static void handleCommonRequestParams(HttpSetting httpSetting) {
        if (httpSetting == null) {
            return;
        }
        try {
            httpSetting.putJsonParam("overseas", String.valueOf(JDOverseasUtil.getCurrentOverseasArea()));
        } catch (Throwable unused) {
        }
    }

    private static void handleLocationInfo(HttpSetting httpSetting) {
        String text2;
        LbsAddrInfo lbsAddrInfo;
        if (httpSetting == null) {
            return;
        }
        JDLocationCacheOption jDLocationCacheOption = new JDLocationCacheOption();
        jDLocationCacheOption.setBusinessId(JDPersonalStaticConfigUtils.LBS_ID);
        JDLocation location = JDLocationCache.getInstance().getLocation(jDLocationCacheOption);
        if (location == null || (location.getLng() == HourlyGoAddressHelper.ADDRESS_INVALID && location.getLat() == HourlyGoAddressHelper.ADDRESS_INVALID && location.getProvinceId() == 1 && location.getCityId() == 0 && location.getDistrictId() == 0 && location.getTownId() == 0)) {
            text2 = null;
        } else {
            text2 = location.getProvinceId() + "_" + location.getCityId() + "_" + location.getDistrictId() + "_" + location.getTownId();
        }
        if (text2 == null) {
            text2 = HourlyGoAddressHelper.AREA_INVALID;
        }
        httpSetting.putJsonParam(CartHttpSetting.KEY_LOCATION_AREA, text2);
        LbsAddressEntity lBSLocation = LbsAddressSDK.INSTANCE.getInstance().getLBSLocation(LBS_SOURCE, null);
        if (lBSLocation == null || (lbsAddrInfo = lBSLocation.address) == null) {
            return;
        }
        httpSetting.putJsonParam("lbsArea", lbsAddrInfo.provinceId + "_" + lbsAddrInfo.cityId + "_" + lbsAddrInfo.countyId + "_" + lbsAddrInfo.townId);
        if (!TextUtils.isEmpty(lbsAddrInfo.longitude)) {
            httpSetting.putJsonParam("lbsLng", lbsAddrInfo.longitude);
        }
        if (TextUtils.isEmpty(lbsAddrInfo.latitude)) {
            return;
        }
        httpSetting.putJsonParam("lbsLat", lbsAddrInfo.latitude);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$doRequest$0() {
        return "request start";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$doRequest$1(HttpSetting httpSetting) {
        return "request params: " + httpSetting.getJsonParamsString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$fetchPersonInfoBusinessInfo$2() {
        return "request new start";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$fetchPersonInfoBusinessInfo$3() {
        return "request new end error httpSettingUtil invalid";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$fetchPersonInfoBusinessInfo$4(HttpSetting httpSetting) {
        return "request new param " + httpSetting.getJsonParamsString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void stopTraceTime(String text2, String text22) {
        TraceCustomUtil.stop(text2, text22);
    }

    public static void getPersonInfoBusinessInfo(String text2) {
        getPersonInfoBusinessInfo(false, text2, null, null);
    }

    public static void getPersonInfoBusinessInfo(HashSet<String> hashSet, PersonInfoBusinessCallback personInfoBusinessCallback) {
        getPersonInfoBusinessInfo(false, "0", hashSet, personInfoBusinessCallback);
    }

    public static void getPersonInfoBusinessInfo(HashSet<String> hashSet, String text2, PersonInfoBusinessCallback personInfoBusinessCallback) {
        getPersonInfoBusinessInfo(false, "0", hashSet, text2, personInfoBusinessCallback);
    }

    public static void getPersonInfoBusinessInfo(boolean flag, String text2) {
        getPersonInfoBusinessInfo(flag, text2, null, null);
    }

    public static void getPersonInfoBusinessInfo(boolean flag, String text2, HashSet<String> hashSet, PersonInfoBusinessCallback personInfoBusinessCallback) {
        getPersonInfoBusinessInfo(flag, text2, hashSet, null, personInfoBusinessCallback);
    }

    public static void getPersonInfoBusinessInfo(final boolean flag, final String text2, final HashSet<String> hashSet, final String text22, final PersonInfoBusinessCallback personInfoBusinessCallback) {
        TraceCustomUtil.init();
        if (TextUtils.equals(lastMenuTimeStamp, "0")) {
            PersonalStaticConfigCacheHelper.getCache(new PersonalStaticConfigCacheHelper.GetCacheCallback() { // from class: com.jingdong.common.utils.personal.JDPersonalPlatformConfigUtils.1
                @Override // com.jingdong.common.utils.personal.PersonalStaticConfigCacheHelper.GetCacheCallback
                public void onGetCache(@Nullable String text3, @Nonnull String text4) {
                    if (OKLog.D) {
                        OKLog.d(JDPersonalPlatformConfigUtils.TAG, String.format("onGetCache menuTimeStamp:%s \njsonString:%s", text4, text3));
                    }
                    JDPersonalPlatformConfigUtils.addTraceTime(TraceCustomUtil.TIME_STATIC_CONFIG_CACHE, text2);
                    JDPersonalPlatformConfigUtils.lastMenuTimeStamp = text4;
                    JDPersonalPlatformConfigUtils.doRequest(flag, text2, text4, hashSet, text22, personInfoBusinessCallback);
                }
            });
        } else {
            doRequest(flag, text2, lastMenuTimeStamp, hashSet, text22, personInfoBusinessCallback);
        }
    }

    public static void getPersonInfoBusinessInfo(boolean flag, HashSet<String> hashSet, PersonInfoBusinessCallback personInfoBusinessCallback) {
        getPersonInfoBusinessInfo(flag, "0", hashSet, personInfoBusinessCallback);
    }
}
