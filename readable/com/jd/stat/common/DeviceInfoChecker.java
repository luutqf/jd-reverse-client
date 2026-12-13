package com.jd.stat.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import java.lang.reflect.Method;
import org.json.JSONObject;

/**
 * 设备信息校验器（原混淆类 {@code com.jd.stat.common.DeviceInfoChecker}，113 行）。
 *
 * <ConnectivityUtils>职责：
 * <ul>
 *   <li>{@link #getSECUREReadANDROIDID()}：Android ID（首次缓存，来源标记 {@link #CheatAppDetector()}："1"=缓存命中/"0"=首次采集）；</li>
 *   <li>{@link #getANDROIDID()}：Android ID 优先 BaseInfo、回退 secure 读取；</li>
 *   <li>{@link #AppInfoUtils()}：设备信息 JSON（Mac/Brand/abi/abilist/tags/board/bootloader/bid/display/device/buildInfo/hardware/fingerprint）；</li>
 *   <li>{@link #ActivityLifecycleCallbacksDelegate()}：是否鸿蒙（`com.huawei.system.BuildEx.getOsBrand() == "harmony"`）；</li>
 *   <li>{@link #CheatAppDetector(Context)}：Android ID 多来源对比 JSON。</li>
 * </ul>
 *
 * <ConnectivityUtils>开关约束：`com.jd.stat.security.JdStatGlobalContext.B`（AOP 直读）与 `BatteryVoltageReader.Q().u()`（设备 ID 采集）。
 */
@SuppressLint({"MissingPermission"})
public class DeviceInfoChecker {

    /** Android ID 缓存（原 field24500）。 */
    private static String androidIdCache = null;

    /** secure 等方式读取的 Android ID 缓存（原 field24501）。 */
    private static volatile String secureAndroidId = null;

    /** 来源标记："1"=缓存 / "0"=首次（原 field24502）。 */
    private static String sourceFlag = "1";

    /** 取 Android ID（带来源标记）（原方法 getSECUREReadANDROIDID()）。 */
    public static String getSECUREReadANDROIDID() {
        String value;
        if (!TextUtils.isEmpty(androidIdCache)) {
            value = readAndroidId();
            if (TextUtils.isEmpty(value)) {
                sourceFlag = "1";
            }
            return androidIdCache;
        }
        value = readAndroidId();
        androidIdCache = value;
        sourceFlag = "0";
        return androidIdCache;
    }

    /** 读 Android ID（原私有方法 getANDROIDID()）。 */
    @SuppressLint({"HardwareIds"})
    private static String readAndroidId() {
        if (com.jd.stat.security.JdStatGlobalContext.B) {
            return BaseInfo.getAndroidId();
        }
        if (!TextUtils.isEmpty(secureAndroidId)) {
            return secureAndroidId;
        }
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        if (context == null) {
            context = BaseInfo.getContext();
        }
        if (context == null || !BaseInfo.isAgreedPrivacy()) {
            return "";
        }
        try {
            String value = BaseInfoForThird.getAndroidIdWithAOPBySecure(
                    context.getContentResolver(), "android_id", "com/jd/stat/common/i.b");
            secureAndroidId = value;
            return value;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceInfoChecker", error2);
            return "";
        }
    }

    /** 来源标记（原方法 CheatAppDetector()）。 */
    public static String CheatAppDetector() {
        return sourceFlag;
    }

    /** 设备信息 JSON（原方法 AppInfoUtils()）。 */
    public static JSONObject AppInfoUtils() {
        return new com.jd.stat.common.utils.JsonBuilder().b()
                .a("Mac", "a")
                .a("Brand", "a")
                .a("abi", AbiInfoProvider.getJSONARRAY2(NativeInfo.getProp("ro.product.cpu.abi")))
                .a("abilist", AbiInfoProvider.getJSONARRAY2(NativeInfo.getProp("ro.product.cpu.abilist")))
                .a("abilist32", AbiInfoProvider.getJSONARRAY2(NativeInfo.getProp("ro.product.cpu.abilist32")))
                .a("abilist64", AbiInfoProvider.getJSONARRAY2(NativeInfo.getProp("ro.product.cpu.abilist64")))
                .a("tags", NativeInfo.getProp("ro.build.tags"))
                .a("board", NativeInfo.getProp("ro.product.board"))
                .a("bootloader", NativeInfo.getProp("ro.bootloader"))
                .a("bid", NativeInfo.getProp("ro.build.id"))
                .a("display", "a")
                .a("device", "a")
                .a("buildInfo", com.jd.stat.common.DeviceEnvironmentInfo.getDeviceDescription2())
                .a("hardware", NativeInfo.getProp("ro.hardware"))
                .a("fingerprint", NativeInfo.getProp("ro.build.fingerprint"))
                .a();
    }

    /** 是否鸿蒙（原方法 ActivityLifecycleCallbacksDelegate()）。 */
    public static boolean ActivityLifecycleCallbacksDelegate() {
        try {
            Class<?> buildEx = Class.forName("com.huawei.system.BuildEx");
            Method getOsBrand = buildEx.getMethod("getOsBrand", null);
            getOsBrand.setAccessible(true);
            return "harmony".equals(getOsBrand.invoke(buildEx, null));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceInfoChecker", error2);
            return false;
        }
    }

    /** secure 读取 Android ID（原私有方法 getSECUREReadANDROIDID(Context)）。 */
    private static String getSECUREReadANDROIDID(Context context) {
        try {
            return BaseInfoForThird.getAndroidIdWithAOPBySecure(
                    context.getContentResolver(), "android_id", "com/jd/stat/common/i.a");
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 多来源 Android ID（原方法 getANDROIDID(Context)）。 */
    public static String getANDROIDID(Context context) {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().u()) {
            return "a";
        }
        try {
            String value = com.jd.stat.common.AndroidIdFallbackReader.getBINDERICONTENTPROVIDER(context);
            if (!TextUtils.isEmpty(value)) {
                return value;
            }
            String fallback = com.jd.stat.common.AndroidIdFallbackReader.getBINDERICONTENTPROVIDER();
            return !TextUtils.isEmpty(fallback) ? fallback : com.jd.stat.common.AndroidIdFallbackReader.getCONTENTRESOLVERCALL(context);
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** Android ID 多来源对比 JSON（原方法 CheatAppDetector(Context)）。 */
    public static JSONObject CheatAppDetector(Context context) {
        String androidId = getSECUREReadANDROIDID();
        return new com.jd.stat.common.utils.JsonBuilder().b()
                .a("AndroidId.a", androidId)
                .a("AndroidId.b", getSECUREReadANDROIDID(context))
                .a("DeviceId", "a")
                .a("Brand", BaseInfo.getDeviceBrand())
                .a("androidId", getANDROIDID(context))
                .a();
    }
}
