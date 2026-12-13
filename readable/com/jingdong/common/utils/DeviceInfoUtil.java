package com.jingdong.common.utils;

import android.app.ActivityManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Debug;
import com.jingdong.common.web.managers.PerformanceManager;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.SDKUtils;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 逆向注释：`com/jingdong/common/utils/DeviceInfoUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCpuInfo</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getIpAddress</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getMemAppUsed</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getMemTotal</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getMemUsed</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getSimId</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isLowMem</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeviceInfoUtil {
    private static final String TAG = "DeviceInfoUtil";

    /* JADX WARN: Code duplicated, block: B:65:0x00cd  */
    public static String getCpuInfo() throws Throwable {
        double d11;
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        Pattern patternCompile = Pattern.compile(" [0-9]+");
        BufferedReader bufferedReader = null;
        int index = 0;
        for (int index12 = 0; index12 < 2; index12++) {
            jArr[index12] = 0;
            jArr2[index12] = 0;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/stat"), 8192);
                int index13 = 0;
                while (true) {
                    try {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null || (index12 != 0 && index13 >= index)) {
                                break;
                            }
                            if (line.toLowerCase().startsWith(PerformanceManager.CUP)) {
                                index13++;
                                Matcher matcher = patternCompile.matcher(line);
                                int index14 = 0;
                                while (matcher.find()) {
                                    try {
                                        long value = Long.parseLong(matcher.group(0).trim());
                                        jArr[index12] = jArr[index12] + value;
                                        if (index14 == 3) {
                                            jArr2[index12] = jArr2[index12] + value;
                                        }
                                        index14++;
                                    } catch (NumberFormatException error11) {
                                        error11.printStackTrace();
                                    }
                                }
                            }
                            if (index12 == 0) {
                                try {
                                    try {
                                        Thread.sleep(50L);
                                    } catch (IOException unused) {
                                        index = index13;
                                        bufferedReader = bufferedReader2;
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException error12) {
                                                error12.printStackTrace();
                                            }
                                        }
                                    }
                                } catch (InterruptedException error13) {
                                    error13.printStackTrace();
                                }
                                index = index13;
                            }
                        } catch (Throwable error2) {
                            error = error2;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException error14) {
                                    error14.printStackTrace();
                                }
                            }
                            throw error;
                        }
                    } catch (IOException unused2) {
                    }
                }
                try {
                    bufferedReader2.close();
                } catch (IOException error15) {
                    error15.printStackTrace();
                }
                bufferedReader = bufferedReader2;
            } catch (IOException unused3) {
            } catch (Throwable error3) {
                error = error3;
            }
        }
        long value12 = jArr[0];
        if (value12 > 0) {
            long value13 = jArr[1];
            if (value13 <= 0 || value12 == value13) {
                d11 = -1.0d;
            } else {
                d11 = (((value13 - jArr2[1]) - (value12 - jArr2[0])) * 1.0d) / (value13 - value12);
            }
        } else {
            d11 = -1.0d;
        }
        return String.valueOf(Math.round(d11 * 100.0d));
    }

    public static String getIpAddress() {
        try {
            List<String> netAddressesForIPv4 = BaseInfo.getNetAddressesForIPv4();
            if (netAddressesForIPv4 == null || netAddressesForIPv4.size() <= 0) {
                return null;
            }
            return netAddressesForIPv4.get(0);
        } catch (Exception error11) {
            Log.d(TAG, error11.getMessage());
            return null;
        }
    }

    public static String getMemAppUsed() {
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            return (memoryInfo.getTotalPss() / 1024) + "";
        } catch (Exception error11) {
            error11.printStackTrace();
            return "";
        }
    }

    public static String getMemTotal() {
        ActivityManager activityManager = (ActivityManager) JdSdk.getInstance().getApplication().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager == null) {
            return "";
        }
        activityManager.getMemoryInfo(memoryInfo);
        return (memoryInfo.totalMem / 1024) + "";
    }

    public static String getMemUsed() {
        ActivityManager activityManager = (ActivityManager) JdSdk.getInstance().getApplication().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager == null) {
            return "";
        }
        activityManager.getMemoryInfo(memoryInfo);
        return ((memoryInfo.totalMem - memoryInfo.availMem) / 1024) + "";
    }

    public static String getSimId() {
        if (!SDKUtils.isSDKVersionMoreThan21()) {
            return BaseInfo.getSimSerialNo();
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            Cursor cursorQuery = JdSdk.getInstance().getApplication().getContentResolver().query(Uri.parse("content://telephony/siminfo"), new String[]{"sim_id", "icc_id"}, "0=0", new String[0], null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("sim_id")) != -1) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("icc_id"));
                        if (sb2.length() > 0) {
                            sb2.append(",");
                        }
                        sb2.append(string);
                        Log.d(TAG, "获取icc_id" + string);
                    }
                }
                cursorQuery.close();
            }
        } catch (Exception unused) {
        }
        return sb2.toString();
    }

    public static String isLowMem() {
        ActivityManager activityManager = (ActivityManager) JdSdk.getInstance().getApplication().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager == null) {
            return "0";
        }
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.lowMemory ? "1" : "0";
    }
}
