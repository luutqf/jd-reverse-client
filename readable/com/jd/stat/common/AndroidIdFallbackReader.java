package com.jd.stat.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.provider.Settings;
import java.lang.reflect.Field;
import java.util.Map;

/**
 * Android ID 兜底读取（原混淆类 {@code com.jd.stat.common.AndroidIdFallbackReader}，88 行）。
 *
 * <ConnectivityUtils>当常规 `Settings.Secure.getString("android_id")` 不可用时，提供 3 条隐藏 API 路径：
 * <ol>
 *   <li>{@link #getBINDERICONTENTPROVIDER()}：反射 `Settings.Secure.sNameValueCache` → `mValues` Map 直取 android_id
 *       （受 `BatteryVoltageReader.Q().g0()` hiddenApiOpen 控制）；</li>
 *   <li>{@link #getCONTENTRESOLVERCALL(Context)}：ContentResolver.call("content://settings/secure", "GET_secure", "android_id")
 *       （公开 API 兜底）；</li>
 *   <li>{@link #getBINDERICONTENTPROVIDER(Context)}：**Binder 直调** IContentProvider.CALL_TRANSACTION——
 *       反射 acquireProvider("settings") → mRemote Binder → 按 SDK 版本写 Parcel
 *       （31+ 带 AttributionSource；30/29/旧版包名参数不同）→ transact 读 Bundle.value。</li>
 * </ol>
 *
 * <ConnectivityUtils>用途：Android ID 多来源对照（DeviceInfoChecker.c(Context) 的 AndroidId.b 字段）。
 */
public class AndroidIdFallbackReader {

    /** 反射 sNameValueCache.mValues 直取（原方法 getBINDERICONTENTPROVIDER()）。 */
    public static String getBINDERICONTENTPROVIDER() {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().g0()) {
            return "";
        }
        try {
            Field cacheField = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                    Settings.Secure.class, "sNameValueCache");
            cacheField.setAccessible(true);
            Object cache = cacheField.get(null);
            Field valuesField = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                    cache.getClass(), "mValues");
            valuesField.setAccessible(true);
            return (String) ((Map) valuesField.get(cache)).get("android_id");
        } catch (Throwable unused) {
            return "";
        }
    }

    /** ContentResolver.call 兜底（原方法 getCONTENTRESOLVERCALL(Context)）。 */
    public static String getCONTENTRESOLVERCALL(Context context) {
        try {
            return context.getContentResolver()
                    .call(Uri.parse("content://settings/secure"), "GET_secure",
                            "android_id", new Bundle())
                    .getString("value");
        } catch (Exception unused) {
            return "";
        }
    }

    /** Binder 直调 IContentProvider（原方法 getBINDERICONTENTPROVIDER(Context)）。 */
    @SuppressLint({"SoonBlockedPrivateApi"})
    public static String getBINDERICONTENTPROVIDER(Context context) {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().g0()) {
            return "";
        }
        try {
            Class<?> activityThread = Class.forName("android.app.ActivityThread");
            Object thread = activityThread.getMethod("currentActivityThread", null)
                    .invoke(null, null);
            Object provider = activityThread
                    .getMethod("acquireProvider", Context.class, String.class,
                            Integer.TYPE, Boolean.TYPE)
                    .invoke(thread, context, "settings", 0, Boolean.TRUE);
            Field remoteField = provider.getClass().getDeclaredField("mRemote");
            remoteField.setAccessible(true);
            IBinder remote = (IBinder) remoteField.get(provider);
            Parcel data = Parcel.obtain();
            data.writeInterfaceToken("android.content.IContentProvider");
            int sdk = Build.VERSION.SDK_INT;
            if (sdk >= 31) {
                context.getAttributionSource().writeToParcel(data, 0);
                data.writeString("settings");
                data.writeString("GET_secure");
                data.writeString("android_id");
            } else if (sdk == 30) {
                data.writeString(context.getPackageName());
                data.writeString(null);
                data.writeString("settings");
                data.writeString("GET_secure");
                data.writeString("android_id");
            } else if (sdk == 29) {
                data.writeString(context.getPackageName());
                data.writeString("settings");
                data.writeString("GET_secure");
                data.writeString("android_id");
            } else {
                data.writeString(context.getPackageName());
                data.writeString("GET_secure");
                data.writeString("android_id");
            }
            data.writeBundle(Bundle.EMPTY);
            Parcel reply = Parcel.obtain();
            int transaction = ((Integer) com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                    Class.forName("android.content.IContentProvider"), "CALL_TRANSACTION")
                    .get(null)).intValue();
            remote.transact(transaction, data, reply, 0);
            reply.readException();
            Bundle bundle = reply.readBundle();
            reply.recycle();
            data.recycle();
            return bundle.getString("value");
        } catch (Exception unused) {
            return "";
        }
    }
}
