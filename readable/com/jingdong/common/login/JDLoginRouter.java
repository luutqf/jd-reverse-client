package com.jingdong.common.login;

import android.content.Context;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.unification.router.CallBackListener;
import com.jingdong.common.unification.router.CallBackWithReturnListener;
import com.jingdong.common.unification.router.JDRouterUtil;
import com.jingdong.common.unification.router.builder.RouterEntry;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 登录路由桥（原混淆类 {@code com.jingdong.common.login.JDLoginRouter}）。
 *
 * <p>供 JDRouter 页面/模块调用登录态能力：
 * <ul>
 *   <li>{@link #hasLogin()}：当前是否登录；</li>
 *   <li>{@link #getA2()}：取 A2（登录 token）；</li>
 *   <li>{@link #needLoginCheckA2(String)}：未登录/失效时提示并重新登录；</li>
 *   <li>{@link #getLoginNotification()}：登录广播 action；</li>
 *   <li>{@link #getUserLoginMode()}：当前登录方式（AccountLogin/phoneLogin/…）。</li>
 * </ul>
 *
 * <p>Router 方法统一回调：context 为空 → 错误码 703；
 * 回调须为 {@link CallBackWithReturnListener} 才会返回结果。
 */
public class JDLoginRouter {

    private static final String TAG = "WJLogin.JDLoginRouter";

    /** 单例。 */
    private static JDLoginRouter instance;

    /** 登录广播 action。 */
    private static final String LOGIN_NOTIFICATION = "com.jingdong.action.user.login.in";

    /** A2 登录 token。 */
    public static String getA2() {
        return UserUtil.getWJLoginHelper().getA2();
    }

    public static JDLoginRouter getInstance() {
        if (OKLog.D) {
            OKLog.d(TAG, "getInstance");
        }
        if (instance == null) {
            synchronized (JDLoginRouter.class) {
                if (instance == null) {
                    instance = new JDLoginRouter();
                }
            }
        }
        return instance;
    }

    /** 登录广播 action（原方法 getLoginNotification）。 */
    public static String getLoginNotification() {
        if (OKLog.D) {
            OKLog.d(TAG, "getLoginNotification");
        }
        return LOGIN_NOTIFICATION;
    }

    /** 当前登录方式（原方法 getUserLoginMode）。 */
    public static int getUserLoginMode() {
        return UserUtil.getWJLoginHelper().getCurrentLoginType();
    }

    /** Router：是否登录（原方法 hasLogin）。 */
    public static void hasLogin(Context context, JDJSONObject params, RouterEntry entry) {
        if (OKLog.D) {
            OKLog.d(TAG, "hasLogin");
        }
        if (context == null) {
            if (entry.callBackListener != null) {
                JDRouterUtil.callBackError(entry.callBackListener, 703);
            }
            return;
        }
        boolean loggedIn = LoginUserBase.hasLogin();
        if (OKLog.D) {
            OKLog.d(TAG, "hasLogin() = " + (loggedIn ? "true" : "false"));
        }
        CallBackListener listener = entry.callBackListener;
        if (listener instanceof CallBackWithReturnListener) {
            ((CallBackWithReturnListener) listener).onComplete(Boolean.valueOf(loggedIn));
        }
    }

    /** Router：需要登录时检查 A2（原方法 needLoginCheckA2）。 */
    public static void needLoginCheckA2(Context context, JDJSONObject params, RouterEntry entry) {
        if (OKLog.D) {
            OKLog.d(TAG, "needLoginCheckA2");
        }
        if (context == null) {
            if (entry.callBackListener != null) {
                JDRouterUtil.callBackError(entry.callBackListener, 703);
            }
            return;
        }
        String functionId = entry != null && entry.extraBundle != null
                ? entry.extraBundle.getString("functionId") : "";
        LoginUserBase.needLoginCheckA2(functionId);
        CallBackListener listener = entry.callBackListener;
        if (listener instanceof CallBackWithReturnListener) {
            ((CallBackWithReturnListener) listener).onComplete();
        }
    }

    /** Router：取 A2（原方法 getA2）。 */
    public static void getA2(Context context, JDJSONObject params, RouterEntry entry) {
        if (OKLog.D) {
            OKLog.d(TAG, "getA2");
        }
        if (context == null) {
            if (entry.callBackListener != null) {
                JDRouterUtil.callBackError(entry.callBackListener, 703);
            }
            return;
        }
        String a2 = UserUtil.getWJLoginHelper().getA2();
        CallBackListener listener = entry.callBackListener;
        if (listener instanceof CallBackWithReturnListener) {
            ((CallBackWithReturnListener) listener).onComplete(a2);
        }
    }

    /** Router：登录广播 action（原方法 getLoginNotification）。 */
    public static void getLoginNotification(Context context, JDJSONObject params,
                                            RouterEntry entry) {
        if (OKLog.D) {
            OKLog.d(TAG, "getLoginNotification");
        }
        if (context == null) {
            if (entry.callBackListener != null) {
                JDRouterUtil.callBackError(entry.callBackListener, 703);
            }
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "action = " + LOGIN_NOTIFICATION);
        }
        CallBackListener listener = entry.callBackListener;
        if (listener instanceof CallBackWithReturnListener) {
            ((CallBackWithReturnListener) listener).onComplete(LOGIN_NOTIFICATION);
        }
    }

    /** Router：当前登录方式（原方法 getUserLoginMode）。 */
    public static void getUserLoginMode(Context context, JDJSONObject params,
                                        RouterEntry entry) {
        if (OKLog.D) {
            OKLog.d(TAG, "getUserLoginMode");
        }
        if (context == null) {
            if (entry.callBackListener != null) {
                JDRouterUtil.callBackError(entry.callBackListener, 703);
            }
            return;
        }
        int loginType = UserUtil.getWJLoginHelper().getCurrentLoginType();
        if (OKLog.D) {
            OKLog.d(TAG, "getUserLoginMode= " + loginType);
        }
        CallBackListener listener = entry.callBackListener;
        if (listener instanceof CallBackWithReturnListener) {
            ((CallBackWithReturnListener) listener).onComplete(Integer.valueOf(loginType));
        }
    }

    /** 是否登录（原方法 hasLogin()）。 */
    public static boolean hasLogin() {
        if (OKLog.D) {
            OKLog.d(TAG, "hasLogin");
        }
        if (!LoginUserBase.hasLogin()) {
            return false;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "hasLogin() = true");
        }
        return true;
    }
}
