package com.jingdong.common.utils;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * 逆向注释：`com/jingdong/common/utils/AreaCodeSelectListenerParcel.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CREATOR`、`areaCodeSelectListenerBinder`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createFromParcel</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>newArray</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>describeContents</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getAreaCodeSelectListener</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>writeToParcel</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AreaCodeSelectListenerParcel implements Parcelable {
    public static final Parcelable.Creator<AreaCodeSelectListenerParcel> CREATOR = new Parcelable.Creator<AreaCodeSelectListenerParcel>() { // from class: com.jingdong.common.utils.AreaCodeSelectListenerParcel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AreaCodeSelectListenerParcel createFromParcel(Parcel parcel) {
            return new AreaCodeSelectListenerParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AreaCodeSelectListenerParcel[] newArray(int index) {
            return new AreaCodeSelectListenerParcel[index];
        }
    };
    public AreaCodeSelectListenerBinder areaCodeSelectListenerBinder;

    public AreaCodeSelectListenerParcel(Parcel parcel) {
        Object value = parcel.readValue(AreaCodeSelectListenerBinder.class.getClassLoader());
        if (value instanceof AreaCodeSelectListenerBinder) {
            this.areaCodeSelectListenerBinder = (AreaCodeSelectListenerBinder) value;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JDAreaCodeSelectUtil.AreaCodeSelectListener getAreaCodeSelectListener() {
        AreaCodeSelectListenerBinder areaCodeSelectListenerBinder = this.areaCodeSelectListenerBinder;
        if (areaCodeSelectListenerBinder != null) {
            return areaCodeSelectListenerBinder.getAreaCodeSelectListener();
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int index) {
        parcel.writeValue(this.areaCodeSelectListenerBinder);
    }

    public AreaCodeSelectListenerParcel(AreaCodeSelectListenerBinder areaCodeSelectListenerBinder) {
        this.areaCodeSelectListenerBinder = areaCodeSelectListenerBinder;
    }
}
