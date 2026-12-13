package com.jd.stat.common.callback;

/**
 * JDRouter 回调（原混淆接口 {@code com.jd.stat.common.callback.JDRouterCallback}，10 行）。
 *
 * <p>JD Stat 通过 IJDRouter 调用宿主路由（如 JDEdgeAI）时的回调：
 * <ul>
 *   <li>{@link #onComplete()}：无结果完成；</li>
 *   <li>{@link #onComplete(Object)}：带结果完成（端 AI 返回 JSON）；</li>
 *   <li>{@link #onError(int)}：错误码（路由失败/超时）。</li>
 * </ul>
 *
 * <p>被 EdgeAiInvoker（feature.l）的同步推理使用（CountDownLatch + AtomicReference）。
 */
public interface JDRouterCallback {

    /** 无结果完成。 */
    void onComplete();

    /** 带结果完成。 */
    void onComplete(Object result);

    /** 错误。 */
    void onError(int code);
}
