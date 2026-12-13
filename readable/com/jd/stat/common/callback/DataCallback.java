package com.jd.stat.common.callback;

/**
 * 泛型数据回调（原混淆接口 {@code com.jd.stat.common.callback.DataCallback}，8 行）。
 *
 * <p>JD Stat 全链路通用异步回调：
 * <ul>
 *   <li>{@link #onSuccess(Object)}：成功，D 为结果类型；</li>
 *   <li>{@link #onFailed(Object)}：失败，E 为错误类型（如 Integer 错误码 / Throwable / Pair）。</li>
 * </ul>
 *
 * <p>典型实例：
 * <pre>
 * DataCallback&lt;Integer,Throwable&gt;     // endAiReport
 * DataCallback&lt;JSONObject,Integer&gt;    // getInfo
 * DataCallback&lt;byte[],Pair&lt;Integer,String&gt;&gt;  // CC TEE
 * </pre>
 */
public interface DataCallback<D, E> {

    /** 成功回调。 */
    void onSuccess(D data);

    /** 失败回调。 */
    void onFailed(E error);
}
