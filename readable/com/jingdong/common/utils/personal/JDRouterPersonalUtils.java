package com.jingdong.common.utils.personal;

import android.text.TextUtils;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.unification.router.CallBackListener;
import com.jingdong.common.unification.router.JDRouter;
import com.jingdong.common.unification.router.JDRouterMtaUtil;
import com.jingdong.common.unification.router.JDRouterUrlBuilder;
import com.jingdong.sdk.oklog.OKLog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/JDRouterPersonalUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>jdRouterToContentFocusActivity</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onComplete</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>jdRouterToPersonalHomePage</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>jdRouterToPersonalHomePageWithRequestCode</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>jdRouterToPersonalHomePage</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>jdRouterToPersonalHomePageWithRequestCode</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDRouterPersonalUtils {
    private static final String TAG = "JDRouterPersonalUtils";

    public static void jdRouterToContentFocusActivity(final BaseActivity baseActivity, String text2) {
        if (baseActivity == null) {
            return;
        }
        JDRouterUrlBuilder jDRouterUrlBuilder = new JDRouterUrlBuilder();
        if (!TextUtils.isEmpty(text2)) {
            jDRouterUrlBuilder.putStringParam(JDPersonalConstant.PERSONAL_CONTENT_FOCUS_TITLE, text2);
        }
        final String strBuild = jDRouterUrlBuilder.setModuleName("JDMyJdModule").setMethodName("showPersonalContentFocus").build();
        JDRouter.build(baseActivity, strBuild).callBackListener(new CallBackListener() { // from class: com.jingdong.common.utils.personal.JDRouterPersonalUtils.3
            @Override // com.jingdong.common.unification.router.CallBackListener
            public void onComplete() {
                if (OKLog.D) {
                    OKLog.d(JDRouterPersonalUtils.TAG, "jdRouterToContentFocusActivity onComplete");
                }
            }

            @Override // com.jingdong.common.unification.router.CallBackListener
            public void onError(int index) {
                if (OKLog.D) {
                    OKLog.d(JDRouterPersonalUtils.TAG, "jdRouterToPersonalHomePage onError");
                }
                JDRouterMtaUtil.routerErrorMta(baseActivity, "PersonalPageHomeActivity", strBuild + "_" + Integer.toString(index));
            }
        }).open();
    }

    public static void jdRouterToPersonalHomePage(BaseActivity baseActivity) {
        jdRouterToPersonalHomePage(baseActivity, "");
    }

    public static void jdRouterToPersonalHomePageWithRequestCode(BaseActivity baseActivity, int index) {
        jdRouterToPersonalHomePageWithRequestCode(baseActivity, "", index);
    }

    public static void jdRouterToPersonalHomePage(final BaseActivity baseActivity, String text2) {
        if (baseActivity == null) {
            return;
        }
        JDRouterUrlBuilder jDRouterUrlBuilder = new JDRouterUrlBuilder();
        if (!TextUtils.isEmpty(text2)) {
            try {
                jDRouterUrlBuilder.putStringParam("pin", URLEncoder.encode(text2, "utf-8"));
            } catch (UnsupportedEncodingException error11) {
                OKLog.e(TAG, error11);
            }
        }
        final String strBuild = jDRouterUrlBuilder.setModuleName("JDMyJdModule").setMethodName("showPersonalHomePageWithRequestCode").build();
        if (OKLog.D) {
            OKLog.d(TAG, "url===" + strBuild);
        }
        JDRouter.build(baseActivity, strBuild).callBackListener(new CallBackListener() { // from class: com.jingdong.common.utils.personal.JDRouterPersonalUtils.1
            @Override // com.jingdong.common.unification.router.CallBackListener
            public void onComplete() {
                if (OKLog.D) {
                    OKLog.d(JDRouterPersonalUtils.TAG, "jdRouterToPersonalHomePage onComplete");
                }
            }

            @Override // com.jingdong.common.unification.router.CallBackListener
            public void onError(int index) {
                if (OKLog.D) {
                    OKLog.d(JDRouterPersonalUtils.TAG, "jdRouterToPersonalHomePage onError");
                }
                JDRouterMtaUtil.routerErrorMta(baseActivity, "PersonalPageHomeActivity", strBuild + "_" + Integer.toString(index));
            }
        }).requestCode(-1).open();
    }

    public static void jdRouterToPersonalHomePageWithRequestCode(final BaseActivity baseActivity, String text2, int index) {
        if (baseActivity == null) {
            return;
        }
        JDRouterUrlBuilder jDRouterUrlBuilder = new JDRouterUrlBuilder();
        if (!TextUtils.isEmpty(text2)) {
            try {
                jDRouterUrlBuilder.putStringParam("pin", URLEncoder.encode(text2, "utf-8"));
            } catch (UnsupportedEncodingException error11) {
                OKLog.e(TAG, error11);
            }
        }
        final String strBuild = jDRouterUrlBuilder.setModuleName("JDMyJdModule").setMethodName("showPersonalHomePageWithRequestCode").build();
        if (OKLog.D) {
            OKLog.d(TAG, "url===" + strBuild);
        }
        JDRouter.build(baseActivity, strBuild).callBackListener(new CallBackListener() { // from class: com.jingdong.common.utils.personal.JDRouterPersonalUtils.2
            @Override // com.jingdong.common.unification.router.CallBackListener
            public void onComplete() {
                if (OKLog.D) {
                    OKLog.d(JDRouterPersonalUtils.TAG, "jdRouterToPersonalHomePage onComplete");
                }
            }

            @Override // com.jingdong.common.unification.router.CallBackListener
            public void onError(int index12) {
                if (OKLog.D) {
                    OKLog.d(JDRouterPersonalUtils.TAG, "jdRouterToPersonalHomePage onError");
                }
                JDRouterMtaUtil.routerErrorMta(baseActivity, "PersonalPageHomeActivity", strBuild + "_" + Integer.toString(index12));
            }
        }).requestCode(index).open();
    }
}
