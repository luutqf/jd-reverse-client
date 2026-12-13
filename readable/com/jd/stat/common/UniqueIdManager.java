package com.jd.stat.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.jd.taronative.utils.TNConstants;

/**
 * 逆向注释：`com/jd/stat/common/b0.java`
 *
 * <ConnectivityUtils>模块：JD Stat 设备环境/工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>AndroidIdFallbackReader</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>CheatAppDetector</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>AppInfoUtils</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>ActivityLifecycleCallbacksDelegate</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>AndroidIdFallbackReader</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>CheatAppDetector</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * </table>
 *
 * <ConnectivityUtils>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UniqueIdManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String stringField4;

    /* JADX INFO: renamed from: AndroidIdFallbackReader, reason: collision with root package name */
    private static String stringField5;

    public static String getAByString() {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called getEncryptJDkey");
        try {
            String strE = ActivityLifecycleCallbacksDelegate(com.jd.stat.security.JdStatGlobalContext.field24887);
            if (TextUtils.isEmpty(strE)) {
                return "";
            }
            return "jidwhzqalpk" + Base64.encodeToString(strE.getBytes(), 2);
        } catch (Exception error11) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.UniqueId", error11.getMessage());
            return "";
        }
    }

    public static String AndroidIdFallbackReader() {
        return com.jd.stat.security.JdStatConfigFacade.getInstance().G0() ? "cpa_ududud_new_four" : "cpa_ududud_new";
    }

    public static String CheatAppDetector(Context context) {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called getJDMallFormatUniqueIdInSDK");
        if (!TextUtils.isEmpty(stringField5) && stringField5.length() > 2) {
            return stringField5;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append("-");
        if (!TextUtils.isEmpty("")) {
            sb2.append("".replace(TNConstants.COLON, ""));
        }
        String string = sb2.toString();
        stringField5 = string;
        return string;
    }

    public static String AppInfoUtils(Context context) {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called getUniqueIdRealTimeInSDK");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append("-");
        if (!TextUtils.isEmpty("")) {
            sb2.append("".replace(TNConstants.COLON, ""));
        }
        sb2.append("-");
        sb2.append(DeviceInfoChecker.getSECUREReadANDROIDID());
        sb2.append("-");
        sb2.append(SequenceIdGenerator.c());
        return sb2.toString();
    }

    public static String ActivityLifecycleCallbacksDelegate(Context context) {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called getUniqueIdWithCacheInSDK");
        String strB = AndroidIdFallbackReader(context);
        return strB == null ? "" : strB;
    }

    public static String getAByString(Context context) {
        return "";
    }

    private static String AndroidIdFallbackReader(Context context) {
        boolean flag;
        StringBuilder sb2;
        String text2;
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called getJDKey");
        com.jd.stat.security.JdStatGlobalContext.a(context);
        if (TextUtils.isEmpty(stringField4)) {
            String strA = com.jd.stat.common.utils.JdStatPrefs.a(AndroidIdFallbackReader(), "");
            boolean zG0 = com.jd.stat.security.JdStatConfigFacade.getInstance().G0();
            if (TextUtils.isEmpty(strA) && zG0) {
                strA = com.jd.stat.common.utils.JdStatPrefs.a("cpa_ududud_new", "");
                flag = true;
            } else {
                flag = false;
            }
            if (!TextUtils.isEmpty(strA)) {
                String text22 = new String(Base64.decode(strA.getBytes(), 2));
                if (flag && (TextUtils.isEmpty(text22) || !com.jd.stat.common.utils.JdStatUtils.g(text22) || text22.startsWith("null-") || text22.startsWith("unknown-") || text22.startsWith("undefined-"))) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.UniqueId", "uuid is wrong.");
                } else {
                    if (flag) {
                        com.jd.stat.common.utils.JdStatPrefs.c(AndroidIdFallbackReader(), strA);
                    }
                    stringField4 = text22;
                    sb2 = new StringBuilder();
                    text2 = "cachedUniqueIdInSDK assigned new value in  getJDKey";
                }
            }
            String strD = AppInfoUtils(context);
            if (!TextUtils.isEmpty(strD)) {
                stringField4 = strD;
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "cachedUniqueIdInSDK assigned new value in  getJDKey2:" + strD);
                com.jd.stat.common.utils.JdStatPrefs.c(AndroidIdFallbackReader(), Base64.encodeToString(strD.getBytes(), 2));
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "put newid in getJDKey" + strD);
            }
            return strD;
        }
        sb2 = new StringBuilder();
        text2 = "cachedUniqueIdInSDK is not empty. ";
        sb2.append(text2);
        sb2.append(stringField4);
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", sb2.toString());
        return stringField4;
    }

    public static boolean CheatAppDetector() {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called isSameUniqueId");
        if (TextUtils.isEmpty(stringField4)) {
            ActivityLifecycleCallbacksDelegate(com.jd.stat.security.JdStatGlobalContext.field24887);
        }
        String strD = AppInfoUtils(com.jd.stat.security.JdStatGlobalContext.field24887);
        if (!getAByString(strD) && getAByString(stringField4)) {
            return true;
        }
        boolean zEquals = TextUtils.equals(stringField4, strD);
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "cachedUniqueIdInSDK = " + stringField4 + ", getUniqueIdRealTimeInSDK = " + strD + ", isSame = " + zEquals);
        if (!zEquals) {
            stringField4 = strD;
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "cachedUniqueIdInSDK assigned " + strD + " in isSameUniqueId");
            if (com.jd.stat.common.utils.JdStatUtils.g(strD)) {
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "put new id:" + strD);
                com.jd.stat.common.utils.JdStatPrefs.c(AndroidIdFallbackReader(), Base64.encodeToString(strD.getBytes(), 2));
            }
        }
        return zEquals;
    }

    private static boolean getAByString(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        String[] strArrSplit = text2.split("-", -1);
        if (strArrSplit.length < 4) {
            return false;
        }
        return !TextUtils.isEmpty(strArrSplit[2]);
    }
}
