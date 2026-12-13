package com.jingdong.common.utils;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.oklog.OKLog;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;

/**
 * 逆向注释：`com/jingdong/common/utils/ProcessUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCurrentPackageName</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getProcessName</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getProcessNameInternal</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>is64bit</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isABSProcess</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>isArt64bit</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isAttractProcess</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isCrashReportProcess</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isErrorProcess</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isForeground</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isHeapAnalysisProcess</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>isMainProcess</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>isMantoProcess</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isPatchProcess</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isProcess</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isPushProcess</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isSafeBoxProcess</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>isSafeModeProcess</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>isSafeProcess</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>isSunProcess</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>isWatchDogProcess</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>isWidgetProcess</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getProcessName</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ProcessUtil {
    private static final String TAG = "ProcessUtil";
    private static volatile Boolean is64BitStatus;
    private static String processName;

    public static String getCurrentPackageName() {
        return BaseInfo.getAppPackageName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.io.BufferedReader] */
    public static String getProcessName(int index) throws Throwable {
        InputStreamReader inputStreamReader;
        Throwable error2;
        Object r11;
        IOException error11;
        BufferedReader bufferedReader;
        FileNotFoundException error12;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream("/proc/" + index + "/cmdline"));
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        char[] cArr = new char[64];
                        bufferedReader.read(cArr);
                        int index12 = 0;
                        for (int index13 = 0; index13 < 64 && cArr[index13] != 0; index13++) {
                            index12++;
                        }
                        String text2 = new String(cArr, 0, index12);
                        try {
                            inputStreamReader.close();
                        } catch (IOException error13) {
                            OKLog.e(TAG, error13);
                        }
                        try {
                            bufferedReader.close();
                        } catch (IOException unused) {
                        }
                        return text2;
                    } catch (FileNotFoundException error14) {
                        error12 = error14;
                        OKLog.e(TAG, error12);
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException error15) {
                                OKLog.e(TAG, error15);
                            }
                        }
                        if (bufferedReader == null) {
                            return "";
                        }
                        try {
                            bufferedReader.close();
                            return "";
                        } catch (IOException unused2) {
                            return "";
                        }
                    } catch (IOException error16) {
                        error11 = error16;
                        OKLog.e(TAG, error11);
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException error17) {
                                OKLog.e(TAG, error17);
                            }
                        }
                        if (bufferedReader == null) {
                            return "";
                        }
                        bufferedReader.close();
                        return "";
                    }
                } catch (FileNotFoundException error18) {
                    error12 = error18;
                    bufferedReader = null;
                } catch (IOException error19) {
                    error11 = error19;
                    bufferedReader = null;
                } catch (Throwable error3) {
                    error2 = error3;
                    r11 = 0;
                    if (inputStreamReader != null) {
                        try {
                            inputStreamReader.close();
                        } catch (IOException error21) {
                            OKLog.e(TAG, error21);
                        }
                    }
                    if (r11 == 0) {
                        throw error2;
                    }
                    try {
                        r11.close();
                        throw error2;
                    } catch (IOException unused3) {
                        throw error2;
                    }
                }
            } catch (Throwable error4) {
                error2 = error4;
                r11 = index;
            }
        } catch (FileNotFoundException error22) {
            inputStreamReader = null;
            error12 = error22;
            bufferedReader = null;
        } catch (IOException error23) {
            inputStreamReader = null;
            error11 = error23;
            bufferedReader = null;
        } catch (Throwable error5) {
            inputStreamReader = null;
            error2 = error5;
            r11 = 0;
        }
    }

    private static String getProcessNameInternal(Context context) {
        int index;
        String processName2 = Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : "";
        if (!TextUtils.isEmpty(processName2)) {
            return processName2;
        }
        int iMyPid = Process.myPid();
        if (context != null && iMyPid > 0) {
            byte[] bytes = new byte[128];
            FileInputStream fileInputStream = null;
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream("/proc/" + iMyPid + "/cmdline");
                    try {
                        int index12 = fileInputStream2.read(bytes);
                        if (index12 > 0) {
                            while (index < index12) {
                                byte b11 = bytes[index];
                                index = (b11 <= 128 && b11 > 0) ? index + 1 : 0;
                                index12 = index;
                                break;
                            }
                            String text2 = new String(bytes, 0, index12);
                            try {
                                fileInputStream2.close();
                            } catch (Throwable unused) {
                            }
                            return text2;
                        }
                        fileInputStream2.close();
                    } catch (Throwable unused2) {
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return "";
                    }
                } catch (Throwable unused3) {
                }
            } catch (Throwable unused4) {
            }
        }
        return "";
    }

    public static boolean is64bit() {
        if (is64BitStatus == null) {
            is64BitStatus = Boolean.valueOf(Build.VERSION.SDK_INT >= 23 ? Process.is64Bit() : isArt64bit());
        }
        return is64BitStatus.booleanValue();
    }

    public static boolean isABSProcess() {
        return isProcess(getCurrentPackageName() + ":ABSProcess");
    }

    private static boolean isArt64bit() {
        try {
            Class<?> cls = Class.forName("dalvik.system.VMRuntime");
            Method declaredMethod = cls.getDeclaredMethod("getRuntime", null);
            Method declaredMethod2 = cls.getDeclaredMethod("is64Bit", null);
            declaredMethod.setAccessible(true);
            declaredMethod2.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke != null) {
                return ((Boolean) declaredMethod2.invoke(objInvoke, null)).booleanValue();
            }
        } catch (Throwable unused) {
        }
        ApplicationInfo applicationInfo = JdSdk.getInstance().getApplicationContext().getApplicationInfo();
        if (applicationInfo != null && !TextUtils.isEmpty(applicationInfo.nativeLibraryDir)) {
            return applicationInfo.nativeLibraryDir.contains("lib/arm64");
        }
        try {
            Object objInvoke2 = ClassLoader.class.getDeclaredMethod("findLibrary", String.class).invoke(JdSdk.getInstance().getApplicationContext().getClassLoader(), "art");
            if (objInvoke2 != null) {
                return ((String) objInvoke2).contains("lib64");
            }
        } catch (Exception unused2) {
        }
        return JdSdk.getInstance().isArm64Only();
    }

    public static boolean isAttractProcess() {
        return isWidgetProcess() || isABSProcess() || isSunProcess();
    }

    public static boolean isCrashReportProcess() {
        return isProcess(getCurrentPackageName() + ":jdcrashreport");
    }

    public static boolean isErrorProcess() {
        return isProcess(getCurrentPackageName() + ":error");
    }

    public static boolean isForeground() {
        return BackForegroundWatcher.getInstance().isAppForeground();
    }

    public static boolean isHeapAnalysisProcess() {
        return isProcess(getCurrentPackageName() + ":heap_analysis");
    }

    public static boolean isMainProcess() {
        return isProcess(getCurrentPackageName());
    }

    public static boolean isMantoProcess() {
        String strTrim = null;
        try {
            strTrim = getProcessName(JdSdk.getInstance().getApplication());
            if (strTrim == null || strTrim.length() == 0) {
                strTrim = "";
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(strTrim)) {
            strTrim = getProcessName(Process.myPid()).trim();
        }
        if (strTrim != null) {
            return strTrim.contains(":manto");
        }
        return false;
    }

    public static boolean isPatchProcess() {
        return isProcess(getCurrentPackageName() + ":patch");
    }

    public static boolean isProcess(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        String strTrim = null;
        try {
            strTrim = getProcessName(JdSdk.getInstance().getApplication());
            if (strTrim == null || strTrim.length() == 0) {
                strTrim = "";
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(strTrim)) {
            strTrim = getProcessName(Process.myPid()).trim();
        }
        return text2.equals(strTrim);
    }

    public static boolean isPushProcess() {
        if (!isProcess(getCurrentPackageName() + ":jdpush")) {
            if (!isProcess(getCurrentPackageName() + ":pushservice")) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSafeBoxProcess() {
        return isProcess(getCurrentPackageName() + ":SafeBoxApp0");
    }

    public static boolean isSafeModeProcess() {
        return isProcess(getCurrentPackageName() + ":safeMode");
    }

    public static boolean isSafeProcess() {
        return isProcess(getCurrentPackageName() + ":safe");
    }

    public static boolean isSunProcess() {
        return isProcess(getCurrentPackageName() + ":sunReceiver");
    }

    public static boolean isWatchDogProcess() {
        return isProcess(getCurrentPackageName() + ":WatchDogService");
    }

    public static boolean isWidgetProcess() {
        return isProcess(getCurrentPackageName() + ":widgetProcess");
    }

    public static String getProcessName(Context context) {
        String text2 = processName;
        if (text2 != null) {
            return text2;
        }
        String processNameInternal = getProcessNameInternal(context);
        processName = processNameInternal;
        return processNameInternal;
    }
}
