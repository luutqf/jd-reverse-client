package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jingdong.common.utils.UserUtil;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/TcpUpChatMsg.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`body`、`change`、`emotionName`、`localThumbnail`、`localThumbnailHeight`、`localThumbnailWidth`、`localUrl`、`realUid`、`waitForAction`、`waitForActionState`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>copy</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TcpUpChatMsg extends DDBaseUpMessage {
    private static final long serialVersionUID = 1;

    @SerializedName("body")
    @Expose
    public TcpChatMsgBody body;

    @SerializedName("change")
    @Expose
    public Map change;
    public transient String emotionName;
    public transient String localThumbnail;
    public transient int localThumbnailHeight;
    public transient int localThumbnailWidth;
    public transient String localUrl;

    @SerializedName("realUid")
    @Expose
    public DDRealUid realUid;
    public boolean waitForAction = false;
    public transient int waitForActionState;

    public TcpUpChatMsg() {
        DDRealUid dDRealUid = new DDRealUid();
        this.realUid = dDRealUid;
        dDRealUid.fromRealPin = UserUtil.getWJLoginHelper().getPin();
    }

    public void copy(TcpUpChatMsg tcpUpChatMsg) {
        this.f36378id = tcpUpChatMsg.f36378id;
        this.type = tcpUpChatMsg.type;
        this.aid = tcpUpChatMsg.aid;
        this.from = tcpUpChatMsg.from;
        this.f36377to = tcpUpChatMsg.f36377to;
        this.realUid = tcpUpChatMsg.realUid;
        this.type = tcpUpChatMsg.type;
        this.ver = tcpUpChatMsg.ver;
        this.datetime = tcpUpChatMsg.datetime;
        this.timestamp = tcpUpChatMsg.timestamp;
        this.body = tcpUpChatMsg.body;
    }

    @Override // com.jingdong.common.deeplinkhelper.imhelper.session.DDBaseMsg, com.jingdong.common.deeplinkhelper.imhelper.session.DDBasePacket
    public String toString() {
        return "TcpUpAsk{body=" + this.body + ", localThumbnail='" + this.localThumbnail + "', localUrl='" + this.localUrl + "', emotionName='" + this.emotionName + "', waitForAction=" + this.waitForAction + ", waitForActionState=" + this.waitForActionState + ", localThumbnailHeight=" + this.localThumbnailHeight + ", localThumbnailWidth=" + this.localThumbnailWidth + '}';
    }
}
