package com.jd.security.ccc;

import android.content.Context;
import com.jd.stat.security.jma.JMA;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.pipeline.LaunchTask;
import com.jingdong.jdma.JDMaInterface;
import com.jingdong.jdma.minterface.SysInterfaceParam;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 逆向注释：`com/jd/security/ccc/CcInitTask.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onError</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onReady</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>sendSysData</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>execute</code></td><td>3</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class CcInitTask implements kb0.g {
    private static final AtomicBoolean hasInitFlag = new AtomicBoolean(false);
    private final BackForegroundListenerDelegate foregroundWatcher = new BackForegroundListenerDelegate();

    public class CcTeeInitCallback implements com.jd.security.ccc.CcErrorCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean atomicBooleanField = new AtomicBoolean(false);

        public CcTeeInitCallback() {
        }

        @Override // com.jd.security.ccc.CcErrorCallback
        public void onError(int index, String text) {
            StringBuilder sb2 = new StringBuilder("cc-init-tee failed: ");
            sb2.append(index);
            sb2.append(" ");
            sb2.append(text);
        }

        @Override // com.jd.security.ccc.CcErrorCallback
        public void onReady() {
            if (this.atomicBooleanField.getAndSet(true)) {
                return;
            }
            LifecycleDispatcher.getLByAppForegroundState(CcInitTask.this.foregroundWatcher);
            VarSendSysDataInvoker.getBBySysDataSender(new d0() { // from class: com.jd.security.ccc.l
                @Override // com.jd.security.ccc.SysDataSender
                public final void sendSysData(Context context, SysInterfaceParam sysInterfaceParam, HashMap map) {
                    JDMaInterface.sendSysData(context, sysInterfaceParam);
                }
            });
            JMA.setCanTouchTee(true);
        }
    }

    @Override // kb0.g
    public void execute(kb0.b bVar, kb0.a aVar, String text) {
        if (hasInitFlag.getAndSet(true)) {
            return;
        }
        Context context = bVar.field61188;
        if (ConfigFlagChecker.getL() && CcManager.isSupported(context)) {
            if (ConfigFlagChecker.getI()) {
                this.foregroundWatcher.a();
            }
            CcManager.initWithConfigAsync(new a(), JDMobileConfig.getInstance().getConfigs("TEE-CC", "config"), context);
        }
    }

    @Override // kb0.g
    public /* bridge */ /* synthetic */ boolean shouldRun(kb0.b bVar, kb0.a aVar) {
        return kb0.f.a(this, bVar, aVar);
    }
}
