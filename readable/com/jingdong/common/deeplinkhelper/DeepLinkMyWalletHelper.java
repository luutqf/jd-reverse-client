package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.login.ILogin;
import com.jingdong.common.login.LoginUserHelper;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkMyWalletHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startDegrade</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startMobikeMView</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startMyWalletActivity</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startMyWalletActivity2</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startPlatformWalletActivity</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startPlatformWalletNewActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkMyWalletHelper {
    private static final String TAG = "DeepLinkMyWalletHelper";
    private static final String URL_DEGRADE = "https://ipay.jd.com/m/mallwallet/main?source=nativeWallet";

    /* JADX INFO: Access modifiers changed from: private */
    public static void startDegrade(Context context) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("url", URL_DEGRADE);
            DeepLinkCommonHelper.startWebActivity(context, bundle, true);
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d(TAG, "startDegrade error: " + error11);
            }
        }
    }

    public static void startMobikeMView(final Context context, Bundle bundle) {
        DeepLinkLoginHelper.startLoginActivity(context, bundle, new ILogin() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkMyWalletHelper.4
            @Override // com.jingdong.common.login.ILogin
            public void onSuccess(String text2) {
                if (DeepLinkCommonHelper.HOST_JD_TO_MOBIKE.equals(text2)) {
                    DeepLinkMyWalletHelper.startDegrade(context);
                }
            }
        }, DeepLinkCommonHelper.HOST_JD_TO_MOBIKE);
    }

    public static void startMyWalletActivity(final IMyActivity iMyActivity, Bundle bundle) {
        LoginUserHelper.getInstance().executeLoginRunnable(iMyActivity, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkMyWalletHelper.1
            @Override // java.lang.Runnable
            public void run() {
                IMyActivity iMyActivity2 = iMyActivity;
                if (iMyActivity2 == null) {
                    return;
                }
                DeepLinkMyWalletHelper.startDegrade(iMyActivity2.getThisActivity());
            }
        });
    }

    public static void startMyWalletActivity2(Context context, Bundle bundle) {
        startDegrade(context);
    }

    public static void startPlatformWalletActivity(final Context context, Bundle bundle) {
        try {
            final String string = new DeepLinkUri.Builder().scheme("jingdong").host("myPlatformWallet").toString();
            DeepLinkLoginHelper.startLoginActivity(context, bundle, new ILogin() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkMyWalletHelper.2
                @Override // com.jingdong.common.login.ILogin
                public void onSuccess(String text2) {
                    if (TextUtils.equals(text2, string)) {
                        if (OKLog.D) {
                            OKLog.d(DeepLinkMyWalletHelper.TAG, "startPlatformWalletActivity onSuccess host: " + string);
                        }
                        DeepLinkMyWalletHelper.startDegrade(context);
                    }
                }
            }, string);
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d(TAG, "startPlatformWalletActivity error: " + error11);
            }
        }
    }

    public static void startPlatformWalletNewActivity(final Context context, Bundle bundle) {
        try {
            final String string = new DeepLinkUri.Builder().scheme("jingdong").host("platformwalletnew").toString();
            DeepLinkLoginHelper.startLoginActivity(context, bundle, new ILogin() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkMyWalletHelper.3
                @Override // com.jingdong.common.login.ILogin
                public void onSuccess(String text2) {
                    if (TextUtils.equals(text2, string)) {
                        if (OKLog.D) {
                            OKLog.d(DeepLinkMyWalletHelper.TAG, "startPlatformWalletActivity onSuccess host: " + string);
                        }
                        DeepLinkMyWalletHelper.startDegrade(context);
                    }
                }
            }, string);
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d(TAG, "startPlatformWalletActivity error: " + error11);
            }
        }
    }
}
