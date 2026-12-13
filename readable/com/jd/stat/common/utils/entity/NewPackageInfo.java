package com.jd.stat.common.utils.entity;

import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstrumentationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.Method;

/**
 * 包信息反序列化载体（原混淆类 {@code com.jd.stat.common.utils.entity.NewPackageInfo}，119 行，
 * implements Parcelable）。
 *
 * <p>JD Stat 跨进程读取 PackageInfo 的**精简 Parcelable**：
 * <ul>
 *   <li>字段：packageName（field24588）+ signatures（field24589）；</li>
 *   <li>反序列化（Parcel 构造）：按 Android 内部 PackageInfo 写入顺序逐字段读取并丢弃，
 *       只保留 packageName 与 signatures；</li>
 *   <li>SDK>29 用隐藏 API `Parcel.readString8` / `Parcel.createString8Array`（hiddenapi 绕过），
 *       SKD≤29 用 readString/createStringArray；</li>
 *   <li>{@link #writeToParcel} 空实现（只读载体）。</li>
 * </ul>
 *
 * <p>用途：进程间 Binder 返回 PackageInfo 时，避免依赖 PackageInfo.CREATOR 的版本差异。
 *
 * <p>可读化说明：原字段 field24588/field24589、内部类 a、方法 a/b 已语义化。
 */
public class NewPackageInfo implements Parcelable {

    /** CREATOR（原静态字段）。 */
    public static final Parcelable.Creator<NewPackageInfo> CREATOR =
            new Parcelable.Creator<NewPackageInfo>() {
                @Override
                public NewPackageInfo createFromParcel(Parcel parcel) {
                    return new NewPackageInfo(parcel);
                }

                @Override
                public NewPackageInfo[] newArray(int size) {
                    return new NewPackageInfo[size];
                }
            };

    /** 包名（原 field24588）。 */
    public String packageName;

    /** 签名（原 field24589）。 */
    public Signature[] signatures;

    /** 反序列化（原 protected 构造）。 */
    protected NewPackageInfo(Parcel parcel) {
        Method readString8;
        Method createString8Array;
        try {
            int sdk = Build.VERSION.SDK_INT;
            if (sdk > 29) {
                readString8 = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                        Parcel.class, "readString8", new Class[0]);
                createString8Array = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                        Parcel.class, "createString8Array", new Class[0]);
            } else {
                readString8 = null;
                createString8Array = null;
            }
            this.packageName = readString(parcel, readString8);
            skipStringArray(parcel, createString8Array);
            parcel.readInt();
            if (sdk > 27) {
                parcel.readInt();
            }
            readString(parcel, readString8);
            parcel.readInt();
            parcel.createIntArray();
            readString(parcel, readString8);
            parcel.readInt();
            if (parcel.readInt() != 0) {
                ApplicationInfo.CREATOR.createFromParcel(parcel);
            }
            parcel.readLong();
            parcel.readLong();
            parcel.createIntArray();
            parcel.createTypedArray(ActivityInfo.CREATOR);
            parcel.createTypedArray(ActivityInfo.CREATOR);
            parcel.createTypedArray(ServiceInfo.CREATOR);
            parcel.createTypedArray(ProviderInfo.CREATOR);
            parcel.createTypedArray(InstrumentationInfo.CREATOR);
            parcel.createTypedArray(PermissionInfo.CREATOR);
            skipStringArray(parcel, createString8Array);
            parcel.createIntArray();
            this.signatures = (Signature[]) parcel.createTypedArray(Signature.CREATOR);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("NewPackageInfo",
                    "NewPackageInfo Exception : " + error.getMessage());
        }
    }

    /** 读取字符串数组并丢弃（原方法 a(Parcel,Method)）。 */
    protected void skipStringArray(Parcel parcel, Method method)
            throws Exception {
        if (Build.VERSION.SDK_INT <= 29) {
            parcel.createStringArray();
            return;
        }
        if (method == null) {
            throw new NoSuchMethodException();
        }
        method.setAccessible(true);
        method.invoke(parcel, null);
    }

    /** 读取字符串（原方法 b(Parcel,Method)）。 */
    protected String readString(Parcel parcel, Method method) throws Exception {
        if (Build.VERSION.SDK_INT <= 29) {
            return parcel.readString();
        }
        if (method == null) {
            throw new NoSuchMethodException();
        }
        method.setAccessible(true);
        return (String) method.invoke(parcel, null);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
    }
}
