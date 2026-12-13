package com.jingdong.jdsdk.login;

import com.jingdong.common.frame.IMyActivity;
import com.jingdong.jdsdk.network.dependency.ILoginUserController;

/**
 * 登录用户临时接口（原混淆接口 {@code com.jingdong.jdsdk.login.ILoginUserTemp}，32 行，已废弃）。
 *
 * <p>jdsdk 网络层对登录能力的**最小依赖接口**（解耦 com.jingdong.common.login）：
 * <ul>
 *   <li>{@link #executeLoginRunnable} 4 个重载：登录后执行任务；</li>
 *   <li>{@link #getLoginUserName()}：登录用户名；</li>
 *   <li>{@link #hasLogin()}：是否登录；</li>
 *   <li>{@link #logoutOnCode3(ILoginUserController.ILoginStateChecker)}：登录失效处理；</li>
 *   <li>{@link #logoutOnlineInfo()}：退出登录。</li>
 * </ul>
 *
 * <p>实现类：{@code com.jingdong.common.login.LoginUserTemp}（委托 LoginUserHelper/LoginUserBase）。
 */
@Deprecated
public interface ILoginUserTemp {

    /** 登录后执行任务（原方法 executeLoginRunnable）。 */
    @Deprecated
    void executeLoginRunnable(IMyActivity activity, Runnable runnable);

    /** 登录后执行任务（带 requestCode）。 */
    @Deprecated
    void executeLoginRunnable(IMyActivity activity, Runnable runnable, int requestCode);

    /** 登录后执行任务（带来源）。 */
    @Deprecated
    void executeLoginRunnable(IMyActivity activity, Runnable runnable, String source);

    /** 登录后执行任务（带来源 + 是否强制）。 */
    @Deprecated
    void executeLoginRunnable(IMyActivity activity, Runnable runnable, String source,
                              boolean force);

    /** 登录用户名。 */
    @Deprecated
    String getLoginUserName();

    /** 是否登录。 */
    @Deprecated
    boolean hasLogin();

    /** 登录失效处理（code3）。 */
    @Deprecated
    void logoutOnCode3(ILoginUserController.ILoginStateChecker checker);

    /** 退出登录。 */
    @Deprecated
    void logoutOnlineInfo();
}
