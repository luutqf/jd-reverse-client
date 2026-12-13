package com.jingdong.common.utils;

import android.os.Parcel;
import android.os.Parcelable;
import com.jingdong.jdshare.sdk.ShareConfig;

/**
 * 逆向注释：`com/jingdong/common/utils/ShareCallbackListenerParcel.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CREATOR`、`callbackListenerBinder`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createFromParcel</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>newArray</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>clear</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>describeContents</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getCallbackListener</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getClickCallbackListener</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>writeToParcel</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ShareCallbackListenerParcel implements Parcelable {
    public static final Parcelable.Creator<ShareCallbackListenerParcel> CREATOR = new Parcelable.Creator<ShareCallbackListenerParcel>() { // from class: com.jingdong.common.utils.ShareCallbackListenerParcel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShareCallbackListenerParcel createFromParcel(Parcel parcel) {
            return new ShareCallbackListenerParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShareCallbackListenerParcel[] newArray(int index) {
            return new ShareCallbackListenerParcel[index];
        }
    };
    public ShareCallbackListenerBinder callbackListenerBinder;

    public ShareCallbackListenerParcel(Parcel parcel) {
        try {
            Object value = parcel.readValue(ShareCallbackListenerBinder.class.getClassLoader());
            if (value instanceof ShareCallbackListenerBinder) {
                this.callbackListenerBinder = (ShareCallbackListenerBinder) value;
            }
        } catch (Exception error11) {
            ShareConfig.getMtaImpl().reportKeyShareException("ShareCallbackListenerParcel", "", error11.toString(), "");
        }
    }

    public void clear() {
        try {
            ShareCallbackListenerBinder shareCallbackListenerBinder = this.callbackListenerBinder;
            if (shareCallbackListenerBinder != null) {
                shareCallbackListenerBinder.clear();
                this.callbackListenerBinder = null;
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ShareUtil.CallbackListener getCallbackListener() {
        ShareCallbackListenerBinder shareCallbackListenerBinder = this.callbackListenerBinder;
        if (shareCallbackListenerBinder != null) {
            return shareCallbackListenerBinder.getCallbackListener();
        }
        return null;
    }

    public ShareUtil.ClickCallbackListener getClickCallbackListener() {
        ShareCallbackListenerBinder shareCallbackListenerBinder = this.callbackListenerBinder;
        if (shareCallbackListenerBinder != null) {
            return shareCallbackListenerBinder.getClickCallbackListener();
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int index) {
        ShareCallbackListenerBinder shareCallbackListenerBinder = this.callbackListenerBinder;
        if (shareCallbackListenerBinder != null) {
            parcel.writeValue(shareCallbackListenerBinder);
        }
    }

    public ShareCallbackListenerParcel(ShareCallbackListenerBinder shareCallbackListenerBinder) {
        this.callbackListenerBinder = shareCallbackListenerBinder;
    }
}
