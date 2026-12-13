package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.common.entity.ShareInfo;
import com.jingdong.common.videoplayer.VideoPlayerConstants;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/VideoPlayerDeepLinkHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_VIDEOPLAYER`。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startVideoPlayer</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startVideoPlayerForLive</code></td><td>6</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startVideoPlayer</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startVideoPlayerForLive</code></td><td>7</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startVideoPlayer</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startVideoPlayer</code></td><td>5</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startVideoPlayer</code></td><td>6</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startVideoPlayer</code></td><td>7</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startVideoPlayer</code></td><td>7</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class VideoPlayerDeepLinkHelper {
    public static final String HOST_VIDEOPLAYER = "video_player_activity";

    public static void startVideoPlayer(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_VIDEOPLAYER).toString(), bundle);
    }

    public static void startVideoPlayerForLive(Context context, String text, String text2, String text3, int index, String text4) {
        Bundle bundle = new Bundle();
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_PLAY_TYPE, 1);
        bundle.putString("sku", text);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_COVER_IMG_URL, text2);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_VIDEO_URL, text3);
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_JUMP_FROM, index);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_RES_ID, text4);
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_VIDEOPLAYER).toString(), bundle);
    }

    public static void startVideoPlayer(Context context, String text, String text2) {
        startVideoPlayer(context, text, text2, null, 0);
    }

    public static void startVideoPlayerForLive(Context context, String text, String text2, String text3, int index, String text4, String text5) {
        Bundle bundle = new Bundle();
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_PLAY_TYPE, 1);
        bundle.putString("sku", text);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_COVER_IMG_URL, text2);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_VIDEO_URL, text3);
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_JUMP_FROM, index);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_RES_ID, text4);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_VIDEO_ID, text5);
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_VIDEOPLAYER).toString(), bundle);
    }

    public static void startVideoPlayer(Context context, String text, String text2, String text3) {
        startVideoPlayer(context, text, text2, text3, 0);
    }

    public static void startVideoPlayer(Context context, String text, String text2, String text3, int index) {
        Bundle bundle = new Bundle();
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_PLAY_TYPE, 2);
        bundle.putString("sku", text);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_COVER_IMG_URL, text2);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_VIDEO_URL, text3);
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_SEEK_TO_POINT, index);
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_VIDEOPLAYER).toString(), bundle);
    }

    public static void startVideoPlayer(Context context, String text, String text2, String text3, int index, int index12) {
        Bundle bundle = new Bundle();
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_PLAY_TYPE, 2);
        bundle.putString("sku", text);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_COVER_IMG_URL, text2);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_VIDEO_URL, text3);
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_SEEK_TO_POINT, index);
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_JUMP_FROM, index12);
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_VIDEOPLAYER).toString(), bundle);
    }

    public static void startVideoPlayer(Context context, String text, String text2, String text3, int index, int index12, String text4) {
        Bundle bundle = new Bundle();
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_PLAY_TYPE, 2);
        bundle.putString("sku", text);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_COVER_IMG_URL, text2);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_VIDEO_URL, text3);
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_SEEK_TO_POINT, index);
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_JUMP_FROM, index12);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_VIDEO_ID, text4);
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_VIDEOPLAYER).toString(), bundle);
    }

    public static void startVideoPlayer(Context context, String text, String text2, String text3, boolean flag, ShareInfo shareInfo, String text4) {
        Bundle bundle = new Bundle();
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_PLAY_TYPE, 2);
        bundle.putString("sku", text);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_COVER_IMG_URL, text2);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_VIDEO_URL, text3);
        bundle.putInt(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_SEEK_TO_POINT, 0);
        bundle.putParcelable(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_SHARE_INFO, shareInfo);
        bundle.putBoolean(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_SHARE_ENABLE, flag);
        bundle.putString(VideoPlayerConstants.ACTIVITY_INTENT_PARAMS_EVENT_PARAMS, text4);
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_VIDEOPLAYER).toString(), bundle);
    }
}
