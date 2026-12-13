package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/TcpDownSendMsgReadAck.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`body`、`msgReadAckBodys`、`datetime`、`f36387id`、`mid`、`sessionId`、`sid`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TcpDownSendMsgReadAck extends DDBaseMsg {
    private static final long serialVersionUID = 1;

    @SerializedName("body")
    @Expose
    public Body body;
    public ArrayList<Body> msgReadAckBodys;

    public static class Body implements Serializable {
        private static final long serialVersionUID = 1;

        @SerializedName("datetime")
        @Expose
        public String datetime;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        @SerializedName("id")
        @Expose
        public String f36387id;

        @SerializedName("mid")
        @Expose
        public String mid;

        @SerializedName("sessionId")
        @Expose
        public String sessionId;

        @SerializedName("sid")
        @Expose
        public String sid;
    }
}
