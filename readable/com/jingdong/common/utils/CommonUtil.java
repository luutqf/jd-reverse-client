package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.jd.cashier.app.jdlibcutter.protocol.config.SdkGlobalConfig;
import com.jd.cashier.app.jdlibcutter.protocol.pair.PairKey;
import com.jd.cashier.app.jdlibcutter.protocol.pay.unionpay.UnionPayApiKey;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.BaseApplication;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.address.AddressConstant;
import com.jingdong.common.deeplinkhelper.DeeplinkJDpaySdkHelper;
import com.jingdong.common.entity.DesCommonUtils;
import com.jingdong.common.entity.GraduallyPayEntity;
import com.jingdong.common.entity.OctopusPayMessage;
import com.jingdong.common.lbs.jdlocation.JDLocationCache;
import com.jingdong.common.lbs.jdlocation.JDLocationCacheOption;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.ui.JDDialog;
import com.jingdong.common.ui.JDDialogFactory;
import com.jingdong.common.utils.pay.AndroidPayConstants;
import com.jingdong.common.utils.pay.CashierDeskMtaIDs;
import com.jingdong.common.utils.pay.JumpUtils;
import com.jingdong.common.weixin.WeiXinEntity;
import com.jingdong.common.weixin.WeiXinPayUtil;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.config.HostConstants;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpGroupSetting;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.tracker.EventCollector;
import com.unionpay.UPPayAssistEx;

