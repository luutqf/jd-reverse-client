package com.jd.stat.security;

import android.content.Context;
import com.jd.stat.common.callback.DataCallback;

/**
 * 桥调用工具（原混淆类 {@code com.jd.stat.security.BridgeCall}，28 行）。
 *
 * <p>触发 SDK 初始化/密钥预取（`i.b(context).a(true, callback)`）：
 * 失败回调 `onFailed(-1)`。
 */
public class BridgeCall {

    /** 触发桥调用（原方法 AtMon(Context,DataCallback)）。 */
    public static void AtMon(Context context, DataCallback<Integer, Integer> callback) {
        try {
            com.jd.stat.security.SecuritySoftKeyGetter.b(context).a(true, callback);
        } catch (Throwable error2) {
            if (callback != null) {
                callback.onFailed(-1);
            }
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.Bridge", error2.getMessage());
        }
    }
}
