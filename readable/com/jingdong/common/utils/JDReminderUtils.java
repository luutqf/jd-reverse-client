package com.jingdong.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.collection.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.jingdong.common.album.livephoto.LivePhotoUtils;
import com.jingdong.common.entity.JDReminder;
import com.jingdong.common.framework.utils.TTTMonitorUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/common/utils/JDReminderUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`REMINDER_DURATION_TIME`。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getType</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>cancelAlarm</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>cancelReminder</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>checkReminder</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>deleteRemindersBeforeTargetTime</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>displayTime</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getAlignedTime</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getAllRemainReminders</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getAllReminderIdBasedOnType</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getAllReminderIdBasedOnTypeAndTime</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getAllRemindersAfterTargetTime</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getReminderDaysInOneMonth</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getRemindersAtStartTime</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getRemindersOfOneDay</code></td><td>1</td></tr>
 * <tr><td>15</td><td>private</td><td><code>isColorOS</code></td><td>0</td></tr>
 * <tr><td>16</td><td>private</td><td><code>isFirstLaunch</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isHasReminderOfOneDay</code></td><td>1</td></tr>
 * <tr><td>18</td><td>private</td><td><code>isMiui</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setReminder</code></td><td>4</td></tr>
 * <tr><td>20</td><td>public</td><td><code>cancelReminder</code></td><td>3</td></tr>
 * <tr><td>21</td><td>public</td><td><code>checkReminder</code></td><td>3</td></tr>
 * <tr><td>22</td><td>public</td><td><code>setReminder</code></td><td>5</td></tr>
 * <tr><td>23</td><td>public</td><td><code>setReminder</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDReminderUtils {
    public static final long REMINDER_DURATION_TIME = 180000;
    private static final String TAG = "JDReminderUtils";
    private static final Context context = JdSdk.getInstance().getApplication();

    public enum Type {
        MIAOSHA,
        COUPON,
        SHOP,
        SHANGOU,
        PAIMAI,
        HUODONG,
        ZHIBO,
        MIAOSHAZHIBO,
        DUOBAODAO,
        BABEL,
        TRAINTICKET,
        AIRTICKET,
        PRODUCTSUBSCRIBE,
        MIAOSHANEW;

        public static Type getType(String text2) {
            text2.hashCode();
            switch (text2) {
                case "PAIMAI":
                    return PAIMAI;
                case "MIAOSHAZHIBO":
                    return ZHIBO;
                case "SHANGOU":
                    return SHANGOU;
                case "DUOBAODAO":
                    return DUOBAODAO;
                case "PRODUCTSUBSCRIBE":
                    return PRODUCTSUBSCRIBE;
                case "AIRTICKET":
                    return AIRTICKET;
                case "SHOP":
                    return SHOP;
                case "BABEL":
                    return BABEL;
                case "ZHIBO":
                    return ZHIBO;
                case "MIAOSHANEW":
                    return MIAOSHANEW;
                case "TRAINTICKET":
                    return TRAINTICKET;
                case "MIAOSHA":
                    return MIAOSHA;
                case "HUODONG":
                    return HUODONG;
                case "COUPON":
                    return COUPON;
                default:
                    return null;
            }
        }
    }

    private static void cancelAlarm(long value) {
    }

    public static boolean cancelReminder(Type type, long value, long value12) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-cancelReminder", "", "");
        return false;
    }

    public static boolean checkReminder(Type type, long value, long value12) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-checkReminder", "", "");
        return false;
    }

    public static void deleteRemindersBeforeTargetTime(long value) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-deleteRemindersBeforeTargetTime", "", "");
    }

    private static String displayTime(long value) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(value));
    }

    public static long getAlignedTime(long value) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-getAlignedTime", "", "");
        long value12 = value % 600000;
        long value13 = value - value12;
        return value12 < 300000 ? value13 : value13 + 600000;
    }

    public static Map<Long, Integer> getAllRemainReminders(long value) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-getAllRemainReminders", "", "");
        return new ArrayMap();
    }

    public static ArrayList<Long> getAllReminderIdBasedOnType(Type type) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-getAllReminderIdBasedOnType", "", "");
        return new ArrayList<>();
    }

    public static ArrayList<Long> getAllReminderIdBasedOnTypeAndTime(Type type, long value) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-getAllReminderIdBasedOnTypeAndTime", "", "");
        return new ArrayList<>();
    }

    public static ArrayList<JDReminder> getAllRemindersAfterTargetTime(long value) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-getAllRemindersAfterTargetTime", "", "");
        return new ArrayList<>();
    }

    public static Set<Long> getReminderDaysInOneMonth(long value) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-getReminderDaysInOneMonth", "", "");
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTimeInMillis(value);
        int index = calendar.get(1);
        int index12 = calendar.get(2);
        calendar.clear();
        calendar.set(index, index12, 1);
        calendar.getTimeInMillis();
        calendar.clear();
        calendar.set(index, index12 + 1, 1);
        return new HashSet();
    }

    public static ArrayList<JDReminder> getRemindersAtStartTime(long value) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-getRemindersAtStartTime", "", "");
        return new ArrayList<>();
    }

    public static ArrayList<JDReminder> getRemindersOfOneDay(long value) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-getRemindersOfOneDay", "", "");
        return new ArrayList<>();
    }

    private static boolean isColorOS() {
        return "OPPO".equalsIgnoreCase(BaseInfo.getDeviceManufacture());
    }

    private static boolean isFirstLaunch() {
        SharedPreferences sharedPreferences = context.getSharedPreferences("JDReminder", 0);
        if (!sharedPreferences.getBoolean("FIRSTREMINDER", true)) {
            return false;
        }
        sharedPreferences.edit().putBoolean("FIRSTREMINDER", false).commit();
        return true;
    }

    public static boolean isHasReminderOfOneDay(long value) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-isHasReminderOfOneDay", "", "");
        return false;
    }

    private static boolean isMiui() {
        return LivePhotoUtils.BRAND_XIAOMI.equalsIgnoreCase(BaseInfo.getDeviceManufacture());
    }

    public static boolean setReminder(Type type, long value, String text2, long value12) {
        return setReminder(type, value, text2, value12, "");
    }

    public static boolean cancelReminder(Type type, long value, String text2) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-cancelReminder2", "", "");
        return false;
    }

    public static boolean checkReminder(Type type, long value, String text2) {
        TTTMonitorUtils.INSTANCE.report("cancelReminder", 1, "JDReminderUtils-checkReminder2", "", "");
        return false;
    }

    public static boolean setReminder(Type type, long value, String text2, long value12, String text22) {
        TTTMonitorUtils.INSTANCE.report(NotificationCompat.CATEGORY_REMINDER, 1, "JDReminderUtils-setReminder", "", "");
        return false;
    }

    public static boolean setReminder(Type type, String text2, long value, String text22) {
        return setReminder(type, 0L, text2, value, text22);
    }
}
