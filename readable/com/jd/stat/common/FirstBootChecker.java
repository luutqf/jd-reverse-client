package com.jd.stat.common;

import android.annotation.SuppressLint;
import android.os.IBinder;
import android.os.Parcel;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.lang.reflect.Field;

/**
 * 首次启动检测（原混淆类 {@code com.jd.stat.common.FirstBootChecker}，58 行）。
 *
 * <ConnectivityUtils>通过 Binder 调用 `android.content.pm.IPackageManager.isFirstBoot`（事务码
 * `TRANSACTION_isFirstBoot`）判断设备是否首次启动：
 * <ol>
 *   <li>取 PackageManager Binder（ServiceManager.getService("package") 或 BaseInfo.getBinder）；</li>
 *   <li>反射读 `IPackageManager$Stub.TRANSACTION_isFirstBoot` 事务码；</li>
 *   <li>Parcel 写入接口名后 transact，读返回 int（非 0 = 首次启动）。</li>
 * </ol>
 *
 * <ConnectivityUtils>用途：设备是否为「刚恢复出厂/新机」——刷机/改机检测维度之一。
 */
public class FirstBootChecker {

    /** 取 PackageManager Binder（原方法 getPACKAGEMANAGERBINDER()）。 */
    private static IBinder getPACKAGEMANAGERBINDER() {
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().j("getBinder")) {
                return (IBinder) Class.forName("android.os.ServiceManager")
                        .getDeclaredMethod("getService", String.class)
                        .invoke(null, "package");
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.FiBo",
                    "BaseInfoApi use! BaseInfo.getBinder");
            return BaseInfo.getBinder("android.os.ServiceManager", "getService",
                    String.class, null, "package", com.jd.stat.security.JdStatConfigFacade.getInstance().h("getBinder"));
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 取事务码（原方法 AndroidIdFallbackReader()）。 */
    @SuppressLint({"SoonBlockedPrivateApi"})
    private static int AndroidIdFallbackReader() {
        try {
            Field field = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                    Class.forName("android.content.pm.IPackageManager$Stub"),
                    "TRANSACTION_isFirstBoot");
            field.setAccessible(true);
            return field.getInt(null);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.FiBo",
                    "FirstBoot getCode exception : " + error2.getMessage());
            return -1;
        }
    }

    /** 是否首次启动（原方法 CheatAppDetector()）。 */
    public static boolean CheatAppDetector() {
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        IBinder binder = getPACKAGEMANAGERBINDER();
        if (binder == null) {
            return false;
        }
        int code = AndroidIdFallbackReader();
        if (code <= 0 || code > 1000) {
            return false;
        }
        data.writeInterfaceToken("android.content.pm.IPackageManager");
        try {
            if (!binder.transact(code, data, reply, 0)) {
                return false;
            }
            reply.readException();
            int firstBoot = reply.readInt();
            data.recycle();
            reply.recycle();
            return firstBoot != 0;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.FiBo",
                    "isFirstBoot RemoteException : " + error.getMessage());
            return false;
        }
    }
}
