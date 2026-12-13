package com.jingdong.common.network;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.jd.framework.network.filedown.PrivacyController;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * 逆向注释：`com/jingdong/common/network/InternalActivityLifecycleCallbacks.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addDestroyListener</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onActivityCreated</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onActivityDestroyed</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onActivityPaused</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onActivityResumed</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onActivitySaveInstanceState</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onActivityStarted</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onActivityStopped</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>removeDestroyListener</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class InternalActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    public static final String TAG = "JDHttpTookit";
    private final ArrayList<IDestroyListener> destroyListenerList = new ArrayList<>();
    private int activityCount = 0;
    private boolean isForeground = false;

    public interface IDestroyListener {
        boolean isActivityHolder(Activity activity);

        void onDestroy();
    }

    public void addDestroyListener(IDestroyListener iDestroyListener) {
        synchronized (this) {
            this.destroyListenerList.add(iDestroyListener);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (OKLog.D) {
            OKLog.d("JDHttpTookit", "Activity Destroy!");
        }
        try {
            synchronized (this) {
                try {
                    Iterator<IDestroyListener> it = this.destroyListenerList.iterator();
                    while (it.hasNext()) {
                        IDestroyListener next = it.next();
                        if (next.isActivityHolder(activity)) {
                            if (OKLog.D) {
                                OKLog.d("JDHttpTookit", "activity has been hold, then release");
                            }
                            next.onDestroy();
                            if (OKLog.D) {
                                OKLog.d("JDHttpTookit", "release the IDestroyListener");
                            }
                            it.remove();
                        }
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        } catch (Throwable unused) {
        }
        if (JDHttpTookit.getEngine().getGuardVerifyPlugin() != null) {
            JDHttpTookit.getEngine().getGuardVerifyPlugin().onActivityDestroyed(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int index = this.activityCount + 1;
        this.activityCount = index;
        if (this.isForeground || index <= 0) {
            return;
        }
        this.isForeground = true;
        PrivacyController.onAppForeground();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int index = this.activityCount - 1;
        this.activityCount = index;
        if (!this.isForeground || index > 0) {
            return;
        }
        this.isForeground = false;
        PrivacyController.onAppBackground();
    }

    public void removeDestroyListener(IDestroyListener iDestroyListener) {
        synchronized (this) {
            if (iDestroyListener != null) {
                try {
                    this.destroyListenerList.remove(iDestroyListener);
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
    }
}
