package com.jingdong.jdsdk;

import android.app.Activity;
import android.content.Context;

/**
 * 逆向注释：`com/jingdong/jdsdk/IPlatformEnv.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IPlatformEnv {
    float getAutoScaleFontSize(Activity activity, float floatValue11);

    float getElderFontSize(float floatValue11);

    float getLargeFontSize(Context context, float floatValue11);

    boolean isElderModel();

    boolean isLargeFontMode();

    boolean useLargeScreenCompat();
}
