package com.jd.stat.common.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.telephony.TelephonyManager;
import com.jingdong.manto.sdk.api.IMantoServerRequester;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * SIM 卡状态 IPC 读取（原混淆类 {@code com.jd.stat.common.utils.SimStateIpc}，IPCSimStateUtil）。
 *
 * <p>绕过 TelephonyManager 公开 API，直接调用 ISub/ITelephony 的
 * `getSimStateForSlotIdx` 系列 transaction：
 * <ul>
 *   <li>SDK &lt; 23：`TRANSACTION_getSimStateForSubscriber`；</li>
 *   <li>SDK 23–25：`TRANSACTION_getSimStateForSlotIdx`；</li>
 *   <li>SDK ≥ 26：`TRANSACTION_getSimStateForSlotIndex`（SDK≥34 用 ITelephony，否则 ISub）。</li>
 * </ul>
 *
 * <p>Binder 获取：
 * <ul>
 *   <li>SDK ≤ 29：ServiceManager.getService("isub")；</li>
 *   <li>SDK 30–33：TelephonyManager.getSubscriptionService().mRemote；</li>
 *   <li>SDK ≥ 34：TelephonyFrameworkInitializer 链路。</li>
 * </ul>
 */
public class SimStateIpc {

    /** 获取 transaction code（原方法 AesCipher()）。 */
    private static int getTransactionCode() {
        String className;
        String fieldName;
        int sdk = Build.VERSION.SDK_INT;
        String isub = "com.android.internal.telephony.ISub$Stub";
        if (sdk < 23) {
            fieldName = "TRANSACTION_getSimStateForSubscriber";
            className = isub;
        } else if (sdk < 26) {
            fieldName = "TRANSACTION_getSimStateForSlotIdx";
            className = isub;
        } else {
            className = sdk >= 34
                    ? "com.android.internal.telephony.ITelephony$Stub" : isub;
            fieldName = "TRANSACTION_getSimStateForSlotIndex";
        }
        try {
            Field field = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(Class.forName(className), fieldName);
            field.setAccessible(true);
            return field.getInt(null);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.IPSSU",
                    "IPCSimStateUtil getSimStateCode exception : " + error.getMessage());
            return -1;
        }
    }

    /** 读取指定卡槽 SIM 状态（原方法 AesCipher(Context,int)）。 */
    public static int getSimState(Context context, int slotIndex) {
        try {
            IBinder binder = getTelephonyBinder(context);
            if (binder == null) {
                return -1;
            }
            String interfaceName = Build.VERSION.SDK_INT >= 34
                    ? "com.android.internal.telephony.ITelephony"
                    : "com.android.internal.telephony.ISub";
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            data.writeInterfaceToken(interfaceName);
            data.writeInt(slotIndex);
            int code = getTransactionCode();
            if (code == -1) {
                return -1;
            }
            binder.transact(code, data, reply, 0);
            reply.readException();
            return reply.readInt();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.IPSSU",
                    "IPCSimStateUtil getSimState e : " + error2.getMessage());
            return -1;
        }
    }

    /** 获取 telephony Binder（原方法 AesCipher(Context)）。 */
    @SuppressLint({"BlockedPrivateApi"})
    private static IBinder getTelephonyBinder(Context context) {
        try {
            int sdk = Build.VERSION.SDK_INT;
            if (sdk <= 29) {
                return (IBinder) Class.forName("android.os.ServiceManager")
                        .getDeclaredMethod("getService", String.class)
                        .invoke(null, "isub");
            }
            if (sdk < 34) {
                Method method = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                        ((TelephonyManager) context.getSystemService("phone")).getClass(),
                        "getSubscriptionService", new Class[0]);
                method.setAccessible(true);
                Object service = method.invoke(null, null);
                Field remoteField = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(service.getClass(), "mRemote");
                remoteField.setAccessible(true);
                return (IBinder) remoteField.get(service);
            }
            Method managerMethod = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                    Class.forName("android.telephony.TelephonyFrameworkInitializer"),
                    "getTelephonyServiceManager", new Class[0]);
            managerMethod.setAccessible(true);
            Object manager = managerMethod.invoke(null, null);
            Method registererMethod = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                    manager.getClass(), "getTelephonyServiceRegisterer", new Class[0]);
            registererMethod.setAccessible(true);
            Object registerer = registererMethod.invoke(manager, null);
            Method getMethod = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                    registerer.getClass(), IMantoServerRequester.GET, new Class[0]);
            getMethod.setAccessible(true);
            return (IBinder) getMethod.invoke(registerer, null);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.IPSSU", error.getMessage());
            return null;
        }
    }
}
