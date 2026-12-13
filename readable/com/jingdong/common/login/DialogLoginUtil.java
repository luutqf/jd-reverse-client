package com.jingdong.common.login;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.common.deeplinkhelper.DeepLinkLoginHelper;
import com.jingdong.common.utils.JDPrivacyHelper;
import com.jingdong.common.utils.JMAUtils;
import com.jingdong.jdsdk.JdSdk;

/**
 * 弹窗登录工具（原混淆类 {@code com.jingdong.common.login.DialogLoginUtil}，118 行）。
 *
 * <p>优先走 `com.jd.lib.login.dialoglogin.DialogLoginUtil`（动态类加载的弹窗登录实现）；
 * 失败/不存在时降级为登录页 DeepLink。
 *
 * <p>两个入口：
 * <ul>
 *   <li>{@link #showDialog(Activity, Bundle, ILogin, String)}：带登录回调（注册 {@link LoginObserverManager}）；</li>
 *   <li>{@link #showDialog(Activity, Bundle)}：只展示弹窗，返回是否成功拉起。</li>
 * </ul>
 *
 * <p>前置判断：
 * <ol>
 *   <li>已登录 → 直接返回（不弹窗）；</li>
 *   <li>未同意隐私 → DeepLink 登录页；</li>
 *   <li>弹窗代理加载失败 → DeepLink 登录页；</li>
 *   <li>正常 → proxy.showDialog，并设置 `LoginConstans.FROM_BMODE`（bundle.needRefreshMode）与 JMA 场景上报
 *       `basicShoppingProcess / 03b05847ea061aff507a5eedda9b5e29`。</li>
 * </ol>
 */
public class DialogLoginUtil {

    private static DialogLoginUtil mInstance;

    /** 弹窗登录代理（动态加载）。 */
    private IDialogLogin proxy;

    private DialogLoginUtil() {
    }

    public static DialogLoginUtil getInstance() {
        if (mInstance != null) {
            return mInstance;
        }
        synchronized (DialogLoginUtil.class) {
            if (mInstance == null) {
                mInstance = new DialogLoginUtil();
            }
            return mInstance;
        }
    }

    /** 加载弹窗实现类 `com.jd.lib.login.dialoglogin.DialogLoginUtil`（原方法 getProxy）。 */
    private IDialogLogin getProxy() {
        try {
            return (IDialogLogin) JdSdk.getInstance().getApplication()
                    .getClassLoader()
                    .loadClass("com.jd.lib.login.dialoglogin.DialogLoginUtil")
                    .newInstance();
        } catch (Throwable error2) {
            error2.printStackTrace();
            return null;
        }
    }

    /** 预取号结果是否可用（原方法 checkPreGetMobile）。 */
    public boolean checkPreGetMobile() {
        return MobileLoginUtil.checkPreGetMobile();
    }

    /** 弹窗登录（带回调）（原方法 showDialog(Activity,Bundle,ILogin,String)）。 */
    public void showDialog(Activity activity, Bundle bundle, ILogin login, String source) {
        try {
            if (!TextUtils.isEmpty(CountryUtil.publicCountryJson)) {
                CountryUtil.dailogloginGetcountrycodebyipSuccess = true;
            }
            if (LoginUserBase.hasLogin()) {
                return;
            }
            if (!JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplication())) {
                DeepLinkLoginHelper.startLoginActivity(activity, bundle, login, source);
                LoginObserverManager.getInstance().registerLoginListener(login, source);
                return;
            }
            if (this.proxy == null) {
                this.proxy = getProxy();
            }
            if (this.proxy == null) {
                DeepLinkLoginHelper.startLoginActivity(activity, bundle, login, source);
                LoginObserverManager.getInstance().registerLoginListener(login, source);
                return;
            }
            LoginConstants.FROM_BMODE = 0;
            if (bundle != null) {
                LoginConstants.FROM_BMODE = bundle.getInt(
                        LoginConstants.NEED_REFRESH_MODE, 0);
            }
            this.proxy.showDialog(activity, bundle);
            LoginObserverManager.getInstance().registerLoginListener(login, source);
            JMAUtils.JMAReportForScene("basicShoppingProcess",
                    "03b05847ea061aff507a5eedda9b5e29");
        } catch (Throwable error2) {
            error2.printStackTrace();
            DeepLinkLoginHelper.startLoginActivity(activity, bundle, login, source);
            LoginObserverManager.getInstance().registerLoginListener(login, source);
        }
    }

    /** 弹窗登录（无回调）（原方法 showDialog(Activity,Bundle)）。 */
    public boolean showDialog(Activity activity, Bundle bundle) {
        try {
            if (!TextUtils.isEmpty(CountryUtil.publicCountryJson)) {
                CountryUtil.dailogloginGetcountrycodebyipSuccess = true;
            }
            if (LoginUserBase.hasLogin()) {
                return false;
            }
            if (!JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplication())) {
                DeepLinkLoginHelper.startLoginActivity(activity, null);
                return false;
            }
            if (this.proxy == null) {
                this.proxy = getProxy();
            }
            if (this.proxy == null) {
                DeepLinkLoginHelper.startLoginActivity(activity, null);
                return false;
            }
            LoginConstants.FROM_BMODE = 0;
            if (bundle != null) {
                LoginConstants.FROM_BMODE = bundle.getInt(
                        LoginConstants.NEED_REFRESH_MODE, 0);
            }
            boolean shown = this.proxy.showDialog(activity, bundle);
            JMAUtils.JMAReportForScene("basicShoppingProcess",
                    "03b05847ea061aff507a5eedda9b5e29");
            return shown;
        } catch (Throwable error2) {
            error2.printStackTrace();
            DeepLinkLoginHelper.startLoginActivity(activity, null);
            return false;
        }
    }
}
