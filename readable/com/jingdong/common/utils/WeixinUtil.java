package com.jingdong.common.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.ExtendTextViewUtils;
import com.jingdong.common.entity.ShareInfo;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdshare.sdk.utils.BizShareUtil;
import com.jingdong.sdk.oklog.OKLog;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

/**
 * 逆向注释：`com/jingdong/common/utils/WeixinUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`WX_SHARE_DESCRIPTION_LIMIT`、`WX_SHARE_TITLE_LIMIT`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>check</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>checkSupportFileProvider</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>createAndRegisterWX</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>doWXShare</code></td><td>4</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getWXApi</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isWXAppSupportAPI</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isWXInstalled</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>wxLogin</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>wxLoginWithToast</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>doWXShare</code></td><td>4</td></tr>
 * <tr><td>11</td><td>public</td><td><code>doWXShare</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WeixinUtil {
    private static final String TAG = "WeixinUtil";
    public static final int WX_SHARE_DESCRIPTION_LIMIT = 1024;
    public static final int WX_SHARE_TITLE_LIMIT = 512;
    private static IWXAPI wxApi;

    @Deprecated
    public static boolean check() {
        return isWXInstalled() && isWXAppSupportAPI();
    }

    public static boolean checkSupportFileProvider() {
        return Build.VERSION.SDK_INT >= 24 && getWXApi().getWXAppSupportAPI() >= 654314752;
    }

    public static void createAndRegisterWX(Context context, Boolean bool) {
        try {
            String wxId = com.jingdong.common.share.ApplicationInfoUtils.getWxId();
            IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context, wxId, bool.booleanValue());
            wxApi = iwxapiCreateWXAPI;
            iwxapiCreateWXAPI.registerApp(wxId);
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, "Create weixin API failed.");
                OKLog.e(TAG, error11);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0238 A[PHI: r5 r6 r7 r8
      0x0238: PHI (r5v10 java.lang.String) = (r5v2 java.lang.String), (r5v11 java.lang.String) binds: [B:91:0x02b1, B:69:0x0236] A[DONT_GENERATE, DONT_INLINE]
      0x0238: PHI (r6v5 java.lang.String) = (r6v2 java.lang.String), (r6v6 java.lang.String) binds: [B:91:0x02b1, B:69:0x0236] A[DONT_GENERATE, DONT_INLINE]
      0x0238: PHI (r7v11 java.lang.String) = (r7v2 java.lang.String), (r7v15 java.lang.String) binds: [B:91:0x02b1, B:69:0x0236] A[DONT_GENERATE, DONT_INLINE]
      0x0238: PHI (r8v12 java.lang.String) = (r8v8 java.lang.String), (r8v19 java.lang.String) binds: [B:91:0x02b1, B:69:0x0236] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x025a A[PHI: r6 r7
      0x025a: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v6 java.lang.String) binds: [B:97:0x02cb, B:75:0x0258] A[DONT_GENERATE, DONT_INLINE]
      0x025a: PHI (r7v6 java.lang.String) = (r7v3 java.lang.String), (r7v16 java.lang.String) binds: [B:97:0x02cb, B:75:0x0258] A[DONT_GENERATE, DONT_INLINE]] */
    @Deprecated
    public static void doWXShare(ShareInfo shareInfo, boolean flag, boolean flag12, byte[] bytes) {
        String timeline_title;
        String wxMomentsContent;
        String text2;
        String string;
        WXMediaMessage wXMediaMessage;
        if (shareInfo == null || bytes == null) {
            return;
        }
        if (!TextUtils.isEmpty(shareInfo.getTitle()) && shareInfo.getTitle().length() > 512) {
            shareInfo.setTitle(shareInfo.getTitle().substring(0, 509) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getTimeline_title()) && shareInfo.getTimeline_title().length() > 512) {
            shareInfo.setTimeline_title(shareInfo.getTimeline_title().substring(0, 509) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getTitleLottery()) && shareInfo.getTitleLottery().length() > 512) {
            shareInfo.setTitleLottery(shareInfo.getTitleLottery().substring(0, 509) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getWxTitle()) && shareInfo.getWxTitle().length() > 512) {
            shareInfo.setWxTitle(shareInfo.getWxTitle().substring(0, 509) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getWxMomentsTitle()) && shareInfo.getWxMomentsTitle().length() > 512) {
            shareInfo.setWxMomentsTitle(shareInfo.getWxMomentsTitle().substring(0, 509) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getSummaryLottery()) && shareInfo.getSummaryLottery().length() > 1024) {
            shareInfo.setSummaryLottery(shareInfo.getSummaryLottery().substring(0, 1021) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getWxcontent()) && shareInfo.getWxcontent().length() > 1024) {
            shareInfo.setWxcontent(shareInfo.getWxcontent().substring(0, 1021) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getWxMomentsContent()) && shareInfo.getWxMomentsContent().length() > 1024) {
            shareInfo.setWxMomentsContent(shareInfo.getWxMomentsContent().substring(0, 1021) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getWxContent()) && shareInfo.getWxContent().length() > 1024) {
            shareInfo.setWxContent(shareInfo.getWxContent().substring(0, 1021) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getContent()) && shareInfo.getContent().length() > 1024) {
            shareInfo.setContent(shareInfo.getContent().substring(0, 1021) + ExtendTextViewUtils.DOT);
        }
        String cpsUrl = shareInfo.getCpsUrl();
        String transaction = shareInfo.getTransaction();
        if (flag12) {
            timeline_title = !TextUtils.isEmpty(shareInfo.getWxTitle()) ? shareInfo.getWxTitle() : shareInfo.getTitle();
            if (TextUtils.isEmpty(shareInfo.getWxContent())) {
                wxMomentsContent = !TextUtils.isEmpty(shareInfo.getWxcontent()) ? shareInfo.getWxcontent() : shareInfo.getContent();
            } else {
                wxMomentsContent = shareInfo.getWxContent();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(transaction);
            sb2.append("##");
            text2 = "Wxfriends";
            sb2.append("Wxfriends");
            string = sb2.toString();
            if (TextUtils.isEmpty(cpsUrl)) {
                cpsUrl = ShareUtil.getShareUrl(shareInfo.getUrl(), text2);
            } else {
                if (!TextUtils.isEmpty(shareInfo.getTitleLottery())) {
                    timeline_title = shareInfo.getTitleLottery();
                }
                if (!TextUtils.isEmpty(shareInfo.getSummaryLottery())) {
                    wxMomentsContent = shareInfo.getSummaryLottery();
                }
            }
        } else {
            timeline_title = shareInfo.getTimeline_title();
            if (!TextUtils.isEmpty(shareInfo.getWxMomentsTitle())) {
                timeline_title = shareInfo.getWxMomentsTitle();
            } else if (TextUtils.isEmpty(timeline_title) || timeline_title.equalsIgnoreCase(TNConstants.NULL_VALUE)) {
                timeline_title = shareInfo.getTitle();
            }
            wxMomentsContent = !TextUtils.isEmpty(shareInfo.getWxMomentsContent()) ? shareInfo.getWxMomentsContent() : shareInfo.getContent();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(transaction);
            sb3.append("##");
            text2 = "Wxmoments";
            sb3.append("Wxmoments");
            string = sb3.toString();
            if (TextUtils.isEmpty(cpsUrl)) {
                cpsUrl = ShareUtil.getShareUrl(shareInfo.getUrl(), text2);
            } else {
                if (!TextUtils.isEmpty(shareInfo.getTitleLottery())) {
                    timeline_title = shareInfo.getTitleLottery();
                }
                if (!TextUtils.isEmpty(shareInfo.getSummaryLottery())) {
                    wxMomentsContent = shareInfo.getSummaryLottery();
                }
            }
        }
        if (flag12 && flag) {
            WXMiniProgramObject wXMiniProgramObject = new WXMiniProgramObject();
            wXMiniProgramObject.miniprogramType = shareInfo.getMpType();
            wXMiniProgramObject.webpageUrl = cpsUrl;
            if (!TextUtils.isEmpty(shareInfo.getMpWithShareTicket())) {
                wXMiniProgramObject.withShareTicket = !TextUtils.equals(shareInfo.getMpWithShareTicket(), "0");
            }
            wXMiniProgramObject.userName = shareInfo.getMpId();
            wXMiniProgramObject.path = BizShareUtil.getMpPath(shareInfo);
            wXMediaMessage = new WXMediaMessage(wXMiniProgramObject);
            if (!TextUtils.isEmpty(shareInfo.getMpPreTitle())) {
                timeline_title = shareInfo.getMpPreTitle() + timeline_title;
                if (timeline_title.length() > 512) {
                    timeline_title = timeline_title.substring(0, 509) + ExtendTextViewUtils.DOT;
                }
            }
        } else {
            WXWebpageObject wXWebpageObject = new WXWebpageObject();
            wXWebpageObject.webpageUrl = cpsUrl;
            wXMediaMessage = new WXMediaMessage(wXWebpageObject);
        }
        wXMediaMessage.title = timeline_title;
        wXMediaMessage.thumbData = bytes;
        wXMediaMessage.description = wxMomentsContent;
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = string;
        req.message = wXMediaMessage;
        req.scene = !flag12 ? 1 : 0;
        getWXApi().sendReq(req);
    }

    public static IWXAPI getWXApi() {
        if (wxApi == null) {
            createAndRegisterWX(JdSdk.getInstance().getApplication(), Boolean.TRUE);
        }
        return wxApi;
    }

    public static boolean isWXAppSupportAPI() {
        return getWXApi().getWXAppSupportAPI() >= 620823552;
    }

    public static boolean isWXInstalled() {
        return getWXApi().isWXAppInstalled();
    }

    public static void wxLogin(String text2) {
        if (!isWXInstalled()) {
            if (OKLog.D) {
                OKLog.i("JD_Smith", "Wechat not available.");
            }
        } else {
            if (OKLog.D) {
                OKLog.i("JD_Smith", "Wechat is ok.");
            }
            SendAuth.Req req = new SendAuth.Req();
            req.scope = "snsapi_userinfo";
            req.state = text2;
            getWXApi().sendReq(req);
        }
    }

    public static void wxLoginWithToast(String text2) {
        if (check()) {
            if (OKLog.D) {
                OKLog.i("JD_Smith", "Wechat is ok.");
            }
            SendAuth.Req req = new SendAuth.Req();
            req.scope = "snsapi_userinfo";
            req.state = text2;
            getWXApi().sendReq(req);
        }
    }

    @Deprecated
    public static void doWXShare(ShareInfo shareInfo, boolean flag, byte[] bytes, Bitmap bitmap) {
        int index;
        if (shareInfo == null || bytes == null || bitmap == null) {
            return;
        }
        WXImageObject wXImageObject = new WXImageObject(bitmap);
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXImageObject;
        wXMediaMessage.title = shareInfo.getTitle();
        wXMediaMessage.thumbData = bytes;
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.message = wXMediaMessage;
        if (flag) {
            req.transaction = shareInfo.getTransaction() + "##Wxfriends";
            index = 0;
        } else {
            req.transaction = shareInfo.getTransaction() + "##Wxmoments";
            index = 1;
        }
        req.scene = index;
        getWXApi().sendReq(req);
    }

    @Deprecated
    public static void doWXShare(ShareInfo shareInfo, boolean flag, byte[] bytes, String text2) {
        int index;
        if (shareInfo == null || bytes == null || TextUtils.isEmpty(text2)) {
            return;
        }
        WXImageObject wXImageObject = new WXImageObject();
        wXImageObject.setImagePath(text2);
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXImageObject;
        wXMediaMessage.title = shareInfo.getTitle();
        wXMediaMessage.thumbData = bytes;
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.message = wXMediaMessage;
        if (flag) {
            req.transaction = shareInfo.getTransaction() + "##Wxfriends";
            index = 0;
        } else {
            req.transaction = shareInfo.getTransaction() + "##Wxmoments";
            index = 1;
        }
        req.scene = index;
        getWXApi().sendReq(req);
    }
}
