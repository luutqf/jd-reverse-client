package com.jingdong.jdsdk.network.dependency;



/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/ILoginUserController.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface ILoginUserController {

    public interface ILoginStateChecker {
        void onFailure();

        void onSuccess();
    }

    String getCookie();

    String getLoginType();

    void loginCheck(String text);

    void logoutOnlineInfo(String text, ILoginStateChecker iLoginStateChecker);

    void reportCode3(String text);
}
