package com.jd.stat.common.callback;

/**
 * JMA appid 校验回调（原混淆接口 {@code com.jd.stat.common.callback.JmaCallback}，6 行）。
 *
 * <p>{@link #onCheckAppIdResult(String)}：返回 appid 校验结果字符串。
 * 用于 JD Stat 初始化时校验 appid/密钥是否合法。
 */
public interface JmaCallback {

    /** appid 校验结果。 */
    void onCheckAppIdResult(String result);
}
