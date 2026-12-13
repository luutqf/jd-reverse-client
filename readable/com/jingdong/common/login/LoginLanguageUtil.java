package com.jingdong.common.login;

import com.jd.sdk.language.Language;
import com.jd.sdk.language.MultiLanguageManager;
import com.jd.verify.Verify;

/**
 * 登录多语言工具（原混淆类 {@code com.jingdong.common.login.LoginLanguageUtil}，57 行）。
 *
 * <p>语言映射（当前语言由 MultiLanguageManager 提供）：
 * <table border="1">
 *   <tr><th>方法</th><th>en_rUS</th><th>zh_rCN</th><th>zh_rHK</th></tr>
 *   <tr><td>getH5LanguageCode()</td><td>eng</td><td>chs</td><td>cht</td></tr>
 *   <tr><td>getVerifyLanguageCode()</td><td>en</td><td>zh</td><td>zh-HK（Verify.ZH_RHK）</td></tr>
 *   <tr><td>isEN()</td><td>true</td><td>false</td><td>false</td></tr>
 * </table>
 * {@link #getCNLanguage()}：null 或 zh_rCN/zh_rHK → true（中文环境）。
 */
public class LoginLanguageUtil {

    private static final String TAG = "WJLogin.LanguageUtil";

    /** 是否中文环境（原方法 getCNLanguage）。 */
    public static boolean getCNLanguage() {
        Language current = MultiLanguageManager.getInstance().getCurrentLanguage();
        return current == null || Language.zh_rCN == current || Language.zh_rHK == current;
    }

    /** H5 语言码（eng/chs/cht）（原方法 getH5LanguageCode）。 */
    public static String getH5LanguageCode() {
        Language current = MultiLanguageManager.getInstance().getCurrentLanguage();
        if (current == Language.en_rUS) {
            return "eng";
        }
        if (current == Language.zh_rCN) {
            return "chs";
        }
        if (current == Language.zh_rHK) {
            return "cht";
        }
        return "chs";
    }

    /** 验证码语言码（en/zh/zh-HK）（原方法 getVerifyLanguageCode）。 */
    public static String getVerifyLanguageCode() {
        Language current = MultiLanguageManager.getInstance().getCurrentLanguage();
        if (current == Language.en_rUS) {
            return "en";
        }
        if (current == Language.zh_rCN) {
            return "zh";
        }
        if (current == Language.zh_rHK) {
            return Verify.ZH_RHK;
        }
        return "zh";
    }

    /** 是否英文环境（原方法 isEN）。 */
    public static boolean isEN() {
        return MultiLanguageManager.getInstance().getCurrentLanguage() == Language.en_rUS;
    }
}
