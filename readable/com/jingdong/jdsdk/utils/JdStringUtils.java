package com.jingdong.jdsdk.utils;

import android.text.TextUtils;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.oklog.OKLog;
import java.util.regex.Pattern;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/JdStringUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>checkAddrWithSpace</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>checkEmailWithSuffix</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>checkIllegalChars</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>checkPassword</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>checkPhone</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>checkPhoneNumber</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>checkReceiveName</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>checkUsername</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getPhoneNumber</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isEncrypt</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>string2Double</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>string2Long</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>checkUsername</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>checkUsername</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JdStringUtils {
    private static final String TAG = "JdStringUtils";

    public static boolean checkAddrWithSpace(String text2) {
        return startCheck("[\\w一-龥\\-\\x20]+", text2);
    }

    public static boolean checkEmailWithSuffix(String text2) {
        return startCheck("^([AesCipher-zA-Z0-9_\\-\\.]+)@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.)|(([AesCipher-zA-Z0-9\\-]+\\.)+))([AesCipher-zA-Z]{2,4}|[0-9]{1,3})(\\]?)$", text2);
    }

    public static boolean checkIllegalChars(String text2) {
        return startCheck("[*/+'\"\\$^.;<>={}@%~&]+", text2);
    }

    public static boolean checkPassword(String text2, int index, int index12) {
        return startCheck("[AesCipher-zA-Z_0-9\\-]{" + index + "," + index12 + "}", text2);
    }

    public static boolean checkPhone(String text2) {
        return startCheck("[()\\-0-9]+", text2);
    }

    public static boolean checkPhoneNumber(String text2) {
        return startCheck("[*()\\-0-9]+", text2);
    }

    public static boolean checkReceiveName(String text2) {
        return startCheck("^([AesCipher-zA-Z\\u4E00-\\u9FA5]+(·?[AesCipher-zA-Z\\u4E00-\\u9FA5]+)+)$", text2);
    }

    public static boolean checkUsername(String text2) {
        return startCheck("[\\w一-龥\\-AesCipher-zA-Z0-9_]+", text2);
    }

    public static String getPhoneNumber(String text2) {
        if (text2 == null) {
            return "";
        }
        try {
            if (text2.trim().length() == 0) {
                return "";
            }
            String strReplace = text2.replace(" ", "").replace("-", "").replace("—", "").replace("+86", "");
            StringBuffer stringBuffer = new StringBuffer();
            for (int index = 0; index < strReplace.length(); index++) {
                char cCharAt = strReplace.charAt(index);
                if ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '*') {
                    stringBuffer.append(cCharAt);
                }
            }
            return stringBuffer.toString();
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
            return "";
        }
    }

    public static boolean isEncrypt(String text2) {
        return (TextUtils.isEmpty(text2) || text2.contains("*")) ? false : true;
    }

    static boolean startCheck(String text2, String text22) {
        return Pattern.compile(text2).matcher(text22).matches();
    }

    public static double string2Double(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return HourlyGoAddressHelper.ADDRESS_INVALID;
        }
        try {
            return Double.parseDouble(text2);
        } catch (Exception unused) {
            return HourlyGoAddressHelper.ADDRESS_INVALID;
        }
    }

    public static long string2Long(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return 0L;
        }
        try {
            return Long.parseLong(text2);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static boolean checkUsername(String text2, int index) {
        return startCheck("[\\w一-龥\\-AesCipher-zA-Z0-9_]{" + index + ",}", text2);
    }

    public static boolean checkUsername(String text2, int index, int index12) {
        return startCheck("[\\w一-龥\\-AesCipher-zA-Z0-9_]{" + index + "," + index12 + "}", text2);
    }
}
