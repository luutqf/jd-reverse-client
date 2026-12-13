package com.jingdong.common.utils;

import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jd.cashier.app.jdlibcutter.protocol.pay.qqpay.QQPayApiKey;
import com.jd.cashier.app.jdlibcutter.protocol.share.ShareKey;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jd.libs.xwin.base.entity.XWinPageEntity;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.basic.ShareActivity;
import com.jingdong.common.entity.ChannelParam;
import com.jingdong.common.entity.ChannelParamInfo;
import com.jingdong.common.entity.CmChannelInfo;
import com.jingdong.common.entity.ShareImageInfo;
import com.jingdong.common.entity.ShareInfo;
import com.jingdong.common.jdreactFramework.utils.RSAUtils;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.promotelogin.PromoteChannelInfo;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdshare.sdk.ShareConfig;
import com.jingdong.jdshare.sdk.utils.BizShareUtil;
import com.jingdong.jdshare.sdk.utils.MtaTempUtil;
import com.jingdong.jdshare.sdk.utils.QQUtils;
import com.jingdong.jdshare.sdk.utils.ShareConstants;
import com.jingdong.jdshare.sdk.utils.WeiboUtils;
import com.jingdong.jdshare.sdk.utils.WeixinUtils;
import com.jingdong.jdshare.sdk.utils.XhsUtils;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.jdshare.entity.MpGiftParam;
import com.jingdong.sdk.jdshare.entity.ShareGiftModel;
import com.jingdong.sdk.jdshare.entity.ShareMainParams;
import com.jingdong.sdk.jdshare.utils.ToolUtil;
import com.jingdong.sdk.jdtoast.ToastUtils;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.utils.DPIUtil;
import java.io.ByteArrayOutputStream;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import rx.functions.Action2;