/**
 * 逆向注释：`com/jingdong/common/utils/CommonUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（22 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>androidPay</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>doPayFinishForward</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getSeType</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getUnpayTN</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>pay</code></td><td>2</td></tr>
 * <tr><td>10</td><td>private</td><td><code>queryGetSuccessurl</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>queryPayResult</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>resetCommonValue</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>doJDPay</code></td><td>5</td></tr>
 * <tr><td>14</td><td>public</td><td><code>doPay</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>reDoJDPay</code></td><td>1</td></tr>
 * <tr><td>16</td><td>protected</td><td><code>showNoticeDialogStyle1</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onClick</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>startpay</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>unionAndWeiXinPay</code></td><td>3</td></tr>
 * <tr><td>20</td><td>public</td><td><code>doPayFinishForward</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>queryPayResult</code></td><td>3</td></tr>
 * <tr><td>22</td><td>public</td><td><code>unionAndWeiXinPay</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class CommonUtil extends CommonBase {
    private static final String TAG = "CommonUtil";
    protected static JDLocationCacheOption mLbsCacheOption = new JDLocationCacheOption();
    protected static String seType;

    /* JADX INFO: renamed from: tn, reason: collision with root package name */
    protected static String f37768tn;
    private long lastTounionAndWeiXinPayTimeMillis;
    protected String reAppId;
    protected String reExtendMap;
    protected String reJDPayChannel;
    protected String reSdkParam;

    public static void androidPay(final Activity activity, final String text2, final String text22) {
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22) || activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.utils.CommonUtil.2
            @Override // java.lang.Runnable
            public void run() {
                Activity activity2 = activity;
                if (activity2 != null) {
                    UPPayAssistEx.startSEPay(activity2, null, null, text2, UnionPayApiKey.VALUE_00, text22);
                }
            }
        });
    }

    public static void doPayFinishForward(String text2, final CommonBase.BrowserCashierUrlListener browserCashierUrlListener) {
        queryGetSuccessurl(text2, new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.CommonUtil.5
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                CommonBase.BrowserCashierUrlListener browserCashierUrlListener2;
                JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                try {
                    String string = fastJsonObject.getString("code");
                    Bundle bundle = new Bundle();
                    if (OKLog.I) {
                        OKLog.i(CommonUtil.TAG, "doPayFinishForward.code=" + string);
                    }
                    if ("0".equals(string)) {
                        String string2 = fastJsonObject.getString("data");
                        bundle.putString(PairKey.BUSINESS_MAP_INFO, fastJsonObject.optString(PairKey.BUSINESS_MAP_INFO));
                        if (OKLog.I) {
                            OKLog.i(CommonUtil.TAG, "doPayFinishForward.url=" + string2);
                        }
                        if (fastJsonObject.containsKey("graduallyPay")) {
                            bundle.putSerializable(AndroidPayConstants.INTENT_EXTAS_GRADUALLY_PAY_ENTITY_KEY, new GraduallyPayEntity(fastJsonObject));
                        }
                        String string3 = fastJsonObject.getString("closeWebView");
                        if (!TextUtils.isEmpty(string3)) {
                            bundle.putString("closeWebView", string3);
                        }
                        if (browserCashierUrlListener == null) {
                            return;
                        }
                        if (!TextUtils.isEmpty(string2)) {
                            browserCashierUrlListener.onComplete(string2, bundle);
                            return;
                        }
                        browserCashierUrlListener2 = browserCashierUrlListener;
                    } else {
                        browserCashierUrlListener2 = browserCashierUrlListener;
                        if (browserCashierUrlListener2 == null) {
                            return;
                        }
                    }
                    browserCashierUrlListener2.onError(null);
                } catch (Exception error11) {
                    OKLog.e(CommonUtil.TAG, error11);
                    CommonBase.BrowserCashierUrlListener browserCashierUrlListener3 = browserCashierUrlListener;
                    if (browserCashierUrlListener3 != null) {
                        browserCashierUrlListener3.onError(null);
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                CommonBase.BrowserCashierUrlListener browserCashierUrlListener2 = browserCashierUrlListener;
                if (browserCashierUrlListener2 != null) {
                    browserCashierUrlListener2.onError(null);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                CommonBase.BrowserCashierUrlListener browserCashierUrlListener2 = browserCashierUrlListener;
                if (browserCashierUrlListener2 == null || !(browserCashierUrlListener2 instanceof CommonBase.BrowserAllUrlListener)) {
                    return;
                }
                ((CommonBase.BrowserAllUrlListener) browserCashierUrlListener2).onReady();
            }
        });
    }

    public static String getSeType() {
        return seType;
    }

    public static String getUnpayTN() {
        return f37768tn;
    }

    public static void pay(final Activity activity, final String text2) {
        if (TextUtils.isEmpty(f37768tn) || activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.utils.CommonUtil.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    UPPayAssistEx.startPay(activity, null, null, text2, UnionPayApiKey.VALUE_00);
                } catch (Exception error11) {
                    if (Log.D) {
                        error11.printStackTrace();
                    }
                }
            }
        });
    }

    private static void queryGetSuccessurl(String text2, HttpGroup.OnCommonListener onCommonListener) {
        HttpGroupSetting httpGroupSettingCreateNewSettings = HttpGroupUtils.createNewSettings();
        httpGroupSettingCreateNewSettings.setType(1000);
        httpGroupSettingCreateNewSettings.setMyActivity((Activity) BaseFrameUtil.getInstance().getCurrentMyActivity());
        HttpGroup httpGroup = HttpGroup.getHttpGroup(httpGroupSettingCreateNewSettings);
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setNotifyUser(true);
        httpSetting.setUrl(Configuration.getPayUrl());
        httpSetting.setEffect(1);
        String payAppID = CommonBase.getPayAppID();
        httpSetting.putJsonParam("payId", text2);
        httpSetting.putJsonParam("appId", payAppID);
        httpSetting.putJsonParam("version9Flag", ABTestUtils.is900UIStyle() ? "1" : "0");
        httpSetting.setFunctionId(JumpUtils.FUNCTION_ID_GETSUCCESSURL);
        try {
            mLbsCacheOption.setBusinessId("3ec559ecab741969546695d4c1f725ed");
            String strValueOf = String.valueOf(JDLocationCache.getInstance().getLocation(mLbsCacheOption).getLng());
            String strValueOf2 = String.valueOf(JDLocationCache.getInstance().getLocation(mLbsCacheOption).getLat());
            httpSetting.putJsonParam("longitude", DesCommonUtils.encryptThreeDESECB(strValueOf, SdkGlobalConfig.SHAKING_KEY));
            httpSetting.putJsonParam("latitude", DesCommonUtils.encryptThreeDESECB(strValueOf2, SdkGlobalConfig.SHAKING_KEY));
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d(TAG, "fk_Exception-->" + error11.getMessage());
            }
        }
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setListener(onCommonListener);
        httpGroup.add(httpSetting);
    }

    public static void queryPayResult(JDJSONObject jDJSONObject, CommonBase.BrowserCashierNewUrlListener browserCashierNewUrlListener) {
        queryPayResult(jDJSONObject, browserCashierNewUrlListener, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetCommonValue() {
        this.reAppId = "";
        this.reSdkParam = "";
        this.reExtendMap = "";
    }

    public void doJDPay(String text2, String text22, String text3, String text4, Activity activity) {
        String text5;
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text3)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("APP_ID", text2);
        bundle.putString("PAY_PARAM", text3);
        bundle.putBoolean("JDPAY_TOAST_PRINT", false);
        if (TextUtils.isEmpty(text22)) {
            text5 = "JDPAY_COUNTER";
        } else {
            bundle.putString("JDPAY_CHANNEL_TYPE", text22);
            text5 = "JDPAY_COUNTER_V4";
        }
        bundle.putString("JDPAY_ENTRANCE_VERIFY", text5);
        if (!TextUtils.isEmpty(text4)) {
            bundle.putString("JDPAY_EXTEND_INFO", text4);
        }
        try {
            bundle.putString("SESSIONKEY", UserUtil.getWJLoginHelper().getA2());
        } catch (Exception error11) {
            OKLog.e(TAG, "sessionKey.Exception=", error11);
        }
        DeeplinkJDpaySdkHelper.startJDPayActivityForResult(activity, bundle, 10);
    }

    @Override // com.jingdong.common.utils.ICommon
    public void doPay(Activity activity, String text2) {
        pay(activity, text2);
    }

    public void reDoJDPay(Activity activity) {
        doJDPay(this.reAppId, this.reJDPayChannel, this.reSdkParam, this.reExtendMap, activity);
    }

    protected void showNoticeDialogStyle1(final String text2) {
        BaseApplication.getHandler().post(new Runnable() { // from class: com.jingdong.common.utils.CommonUtil.4
            @Override // java.lang.Runnable
            public void run() {
                final JDDialog jDDialogCreateJdDialogWithStyle1 = JDDialogFactory.getInstance().createJdDialogWithStyle1((Context) BaseFrameUtil.getInstance().getCurrentMyActivity(), text2, com.jingdong.jdsdk.res.StringUtil.f40417ok);
                jDDialogCreateJdDialogWithStyle1.setOnRightButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.CommonUtil.4.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        EventCollector.onViewPreClickedStatic(view);
                        jDDialogCreateJdDialogWithStyle1.cancel();
                    }
                });
                jDDialogCreateJdDialogWithStyle1.show();
            }
        });
    }

    public void startpay(Activity activity, String text2) {
        if (activity != null) {
            try {
                if (!TextUtils.isEmpty(text2)) {
                    if (BaseInfo.isPkgInstalled(activity, "com.octopuscards.nfc_reader")) {
                        activity.startActivityForResult(new Intent("android.intent.action.VIEW", Uri.parse("octopus://payment?token=" + text2)), 10000);
                    } else {
                        showNoticeDialogStyle1("八达通支付失败，请重试或选择其它支付方式");
                    }
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }
    }

    public void unionAndWeiXinPay(final Activity activity, Bundle bundle, final CommonBase.ProgresslListener progresslListener) {
        if (System.currentTimeMillis() - this.lastTounionAndWeiXinPayTimeMillis < 2000) {
            return;
        }
        this.lastTounionAndWeiXinPayTimeMillis = System.currentTimeMillis();
        if (bundle == null) {
            return;
        }
        final String string = bundle.getString("payId");
        final String string2 = bundle.getString("type");
        final String string3 = bundle.getString("jdPayChannel");
        String string4 = bundle.getString("appId");
        if (TextUtils.isEmpty(string4)) {
            string4 = CommonBase.getPayAppID();
        }
        if (TextUtils.isEmpty(string4) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string)) {
            return;
        }
        HttpGroupSetting httpGroupSettingCreateNewSettings = HttpGroupUtils.createNewSettings();
        httpGroupSettingCreateNewSettings.setType(1000);
        httpGroupSettingCreateNewSettings.setMyActivity((Activity) BaseFrameUtil.getInstance().getCurrentMyActivity());
        HttpGroup httpGroup = HttpGroup.getHttpGroup(httpGroupSettingCreateNewSettings);
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setHost(HostConfig.getInstance().getHost(HostConstants.PERSONAL_HOST));
        httpSetting.setNotifyUser(true);
        httpSetting.setUrl(Configuration.getPayUrl());
        if ("4".equals(string2) || "5".equals(string2)) {
            if (!checkSDKForPay()) {
                return;
            }
            httpSetting.setFunctionId(JumpUtils.FUNCTION_ID_UNIONPAYV2);
            httpSetting.putJsonParam("type", string2);
        }
        if ("10".equals(string2)) {
            httpSetting.setFunctionId(JumpUtils.FUNCTION_ID_WEIXINPAY);
        }
        if ("12".equals(string2)) {
            httpSetting.setFunctionId(JumpUtils.FUNCTION_ID_JDPAYV2);
        }
        if ("13".equals(string2)) {
            httpSetting.setFunctionId("qqWalletPay");
        }
        if ("6".equals(string2)) {
            httpSetting.setFunctionId(JumpUtils.FUNCTION_ID_OCTOPUSPAY);
        }
        httpSetting.setEffect(1);
        httpSetting.putJsonParam("payId", string);
        httpSetting.putJsonParam("appId", string4);
        httpSetting.setUseFastJsonParser(true);
        final ExceptionReporter exceptionReporter = new ExceptionReporter(httpSetting);
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.CommonUtil.3
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                CommonUtil commonUtil;
                String text2;
                OctopusPayMessage octopusPayMessage;
                Context baseContext;
                String name;
                StringBuilder sb2;
                CommonBase.ProgresslListener progresslListener2 = progresslListener;
                if (progresslListener2 != null) {
                    progresslListener2.onEnd();
                }
                if (!"4".equals(string2) && !"5".equals(string2)) {
                    if ("10".equals(string2)) {
                        JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                        String strOptString = fastJsonObject.optString("code");
                        String strOptString2 = fastJsonObject.optString("message");
                        JDJSONObject jDJSONObjectOptJSONObject = fastJsonObject.optJSONObject("body");
                        if (OKLog.D) {
                            OKLog.d(CommonUtil.TAG, "weixinpay onEnd() -->> code=" + strOptString + "  message = " + strOptString2);
                        }
                        if (!"0".equals(strOptString)) {
                            CommonUtil.this.showNoticeDialogStyle1("微信支付失败，请重试或选择其它支付方式");
                            baseContext = JdSdk.getInstance().getApplication().getBaseContext();
                            name = CommonUtil.this.getClass().getName();
                            sb2 = new StringBuilder();
                        } else if (jDJSONObjectOptJSONObject != null && jDJSONObjectOptJSONObject.getInnerMap() != null && (jDJSONObjectOptJSONObject.getInnerMap() == null || !jDJSONObjectOptJSONObject.isEmpty())) {
                            WeiXinEntity weiXinEntity = new WeiXinEntity(jDJSONObjectOptJSONObject);
                            WeiXinPayUtil.setWeiXinInfo(weiXinEntity);
                            WeiXinPayUtil.doWeiXinPay(weiXinEntity);
                            return;
                        } else {
                            if (TextUtils.isEmpty(strOptString2)) {
                                strOptString2 = "微信支付失败，请重试或选择其它支付方式";
                            }
                            CommonUtil.this.showNoticeDialogStyle1(strOptString2);
                            baseContext = JdSdk.getInstance().getApplication().getBaseContext();
                            name = CommonUtil.this.getClass().getName();
                            sb2 = new StringBuilder();
                        }
                        sb2.append(string);
                        sb2.append("_-6");
                        JDMtaUtils.onClick(baseContext, CashierDeskMtaIDs.JDCHECKOUT_WEIXIN_PAYRESULT, name, sb2.toString());
                    } else {
                        if (!"12".equals(string2)) {
                            if ("6".equals(string2)) {
                                JDJSONObject fastJsonObject2 = httpResponse.getFastJsonObject();
                                try {
                                    if (httpResponse.getCode() != 0 || (octopusPayMessage = (OctopusPayMessage) JDJSON.parseObject(fastJsonObject2.optJSONObject("payMessage").toJSONString(), OctopusPayMessage.class)) == null || TextUtils.isEmpty(octopusPayMessage.token)) {
                                        CommonUtil.this.showNoticeDialogStyle1("八达通支付失败，请重试或选择其它支付方式");
                                        ExceptionReporter exceptionReporter2 = exceptionReporter;
                                        exceptionReporter2.reportHttpBusinessException(httpResponse);
                                        return;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putSerializable("OctopusPayMessage", octopusPayMessage);
                                        JumpUtils.dataCallBack(bundle2);
                                        CommonUtil.this.startpay(activity, octopusPayMessage.token);
                                        return;
                                    }
                                } catch (Exception error11) {
                                    CommonUtil.this.showNoticeDialogStyle1("八达通支付失败，请重试或选择其它支付方式");
                                    ExceptionReporter.reportExceptionToBugly(error11);
                                    return;
                                }
                            }
                            return;
                        }
                        JDJSONObject fastJsonObject3 = httpResponse.getFastJsonObject();
                        String strOptString3 = fastJsonObject3.optString("code");
                        String strOptString4 = fastJsonObject3.optString("message");
                        String strOptString5 = fastJsonObject3.optString("appId");
                        String strOptString6 = fastJsonObject3.optString("sdkParam");
                        String strOptString7 = fastJsonObject3.optString(PairKey.PRE_PAY_CONTROLL_ACTION_PARAM);
                        if (OKLog.D) {
                            OKLog.d(CommonUtil.TAG, "onEnd -->>jdPayV2 code=" + strOptString3 + " message=" + strOptString4);
                        }
                        if ("0".equals(strOptString3)) {
                            CommonUtil commonUtil2 = CommonUtil.this;
                            commonUtil2.reAppId = strOptString5;
                            commonUtil2.reSdkParam = strOptString6;
                            commonUtil2.reExtendMap = strOptString7;
                            String text22 = string3;
                            commonUtil2.reJDPayChannel = text22;
                            commonUtil2.doJDPay(strOptString5, text22, strOptString6, strOptString7, activity);
                            return;
                        }
                        JDMtaUtils.onClick(JdSdk.getInstance().getApplication().getBaseContext(), CashierDeskMtaIDs.JDCHECKOUT_JDPAYFAIL, CommonUtil.this.getClass().getName(), string + "_0");
                        commonUtil = CommonUtil.this;
                        text2 = "京东支付失败，请重试或选择其它支付方式";
                    }
                    exceptionReporter.reportHttpBusinessException(httpResponse);
                }
                JDJSONObject fastJsonObject4 = httpResponse.getFastJsonObject();
                String strOptString8 = fastJsonObject4.optString("code");
                String strOptString9 = fastJsonObject4.optString("message");
                String strOptString10 = fastJsonObject4.optString("payMessage");
                String strOptString11 = fastJsonObject4.optString("seType");
                if (OKLog.D) {
                    OKLog.d(CommonUtil.TAG, "onEnd -->>unionPayV2 code=" + strOptString8 + "  message=" + strOptString9 + "  seType=" + CommonUtil.seType);
                }
                if ("0".equals(strOptString8)) {
                    CommonUtil.f37768tn = strOptString10;
                    if (!"5".equals(string2) || TextUtils.isEmpty(strOptString11)) {
                        CommonUtil.this.doPay(activity, strOptString10);
                        return;
                    } else {
                        CommonUtil.seType = strOptString11;
                        CommonUtil.androidPay(activity, strOptString10, strOptString11);
                        return;
                    }
                }
                commonUtil = CommonUtil.this;
                text2 = "银联支付失败，请重试或选择其它支付方式";
                commonUtil.showNoticeDialogStyle1(text2);
                exceptionReporter.reportHttpBusinessException(httpResponse);
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                CommonBase.ProgresslListener progresslListener2 = progresslListener;
                if (progresslListener2 != null) {
                    progresslListener2.onError();
                    if ("10".equals(string2)) {
                        JDMtaUtils.onClick(JdSdk.getInstance().getApplication().getBaseContext(), CashierDeskMtaIDs.JDCHECKOUT_WEIXIN_PAYRESULT, CommonUtil.this.getClass().getName(), string + "_-6");
                    }
                    if ("12".equals(string2)) {
                        JDMtaUtils.onClick(JdSdk.getInstance().getApplication().getBaseContext(), CashierDeskMtaIDs.JDCHECKOUT_JDPAYFAIL, CommonUtil.this.getClass().getName(), string + "_0");
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                CommonBase.ProgresslListener progresslListener2 = progresslListener;
                if (progresslListener2 != null) {
                    progresslListener2.onStart();
                }
                CommonUtil.this.resetCommonValue();
            }
        });
        httpGroup.add(httpSetting);
    }

    public static void doPayFinishForward(String text2, final CommonBase.BrowserNewUrlListener browserNewUrlListener) {
        queryGetSuccessurl(text2, new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.CommonUtil.6
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                CommonBase.BrowserNewUrlListener browserNewUrlListener2;
                JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                try {
                    String string = fastJsonObject.getString("code");
                    Bundle bundle = new Bundle();
                    if (OKLog.I) {
                        OKLog.i(CommonUtil.TAG, "doPayFinishForward.code=" + string);
                    }
                    if ("0".equals(string)) {
                        String string2 = fastJsonObject.getString("data");
                        String string3 = fastJsonObject.getString("closeWebView");
                        bundle.putString(PairKey.BUSINESS_MAP_INFO, fastJsonObject.optString(PairKey.BUSINESS_MAP_INFO));
                        if (!TextUtils.isEmpty(string3)) {
                            bundle.putString("closeWebView", string3);
                        }
                        if (OKLog.I) {
                            OKLog.i(CommonUtil.TAG, "doPayFinishForward.url=" + string2);
                        }
                        if (browserNewUrlListener == null) {
                            return;
                        }
                        if (!TextUtils.isEmpty(string2)) {
                            browserNewUrlListener.onComplete(string2);
                            return;
                        }
                        browserNewUrlListener2 = browserNewUrlListener;
                    } else {
                        browserNewUrlListener2 = browserNewUrlListener;
                        if (browserNewUrlListener2 == null) {
                            return;
                        }
                    }
                    browserNewUrlListener2.onError(null);
                } catch (Exception error11) {
                    OKLog.e(CommonUtil.TAG, error11);
                    CommonBase.BrowserNewUrlListener browserNewUrlListener3 = browserNewUrlListener;
                    if (browserNewUrlListener3 != null) {
                        browserNewUrlListener3.onError(null);
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                CommonBase.BrowserNewUrlListener browserNewUrlListener2 = browserNewUrlListener;
                if (browserNewUrlListener2 != null) {
                    browserNewUrlListener2.onError(null);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                CommonBase.BrowserNewUrlListener browserNewUrlListener2 = browserNewUrlListener;
                if (browserNewUrlListener2 == null || !(browserNewUrlListener2 instanceof CommonBase.BrowserAllUrlListener)) {
                    return;
                }
                ((CommonBase.BrowserAllUrlListener) browserNewUrlListener2).onReady();
            }
        });
    }

    public static void queryPayResult(JDJSONObject jDJSONObject, final CommonBase.BrowserCashierNewUrlListener browserCashierNewUrlListener, final int index) {
        HttpGroupSetting httpGroupSettingCreateNewSettings = HttpGroupUtils.createNewSettings();
        httpGroupSettingCreateNewSettings.setType(1000);
        httpGroupSettingCreateNewSettings.setMyActivity((Activity) BaseFrameUtil.getInstance().getCurrentMyActivity());
        HttpGroup httpGroup = HttpGroup.getHttpGroup(httpGroupSettingCreateNewSettings);
        final String strOptString = jDJSONObject.optString(JumpUtils.FUNCTION_ID_OCTOPUSPAY);
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setNotifyUser(true);
        httpSetting.setUrl(Configuration.getPayUrl());
        httpSetting.setEffect(1);
        jDJSONObject.put("appId", (Object) CommonBase.getPayAppID());
        jDJSONObject.put("version9Flag", (Object) (ABTestUtils.is900UIStyle() ? "1" : "0"));
        httpSetting.setJsonParams(jDJSONObject);
        httpSetting.setFunctionId(JumpUtils.FUNCTION_ID_GETSUCCESSURL);
        httpSetting.setUseFastJsonParser(true);
        try {
            mLbsCacheOption.setBusinessId("3ec559ecab741969546695d4c1f725ed");
            String strValueOf = String.valueOf(JDLocationCache.getInstance().getLocation(mLbsCacheOption).getLng());
            String strValueOf2 = String.valueOf(JDLocationCache.getInstance().getLocation(mLbsCacheOption).getLat());
            httpSetting.putJsonParam("longitude", DesCommonUtils.encryptThreeDESECB(strValueOf, SdkGlobalConfig.SHAKING_KEY));
            httpSetting.putJsonParam("latitude", DesCommonUtils.encryptThreeDESECB(strValueOf2, SdkGlobalConfig.SHAKING_KEY));
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d(TAG, "fk_Exception-->" + error11.getMessage());
            }
        }
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.CommonUtil.7
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                CommonBase.BrowserCashierNewUrlListener browserCashierNewUrlListener2;
                CommonBase.BrowserCashierNewUrlListener browserCashierNewUrlListener3;
                JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                try {
                    Bundle bundle = new Bundle();
                    String string = fastJsonObject.getString("data");
                    String string2 = fastJsonObject.getString("closeWebView");
                    boolean zOptBoolean = fastJsonObject.optBoolean(AddressConstant.ADDRESS_LIST_PLUS_KEY);
                    boolean zOptBoolean2 = fastJsonObject.optBoolean("isSkin");
                    String strOptString2 = fastJsonObject.optString("jumpUrl");
                    bundle.putBoolean(AddressConstant.ADDRESS_LIST_PLUS_KEY, zOptBoolean);
                    bundle.putBoolean("isSkin", zOptBoolean2);
                    bundle.putString("jumpUrl", strOptString2);
                    bundle.putString(PairKey.BUSINESS_MAP_INFO, fastJsonObject.optString(PairKey.BUSINESS_MAP_INFO));
                    if (!TextUtils.isEmpty(string2)) {
                        bundle.putString("closeWebView", string2);
                    }
                    int index12 = index;
                    if (index12 == 1) {
                        String string3 = fastJsonObject.getString("octopusNotifyFlag");
                        if (TextUtils.isEmpty(string3)) {
                            if (browserCashierNewUrlListener == null) {
                                return;
                            }
                            if (TextUtils.isEmpty(string)) {
                                browserCashierNewUrlListener3 = browserCashierNewUrlListener;
                                browserCashierNewUrlListener3.onError(null);
                                return;
                            } else {
                                if (TextUtils.equals("1", strOptString)) {
                                    HttpError httpError = new HttpError();
                                    httpError.setMessage("3");
                                    browserCashierNewUrlListener.onError(httpError);
                                    return;
                                }
                                browserCashierNewUrlListener2 = browserCashierNewUrlListener;
                            }
                        } else {
                            if (!"1".equals(string3)) {
                                if (browserCashierNewUrlListener != null) {
                                    HttpError httpError2 = new HttpError();
                                    httpError2.setMessage(string3);
                                    browserCashierNewUrlListener.onError(httpError2);
                                    return;
                                }
                                return;
                            }
                            if (browserCashierNewUrlListener == null) {
                                return;
                            }
                            if (TextUtils.isEmpty(string)) {
                                browserCashierNewUrlListener3 = browserCashierNewUrlListener;
                                browserCashierNewUrlListener3.onError(null);
                                return;
                            }
                            browserCashierNewUrlListener2 = browserCashierNewUrlListener;
                        }
                    } else if (index12 == 0 || index12 == 3) {
                        String strOptString3 = fastJsonObject.optString("payStatus");
                        if (TextUtils.isEmpty(strOptString3) || !"1".equals(strOptString3)) {
                            CommonBase.BrowserCashierNewUrlListener browserCashierNewUrlListener4 = browserCashierNewUrlListener;
                            if (browserCashierNewUrlListener4 != null) {
                                browserCashierNewUrlListener4.onError(null, bundle);
                                return;
                            }
                            return;
                        }
                        browserCashierNewUrlListener2 = browserCashierNewUrlListener;
                        if (browserCashierNewUrlListener2 == null) {
                            return;
                        }
                    } else {
                        browserCashierNewUrlListener2 = browserCashierNewUrlListener;
                        if (browserCashierNewUrlListener2 == null) {
                            return;
                        }
                    }
                    browserCashierNewUrlListener2.onComplete(string, bundle);
                } catch (Exception error12) {
                    OKLog.e(CommonUtil.TAG, error12);
                    CommonBase.BrowserCashierNewUrlListener browserCashierNewUrlListener5 = browserCashierNewUrlListener;
                    if (browserCashierNewUrlListener5 != null) {
                        browserCashierNewUrlListener5.onError(null);
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                CommonBase.BrowserCashierNewUrlListener browserCashierNewUrlListener2 = browserCashierNewUrlListener;
                if (browserCashierNewUrlListener2 != null) {
                    browserCashierNewUrlListener2.onError(null);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                CommonBase.BrowserCashierNewUrlListener browserCashierNewUrlListener2 = browserCashierNewUrlListener;
                if (browserCashierNewUrlListener2 == null || !(browserCashierNewUrlListener2 instanceof CommonBase.BrowserAllUrlListener)) {
                    return;
                }
                ((CommonBase.BrowserAllUrlListener) browserCashierNewUrlListener2).onReady();
            }
        });
        httpGroup.add(httpSetting);
    }

    public void unionAndWeiXinPay(Bundle bundle) {
        unionAndWeiXinPay((Activity) BaseFrameUtil.getInstance().getCurrentMyActivity(), bundle, null);
    }
}
