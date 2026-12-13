package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jd.aips.verify.tracker.VerifyTracker;
import com.jingdong.app.mall.miaosha.MiaoShaPublicConstants;
import java.io.Serializable;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDBaseMsg.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`action`、`data`、`datetime`、`did`、`from`、`gid`、`lang`、`len`、`local_chat_info`、`mid`、`offline`、`packet`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>doProcess</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>parse</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDBaseMsg extends DDBasePacket implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("action")
    @Expose
    public TcpChatMsgBody.Action action = new TcpChatMsgBody.Action();

    @SerializedName("data")
    @Expose
    public String data;

    @SerializedName("datetime")
    @Expose
    public String datetime;

    @SerializedName("did")
    @Expose
    public String did;

    @SerializedName("from")
    @Expose
    public From from;

    @SerializedName(MiaoShaPublicConstants.KEY_GID)
    @Expose
    public String gid;

    @SerializedName("lang")
    @Expose
    public String lang;

    @SerializedName("len")
    @Expose
    public int len;
    public String local_chat_info;

    @SerializedName("mid")
    @Expose
    public long mid;

    @SerializedName("offline")
    @Expose
    public int offline;
    public transient String packet;

    @SerializedName("readFlag")
    @Expose
    public String readFlag;
    public transient String replyMsgId;
    public transient String replyPacket;

    @SerializedName("revokeFlag")
    @Expose
    public String revokeFlag;

    @SerializedName("template")
    @Expose
    public TcpChatMsgBody.Template template;

    @SerializedName(VerifyTracker.KEY_TIMESTAMP)
    @Expose
    public long timestamp;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    @SerializedName("to")
    @Expose
    public To f36377to;

    @SerializedName("upid")
    @Expose
    public String upid;

    @SerializedName("ver")
    @Expose
    public String ver;

    public static class From implements Serializable {

        @SerializedName("app")
        @Expose
        public String app;

        @SerializedName("art")
        @Expose
        public String art;

        @SerializedName("clientType")
        @Expose
        public String clientType;

        @SerializedName("pin")
        @Expose
        public String pin;

        public String toString() {
            return "From{app='" + this.app + "', pin='" + this.pin + "', clientType='" + this.clientType + "', art='" + this.art + "'}";
        }
    }

    public static class To implements Serializable {

        @SerializedName("app")
        @Expose
        public String app;

        @SerializedName("clientType")
        @Expose
        public String clientType;

        @SerializedName("pin")
        @Expose
        public String pin;

        public String toString() {
            return "To{app='" + this.app + "', pin='" + this.pin + "', clientType='" + this.clientType + "'}";
        }
    }

    public void doProcess() {
    }

    public DDBaseMsg parse(DDBaseMsg dDBaseMsg, Class cls) {
        if (dDBaseMsg != null) {
            this.f36378id = dDBaseMsg.f36378id;
            this.aid = dDBaseMsg.aid;
            this.from = dDBaseMsg.from;
            this.f36377to = dDBaseMsg.f36377to;
            this.type = dDBaseMsg.type;
            this.ver = dDBaseMsg.ver;
            this.len = dDBaseMsg.len;
            this.timestamp = dDBaseMsg.timestamp;
            this.mid = dDBaseMsg.mid;
            this.gid = dDBaseMsg.gid;
            this.lang = dDBaseMsg.lang;
        }
        return this;
    }

    @Override // com.jingdong.common.deeplinkhelper.imhelper.session.DDBasePacket
    public String toString() {
        return "BaseMessage{from=" + this.from + ", to=" + this.f36377to + ", ver='" + this.ver + "', len=" + this.len + ", datetime='" + this.datetime + "', timestamp=" + this.timestamp + ", mid=" + this.mid + ", gid='" + this.gid + "', upid='" + this.upid + "', lang='" + this.lang + "', local_chat_info='" + this.local_chat_info + "', packet='" + this.packet + "'}";
    }
}
