package com.jingdong.jdsdk.mta;

import com.jingdong.app.mall.init.JDTaskGroup;
import com.jingdong.common.unification.router.config.JDRouterConfig;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/e.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WebViewTransportRunnable implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        JDRouterConfig.register("JDMTAInterfaceModule", "com.jingdong.jdsdk.mta.JDMAJDRouter");
    }
}
