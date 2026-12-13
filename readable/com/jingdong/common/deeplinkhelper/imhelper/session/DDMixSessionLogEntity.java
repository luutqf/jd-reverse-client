package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jd.aips.verify.tracker.VerifyTracker;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleOption;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDMixSessionLogEntity.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`chatSessions`、`code`、`msg`、`sourceChatSessions`、`appId`、`avatar`、`businessType`、`ddSessionExt`、`del`、`delTimestamp`、`jumpLink`、`labelIcons`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDMixSessionLogEntity implements Serializable {

    @SerializedName("chatSessions")
    @Expose
    public ArrayList<MixSessionInfo> chatSessions;

    @SerializedName("code")
    @Expose
    public String code;

    @SerializedName("msg")
    @Expose
    public String msg;

    @SerializedName("sourceChatSessions")
    @Expose
    public ArrayList<MixSessionInfo> sourceChatSessions;

    public static class MixSessionInfo implements Serializable {

        @SerializedName("appId")
        @Expose
        public String appId;

        @SerializedName("avatar")
        @Expose
        public String avatar;
        public int businessType;

        @SerializedName("ddSessionExt")
        @Expose
        public String ddSessionExt;

        @SerializedName("del")
        @Expose
        public String del;

        @SerializedName("delTimestamp")
        @Expose
        public String delTimestamp;

        @SerializedName("jumpLink")
        @Expose
        public String jumpLink;

        @SerializedName("labelIcons")
        @Expose
        public ArrayList<LabelIcon> labelIcons;

        @SerializedName("lastDelMid")
        @Expose
        public String lastDelMid;

        @SerializedName("lastMessage")
        @Expose
        public TcpDownChatMsg lastMessage;

        @SerializedName("lastMid")
        @Expose
        public String lastMid;

        @SerializedName("lastReadMid")
        @Expose
        public long lastReadMid;
        public transient String message;

        @SerializedName("name")
        @Expose
        public String name;

        @SerializedName("sessionAppId")
        @Expose
        public String sessionAppId;

        @SerializedName("sessionId")
        @Expose
        public String sessionId;

        @SerializedName("sessionType")
        @Expose
        public int sessionType;

        @SerializedName("sessionVer")
        @Expose
        public String sessionVer;

        @SerializedName(JDRiskHandleOption.SOURCE_SHIELD)
        @Expose
        public int shield;

        @SerializedName("shieldTimestamp")
        @Expose
        public String shieldTimestamp;

        @SerializedName("startMid")
        @Expose
        public String startMid;

        @SerializedName("time")
        @Expose
        public long time;

        @SerializedName(VerifyTracker.KEY_TIMESTAMP)
        @Expose
        public long timestamp;

        @SerializedName("top")
        @Expose
        public long top;

        @SerializedName("topTimestamp")
        @Expose
        public String topTimestamp;

        @SerializedName("unreadCount")
        @Expose
        public int unreadCount;

        public static class LabelIcon implements Serializable {

            @SerializedName("darkIconUrl")
            @Expose
            public String darkIconUrl;

            @SerializedName("lightIconUrl")
            @Expose
            public String lightIconUrl;
        }

        public String toString() {
            return "MixSessionInfo{sessionId='" + this.sessionId + "', lastMid='" + this.lastMid + "', lastReadMid=" + this.lastReadMid + ", top=" + this.top + ", timestamp=" + this.timestamp + ", topTimestamp='" + this.topTimestamp + "', shield=" + this.shield + ", unreadCount=" + this.unreadCount + ", shieldTimestamp='" + this.shieldTimestamp + "', lastMessage=" + this.lastMessage + ", sessionVer='" + this.sessionVer + "', del='" + this.del + "', delTimestamp='" + this.delTimestamp + "', lastDelMid='" + this.lastDelMid + "', startMid='" + this.startMid + "', sessionType=" + this.sessionType + ", avatar='" + this.avatar + "', name='" + this.name + "', appId='" + this.appId + "', time=" + this.time + ", message='" + this.message + "', businessType=" + this.businessType + ", jumpLink='" + this.jumpLink + "', sessionAppId='" + this.sessionAppId + "', labelIcons=" + this.labelIcons + ", ddSessionExt=" + this.ddSessionExt + '}';
        }
    }
}
