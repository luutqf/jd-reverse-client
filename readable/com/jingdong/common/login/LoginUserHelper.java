package com.jingdong.common.login;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.jingdong.common.ActivityManagerUtil;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.BaseApplication;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.deeplinkhelper.DeepLinkLoginHelper;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.utils.StatisticsReportUtil;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.widget.ToastUtils;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 登录执行器（原混淆类 {@code com.jingdong.common.login.LoginUserHelper}，140 行）。
 *
 * <p>核心能力：
 * <ul>
 *   <li>{@link #executeLoginRunnable(IMyActivity, Runnable, String, boolean, int)}：
 *       未登录 → 主线程弹提示 + 启动登录页 + 注册登录后回调；
 *       已登录 → 主线程直接 run / 子线程 post 到 UI；</li>
 *   <li>{@link #startLoginActivity}：启动 DeepLink 登录页（支持 startActivityForResult）；</li>
 *   <li>{@link #afterSuccess(BaseActivity)}：登录页返回登录成功（写 username/cookie/commonParams 结果并通知观察者）；</li>
 *   <li>{@link #addAppUpTypeToUrl}：URL 追加 appup_type=1/2（主 Activity 是否存在）。</li>
 * </ul>
 *
 * <p>可读化说明：原方法名保留；补充注释与字段语义。

 * <p><b>版本说明</b>：本文件为第 185 号早期语义化版本（原类 LoginUserHelper），
 * 最新/完整版见 {@code readable/com/jingdong/jdsdk/login/LoginUserHelper.java}（#224）。
 */
public class LoginUserHelper {

    private static final String TAG = "LoginUserHelper";

    /** 单例。 */
    private static LoginUserHelper loginUserHelper;

    private LoginUserHelper() {
    }

    /** URL 追加 appup_type（原方法 addAppUpTypeToUrl）。 */
    public static String addAppUpTypeToUrl(String url) {
        boolean mainExists = isExsitMianActivity();
        return url + (mainExists ? "&appup_type=2" : "&appup_type=1");
    }

    /** 登录页返回成功处理（原方法 afterSuccess）。 */
    public static void afterSuccess(BaseActivity activity) {
        if (activity == null) {
            return;
        }
        if (TextUtils.isEmpty(UserUtil.getWJLoginHelper().getPin())
                || TextUtils.isEmpty(UserUtil.getWJLoginHelper().getA2())) {
            ToastUtils.showToast("登录失败，请重试");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("username", LoginUserBase.getLoginUserName());
        intent.putExtra("cookie", HttpGroup.getCookie());
        intent.putExtra("commonParams", StatisticsReportUtil.getDeviceInfoStr());
        activity.setResult(Activity.RESULT_OK, intent);
        activity.finish();
        LoginObserverManager.getInstance().notifyLoginSuccess();
    }

    public static synchronized LoginUserHelper getInstance() {
        if (loginUserHelper == null) {
            loginUserHelper = new LoginUserHelper();
        }
        return loginUserHelper;
    }

    /** 主 Activity 是否在栈中（原方法 isExsitMianActivity）。 */
    private static boolean isExsitMianActivity() {
        return ActivityManagerUtil.getScreenManager()
                .isExsitActivity(BaseFrameUtil.getMainActivityClassName());
    }

    /** 启动登录页（原方法 startLoginActivity）。 */
    private void startLoginActivity(final IMyActivity activity, final String toastText,
                                    final boolean navigationFlag, final int requestCode) {
        if (activity == null) {
            return;
        }
        if (!TextUtils.isEmpty(toastText)) {
            activity.post(new Runnable() {
                @Override
                public void run() {
                    Toast.makeText(activity.getThisActivity(), toastText, 0).show();
                }
            });
        }
        if (OKLog.D) {
            OKLog.d(TAG, "startLoginActivity -->> context : " + activity);
        }
        final Bundle bundle = new Bundle();
        activity.post(new Runnable() {
            @Override
            public void run() {
                if (requestCode <= 0) {
                    if (navigationFlag) {
                        bundle.putInt("com.360buy:navigationDisplayFlag", -1);
                    }
                    DeepLinkLoginHelper.startLoginActivity((Activity) activity, bundle);
                } else {
                    DeepLinkLoginHelper.startLoginActivityForResult(
                            (Activity) activity, bundle, requestCode);
                }
            }
        });
    }

    /** 登录后执行任务（原方法 executeLoginRunnable(2 参数)）。 */
    public void executeLoginRunnable(IMyActivity activity, Runnable runnable) {
        executeLoginRunnable(activity, runnable, null, true, 0);
    }

    /** 登录后执行任务（带 requestCode）（原方法 executeLoginRunnable(int)）。 */
    public void executeLoginRunnable(IMyActivity activity, Runnable runnable, int requestCode) {
        executeLoginRunnable(activity, runnable, null, true, requestCode);
    }

    /** 登录后执行任务（带提示文案）（原方法 executeLoginRunnable(String)）。 */
    public void executeLoginRunnable(IMyActivity activity, Runnable runnable, String toastText) {
        executeLoginRunnable(activity, runnable, toastText, true, 0);
    }

    /** 登录后执行任务（带提示文案 + 是否显示导航栏）（原方法 executeLoginRunnable(String,boolean)）。 */
    public void executeLoginRunnable(IMyActivity activity, Runnable runnable, String toastText,
                                     boolean navigationFlag) {
        executeLoginRunnable(activity, runnable, toastText, navigationFlag, 0);
    }

    /**
     * 登录后执行任务核心（原方法 executeLoginRunnable(5 参数)）：
     * <pre>
     * 未登录：
     *   post → startLoginActivity(activity, toastText, navigationFlag, requestCode)
     *        → LoginUserBase.loginCallback(activity, runnable)  // 登录后 resume 再执行
     * 已登录：
     *   非 UI 线程 → post(runnable)
     *   UI 线程    → runnable.run()
     * </pre>
     */
    private void executeLoginRunnable(final IMyActivity activity, final Runnable runnable,
                                      final String toastText, final boolean navigationFlag,
                                      final int requestCode) {
        if (activity == null) {
            return;
        }
        if (!LoginUserBase.hasLogin()) {
            activity.post(new Runnable() {
                @Override
                public void run() {
                    LoginUserHelper.this.startLoginActivity(
                            activity, toastText, navigationFlag, requestCode);
                    LoginUserBase.loginCallback(activity, runnable);
                }
            });
            return;
        }
        if (Thread.currentThread() != BaseApplication.getUiThread()) {
            activity.post(runnable);
        } else if (runnable != null) {
            runnable.run();
        }
    }
}
