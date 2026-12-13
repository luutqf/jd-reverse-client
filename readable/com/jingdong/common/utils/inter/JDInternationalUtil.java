package com.jingdong.common.utils.inter;

import com.jingdong.app.mall.home.utils.HomeLogPrint;
import com.jingdong.common.BaseActivity;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;

/**
 * 逆向注释：`com/jingdong/common/utils/inter/JDInternationalUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getLastInterSiteUrl</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>gotoInterSite</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isInInterSite</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isOffshore</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>jumpToInterSite</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setInInterSite</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setLastInterSiteUrl</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDInternationalUtil {
    private static final String TAG = JDInterConstant.TAG_INTER + JDInternationalUtil.class.getSimpleName();

    @Deprecated
    public static String getLastInterSiteUrl() {
        String string = SharedPreferencesUtil.getString(JDInterConstant.KEY_LAST_SITE_URL, "");
        HomeLogPrint.d(TAG, "getLastInterSiteUrl   " + string);
        return string;
    }

    @Deprecated
    public static void gotoInterSite(BaseActivity baseActivity, String text, boolean flag) {
        HomeLogPrint.d(TAG, "gotoInterSite siteUrl: " + text + " fromMain: " + flag);
        if (flag) {
            SharedPreferencesUtil.putInt(JDInterConstant.KEY_LAST_CHOICE, 2);
        }
        SharedPreferencesUtil.putBoolean(JDInterConstant.KEY_IS_OFFSHORE_REMINDED, true);
        setLastInterSiteUrl(text);
        jumpToInterSite(baseActivity, text);
    }

    @Deprecated
    public static boolean isInInterSite() {
        boolean flag = SharedPreferencesUtil.getBoolean(JDInterConstant.KEY_IS_IN_INTER_SITE, false);
        HomeLogPrint.d(TAG, "isInInterSite==" + flag);
        return flag;
    }

    @Deprecated
    public static boolean isOffshore() {
        boolean flag = SharedPreferencesUtil.getBoolean(JDInterConstant.KEY_IS_OFFSHORE, false);
        HomeLogPrint.d(TAG, "isOffshore==" + flag);
        return flag;
    }

    private static void jumpToInterSite(BaseActivity baseActivity, String text) {
        HomeLogPrint.d(TAG, "jumpToInterSite is NOT supported anymore.");
    }

    @Deprecated
    public static void setInInterSite(boolean flag) {
        HomeLogPrint.d(TAG, "setInInterSite:  " + flag);
        SharedPreferencesUtil.putBoolean(JDInterConstant.KEY_IS_IN_INTER_SITE, flag);
    }

    @Deprecated
    public static void setLastInterSiteUrl(String text) {
        HomeLogPrint.d(TAG, "setLastSiteUrl:  " + text);
        SharedPreferencesUtil.putString(JDInterConstant.KEY_LAST_SITE_URL, text);
    }
}
