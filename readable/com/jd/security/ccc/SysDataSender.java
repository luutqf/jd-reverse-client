package com.jd.security.ccc;

import android.content.Context;
import com.jingdong.jdma.minterface.SysInterfaceParam;
import java.util.HashMap;

/**
 * 逆向注释：`com/jd/security/ccc/d0.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface SysDataSender {
    void sendSysData(Context context, SysInterfaceParam sysInterfaceParam, HashMap<String, String> map);
}
