package com.jingdong.jdsdk.network.dependency;

import android.app.Activity;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/IGuardVerifyPlugin.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IGuardVerifyPlugin {
    String getLmtValue();

    String getVerifyToken();

    boolean isVerifyWindowShowing();

    void onActivityDestroyed(Activity activity);

    boolean onLineSwitchOpen();

    void onLogout();

    void onTriggerVerifyCheck(String text, String text2, String text3);
}
