package com.jingdong.common.utils;

import android.text.TextUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * 逆向注释：`com/jingdong/common/utils/MessageDateCompareUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>formatDate</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getHourAndMin</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getMessageTime</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getMessageTimeWithHM</code></td><td>2</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getTime</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MessageDateCompareUtil {
    private static final long ONE_DAY_TIMES = 86400000;
    static String[] dayNames = {"星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"};

    private static Date formatDate(Calendar calendar) throws Exception {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        calendar.add(5, 1);
        return simpleDateFormat.parse(simpleDateFormat.format(calendar.getTime()));
    }

    private static String getHourAndMin(long value) throws ParseException {
        return new SimpleDateFormat("HH:mm").format(new Date(value));
    }

    public static String getMessageTime(String text2, String text22) throws Exception {
        if (StringUtil.isEmpty(text2)) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        if (!TextUtils.isEmpty(text22)) {
            calendar.setTimeInMillis(Long.parseLong(text22));
        }
        calendar2.setTimeInMillis(Long.parseLong(text2));
        Date date = formatDate(calendar);
        switch ((date.getTime() - calendar2.getTimeInMillis()) - 1 < 0 ? -1 : (int) (((date.getTime() - calendar2.getTimeInMillis()) - 1) / 86400000)) {
            case 0:
                return getHourAndMin(Long.parseLong(text2));
            case 1:
                return "昨天";
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return dayNames[calendar2.get(7) - 1];
            default:
                return getTime(Long.parseLong(text2), "yyyy/MM/dd");
        }
    }

    public static String getMessageTimeWithHM(String text2, String text22) throws Exception {
        StringBuilder sb2;
        String text3;
        if (StringUtil.isEmpty(text2)) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        if (!TextUtils.isEmpty(text22)) {
            calendar.setTimeInMillis(Long.parseLong(text22));
        }
        calendar2.setTimeInMillis(Long.parseLong(text2));
        Date date = formatDate(calendar);
        int time = (date.getTime() - calendar2.getTimeInMillis()) - 1 < 0 ? -1 : (int) (((date.getTime() - calendar2.getTimeInMillis()) - 1) / 86400000);
        String hourAndMin = getHourAndMin(Long.parseLong(text2));
        switch (time) {
            case 0:
                return hourAndMin;
            case 1:
                sb2 = new StringBuilder();
                text3 = "昨天 ";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb2 = new StringBuilder();
                sb2.append(dayNames[calendar2.get(7) - 1]);
                text3 = " ";
                break;
            default:
                return getTime(Long.parseLong(text2), "yyyy年MM月dd日 ") + hourAndMin;
        }
        sb2.append(text3);
        sb2.append(hourAndMin);
        return sb2.toString();
    }

    private static String getTime(long value, String text2) {
        return new SimpleDateFormat(text2).format(new Date(value));
    }
}
