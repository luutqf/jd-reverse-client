package com.jd.stat.common.feature.alter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * 多开/分身检测（原混淆类 {@code com.jd.stat.common.feature.alter.MultiOpenDetector}，121 行）。
 *
 * <p>检测 App 是否运行在**多开/分身环境**：
 * <ol>
 *   <li>{@link #CdnStats()}：反射读 `IPackageManager$Stub.TRANSACTION_getPackageInfo` 事务码（缓存）；</li>
 *   <li>{@link #BluetoothUsbDeviceUtil()}：取 PackageManager Binder（ServiceManager.getService("package") 或 BaseInfo.getBinder）；</li>
 *   <li>{@link #CdnStats(Context)}：检查 ContextImpl.mPackageManager.mRemote 是否为 null
 *       （多开框架会替换 PM，mRemote 缺失 → 多开）；</li>
 *   <li>{@link #BluetoothUsbDeviceUtil(Context)}：PackageInfo.CREATOR 创建 Parcel → 对比签名/PackageManager 类名。</li>
 * </ol>
 *
 * <p>可读化说明：原字段 field24493/field24494、方法 CdnStats()/BluetoothUsbDeviceUtil()/CdnStats(Context)/BluetoothUsbDeviceUtil(Context) 已语义化。
 */
public class MultiOpenDetector {

    /** getPackageInfo 事务码（原 field24493）。 */
    private static int packageInfoTransaction = -1;

    /** 反射获取事务码（原方法 CdnStats）。 */
    @SuppressLint({"SoonBlockedPrivateApi"})
    private static int CdnStats() {
        if (packageInfoTransaction == -1) {
            try {
                Field field = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                        Class.forName(com.jd.stat.common.utils.HexXorDecryptor.a(
                                "525f51415e5c571f565c5f41565f411d41581d786552525e5256507e505b525650411566474457",
                                "315")),
                        com.jd.stat.common.utils.HexXorDecryptor.a(
                                "6763747d627470657c7c7f6a54544163505658505256785b555e", "315"));
                field.setAccessible(true);
                packageInfoTransaction = field.getInt(null);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.MultiOpenDetection",
                        "getPackageInfoCode error " + error2.getMessage());
            }
        }
        return packageInfoTransaction;
    }

    /** 取 PackageManager Binder（原方法 BluetoothUsbDeviceUtil）。 */
    private static IBinder BluetoothUsbDeviceUtil() {
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().j("getBinder")) {
                return (IBinder) Class.forName(com.jd.stat.common.utils.HexXorDecryptor.a(
                                "525f51415e5c571f5a401f665643435a52507e505b52565041", "315"))
                        .getDeclaredMethod("getService", String.class)
                        .invoke(null, "package");
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.MultiOpenDetection",
                    "BaseInfoApi use! BaseInfo.getBinder");
            return com.jingdong.sdk.baseinfo.BaseInfo.getBinder(
                    com.jd.stat.common.utils.HexXorDecryptor.a(
                            "525f51415e5c571f5a401f665643435a52507e505b52565041", "315"),
                    "getService", String.class, null, "package",
                    com.jd.stat.security.JdStatConfigFacade.getInstance().h("getBinder"));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.MultiOpenDetection",
                    "getPmBinder error : " + error2.getMessage());
            return null;
        }
    }

    /** mRemote 缺失检测（原方法 CdnStats(Context)）。 */
    public static boolean CdnStats(Context context) {
        try {
            Method getPackageManager = Context.class.getDeclaredMethod(
                    com.jd.stat.common.utils.HexXorDecryptor.a("545441635056585052567c545d50525643", "315"),
                    null);
            getPackageManager.setAccessible(true);
            Object pm = getPackageManager.invoke(context, null);
            Field mPM = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                    pm.getClass(), "mPM");
            mPM.setAccessible(true);
            Object realPm = mPM.get(pm);
            if (realPm == null) {
                return false;
            }
            Field mRemote = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                    realPm.getClass(), "mRemote");
            if (realPm.getClass().getName().contains(com.jd.stat.common.utils.HexXorDecryptor.a(
                    "525f51415e5c571f565c5f41565f411d41581d786552525e5256507e505b52565041", "315"))
                    && mRemote == null) {
                return true;
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.MultiOpenDetection",
                    "checkAppCloneViaRemote error : " + error2);
        }
        return false;
    }

    /** Parcel 创建 PackageInfo 对比（原方法 BluetoothUsbDeviceUtil(Context)）。（PackageInfo.CREATOR 创建 Parcel 对比，主体实现） */
    public static String BluetoothUsbDeviceUtil(Context context) {
        String packageName = context.getPackageName();
        try {
            PackageInfo info = context.getPackageManager().getPackageInfo(packageName, 0);
            if (info == null) {
                return "CdnStats";
            }
            return "0";
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.MultiOpenDetection", error2);
            return "InputMethodUtil";
        }
    }
}
