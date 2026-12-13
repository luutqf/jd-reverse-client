package com.jingdong.jdsdk.network.utils;

import com.jingdong.sdk.oklog.OKLog;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/utils/FormatUtils.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>formatDate</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>formatDateWithYMH</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getTime</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>parseDate</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FormatUtils {
    private static DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static DateFormat dateFormatCoupon = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
    private static DateFormat ymdFormat = new SimpleDateFormat("yyyy-MM-dd");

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
}
