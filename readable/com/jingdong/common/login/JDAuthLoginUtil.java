package com.jingdong.common.login;

import android.content.Intent;
import android.text.TextUtils;
import com.jingdong.common.AppProperties;
import com.jingdong.common.jump.OpenAppJumpController;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.sdk.oklog.OKLog;

/**
 * JDAuth 登录工具（原混淆类 {@code com.jingdong.common.login.JDAuthLoginUtil}，55 行）。
 *
 * <p>用于**第三方（外部 App）通过 deeplink 传 token 登录京东**：
 * <ul>
 *   <li>广播 action：`com.jd.jdloginreceiver`，extra `thirdToken`；</li>
 *   <li>deeplink：`<scheme>://tokenLogin?action=thirdPartyLogin&openAppJumpId=<ts>`；</li>
 *   <li>scheme 从编译期 meta-data `AppProperties.KEY_LOGIN_SCHEME` 读取。</li>
 * </ul>
 *
 * <p>{@link #sendJDAuthLoginAction(OpenAppJumpController.Command)} 从跳转命令取
 * `token`/`action`，action == "thirdPartyLogin" 时发送带权限的广播。
 */
public class JDAuthLoginUtil {

    /** 登录完成广播 action。 */
    public static final String BROADCAST_FROM_JINGDONGLOGIN = "com.jd.jdloginreceiver";

    /** 第三方登录 action。 */
    public static final String HOST_ACTION = "thirdPartyLogin";

    /** token 登录 host。 */
    public static final String HOST_VIRTUAL = "tokenLogin";

    /** 登录返回 URL。 */
    public static final String RETURN_URL = getScheme()
            + "://tokenLogin?action=thirdPartyLogin&openAppJumpId="
            + System.currentTimeMillis();

    private static final String TAG = "WJLogin.JDAuthLoginUtil";

    /** 登录 scheme（meta-data）（原方法 getScheme）。 */
    public static String getScheme() {
        return AppProperties.getMetaConfig(AppProperties.KEY_LOGIN_SCHEME);
    }

    /** 处理第三方登录跳转命令（原方法 sendJDAuthLoginAction）。 */
    public static boolean sendJDAuthLoginAction(OpenAppJumpController.Command command) {
        String token;
        String action;
        if (OKLog.D) {
            OKLog.d(TAG, "sendJDAuthLoginAction ");
        }
        if (command == null || command.getOutBundle() == null) {
            token = null;
            action = null;
        } else {
            token = command.getOutBundle().getString("token");
            action = command.getOutBundle().getString("action");
        }
        if (OKLog.D) {
            OKLog.d(TAG, "sendJDAuthLoginAction token=" + token + " action=" + action);
        }
        if (TextUtils.isEmpty(action) || !action.equalsIgnoreCase(HOST_ACTION)) {
            return false;
        }
        if (TextUtils.isEmpty(token)) {
            return true;
        }
        Intent intent = new Intent(BROADCAST_FROM_JINGDONGLOGIN);
        intent.putExtra("thirdToken", token);
        intent.setPackage(JdSdk.getInstance().getApplicationContext().getPackageName());
        JdSdk.getInstance().getApplicationContext().sendBroadcast(
                intent, Configuration.getSelfBroadcastPermission());
        if (OKLog.D) {
            OKLog.d(TAG, "sendJDAuthLoginAction has sendBroadcast ");
        }
        return true;
    }
}
