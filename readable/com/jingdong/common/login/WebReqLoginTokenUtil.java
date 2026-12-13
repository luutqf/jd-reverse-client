package com.jingdong.common.login;

import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.web.util.ConfigUtil;
import com.jingdong.sdk.oklog.OKLog;

/**
 * Web 登录 Token 相关配置开关（原混淆类
 * {@code com.jingdong.common.login.WebReqLoginTokenUtil}，69 行）。
 *
 * <p>全部读取 JDMobileConfig 的 `JDLogin` 命名空间：
 * <table border="1">
 *   <tr><th>配置名</th><th>key</th><th>默认</th><th>含义</th></tr>
 *   <tr><td>initClearWebCookie</td><td>enable</td><td>0</td><td>初始化时清 Web cookie</td></tr>
 *   <tr><td>initCookie-newSwitch</td><td>initCookieAfterX5New</td><td>100</td><td>X5 内核就绪后再 initCookie</td></tr>
 *   <tr><td>sendEventAfterInitCookie-switch</td><td>sendEventAfterInitCookie</td><td>1</td><td>initCookie 后发 EventBus</td></tr>
 *   <tr><td>wb-token</td><td>switchType</td><td>100</td><td>请求 wb-token 开关（==1 且已登录）</td></tr>
 *   <tr><td>ptLoginStartup</td><td>ptLoginStartupSwitch</td><td>""</td><td>启动时 ptLogin（startup 命名空间）</td></tr>
 * </table>
 */
public class WebReqLoginTokenUtil {

    /** wb-token 配置名。 */
    private static final String H5_REQLOGINTOKEN_KEY = "wb-token";

    /** 配置空间。 */
    private static final String H5_REQLOGINTOKEN_SCAPE = "JDLogin";

    /** 开关类型 key。 */
    private static final String H5_REQLOGINTOKEN_SWITCH_KEY = "switchType";

    private static final String TAG = "BasicConfig.WJWebLogin.WebReqLoginTokenUtil";

    /** 启动 ptLogin 开关缓存。 */
    public static boolean ptLoginStartupSwitch = "1".equals(
            JDMobileConfig.getInstance().getConfig(ConfigUtil.STARTUP_SPACE_NAME,
                    "ptLoginStartup", "ptLoginStartupSwitch", ""));

    /** 初始化时清 Web cookie（原方法 initClearWebCookie）。 */
    public static boolean initClearWebCookie() {
        String config = JDMobileConfig.getInstance()
                .getConfig(H5_REQLOGINTOKEN_SCAPE, "initClearWebCookie", "enable", "0");
        if (OKLog.D) {
            OKLog.d(TAG, "initClearWebCookie = " + config);
        }
        return "1".equals(config);
    }

    /** X5 内核就绪后再 initCookie（原方法 isOpenInitCookieAfterX5New）。 */
    public static boolean isOpenInitCookieAfterX5New() {
        String config = JDMobileConfig.getInstance()
                .getConfig(H5_REQLOGINTOKEN_SCAPE, "initCookie-newSwitch",
                        "initCookieAfterX5New", "100");
        if (OKLog.D) {
            OKLog.d(TAG, "initCookieAfterX5New = " + config);
        }
        return !"0".equals(config) && "1".equals(config);
    }

    /** 启动时 ptLogin（原方法 ptLoginStartupSwitch）。 */
    public static boolean ptLoginStartupSwitch() {
        String config = JDMobileConfig.getInstance()
                .getConfig(ConfigUtil.STARTUP_SPACE_NAME, "ptLoginStartup",
                        "ptLoginStartupSwitch", "");
        if (OKLog.D) {
            OKLog.d(TAG, "ptLoginStartupSwitchStr = " + config);
        }
        ptLoginStartupSwitch = !"0".equals(config) && "1".equals(config);
        if (OKLog.D) {
            OKLog.d(TAG, "ptLoginStartupSwitch = " + ptLoginStartupSwitch);
        }
        return ptLoginStartupSwitch;
    }

    /** 是否请求 Web 登录 token（原方法 reqLoginTokenConfig）。 */
    public static boolean reqLoginTokenConfig() {
        String config = JDMobileConfig.getInstance()
                .getConfig(H5_REQLOGINTOKEN_SCAPE, H5_REQLOGINTOKEN_KEY,
                        H5_REQLOGINTOKEN_SWITCH_KEY, "100");
        if (OKLog.D) {
            OKLog.d(TAG, "reqLoginTokenConfig webSwitchType= " + config);
        }
        if ("1".equals(config)) {
            return LoginUserBase.hasLogin();
        }
        return false;
    }

    /** initCookie 后是否发事件（原方法 sendEventAfterInitCookie）。 */
    public static boolean sendEventAfterInitCookie() {
        String config = JDMobileConfig.getInstance()
                .getConfig(H5_REQLOGINTOKEN_SCAPE, "sendEventAfterInitCookie-switch",
                        "sendEventAfterInitCookie", "1");
        if (OKLog.D) {
            OKLog.d(TAG, "sendEventAfterInitCookie = " + config);
        }
        if ("0".equals(config)) {
            return false;
        }
        return true;
    }
}
