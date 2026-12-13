package com.jingdong.common.login;

import com.jingdong.cleanmvp.common.BaseEvent;

/**
 * 登录事件（EventBus）（原混淆类 {@code com.jingdong.common.login.LoginEvent}，22 行）。
 *
 * <p>事件类型常量：
 * <table border="1">
 *   <tr><th>常量</th><th>值</th><th>含义</th></tr>
 *   <tr><td>TYPE_LOGIN</td><td>type_login</td><td>登录成功（含 bundle：type/时间戳/refreshMode/previousPin）</td></tr>
 *   <tr><td>TYPE_LOGOUT</td><td>type_logout</td><td>已退出</td></tr>
 *   <tr><td>TYPE_READY_LOGOUT</td><td>type_ready_logout</td><td>准备退出（清购物车前）</td></tr>
 *   <tr><td>TYPE_READY_SWITCH_LOGIN</td><td>type_ready_switch_login</td><td>准备切换账号</td></tr>
 *   <tr><td>TYPE_LOGIN_CANCEL</td><td>type_login_cancel</td><td>登录取消</td></tr>
 *   <tr><td>TYPE_INITCOOKIE</td><td>type_initcCookie</td><td>Web cookie 初始化完成</td></tr>
 *   <tr><td>TYPE_DIALOGLOGIN_CLOSE</td><td>type_dialoglogin_close</td><td>弹窗登录关闭</td></tr>
 *   <tr><td>TYPE_SELECTED_COUNTRY</td><td>type_selected_country</td><td>选择国家/区号</td></tr>
 *   <tr><td>SDK_HAS_LOGIN</td><td>sdk_has_login</td><td>SDK 已登录</td></tr>
 *   <tr><td>REGIST_CLOSE / BUSREGIST_CLOSE</td><td>type_regist_close / type_busregist_close</td><td>注册页关闭</td></tr>
 * </table>
 */
public class LoginEvent extends BaseEvent {

    /** 注册页关闭。 */
    public static final String REGIST_CLOSE = "type_regist_close";

    /** 业务注册页关闭。 */
    public static final String BUSREGIST_CLOSE = "type_busregist_close";

    /** SDK 已登录。 */
    public static final String SDK_HAS_LOGIN = "sdk_has_login";

    /** 弹窗登录关闭。 */
    public static final String TYPE_DIALOGLOGIN_CLOSE = "type_dialoglogin_close";

    /** Web cookie 初始化完成。 */
    public static final String TYPE_INITCOOKIE = "type_initcCookie";

    /** 登录成功。 */
    public static final String TYPE_LOGIN = "type_login";

    /** 登录取消。 */
    public static final String TYPE_LOGIN_CANCEL = "type_login_cancel";

    /** 已退出。 */
    public static final String TYPE_LOGOUT = "type_logout";

    /** 准备退出。 */
    public static final String TYPE_READY_LOGOUT = "type_ready_logout";

    /** 准备切换账号。 */
    public static final String TYPE_READY_SWITCH_LOGIN = "type_ready_switch_login";

    /** 选择国家/区号。 */
    public static final String TYPE_SELECTED_COUNTRY = "type_selected_country";

    public LoginEvent(String type) {
        super(type);
    }
}
