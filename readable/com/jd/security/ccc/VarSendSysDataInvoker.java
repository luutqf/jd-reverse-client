package com.jd.security.ccc;

import com.jingdong.jdma.minterface.SysInterfaceParam;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 逆向注释：`com/jd/security/ccc/c0.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>CcErrorCallback</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>b</code></td><td>1</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class VarSendSysDataInvoker {

    /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
    static SysDataSender field23330;

    public static void CcErrorCallback(HashMap<String, String> map) {
        if (ConfigFlagChecker.k()) {
            SysInterfaceParam sysInterfaceParam = new SysInterfaceParam();
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>(map);
            sysInterfaceParam.eventId = "ccc_active_app";
            sysInterfaceParam.map = concurrentHashMap;
            SysDataSender d0Var = field23330;
            if (d0Var != null) {
                d0Var.sendSysData(CcManager.mContext, sysInterfaceParam, map);
            }
        }
    }

    public static void getBBySysDataSender(SysDataSender d0Var) {
        if (field23330 == null) {
            field23330 = d0Var;
        }
    }
}
