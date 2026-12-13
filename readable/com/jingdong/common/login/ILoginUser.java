package com.jingdong.common.login;

import com.jingdong.common.frame.IMyActivity;

/**
 * 逆向注释：`com/jingdong/common/login/ILoginUser.java`
 *
 * <p>模块：登录链路。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface ILoginUser {
    void executeLoginRunnable(IMyActivity iMyActivity, Runnable runnable, String text, boolean flag, int index);

    void homeAutoLogin(IMyActivity iMyActivity, LoginUserBase.LoginListener loginListener, String text);

    boolean isWidgetStart(String text);

    void startLoginActivity(IMyActivity iMyActivity, String text, boolean flag, int index);
}
