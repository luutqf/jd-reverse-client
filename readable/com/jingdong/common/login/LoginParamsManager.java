package com.jingdong.common.login;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;

/**
 * 登录参数载体（原混淆类 {@code com.jingdong.common.login.LoginParamsManager}，97 行）。
 *
 * <p>承载启动登录页所需的上下文：Activity/Context、Bundle、回调 {@link ILogin}、
 * calltag（调用标签）、intentFlag、requestCode、loginType。
 *
 * <p>三种构造：
 * <ol>
 *   <li>(Activity, Bundle, requestCode, loginType)：最简；</li>
 *   <li>(Activity, Bundle, ILogin, calltag, intentFlag, requestCode, loginType)：完整（Activity）；</li>
 *   <li>(Context, Bundle, ILogin, calltag, intentFlag, loginType) / (Context,...,loginType)：Context 版。</li>
 * </ol>
 *
 * <p>{@link #closeRes()} 释放 Activity/Context 引用，避免泄漏。
 */
public class LoginParamsManager {

    /** 宿主 Activity。 */
    private Activity mActivity;

    /** 构建 URL 字符串（保留字段）。 */
    private String mBuilderStr;

    /** 登录参数 bundle。 */
    private Bundle mBundle;

    /** 调用标签。 */
    private String mCalltag;

    /** 上下文。 */
    private Context mContext;

    /** Intent flag。 */
    private int mIntentFlag;

    /** 登录回调。 */
    private ILogin mLogin;

    /** 登录类型。 */
    private int mLoginType;

    /** 请求码。 */
    private int mRequestCode;

    public LoginParamsManager(Activity activity, Bundle bundle, int requestCode, int loginType) {
        this.mActivity = activity;
        this.mBundle = bundle;
        this.mRequestCode = requestCode;
        this.mLoginType = loginType;
    }

    /** 完整构造（Activity）（原第二构造）。 */
    public LoginParamsManager(Activity activity, Bundle bundle, ILogin login, String calltag,
                              int intentFlag, int requestCode, int loginType) {
        this.mLoginType = loginType;
        this.mBundle = bundle;
        this.mLogin = login;
        this.mCalltag = calltag;
        this.mIntentFlag = intentFlag;
        this.mActivity = activity;
        this.mRequestCode = requestCode;
    }

    /** Context 构造（无 intentFlag）（原第三构造）。 */
    public LoginParamsManager(Context context, Bundle bundle, ILogin login, String calltag,
                              int loginType) {
        this.mContext = context;
        this.mBundle = bundle;
        this.mLogin = login;
        this.mCalltag = calltag;
        this.mLoginType = loginType;
    }

    /** Context 构造（带 intentFlag）（原第四构造）。 */
    public LoginParamsManager(Context context, Bundle bundle, ILogin login, String calltag,
                              int intentFlag, int loginType) {
        this.mContext = context;
        this.mBundle = bundle;
        this.mLogin = login;
        this.mCalltag = calltag;
        this.mIntentFlag = intentFlag;
        this.mLoginType = loginType;
    }

    /** 释放引用（原方法 closeRes）。 */
    public void closeRes() {
        if (this.mContext != null) {
            this.mContext = null;
        }
        if (this.mActivity != null) {
            this.mActivity = null;
        }
    }

    public Activity getActivity() {
        return this.mActivity;
    }

    public String getBuilderStr() {
        return this.mBuilderStr;
    }

    public Bundle getBundle() {
        return this.mBundle;
    }

    public String getCalltag() {
        return this.mCalltag;
    }

    public Context getContext() {
        return this.mContext;
    }

    public int getIntentFlag() {
        return this.mIntentFlag;
    }

    public ILogin getLogin() {
        return this.mLogin;
    }

    public int getLoginType() {
        return this.mLoginType;
    }

    public int getRequestCode() {
        return this.mRequestCode;
    }
}
