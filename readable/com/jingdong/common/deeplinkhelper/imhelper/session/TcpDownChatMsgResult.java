package com.jingdong.common.deeplinkhelper.imhelper.session;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.taro.api.module.api.TaroAccessibilityModule;
import java.io.Serializable;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/TcpDownChatMsgResult.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`body`、`chatinfo`、`code`、`content`、`data`、`desc`、`flag`、`mid`、`msg`、`sid`、`subFlag`、`type`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getDesc</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>copy</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TcpDownChatMsgResult extends DDBaseMsg {
    private static final String TAG = "TcpDownChatMsgResult";
    private static final long serialVersionUID = 1;

    @SerializedName("body")
    @Expose
    public Body body;

    public static class Body implements Serializable {
        private static final long serialVersionUID = 1;

        @SerializedName("chatinfo")
        @Expose
        public DDChatInfo chatinfo;

        @SerializedName("code")
        @Expose
        public int code;

        @SerializedName("content")
        @Expose
        public String content;

        @SerializedName("data")
        @Expose
        public DataShuntAndIdentify data;

        @SerializedName("desc")
        @Expose
        public HashMap<String, String> desc;

        @SerializedName("flag")
        @Expose
        public int flag;

        @SerializedName("mid")
        @Expose
        public String mid;

        @SerializedName("msg")
        @Expose
        public String msg;

        @SerializedName("sid")
        @Expose
        public String sid;

        @SerializedName("subFlag")
        @Expose
        public int subFlag;

        @SerializedName("type")
        @Expose
        public String type;

        @SerializedName("venderId")
        @Expose
        public String venderId;

        @SerializedName("waiter")
        @Expose
        public String waiter;

        public static class DataShuntAndIdentify implements Serializable {

            @SerializedName("appId")
            @Expose
            public String appId;

            @SerializedName("appealShowText")
            @Expose
            public String appealShowText;

            @SerializedName("auctionId")
            @Expose
            public String auctionId;

            @SerializedName("auctionType")
            @Expose
            public String auctionType;

            @SerializedName("carrierId")
            @Expose
            public String carrierId;

            @SerializedName("contractNum")
            @Expose
            public String contractNum;

            @SerializedName(TaroAccessibilityModule.Option.DELAY)
            @Expose
            public long delay;

            @SerializedName("fromNickName")
            @Expose
            public String fromNickName;

            @SerializedName("groupId")
            @Expose
            public String groupId;

            @SerializedName("h5Address")
            @Expose
            public String h5Address;

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            @SerializedName("id")
            @Expose
            public String f36386id;

            @SerializedName("message")
            @Expose
            public String message;

            @SerializedName("orderId")
            @Expose
            public String orderId;

            @SerializedName("pid")
            @Expose
            public String pid;

            @SerializedName("sender")
            @Expose
            public DDRedPacketData.Sender sender;

            @SerializedName("state")
            @Expose
            public int state;

            @SerializedName("supplierCode")
            @Expose
            public String supplierCode;

            @SerializedName("title")
            @Expose
            public String title;

            @SerializedName("transferType")
            @Expose
            public int transferType;

            @SerializedName("url")
            @Expose
            public String url;

            @SerializedName("venderId")
            @Expose
            public String venderId;

            @SerializedName("venderName")
            @Expose
            public String venderName;

            @SerializedName("waybillNum")
            @Expose
            public String waybillNum;

            public String toString() {
                return "DataShuntAndIdentify{appId='" + this.appId + "', venderId='" + this.venderId + "', supplierCode='" + this.supplierCode + "', groupId='" + this.groupId + "', url='" + this.url + "', venderName='" + this.venderName + "', message='" + this.message + "', pid='" + this.pid + "', auctionId='" + this.auctionId + "', auctionType='" + this.auctionType + "', orderId='" + this.orderId + "', contractNum='" + this.contractNum + "', appealShowText='" + this.appealShowText + "', h5Address='" + this.h5Address + "', delay=" + this.delay + ", id='" + this.f36386id + "', state=" + this.state + ", title='" + this.title + "', fromNickName='" + this.fromNickName + "', sender=" + this.sender + ", transferType=" + this.transferType + ", carrierId='" + this.carrierId + "', waybillNum='" + this.waybillNum + "'}";
            }
        }

        @Nullable
        public String getDesc() {
            HashMap<String, String> map = this.desc;
            if (map == null || map.isEmpty()) {
                return null;
            }
            String text2 = this.desc.get("zh-CN");
            if (!TextUtils.isEmpty(text2)) {
                return text2;
            }
            try {
                return this.desc.values().iterator().next();
            } catch (Exception unused) {
                return text2;
            }
        }

        public String toString() {
            return "Body{code=" + this.code + ", msg='" + this.msg + "', data=" + this.data + ", mid='" + this.mid + "', venderId='" + this.venderId + "', waiter='" + this.waiter + "', type='" + this.type + "'}";
        }
    }

    public void copy(TcpDownChatMsgResult tcpDownChatMsgResult) {
        this.f36378id = tcpDownChatMsgResult.f36378id;
        this.type = tcpDownChatMsgResult.type;
        this.aid = tcpDownChatMsgResult.aid;
        this.from = tcpDownChatMsgResult.from;
        this.f36377to = tcpDownChatMsgResult.f36377to;
        this.type = tcpDownChatMsgResult.type;
        this.ver = tcpDownChatMsgResult.ver;
        this.datetime = tcpDownChatMsgResult.datetime;
        this.timestamp = tcpDownChatMsgResult.timestamp;
        this.body = tcpDownChatMsgResult.body;
    }

    @Override // com.jingdong.common.deeplinkhelper.imhelper.session.DDBaseMsg, com.jingdong.common.deeplinkhelper.imhelper.session.DDBasePacket
    public String toString() {
        return "TcpDownChatMessageResult [body=" + this.body + ", version=" + this.ver + ", msg_id=" + this.f36378id + ", type=" + this.type + ", from=" + this.from + ", to=" + this.f36377to + ", , aid=" + this.aid + ", datetime=" + this.datetime + ", timestamp=" + this.timestamp + ", data=" + this.body + "]";
    }
}
