package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.XView2.common.XView2Constants;
import com.jingdong.common.unification.album.AlbumConstant;
import com.jingdong.common.unification.album.AlbumParam;
import com.jingdong.common.unification.album.LocalMedia;
import com.jingdong.common.unification.filter.utils.AlbumUtils;
import com.jingdong.common.unification.router.builderimpl.Unification2UGCAlbum;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.manto.sdk.api.IRequestPayment;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.taro.api.module.api.TaroMediaModule;
import java.util.ArrayList;
import java.util.HashMap;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkAlbumHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>openUnification</code></td><td>4</td></tr>
 * <tr><td>2</td><td>private</td><td><code>senMtaSysData</code></td><td>4</td></tr>
 * <tr><td>3</td><td>private</td><td><code>sendPreviewMtaSysData</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startAlbumActivityForResult</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startPreviewActivityByLocalMedia</code></td><td>5</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startPreviewActivityByPath</code></td><td>5</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startPreviewActivityByLocalMedia</code></td><td>6</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkAlbumHelper {
    @Deprecated
    public static void openUnification(Activity activity, AlbumParam albumParam, int index, String text) {
        senMtaSysData(activity, TaroMediaModule.SOURCE_TYPE.ALBUM, text, albumParam);
        DeepLinkUri.Builder builderHost = new DeepLinkUri.Builder().scheme("jingdong").host("album_activity");
        Bundle bundle = new Bundle();
        bundle.putParcelable(AlbumConstant.ALBUM_PARAM, albumParam);
        bundle.putString("tag", text);
        DeepLinkDispatch.startActivityForResult(activity, builderHost.toString(), bundle, index);
    }

    private static void senMtaSysData(Context context, String text, String text2, AlbumParam albumParam) {
        try {
            JDJSONObject jDJSONObject = new JDJSONObject();
            jDJSONObject.put("page_name", (Object) text);
            jDJSONObject.put("url", (Object) context.getClass().getName());
            jDJSONObject.put("from_page", (Object) context.getClass().getName());
            jDJSONObject.put("moduleName", (Object) context.getClass().getName());
            if (albumParam != null) {
                jDJSONObject.put("businessId", (Object) albumParam.source);
                jDJSONObject.put("ext", (Object) albumParam);
            } else {
                jDJSONObject.put("businessId", (Object) "");
                jDJSONObject.put("ext", (Object) "");
            }
            jDJSONObject.put("attachTag", (Object) text2);
            JDMtaUtils.sendSysData(context, "ugc_old_media_maker_usage", "", "old_media_maker", context.getClass().getName(), "", jDJSONObject.toJSONString(), "", "", "", null, null);
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "244";
            bizMonitorParam.page = text;
            HashMap map = new HashMap();
            map.put("fromPageClass", context.getClass().getName());
            map.put("tag", text2);
            if (albumParam != null) {
                map.put("businessId", albumParam.source);
                map.put(IRequestPayment.V_EXTRA, JDJSON.toJSON(albumParam).toString());
            }
            JDReportInterface.reportCustomData(context, bizMonitorParam, map);
        } catch (Exception unused) {
        }
    }

    private static void sendPreviewMtaSysData(Context context, String text, AlbumParam albumParam) {
        senMtaSysData(context, XView2Constants.PREVIEW, text, albumParam);
    }

    @Deprecated
    public static void startAlbumActivityForResult(Activity activity, AlbumParam albumParam, int index) {
        if (Unification2UGCAlbum.openUGC(activity, albumParam, index)) {
            return;
        }
        openUnification(activity, albumParam, index, "openUGCFail");
    }

    @Deprecated
    public static void startPreviewActivityByLocalMedia(Activity activity, ArrayList<LocalMedia> arrayList, int index, boolean flag, int index12) {
        sendPreviewMtaSysData(activity, "1", null);
        try {
            Bundle imageActivityBundleFromMedia = AlbumUtils.getImageActivityBundleFromMedia(arrayList, index);
            if (imageActivityBundleFromMedia != null) {
                DeepLinkCommonHelper.startActivityForResult(activity, DeepLinkCommonHelper.HOST_IMAGE_ACTIVITY, imageActivityBundleFromMedia, index12);
            }
        } catch (Exception error11) {
            sendPreviewMtaSysData(activity, "4 " + error11.getMessage(), null);
        }
    }

    @Deprecated
    public static void startPreviewActivityByPath(Activity activity, ArrayList<String> arrayList, int index, boolean flag, int index12) {
        sendPreviewMtaSysData(activity, "3", null);
        try {
            Bundle imageActivityBundle = AlbumUtils.getImageActivityBundle(arrayList, index);
            if (imageActivityBundle != null) {
                DeepLinkCommonHelper.startActivityForResult(activity, DeepLinkCommonHelper.HOST_IMAGE_ACTIVITY, imageActivityBundle, index12);
            }
        } catch (Exception error11) {
            sendPreviewMtaSysData(activity, "4 " + error11.getMessage(), null);
        }
    }

    @Deprecated
    public static void startPreviewActivityByLocalMedia(Activity activity, ArrayList<LocalMedia> arrayList, int index, boolean flag, AlbumParam albumParam, int index12) {
        sendPreviewMtaSysData(activity, "2", albumParam);
        try {
            Bundle imageActivityBundleFromMedia = AlbumUtils.getImageActivityBundleFromMedia(arrayList, index);
            if (imageActivityBundleFromMedia != null) {
                DeepLinkCommonHelper.startActivityForResult(activity, DeepLinkCommonHelper.HOST_IMAGE_ACTIVITY, imageActivityBundleFromMedia, index12);
            }
        } catch (Exception error11) {
            sendPreviewMtaSysData(activity, "4 " + error11.getMessage(), null);
        }
    }
}
