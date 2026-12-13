package com.jingdong.common.utils;

import com.jingdong.cleanmvp.common.BaseEvent;

/**
 * 逆向注释：`com/jingdong/common/utils/AddressChangeEvent.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AddressChangeEvent extends BaseEvent {
    public AddressChangeEvent() {
        super("ADDR_CHANGE_TYPE");
    }
}
