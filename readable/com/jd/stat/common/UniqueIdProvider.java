package com.jd.stat.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.jd.taronative.utils.TNConstants;

/**
 * JD Stat 设备唯一 ID / JDKey 提供者（原混淆类 {@code com.jd.stat.common.UniqueIdManager}）。
 *
 * <ConnectivityUtils>JD Stat 的「uniqueId」由多段组成（形如 `-<seg2>-<DeviceInfoChecker.getSECUREReadANDROIDID()>-<SequenceIdGenerator.c()>`），
 * 缓存于 SharedPreferences：
 * <ul>
 *   <li>`cpa_ududud_new`：普通版本；</li>
 *   <li>`cpa_ududud_new_four`：`BatteryVoltageReader.Q().G0()` 为 true 时的新版本；</li>
 *   <li>值均为 Base64(uniqueId)。</li>
 * </ul>
 *
 * <ConnectivityUtils>JDKey：{@code "jidwhzqalpk" + Base64( putUNIQUEID(security.g.field24887) )}。
 *
 * <ConnectivityUtils>可读化说明：原字段 stringField4/stringField5、方法 a~e、AndroidIdFallbackReader(Context)、encryptJDKEY(String) 已语义化。
 */
@SuppressLint({"MissingPermission"})
public class UniqueIdProvider {

    /** 缓存的 uniqueId（原 stringField4）。 */
    private static volatile String cachedUniqueId;

    /** 缓存的商城格式 uniqueId（原 stringField5）。 */
    private static String cachedMallFormatId;

    /** 加密 JDKey（原方法 a）："jidwhzqalpk" + Base64(key)。 */
    public static String encryptJDKEY() {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called getEncryptJDkey");
        try {
            String key = putUNIQUEID(com.jd.stat.security.JdStatGlobalContext.field24887);
            if (TextUtils.isEmpty(key)) {
                return "";
            }
            return "jidwhzqalpk" + Base64.encodeToString(key.getBytes(), 2);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.UniqueId", error.getMessage());
            return "";
        }
    }

    /** 当前使用的缓存 key（原方法 AndroidIdFallbackReader）：新版本或普通版本。 */
    public static String AndroidIdFallbackReader() {
        return com.jd.stat.security.JdStatConfigFacade.getInstance().G0() ? "cpa_ududud_new_four" : "cpa_ududud_new";
    }

    /** 商城格式 uniqueId（原方法 CheatAppDetector）。 */
    public static String CheatAppDetector(Context context) {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called getJDMallFormatUniqueIdInSDK");
        if (!TextUtils.isEmpty(cachedMallFormatId) && cachedMallFormatId.length() > 2) {
            return cachedMallFormatId;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append("-");
        if (!TextUtils.isEmpty("")) {
            sb.append("".replace(TNConstants.COLON, ""));
        }
        String value = sb.toString();
        cachedMallFormatId = value;
        return value;
    }

    /** 实时 uniqueId（原方法 AppInfoUtils）：`-<seg2>-<DeviceInfoChecker.getSECUREReadANDROIDID()>-<SequenceIdGenerator.c()>`。 */
    public static String AppInfoUtils(Context context) {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called getUniqueIdRealTimeInSDK");
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append("-");
        if (!TextUtils.isEmpty("")) {
            sb.append("".replace(TNConstants.COLON, ""));
        }
        sb.append("-");
        sb.append(DeviceInfoChecker.getSECUREReadANDROIDID());
        sb.append("-");
        sb.append(SequenceIdGenerator.c());
        return sb.toString();
    }

    /** 带缓存的 uniqueId（原方法 e）。 */
    public static String putUNIQUEID(Context context) {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called getUniqueIdWithCacheInSDK");
        String value = getJdKey(context);
        return value == null ? "" : value;
    }

    /** 空实现（原方法 encryptJDKEY(Context)）。 */
    public static String encryptJDKEY(Context context) {
        return "";
    }

    /** 获取/生成 JDKey（原私有方法 AndroidIdFallbackReader(Context)）。 */
    private static String getJdKey(Context context) {
        String value;
        boolean migrated = false;
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called getJDKey");
        com.jd.stat.security.JdStatGlobalContext.a(context);
        if (TextUtils.isEmpty(cachedUniqueId)) {
            String stored = com.jd.stat.common.utils.JdStatPrefs.a(AndroidIdFallbackReader(), "");
            boolean useNew = com.jd.stat.security.JdStatConfigFacade.getInstance().G0();
            if (TextUtils.isEmpty(stored) && useNew) {
                stored = com.jd.stat.common.utils.JdStatPrefs.a("cpa_ududud_new", "");
                migrated = true;
            }
            if (!TextUtils.isEmpty(stored)) {
                String decoded = new String(Base64.decode(stored.getBytes(), 2));
                if (migrated && (TextUtils.isEmpty(decoded) || !com.jd.stat.common.utils.JdStatUtils.g(decoded)
                        || decoded.startsWith("null-") || decoded.startsWith("unknown-")
                        || decoded.startsWith("undefined-"))) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.UniqueId", "uuid is wrong.");
                } else {
                    if (migrated) {
                        com.jd.stat.common.utils.JdStatPrefs.c(AndroidIdFallbackReader(), stored);
                    }
                    cachedUniqueId = decoded;
                    com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId",
                            "cachedUniqueIdInSDK assigned new value in  getJDKey");
                }
            }
            String realTime = AppInfoUtils(context);
            if (!TextUtils.isEmpty(realTime)) {
                cachedUniqueId = realTime;
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId",
                        "cachedUniqueIdInSDK assigned new value in  getJDKey2:" + realTime);
                com.jd.stat.common.utils.JdStatPrefs.c(AndroidIdFallbackReader(), Base64.encodeToString(realTime.getBytes(), 2));
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId",
                        "put newid in getJDKey" + realTime);
            }
            return realTime;
        }
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId",
                "cachedUniqueIdInSDK is not empty. " + cachedUniqueId);
        return cachedUniqueId;
    }

    /** 判断缓存 uniqueId 与实时值是否一致（原方法 CheatAppDetector()）。 */
    public static boolean CheatAppDetector() {
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "called isSameUniqueId");
        if (TextUtils.isEmpty(cachedUniqueId)) {
            putUNIQUEID(com.jd.stat.security.JdStatGlobalContext.field24887);
        }
        String realTime = AppInfoUtils(com.jd.stat.security.JdStatGlobalContext.field24887);
        if (!isValidFormat(realTime) && isValidFormat(cachedUniqueId)) {
            return true;
        }
        boolean same = TextUtils.equals(cachedUniqueId, realTime);
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId",
                "cachedUniqueIdInSDK = " + cachedUniqueId + ", getUniqueIdRealTimeInSDK = " + realTime
                        + ", isSame = " + same);
        if (!same) {
            cachedUniqueId = realTime;
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId",
                    "cachedUniqueIdInSDK assigned " + realTime + " in isSameUniqueId");
            if (com.jd.stat.common.utils.JdStatUtils.g(realTime)) {
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueId", "put new id:" + realTime);
                com.jd.stat.common.utils.JdStatPrefs.c(AndroidIdFallbackReader(), Base64.encodeToString(realTime.getBytes(), 2));
            }
        }
        return same;
    }

    /** uniqueId 格式校验（原方法 encryptJDKEY(String)）：至少 4 段且第 3 段非空。 */
    private static boolean isValidFormat(String id) {
        if (TextUtils.isEmpty(id)) {
            return false;
        }
        String[] parts = id.split("-", -1);
        if (parts.length < 4) {
            return false;
        }
        return !TextUtils.isEmpty(parts[2]);
    }
}
