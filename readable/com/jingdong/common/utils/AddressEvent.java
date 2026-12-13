package com.jingdong.common.utils;

import com.jingdong.cleanmvp.common.BaseEvent;

/**
 * 逆向注释：`com/jingdong/common/utils/AddressEvent.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TYPE_CHANGE_LBS_ADDRESS_CACHE`、`TYPE_LBS_ADDRESS_DISTANCE_MIGRATION`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AddressEvent extends BaseEvent {
    public static final String TYPE_CHANGE_LBS_ADDRESS_CACHE = "type_change_lbs_address_cache";
    public static final String TYPE_LBS_ADDRESS_DISTANCE_MIGRATION = "type_lbs_address_distance_migration";

    public AddressEvent(String text) {
        super(text);
    }
}
