package com.jd.security.ccc;

import com.jingdong.common.utils.BackForegroundWatcher;

/**
 * 逆向注释：`com/jd/security/ccc/k.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>CcErrorCallback</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isAppForeground</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onBackToForeground</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onForeToBackground</code></td><td>0</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
class BackForegroundListenerDelegate implements BackForegroundWatcher.BackForegroundListener, x {
    public void CcErrorCallback() {
        BackForegroundWatcher.getInstance().registerListener(this);
    }

    @Override // com.jd.security.ccc.AppForegroundState
    public boolean isAppForeground() {
        return BackForegroundWatcher.getInstance().isAppForeground();
    }

    @Override // com.jingdong.common.utils.BackForegroundWatcher.BackForegroundListener
    public void onBackToForeground() {
        LifecycleDispatcher.getI();
    }

    @Override // com.jingdong.common.utils.BackForegroundWatcher.BackForegroundListener
    public void onForeToBackground() {
        LifecycleDispatcher.j();
    }
}
