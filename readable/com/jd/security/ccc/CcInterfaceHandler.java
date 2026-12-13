package com.jd.security.ccc;

import android.content.Context;

/**
 * 逆向注释：`com/jd/security/ccc/z.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface CcInterfaceHandler {
    void CcErrorCallback(CcErrorCallback aVar, String text, Context context);

    void b(CcInvokeCallback ccInvokeCallback, int index, byte[] bytes);

    String c(Context context);

    boolean d(Context context);

    String error(int index, byte[] bytes);

    boolean isInitSuccess();

    void onBackToForeground();
}
