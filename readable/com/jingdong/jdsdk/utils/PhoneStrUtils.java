package com.jingdong.jdsdk.utils;

import com.jd.taronative.utils.TNConstants;
import java.util.regex.Pattern;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/PhoneStrUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getDigitStartStr</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>handlePhoneStr</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isDigit</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isNumeric</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PhoneStrUtils {
    /* JADX WARN: Code duplicated, block: B:10:0x0018 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    public static String getDigitStartStr(String text) {
        int length = text.length();
        int index = 1;
        while (index < length) {
            if (isDigit(text.charAt(index))) {
                if (index == 0) {
                    return null;
                }
                return text.substring(index);
            }
            index++;
        }
        index = 0;
        if (index == 0) {
            return null;
        }
        return text.substring(index);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028 A[PHI: r2
      0x0028: PHI (r2v14 java.lang.String) = (r2v3 java.lang.String), (r2v2 java.lang.String) binds: [B:16:0x003f, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    public static String handlePhoneStr(String text) {
        if (text.length() <= 0) {
            return null;
        }
        if (!isDigit(text.charAt(0))) {
            text = getDigitStartStr(text);
        }
        String text2 = TNConstants.COLON;
        if (!text.contains(TNConstants.COLON)) {
            text2 = "：";
            if (text.contains("：") && text.indexOf("：") < 8) {
                text = text.substring(text.indexOf(text2) + 1);
            }
        } else if (text.indexOf(TNConstants.COLON) < 8) {
            text = text.substring(text.indexOf(text2) + 1);
        }
        if (text.length() > 11) {
            if (text.substring(0, 1).equals("1")) {
                text = text.substring(0, 11);
            } else if (!text.substring(0, 1).equals("0")) {
                text = text.substring(0, 8);
            } else {
                if (text.contains("-")) {
                    if (text.indexOf("-") == 3) {
                        return text.substring(0, 12);
                    }
                    if (text.indexOf("-") != 4 || text.length() < 13) {
                        return null;
                    }
                    return text.substring(0, 13);
                }
                String strSubstring = text.substring(0, 3);
                if (strSubstring.equals("010") || strSubstring.equals("020") || strSubstring.equals("021") || strSubstring.equals("022") || strSubstring.equals("023") || strSubstring.equals("024") || strSubstring.equals("025") || strSubstring.equals("026") || strSubstring.equals("027") || strSubstring.equals("028") || strSubstring.equals("029")) {
                    text = text.substring(0, 11);
                } else {
                    text = text.substring(0, 12);
                }
            }
            if (!isNumeric(text)) {
                return null;
            }
        }
        return text;
    }

    public static boolean isDigit(char c11) {
        return Pattern.compile("[0-9]").matcher(String.valueOf(c11)).matches();
    }

    public static boolean isNumeric(String text) {
        return Pattern.compile("[0-9]*").matcher(text).matches();
    }
}