/**
 * 逆向注释：`com/jingdong/common/utils/ShareUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ACTION_BACK`、`ACTION_LOTTERY`、`ACTION_OPEN`、`ACTION_PANEL`、`BIZ_PRODUCT_DETAIL`、`FromAblum`、`KEY_SHARE_EVENT`、`REQUEST_CODE`、`RESULT_BLOCK`、`RESULT_CANCEL`、`RESULT_CLOSE`、`RESULT_ERROR`。
 *
 * <h3>成员方法（64 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addShareParams</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>addShareUrlParam</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>appendShareQueryParam</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>appendShareUrlParam</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>backShareActivity</code></td><td>4</td></tr>
 * <tr><td>6</td><td>private</td><td><code>bizFilter</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>checkAuraPlugin</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>aureResult</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>clearJDTransferActivity</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>convertShortUrl</code></td><td>4</td></tr>
 * <tr><td>11</td><td>public</td><td><code>convertShortUrlWithSubtitle</code></td><td>5</td></tr>
 * <tr><td>12</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>createQRCode</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>createQRCodeToBase64</code></td><td>1</td></tr>
 * <tr><td>19</td><td>private</td><td><code>createShareIntent</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>dealServerData</code></td><td>3</td></tr>
 * <tr><td>21</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>dealSharedPin</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>encryptByPublicKey</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>encryptPin</code></td><td>1</td></tr>
 * <tr><td>25</td><td>private</td><td><code>generateUtmTerm</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getGson</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getMpPath</code></td><td>1</td></tr>
 * <tr><td>28</td><td>private</td><td><code>getServerData</code></td><td>3</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getShareUrl</code></td><td>2</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getShareUrlOnlyRes</code></td><td>2</td></tr>
 * <tr><td>31</td><td>public</td><td><code>ifShowMyJdScreenShotSwitch</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>init</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>isColdDown</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>isUrlEncode</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>result</code></td><td>3</td></tr>
 * <tr><td>36</td><td>public</td><td><code>lottery</code></td><td>4</td></tr>
 * <tr><td>37</td><td>public</td><td><code>myJdScreenShotSwitchState</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>open</code></td><td>2</td></tr>
 * <tr><td>39</td><td>public</td><td><code>packChannels</code></td><td>3</td></tr>
 * <tr><td>40</td><td>public</td><td><code>panel</code></td><td>2</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 24 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ShareUtil {
    public static final int ACTION_BACK = 3;

    @Deprecated
    public static final int ACTION_LOTTERY = 4;
    public static final int ACTION_OPEN = 2;
    public static final int ACTION_PANEL = 1;
    public static final int BIZ_PRODUCT_DETAIL = 1;
    public static final String FromAblum = "FromAblum";
    public static final String KEY_SHARE_EVENT = "keyShareEvent";
    public static final int REQUEST_CODE = 1215;
    public static final int RESULT_BLOCK = 14;
    public static final int RESULT_CANCEL = 13;
    public static final int RESULT_CLOSE = 15;
    public static final int RESULT_ERROR = 12;
    public static final int RESULT_SUCCESS = 11;
    public static final String SEPARATOR_SIGN = "##";
    public static final String S_COPY_CODE = "CopyJDKey";
    public static final String S_COPY_URL = "CopyURL";
    public static final String S_FACEBOOK = "Facebook";
    public static final String S_Hw_CaasShare = "HwCaasShare";
    public static final String S_INSTAGRAM = "Instagram";
    public static final String S_JDFamily = "JDFamily";
    public static final String S_JD_ME = "ME";
    public static final String S_JD_SAVE_IMG = "JDSaveImg";
    public static final String S_PhotoSearch = "PhotoSearch";
    public static final String S_QQ_FRIENDS = "QQfriends";
    public static final String S_QQ_ZONE = "QQzone";
    public static final String S_QRCODE = "QRCode";
    public static final String S_SINA_WEIBO = "Sinaweibo";
    public static final String S_SelfDefine = "SelfDefine";
    public static final String S_SelfShareGift = "SelfShareGift";
    public static final String S_WHATSAPP = "WhatsApp";
    public static final String S_WX_FRIENDS = "Wxfriends";
    public static final String S_WX_MOMENTS = "Wxmoments";
    public static final String S_XHS = "XHS";
    private static final String TAG = "ShareUtil";
    public static final String VALUE_SHARE_DISMISS = "102";
    public static final String VALUE_SHARE_SHOW = "101";
    public static String shareActivityAction = "com.jingdong.app.mall.ACTION_SHARE_UTIL_ACTIVITY";
    private static final Handler sHandler = new Handler(Looper.getMainLooper());
    public static long mLastUsedTime = 0;
    private static Gson gson = null;
    private static AuraCheckListener auraCheckListener = null;
    private static boolean isAuraLoading = false;
    private static final List<Runnable> pendingAuraRunnables = new ArrayList();

    public interface AuraCheckListener {
        void aureStart(String text2, boolean flag, AuraResultListener auraResultListener);
    }

    public interface AuraResultListener {
        void aureResult(boolean flag, String text2);
    }

    public interface CallbackListener {
        void onCancel();

        void onComplete(Object obj);

        void onError(String text2);

        void onWeiboApiResponse(String text2);
    }

    public interface ClickCallbackListener {
        void onClick(String text2);
    }

    interface ServerDataListener {
        void resultData(boolean flag, ShareInfo shareInfo);
    }

    public static String addShareParams(JDJSONObject jDJSONObject, String text2) {
        if (jDJSONObject == null) {
            jDJSONObject = new JDJSONObject();
        }
        jDJSONObject.put("ad_od", "share");
        jDJSONObject.put("utm_source", (Object) ApplicationInfoUtils.getMetaJDShareUtmSource());
        jDJSONObject.put("utm_medium", (Object) ApplicationInfoUtils.getMetaJDShareUtmMedium());
        jDJSONObject.put("utm_campaign", (Object) ApplicationInfoUtils.getMetaJDShareUtmCampaign());
        jDJSONObject.put("utm_term", (Object) generateUtmTerm(text2));
        return jDJSONObject.toJSONString();
    }

    public static String addShareUrlParam(String text2, String text22, String text3) {
        return MobileConfigSwitchUtils.isUrlParametersAppendCompatibilitySwitchEnable() ? appendShareUrlParam(text2, text22, text3) : appendShareQueryParam(text2, text22, text3);
    }

    public static String appendShareQueryParam(String text2, String text22, String text3) {
        if (!TextUtils.isEmpty(text2) && !TextUtils.isEmpty(text22) && !TextUtils.isEmpty(text3)) {
            try {
                Uri uri = Uri.parse(text2);
                return uri.getQueryParameter(text22) != null ? text2 : uri.buildUpon().appendQueryParameter(text22, text3).toString();
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }
        return text2;
    }

    public static String appendShareUrlParam(String text2, String text22, String text3) {
        if (text2.contains(text22 + ContainerUtils.KEY_VALUE_DELIMITER)) {
            return text2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(text2);
        sb2.append(text2.contains("?") ? ContainerUtils.FIELD_DELIMITER : "?");
        return sb2.toString() + text22 + ContainerUtils.KEY_VALUE_DELIMITER + text3;
    }

    public static void backShareActivity(Activity activity, int index, String text2, String text22) {
        Intent intentCreateShareIntent = createShareIntent(activity);
        intentCreateShareIntent.putExtra("action", 3);
        intentCreateShareIntent.putExtra("result", index);
        intentCreateShareIntent.putExtra(QQPayApiKey.TRANSACTION, text2);
        intentCreateShareIntent.putExtra("msg", text22);
        try {
            activity.startActivity(intentCreateShareIntent);
        } catch (ActivityNotFoundException error11) {
            OKLog.d(TAG, error11);
        }
    }

    private static void bizFilter(Activity activity, ShareInfo shareInfo) {
        if (activity == null || shareInfo == null || !activity.getClass().getSimpleName().equals("ProductDetailActivity")) {
            return;
        }
        shareInfo.setBizType(1);
    }

    public static void checkAuraPlugin(String text2, boolean flag, final Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (auraCheckListener == null) {
            runnable.run();
            return;
        }
        if (!MobileConfigSwitchUtils.useAuraPreloadParallel()) {
            auraCheckListener.aureStart(text2, flag, new AuraResultListener() { // from class: com.jingdong.common.utils.ShareUtil.2
                @Override // com.jingdong.common.utils.ShareUtil.AuraResultListener
                public void aureResult(boolean flag12, String text22) {
                    runnable.run();
                }
            });
            return;
        }
        List<Runnable> list = pendingAuraRunnables;
        synchronized (list) {
            try {
                list.add(runnable);
                if (isAuraLoading) {
                    return;
                }
                isAuraLoading = true;
                auraCheckListener.aureStart(text2, flag, new AuraResultListener() { // from class: com.jingdong.common.utils.ShareUtil.1
                    @Override // com.jingdong.common.utils.ShareUtil.AuraResultListener
                    public void aureResult(boolean flag12, String text22) {
                        ArrayList<Runnable> arrayList;
                        synchronized (ShareUtil.pendingAuraRunnables) {
                            ShareUtil.isAuraLoading = false;
                            arrayList = new ArrayList(ShareUtil.pendingAuraRunnables);
                            ShareUtil.pendingAuraRunnables.clear();
                        }
                        for (Runnable runnable2 : arrayList) {
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                        }
                    }
                });
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    public static void clearJDTransferActivity(Activity activity) {
        if (activity == null || activity.isFinishing() || !activity.toString().contains("JDTransferActivity")) {
            return;
        }
        activity.finish();
    }

    public static void convertShortUrl(String text2, String text22, Action2<String, String> action2) {
        convertShortUrlWithSubtitle(text2, text22, "", action2);
    }

    public static void convertShortUrlWithSubtitle(final String text2, String text22, String text3, final Action2<String, String> action2) {
        final Runnable runnable = new Runnable() { // from class: com.jingdong.common.utils.ShareUtil.5
            @Override // java.lang.Runnable
            public void run() {
                action2.call(text2, "");
            }
        };
        sHandler.postDelayed(runnable, 2100L);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        OKLog.d(TAG, "originUrl: " + text2);
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setFunctionId("shortUrl");
        httpSetting.setHost(ShareConfig.getShareConfigImpl().getPortalHost());
        httpSetting.putJsonParam("originUrl", text2);
        httpSetting.putJsonParam("appCode", ApplicationInfoUtils.getMetaJDShareAppCode());
        httpSetting.putJsonParam("title", text22);
        httpSetting.putJsonParam("subtitle", text3);
        httpSetting.setListener(new HttpGroup.OnAllListener() { // from class: com.jingdong.common.utils.ShareUtil.6
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                boolean flag;
                String text4;
                if (System.currentTimeMillis() - jCurrentTimeMillis > 2000) {
                    text4 = "transform url timeout";
                } else {
                    JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                    if (fastJsonObject == null) {
                        fastJsonObject = new JDJSONObject();
                        flag = true;
                    } else {
                        flag = false;
                    }
                    OKLog.d(ShareUtil.TAG, "response: " + fastJsonObject.toString());
                    if (!fastJsonObject.optString("code").equals("0")) {
                        flag = true;
                    }
                    String strOptString = fastJsonObject.optString("shortUrl");
                    String strOptString2 = fastJsonObject.optString("text");
                    if (TextUtils.isEmpty(strOptString) ? true : flag) {
                        action2.call(text2, strOptString2);
                        if (MobileConfigSwitchUtils.closeShortUrlErrorRemoveTimeOut()) {
                            return;
                        }
                        ShareUtil.sHandler.removeCallbacks(runnable);
                        return;
                    }
                    ShareUtil.sHandler.removeCallbacks(runnable);
                    if (!strOptString.startsWith("https") && !strOptString.startsWith("http")) {
                        strOptString = "https://" + strOptString;
                    }
                    action2.call(strOptString, strOptString2);
                    text4 = "shortUrl: " + strOptString;
                }
                OKLog.d(ShareUtil.TAG, text4);
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                OKLog.d(ShareUtil.TAG, httpError.toString());
                action2.call(text2, "");
                if (MobileConfigSwitchUtils.closeShortUrlErrorRemoveTimeOut()) {
                    return;
                }
                ShareUtil.sHandler.removeCallbacks(runnable);
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
            public void onProgress(int index, int index12) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
            public void onStart() {
            }
        });
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }

    public static Bitmap createQRCode(String text2) {
        return createQRCode(text2, 256);
    }

    public static String createQRCodeToBase64(String text2) {
        Bitmap bitmapCreateQRCode;
        return (TextUtils.isEmpty(text2) || (bitmapCreateQRCode = createQRCode(text2)) == null) ? "" : ToolUtil.bitmapToBase64(bitmapCreateQRCode);
    }

    private static Intent createShareIntent(Activity activity) {
        return (activity == null || !MobileConfigSwitchUtils.useFoldObviousIntent()) ? new Intent(shareActivityAction) : new Intent(activity, (Class<?>) ShareActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dealServerData(Activity activity, final ShareInfo shareInfo, final ServerDataListener serverDataListener) {
        int index;
        String strA = ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_SWITCH_CAN_USE_UNI_INTERFACE_KEY, "switchType");
        if (serverDataListener == null) {
            return;
        }
        if (shareInfo == null) {
            serverDataListener.resultData(false, null);
            return;
        }
        if (!TextUtils.equals("1", strA)) {
            serverDataListener.resultData(false, shareInfo);
            return;
        }
        String strA2 = ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_SWITCH_CAN_USE_UNI_INTERFACE_KEY, "timeout");
        if (TextUtils.isEmpty(strA2)) {
            index = 2000;
        } else {
            try {
                index = (int) (Float.parseFloat(strA2) * 1000.0f);
            } catch (NumberFormatException error11) {
                error11.printStackTrace();
                index = 2000;
            }
        }
        if (shareInfo.getShareImageInfo() != null && TextUtils.isEmpty(shareInfo.getQrparam())) {
            shareInfo.setQrparam(parseShareImageInfoToQrParams(shareInfo));
        }
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("appCode", (Object) ApplicationInfoUtils.getMetaJDShareAppCode());
        if (activity != null) {
            jDJSONObject.put("pageName", (Object) activity.getClass().getName());
        }
        final byte[] shareLogoBytes = shareInfo.getShareLogoBytes();
        if (shareLogoBytes != null && shareLogoBytes.length > 0) {
            shareInfo.clearShareLogoBytes();
        }
        jDJSONObject.put("params", (Object) getGson().toJson(shareInfo));
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setFunctionId("uniformConfigService");
        httpSetting.putJsonParam(jDJSONObject);
        httpSetting.setHost(ShareConfig.getShareConfigImpl().getPortalHost());
        httpSetting.setCallTimeout(index);
        httpSetting.setNeedRetryOnNetworkLayer(false);
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.ShareUtil.4
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                try {
                    JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                    if (TextUtils.equals(fastJsonObject.optString("code"), "0") && fastJsonObject.containsKey("data")) {
                        JDJSONObject json2 = fastJsonObject.getJSONObject("data");
                        if (json2.containsKey("shareConfig") && json2.getJSONObject("shareConfig").optBoolean("useUnionInterfaceSwitch", true)) {
                            ShareInfo shareInfoFromJson = ShareUtil.parseShareInfoFromJson(json2.getJSONObject(XWinPageEntity.KEY_SHARE_INFO));
                            if (shareInfoFromJson != null) {
                                byte[] bytes = shareLogoBytes;
                                if (bytes != null && bytes.length > 0) {
                                    shareInfoFromJson.setShareLogoBytes(bytes);
                                }
                                if (TextUtils.isEmpty(shareInfoFromJson.getClientIp()) && json2.containsKey("clientIp")) {
                                    String strOptString = json2.optString("clientIp", "");
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        shareInfoFromJson.setClientIp(strOptString);
                                    }
                                }
                            }
                            serverDataListener.resultData(true, shareInfoFromJson);
                            return;
                        }
                    }
                    serverDataListener.resultData(false, shareInfo);
                } catch (Throwable unused) {
                    serverDataListener.resultData(false, shareInfo);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                serverDataListener.resultData(false, shareInfo);
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
            }
        });
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }

    @Deprecated
    public static void dealSharedPin(Bundle bundle) {
    }

    public static byte[] encryptByPublicKey(byte[] bytes, String text2) throws Exception {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(RSAUtils.KEY_ALGORITHM).generatePublic(new X509EncodedKeySpec(lh0.a.d(text2)));
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKeyGeneratePublic);
        int length = bytes.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int index = 0;
        int index12 = 0;
        while (true) {
            int index13 = length - index;
            if (index13 <= 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
            byte[] bytesDoFinal = index13 > 117 ? cipher.doFinal(bytes, index, 117) : cipher.doFinal(bytes, index, index13);
            byteArrayOutputStream.write(bytesDoFinal, 0, bytesDoFinal.length);
            index12++;
            index = index12 * 117;
        }
    }

    public static String encryptPin(String text2) {
        String text22 = text2 + System.currentTimeMillis() + ((TextUtils.isEmpty(text2) || text2.length() < 3) ? "abc" : text2.substring(0, 3));
        if (OKLog.D) {
            OKLog.d(TAG, "encryptPin: " + text22);
        }
        try {
            byte[] bytesEncryptByPublicKey = encryptByPublicKey(text22.getBytes("utf-8"), "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC4Xg//g1DKrpzNH71UFOZLH4MEi0DrBc/ODr5UjuMywf4vxPuZQOfSyN+XZCHDbMOSWvzFdOiR3DgP2lsYJn7RGfDVtFtyXpmdfO6L5qMZZ/rUEV/JF81ewNP/ho+iFjMEg0j9T69YlaMMM+jg6k5uhUJt8HsIpm5I3/8h1w6UvQIDAQAB");
            return (bytesEncryptByPublicKey == null || bytesEncryptByPublicKey.length <= 0) ? "" : lh0.a.k(bytesEncryptByPublicKey);
        } catch (Exception error11) {
            if (!OKLog.E) {
                return "";
            }
            error11.printStackTrace();
            return "";
        }
    }

    private static String generateUtmTerm(String text2) {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(text2)) {
            sb2.append(text2);
            sb2.append("_");
        }
        sb2.append("shareid");
        sb2.append(MtaTempUtil.getShareId());
        sb2.append("_");
        sb2.append(MtaTempUtil.getSource());
        sb2.append("_");
        sb2.append(MtaTempUtil.getScene());
        return sb2.toString();
    }

    public static Gson getGson() {
        if (gson == null) {
            gson = new Gson();
        }
        return gson;
    }

    public static String getMpPath(ShareInfo shareInfo) {
        return BizShareUtil.getMpPath(shareInfo);
    }

    private static void getServerData(final Activity activity, final ShareInfo shareInfo, final ServerDataListener serverDataListener) {
        if (ShareConfig.isReady()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Runnable runnable = new Runnable() { // from class: com.jingdong.common.utils.l0
                @Override // java.lang.Runnable
                public final void run() {
                    ShareUtil.lambda$getServerData$0(jCurrentTimeMillis, shareInfo, activity, serverDataListener);
                }
            };
            if (!MobileConfigSwitchUtils.useAuraPreloadParallel()) {
                checkAuraPlugin("getServerData", false, runnable);
            } else {
                checkAuraPlugin("getServerData", false, new Runnable() { // from class: com.jingdong.common.utils.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ShareUtil.lambda$getServerData$1();
                    }
                });
                runnable.run();
            }
        }
    }

    public static String getShareUrl(String text2, String text22) {
        if (text2 == null) {
            text2 = "";
        }
        return addShareUrlParam(addShareUrlParam(addShareUrlParam(addShareUrlParam(addShareUrlParam(text2, "ad_od", "share"), "utm_source", ApplicationInfoUtils.getMetaJDShareUtmSource()), "utm_medium", ApplicationInfoUtils.getMetaJDShareUtmMedium()), "utm_campaign", ApplicationInfoUtils.getMetaJDShareUtmCampaign()), "utm_term", generateUtmTerm(text22));
    }

    public static String getShareUrlOnlyRes(String text2, String text22) {
        return addShareUrlParam(addShareUrlParam(addShareUrlParam(addShareUrlParam(text2, "utm_source", ApplicationInfoUtils.getMetaJDShareUtmSource()), "utm_medium", ApplicationInfoUtils.getMetaJDShareUtmMedium()), "utm_campaign", ApplicationInfoUtils.getMetaJDShareUtmCampaign()), "utm_term", generateUtmTerm(text22));
    }

    public static boolean ifShowMyJdScreenShotSwitch() {
        return ScreenShotUtils.ifShowMyJdScreenShotSwitch() && ScreenShotUtils.screenShotEnable();
    }

    public static void init(ShareActivity shareActivity) {
        if (shareActivity != null) {
            WeixinUtils.register(shareActivity.getApplicationContext());
            WeiboUtils.register(shareActivity.getApplicationContext());
            QQUtils.register(shareActivity.getApplicationContext());
            XhsUtils.registerXhs(shareActivity.getApplicationContext());
        }
    }

    public static boolean isColdDown() {
        long value = mLastUsedTime;
        if (value > 0 && value + 1000 > System.currentTimeMillis()) {
            return true;
        }
        mLastUsedTime = System.currentTimeMillis();
        return false;
    }

    public static boolean isUrlEncode(String text2) {
        if (text2 == null) {
            return false;
        }
        return text2.startsWith("https%3A%2F%2F") || text2.startsWith("http%3A%2F%2F");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getServerData$0(long value, final ShareInfo shareInfo, final Activity activity, final ServerDataListener serverDataListener) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getServerData checkAuraPlugin end, cost: ");
        sb2.append(System.currentTimeMillis() - value);
        sb2.append("ms");
        if (shareInfo == null || shareInfo.getShareImageInfo() == null || shareInfo.getShareImageInfo().imageShareType != 4) {
            dealServerData(activity, shareInfo, serverDataListener);
        } else if (TextUtils.equals(shareInfo.getShareImageInfo().directPath, FromAblum) && myJdScreenShotSwitchState()) {
            ScreenShotUtils.getFirstImageFromGallery(activity, shareInfo, new ScreenShotUtils.ScreenShotImgCB() { // from class: com.jingdong.common.utils.ShareUtil.3
                @Override // com.jingdong.common.utils.ScreenShotUtils.ScreenShotImgCB
                public void result(int index, Uri uri, String text2) {
                    if (index == 1 && uri != null) {
                        shareInfo.getShareImageInfo().directUrl = uri.toString();
                        ShareUtil.dealServerData(activity, shareInfo, serverDataListener);
                        return;
                    }
                    String shareUrl = ShareUtil.getShareUrl(shareInfo.getUrl(), "QRCode");
                    JDJSONObject shareSourceJs = shareInfo.getShareSourceJs();
                    shareSourceJs.put("shareid", (Object) shareInfo.getMtaShareId());
                    shareSourceJs.put("url", (Object) shareUrl);
                    shareSourceJs.put("code", (Object) Integer.valueOf(index));
                    shareSourceJs.put("msg", (Object) text2);
                    shareSourceJs.put("from_type", (Object) (BaseInfo.getDeviceBrand() + "_" + BaseInfo.getDeviceModel()));
                    ToolUtil.setSysMta("Share_PhotoFailed", shareUrl, "QRCode", false, shareSourceJs.toJSONString());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getServerData$1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startShareActivityForCallback$4(ShareInfo shareInfo, CallbackListener callbackListener, ClickCallbackListener clickCallbackListener, Activity activity, ShareInfo shareInfo2, int index, byte[] bytes) {
        try {
            if (shareInfo == null) {
                ToastUtils.shortToast(ShareConfig.getContext(), oe0.f.I);
                return;
            }
            ShareCallbackListenerParcel shareCallbackListenerParcel = new ShareCallbackListenerParcel(new ShareCallbackListenerBinder(callbackListener, clickCallbackListener));
            Intent intentCreateShareIntent = createShareIntent(activity);
            Bundle bundle = new Bundle();
            bundle.putParcelable(XWinPageEntity.KEY_SHARE_INFO, shareInfo2);
            intentCreateShareIntent.putExtra(PromoteChannelInfo.RETURN_TYPE_BUNDLE, bundle);
            intentCreateShareIntent.putExtra("action", index);
            intentCreateShareIntent.putExtra("bytes", bytes);
            intentCreateShareIntent.putExtra("parcel", shareCallbackListenerParcel);
            activity.startActivityForResult(intentCreateShareIntent, REQUEST_CODE);
            clearJDTransferActivity(activity);
        } catch (Throwable error2) {
            OKLog.d(TAG, error2);
            ToastUtils.shortToast(ShareConfig.getContext(), oe0.f.I);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startShareActivityForCallback$5(final ShareInfo shareInfo, final CallbackListener callbackListener, final ClickCallbackListener clickCallbackListener, final Activity activity, final int index, final byte[] bytes, boolean flag, final ShareInfo shareInfo2) {
        if (MobileConfigSwitchUtils.useCallbackMainThread()) {
            sHandler.post(new Runnable() { // from class: com.jingdong.common.utils.j0
                @Override // java.lang.Runnable
                public final void run() {
                    ShareUtil.lambda$startShareActivityForCallback$4(shareInfo, callbackListener, clickCallbackListener, activity, shareInfo2, index, bytes);
                }
            });
            return;
        }
        if (shareInfo == null) {
            ToastUtils.shortToast(ShareConfig.getContext(), oe0.f.I);
            return;
        }
        ShareCallbackListenerParcel shareCallbackListenerParcel = new ShareCallbackListenerParcel(new ShareCallbackListenerBinder(callbackListener, clickCallbackListener));
        Intent intentCreateShareIntent = createShareIntent(activity);
        Bundle bundle = new Bundle();
        bundle.putParcelable(XWinPageEntity.KEY_SHARE_INFO, shareInfo2);
        intentCreateShareIntent.putExtra(PromoteChannelInfo.RETURN_TYPE_BUNDLE, bundle);
        intentCreateShareIntent.putExtra("action", index);
        intentCreateShareIntent.putExtra("bytes", bytes);
        intentCreateShareIntent.putExtra("parcel", shareCallbackListenerParcel);
        try {
            activity.startActivityForResult(intentCreateShareIntent, REQUEST_CODE);
        } catch (ActivityNotFoundException error11) {
            OKLog.d(TAG, error11);
            ToastUtils.shortToast(ShareConfig.getContext(), oe0.f.I);
        }
        clearJDTransferActivity(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startShareActivityForResult$2(ShareInfo shareInfo, Activity activity, ShareInfo shareInfo2, int index, byte[] bytes) {
        try {
            if (shareInfo == null) {
                ToastUtils.shortToast(ShareConfig.getContext(), oe0.f.I);
                return;
            }
            Intent intentCreateShareIntent = createShareIntent(activity);
            Bundle bundle = new Bundle();
            bundle.putParcelable(XWinPageEntity.KEY_SHARE_INFO, shareInfo2);
            intentCreateShareIntent.putExtra(PromoteChannelInfo.RETURN_TYPE_BUNDLE, bundle);
            intentCreateShareIntent.putExtra("action", index);
            intentCreateShareIntent.putExtra("bytes", bytes);
            activity.startActivityForResult(intentCreateShareIntent, REQUEST_CODE);
            clearJDTransferActivity(activity);
        } catch (Throwable error2) {
            OKLog.d(TAG, error2);
            ToastUtils.shortToast(ShareConfig.getContext(), oe0.f.I);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startShareActivityForResult$3(final ShareInfo shareInfo, final Activity activity, final int index, final byte[] bytes, boolean flag, final ShareInfo shareInfo2) {
        if (MobileConfigSwitchUtils.useCallbackMainThread()) {
            sHandler.post(new Runnable() { // from class: com.jingdong.common.utils.h0
                @Override // java.lang.Runnable
                public final void run() {
                    ShareUtil.lambda$startShareActivityForResult$2(shareInfo, activity, shareInfo2, index, bytes);
                }
            });
            return;
        }
        if (shareInfo == null) {
            ToastUtils.shortToast(ShareConfig.getContext(), oe0.f.I);
            return;
        }
        Intent intentCreateShareIntent = createShareIntent(activity);
        Bundle bundle = new Bundle();
        bundle.putParcelable(XWinPageEntity.KEY_SHARE_INFO, shareInfo2);
        intentCreateShareIntent.putExtra(PromoteChannelInfo.RETURN_TYPE_BUNDLE, bundle);
        intentCreateShareIntent.putExtra("action", index);
        intentCreateShareIntent.putExtra("bytes", bytes);
        try {
            activity.startActivityForResult(intentCreateShareIntent, REQUEST_CODE);
        } catch (ActivityNotFoundException error11) {
            OKLog.d(TAG, error11);
            ToastUtils.shortToast(ShareConfig.getContext(), oe0.f.I);
        }
        clearJDTransferActivity(activity);
    }

    @Deprecated
    public static void lottery(Activity activity, ShareInfo shareInfo, String text2, String text22) {
    }

    public static boolean myJdScreenShotSwitchState() {
        return ScreenShotUtils.myJdScreenShotSwitchState();
    }

    public static void open(Activity activity, ShareInfo shareInfo) {
        if (activity == null || shareInfo == null) {
            return;
        }
        startShareActivityForResult(activity, shareInfo, 2, shareInfo.getShareLogoBytes());
    }

    @Deprecated
    public static List<Map<String, Object>> packChannels(List list, boolean flag, boolean flag12) {
        ArrayList arrayList = new ArrayList();
        if (WeixinUtils.checkWxSdk()) {
            arrayList.add(new Object[]{"Wxfriends", Integer.valueOf(oe0.c.M), Integer.valueOf(oe0.f.M0)});
            arrayList.add(new Object[]{"Wxmoments", Integer.valueOf(oe0.c.L), Integer.valueOf(oe0.f.W)});
        }
        if (QQUtils.checkQQSdk()) {
            arrayList.add(new Object[]{"QQfriends", Integer.valueOf(oe0.c.G), Integer.valueOf(oe0.f.f64288q0)});
            arrayList.add(new Object[]{"QQzone", Integer.valueOf(oe0.c.I), Integer.valueOf(oe0.f.f64292s0)});
        }
        if (WeiboUtils.checkWbSdk()) {
            arrayList.add(new Object[]{"Sinaweibo", Integer.valueOf(oe0.c.J), Integer.valueOf(oe0.f.O0)});
        }
        arrayList.add(new Object[]{"CopyURL", Integer.valueOf(oe0.c.C), Integer.valueOf(ToolUtil.getStringWithTC(oe0.f.B))});
        arrayList.add(new Object[]{"QRCode", Integer.valueOf(oe0.c.H), Integer.valueOf(oe0.f.f64290r0)});
        Application application = JdSdk.getInstance().getApplication();
        ArrayList arrayList2 = new ArrayList();
        int size = flag12 ? 4 : arrayList.size();
        for (int index = 0; index < size; index++) {
            Object[] objArr = (Object[]) arrayList.get(index);
            if (list.contains(objArr[0]) || (flag && objArr[0].toString().equals("QRCode"))) {
                HashMap map = new HashMap();
                map.put("channel", objArr[0]);
                map.put("image", objArr[1]);
                map.put("text", application.getString(Integer.parseInt(objArr[2].toString())));
                arrayList2.add(map);
            }
        }
        return arrayList2;
    }

    public static void panel(Activity activity, ShareInfo shareInfo) {
        if (activity == null || shareInfo == null) {
            return;
        }
        startShareActivityForResult(activity, shareInfo, 1, shareInfo.getShareLogoBytes());
    }

    public static ShareGiftModel parseByJson(JDJSONObject jDJSONObject) {
        if (jDJSONObject == null) {
            return null;
        }
        ShareGiftModel shareGiftModel = new ShareGiftModel();
        shareGiftModel.giftTitle = jDJSONObject.optString("giftTitle", "");
        shareGiftModel.giftSubTitle = jDJSONObject.optString("giftSubTitle", "");
        shareGiftModel.jumpTitle = jDJSONObject.optString("jumpTitle", "");
        shareGiftModel.jump = jDJSONObject.optString("jump", "");
        shareGiftModel.successToast = jDJSONObject.optString("successToast", "");
        shareGiftModel.failToast = jDJSONObject.optString("failToast", "");
        return shareGiftModel;
    }

    public static MpGiftParam parseMpGiftParamByJson(JDJSONObject jDJSONObject) {
        if (jDJSONObject == null) {
            return null;
        }
        MpGiftParam mpGiftParam = new MpGiftParam();
        mpGiftParam.setShareStyle(jDJSONObject.optInt("shareStyle", 0));
        mpGiftParam.setIconBubbleTitle(jDJSONObject.optString("iconBubbleTitle", ""));
        mpGiftParam.setJumpTitle(jDJSONObject.optString("jumpTitle", ""));
        JDJSONArray jDJSONArrayOptJSONArray = jDJSONObject.optJSONArray("shareTopDisplayElements");
        if (jDJSONArrayOptJSONArray != null && !jDJSONArrayOptJSONArray.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int index = 0; index < jDJSONArrayOptJSONArray.size(); index++) {
                JDJSONObject json2 = jDJSONArrayOptJSONArray.getJSONObject(index);
                if (json2 != null && !json2.isEmpty()) {
                    MpGiftParam.ShareTitleItem shareTitleItem = new MpGiftParam.ShareTitleItem();
                    shareTitleItem.setType(json2.optString("type"));
                    shareTitleItem.setValue(json2.optString("value"));
                    shareTitleItem.setColor(json2.optString("color"));
                    arrayList.add(shareTitleItem);
                }
                mpGiftParam.setShareTopDisplayElements(arrayList);
            }
        }
        mpGiftParam.setActivityUrl(jDJSONObject.optString("activityUrl", ""));
        mpGiftParam.setTouchStoneInfo(jDJSONObject.optString("touchStoneInfo", ""));
        return mpGiftParam;
    }

    public static void parseQrParams(ShareInfo shareInfo, String text2) {
        ShareImageInfo shareImageInfo;
        String strOptString;
        JDJSONObject object = JDJSON.parseObject(text2);
        if (object == null || object.size() < 2) {
            return;
        }
        int iOptInt = object.optInt("qr_type", -1);
        if (iOptInt != 0 && iOptInt != 1 && iOptInt != 2 && iOptInt != 3 && iOptInt != 4 && iOptInt != 5) {
            iOptInt = object.optInt("imageShareType", 0);
        }
        shareInfo.setShareImageInfo(new ShareImageInfo(object.optString("top_pic"), object.optString("slogan"), object.optString(object.optInt("qr_type", 0) == 2 ? "mid_pic_x" : "mid_pic"), object.optString("qr_title"), object.optString("qr_content")));
        shareInfo.getShareImageInfo().directUrl = urlDecode(object.optString("qr_direct", "").trim());
        shareInfo.getShareImageInfo().imageShareType = iOptInt;
        shareInfo.getShareImageInfo().isDecodeDirectUrl = object.optInt("isDecodeDirectUrl", 0);
        if (shareInfo.getShareImageInfo().directUrl.endsWith("/files/image/sharePosterBase64.png") || shareInfo.getShareImageInfo().directUrl.endsWith("%2Fimage%2FsharePosterBase64.png")) {
            shareImageInfo = shareInfo.getShareImageInfo();
            strOptString = shareInfo.getShareImageInfo().directUrl;
        } else {
            shareImageInfo = shareInfo.getShareImageInfo();
            strOptString = object.optString("qr_direct_path", "");
        }
        shareImageInfo.directPath = strOptString;
        shareInfo.getShareImageInfo().productPath = object.optString("mid_pic_path", "");
        shareInfo.getShareImageInfo().exParams = object.optString("exParams", "");
        shareInfo.getShareImageInfo().setChannelParams(object.optString("channelParams", ""));
        ShareImageInfo shareImageInfo2 = shareInfo.getShareImageInfo();
        if (shareImageInfo2 != null) {
            shareImageInfo2.xImageUrlV2 = object.optString("mid_pic_x2", "");
            shareImageInfo2.xTextJsonString = object.optString("qr_title_x2", "");
        }
    }

    private static String parseShareImageInfoToQrParams(ShareInfo shareInfo) {
        if (shareInfo == null || shareInfo.getShareImageInfo() == null) {
            return "";
        }
        ShareImageInfo shareImageInfo = shareInfo.getShareImageInfo();
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("qr_type", (Object) Integer.valueOf(shareImageInfo.imageShareType));
        jDJSONObject.put("imageShareType", (Object) Integer.valueOf(shareImageInfo.imageShareType));
        jDJSONObject.put("top_pic", (Object) shareImageInfo.logoUrl);
        jDJSONObject.put("slogan", (Object) shareImageInfo.slogan);
        jDJSONObject.put("mid_pic_x", (Object) shareImageInfo.productUrl);
        jDJSONObject.put("mid_pic", (Object) shareImageInfo.productUrl);
        jDJSONObject.put("qr_title", (Object) shareImageInfo.productTitle);
        jDJSONObject.put("qr_content", (Object) shareImageInfo.productDesc);
        jDJSONObject.put("qr_direct", (Object) urlEncode(shareImageInfo.directUrl));
        jDJSONObject.put("isDecodeDirectUrl", (Object) Integer.valueOf(shareImageInfo.isDecodeDirectUrl));
        jDJSONObject.put("qr_direct_path", (Object) shareImageInfo.directPath);
        jDJSONObject.put("mid_pic_path", (Object) shareImageInfo.productPath);
        jDJSONObject.put("mid_pic_x2", (Object) shareImageInfo.xImageUrlV2);
        jDJSONObject.put("qr_title_x2", (Object) shareImageInfo.xTextJsonString);
        jDJSONObject.put("channelParams", (Object) shareImageInfo.getChannelParams());
        jDJSONObject.put("exParams", (Object) shareImageInfo.getExParams());
        return jDJSONObject.toJSONString();
    }

    public static ShareInfo parseShareInfoFromBundle(Bundle bundle) {
        if (bundle == null || bundle.isEmpty()) {
            return null;
        }
        JDJSONObject jDJSONObject = new JDJSONObject();
        for (String text2 : bundle.keySet()) {
            jDJSONObject.put(text2, bundle.get(text2));
        }
        if (OKLog.D) {
            OKLog.d(TAG, "parsing shareInfo from bundle. ---> Raw bundle: " + bundle.toString() + " ---> Converted JSON: " + jDJSONObject.toJSONString());
        }
        return parseShareInfoFromJson(jDJSONObject);
    }

    public static ShareInfo parseShareInfoFromJson(JDJSONObject jDJSONObject) {
        if (jDJSONObject == null || jDJSONObject.isEmpty()) {
            return null;
        }
        String strOptString = jDJSONObject.optString("shareUrl", "");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = jDJSONObject.optString("url", "");
        }
        if (isUrlEncode(strOptString)) {
            strOptString = urlDecode(strOptString);
        }
        String text2 = strOptString;
        String strOptString2 = jDJSONObject.optString("iconUrl", "");
        if (isUrlEncode(strOptString2)) {
            strOptString2 = urlDecode(strOptString2);
        }
        ShareInfo shareInfo = new ShareInfo(text2, jDJSONObject.optString("title", ""), jDJSONObject.optString("content"), strOptString2, jDJSONObject.optString(ShareKey.shareSource, ""));
        setShareInfoByJson(shareInfo, jDJSONObject);
        return shareInfo;
    }

    public static void sendShare(Activity activity, ShareInfo shareInfo, CallbackListener callbackListener) {
        if (activity == null || shareInfo == null) {
            return;
        }
        if (callbackListener != null) {
            startShareActivityForCallback(activity, shareInfo, 2, shareInfo.getShareLogoBytes(), callbackListener, null);
        } else {
            startShareActivityForResult(activity, shareInfo, 2, shareInfo.getShareLogoBytes());
        }
    }

    public static void setAuraCheckListener(AuraCheckListener auraCheckListener2) {
        auraCheckListener = auraCheckListener2;
    }

    public static void setMyJdScreenShotSwitchState(boolean flag) {
        ScreenShotUtils.setMyJdScreenShotSwitchState(flag);
    }

    public static void setShareInfoByJson(ShareInfo shareInfo, JDJSONObject jDJSONObject) {
        JDJSONObject jDJSONObjectOptJSONObject;
        if (shareInfo == null || jDJSONObject == null || jDJSONObject.isEmpty()) {
            return;
        }
        shareInfo.setFrom(jDJSONObject.optString("from", ""));
        shareInfo.setTimeline_title(jDJSONObject.optString("timeline_title", ""));
        shareInfo.setMpId(jDJSONObject.optString("mpId", ""));
        shareInfo.setMpType(jDJSONObject.optInt("mpType", 0));
        shareInfo.setMpPath(jDJSONObject.optString("mpPath", ""));
        shareInfo.setMpIconUrl(jDJSONObject.optString("mpIconUrl", ""));
        shareInfo.setMpPreTitle(jDJSONObject.optString("mpPreTitle", ""));
        shareInfo.setMpWithShareTicket(jDJSONObject.optString("mpWithShareTicket", ""));
        shareInfo.setQrparam(jDJSONObject.optString("qrparam", ""));
        String strOptString = jDJSONObject.optString("img", "");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = shareInfo.getIconUrl();
        } else if (isUrlEncode(strOptString)) {
            strOptString = urlDecode(strOptString);
        }
        shareInfo.setImg(strOptString);
        parseQrParams(shareInfo, shareInfo.getQrparam());
        ChannelParam channelParam = new ChannelParam();
        JDJSONObject jDJSONObjectOptJSONObject2 = jDJSONObject.optJSONObject("channelParam");
        if (jDJSONObjectOptJSONObject2 != null && !jDJSONObjectOptJSONObject2.isEmpty()) {
            if (jDJSONObjectOptJSONObject2.containsKey("topChannels")) {
                channelParam.setTopChannels(JDJSON.optParseArray(jDJSONObjectOptJSONObject2.getString("topChannels"), ChannelParamInfo.class));
            }
            if (jDJSONObjectOptJSONObject2.containsKey("subChannels")) {
                channelParam.setSubChannels(JDJSON.optParseArray(jDJSONObjectOptJSONObject2.getString("subChannels"), ChannelParamInfo.class));
            }
            if (jDJSONObjectOptJSONObject2.containsKey("QRCodeChannels")) {
                channelParam.setQRCodeChannels(JDJSON.optParseArray(jDJSONObjectOptJSONObject2.getString("QRCodeChannels"), ChannelParamInfo.class));
            }
            if (jDJSONObjectOptJSONObject2.containsKey("directChannel")) {
                channelParam.setDirectChannel((ChannelParamInfo) JDJSON.optParseObject(jDJSONObjectOptJSONObject2.getString("directChannel"), ChannelParamInfo.class));
            }
        }
        shareInfo.setChannelParam(channelParam);
        shareInfo.setPanelBanner(jDJSONObject.optString("panelBanner", ""));
        if ("1".equals(jDJSONObject.optString("hidePlus", ""))) {
            shareInfo.hidePlusTag();
        }
        String strOptString2 = jDJSONObject.optString("showFriendList", "");
        if (TextUtils.equals(strOptString2, "0")) {
            shareInfo.showJDFriendChannel(false);
        } else if (TextUtils.equals(strOptString2, "1")) {
            shareInfo.showJDFriendChannel(true);
        }
        shareInfo.setJdMpTaskAction(jDJSONObject.optString("jdMpTaskAction", ""));
        shareInfo.setChannel(jDJSONObject.optString("channel", ""));
        shareInfo.setSubtitle(jDJSONObject.optString("subtitle", ""));
        shareInfo.setWxTitle(jDJSONObject.optString("wxTitle", ""));
        shareInfo.setWxMomentsTitle(jDJSONObject.optString("wxMomentsTitle", ""));
        shareInfo.setQqTitle(jDJSONObject.optString("qqTitle", ""));
        shareInfo.setQqzoneTitle(jDJSONObject.optString("qqzoneTitle", ""));
        shareInfo.setWeiboTitle(jDJSONObject.optString("weiboTitle", ""));
        shareInfo.setJdMeTitle(jDJSONObject.optString("jdMeTitle", ""));
        shareInfo.setWxContent(jDJSONObject.optString("wxContent", ""));
        shareInfo.setWxMomentsContent(jDJSONObject.optString("wxMomentsContent", ""));
        shareInfo.setQqContent(jDJSONObject.optString("qqContent", ""));
        shareInfo.setQqZoneContent(jDJSONObject.optString("qqZoneContent", ""));
        shareInfo.setWeiboContent(jDJSONObject.optString("weiboContent", ""));
        shareInfo.setWeiboUseAPI(jDJSONObject.optBoolean("weiboUseAPI", false));
        shareInfo.setClientIp(jDJSONObject.optString("clientIp", ""));
        shareInfo.setWhatsAppContent(jDJSONObject.optString("whatsAppContent", ""));
        shareInfo.setFacebookContent(jDJSONObject.optString("facebookContent", ""));
        shareInfo.setInstagramContent(jDJSONObject.optString("instagramContent", ""));
        shareInfo.setJdMeContent(jDJSONObject.optString("jdMeContent", ""));
        String strOptString3 = jDJSONObject.optString("incentiveBizType", "");
        String strOptString4 = jDJSONObject.optString("incentiveBizId", "");
        if (!TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString3)) {
            shareInfo.setIncentiveBizId(strOptString4);
            shareInfo.setIncentiveBizType(strOptString3);
        }
        shareInfo.setAction(jDJSONObject.optString("shareActionType", ""));
        shareInfo.setShareAction(jDJSONObject.optInt("shareAction", 1));
        JDJSONObject jDJSONObjectOptJSONObject3 = jDJSONObject.optJSONObject("keyparam");
        if (jDJSONObjectOptJSONObject3 != null && jDJSONObjectOptJSONObject3.size() > 1) {
            shareInfo.setKeyparam(jDJSONObjectOptJSONObject3.toJSONString());
        }
        shareInfo.setWeiXinContentParam(jDJSONObject.optString("weiXinContentParam", ""));
        shareInfo.setIsNewWeixinShareUI(jDJSONObject.optString("isNewWeixinShareUI", "0"));
        shareInfo.setIsOnlyShowMp(jDJSONObject.optString("isOnlyShowMp", "0"));
        shareInfo.setShareSource(jDJSONObject.optString(ShareKey.shareSource, ""));
        shareInfo.setCmChannel(CmChannelInfo.parseShareChannelInfo(jDJSONObject.optJSONArray("cmChannel")));
        JDJSONObject jDJSONObjectOptJSONObject4 = jDJSONObject.optJSONObject("shareGiftParam");
        if (jDJSONObjectOptJSONObject4 != null && jDJSONObjectOptJSONObject4.size() > 1) {
            shareInfo.setShareGiftParam(parseByJson(jDJSONObjectOptJSONObject4));
        }
        JDJSONObject jDJSONObjectOptJSONObject5 = jDJSONObject.optJSONObject("mpGiftParam");
        if (jDJSONObjectOptJSONObject5 != null) {
            shareInfo.setMpGiftParam(parseMpGiftParamByJson(jDJSONObjectOptJSONObject5));
        }
        if (MobileConfigSwitchUtils.canShowTShare() && (jDJSONObjectOptJSONObject = jDJSONObject.optJSONObject("shareMainParams")) != null && jDJSONObjectOptJSONObject.size() > 1) {
            shareInfo.setShareMainParams(shareMainParamsParseByJson(jDJSONObjectOptJSONObject));
        }
        JDJSONObject jDJSONObjectOptJSONObject6 = jDJSONObject.optJSONObject("xhsparam");
        if (jDJSONObjectOptJSONObject6 != null && jDJSONObjectOptJSONObject6.size() > 1) {
            shareInfo.setXhsparam(jDJSONObjectOptJSONObject6.toJSONString());
        }
        shareInfo.setSkuBigImg(jDJSONObject.optString("skuBigImg", ""));
        shareInfo.setJdMeExtends(jDJSONObject.optString("jdMeExtends", ""));
        if (OKLog.D) {
            OKLog.d(TAG, " new shareInfo -->> title : " + shareInfo.getTitle() + ", content : " + shareInfo.getContent() + ", wxMomentsContent : " + shareInfo.getWxMomentsContent() + ", shareUrl : " + shareInfo.getUrl() + ", iconUrl : " + shareInfo.getIconUrl() + ", from : " + shareInfo.getFrom() + ", xhsparam : " + shareInfo.getXhsparam());
        }
    }

    public static ShareMainParams shareMainParamsParseByJson(JDJSONObject jDJSONObject) {
        if (jDJSONObject == null) {
            return null;
        }
        ShareMainParams shareMainParams = new ShareMainParams();
        shareMainParams.setType(jDJSONObject.optInt("type", 0));
        shareMainParams.setDirect(jDJSONObject.optString(TNConstants.RES_TYPE_DIRECT, ""));
        shareMainParams.setExParams(jDJSONObject.optString("exParams", ""));
        return shareMainParams;
    }

    public static void showShareDialog(Activity activity, ShareInfo shareInfo) {
        if (activity == null || shareInfo == null) {
            return;
        }
        startShareActivityForResult(activity, shareInfo, 1, shareInfo.getShareLogoBytes());
    }

    public static String[] splitTransaction(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return new String[]{"", ""};
        }
        String[] strArrSplit = text2.split("##");
        return strArrSplit.length > 1 ? strArrSplit : new String[]{text2, ""};
    }

    public static void startShareActivityForCallback(final Activity activity, final ShareInfo shareInfo, final int index, final byte[] bytes, final CallbackListener callbackListener, final ClickCallbackListener clickCallbackListener) {
        if (ShareConfig.isReady() && !isColdDown()) {
            MtaTempUtil.setStartTime(System.currentTimeMillis());
            bizFilter(activity, shareInfo);
            shareInfo.setShareAction(index);
            getServerData(activity, shareInfo, new ServerDataListener() { // from class: com.jingdong.common.utils.i0
                @Override // com.jingdong.common.utils.ShareUtil.ServerDataListener
                public final void resultData(boolean flag, ShareInfo shareInfo2) {
                    ShareUtil.lambda$startShareActivityForCallback$5(shareInfo, callbackListener, clickCallbackListener, activity, index, bytes, flag, shareInfo2);
                }
            });
        }
    }

    public static void startShareActivityForResult(final Activity activity, final ShareInfo shareInfo, final int index, final byte[] bytes) {
        if (ShareConfig.isReady() && !isColdDown()) {
            MtaTempUtil.setStartTime(System.currentTimeMillis());
            bizFilter(activity, shareInfo);
            shareInfo.setShareAction(index);
            getServerData(activity, shareInfo, new ServerDataListener() { // from class: com.jingdong.common.utils.k0
                @Override // com.jingdong.common.utils.ShareUtil.ServerDataListener
                public final void resultData(boolean flag, ShareInfo shareInfo2) {
                    ShareUtil.lambda$startShareActivityForResult$3(shareInfo, activity, index, bytes, flag, shareInfo2);
                }
            });
        }
    }

    public static String urlDecode(String text2) {
        if (text2 == null) {
            return "";
        }
        try {
            return URLDecoder.decode(text2, "utf8");
        } catch (Exception error11) {
            if (!OKLog.E) {
                return text2;
            }
            error11.printStackTrace();
            return text2;
        }
    }

    public static String urlEncode(String text2) {
        if (text2 == null) {
            return "";
        }
        try {
            return URLEncoder.encode(text2, "utf8");
        } catch (Exception error11) {
            if (!OKLog.E) {
                return text2;
            }
            error11.printStackTrace();
            return text2;
        }
    }

    public static Bitmap createQRCode(String text2, int index) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("createQRCode - ");
        sb2.append(Thread.currentThread().getName());
        Bitmap bitmapCreateBitmap = null;
        try {
            Hashtable hashtable = new Hashtable();
            hashtable.put(EncodeHintType.CHARACTER_SET, "utf-8");
            BitMatrix bitMatrixEncode = new QRCodeWriter().encode(text2, BarcodeFormat.QR_CODE, DPIUtil.getWidthByDesignValue720(ShareConfig.getContext(), index), DPIUtil.getWidthByDesignValue720(ShareConfig.getContext(), index), hashtable);
            int width = bitMatrixEncode.getWidth();
            int height = bitMatrixEncode.getHeight();
            int[] iArr = new int[width * height];
            int index12 = 0;
            int index13 = 0;
            for (int index14 = 0; index14 < height; index14++) {
                for (int index15 = 0; index15 < width; index15++) {
                    if (bitMatrixEncode.get(index15, index14)) {
                        if (index12 == 0 && index13 == 0) {
                            index13 = index14;
                            index12 = index15;
                        }
                        iArr[(index14 * width) + index15] = -16777216;
                    } else {
                        iArr[(index14 * width) + index15] = -1;
                    }
                }
            }
            int index16 = width - (index12 * 2);
            int index17 = height - (index13 * 2);
            int[] iArr2 = new int[index16 * index17];
            for (int index18 = 0; index18 < index17; index18++) {
                for (int index19 = 0; index19 < index16; index19++) {
                    iArr2[(index18 * index16) + index19] = iArr[((index18 + index13) * width) + index19 + index12];
                }
            }
            bitmapCreateBitmap = Bitmap.createBitmap(index16, index17, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr2, 0, index16, 0, 0, index16, index17);
            bitmapCreateBitmap.toString();
            return bitmapCreateBitmap;
        } catch (Exception error11) {
            if (!OKLog.E) {
                return bitmapCreateBitmap;
            }
            error11.printStackTrace();
            return bitmapCreateBitmap;
        }
    }

    public static void dealSharedPin(Bundle bundle, String text2) {
        if (bundle == null || isColdDown()) {
            return;
        }
        String string = bundle.getString("ShareTm", "");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(text2)) {
            return;
        }
        String strEncryptPin = encryptPin(text2);
        if (TextUtils.isEmpty(strEncryptPin)) {
            return;
        }
        String strUrlEncode = urlEncode(string);
        String strUrlEncode2 = urlEncode(strEncryptPin);
        if (TextUtils.isEmpty(strUrlEncode) || TextUtils.isEmpty(strUrlEncode2)) {
            return;
        }
        String text22 = "https://" + ShareConfig.getShareConfigImpl().getWmpHost() + "/relation/save?src=" + strUrlEncode + "&dest=" + strUrlEncode2;
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setUrl(text22);
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
        if (OKLog.D) {
            OKLog.d(TAG, text22);
        }
    }

    @Deprecated
    public static void lottery(Activity activity, ShareInfo shareInfo, String text2, String text22, String text3) {
    }

    public static ShareInfo parseShareInfoFromJson(String text2) {
        JDJSONObject object = null;
        if (TextUtils.isEmpty(text2)) {
            return null;
        }
        try {
            object = JDJSON.parseObject(text2);
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
        return parseShareInfoFromJson(object);
    }

    public static void showShareDialog(Activity activity, ShareInfo shareInfo, CallbackListener callbackListener) {
        if (activity == null || shareInfo == null) {
            return;
        }
        if (callbackListener != null) {
            startShareActivityForCallback(activity, shareInfo, 1, shareInfo.getShareLogoBytes(), callbackListener, null);
        } else {
            startShareActivityForResult(activity, shareInfo, 1, shareInfo.getShareLogoBytes());
        }
    }

    public static void showShareDialog(Activity activity, ShareInfo shareInfo, CallbackListener callbackListener, ClickCallbackListener clickCallbackListener) {
        if (activity == null || shareInfo == null) {
            return;
        }
        if (callbackListener == null && clickCallbackListener == null) {
            startShareActivityForResult(activity, shareInfo, 1, shareInfo.getShareLogoBytes());
        } else {
            startShareActivityForCallback(activity, shareInfo, 1, shareInfo.getShareLogoBytes(), callbackListener, clickCallbackListener);
        }
    }
}
