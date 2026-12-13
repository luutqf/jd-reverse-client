package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDBasePacket.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`SS_FAILED`、`SS_NORMAL`、`SS_SENDING`、`aid`、`f36378id`、`sendLinkProduct`、`type`、`sendState`、`state`、`readed`、`resendTime`、`timeoutMapKey`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDBasePacket implements Serializable {
    public static final int SS_FAILED = 2;
    public static final int SS_NORMAL = 0;
    public static final int SS_SENDING = 1;

    @SerializedName("aid")
    @Expose
    public String aid;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @Expose
    public String f36378id;
    public boolean sendLinkProduct;

    @SerializedName("type")
    @Expose
    public String type;
    public int sendState = 0;
    public int state = 0;
    public int readed = 0;
    public int resendTime = 0;
    public int timeoutMapKey = 0;
    public long timeoutTimestamp = 0;
    public long timeoutDelayTimestamp = 0;
    public boolean needTimeout = true;

    public String toString() {
        return "Packet{id='" + this.f36378id + "', type='" + this.type + "', aid='" + this.aid + "', sendState=" + this.sendState + ", state=" + this.state + ", readed=" + this.readed + ", resendTime=" + this.resendTime + ", timeoutMapKey=" + this.timeoutMapKey + ", timeoutTimestamp=" + this.timeoutTimestamp + ", needTimeout=" + this.needTimeout + ", sendLinkProduct=" + this.sendLinkProduct + '}';
    }
}
