package com.jingdong.common.login;

import android.text.TextUtils;
import com.jingdong.common.utils.StatisticsReportUtil;
import com.jingdong.jdsdk.utils.Md5Encrypt;

/**
 * 登录加密工具（原混淆类 {@code com.jingdong.common.login.LoginCrytoUtil}，25 行）。
 *
 * <p>以 Android ID 为种子生成登录加密参数：
 * <ul>
 *   <li>{@link #getSeed()}：种子 = Android ID；</li>
 *   <li>{@link #getShName()}：`MD5(Android ID + "_applogin_encrypt")`。</li>
 * </ul>
 *
 * <p>用途：LoginActivity / 登录 SDK 本地加密存储（密码/PIN 相关）。
 */
public class LoginCrytoUtil {

    /** Android ID（原方法 getAndroidid）。 */
    private static String getAndroidid() {
        try {
            String androidId = StatisticsReportUtil.readAndroidId();
            return TextUtils.isEmpty(androidId) ? "" : androidId;
        } catch (Exception unused) {
            return "";
        }
    }

    /** 加密种子（原方法 getSeed）。 */
    public static String getSeed() {
        return getAndroidid();
    }

    /** 加密存储名（原方法 getShName）。 */
    public static String getShName() {
        return Md5Encrypt.md5(getAndroidid() + "_applogin_encrypt");
    }
}
