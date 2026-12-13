package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.unification.image.editor.ImageParam;
import com.jingdong.common.unification.router.builderimpl.Unification2UGCAlbum;
import com.jingdong.common.unification.video.VideoConstant;
import com.jingdong.common.unification.video.VideoParam;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.manto.sdk.api.IRequestPayment;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkVideoAndImageHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>openUnification</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>openUnificationForResult</code></td><td>4</td></tr>
 * <tr><td>3</td><td>private</td><td><code>sendRecordMtaSysData</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startImageEditorActivity</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startImageEditorActivityForResult</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startVideoEditorActivity</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startVideoEditorActivityForResult</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startVideoRecorderActivity</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startVideoRecorderActivityForResult</code></td><td>3</td></tr>
 * <tr><td>10</td><td>private</td><td><code>sendRecordMtaSysData</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkVideoAndImageHelper {
    private static final String TAG = "DeepLinkVideoAndImageHelper";

    @Deprecated
    public static void openUnification(Context context, VideoParam videoParam, String text) {
        sendRecordMtaSysData(context, videoParam, text);
        DeepLinkUri.Builder builderHost = new DeepLinkUri.Builder().scheme("jingdong").host("album_activity");
        Bundle bundle = new Bundle();
        bundle.putSerializable(VideoConstant.VIDEO_PARAM, videoParam);
        bundle.putString("tag", text);
        DeepLinkDispatch.startActivityDirect(context, builderHost.toString(), bundle);
    }

    public static void openUnificationForResult(Activity activity, VideoParam videoParam, int index, String text) {
        sendRecordMtaSysData(activity, videoParam, text);
        DeepLinkUri.Builder builderHost = new DeepLinkUri.Builder().scheme("jingdong").host("album_activity");
        Bundle bundle = new Bundle();
        bundle.putSerializable(VideoConstant.VIDEO_PARAM, videoParam);
        bundle.putString("tag", text);
        DeepLinkDispatch.startActivityForResult(activity, builderHost.toString(), bundle, index);
    }

    private static void sendRecordMtaSysData(Context context, VideoParam videoParam, String text) {
        sendRecordMtaSysData(context, videoParam.recordCurrentState == 0 ? "takeVideo" : "takePhoto", text, videoParam);
    }

    @Deprecated
    public static void startImageEditorActivity(Context context, ImageParam imageParam) {
    }

    @Deprecated
    public static void startImageEditorActivityForResult(Activity activity, ImageParam imageParam, int index) {
    }

    @Deprecated
    public static void startVideoEditorActivity(Context context, VideoParam videoParam) {
    }

    @Deprecated
    public static void startVideoEditorActivityForResult(Activity activity, VideoParam videoParam, int index) {
    }

    public static void startVideoRecorderActivity(Context context, VideoParam videoParam) {
        if (videoParam == null || Unification2UGCAlbum.openUGC(context, videoParam)) {
            return;
        }
        openUnification(context, videoParam, "1");
    }

    public static void startVideoRecorderActivityForResult(Activity activity, VideoParam videoParam, int index) {
        if (videoParam == null) {
            return;
        }
        OKLog.d(TAG, "startVideoRecorderActivityForResult");
        if (Unification2UGCAlbum.openUGC(activity, videoParam, index)) {
            return;
        }
        openUnificationForResult(activity, videoParam, index, "2");
    }

    private static void sendRecordMtaSysData(Context context, String text, String text2, VideoParam videoParam) {
        try {
            JDJSONObject jDJSONObject = new JDJSONObject();
            jDJSONObject.put("page_name", (Object) text);
            jDJSONObject.put("url", (Object) context.getClass().getName());
            jDJSONObject.put("from_page", (Object) context.getClass().getName());
            jDJSONObject.put("moduleName", (Object) context.getClass().getName());
            jDJSONObject.put("businessId", (Object) "");
            if (videoParam != null) {
                jDJSONObject.put("ext", (Object) videoParam);
            } else {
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
            if (videoParam != null) {
                map.put(IRequestPayment.V_EXTRA, JDJSON.toJSON(videoParam).toString());
            }
            JDReportInterface.reportCustomData(context, bizMonitorParam, map);
        } catch (Exception unused) {
        }
    }
}
