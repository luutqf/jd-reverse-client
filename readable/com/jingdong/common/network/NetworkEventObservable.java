package com.jingdong.common.network;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/common/network/NetworkEventObservable.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>notifyObservers</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>registerObserver</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>unregisterObserver</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class NetworkEventObservable {
    private static NetworkEventObservable instance;
    private final Object LOCK = new Object();
    private Set<Observer> mObservers;

    public interface Observer {
        void onNetworkChanged();
    }

    private NetworkEventObservable() {
    }

    public static synchronized NetworkEventObservable getInstance() {
        try {
            if (instance == null) {
                instance = new NetworkEventObservable();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return instance;
    }

    public void notifyObservers() {
        synchronized (this.LOCK) {
            try {
                if (this.mObservers == null) {
                    return;
                }
                Iterator it = new HashSet(this.mObservers).iterator();
                while (it.hasNext()) {
                    try {
                        ((Observer) it.next()).onNetworkChanged();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    public void registerObserver(Observer observer) {
        if (observer == null) {
            return;
        }
        synchronized (this.LOCK) {
            try {
                if (this.mObservers == null) {
                    this.mObservers = new HashSet(1);
                }
                this.mObservers.add(observer);
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    public void unregisterObserver(Observer observer) {
        if (observer == null) {
            return;
        }
        synchronized (this.LOCK) {
            try {
                Set<Observer> set = this.mObservers;
                if (set != null) {
                    set.remove(observer);
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }
}
