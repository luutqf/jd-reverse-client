package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDGroupAtUserInfo.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`app`、`nickname`、`pin`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDGroupAtUserInfo implements Serializable {

    @SerializedName("app")
    @Expose
    public String app;

    @SerializedName("nickname")
    @Expose
    public String nickname;

    @SerializedName("pin")
    @Expose
    public String pin;
}
