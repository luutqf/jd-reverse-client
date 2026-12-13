package com.jingdong.common.login;

import com.jingdong.common.messagecenter.MessageCommonUtils;
import com.jingdong.common.utils.AddressUtil;
import com.jingdong.common.utils.MessageCodeModifyControl;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.common.web.WebLoginHelper;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 准备切换账号处理（原混淆类 {@code com.jingdong.common.login.ReadySwitchLoginUtil}，38 行）。
 *
 * <p>{@link #dealBusOnReadySwitchLogin()} 在收到「准备切换账号」事件时执行清理：
 * <ol>
 *   <li>清除 Web cookie（type=1）；</li>
 *   <li>清 WebView cookie（type=1）；</li>
 *   <li>`WebLoginHelper.onUserLoginChange(false, 2)`；</li>
 *   <li>刷新地址（AddressUtil.updateAddressByAll）；</li>
 *   <li>解绑消息推送（受 1560-sign-broadcast 配置控制）；</li>
 *   <li>当前 PIN 登录计数 -1。</li>
 * </ol>
 */
public class ReadySwitchLoginUtil {

    public static final String TAG = "WJLogin.ReadySwitchLoginUtil";

    /** 切换账号前清理（原方法 dealBusOnReadySwitchLogin）。 */
    public void dealBusOnReadySwitchLogin() {
        if (OKLog.D) {
            OKLog.d(TAG, "dealBusOnReadySwitchLogin");
        }
        try {
            UserUtil.getWJLoginHelper().getLoginConfig();
            WebReqCookieUtil.clearWebCookie(1);
            UserUtil.clearWebViewCookie(1);
            WebLoginHelper.onUserLoginChange(false, 2);
            AddressUtil.updateAddressByAll(AddressUtil.getAddressGlobal());
            if (!MessageCodeModifyControl.isAllow_DefaultNotAllow("1560-sign-broadcast")) {
                MessageCommonUtils.unBind();
            }
            int count = SafetyManager.getIntValue(UserUtil.getWJLoginHelper().getPin());
            if (count >= 1) {
                SafetyManager.putInt(UserUtil.getWJLoginHelper().getPin(), count - 1);
            }
            if (OKLog.D) {
                OKLog.d(TAG, "dealBusOnReadySwitchLogin countLogin before switch currentPin="
                        + UserUtil.getWJLoginHelper().getPin()
                        + "  login count-1=" + (count - 1));
            }
        } catch (Exception error) {
            error.printStackTrace();
        }
    }
}
