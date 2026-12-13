package com.jd.stat.security;

import com.jd.stat.common.callback.DataCallback;
import org.json.JSONObject;

/**
 * 风控处置桥（原混淆接口 {@code com.jd.stat.security.IJDRiskHandle}，9 行）。
 *
 * <p>宿主 App 实现后通过 `JMA.setJDRiskHandleImpl(impl)` 注入；
 * {@link #onDisposal(JSONObject, DataCallback)} 执行风控处置（如验证码/降级）并异步回调结果。
 */
public interface IJDRiskHandle {

    /** 执行处置（参数 JSON + 异步回调）。 */
    void onDisposal(JSONObject params, DataCallback<JSONObject, JSONObject> callback);
}
