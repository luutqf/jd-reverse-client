package com.jingdong.common.login;

import com.jingdong.common.frame.IMyActivity;
import com.jingdong.jdsdk.login.ILoginUserTemp;
import com.jingdong.jdsdk.network.dependency.ILoginUserController;

/**
 * 登录用户临时适配器（原混淆类 {@code com.jingdong.common.login.LoginUserTemp}，49 行，已废弃）。
 *
 * <p>把 {@link ILoginUserTemp}（jdsdk 依赖接口）委托到 {@link LoginUserHelper} / {@link LoginUserBase}：
 *
 * <table border="1">
 *   <tr><th>接口方法</th><th>委托</th></tr>
 *   <tr><td>executeLoginRunnable(activity, runnable)</td><td>LoginUserHelper.getInstance().executeLoginRunnable</td></tr>
 *   <tr><td>executeLoginRunnable(activity, runnable, type)</td><td>同上（int）</td></tr>
 *   <tr><td>executeLoginRunnable(activity, runnable, source)</td><td>同上（String）</td></tr>
 *   <tr><td>executeLoginRunnable(activity, runnable, source, force)</td><td>同上（String,boolean）</td></tr>
 *   <tr><td>getLoginUserName()</td><td>LoginUserBase.getLoginUserName()</td></tr>
 *   <tr><td>hasLogin()</td><td>LoginUserBase.hasLogin()</td></tr>
 *   <tr><td>logoutOnCode3(checker)</td><td>LoginUserBase.logoutOnCode3</td></tr>
 *   <tr><td>logoutOnlineInfo()</td><td>LoginUserBase.logoutOnlineInfo</td></tr>
 * </table>
 *
 * <p>用途：jdsdk 网络层解耦依赖（网络层只依赖 ILoginUserTemp）。
 */
@Deprecated
public class LoginUserTemp implements ILoginUserTemp {

    @Override
    public void executeLoginRunnable(IMyActivity activity, Runnable runnable) {
        LoginUserHelper.getInstance().executeLoginRunnable(activity, runnable);
    }

    @Override
    public String getLoginUserName() {
        return LoginUserBase.getLoginUserName();
    }

    @Override
    public boolean hasLogin() {
        return LoginUserBase.hasLogin();
    }

    @Override
    public void logoutOnCode3(ILoginUserController.ILoginStateChecker checker) {
        LoginUserBase.logoutOnCode3(checker);
    }

    @Override
    public void logoutOnlineInfo() {
        LoginUserBase.logoutOnlineInfo();
    }

    @Override
    public void executeLoginRunnable(IMyActivity activity, Runnable runnable, int type) {
        LoginUserHelper.getInstance().executeLoginRunnable(activity, runnable, type);
    }

    @Override
    public void executeLoginRunnable(IMyActivity activity, Runnable runnable, String source) {
        LoginUserHelper.getInstance().executeLoginRunnable(activity, runnable, source);
    }

    @Override
    public void executeLoginRunnable(IMyActivity activity, Runnable runnable, String source,
                                     boolean force) {
        LoginUserHelper.getInstance().executeLoginRunnable(activity, runnable, source, force);
    }
}
