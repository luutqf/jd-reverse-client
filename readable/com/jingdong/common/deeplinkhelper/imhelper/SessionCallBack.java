package com.jingdong.common.deeplinkhelper.imhelper;

import com.jingdong.common.unification.router.CallBackWithReturnListener;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/SessionCallBack.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface SessionCallBack extends CallBackWithReturnListener {
    void onError(String text, String text2);

    void success();
}
