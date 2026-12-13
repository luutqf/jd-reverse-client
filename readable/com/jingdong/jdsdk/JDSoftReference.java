package com.jingdong.jdsdk;

import com.jingdong.sdk.oklog.OKLog;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;

/**
 * 逆向注释：`com/jingdong/jdsdk/JDSoftReference.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getKey</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getTag</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setKey</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setTag</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDSoftReference<T> extends SoftReference<T> {
    private final String TAG;
    private int key;
    private Object tag;

    public JDSoftReference(T t11) {
        super(t11);
        this.TAG = getClass().getSimpleName();
    }

    public int getKey() {
        if (OKLog.D) {
            OKLog.d(this.TAG, "getKey() = " + this.key);
        }
        return this.key;
    }

    public Object getTag() {
        if (OKLog.D) {
            OKLog.d(this.TAG, "getTag() = " + this.tag);
        }
        return this.tag;
    }

    public void setKey(int index) {
        if (OKLog.D) {
            OKLog.d(this.TAG, "setKey() = " + index);
        }
        this.key = index;
    }

    public void setTag(Object obj) {
        if (OKLog.D) {
            OKLog.d(this.TAG, "setTag() = " + obj);
        }
        this.tag = obj;
    }

    public JDSoftReference(T t11, ReferenceQueue<? super T> referenceQueue) {
        super(t11, referenceQueue);
        this.TAG = getClass().getSimpleName();
    }
}
