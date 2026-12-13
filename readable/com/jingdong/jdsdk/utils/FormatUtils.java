package com.jingdong.jdsdk.utils;

import com.jingdong.sdk.oklog.OKLog;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/FormatUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>ensurePriceReg</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>formatCurrency</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>formatCurrencyWithText</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>formatDate</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>formatDateWithYMH</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getTime</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>parseDate</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>formatCurrency</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FormatUtils {
    private static final int CURRENCY_THRESHOLD = 100000;
    private static final String TAG = "FormatUtils";
    private static NumberFormat currencyFormat = null;
    private static Pattern currencyPattern = null;
    private static Pattern currencyPatternWithText = null;
    private static String currencyRegex = "^([$¥￥]?)(\\s*)(\\LazyLoader+(\\.\\LazyLoader+)?)$";
    private static String currencyRegexWithText = "\\LazyLoader+(?:\\.\\LazyLoader+)?";
    private static DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static DateFormat dateFormatCoupon = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
    private static DateFormat ymdFormat = new SimpleDateFormat("yyyy-MM-dd");

    private static void ensurePriceReg(boolean flag) {
        try {
            if (flag) {
                if (currencyPatternWithText == null) {
                    currencyPatternWithText = Pattern.compile(currencyRegexWithText);
                }
            } else if (currencyPattern == null) {
                currencyPattern = Pattern.compile(currencyRegex);
            }
        } catch (Throwable unused) {
        }
        if (currencyFormat == null) {
            try {
                NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.US);
                currencyFormat = numberInstance;
                numberInstance.setMaximumFractionDigits(Integer.MAX_VALUE);
            } catch (Throwable unused2) {
            }
        }
    }

    public static String formatCurrency(String text2) {
        return formatCurrency(text2, true);
    }

    public static String formatCurrencyWithText(String text2, boolean flag) {
        String string;
        ensurePriceReg(true);
        try {
            Matcher matcher = currencyPatternWithText.matcher(text2);
            StringBuffer stringBuffer = new StringBuffer();
            while (matcher.find()) {
                String strGroup = matcher.group();
                try {
                    BigDecimal bigDecimal = new BigDecimal(strGroup);
                    matcher.appendReplacement(stringBuffer, (!flag || (flag && bigDecimal.doubleValue() >= 100000.0d)) ? currencyFormat.format(bigDecimal) : strGroup);
                } catch (Throwable unused) {
                    matcher.appendReplacement(stringBuffer, strGroup);
                }
            }
            matcher.appendTail(stringBuffer);
            string = stringBuffer.toString();
        } catch (Throwable unused2) {
            string = text2;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "formatCurrencyWithText result:" + string + "  origin:" + text2);
        }
        return string;
    }

    public static synchronized String formatDate(Date date) {
        return dateFormat.format(date);
    }

    public static synchronized String formatDateWithYMH(Date date) {
        return ymdFormat.format(date);
    }

    public static synchronized long getTime(String text2) {
        try {
        } catch (Exception unused) {
            if (!OKLog.E) {
                return 0L;
            }
            OKLog.e(FormatUtils.class.getName(), "getTime() dateStr -->> " + text2);
            return 0L;
        }
        return dateFormatCoupon.parse(text2).getTime();
    }

    public static synchronized Date parseDate(String text2) throws ParseException {
        try {
        } catch (ParseException error11) {
            if (OKLog.E) {
                OKLog.e(FormatUtils.class.getName(), "parseDate() dateStr -->> " + text2);
            }
            throw error11;
        }
        return dateFormat.parse(text2);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0051  */
    public static String formatCurrency(String text2, boolean flag) {
        String text22;
        ensurePriceReg(false);
        try {
            Matcher matcher = currencyPattern.matcher(text2);
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                BigDecimal bigDecimal = new BigDecimal(matcher.group(3));
                if (!flag || (flag && bigDecimal.doubleValue() >= 100000.0d)) {
                    text22 = strGroup + strGroup2 + currencyFormat.format(bigDecimal);
                } else {
                    text22 = text2;
                }
            } else {
                text22 = text2;
            }
        } catch (Throwable unused) {
        }
        if (OKLog.D) {
            OKLog.d(TAG, "formatCurrency result:" + text22 + "  origin:" + text2);
        }
        return text22;
    }
}
