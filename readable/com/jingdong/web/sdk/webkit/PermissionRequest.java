package com.jingdong.web.sdk.webkit;

import android.net.Uri;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/PermissionRequest.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`RESOURCE_AUDIO_CAPTURE`、`RESOURCE_MIDI_SYSEX`、`RESOURCE_PROTECTED_MEDIA_ID`、`RESOURCE_VIDEO_CAPTURE`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface PermissionRequest {
    public static final String RESOURCE_AUDIO_CAPTURE = "android.webkit.resource.AUDIO_CAPTURE";
    public static final String RESOURCE_MIDI_SYSEX = "android.webkit.resource.MIDI_SYSEX";
    public static final String RESOURCE_PROTECTED_MEDIA_ID = "android.webkit.resource.PROTECTED_MEDIA_ID";
    public static final String RESOURCE_VIDEO_CAPTURE = "android.webkit.resource.VIDEO_CAPTURE";

    void deny();

    Uri getOrigin();

    String[] getResources();

    void grant(String[] strArr);
}
