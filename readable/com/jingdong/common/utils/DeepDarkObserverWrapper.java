package com.jingdong.common.utils;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.jingdong.sdk.oklog.OKLog;
import java.lang.reflect.Field;

/**
 * 逆向注释：`com/jingdong/common/utils/DeepDarkObserverWrapper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getLiveDataVersion</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onChanged</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepDarkObserverWrapper<T> implements Observer<T> {
    private int lastVersion;
    private LiveData<T> liveData;
    private Observer<T> observer;

    public DeepDarkObserverWrapper(Observer<T> observer, LiveData<T> liveData) {
        this.lastVersion = -1;
        this.observer = observer;
        this.liveData = liveData;
        this.lastVersion = getLiveDataVersion(liveData);
    }

    private int getLiveDataVersion(LiveData<T> liveData) {
        if (OKLog.D) {
            OKLog.d("DeepDarkChangeManager", "liveData=" + liveData);
        }
        if (liveData != null) {
            try {
                Field declaredField = LiveData.class.getDeclaredField("mVersion");
                declaredField.setAccessible(true);
                if (OKLog.D) {
                    OKLog.d("DeepDarkChangeManager", "getLiveDataVersion-" + declaredField.get(liveData));
                }
                return ((Integer) declaredField.get(liveData)).intValue();
            } catch (Exception error11) {
                if (OKLog.E) {
                    OKLog.e("DeepDarkChangeManager", "getLiveDataVersion-" + error11);
                }
            }
        }
        return -1;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(T t11) {
        if (OKLog.D) {
            OKLog.d("DeepDarkChangeManager", "DeepDarkObserverWrapper-onChanged");
        }
        int liveDataVersion = getLiveDataVersion(this.liveData);
        if (OKLog.D) {
            OKLog.d("DeepDarkChangeManager", "onChanged-version=" + liveDataVersion + " lastVersion=" + this.lastVersion);
        }
        if (this.lastVersion >= liveDataVersion) {
            return;
        }
        this.lastVersion = liveDataVersion;
        Observer<T> observer = this.observer;
        if (observer != null) {
            observer.onChanged(t11);
        }
    }
}
