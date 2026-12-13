package com.jingdong.common.utils;

import android.app.Activity;
import android.os.Bundle;
import com.jingdong.common.BaseApplication;
import com.jingdong.common.deeplinkhelper.DeepLinkLoginHelper;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.login.LoginConstans;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.recommend.RecommendMtaUtils;
import com.jingdong.common.utils.mta.SimpleMtaUtil;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.platform.business.utils.JumpHelper;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/PersonalLoginUserHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startLoginActivity</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>executeLoginRunnable</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>executeLoginRunnable</code></td><td>3</td></tr>
 * <tr><td>6</td><td>private</td><td><code>executeLoginRunnable</code></td><td>4</td></tr>
 * <tr><td>7</td><td>public</td><td><code>executeLoginRunnable</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PersonalLoginUserHelper {
    private static final String JUMP_URL_BUSINESS_NORMANDY_LOGIN = "openApp.jdMobile://virtual?params={\"category\":\"jump\",\"des\":\"rearLinkLogin\",\"channelId\":\"11180\",\"isClick\":\"1\"}";
    private static final String TAG = "PersonalLoginUserHelper";
    private static PersonalLoginUserHelper loginUserHelper;

    private PersonalLoginUserHelper() {
    }

    public static synchronized PersonalLoginUserHelper getInstance() {
        try {
            if (loginUserHelper == null) {
                loginUserHelper = new PersonalLoginUserHelper();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return loginUserHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoginActivity(final IMyActivity iMyActivity, final int index, final Bundle bundle) {
        if (iMyActivity != null) {
            if (OKLog.D) {
                OKLog.d(TAG, "startLoginActivity -->> context : " + iMyActivity);
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt(LoginConstans.NEED_REFRESH_MODE, LoginConstans.REFRESH_MODE_VALUE);
            iMyActivity.post(new Runnable() { // from class: com.jingdong.common.utils.PersonalLoginUserHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    if (index <= 0) {
                        DeepLinkLoginHelper.startLoginActivity((Activity) iMyActivity, bundle);
                        return;
                    }
                    if (OKLog.D) {
                        OKLog.d(PersonalLoginUserHelper.TAG, "startLoginActivity -->>1 context : " + iMyActivity);
                    }
                    DeepLinkLoginHelper.startLoginActivityForResult((Activity) iMyActivity, bundle, index);
                }
            });
        }
    }

    public void executeLoginRunnable(IMyActivity iMyActivity, Runnable runnable) {
        executeLoginRunnable(iMyActivity, runnable, 0, null);
    }

    public void executeLoginRunnable(IMyActivity iMyActivity, Runnable runnable, int index) {
        executeLoginRunnable(iMyActivity, runnable, index, null);
    }

    private void executeLoginRunnable(final IMyActivity iMyActivity, final Runnable runnable, final int index, final Bundle bundle) {
        if (iMyActivity != null) {
            if (!LoginUserBase.hasLogin()) {
                iMyActivity.post(new Runnable() { // from class: com.jingdong.common.utils.PersonalLoginUserHelper.2
                    @Override // java.lang.Runnable
                    public void run() {
                        boolean flag;
                        if (PersonalSwitchManager.getNormandyLoginSwitch()) {
                            JumpHelper.jump(iMyActivity.getThisActivity(), PersonalLoginUserHelper.JUMP_URL_BUSINESS_NORMANDY_LOGIN, 2);
                            flag = true;
                        } else {
                            PersonalLoginUserHelper.this.startLoginActivity(iMyActivity, index, bundle);
                            flag = false;
                        }
                        try {
                            JSONObject json2 = new JSONObject();
                            json2.put("login_method", flag ? "2" : "1");
                            SimpleMtaUtil.INSTANCE.clickMta(iMyActivity.getThisActivity(), "MyJD_Main_LoginType", "", RecommendMtaUtils.MyJD_PageId, RecommendMtaUtils.MyJD_Page_Name, "", json2.toString());
                        } catch (Throwable unused) {
                        }
                        LoginUserBase.loginCallback(iMyActivity, runnable);
                    }
                });
                return;
            }
            if (Thread.currentThread() != BaseApplication.getUiThread()) {
                iMyActivity.post(runnable);
            } else if (runnable != null) {
                runnable.run();
            }
        }
    }

    public void executeLoginRunnable(IMyActivity iMyActivity, Runnable runnable, Bundle bundle) {
        executeLoginRunnable(iMyActivity, runnable, 0, bundle);
    }
}
