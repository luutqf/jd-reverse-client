package com.jd.security.ccc;

import java.util.HashMap;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * 逆向注释：`com/jd/security/ccc/e0.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>CcErrorCallback</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>b</code></td><td>2</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDReportInterfaceReportCustomDataInvoker {
    public static void CcErrorCallback(HashMap<String, String> map) {
        BizMonitorParam bizMonitorParam = new BizMonitorParam();
        bizMonitorParam.bizId = "377";
        bizMonitorParam.eventName = "tee_init_failure";
        bizMonitorParam.page = "";
        JDReportInterface.reportCustomData(CcManager.mContext, bizMonitorParam, map);
    }

    public static void getBByHashMap(HashMap<String, String> map) {
        BizMonitorParam bizMonitorParam = new BizMonitorParam();
        bizMonitorParam.bizId = "201";
        bizMonitorParam.eventName = "tee_init";
        bizMonitorParam.page = "";
        JDReportInterface.reportCustomData(CcManager.mContext, bizMonitorParam, map);
    }
}
