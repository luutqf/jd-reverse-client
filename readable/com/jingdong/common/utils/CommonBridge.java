package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jd.libs.xwin.base.entity.XWinPageEntity;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.MBaseKeyNames;
import com.jingdong.common.deeplinkhelper.DeepLinkMHelper;
import com.jingdong.common.entity.Commercial;
import com.jingdong.common.entity.ShareInfo;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.jdsdk.utils.SerializableContainer;
import com.jingdong.jdsdk.utils.URLParamMap;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/CommonBridge.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（17 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>forwardWebActivity</code></td><td>5</td></tr>
 * <tr><td>2</td><td>public</td><td><code>forwardWebActivityJugeNF</code></td><td>4</td></tr>
 * <tr><td>3</td><td>public</td><td><code>forwardWebActivityNotNewTask</code></td><td>4</td></tr>
 * <tr><td>4</td><td>public</td><td><code>goToMWithUrl</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>goToMWithUrlNotInFrame</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>goToMWithUrlShareInfo</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>goToMovie</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>goToWebActivityForResultWithUrl</code></td><td>4</td></tr>
 * <tr><td>9</td><td>public</td><td><code>toBrowserInFrame</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>toBrowserInFrameNew</code></td><td>4</td></tr>
 * <tr><td>11</td><td>public</td><td><code>forwardWebActivity</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>goToMWithUrl</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>forwardWebActivity</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>goToMWithUrl</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>forwardWebActivity</code></td><td>4</td></tr>
 * <tr><td>16</td><td>public</td><td><code>goToMWithUrl</code></td><td>3</td></tr>
 * <tr><td>17</td><td>public</td><td><code>forwardWebActivity</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CommonBridge {
    public static void forwardWebActivity(Context context, String text2, String text22, boolean flag, String text3) {
        Bundle bundle = new Bundle();
        if (flag) {
            bundle.putBoolean("com.360buy:clearHistoryFlag", true);
        }
        bundle.putInt("com.360buy:navigationDisplayFlag", -1);
        bundle.putString("url", text22);
        if (TextUtils.equals(text3, MBaseKeyNames.VALUE_ORIENTATION)) {
            bundle.putString("orientation", text3);
            bundle.putBoolean(MBaseKeyNames.KEy_FROM_GAME, true);
        }
        DeepLinkMHelper.startWebActivityFullScreen(context, bundle);
    }

    public static void forwardWebActivityJugeNF(BaseActivity baseActivity, String text2, URLParamMap uRLParamMap, boolean flag) {
        Bundle bundle = new Bundle();
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle.putSerializable("urlParamMap", serializableContainer);
        bundle.putString("urlAction", text2);
        bundle.putBoolean(BaseActivity.ISFROMNF, flag);
        DeepLinkMHelper.startWebActivity(baseActivity, bundle, 268435456);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void forwardWebActivityNotNewTask(IMyActivity iMyActivity, String text2, URLParamMap uRLParamMap, Commercial commercial) {
        Bundle bundle = new Bundle();
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle.putSerializable("urlParamMap", serializableContainer);
        bundle.putString("urlAction", text2);
        if (commercial != null) {
            Integer num = commercial.ynShare;
            bundle.putBoolean(MBaseKeyNames.IS_NEED_SHARE, (num == null ? 0 : num.intValue()) == 1);
            bundle.putString(MBaseKeyNames.SHARE_TITLE, commercial.title);
            bundle.putString("shareUrl", commercial.action);
        }
        DeepLinkMHelper.startWebActivity((Context) iMyActivity, bundle);
    }

    public static void goToMWithUrl(Activity activity, String text2) {
        goToMWithUrl(activity, text2, (Commercial) null);
    }

    public static void goToMWithUrlNotInFrame(BaseActivity baseActivity, String text2) {
        if (OKLog.D) {
            OKLog.d("TEST", " -->> url : " + text2);
        }
        if (baseActivity == null || TextUtils.isEmpty(text2)) {
            return;
        }
        URLParamMap uRLParamMap = new URLParamMap();
        uRLParamMap.put("to", text2);
        Bundle bundle = new Bundle();
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle.putSerializable("urlParamMap", serializableContainer);
        bundle.putString("urlAction", "to");
        DeepLinkMHelper.startWebActivity(baseActivity, bundle);
    }

    public static void goToMWithUrlShareInfo(BaseActivity baseActivity, String text2, ShareInfo shareInfo) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        URLParamMap uRLParamMap = new URLParamMap();
        uRLParamMap.put("to", text2);
        Bundle bundle = new Bundle();
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle.putSerializable("urlParamMap", serializableContainer);
        bundle.putString("urlAction", "to");
        bundle.putBoolean(MBaseKeyNames.IS_USE_RIGHT_BUTTON, false);
        bundle.putBoolean(MBaseKeyNames.IS_NEED_SHARE, true);
        bundle.putParcelable(XWinPageEntity.KEY_SHARE_INFO, shareInfo);
        DeepLinkMHelper.startWebActivity(baseActivity, bundle);
    }

    public static void goToMovie(Context context) {
        DeepLinkMHelper.startWebActivity(context, "https://JdStatPrefs-movie.jd.com/va/index.html#!/");
    }

    public static void goToWebActivityForResultWithUrl(BaseActivity baseActivity, String text2, Commercial commercial, int index) {
        if (OKLog.D) {
            OKLog.d("TEST", " -->> url : " + text2);
        }
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        URLParamMap uRLParamMap = new URLParamMap();
        uRLParamMap.put("to", text2);
        Bundle bundle = new Bundle();
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle.putSerializable("urlParamMap", serializableContainer);
        bundle.putString("urlAction", "to");
        if (commercial != null) {
            Integer num = commercial.ynShare;
            bundle.putBoolean(MBaseKeyNames.IS_NEED_SHARE, (num == null ? 0 : num.intValue()) == 1);
            bundle.putString(MBaseKeyNames.SHARE_TITLE, commercial.title);
            bundle.putString("shareUrl", commercial.action);
        }
        DeepLinkMHelper.startWebActivityForResult(baseActivity, bundle, index);
    }

    public static void toBrowserInFrame(BaseActivity baseActivity, String text2, URLParamMap uRLParamMap) {
        toBrowserInFrameNew(baseActivity, text2, uRLParamMap, null);
    }

    public static void toBrowserInFrameNew(BaseActivity baseActivity, String text2, URLParamMap uRLParamMap, ShareInfo shareInfo) {
        if (baseActivity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle.putSerializable("urlParamMap", serializableContainer);
        bundle.putString("urlAction", text2);
        if (shareInfo != null) {
            bundle.putBoolean(MBaseKeyNames.IS_NEED_SHARE, true);
            bundle.putParcelable(XWinPageEntity.KEY_SHARE_INFO, shareInfo);
        }
        bundle.putBoolean("com.360buy:clearHistoryFlag", true);
        DeepLinkMHelper.startWebActivity(baseActivity, bundle);
    }

    public static void forwardWebActivity(IMyActivity iMyActivity, String text2) {
        forwardWebActivity(iMyActivity, text2, new URLParamMap(), false);
    }

    public static void goToMWithUrl(Activity activity, String text2, Commercial commercial) {
        if (OKLog.D) {
            OKLog.d("TEST", " -->> url : " + text2);
        }
        if (TextUtils.isEmpty(text2) || activity == null) {
            return;
        }
        URLParamMap uRLParamMap = new URLParamMap();
        uRLParamMap.put("to", text2);
        Bundle bundle = new Bundle();
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle.putSerializable("urlParamMap", serializableContainer);
        bundle.putString("urlAction", "to");
        if (commercial != null) {
            Integer num = commercial.ynShare;
            bundle.putBoolean(MBaseKeyNames.IS_NEED_SHARE, (num == null ? 0 : num.intValue()) == 1);
            bundle.putString(MBaseKeyNames.SHARE_TITLE, commercial.title);
            bundle.putString("shareUrl", commercial.action);
        }
        DeepLinkMHelper.startWebActivity(activity, bundle);
    }

    public static void forwardWebActivity(IMyActivity iMyActivity, String text2, URLParamMap uRLParamMap) {
        forwardWebActivity(iMyActivity, text2, uRLParamMap, (Commercial) null);
    }

    public static void goToMWithUrl(BaseActivity baseActivity, String text2) {
        goToMWithUrl(baseActivity, text2, (Commercial) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void forwardWebActivity(IMyActivity iMyActivity, String text2, URLParamMap uRLParamMap, Commercial commercial) {
        Bundle bundle = new Bundle();
        if (commercial != null) {
            Integer num = commercial.ynShare;
            bundle.putBoolean(MBaseKeyNames.IS_NEED_SHARE, (num == null ? 0 : num.intValue()) == 1);
            bundle.putParcelable(XWinPageEntity.KEY_SHARE_INFO, new ShareInfo(commercial.shareUrl, commercial.shareTitle, commercial.shareContent, commercial.shareAvatar, ""));
        }
        bundle.putString("urlAction", text2);
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle.putSerializable("urlParamMap", serializableContainer);
        DeepLinkMHelper.startWebActivity((Context) iMyActivity, bundle, 268435456);
    }

    public static void goToMWithUrl(BaseActivity baseActivity, String text2, Commercial commercial) {
        goToMWithUrl((Activity) baseActivity, text2, commercial);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void forwardWebActivity(IMyActivity iMyActivity, String text2, URLParamMap uRLParamMap, boolean flag) {
        Bundle bundle = new Bundle();
        if (flag) {
            bundle.putBoolean("com.360buy:clearHistoryFlag", true);
        }
        bundle.putInt("com.360buy:navigationDisplayFlag", -1);
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle.putSerializable("urlParamMap", serializableContainer);
        bundle.putString("urlAction", text2);
        DeepLinkMHelper.startWebActivity((Context) iMyActivity, bundle);
    }
}
