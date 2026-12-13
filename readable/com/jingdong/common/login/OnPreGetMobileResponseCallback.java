package com.jingdong.common.login;

import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/login/OnPreGetMobileResponseCallback.java`
 *
 * <p>模块：登录链路。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface OnPreGetMobileResponseCallback {
    void onFail(JSONObject json2);

    void onSuccess(JSONObject json2);
}
