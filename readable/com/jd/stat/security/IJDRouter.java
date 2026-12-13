package com.jd.stat.security;

import android.content.Context;
import com.jd.stat.common.callback.JDRouterCallback;

/**
 * JDRouter 跳转桥（原混淆接口 {@code com.jd.stat.security.IJDRouter}，17 行）。
 *
 * <p>宿主 App 实现后通过 `JMA.setJdRouterImplementation(impl)` 注入，
 * JD Stat 用于调用端 AI（JDEdgeAI）等路由：
 * <pre>
 * router.to("JDEdgeAI", "inputEventDataByScene")
 *       .putString("sceneId", "traffic_risk")
 *       .extraObject("payload", json)
 *       .callbackListener(callback)
 *       .jump(null);
 * </pre>
 *
 * <p>链式 API：to / putString / extraObject / callbackListener / jump。
 */
public interface IJDRouter {

    /** 设置回调。 */
    IJDRouter callbackListener(JDRouterCallback callback);

    /** 附加对象参数。 */
    IJDRouter extraObject(String key, Object value);

    /** 跳转（context 为空时由实现决定）。 */
    IJDRouter jump(Context context);

    /** 字符串参数。 */
    IJDRouter putString(String key, String value);

    /** 目标模块/方法。 */
    IJDRouter to(String module, String method);
}
