package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.jingdong.common.ExtendTextViewUtils;
import com.jingdong.common.entity.ShareInfo;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdshare.sdk.utils.AppInfoUtils;
import com.jingdong.jdshare.sdk.utils.ShareConstants;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import java.util.ArrayList;

/**
 * 逆向注释：`com/jingdong/common/utils/QQUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（12 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>check</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>checkQQInstall</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getIconUrl</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getTencentInstance</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>hasAlreadyLogin</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>qqOpenSDKLogin</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>qqOpenSDKLoginWithToast</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>shareToQQ</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>shareToQZone</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>qqOpenSDKLogin</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>qqOpenSDKLoginWithToast</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>shareToQQ</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class QQUtil {
    private static final int QQ_SHARE_SUMMARY_LIMIT = 30;
    private static final int QQ_SHARE_TITLE_LIMIT = 30;
    private static final int QZONE_SHARE_SUMMARY_LIMIT = 600;
    private static final int QZONE_SHARE_TITLE_LIMIT = 200;
    private static final String TAG = "QQUtil";
    private static Tencent mTencent;

    public static boolean check(Context context) {
        Tencent.resetQQAppInfoCache();
        return getTencentInstance().isQQInstalled(context);
    }

    private static boolean checkQQInstall() {
        try {
            JdSdk.getInstance().getApplication().getPackageManager().getApplicationInfo("com.tencent.mobileqq", 8192);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    @Deprecated
    private static String getIconUrl(Activity activity, String text2) {
        return TextUtils.isEmpty(text2) ? "https://img12.360buyimg.com/imagetools/jfs/t1/196793/1/9562/5292/60d0576eEa1a70e94/ad29e5f651f8434b.png" : text2;
    }

    public static Tencent getTencentInstance() {
        if (mTencent == null) {
            mTencent = Tencent.createInstance(com.jingdong.common.share.ApplicationInfoUtils.getQQId(), JdSdk.getInstance().getApplicationContext(), ShareConstants.getFileProviderAuthorities());
            if (JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplication())) {
                Tencent.setIsPermissionGranted(true, BaseInfo.getDeviceModel());
            }
        }
        return mTencent;
    }

    private static void hasAlreadyLogin(Activity activity) {
        Tencent tencentInstance = getTencentInstance();
        if (tencentInstance.isSessionValid()) {
            tencentInstance.logout(activity);
        }
    }

    public static void qqOpenSDKLogin(Activity activity, IUiListener iUiListener) {
        hasAlreadyLogin(activity);
        try {
            getTencentInstance().login(activity, "all", iUiListener);
        } catch (Exception unused) {
        }
    }

    public static void qqOpenSDKLoginWithToast(Activity activity, IUiListener iUiListener) {
        if (checkQQInstall()) {
            hasAlreadyLogin(activity);
            try {
                getTencentInstance().login(activity, "all", iUiListener);
            } catch (Exception unused) {
            }
        }
    }

    @Deprecated
    public static void shareToQQ(Activity activity, ShareInfo shareInfo, IUiListener iUiListener) {
        if (activity == null || shareInfo == null || iUiListener == null) {
            return;
        }
        if (!TextUtils.isEmpty(shareInfo.getTitle()) && shareInfo.getTitle().length() > 30) {
            shareInfo.setTitle(shareInfo.getTitle().substring(0, 27) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getQqTitle()) && shareInfo.getQqTitle().length() > 30) {
            shareInfo.setQqTitle(shareInfo.getQqTitle().substring(0, 27) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getTitleLottery()) && shareInfo.getTitleLottery().length() > 30) {
            shareInfo.setTitleLottery(shareInfo.getTitleLottery().substring(0, 27) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getContent()) && shareInfo.getContent().length() > 30) {
            shareInfo.setContent(shareInfo.getContent().substring(0, 27) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getQqContent()) && shareInfo.getQqContent().length() > 30) {
            shareInfo.setQqContent(shareInfo.getQqContent().substring(0, 27) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getSummaryLottery()) && shareInfo.getSummaryLottery().length() > 30) {
            shareInfo.setSummaryLottery(shareInfo.getSummaryLottery().substring(0, 27) + ExtendTextViewUtils.DOT);
        }
        String qqTitle = !TextUtils.isEmpty(shareInfo.getQqTitle()) ? shareInfo.getQqTitle() : shareInfo.getTitle();
        String qqContent = !TextUtils.isEmpty(shareInfo.getQqContent()) ? shareInfo.getQqContent() : shareInfo.getContent();
        String cpsUrl = shareInfo.getCpsUrl();
        if (TextUtils.isEmpty(cpsUrl)) {
            cpsUrl = ShareUtil.getShareUrl(shareInfo.getUrl(), "QQfriends");
        } else {
            if (!TextUtils.isEmpty(shareInfo.getTitleLottery())) {
                qqTitle = shareInfo.getTitleLottery();
            }
            if (!TextUtils.isEmpty(shareInfo.getSummaryLottery())) {
                qqContent = shareInfo.getSummaryLottery();
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 1);
        bundle.putInt("cflag", 2);
        bundle.putString("targetUrl", cpsUrl);
        bundle.putString("title", qqTitle);
        bundle.putString("summary", qqContent);
        bundle.putString("imageUrl", getIconUrl(activity, shareInfo.getIconUrl()));
        bundle.putString("appName", AppInfoUtils.getAppName());
        if (getTencentInstance() != null) {
            getTencentInstance().shareToQQ(activity, bundle, iUiListener);
        }
    }

    @Deprecated
    public static void shareToQZone(Activity activity, ShareInfo shareInfo, IUiListener iUiListener) {
        if (activity == null || shareInfo == null || iUiListener == null) {
            return;
        }
        if (!TextUtils.isEmpty(shareInfo.getTitle()) && shareInfo.getTitle().length() > 200) {
            shareInfo.setTitle(shareInfo.getTitle().substring(0, com.jd.lib.babel.i1.i.TOPSAFEDISTANCE_DEFAULT) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getTitleLottery()) && shareInfo.getTitleLottery().length() > 200) {
            shareInfo.setTitleLottery(shareInfo.getTitleLottery().substring(0, com.jd.lib.babel.i1.i.TOPSAFEDISTANCE_DEFAULT) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getQqzoneTitle()) && shareInfo.getQqzoneTitle().length() > 200) {
            shareInfo.setQqzoneTitle(shareInfo.getQqzoneTitle().substring(0, com.jd.lib.babel.i1.i.TOPSAFEDISTANCE_DEFAULT) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getContent()) && shareInfo.getContent().length() > 600) {
            shareInfo.setContent(shareInfo.getContent().substring(0, 597) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getSummaryLottery()) && shareInfo.getSummaryLottery().length() > 600) {
            shareInfo.setSummaryLottery(shareInfo.getSummaryLottery().substring(0, 597) + ExtendTextViewUtils.DOT);
        }
        if (!TextUtils.isEmpty(shareInfo.getQqZoneContent()) && shareInfo.getQqZoneContent().length() > 600) {
            shareInfo.setQqZoneContent(shareInfo.getQqZoneContent().substring(0, 597) + ExtendTextViewUtils.DOT);
        }
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(getIconUrl(activity, shareInfo.getIconUrl()));
        String qqzoneTitle = !TextUtils.isEmpty(shareInfo.getQqzoneTitle()) ? shareInfo.getQqzoneTitle() : shareInfo.getTitle();
        String qqZoneContent = !TextUtils.isEmpty(shareInfo.getQqZoneContent()) ? shareInfo.getQqZoneContent() : shareInfo.getContent();
        String cpsUrl = shareInfo.getCpsUrl();
        if (TextUtils.isEmpty(cpsUrl)) {
            cpsUrl = ShareUtil.getShareUrl(shareInfo.getUrl(), "QQzone");
        } else {
            if (!TextUtils.isEmpty(shareInfo.getTitleLottery())) {
                qqzoneTitle = shareInfo.getTitleLottery();
            }
            if (!TextUtils.isEmpty(shareInfo.getSummaryLottery())) {
                qqZoneContent = shareInfo.getSummaryLottery();
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 1);
        bundle.putString("title", qqzoneTitle);
        bundle.putString("summary", qqZoneContent);
        bundle.putString("targetUrl", cpsUrl);
        bundle.putStringArrayList("imageUrl", arrayList);
        if (getTencentInstance() != null) {
            getTencentInstance().shareToQzone(activity, bundle, iUiListener);
        }
    }

    public static void qqOpenSDKLogin(Fragment fragment, IUiListener iUiListener) {
        hasAlreadyLogin(fragment.getActivity());
        try {
            getTencentInstance().login(fragment.getActivity(), "all", iUiListener);
        } catch (Exception unused) {
        }
    }

    public static void qqOpenSDKLoginWithToast(Fragment fragment, IUiListener iUiListener) {
        if (checkQQInstall()) {
            hasAlreadyLogin(fragment.getActivity());
            try {
                getTencentInstance().login(fragment.getActivity(), "all", iUiListener);
            } catch (Exception unused) {
            }
        }
    }

    @Deprecated
    public static void shareToQQ(Activity activity, ShareInfo shareInfo, String text2, IUiListener iUiListener) {
        if (activity == null || shareInfo == null || TextUtils.isEmpty(text2) || iUiListener == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 5);
        bundle.putInt("cflag", 2);
        bundle.putString("imageLocalUrl", text2);
        bundle.putString("appName", AppInfoUtils.getAppName());
        if (getTencentInstance() != null) {
            getTencentInstance().shareToQQ(activity, bundle, iUiListener);
        }
    }
}
