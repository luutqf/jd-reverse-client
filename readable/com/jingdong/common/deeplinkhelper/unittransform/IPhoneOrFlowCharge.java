package com.jingdong.common.deeplinkhelper.unittransform;

import android.content.Context;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/unittransform/IPhoneOrFlowCharge.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IPhoneOrFlowCharge {
    void start(Context context, String text, int index);

    void start(Context context, String text, String text2, int index);
}
