package com.jingdong.common.utils;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.collection.ArrayMap;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.R;
import com.jingdong.common.album.livephoto.LivePhotoUtils;
import com.jingdong.common.database.table.JDReminderNewTable;
import com.jingdong.common.entity.JDReminderNewEntity;
import com.jingdong.common.framework.utils.TTTMonitorUtils;
import com.jingdong.common.messagepop.floatingview.JDGlobalFloatingViewManager;
import com.jingdong.common.permission.RomUtil;
import com.jingdong.common.ui.JDDialog;
import com.jingdong.common.ui.JDDialogFactory;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.constant.JshopConst;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.jdtoast.ToastUtils;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.tracker.EventCollector;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JDReminderNewUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`JD_REMINDER_RECEIVER_ACTION_NAME`、`REMINDER_DURATION_TIME_DEFAULT`、`REMINDER_DURATION_TIME_MAX`、`REMINDER_DURATION_TIME_MIN`。
 *
 * <h3>成员方法（34 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>canScheduleExactAlarms</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>cancelAlarm</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>cancelReminder</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>checkReminder</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>compatibleWithOldData</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>deleteRemindersBeforeTargetTime</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>displayTime</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getAllRemindersAfterTargetTime</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getAllRemindersAfterTargetTimeString</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getAllRemindersByBusinessType</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getAllRemindersByBusinessTypeAndTime</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getAllRemindersByBusinessTypeDuringTimePeriod</code></td><td>3</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getDefNotificationTimeMillis</code></td><td>3</td></tr>
 * <tr><td>14</td><td>private</td><td><code>getPreciseTime</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getReminderDaysDuringTimePeriod</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getRemindersAtNotificationTime</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getRemindersAtStartTime</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getRemindersDuringTimePeriod</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getRemindersNotificationTimeAndRequestCodeAfterTime</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getRemindersStartTimeAndRequestCodeAfterTime</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>hasReminderPermission</code></td><td>0</td></tr>
 * <tr><td>22</td><td>private</td><td><code>isColorOS</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>isExactAlarmsVersion</code></td><td>0</td></tr>
 * <tr><td>24</td><td>private</td><td><code>isFirstLaunch</code></td><td>0</td></tr>
 * <tr><td>25</td><td>private</td><td><code>isFromV34</code></td><td>0</td></tr>
 * <tr><td>26</td><td>private</td><td><code>isMiui</code></td><td>0</td></tr>
 * <tr><td>27</td><td>private</td><td><code>isNotificationEnable</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>onClick</code></td><td>1</td></tr>
 * <tr><td>29</td><td>private</td><td><code>openMiuiSetting</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>openNotificationSettings</code></td><td>0</td></tr>
 * <tr><td>31</td><td>private</td><td><code>setPendingIntent</code></td><td>2</td></tr>
 * <tr><td>32</td><td>public</td><td><code>setReminder</code></td><td>1</td></tr>
 * <tr><td>33</td><td>private</td><td><code>showMiuiAndColorOSInfoToast</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>setReminder</code></td><td>10</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDReminderNewUtils {
    private static final long[] DEVIATION_NOTIFICATION_TIMEMILLIS;
    public static final String JD_REMINDER_RECEIVER_ACTION_NAME = "com.jingdong.app.mall.reminder";
    private static final String KEY_SCHEDULE_EXACT_ALARM_FROM_34 = "scheduleExactAlarmFrom34";
    public static final long REMINDER_DURATION_TIME_DEFAULT = 60000;
    public static final long REMINDER_DURATION_TIME_MAX = 7200000;
    public static final long REMINDER_DURATION_TIME_MIN = 180000;
    private static final String TAG = "HHH_JDReminderNewUtils_New";
    private static final AlarmManager alarmManager;
    private static final Context context;

    static {
        Application application = JdSdk.getInstance().getApplication();
        context = application;
        alarmManager = (AlarmManager) application.getSystemService(NotificationCompat.CATEGORY_ALARM);
        DEVIATION_NOTIFICATION_TIMEMILLIS = new long[]{171000, 174000, 177000, 183000, 186000, 189000};
    }

    private static boolean canScheduleExactAlarms(boolean flag) {
        if (Build.VERSION.SDK_INT >= 31 && flag) {
            try {
                if (!alarmManager.canScheduleExactAlarms()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("package:");
                    Context context2 = context;
                    sb2.append(context2.getPackageName());
                    Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse(sb2.toString()));
                    intent.setFlags(268435456);
                    context2.startActivity(intent);
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    private static void cancelAlarm(long value) {
        String string;
        ArrayMap<Long, Integer> remindersKeyIdAndRequestCodeByNotificationTime = JDReminderNewTable.getRemindersKeyIdAndRequestCodeByNotificationTime(value);
        if (remindersKeyIdAndRequestCodeByNotificationTime.getSize() - 1 == 0) {
            alarmManager.cancel(setPendingIntent(value, remindersKeyIdAndRequestCodeByNotificationTime.entrySet().iterator().next().getValue().intValue()));
            if (!OKLog.D) {
                return;
            } else {
                string = "计时器已取消";
            }
        } else {
            if (!OKLog.D) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("计时器还不能取消，仍有提醒数量为：");
            sb2.append(remindersKeyIdAndRequestCodeByNotificationTime.getSize() - 1);
            string = sb2.toString();
        }
        OKLog.d(TAG, string);
    }

    public static boolean cancelReminder(String text2, String text22, long value) {
        Context context2;
        String name;
        StringBuilder sb2;
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22) || value < 0) {
            if (OKLog.E) {
                OKLog.e(TAG, "cancelReminder, 参数错误.");
            }
            context2 = context;
            name = JDReminderNewUtils.class.getName();
            sb2 = new StringBuilder();
        } else {
            long preciseTime = getPreciseTime(value);
            if (OKLog.D) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("cancelReminder: ");
                sb3.append(String.format("%s, %s, %s", text2, text22, preciseTime + ""));
                OKLog.d(TAG, sb3.toString());
            }
            if (JDReminderNewTable.checkReminder(text2, text22, preciseTime) == -1) {
                if (OKLog.D) {
                    OKLog.d(TAG, "数据库中无该提醒，不用取消");
                }
                JDMtaUtils.onClickWithPageId(context, "Notification_CancelSubscribe", JDReminderNewUtils.class.getName(), text2 + "_1", "MyCalendar_Main");
                return true;
            }
            JDGlobalFloatingViewManager.cancelReminder(text2, text22, value);
            long notificationTimeMillis = JDReminderNewTable.getNotificationTimeMillis(text2, text22, preciseTime);
            if (notificationTimeMillis != -1) {
                cancelAlarm(notificationTimeMillis);
            }
            try {
                JDReminderNewTable.deleteReminder(text2, text22, preciseTime);
                JDMtaUtils.onClickWithPageId(context, "Notification_CancelSubscribe", JDReminderNewUtils.class.getName(), text2 + "_1", "MyCalendar_Main");
                t90.a.INSTANCE.observeCancel(text2, value, notificationTimeMillis, text22);
                return true;
            } catch (Exception error11) {
                if (OKLog.E) {
                    OKLog.e(TAG, error11);
                    OKLog.d(TAG, "删除数据库数据异常");
                }
                context2 = context;
                name = JDReminderNewUtils.class.getName();
                sb2 = new StringBuilder();
            }
        }
        sb2.append(text2);
        sb2.append("_0");
        JDMtaUtils.onClickWithPageId(context2, "Notification_CancelSubscribe", name, sb2.toString(), "MyCalendar_Main");
        return false;
    }

    public static boolean checkReminder(String text2, String text22, long value) {
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22) || value < 0) {
            if (OKLog.E) {
                OKLog.e(TAG, "checkReminder, 参数错误.");
            }
            return false;
        }
        long preciseTime = getPreciseTime(value);
        if (OKLog.D) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("checkReminder: ");
            sb2.append(String.format("%s, %s, %s", text2, text22, preciseTime + ""));
            OKLog.d(TAG, sb2.toString());
        }
        if (JDReminderNewTable.checkReminder(text2, text22, preciseTime) == -1) {
            if (OKLog.D) {
                OKLog.d(TAG, "该提醒在数据库中不存在");
            }
            return false;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "该提醒在数据库中已存在");
        }
        return true;
    }

    public static void compatibleWithOldData() {
        TTTMonitorUtils.INSTANCE.report(NotificationCompat.CATEGORY_REMINDER, 1, "compatibleWithOldData", "", "");
    }

    public static void deleteRemindersBeforeTargetTime(long value) {
        JDReminderNewTable.deleteRemindersBeforeTargetTime(getPreciseTime(value));
    }

    private static String displayTime(long value) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(new Date(value));
    }

    public static ArrayList<JDReminderNewEntity> getAllRemindersAfterTargetTime(long value) {
        return JDReminderNewTable.getAllRemindersAfterTargetTime(getPreciseTime(value));
    }

    public static String getAllRemindersAfterTargetTimeString(long value) {
        ArrayList<JDReminderNewEntity> allRemindersAfterTargetTime = getAllRemindersAfterTargetTime(value);
        if (allRemindersAfterTargetTime == null) {
            return "";
        }
        try {
            if (allRemindersAfterTargetTime.size() <= 0) {
                return "";
            }
            JSONArray jsonArray = new JSONArray();
            for (JDReminderNewEntity jDReminderNewEntity : allRemindersAfterTargetTime) {
                if (jDReminderNewEntity != null) {
                    JSONObject json2 = new JSONObject();
                    json2.put("imgUrl", jDReminderNewEntity.getReminderImgUrl());
                    json2.put("extraStr1", jDReminderNewEntity.getExtra());
                    json2.put(JshopConst.JSKEY_COUPON_BEGIN_TIME, jDReminderNewEntity.getStartTimeMillis());
                    json2.put("notifyTime", jDReminderNewEntity.getNotificationTimeMillis());
                    json2.put("extraStr2", jDReminderNewEntity.getMore());
                    json2.put("businessType", jDReminderNewEntity.getBusinessType());
                    json2.put("remindTitle", jDReminderNewEntity.getReminderTitle());
                    json2.put("showTag", jDReminderNewEntity.getReminderShowTag());
                    json2.put("uniqueId", jDReminderNewEntity.getIdentificationId());
                    JSONObject json22 = new JSONObject(jDReminderNewEntity.getJump());
                    JSONObject jsonObjectOptJSONObject = json22.optJSONObject("params");
                    if (jsonObjectOptJSONObject != null) {
                        String strOptString = jsonObjectOptJSONObject.optString("url");
                        if (!TextUtils.isEmpty(strOptString)) {
                            jsonObjectOptJSONObject.put("url", URLEncoder.encode(strOptString, "UTF-8"));
                        }
                    }
                    json2.put("jumpStr", json22);
                    jsonArray.put(json2);
                }
            }
            return jsonArray.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static ArrayList<JDReminderNewEntity> getAllRemindersByBusinessType(String text2) {
        return getAllRemindersByBusinessTypeAndTime(text2, -1L);
    }

    public static ArrayList<JDReminderNewEntity> getAllRemindersByBusinessTypeAndTime(String text2, long value) {
        return TextUtils.isEmpty(text2) ? new ArrayList<>() : JDReminderNewTable.getAllRemindersBasedOnTypeAndTime(text2, getPreciseTime(value));
    }

    public static ArrayList<JDReminderNewEntity> getAllRemindersByBusinessTypeDuringTimePeriod(String text2, long value, long value12) {
        if (TextUtils.isEmpty(text2)) {
            return new ArrayList<>();
        }
        long preciseTime = getPreciseTime(value);
        return value12 <= 0 ? JDReminderNewTable.getAllRemindersBasedOnTypeAndTime(text2, preciseTime) : JDReminderNewTable.getAllRemindersBasedOnTypeDuringTimePeriod(text2, preciseTime, getPreciseTime(value12));
    }

    private static long getDefNotificationTimeMillis(String text2, String text22, long value) {
        int iAbs = Math.abs((text2 + text22 + value).hashCode());
        long[] jArr = DEVIATION_NOTIFICATION_TIMEMILLIS;
        return value - jArr[iAbs % jArr.length];
    }

    private static long getPreciseTime(long value) {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTimeInMillis(value);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static Set<Long> getReminderDaysDuringTimePeriod(long value, long value12) {
        return JDReminderNewTable.getReminderDaysDuringTimePeriod(getPreciseTime(value), getPreciseTime(value12));
    }

    public static ArrayList<JDReminderNewEntity> getRemindersAtNotificationTime(long value) {
        return JDReminderNewTable.getAllRemindersAtNotificationTime(value);
    }

    public static ArrayList<JDReminderNewEntity> getRemindersAtStartTime(long value) {
        long preciseTime = getPreciseTime(value);
        return JDReminderNewTable.getRemindersDuringTimePeriod(preciseTime, 1 + preciseTime);
    }

    public static ArrayList<JDReminderNewEntity> getRemindersDuringTimePeriod(long value, long value12) {
        return JDReminderNewTable.getRemindersDuringTimePeriod(getPreciseTime(value), getPreciseTime(value12));
    }

    public static ArrayMap<Long, Integer> getRemindersNotificationTimeAndRequestCodeAfterTime(long value) {
        return JDReminderNewTable.getRemindersNotificationTimeAndRequestCodeAfterTime(getPreciseTime(value) - 10000);
    }

    public static ArrayMap<Long, Integer> getRemindersStartTimeAndRequestCodeAfterTime(long value) {
        return JDReminderNewTable.getRemindersStartTimeAndRequestCodeAfterTime(getPreciseTime(value));
    }

    public static boolean hasReminderPermission() {
        if ("1".equals(JDMobileConfig.getInstance().getConfig("JDReminder", "hasPermissionMethodUnable", "switchType")) || !NotificationManagerCompat.from(JdSdk.getInstance().getApplication()).areNotificationsEnabled()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 31 || !isExactAlarmsVersion()) {
            return true;
        }
        return alarmManager.canScheduleExactAlarms();
    }

    private static boolean isColorOS() {
        return "OPPO".equalsIgnoreCase(BaseInfo.getDeviceManufacture());
    }

    public static boolean isExactAlarmsVersion() {
        return !isFromV34() || Build.VERSION.SDK_INT > 33;
    }

    private static boolean isFirstLaunch() {
        if (SharedPreferencesUtil.getInt("JDREMINDER_FIRST_SET", 0) == 1) {
            return false;
        }
        SharedPreferencesUtil.putInt("JDREMINDER_FIRST_SET", 1);
        return true;
    }

    private static boolean isFromV34() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("JDReminder", KEY_SCHEDULE_EXACT_ALARM_FROM_34, "switchType"));
    }

    private static boolean isMiui() {
        return LivePhotoUtils.BRAND_XIAOMI.equalsIgnoreCase(BaseInfo.getDeviceManufacture());
    }

    private static boolean isNotificationEnable() {
        boolean zAreNotificationsEnabled = NotificationManagerCompat.from(JdSdk.getInstance().getApplication()).areNotificationsEnabled();
        if (!zAreNotificationsEnabled) {
            Object currentMyActivity = BaseFrameUtil.getInstance().getCurrentMyActivity();
            if (currentMyActivity instanceof Activity) {
                Context context2 = context;
                final JDDialog jDDialogCreateJdDialogWithStyle2 = JDDialogFactory.getInstance().createJdDialogWithStyle2((Activity) currentMyActivity, context2.getString(o30.a.field63830), context2.getString(o30.a.field63828), context2.getString(o30.a.field63829));
                jDDialogCreateJdDialogWithStyle2.setOnLeftButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.JDReminderNewUtils.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        EventCollector.onViewPreClickedStatic(view);
                        jDDialogCreateJdDialogWithStyle2.cancel();
                    }
                });
                jDDialogCreateJdDialogWithStyle2.setOnRightButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.JDReminderNewUtils.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        EventCollector.onViewPreClickedStatic(view);
                        JDReminderNewUtils.openNotificationSettings();
                        jDDialogCreateJdDialogWithStyle2.cancel();
                    }
                });
                jDDialogCreateJdDialogWithStyle2.show();
            } else {
                ToastUtils.shortToast(context, o30.a.field63830);
            }
        }
        return zAreNotificationsEnabled;
    }

    private static void openMiuiSetting(Activity activity) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setClassName("com.android.settings", "com.android.settings.Settings$NotificationFilterActivity");
        intent.addFlags(32768);
        intent.addFlags(268435456);
        intent.putExtra("appName", com.jingdong.jdsdk.res.StringUtil.app_name);
        intent.putExtra("packageName", JdSdk.getInstance().getApplication().getPackageName());
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void openNotificationSettings() {
        Object currentMyActivity = BaseFrameUtil.getInstance().getCurrentMyActivity();
        if (currentMyActivity instanceof Activity) {
            try {
                if (!RomUtil.isMiui() || Build.VERSION.SDK_INT < 26) {
                    Intent intent = new Intent();
                    intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.setData(Uri.parse("package:" + context.getPackageName()));
                    ((Activity) currentMyActivity).startActivity(intent);
                } else {
                    openMiuiSetting((Activity) currentMyActivity);
                }
            } catch (Exception unused) {
                ToastUtils.shortToast(context, o30.a.field63831);
            }
        }
    }

    private static PendingIntent setPendingIntent(long value, int index) {
        Intent intent = new Intent();
        intent.setAction(JD_REMINDER_RECEIVER_ACTION_NAME);
        intent.setFlags(32);
        intent.setClassName(JdSdk.getInstance().getApplication() == null ? ReminderToolUtils.INSTANCE.getDefaultPackageName() : JdSdk.getInstance().getApplication().getPackageName(), "com.jingdong.app.mall.localreminder.JDReminderReceiver");
        intent.putExtra("notificationTime", value);
        intent.putExtra("requestCode", index);
        return PendingIntent.getBroadcast(context, index, intent, Build.VERSION.SDK_INT >= 31 ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 0);
    }

    public static boolean setReminder(JDReminderNewEntity jDReminderNewEntity) {
        return jDReminderNewEntity != null && setReminder(jDReminderNewEntity.getBusinessType(), jDReminderNewEntity.getReminderShowTag(), jDReminderNewEntity.getIdentificationId(), jDReminderNewEntity.getReminderTitle(), jDReminderNewEntity.getReminderImgUrl(), jDReminderNewEntity.getStartTimeMillis(), jDReminderNewEntity.getNotificationTimeMillis(), jDReminderNewEntity.getJump(), jDReminderNewEntity.getExtra(), jDReminderNewEntity.getMore());
    }

    private static void showMiuiAndColorOSInfoToast() {
        if (isColorOS() && isFirstLaunch()) {
            Context context2 = context;
            Toast.makeText(context2, context2.getResources().getString(R.string.jdreminder_oppo_info), 1).show();
        }
        if (isMiui() && isFirstLaunch()) {
            Context context3 = context;
            Toast.makeText(context3, context3.getResources().getString(R.string.jdreminder_xiaomi_info), 1).show();
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x029f  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c8 A[LOOP:0: B:125:0x02c6->B:126:0x02c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[PHI: r23
      0x0089: PHI (r23v2 long) = (r23v0 long), (r23v1 long) binds: [B:34:0x0087, B:37:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x0223 A[Catch: Exception -> 0x021c, TryCatch #3 {Exception -> 0x021c, blocks: (B:89:0x0206, B:92:0x0210, B:94:0x0218, B:99:0x0228, B:101:0x022c, B:98:0x0223), top: B:140:0x0206 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:123:0x029f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:126:0x02c8, please report this as an issue */
    public static boolean setReminder(String text2, String text22, String text3, String text4, String text5, long value, long value12, String text6, String text7, String text8) {
        t90.a aVar;
        String text9;
        String string;
        long value13;
        long preciseTime;
        String text10;
        String text11;
        String text12;
        String text13;
        String text14;
        long value14;
        StringBuilder sb2;
        int index;
        int lastRequestCode;
        String text15;
        String text16;
        if (!isNotificationEnable()) {
            return false;
        }
        int index12 = Build.VERSION.SDK_INT;
        boolean zIsExactAlarmsVersion = isExactAlarmsVersion();
        if (!canScheduleExactAlarms(zIsExactAlarmsVersion)) {
            return false;
        }
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22) || TextUtils.isEmpty(text4) || TextUtils.isEmpty(text6) || value < 0) {
            if (OKLog.D) {
                OKLog.d(TAG, "setReminder, 必选参数错误.");
            }
            JDMtaUtils.onClickWithPageId(context, "Notification_AddSubscribe", JDReminderNewUtils.class.getName(), text2 + "_0", "MyCalendar_Main");
            aVar = t90.a.INSTANCE;
            text9 = "1";
            string = "params error";
            value13 = value12;
        } else {
            String text17 = TextUtils.isEmpty(text5) ? "" : text5;
            String text18 = TextUtils.isEmpty(text8) ? "" : text8;
            long preciseTime2 = getPreciseTime(value);
            if (value12 <= 0) {
                preciseTime = getDefNotificationTimeMillis(text2, text3, preciseTime2);
            } else if ("CALENDAR_ACTIVITY_NEW".equals(text2)) {
                preciseTime = getPreciseTime(value12);
            } else {
                preciseTime = getPreciseTime(value12);
                long value15 = preciseTime2 - preciseTime;
                long value16 = 60000;
                if (value15 < 60000) {
                    preciseTime = preciseTime2 - value16;
                } else {
                    value16 = REMINDER_DURATION_TIME_MAX;
                    if (value15 > REMINDER_DURATION_TIME_MAX) {
                        preciseTime = preciseTime2 - value16;
                    }
                }
            }
            String text19 = (!TextUtils.isEmpty(text7) && ("CALENDAR_ACTIVITY_NEW".equals(text2) || getPreciseTime(Long.parseLong(text7)) <= preciseTime)) ? text7 : "";
            if (OKLog.D) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("setReminder: ");
                sb3.append(String.format("%s, %s, %s, %s, %s, %s, %s, %s, %s, %s", text2, text22, text3, text4, text17, preciseTime2 + "", preciseTime + "", text6, text19, text18));
                OKLog.d(TAG, sb3.toString());
            }
            try {
                ArrayMap<Long, Integer> remindersKeyIdAndRequestCodeByNotificationTime = JDReminderNewTable.getRemindersKeyIdAndRequestCodeByNotificationTime(preciseTime);
                if (remindersKeyIdAndRequestCodeByNotificationTime.getSize() > 0) {
                    lastRequestCode = remindersKeyIdAndRequestCodeByNotificationTime.valueAt(0).intValue();
                    if (OKLog.D) {
                        text15 = "old requestCode: " + lastRequestCode;
                        OKLog.d(TAG, text15);
                    }
                    if (OKLog.E) {
                        OKLog.e(text13, error);
                        OKLog.d(text13, "写入数据库异常, e: " + error.toString());
                    }
                    sb2 = new StringBuilder();
                    for (StackTraceElement stackTraceElement : error.getStackTrace()) {
                        sb2.append(stackTraceElement.toString() + "\\n");
                    }
                    ExceptionReporter.reportNormalRemindErr(sb2.toString());
                    JDMtaUtils.onClickWithPageId(context, text10, JDReminderNewUtils.class.getName(), text12 + text11, text14);
                    t90.a aVar2 = t90.a.INSTANCE;
                    text9 = "2";
                    string = sb2.toString();
                    aVar = aVar2;
                    value13 = value14;
                } else {
                    lastRequestCode = JDReminderNewTable.getLastRequestCode() + 1;
                    if (OKLog.D) {
                        text15 = "new requestCode: " + lastRequestCode;
                        OKLog.d(TAG, text15);
                    }
                    if (OKLog.E) {
                        OKLog.e(text13, error);
                        OKLog.d(text13, "写入数据库异常, e: " + error.toString());
                    }
                    sb2 = new StringBuilder();
                    while (index < r2) {
                        sb2.append(stackTraceElement.toString() + "\\n");
                    }
                    ExceptionReporter.reportNormalRemindErr(sb2.toString());
                    JDMtaUtils.onClickWithPageId(context, text10, JDReminderNewUtils.class.getName(), text12 + text11, text14);
                    t90.a aVar3 = t90.a.INSTANCE;
                    text9 = "2";
                    string = sb2.toString();
                    aVar = aVar3;
                    value13 = value14;
                }
                int index13 = lastRequestCode;
                value14 = preciseTime;
                text11 = "_0";
                try {
                    if (JDReminderNewTable.insertOrUpdate(text2, text22, text3, text4, text17, preciseTime2, value14, System.currentTimeMillis(), text6, text19, text18, index13) == -1) {
                        try {
                            Context context2 = context;
                            String name = JDReminderNewUtils.class.getName();
                            StringBuilder sb4 = new StringBuilder();
                            text12 = text2;
                            try {
                                sb4.append(text12);
                                try {
                                    sb4.append(text11);
                                    text14 = "MyCalendar_Main";
                                    text16 = "Notification_AddSubscribe";
                                    try {
                                        JDMtaUtils.onClickWithPageId(context2, text16, name, sb4.toString(), text14);
                                        return false;
                                    } catch (Exception error11) {
                                        error = error11;
                                        text11 = text11;
                                        text10 = text16;
                                        text13 = TAG;
                                        if (OKLog.E) {
                                            OKLog.e(text13, error);
                                            OKLog.d(text13, "写入数据库异常, e: " + error.toString());
                                        }
                                        sb2 = new StringBuilder();
                                        while (index < r2) {
                                            sb2.append(stackTraceElement.toString() + "\\n");
                                        }
                                        ExceptionReporter.reportNormalRemindErr(sb2.toString());
                                        JDMtaUtils.onClickWithPageId(context, text10, JDReminderNewUtils.class.getName(), text12 + text11, text14);
                                        t90.a aVar4 = t90.a.INSTANCE;
                                        text9 = "2";
                                        string = sb2.toString();
                                        aVar = aVar4;
                                        value13 = value14;
                                        aVar.observeSubscribe(text2, value, value13, text3, text9, string);
                                        return false;
                                    }
                                } catch (Exception error12) {
                                    error = error12;
                                    text14 = "MyCalendar_Main";
                                    text16 = "Notification_AddSubscribe";
                                }
                            } catch (Exception error13) {
                                error = error13;
                                text14 = "MyCalendar_Main";
                                text16 = "Notification_AddSubscribe";
                                text10 = text16;
                                text13 = TAG;
                                if (OKLog.E) {
                                    OKLog.e(text13, error);
                                    OKLog.d(text13, "写入数据库异常, e: " + error.toString());
                                }
                                sb2 = new StringBuilder();
                                while (index < r2) {
                                    sb2.append(stackTraceElement.toString() + "\\n");
                                }
                                ExceptionReporter.reportNormalRemindErr(sb2.toString());
                                JDMtaUtils.onClickWithPageId(context, text10, JDReminderNewUtils.class.getName(), text12 + text11, text14);
                                t90.a aVar5 = t90.a.INSTANCE;
                                text9 = "2";
                                string = sb2.toString();
                                aVar = aVar5;
                                value13 = value14;
                                aVar.observeSubscribe(text2, value, value13, text3, text9, string);
                                return false;
                            }
                        } catch (Exception error14) {
                            error = error14;
                            text12 = text2;
                        }
                    } else {
                        text12 = text2;
                        text14 = "MyCalendar_Main";
                        try {
                            JDGlobalFloatingViewManager.setReminder(text2, text22, text3, text4, text17, value, value14, text6, text19, text18);
                            value14 = value14;
                            try {
                                PendingIntent pendingIntent = setPendingIntent(value14, index13);
                                if (index12 < 31 || !zIsExactAlarmsVersion) {
                                    alarmManager.setExact(0, value14, pendingIntent);
                                } else {
                                    AlarmManager alarmManager2 = alarmManager;
                                    if (alarmManager2.canScheduleExactAlarms()) {
                                        alarmManager.setExact(0, value14, pendingIntent);
                                    } else {
                                        alarmManager2.set(0, value14, pendingIntent);
                                    }
                                }
                                if (OKLog.D) {
                                    String text20 = "已开启新计时器，notificationTimeMillis：" + displayTime(value14) + ", startTime: " + displayTime(preciseTime2);
                                    text13 = TAG;
                                    try {
                                        OKLog.d(text13, text20);
                                    } catch (Exception error15) {
                                        error = error15;
                                        text10 = "Notification_AddSubscribe";
                                    }
                                } else {
                                    text13 = TAG;
                                }
                                try {
                                    JDMtaUtils.onClickWithPageId(context, "Notification_AddSubscribe", JDReminderNewUtils.class.getName(), text12 + "_1", text14);
                                    text10 = "Notification_AddSubscribe";
                                    try {
                                        t90.a.INSTANCE.observeSubscribe(text2, value, value14, text3, "0", "");
                                        return true;
                                    } catch (Exception error16) {
                                        error = error16;
                                    }
                                } catch (Exception error17) {
                                    error = error17;
                                    text10 = "Notification_AddSubscribe";
                                }
                            } catch (Exception error18) {
                                error = error18;
                                text13 = TAG;
                                text10 = "Notification_AddSubscribe";
                                if (OKLog.E) {
                                    OKLog.e(text13, error);
                                    OKLog.d(text13, "写入数据库异常, e: " + error.toString());
                                }
                                sb2 = new StringBuilder();
                                while (index < r2) {
                                    sb2.append(stackTraceElement.toString() + "\\n");
                                }
                                ExceptionReporter.reportNormalRemindErr(sb2.toString());
                                JDMtaUtils.onClickWithPageId(context, text10, JDReminderNewUtils.class.getName(), text12 + text11, text14);
                                t90.a aVar6 = t90.a.INSTANCE;
                                text9 = "2";
                                string = sb2.toString();
                                aVar = aVar6;
                                value13 = value14;
                                aVar.observeSubscribe(text2, value, value13, text3, text9, string);
                                return false;
                            }
                        } catch (Exception error19) {
                            error = error19;
                            value14 = value14;
                        }
                    }
                } catch (Exception error21) {
                    error = error21;
                    text12 = text2;
                    value14 = value14;
                    text13 = TAG;
                    text14 = "MyCalendar_Main";
                    text10 = "Notification_AddSubscribe";
                }
            } catch (Exception error22) {
                error = error22;
                text10 = "Notification_AddSubscribe";
                text11 = "_0";
                text12 = text2;
                text13 = TAG;
                text14 = "MyCalendar_Main";
                value14 = preciseTime;
            }
            if (OKLog.E) {
                OKLog.e(text13, error);
                OKLog.d(text13, "写入数据库异常, e: " + error.toString());
            }
            sb2 = new StringBuilder();
            while (index < r2) {
                sb2.append(stackTraceElement.toString() + "\\n");
            }
            ExceptionReporter.reportNormalRemindErr(sb2.toString());
            JDMtaUtils.onClickWithPageId(context, text10, JDReminderNewUtils.class.getName(), text12 + text11, text14);
            t90.a aVar7 = t90.a.INSTANCE;
            text9 = "2";
            string = sb2.toString();
            aVar = aVar7;
            value13 = value14;
        }
        aVar.observeSubscribe(text2, value, value13, text3, text9, string);
        return false;
    }
}
