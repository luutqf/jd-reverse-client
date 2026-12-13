package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.jd.fireeye.quickStart.FireEyeQuickStart;
import com.jd.fireeye.quickStart.QuickClipboard;
import com.jd.fireeye.security.FireEyeBaseData;
import com.jd.fireeye.security.FireEyeInit;
import com.jd.fireeye.security.FireEyeMtaConstant;
import com.jd.fireeye.security.FireEyeMtaUtil;
import com.jd.fireeye.security.draMta.FireEyeDraMtaConstant;
import com.jd.fireeye.security.draMta.FireEyeDraMtaUtil;
import com.jd.fireeye.security.draMta.IDraMtaUtils;
import com.jd.fireeye.security.fireeye.DeepLinkFireEyeCallback;
import com.jd.fireeye.security.fireeye.FireEye;
import com.jd.fireeye.security.fireeye.IForegroundCheck;
import com.jd.fireeye.security.fireeye.IMtaUtils;
import com.jingdong.app.mall.bundle.jdattract.widget.JDAttractWidgetLocal;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.bundle.mobileConfig.JDMoblieConfigListener;
import com.jingdong.app.mall.global.PasteStateRouterImpl;
import com.jingdong.app.mall.home.utils.HomeInterceptUtils;
import com.jingdong.app.mall.utils.JingdongUnionUtils;
import com.jingdong.common.ActivityManagerUtil;
import com.jingdong.common.AppProperties;
import com.jingdong.common.jump.OpenAppJumpController;
import com.jingdong.common.kepler.ThirdAppSkuInfo;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.lbs.jdlocation.JDLocationCache;
import com.jingdong.common.lbs.jdlocation.JDLocationCacheOption;
import com.jingdong.common.messagecenter.NotificationPermissionHelper;
import com.jingdong.common.openlinktime.OpenLinkTimeManager;
import com.jingdong.common.permission.ClipBoardPermissionHelper;
import com.jingdong.common.utils.security.JDUUIDEncHelper;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.oklog.OKLog;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/FireEyeUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`FROM_FIRE_EYE`、`appKey`、`hasReport`、`isFromOpenAPP`、`mClipSwitch`。
 *
 * <h3>成员方法（35 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onFail</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onClose</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onEnd</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onShow</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>getCallback</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>getClipBoardSwitch</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onDenied</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onGranted</code></td><td>0</td></tr>
 * <tr><td>10</td><td>private</td><td><code>getGisInfo</code></td><td>0</td></tr>
 * <tr><td>11</td><td>private</td><td><code>getMoblieConfigListener</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onConfigUpdate</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>initFireEyeTrack</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>sendClickDataWithExt</code></td><td>11</td></tr>
 * <tr><td>15</td><td>public</td><td><code>sendDraMta</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isAppForeground</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isSwitchOpen</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>jumpToNext</code></td><td>3</td></tr>
 * <tr><td>19</td><td>public</td><td><code>onCall</code></td><td>0</td></tr>
 * <tr><td>20</td><td>private</td><td><code>jumpToOpenApp</code></td><td>3</td></tr>
 * <tr><td>21</td><td>private</td><td><code>mtaSwitch</code></td><td>0</td></tr>
 * <tr><td>22</td><td>private</td><td><code>needSwitch</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>notifyActivationFail</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>notifyActivationSuccess</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>quickStart</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>registerFireEyeFinishCallback</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>reportFireEye</code></td><td>2</td></tr>
 * <tr><td>28</td><td>public</td><td><code>reportFireEyeS</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>onResult</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>reportOaidCallback</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>reportOaidDelay</code></td><td>2</td></tr>
 * <tr><td>32</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>unregisterFireEyeFinishCallback</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>waitHomeJump</code></td><td>3</td></tr>
 * <tr><td>35</td><td>private</td><td><code>getClipBoardSwitch</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FireEyeUtils {
    public static final String FROM_FIRE_EYE = "fromFireEye";
    private static final String TAG = "FireEyeUtils";
    public static String appKey = "1b41a7042ce724d9ecaa5a15fe9fab7a";
    public static boolean hasReport = false;
    public static boolean isFromOpenAPP = false;
    private static boolean isWaitOaidCallback = false;
    private static Activity mActivity = null;
    public static boolean mClipSwitch = false;
    private static Context mContext;
    private static JDMoblieConfigListener mJdMobileConfigListener;
    private static Handler handler = new Handler(Looper.getMainLooper());
    private static AtomicBoolean hasJump = new AtomicBoolean(false);
    private static long beginTime = -1;
    private static long activeTime = -1;
    private static long mobileTime = -1;
    static DeepLinkFireEyeCallback deepLinkFireEyeCallback = null;
    static AtomicBoolean atomicBooleanHasDeal = new AtomicBoolean(false);
    private static final List<FireEyeFinishCallback> finishCallbackList = new ArrayList();

    /* JADX INFO: renamed from: com.jingdong.common.utils.FireEyeUtils$9, reason: invalid class name */
    class AnonymousClass9 extends DeepLinkFireEyeCallback {
        final /* synthetic */ boolean val$isFromOpenApp;

        AnonymousClass9(boolean flag) {
            this.val$isFromOpenApp = flag;
        }

        @Override // com.jd.fireeye.security.fireeye.FireEyeCallback
        public void onFail() {
            if (FireEyeUtils.atomicBooleanHasDeal.getAndSet(true)) {
                return;
            }
            FireEyeUtils.hasReport = false;
            FireEyeUtils.notifyActivationFail();
        }

        @Override // com.jd.fireeye.security.fireeye.DeepLinkFireEyeCallback
        public void onSuccess(final JSONObject json2) {
            final boolean zOptBoolean;
            boolean zOptBoolean2;
            JSONObject jsonObjectOptJSONObject;
            if (FireEyeUtils.atomicBooleanHasDeal.getAndSet(true)) {
                return;
            }
            if (json2 != null && (jsonObjectOptJSONObject = json2.optJSONObject("configInfo")) != null) {
                JDAttractWidgetLocal.savePreInstall(JdSdk.getInstance().getApplicationContext(), jsonObjectOptJSONObject.optBoolean("preInstall"));
            }
            FireEyeUtils.notifyActivationSuccess(json2);
            if (this.val$isFromOpenApp || json2 == null) {
                return;
            }
            JSONObject jsonObjectOptJSONObject2 = json2.optJSONObject("configInfo");
            if (jsonObjectOptJSONObject2 != null) {
                zOptBoolean = jsonObjectOptJSONObject2.optBoolean("needDraReport");
                zOptBoolean2 = jsonObjectOptJSONObject2.optBoolean("needGis");
            } else {
                zOptBoolean = false;
                zOptBoolean2 = false;
            }
            if (!zOptBoolean) {
                OpenLinkTimeManager.getInstance().fireEyeEnd();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("openapp is ");
            sb2.append(json2.optString("openapp"));
            if (zOptBoolean2) {
                NotificationPermissionHelper.setCallBack(new NotificationPermissionHelper.NotificationDialogCallback() { // from class: com.jingdong.common.utils.FireEyeUtils.9.1
                    @Override // com.jingdong.common.messagecenter.NotificationPermissionHelper.NotificationDialogCallback
                    public void onClose() {
                        com.jingdong.app.mall.home.m.d(FireEyeUtils.mActivity, new com.jingdong.app.mall.home.m.d() { // from class: com.jingdong.common.utils.FireEyeUtils.9.1.1
                            @Override // com.jingdong.app.mall.home.m.d
                            public void onEnd() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                FireEyeUtils.jumpToNext(json2, zOptBoolean, AnonymousClass9.this.val$isFromOpenApp);
                            }
                        });
                    }

                    @Override // com.jingdong.common.messagecenter.NotificationPermissionHelper.NotificationDialogCallback
                    public void onShow() {
                    }
                });
            } else {
                FireEyeUtils.jumpToNext(json2, zOptBoolean, this.val$isFromOpenApp);
            }
        }
    }

    private static DeepLinkFireEyeCallback getCallback(boolean flag) {
        if (deepLinkFireEyeCallback == null) {
            deepLinkFireEyeCallback = new AnonymousClass9(flag);
        }
        return deepLinkFireEyeCallback;
    }

    private static void getClipBoardSwitch(Context context, final ClipBoardCallback clipBoardCallback) {
        ClipBoardPermissionHelper.handleClipBoardPermissionDialog(context, "京口令", "剪切板权限申请", "京东申请获取您的剪切板内容，以读取京口令，拒绝不影响使用其他服务。", new ClipBoardPermissionHelper.ClipBoardPermissionResultCallBack() { // from class: com.jingdong.common.utils.FireEyeUtils.8
            @Override // com.jingdong.common.permission.ClipBoardPermissionHelper.ClipBoardPermissionResultCallBack
            public void onDenied() {
                if (OKLog.D) {
                    OKLog.d(FireEyeUtils.TAG, "onDenied");
                }
                clipBoardCallback.onResult(false);
                super.onDenied();
            }

            @Override // com.jingdong.common.permission.ClipBoardPermissionHelper.ClipBoardPermissionResultCallBack
            public void onGranted() {
                if (OKLog.D) {
                    OKLog.d(FireEyeUtils.TAG, "onGranted");
                }
                clipBoardCallback.onResult(true);
                super.onGranted();
            }
        });
    }

    private static String getGisInfo() {
        JDLocationCacheOption jDLocationCacheOption = new JDLocationCacheOption();
        jDLocationCacheOption.setBusinessId("81df1cd53a83445ad64f0c622d2b224a");
        JDLocation location = JDLocationCache.getInstance().getLocation(jDLocationCacheOption);
        return location.getLng() + "_" + location.getLat();
    }

    private static void getMoblieConfigListener() {
        if (mJdMobileConfigListener == null) {
            mJdMobileConfigListener = new JDMoblieConfigListener() { // from class: com.jingdong.common.utils.FireEyeUtils.4
                @Override // com.jingdong.app.mall.bundle.mobileConfig.JDMoblieConfigListener
                public void onConfigUpdate() {
                    long value = -1;
                    if (FireEyeUtils.mobileTime != -1) {
                        return;
                    }
                    try {
                        String config = JDMobileConfig.getInstance().getConfig("JingdongUnion", "unionCookie", "unplMaxAge", "");
                        if (TextUtils.isEmpty(config)) {
                            return;
                        }
                        JSONObject json2 = new JSONObject();
                        json2.put("switchType", config);
                        long unused = FireEyeUtils.mobileTime = System.currentTimeMillis();
                        json2.put("configBeginTime", FireEyeUtils.beginTime == -1 ? -1L : FireEyeUtils.mobileTime - FireEyeUtils.beginTime);
                        if (FireEyeUtils.activeTime != -1) {
                            value = FireEyeUtils.mobileTime - FireEyeUtils.activeTime;
                        }
                        json2.put("configActiveTime", value);
                        FireEyeMtaUtil.sendFireEyeMta(FireEyeMtaConstant.FIREEYE_SDK_INIT_SUCCESS, json2);
                        JDMobileConfig.getInstance().unregisterListener(this);
                    } catch (JSONException unused2) {
                    }
                }
            };
        }
        JDMobileConfig.getInstance().registerListener(mJdMobileConfigListener);
    }

    public static void initFireEyeTrack() {
        JSONObject json2;
        String text2 = "";
        String metaConfig = AppProperties.getMetaConfig(JdSdk.getInstance().getBuildConfigDebug() ? AppProperties.KEY_FIRE_EYE_APP_KEY_DEBUG : AppProperties.KEY_FIRE_EYE_APP_KEY);
        if (!TextUtils.isEmpty(metaConfig)) {
            appKey = metaConfig;
        }
        if (BaseInfo.getAppType() == 2) {
            JdSdk.getInstance().getBuildConfigDebug();
            appKey = JdSdk.getInstance().getBuildConfigDebug() ? "2e61858ec218f0352bda4780eb85e8d0" : "46d14884c7c6a93a51c224d38c189f54";
        }
        if (FireEye.hasInit(JdSdk.getInstance().getApplicationContext(), appKey)) {
            return;
        }
        if (!FireEye.hasActived()) {
            beginTime = System.currentTimeMillis();
            getMoblieConfigListener();
        }
        String property = Configuration.getProperty(Configuration.UNION_ID);
        String property2 = Configuration.getProperty("partner");
        String property3 = Configuration.getProperty(Configuration.SUB_UNION_ID);
        String deviceUUID = StatisticsReportUtil.readDeviceUUID();
        if (OKLog.I) {
            OKLog.i(TAG, "initFireEyeTrack");
        }
        String text22 = JdSdk.getInstance().getBuildConfigDebug() ? "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCcAGh/ed8ITFxUYfBNmzddolj+7SEMNjQ63EOGPTV8rTXpQNGttVEYm6vJI6ADrRkbKNXnY9YerDRQkFQVzGm2ha30cpDcI24yNQ/87brAJ2VgUEltuqqHxwvJMO4HwuhYhheHchSYekphBs6Uz+1IF9XT2K7FMEkeFGGeMVlGzQIDAQAB" : "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCBevvGib/8dSPwODgYOGs+v9fD1TWHnGgpdzELpIXsX2eBo0eGFBsWmb9hocDBq6o+sn+v1rqnnUsQr/fMbNXcKCbkhloZ0WVfh8/CXwJJEMq5A8D+rxeSWpcYN3Ykm62CYZfbpcdVoq/pGmFbwKyUbtJ2PsYV0Ax6Y8chMeVxpQIDAQAB";
        try {
            String config = JDMobileConfig.getInstance().getConfig("JingdongUnion", "unionCookie", "unplMaxAge", "");
            if (TextUtils.isEmpty(config)) {
                json2 = null;
            } else {
                json2 = new JSONObject();
                try {
                    json2.put("switchType", config);
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException unused2) {
        }
        BaseInfo.getAppType();
        if (BaseInfo.getAppType() == 2) {
            JdSdk.getInstance().getBuildConfigDebug();
            text22 = JdSdk.getInstance().getBuildConfigDebug() ? "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCB3LSPhjt6BvjwX4NI0j+0HUaYAntV1NgQ2eMUbp8rYfxrFpqdhixrWtuEHsPXRcDkU8Z08+G1PzDdG+/6pKhCEqAzyBkGDjRcV3zA4rcXJWSipUtSTapxvwErPu2/X+idf4Oxf3DBv3JLUW9OliPLUTyMKLTEyPQZArAasct6sQIDAQAB" : "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCZ0DO9tGzIlz03ugchg6hBcuVAgdzA9CRZsM9NjExM7XWrXO/IVut+dRAvOMjQbDWHbWO/oUU2HBRUGeg0D9n4C69a/B7gYB4ZFCAM7CNPWkEo/CQH8AyFtNO6lh57Pbx1iy5uIVjCamcjxQ/rpFdr1giEN/MFBEo8u9TnPNwxrQIDAQAB";
        }
        String metaConfig2 = AppProperties.getMetaConfig(JdSdk.getInstance().getBuildConfigDebug() ? AppProperties.KEY_FIRE_EYE_PUBLIC_KEY_DEBUG : AppProperties.KEY_FIRE_EYE_PUBLIC_KEY);
        if (!TextUtils.isEmpty(metaConfig2)) {
            text22 = metaConfig2;
        }
        JDUUIDEncHelper.EncryptResult encryptDeviceUUID = StatisticsReportUtil.readEncryptDeviceUUID();
        if (encryptDeviceUUID != null && !TextUtils.isEmpty(encryptDeviceUUID.f37909eu) && !TextUtils.isEmpty(encryptDeviceUUID.f37910fv)) {
            text2 = encryptDeviceUUID.f37909eu + "-" + encryptDeviceUUID.f37910fv;
        }
        FireEyeInit.init(JdSdk.getInstance().getApplication(), new FireEyeBaseData.TrackBaseDataBuilder().partner(property2).jdUuid(DeviceInfoHelper.getAid()).eufv(text2).deviceCode(deviceUUID).subunionId(property3).unionId(property).JDMobileConfig(json2).appKey(appKey).publicKey(text22).installtionid(StatisticsReportUtil.readInstallationId()).oaId(BaseInfo.getOAID()).mtaSwitch(mtaSwitch()).appSwitch(needSwitch()).clipSwitch(true).isAgreePrivacy(JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext())).iMtaUtils(new IMtaUtils() { // from class: com.jingdong.common.utils.FireEyeUtils.2
            @Override // com.jd.fireeye.security.fireeye.IMtaUtils
            public void sendClickDataWithExt(Context context, String text3, String text4, String text5, String text6, String text7, String text8, String text9, String text10, HashMap<String, String> map) {
                JDMtaUtils.sendSysData(context, text3, text4, text6, text7, text8, text10, "", "", "", map, null);
            }
        }).iDraMtaUtils(new IDraMtaUtils() { // from class: com.jingdong.common.utils.FireEyeUtils.1
            @Override // com.jd.fireeye.security.draMta.IDraMtaUtils
            public void sendDraMta(String text3, long value) {
                if (TextUtils.equals(FireEyeDraMtaConstant.FIREEYE_START, text3)) {
                    OpenLinkTimeManager.getInstance().fireEyeStart();
                } else {
                    OpenLinkTimeManager.getInstance().addExtraTiming(text3, value);
                }
            }
        }).build(), JdSdk.getInstance().getBuildConfigDebug(), JdSdk.getInstance().getBuildConfigDebug());
        FireEyeInit.setForegroundCheck(new IForegroundCheck() { // from class: com.jingdong.common.utils.FireEyeUtils.3
            @Override // com.jd.fireeye.security.fireeye.IForegroundCheck
            public boolean isAppForeground() {
                return BackForegroundWatcher.getInstance().isAppInitStateOrForeground();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSwitchOpen() {
        String deviceBrand = BaseInfo.getDeviceBrand();
        return !TextUtils.isEmpty(deviceBrand) && TextUtils.equals("OPPO", deviceBrand.toUpperCase());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void jumpToNext(final JSONObject json2, final boolean flag, final boolean flag12) {
        if (json2 == null) {
            if (flag12) {
                return;
            }
            OpenLinkTimeManager.getInstance().fireEyeEnd();
        } else {
            hasJump.set(false);
            if (HomeInterceptUtils.isIntercept(HomeInterceptUtils.LANGUAGE_TAG, new HomeInterceptUtils.InterceptCallback() { // from class: com.jingdong.common.utils.FireEyeUtils.6
                @Override // com.jingdong.app.mall.home.utils.HomeInterceptUtils.InterceptCallback
                public void onCall() {
                    FireEyeUtils.waitHomeJump(json2, flag, flag12);
                }
            })) {
                return;
            }
            waitHomeJump(json2, flag, flag12);
        }
    }

    private static void jumpToOpenApp(String text2, boolean flag, boolean flag12) {
        if (TextUtils.isEmpty(text2)) {
            if (flag12) {
                return;
            }
            OpenLinkTimeManager.getInstance().fireEyeEnd();
            return;
        }
        FireEyeMtaUtil.sendFireEyeMta(FireEyeMtaConstant.FIREEYE_APP_ACTIVATION_END, null);
        if (flag) {
            OpenLinkTimeManager.getInstance().fireEyeEndWithExEvent();
        }
        if (mContext != null) {
            if (flag) {
                OpenLinkTimeManager.getInstance().startOpenApp();
            }
            Intent intent = new Intent();
            intent.putExtra(FROM_FIRE_EYE, true);
            intent.setData(Uri.parse(text2));
            OpenAppJumpController.dispatchJumpRequest(mContext, intent);
        }
    }

    private static boolean mtaSwitch() {
        return true;
    }

    private static boolean needSwitch() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyActivationFail() {
        List<FireEyeFinishCallback> list = finishCallbackList;
        synchronized (list) {
            try {
                for (FireEyeFinishCallback fireEyeFinishCallback : list) {
                    if (fireEyeFinishCallback != null) {
                        fireEyeFinishCallback.fail();
                    }
                }
                finishCallbackList.clear();
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyActivationSuccess(JSONObject json2) {
        List<FireEyeFinishCallback> list = finishCallbackList;
        synchronized (list) {
            try {
                for (FireEyeFinishCallback fireEyeFinishCallback : list) {
                    if (fireEyeFinishCallback != null) {
                        fireEyeFinishCallback.success(json2);
                    }
                }
                finishCallbackList.clear();
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    public static void quickStart() {
        boolean zIsAcceptPrivacy = JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext());
        String clipboardString = QuickClipboard.getClipboardString(zIsAcceptPrivacy);
        if (isSwitchOpen()) {
            JSONObject json2 = new JSONObject();
            try {
                FireEyeDraMtaUtil.sendFireEyeDraMtaWithActived(FireEyeDraMtaConstant.FIREEYE_OPPOOAID, false, JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext()));
                json2.put("isFromOpenApp", false);
                FireEyeMtaUtil.sendFireEyeMta(FireEyeMtaConstant.FIREEYE_APP_ACTIVATION_OPPOOAID, json2);
            } catch (JSONException error11) {
                error11.printStackTrace();
            }
        }
        try {
            JSONObject json22 = new JSONObject();
            json22.put("devicecode", StatisticsReportUtil.readDeviceUUID());
            json22.put("gisinfo", getGisInfo());
            json22.put("isFromOpenApp", false);
            json22.put("oaId", BaseInfo.getOAID());
            json22.put("clipSwitch", true);
            json22.put("isAgreePrivacy", JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext()));
            String config = JDMobileConfig.getInstance().getConfig("JingdongUnion", "unionCookie", "unplMaxAge", "");
            if (!TextUtils.isEmpty(config)) {
                JSONObject json3 = new JSONObject();
                json3.put("switchType", config);
                json22.put("JDMobileConfig", json3);
            }
            FireEyeQuickStart.start(zIsAcceptPrivacy, clipboardString, json22);
        } catch (Throwable unused) {
        }
    }

    public static void registerFireEyeFinishCallback(FireEyeFinishCallback fireEyeFinishCallback) {
        if (fireEyeFinishCallback != null) {
            List<FireEyeFinishCallback> list = finishCallbackList;
            if (list.contains(fireEyeFinishCallback)) {
                return;
            }
            list.add(fireEyeFinishCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void reportFireEye(boolean flag, boolean flag12) {
        if (isSwitchOpen()) {
            JSONObject json2 = new JSONObject();
            try {
                FireEyeDraMtaUtil.sendFireEyeDraMtaWithActived(FireEyeDraMtaConstant.FIREEYE_OPPOOAID, flag12, JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext()));
                json2.put("isFromOpenApp", flag12);
                FireEyeMtaUtil.sendFireEyeMta(FireEyeMtaConstant.FIREEYE_APP_ACTIVATION_OPPOOAID, json2);
            } catch (JSONException error11) {
                error11.printStackTrace();
            }
        }
        try {
            JSONObject json22 = new JSONObject();
            json22.put("devicecode", StatisticsReportUtil.readDeviceUUID());
            json22.put("gisinfo", getGisInfo());
            json22.put("isFromOpenApp", flag12);
            json22.put("oaId", BaseInfo.getOAID());
            json22.put("clipSwitch", flag);
            json22.put("isAgreePrivacy", JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext()));
            String config = JDMobileConfig.getInstance().getConfig("JingdongUnion", "unionCookie", "unplMaxAge", "");
            if (!TextUtils.isEmpty(config)) {
                JSONObject json3 = new JSONObject();
                json3.put("switchType", config);
                json22.put("JDMobileConfig", json3);
            }
            activeTime = System.currentTimeMillis();
            isWaitOaidCallback = false;
            FireEye.reportFireEye(json22, getCallback(flag12));
        } catch (JSONException error12) {
            OKLog.e(TAG, error12);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("exception is");
            sb2.append(error12.toString());
        }
    }

    public static void reportFireEyeS(Context context, final boolean flag) {
        if (OKLog.D) {
            OKLog.d(TAG, "reportFireEyeS");
        }
        if (!flag && !hasReport && !FireEye.hasActived() && JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext())) {
            hasReport = true;
            FireEyeDraMtaUtil.sendFireEyeDraMtaWithActived(FireEyeDraMtaConstant.FIREEYE_ACTIVE, flag, JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext()));
        }
        isFromOpenAPP = flag;
        if (!(context instanceof Activity) || flag) {
            if (!TextUtils.isEmpty(BaseInfo.getOAID()) || !isSwitchOpen()) {
                reportFireEye(mClipSwitch, flag);
                return;
            } else {
                isWaitOaidCallback = true;
                reportOaidDelay(mClipSwitch, flag);
                return;
            }
        }
        mContext = context;
        mActivity = (Activity) context;
        if (FireEyeQuickStart.isQuickModel()) {
            FireEyeQuickStart.setFireeyeCallback(getCallback(flag));
        } else {
            getClipBoardSwitch(context, new ClipBoardCallback() { // from class: com.jingdong.common.utils.FireEyeUtils.5
                @Override // com.jingdong.common.utils.ClipBoardCallback
                public void onResult(boolean flag12) {
                    FireEyeDraMtaUtil.sendFireEyeDraMtaWithActived(FireEyeDraMtaConstant.FIREEYE_PASTE, flag, JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext()));
                    FireEyeMtaUtil.sendFireEyeMta(FireEyeMtaConstant.FIREEYE_APP_ACTIVATION_PASTE, null);
                    FireEyeUtils.mClipSwitch = flag12;
                    if (!TextUtils.isEmpty(BaseInfo.getOAID()) || !FireEyeUtils.isSwitchOpen()) {
                        FireEyeUtils.reportFireEye(flag12, flag);
                    } else {
                        boolean unused = FireEyeUtils.isWaitOaidCallback = true;
                        FireEyeUtils.reportOaidDelay(flag12, flag);
                    }
                }
            });
        }
    }

    public static void reportOaidCallback() {
        if (isWaitOaidCallback && isSwitchOpen()) {
            reportFireEye(mClipSwitch, isFromOpenAPP);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void reportOaidDelay(final boolean flag, final boolean flag12) {
        if (!TextUtils.isEmpty(BaseInfo.getOAID())) {
            reportFireEye(flag, flag12);
        } else {
            if (handler == null || !isSwitchOpen()) {
                return;
            }
            handler.postDelayed(new Runnable() { // from class: com.jingdong.common.utils.FireEyeUtils.7
                @Override // java.lang.Runnable
                public void run() {
                    if (FireEyeUtils.isSwitchOpen()) {
                        FireEyeUtils.reportFireEye(flag, flag12);
                    }
                }
            }, 5000L);
        }
    }

    public static void unregisterFireEyeFinishCallback(FireEyeFinishCallback fireEyeFinishCallback) {
        if (fireEyeFinishCallback != null) {
            finishCallbackList.remove(fireEyeFinishCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void waitHomeJump(JSONObject json2, boolean flag, boolean flag12) {
        String strDecode;
        if (hasJump.getAndSet(true)) {
            return;
        }
        JSONObject jsonObjectOptJSONObject = json2.optJSONObject("unionResult");
        if (jsonObjectOptJSONObject == null || !jsonObjectOptJSONObject.has("url")) {
            jumpToOpenApp(json2.optString("openapp"), flag, flag12);
            return;
        }
        FireEyeMtaUtil.sendFireEyeMta(FireEyeMtaConstant.FIREEYE_APP_ACTIVATION_END, null);
        String strOptString = jsonObjectOptJSONObject.optString("skuId");
        String strOptString2 = jsonObjectOptJSONObject.optString("url");
        try {
            strDecode = URLDecoder.decode(strOptString2, "utf-8");
        } catch (UnsupportedEncodingException error11) {
            strDecode = URLDecoder.decode(strOptString2);
            error11.printStackTrace();
        }
        if (jsonObjectOptJSONObject.optInt("ret") > 0) {
            String strOptString3 = jsonObjectOptJSONObject.optString("unpl");
            String strOptString4 = jsonObjectOptJSONObject.optString("jdv");
            String strOptString5 = jsonObjectOptJSONObject.optString("jda");
            int iOptInt = jsonObjectOptJSONObject.optInt("type");
            jsonObjectOptJSONObject.optString("linkType");
            jsonObjectOptJSONObject.optString("positionId");
            JingdongUnionUtils.setUnplJdaJdv(strOptString3, strOptString5, strOptString4, iOptInt, strDecode);
        }
        ThirdAppSkuInfo.getInstance().saveSkuId(strOptString);
        Activity activityCurrentActivity = ActivityManagerUtil.getScreenManager().currentActivity();
        if (activityCurrentActivity == null) {
            activityCurrentActivity = mActivity;
        }
        if (activityCurrentActivity != null) {
            JingdongUnionUtils.dispatchUrl(activityCurrentActivity, strDecode, strOptString, null);
        }
    }

    private static boolean getClipBoardSwitch() {
        return PasteStateRouterImpl.getClipPasteStatusValue();
    }
}
