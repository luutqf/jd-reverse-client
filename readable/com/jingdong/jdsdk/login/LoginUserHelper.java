package com.jingdong.jdsdk.login;

import com.jingdong.common.login.LoginUserTemp;

/**
 * 登录用户助手（原混淆类 {@code com.jingdong.jdsdk.login.LoginUserHelper}，34 行，已废弃）。
 *
 * <p>jdsdk 侧单例，持有 {@link ILoginUserTemp} 实现（默认 {@link LoginUserTemp}）：
 * <ul>
 *   <li>{@link #getInstance()}：单例；</li>
 *   <li>{@link #getLoginUser()}：取登录依赖接口；</li>
 *   <li>{@link #setLoginUser(ILoginUserTemp)}：注入实现（**空实现**，注入无效）。</li>
 * </ul>
 *
 * <p>用于 jdsdk 内部访问登录态（hasLogin/executeLoginRunnable 等）。
 */
@Deprecated
public class LoginUserHelper {

    private static LoginUserHelper loginUserHelper;

    /** 登录依赖实现（默认 LoginUserTemp）。 */
    private ILoginUserTemp loginUser = new LoginUserTemp();

    private LoginUserHelper() {
    }

    /** 单例（原方法 getInstance）。 */
    @Deprecated
    public static synchronized LoginUserHelper getInstance() {
        if (loginUserHelper == null) {
            loginUserHelper = new LoginUserHelper();
        }
        return loginUserHelper;
    }

    /** 取登录依赖（原方法 getLoginUser）。 */
    @Deprecated
    public ILoginUserTemp getLoginUser() {
        return this.loginUser;
    }

    /** 注入登录依赖（原方法 setLoginUser，空实现）。 */
    @Deprecated
    public void setLoginUser(ILoginUserTemp loginUser) {
    }
}
