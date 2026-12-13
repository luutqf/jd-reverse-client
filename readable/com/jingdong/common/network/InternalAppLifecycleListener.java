package com.jingdong.common.network;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.jingdong.common.privacy.PrivacyController;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 应用前后台生命周期监听（原混淆类
 * {@code com.jingdong.common.network.InternalAppLifecycleListener}）。
 *
 * <p>通过 LifecycleObserver 监听进程级 ON_START/ON_STOP，转交
 * {@link PrivacyController}：
 * <ul>
 *   <li>{@link #onForeground}（原方法 onForeground）：应用回前台 → PrivacyController.onAppForeground()；</li>
 *   <li>{@link #onBackground}（原方法 onBackground）：应用退后台 → PrivacyController.onAppBackground()。</li>
 * </ul>
 *
 * <p>用途：隐私合规 SDK 需要感知前后台以控制采集时机（前台才允许部分采集）。
 */
public class InternalAppLifecycleListener implements LifecycleObserver {

    /** 应用退到后台（ON_STOP）。 */
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    void onBackground() {
        if (OKLog.D) {
            OKLog.d("LifecycleObserver", "应用退到后台");
        }
        PrivacyController.onAppBackground();
    }

    /** 应用回到前台（ON_START）。 */
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    void onForeground() {
        if (OKLog.D) {
            OKLog.d("LifecycleObserver", "应用回到前台");
        }
        PrivacyController.onAppForeground();
    }
}
