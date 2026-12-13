package com.jingdong.common.login;

import android.app.Activity;
import android.os.Bundle;

/**
 * 逆向注释：`com/jingdong/common/login/IDialogLogin.java`
 *
 * <p>模块：登录链路。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IDialogLogin {
    boolean showDialog(Activity activity, Bundle bundle);

    boolean showDialog(Activity activity, Bundle bundle, ILogin iLogin, String text);
}
