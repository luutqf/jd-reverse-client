package com.jingdong.common.login;

import com.jingdong.app.mall.init.JDTaskGroup;
import com.jingdong.common.unification.router.config.JDRouterConfig;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 登录 Router 注册任务（原混淆类 {@code com.jingdong.common.login.LoginRouterSetting}，17 行）。
 *
 * <p>实现 {@link Runnable}，由启动任务框架（{@code @JDTaskGroup("JDRouter")}）调度执行：
 * <pre>
 * JDRouterConfig.register("JDLoginRouter", "com.jingdong.common.login.JDLoginRouter");
 * </pre>
 *
 * <p>注册后外部可通过 JDRouter 调用登录能力（JDLoginRouter 的 hasLogin/getA2 等）。
 */
@JDTaskGroup("JDRouter")
public class LoginRouterSetting implements Runnable {

    @Override
    public void run() {
        if (OKLog.D) {
            OKLog.d("WJLogin.LoginRouterSetting", "run JDRouter 注册");
        }
        JDRouterConfig.register("JDLoginRouter",
                "com.jingdong.common.login.JDLoginRouter");
    }
}
