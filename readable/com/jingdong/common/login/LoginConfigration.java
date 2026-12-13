package com.jingdong.common.login;

import android.text.TextUtils;
import com.jingdong.common.AppProperties;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 登录编译期配置（AndroidManifest meta-data）（原混淆类
 * {@code com.jingdong.common.login.LoginConfigration}，32 行）。
 *
 * <p>两个开关：
 * <ul>
 *   <li>{@link #forceLogin()}：`LOGIN_FORCELOGIN` meta-data == "true" → 登录失效时强制跳登录页；
 *       被 LoginUserBase.logoutOnCode3 使用。</li>
 *   <li>{@link #launchCommonLogin()}：`LOGIN_COMMONLOGIN` meta-data == "true" → 启动通用登录流程。</li>
 * </ul>
 *
 * <p>注意：这里是 **编译期** meta-data（AppProperties），不是 JDMobileConfig 动态开关。
 */
public class LoginConfigration {

    private static final String TAG = "WJLogin.LoginConfigration";

    /** 登录失效是否需要强制跳登录（原方法 forceLogin）。 */
    public static boolean forceLogin() {
        try {
            String metaConfig = AppProperties.getMetaConfig(
                    AppProperties.KEY_LOGIN_FORCELOGIN);
            if (OKLog.D) {
                OKLog.d(TAG, "forceLogin=" + metaConfig);
            }
            return !TextUtils.isEmpty(metaConfig) && "true".equals(metaConfig);
        } catch (Exception unused) {
            return false;
        }
    }

    /** 是否启动通用登录流程（原方法 launchCommonLogin）。 */
    public static boolean launchCommonLogin() {
        try {
            String metaConfig = AppProperties.getMetaConfig(
                    AppProperties.KEY_LOGIN_COMMONLOGIN);
            if (OKLog.D) {
                OKLog.d(TAG, "launchCommonLogin=" + metaConfig);
            }
            return !TextUtils.isEmpty(metaConfig) && "true".equals(metaConfig);
        } catch (Exception unused) {
            return false;
        }
    }
}
