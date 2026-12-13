package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.fastjson.JSONReader;
import com.jd.framework.json.TypeToken;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import java.io.StringReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkArMakeupHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`EXTRA_AREA`、`EXTRA_ARMAKEUP_DATA`、`EXTRA_SKU_ID`、`CREATOR`、`alpha`、`colorNum`、`colorValue`、`glossiness`、`imgUrl`、`name`、`sku`、`color`。
 *
 * <h3>成员方法（12 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createFromParcel</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>newArray</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>describeContents</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>writeToParcel</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>callBundleMethod</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>cleanCache</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>isBundleSwitchOpen</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>preload</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startArMakeup</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startArMakeup</code></td><td>4</td></tr>
 * <tr><td>11</td><td>public</td><td><code>startArMakeup</code></td><td>5</td></tr>
 * <tr><td>12</td><td>public</td><td><code>startArMakeup</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkArMakeupHelper {
    public static final String EXTRA_AREA = "area";
    public static final String EXTRA_ARMAKEUP_DATA = "arMakeupData";
    public static final String EXTRA_SKU_ID = "skuId";
    private static final String TAG = "DeepLinkArMakeupHelper";

    public static class ArMakeupColor implements Parcelable {
        public static final Parcelable.Creator<ArMakeupColor> CREATOR = new Parcelable.Creator<ArMakeupColor>() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkArMakeupHelper.ArMakeupColor.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ArMakeupColor createFromParcel(Parcel parcel) {
                return new ArMakeupColor(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ArMakeupColor[] newArray(int index) {
                return new ArMakeupColor[index];
            }
        };
        public int alpha;
        public String colorNum;
        public String colorValue;
        public int glossiness;
        public String imgUrl;
        public String name;
        public long sku;

        public ArMakeupColor() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int index) {
            parcel.writeLong(this.sku);
            parcel.writeString(this.name);
            parcel.writeString(this.colorNum);
            parcel.writeString(this.colorValue);
            parcel.writeInt(this.alpha);
            parcel.writeInt(this.glossiness);
            parcel.writeString(this.imgUrl);
        }

        public ArMakeupColor(long value, String text, String text2, String text3, int index, int index12, String text4) {
            this.sku = value;
            this.name = text;
            this.colorNum = text2;
            this.colorValue = text3;
            this.alpha = index;
            this.glossiness = index12;
            this.imgUrl = text4;
        }

        public ArMakeupColor(Parcel parcel) {
            this.sku = parcel.readLong();
            this.name = parcel.readString();
            this.colorNum = parcel.readString();
            this.colorValue = parcel.readString();
            this.alpha = parcel.readInt();
            this.glossiness = parcel.readInt();
            this.imgUrl = parcel.readString();
        }
    }

    public static class ArMakeupData implements Parcelable {
        public static final Parcelable.Creator<ArMakeupData> CREATOR = new Parcelable.Creator<ArMakeupData>() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkArMakeupHelper.ArMakeupData.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ArMakeupData createFromParcel(Parcel parcel) {
                return new ArMakeupData(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ArMakeupData[] newArray(int index) {
                return new ArMakeupData[index];
            }
        };
        public String color;
        public ArrayList<ArMakeupColor> colors;

        public ArMakeupData() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int index) {
            parcel.writeString(this.color);
            parcel.writeTypedList(this.colors);
        }

        public ArMakeupData(Parcel parcel) {
            this.color = parcel.readString();
            this.colors = parcel.createTypedArrayList(ArMakeupColor.CREATOR);
        }

        public ArMakeupData(String text, ArrayList<ArMakeupColor> arrayList) {
            this.color = text;
            this.colors = arrayList;
        }
    }

    public static void callBundleMethod(String text, Class[] clsArr, Object[] objArr) {
        if (!isBundleSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-armakeup switch is close ");
                return;
            }
            return;
        }
        try {
            Class<?> clsLoadClass = JdSdk.getInstance().getApplication().getClassLoader().loadClass("com.jd.lib.armakeup.PublicInterface");
            if (OKLog.D) {
                OKLog.d(TAG, "clz=====" + clsLoadClass);
            }
            if (clsLoadClass == null) {
                return;
            }
            try {
                Method declaredMethod = clsArr != null ? clsLoadClass.getDeclaredMethod(text, clsArr) : clsLoadClass.getDeclaredMethod(text, null);
                if (OKLog.D) {
                    OKLog.d(TAG, "method=====" + declaredMethod);
                }
                if (declaredMethod == null) {
                    return;
                }
                declaredMethod.invoke(null, objArr);
            } catch (NoSuchMethodException error11) {
                error = error11;
                if (!OKLog.D) {
                    return;
                }
                OKLog.e(TAG, error);
            } catch (InvocationTargetException error12) {
                error = error12;
                if (!OKLog.D) {
                    return;
                }
                OKLog.e(TAG, error);
            }
        } catch (ClassNotFoundException error13) {
            error = error13;
            if (!OKLog.D) {
                return;
            }
            OKLog.e(TAG, error);
        } catch (IllegalAccessException error14) {
            error = error14;
            if (!OKLog.D) {
                return;
            }
            OKLog.e(TAG, error);
        }
    }

    public static void cleanCache(Context context) {
        callBundleMethod("cleanCache", new Class[]{Context.class}, new Object[]{context});
    }

    private static boolean isBundleSwitchOpen() {
        return true;
    }

    public static void preload(Context context) {
        callBundleMethod("preload", new Class[]{Context.class}, new Object[]{context});
    }

    public static void startArMakeup(Context context, long value, String text) {
        startArMakeup(context, value, text, "");
    }

    public static void startArMakeup(Context context, long value, String text, String text2) {
        try {
            ArMakeupData arMakeupData = (ArMakeupData) new JSONReader(new StringReader(text)).readObject(new TypeToken<ArMakeupData>() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkArMakeupHelper.1
            }.getType());
            startArMakeup(context, value, arMakeupData.color, arMakeupData.colors, text2);
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d(TAG, "start bundle-armakeup error : " + error11.getMessage());
            }
            OKLog.e(TAG, error11);
        }
    }

    public static void startArMakeup(Context context, long value, String text, ArrayList<ArMakeupColor> arrayList, String text2) {
        if (context == null || arrayList == null || arrayList.size() == 0) {
            if (OKLog.D) {
                OKLog.d(TAG, "start bundle-armakeup error : param is null");
            }
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("skuId", value);
            bundle.putString("area", text2);
            bundle.putParcelable(EXTRA_ARMAKEUP_DATA, new ArMakeupData(text, arrayList));
            startArMakeup(context, bundle);
        }
    }

    public static void startArMakeup(Context context, Bundle bundle) {
        if (OKLog.D) {
            OKLog.d(TAG, "start bundle-armakeup");
        }
        DeepLinkCommonHelper.startActivityDirect(context, "armakeupactivity", bundle);
    }
}
