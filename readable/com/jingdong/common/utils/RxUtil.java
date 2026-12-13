package com.jingdong.common.utils;

import com.jingdong.sdk.oklog.OKLog;
import rx.Subscription;
import rx.functions.Action1;

/**
 * 逆向注释：`com/jingdong/common/utils/RxUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>call</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>loggingAction</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>unSubscribeSafely</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class RxUtil {
    private static final Action1<Throwable> LOGGING_ACTION = new Action1<Throwable>() { // from class: com.jingdong.common.utils.RxUtil.1
        @Override // rx.functions.Action1
        public void call(Throwable error2) {
            if (OKLog.D) {
                OKLog.d(RxUtil.TAG, String.format("throwable:%s", error2));
            }
        }
    };
    private static final String TAG = "om.jingdong.common.utils.RxUtil";

    private RxUtil() {
    }

    public static Action1<Throwable> loggingAction() {
        return LOGGING_ACTION;
    }

    public static void unSubscribeSafely(Subscription subscription) {
        if (subscription == null || subscription.isUnsubscribed()) {
            return;
        }
        subscription.unsubscribe();
    }
}
