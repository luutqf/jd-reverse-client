package com.jingdong.common.utils;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.jingdong.common.model.datetime.JDDateTimePickerDialog;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/**
 * 逆向注释：`com/jingdong/common/utils/XTimeUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>convertToTimestamp</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getConfig</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isXTime</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>resetServerTimeLastUpdateTime</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>saveConfig</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>updateLocalTimeDiff</code></td><td>2</td></tr>
 * <tr><td>7</td><td>private</td><td><code>updateTime</code></td><td>0</td></tr>
 * <tr><td>8</td><td>private</td><td><code>updateLocalTimeDiff</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class XTimeUtils {
    private static final String LOCAL_TIME_DIFF = "localTimeDiff";
    private static final String REGEX = "-";
    private static final String SAVE_FILE_DIR = "2025KNXTimeFileLocalDir";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int intField5 = 0;
    private static volatile long endTime;
    private static volatile long localTimeDiff;
    private static volatile long serverTimeLastUpdateTime;
    private static volatile long startTime;

    static {
        try {
            if (ProcessUtil.isMainProcess()) {
                localTimeDiff = SharedPreferencesUtil.getSharedPreferences().getLong(LOCAL_TIME_DIFF, 0L);
            }
        } catch (Throwable unused) {
        }
    }

    private static long convertToTimestamp(String text2) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            Date date = simpleDateFormat.parse(text2);
            if (date != null) {
                return date.getTime();
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    private static String getConfig() {
        File[] fileArrListFiles;
        try {
            File file = new File(new File(JdSdk.getInstance().getApplication().getFilesDir(), SAVE_FILE_DIR), "xwy");
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    String name = file2.getName();
                    if (!TextUtils.isEmpty(name) && name.startsWith("1") && file2.isFile()) {
                        return name;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static boolean isXTime() {
        return false;
    }

    public static void resetServerTimeLastUpdateTime() {
        serverTimeLastUpdateTime = 0L;
    }

    public static void saveConfig(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            if (ProcessUtil.isMainProcess()) {
                File file = new File(new File(JdSdk.getInstance().getApplication().getFilesDir(), SAVE_FILE_DIR), "xwy");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isFile()) {
                            file2.delete();
                        }
                    }
                }
                if (TextUtils.isEmpty(text2)) {
                    return;
                }
                File file3 = new File(file, text2.replaceAll(",", REGEX));
                if (file3.exists()) {
                    return;
                }
                file3.createNewFile();
            }
        } catch (Throwable unused) {
        }
    }

    public static void updateLocalTimeDiff(Map<String, String> map) {
        if ((serverTimeLastUpdateTime == 0 || SystemClock.elapsedRealtime() - serverTimeLastUpdateTime > 300000) && map != null && ProcessUtil.isMainProcess()) {
            String text2 = map.get(JDDateTimePickerDialog.SELECT_DATE_MODE);
            if (TextUtils.isEmpty(text2)) {
                text2 = map.get(HttpHeaders.DATE);
            }
            if (updateLocalTimeDiff(text2)) {
                serverTimeLastUpdateTime = SystemClock.elapsedRealtime();
            }
        }
    }

    private static synchronized void updateTime() {
        try {
            try {
                String config = getConfig();
                if (TextUtils.isEmpty(config)) {
                    config = "1767175200-1767198600";
                }
                String[] strArrSplit = config.split(REGEX);
                if (strArrSplit != null && strArrSplit.length == 2) {
                    startTime = Long.parseLong(strArrSplit[0]) * 1000;
                    endTime = Long.parseLong(strArrSplit[1]) * 1000;
                }
            } catch (Throwable error2) {
                throw error2;
            }
        } catch (Exception unused) {
        }
        if (startTime <= 0 || endTime <= 0 || startTime > endTime) {
            startTime = 1767175200000L;
            endTime = 1767198600000L;
        }
    }

    private static synchronized boolean updateLocalTimeDiff(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        long jConvertToTimestamp = convertToTimestamp(text2);
        if (jConvertToTimestamp < 0) {
            return false;
        }
        localTimeDiff = jConvertToTimestamp - System.currentTimeMillis();
        try {
            SharedPreferencesUtil.getSharedPreferences().edit().putLong(LOCAL_TIME_DIFF, localTimeDiff).apply();
        } catch (Throwable unused) {
        }
        return true;
    }
}
