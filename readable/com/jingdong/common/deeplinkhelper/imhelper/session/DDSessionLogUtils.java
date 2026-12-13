package com.jingdong.common.deeplinkhelper.imhelper.session;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.jd.framework.json.JDJSONObject;
import com.jd.sdk.language.MultiLanguageManager;
import com.jingdong.app.mall.bundle.icssdk_log.LogProxy;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.bundle.smile.utils.GsonFactory;
import com.jingdong.common.deeplinkhelper.imhelper.RecentContactEntity;
import com.jingdong.common.messagepop.MessagePopModel;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.utils.JumpMessageActivityUtil;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.NetUtils;
import com.jingdong.pdj.libcore.watcher.HourlyGoObserverManager;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.threadpool.ThreadManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDSessionLogUtils.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`APPID`、`GET_CHAT_SESSIONLOG`、`GET_MIX_SESSIONLOG`、`GET_SESSIONLOG`、`PROVER`。
 *
 * <h3>成员方法（19 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>addAiGroup</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>disableAiGroupSwitch</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>disableMutiLangVenders</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>disableNetSessionUnreadCount</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getChatSessionLogHttp</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getChatUserInfo</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getHttpSetting</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getLanguage</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getMixSessionLogHttp</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getSessionLogHttp</code></td><td>3</td></tr>
 * <tr><td>14</td><td>private</td><td><code>handleFold</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isMultiChat</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isMultiChatMix</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>notifyMessageCenter</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>requestSmartSessionLog</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getSessionLogHttp</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDSessionLogUtils {
    public static final String APPID = "im.customer";
    public static final String GET_CHAT_SESSIONLOG = "getChatSessionLog";
    public static final String GET_MIX_SESSIONLOG = "getMixSessionLog";
    public static final String GET_SESSIONLOG = "getSessionLog";
    public static final String PROVER = "smart_android_15.7.0";
    private static final String TAG = "DDSessionLogUtils";

    private static void addAiGroup(ArrayList<RecentContactEntity> arrayList) {
        try {
            if (DDAiGroupManager.getInstance().recentContactEntity == null || DDAiGroupManager.getInstance().isClose) {
                return;
            }
            arrayList.add(0, DDAiGroupManager.getInstance().recentContactEntity);
        } catch (Exception error11) {
            LogProxy.e(TAG, error11.toString());
        }
    }

    private static boolean disableAiGroupSwitch() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "aiGroupSwitch", "isDowngrade", "1"));
    }

    private static boolean disableMutiLangVenders() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "mutiLangVendersSwitch", "isDowngrade", "0"));
    }

    private static boolean disableNetSessionUnreadCount() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "netSessionUnreadCount", "isDowngrade", "0"));
    }

    public static void getChatSessionLogHttp(final CountDownLatch countDownLatch) {
        HttpSetting httpSetting = getHttpSetting();
        httpSetting.setFunctionId(GET_CHAT_SESSIONLOG);
        httpSetting.setEffect(0);
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setNotifyUser(false);
        httpSetting.setConnectTimeout(2000);
        httpSetting.putJsonParam("showMsg", "1");
        httpSetting.putJsonParam("lastMsg", "1");
        httpSetting.putJsonParam("appId", APPID);
        if (!disableNetSessionUnreadCount()) {
            httpSetting.putJsonParam("isQueryLastTime", Boolean.TRUE);
        }
        try {
            httpSetting.putJsonParam("isNewAppMessage", Boolean.valueOf(JumpMessageActivityUtil.getVersion() == 1));
        } catch (Exception unused) {
        }
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.deeplinkhelper.imhelper.session.DDSessionLogUtils.2
            /* JADX WARN: Code duplicated, block: B:18:0x0049 A[Catch: Exception -> 0x0043, PHI: r6
              0x0049: PHI (r6v7 java.util.concurrent.CountDownLatch) = (r6v2 java.util.concurrent.CountDownLatch), (r6v8 java.util.concurrent.CountDownLatch) binds: [B:17:0x0047, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0043, blocks: (B:4:0x0008, B:6:0x000e, B:8:0x0025, B:13:0x003b, B:16:0x0045, B:18:0x0049, B:19:0x004d, B:10:0x002b), top: B:27:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:19:0x004d A[Catch: Exception -> 0x0043, TRY_LEAVE, TryCatch #1 {Exception -> 0x0043, blocks: (B:4:0x0008, B:6:0x000e, B:8:0x0025, B:13:0x003b, B:16:0x0045, B:18:0x0049, B:19:0x004d, B:10:0x002b), top: B:27:0x0008, inners: #0 }] */
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                CountDownLatch countDownLatch2;
                if (httpResponse != null) {
                    try {
                        if (httpResponse.getFastJsonObject() != null) {
                            JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                            String strOptString = fastJsonObject.optString("code", "");
                            String strOptString2 = fastJsonObject.optString("subCode", "");
                            if (TextUtils.equals("0", strOptString) && TextUtils.equals("0", strOptString2)) {
                                try {
                                    ThreadManager.light().post(new ChatSessionLogRunnable(fastJsonObject, countDownLatch));
                                } catch (Exception error11) {
                                    LogProxy.e(DDSessionLogUtils.TAG, error11.toString());
                                }
                            } else {
                                countDownLatch2 = countDownLatch;
                                if (countDownLatch2 != null) {
                                    countDownLatch2.countDown();
                                }
                            }
                        } else {
                            countDownLatch2 = countDownLatch;
                            if (countDownLatch2 != null) {
                                countDownLatch2.countDown();
                            }
                        }
                    } catch (Exception error12) {
                        LogProxy.e(DDSessionLogUtils.TAG, error12.toString());
                    }
                } else {
                    countDownLatch2 = countDownLatch;
                    if (countDownLatch2 != null) {
                        countDownLatch2.countDown();
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                CountDownLatch countDownLatch2 = countDownLatch;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
            }
        });
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }

    public static void getChatUserInfo() {
        DDChatUserInfontity.Data data;
        String string = DDSharedPreferencesUtil.getString(DDSharedPreferencesUtil.Keys.CHAT_USER_INFO + UserUtil.getWJLoginHelper().getPin(), "");
        if (TextUtils.isEmpty(string) || (data = (DDChatUserInfontity.Data) GsonFactory.getInstance().formJson(string, DDChatUserInfontity.Data.class)) == null || System.currentTimeMillis() >= data.expireTime) {
            HttpSetting httpSetting = getHttpSetting();
            httpSetting.setFunctionId("getChatUserInfo");
            httpSetting.setEffect(0);
            httpSetting.setUseFastJsonParser(true);
            httpSetting.setNotifyUser(false);
            httpSetting.putJsonParam("pin", UserUtil.getWJLoginHelper().getPin().toLowerCase());
            httpSetting.putJsonParam("appId", APPID);
            httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.deeplinkhelper.imhelper.session.DDSessionLogUtils.1
                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
                public void onEnd(HttpResponse httpResponse) {
                    DDChatUserInfontity dDChatUserInfontity;
                    DDChatUserInfontity.Data data2;
                    if (httpResponse != null) {
                        try {
                            if (httpResponse.getFastJsonObject() != null) {
                                JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                                String strOptString = fastJsonObject.optString("code", "");
                                String strOptString2 = fastJsonObject.optString("subCode", "");
                                if (!TextUtils.equals("0", strOptString) || !TextUtils.equals("0", strOptString2) || (dDChatUserInfontity = (DDChatUserInfontity) GsonFactory.getInstance().formJson(fastJsonObject.toString(), DDChatUserInfontity.class)) == null || (data2 = dDChatUserInfontity.data) == null || TextUtils.isEmpty(data2.userLabel)) {
                                    return;
                                }
                                DDChatUserInfontity.Data data3 = dDChatUserInfontity.data;
                                if (data3.clientTtl >= 0) {
                                    data3.expireTime = System.currentTimeMillis() + (dDChatUserInfontity.data.clientTtl * 1000);
                                    DDSharedPreferencesUtil.putString(DDSharedPreferencesUtil.Keys.CHAT_USER_INFO + UserUtil.getWJLoginHelper().getPin(), GsonFactory.getInstance().toJson(dDChatUserInfontity.data));
                                }
                            }
                        } catch (Exception error11) {
                            LogProxy.e(DDSessionLogUtils.TAG, error11.toString());
                        }
                    }
                }

                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
                public void onError(HttpError httpError) {
                }

                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
                public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                }
            });
            HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
        }
    }

    public static HttpSetting getHttpSetting() {
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setHost(Configuration.getNgwHost());
        httpSetting.putJsonParam("reqSrc", MessagePopModel.S_ANDROID);
        httpSetting.putJsonParam("clientType", "android");
        httpSetting.putJsonParam("clientVersion", BaseInfo.getAppVersionName());
        httpSetting.putJsonParam("proVer", PROVER);
        String language = getLanguage();
        if (!TextUtils.isEmpty(language)) {
            httpSetting.putJsonParam("lang", language);
        }
        return httpSetting;
    }

    public static String getLanguage() {
        try {
            return MultiLanguageManager.getInstance().getCurrentLanguage().getAlias();
        } catch (Exception unused) {
            return "";
        }
    }

    public static void getMixSessionLogHttp(final CountDownLatch countDownLatch, String text2) {
        HttpSetting httpSetting = getHttpSetting();
        httpSetting.setFunctionId(GET_MIX_SESSIONLOG);
        httpSetting.setEffect(0);
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setNotifyUser(false);
        httpSetting.setConnectTimeout(2000);
        httpSetting.putJsonParam("pin", UserUtil.getWJLoginHelper().getPin().toLowerCase());
        httpSetting.putJsonParam("appId", APPID);
        httpSetting.putJsonParam("includeLastMsg", "true");
        if (!TextUtils.isEmpty(text2)) {
            httpSetting.putJsonParam("sessionAppId", text2);
        }
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.deeplinkhelper.imhelper.session.DDSessionLogUtils.4
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                if (httpResponse != null) {
                    try {
                        if (httpResponse.getFastJsonObject() != null) {
                            JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                            String strOptString = fastJsonObject.optString("code", "");
                            String strOptString2 = fastJsonObject.optString("subCode", "");
                            if (TextUtils.equals("0", strOptString) && TextUtils.equals("0", strOptString2)) {
                                ThreadManager.light().post(new MixSessionLogRunnable(fastJsonObject, countDownLatch));
                            }
                        }
                    } catch (Exception error11) {
                        LogProxy.e(DDSessionLogUtils.TAG, error11.toString());
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                CountDownLatch countDownLatch2 = countDownLatch;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
            }
        });
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }

    public static void getSessionLogHttp(int index, boolean flag, CountDownLatch countDownLatch) {
        getSessionLogHttp(index, flag, countDownLatch, null);
    }

    private static void handleFold(ArrayList<RecentContactEntity> arrayList, ArrayList<RecentContactEntity> arrayList2) {
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        if (arrayList2 == null) {
            new ArrayList().addAll(arrayList);
        } else {
            arrayList2.addAll(arrayList);
        }
    }

    public static boolean isMultiChat(String text2) {
        try {
            if (!TextUtils.isEmpty(text2)) {
                return TextUtils.equals("multiChat", new JSONObject(text2).optString("askAllocateType"));
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean isMultiChatMix(String text2) {
        try {
            return TextUtils.equals(text2, RecentContactEntity.SessionAppId.DAOJIA_CUSTOMER) || TextUtils.equals(text2, RecentContactEntity.SessionAppId.DAOJIA_JD);
        } catch (Exception unused) {
            return false;
        }
    }

    public static void notifyMessageCenter(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            Intent intent = new Intent("event-from-bundle-icssdk");
            intent.putExtra("message", text2);
            LocalBroadcastManager.getInstance(JdSdk.getInstance().getApplicationContext()).sendBroadcast(intent);
        } catch (Exception error11) {
            LogProxy.e(TAG, error11.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d A[Catch: Exception -> 0x0049, PHI: r2
      0x005d: PHI (r2v6 java.util.concurrent.CountDownLatch) = (r2v3 java.util.concurrent.CountDownLatch), (r2v16 java.util.concurrent.CountDownLatch) binds: [B:28:0x0075, B:23:0x005b] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {Exception -> 0x0049, blocks: (B:3:0x0002, B:5:0x0008, B:11:0x001a, B:14:0x002b, B:17:0x0039, B:19:0x003f, B:34:0x0088, B:42:0x00a5, B:43:0x00a9, B:45:0x00af, B:47:0x00c7, B:48:0x00ce, B:50:0x00d4, B:51:0x00e7, B:54:0x00f6, B:52:0x00eb, B:33:0x0081, B:22:0x004c, B:24:0x005d, B:25:0x0061, B:27:0x0066, B:30:0x0078), top: B:65:0x0002, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[Catch: Exception -> 0x0049, PHI: r2
      0x0061: PHI (r2v4 java.util.concurrent.CountDownLatch) = (r2v3 java.util.concurrent.CountDownLatch), (r2v16 java.util.concurrent.CountDownLatch) binds: [B:28:0x0075, B:23:0x005b] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {Exception -> 0x0049, blocks: (B:3:0x0002, B:5:0x0008, B:11:0x001a, B:14:0x002b, B:17:0x0039, B:19:0x003f, B:34:0x0088, B:42:0x00a5, B:43:0x00a9, B:45:0x00af, B:47:0x00c7, B:48:0x00ce, B:50:0x00d4, B:51:0x00e7, B:54:0x00f6, B:52:0x00eb, B:33:0x0081, B:22:0x004c, B:24:0x005d, B:25:0x0061, B:27:0x0066, B:30:0x0078), top: B:65:0x0002, inners: #0 }] */
    @WorkerThread
    public static void requestSmartSessionLog(JDJSONObject jDJSONObject, SesslongCallBack sesslongCallBack) {
        String strOptString;
        CountDownLatch countDownLatch;
        CountDownLatch countDownLatch2;
        String json;
        try {
            if (NetUtils.isNetworkAvailable()) {
                SessionUtils.clearSessions();
                getChatUserInfo();
                ArrayList arrayList = null;
                if (jDJSONObject != null) {
                    try {
                        strOptString = jDJSONObject.optString(HourlyGoObserverManager.KEY_REFRESH_TYPE);
                    } catch (Exception unused) {
                        strOptString = null;
                    }
                } else {
                    strOptString = null;
                }
                if (TextUtils.equals("zh_CN", getLanguage()) || TextUtils.equals("zh_HK", getLanguage())) {
                    countDownLatch = new CountDownLatch(3);
                    getChatSessionLogHttp(countDownLatch);
                    getSessionLogHttp(3, false, countDownLatch, strOptString);
                    if (DDMixCacheUtils.getMixSessionSwitch()) {
                        getMixSessionLogHttp(countDownLatch, "");
                    } else {
                        countDownLatch.countDown();
                    }
                    countDownLatch2 = countDownLatch;
                } else if (disableMutiLangVenders()) {
                    countDownLatch = new CountDownLatch(3);
                    getChatSessionLogHttp(countDownLatch);
                    getSessionLogHttp(3, false, countDownLatch, strOptString);
                    if (DDMixCacheUtils.getMixSessionSwitch()) {
                        getMixSessionLogHttp(countDownLatch, "");
                    } else {
                        countDownLatch.countDown();
                    }
                    countDownLatch2 = countDownLatch;
                } else {
                    countDownLatch2 = new CountDownLatch(1);
                    getChatSessionLogHttp(countDownLatch2);
                }
                try {
                    countDownLatch2.await(2000L, TimeUnit.MILLISECONDS);
                } catch (Exception error11) {
                    LogProxy.e(TAG, error11.toString());
                }
                ArrayList arrayList2 = new ArrayList();
                try {
                    ArrayList arrayList3 = new ArrayList(SessionUtils.getSessions());
                    try {
                        Collections.sort(arrayList3, new SessionComparator());
                    } catch (Exception unused2) {
                    }
                    arrayList = arrayList3;
                } catch (Exception unused3) {
                }
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        RecentContactEntity recentContactEntityConvertRecentItem = SessionConvertUtils.convertRecentItem(UserUtil.getWJLoginHelper().getPin().toLowerCase(), (SessionList) it.next());
                        if (recentContactEntityConvertRecentItem != null) {
                            SessionConvertUtils.putDdTnJson(recentContactEntityConvertRecentItem);
                            arrayList2.add(recentContactEntityConvertRecentItem);
                        }
                    }
                }
                if (disableAiGroupSwitch()) {
                    json = GsonFactory.getInstance().toJson(arrayList2);
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    handleFold(arrayList2, arrayList4);
                    addAiGroup(arrayList4);
                    json = GsonFactory.getInstance().toJson(arrayList4);
                }
                notifyMessageCenter(json);
                if (sesslongCallBack != null) {
                    sesslongCallBack.onSuccess();
                }
            }
        } catch (Exception error12) {
            LogProxy.e(TAG, error12.toString());
        }
    }

    public static void getSessionLogHttp(int index, final boolean flag, final CountDownLatch countDownLatch, String text2) {
        HttpSetting httpSetting = getHttpSetting();
        httpSetting.setFunctionId(GET_SESSIONLOG);
        httpSetting.setEffect(0);
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setNotifyUser(false);
        httpSetting.setConnectTimeout(2000);
        httpSetting.putJsonParam("appid", APPID);
        httpSetting.putJsonParam("includeLastMsg", "true");
        httpSetting.putJsonParam("type", Integer.valueOf(index));
        if (!TextUtils.isEmpty(text2)) {
            httpSetting.putJsonParam(HourlyGoObserverManager.KEY_REFRESH_TYPE, text2);
        }
        if (!disableAiGroupSwitch()) {
            Boolean bool = Boolean.TRUE;
            httpSetting.putJsonParam("hasRec", bool);
            httpSetting.putJsonParam("hasFold", bool);
        }
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.deeplinkhelper.imhelper.session.DDSessionLogUtils.3
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                if (httpResponse != null) {
                    try {
                        if (httpResponse.getFastJsonObject() != null) {
                            JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                            String strOptString = fastJsonObject.optString("code", "");
                            String strOptString2 = fastJsonObject.optString("subCode", "");
                            if (TextUtils.equals("0", strOptString) && TextUtils.equals("0", strOptString2)) {
                                ThreadManager.light().post(new SessionLogRunnable(fastJsonObject, countDownLatch, flag));
                            }
                        }
                    } catch (Exception error11) {
                        LogProxy.e(DDSessionLogUtils.TAG, error11.toString());
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                CountDownLatch countDownLatch2 = countDownLatch;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
            }
        });
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }
}
