package com.jingdong.common.network;

import android.app.Activity;

/**
 * 请求进度 UI 帮助器（原混淆类 {@code com.jingdong.common.network.HttpUiHelper}，35 行，
 * implements HttpUiBaseHelper）。
 *
 * <p>当请求 `effect=1`（显示进度条）且 effectState=0、且绑定 Activity 时：
 * 创建 {@link DefaultEffectHttpListener} 并注册为请求监听器；根布局为空时使用
 * HttpGroupSetting 的 progressBarRootLayout。
 */
public class HttpUiHelper implements HttpUiBaseHelper {

    /** 尝试附加进度效果（原方法 tryEffect）。 */
    @Override
    public void tryEffect(HttpGroupSetting setting, HttpSetting httpSetting) {
        if (setting == null) {
            return;
        }
        Activity activity = setting.getMyActivity();
        if (httpSetting.getEffect() != 1 || httpSetting.getEffectState() != 0
                || activity == null) {
            return;
        }
        DefaultEffectHttpListener listener = new DefaultEffectHttpListener(httpSetting, activity);
        if (listener.getProgressBarRootLayout() == null) {
            listener.setProgressBarRootLayout(setting.getProgressBarRootLayout());
        }
        httpSetting.setListener(listener);
    }
}
