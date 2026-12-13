package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jd.aips.verify.tracker.VerifyTracker;
import java.io.Serializable;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDReply.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`mid`、`msgId`、`oriMsgId`、`replyContent`、`root`、`timestamp`、`uid`、`app`、`nickname`、`pin`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDReply implements Serializable {

    @SerializedName("mid")
    @Expose
    public long mid;

    @SerializedName("msgId")
    @Expose
    public String msgId;
    public transient String oriMsgId;
    public transient String replyContent;

    @SerializedName("root")
    @Expose
    public long root;

    @SerializedName(VerifyTracker.KEY_TIMESTAMP)
    @Expose
    public long timestamp;

    @SerializedName("uid")
    @Expose
    public Uid uid;

    public static class Uid implements Serializable {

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
}
