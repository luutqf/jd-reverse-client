package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDRedPacketData.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`redpacket`、`f36380id`、`sender`、`state`、`title`、`app`、`nickName`、`pin`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setApp</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setNickName</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setPin</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setRedPacketId</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setState</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setTitle</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDRedPacketData implements Serializable {

    @SerializedName("redpacket")
    @Expose
    public RedPacket redpacket;

    public static class DataBuilder {
        private final DDRedPacketData data;

        public DataBuilder() {
            DDRedPacketData dDRedPacketData = new DDRedPacketData();
            this.data = dDRedPacketData;
            RedPacket redPacket = new RedPacket();
            dDRedPacketData.redpacket = redPacket;
            redPacket.sender = new Sender();
        }

        public DDRedPacketData build() {
            return this.data;
        }

        public DataBuilder setApp(String text) {
            this.data.redpacket.sender.app = text;
            return this;
        }

        public DataBuilder setNickName(String text) {
            this.data.redpacket.sender.nickName = text;
            return this;
        }

        public DataBuilder setPin(String text) {
            this.data.redpacket.sender.pin = text;
            return this;
        }

        public DataBuilder setRedPacketId(String text) {
            this.data.redpacket.f36380id = text;
            return this;
        }

        public DataBuilder setState(int index) {
            this.data.redpacket.state = index;
            return this;
        }

        public DataBuilder setTitle(String text) {
            this.data.redpacket.title = text;
            return this;
        }
    }

    public static class RedPacket implements Serializable {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        @SerializedName("id")
        @Expose
        public String f36380id;

        @SerializedName("sender")
        @Expose
        public Sender sender;

        @SerializedName("state")
        @Expose
        public int state;

        @SerializedName("title")
        @Expose
        public String title;
    }

    public static class Sender implements Serializable {

        @SerializedName("app")
        @Expose
        public String app;

        @SerializedName("nickName")
        @Expose
        public String nickName;

        @SerializedName("pin")
        @Expose
        public String pin;
    }
}
