package com.jingdong.common.utils.monitor.core;

import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.performance.TaroNativeExceptionReporter;
import com.jingdong.common.entity.personal.PersonalConstants;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/monitor/core/BaseCoreMonitor.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MODULE_NAME`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>canReport</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>doReport</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>doTNReport</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class BaseCoreMonitor implements ICoreMonitor {

    @NotNull
    private static final String ERROR_CODE = "974";

    @NotNull
    public static final String MODULE_NAME = "jdmine";

    @NotNull
    private static final String TAG = "BaseCoreMonitor";

    @Nullable
    private Map<String, String> mobileConfigCache;

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    @Override // com.jingdong.common.utils.monitor.core.ICoreMonitor
    public boolean canReport() {
        boolean flag;
        if (this.mobileConfigCache == null) {
            Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "coreMonitorSwitch");
            this.mobileConfigCache = configs;
            if (OKLog.D) {
                OKLog.d(TAG, "parseExceptionReportSwitch Config:" + configs);
            }
            Unit unit = Unit.INSTANCE;
        }
        Map<String, String> map = this.mobileConfigCache;
        if (map == null) {
            flag = false;
        } else {
            if (!Intrinsics.areEqual(map.get("switch"), "1")) {
                map = null;
            }
            if (map != null) {
                flag = true;
            } else {
                flag = false;
            }
        }
        if (OKLog.D) {
            OKLog.d(TAG, "canReport:" + flag);
        }
        return flag;
    }

    @Override // com.jingdong.common.utils.monitor.core.ICoreMonitor
    public void doReport(@Nullable HashMap<String, String> dataEx) {
        if (canReport()) {
            HashMap map = new HashMap();
            map.put("errCode", ERROR_CODE);
            map.put("occurTime", ExceptionReporter.getCurrentMicrosecond());
            if (dataEx != null) {
                map.putAll(dataEx);
            }
            if (OKLog.D) {
                OKLog.d(TAG, "report data:" + map);
            }
            ExceptionReporter.sendExceptionData(JdSdk.getInstance().getApplicationContext(), map);
        }
    }

    @Override // com.jingdong.common.utils.monitor.core.ICoreMonitor
    public void doTNReport(@Nullable TaroNativeExceptionReporter.ExceptionInfo data) {
        if (!canReport() || data == null) {
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "report data:" + data);
        }
        TaroNativeExceptionReporter.postMonitor(data);
    }
}
