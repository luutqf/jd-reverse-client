package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.facebook.common.util.UriUtil;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jd.aips.verify.tracker.VerifyTracker;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleOption;
import com.jingdong.app.mall.miaosha.MiaoShaPublicConstants;
import java.io.Serializable;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDGroupSessionLogEntity.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`code`、`folding`、`msg`、`res`、`limit`、`sessionType`、`subKind`、`appId`、`avatar`、`del`、`delTimestamp`、`gid`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDGroupSessionLogEntity implements Serializable {

    @SerializedName("code")
    @Expose
    public String code;

    @SerializedName("folding")
    @Expose
    public String folding;

    @SerializedName("msg")
    @Expose
    public String msg;

    @SerializedName(UriUtil.LOCAL_RESOURCE_SCHEME)
    @Expose
    public String res;

    public class Folding implements Serializable {

        @SerializedName("limit")
        @Expose
        public int limit;

        @SerializedName("sessionType")
        @Expose
        public int sessionType;

        @SerializedName("subKind")
        @Expose
        public int subKind;

        public Folding() {
        }
    }

    public static class GroupSessionInfo implements Serializable {

        @SerializedName("appId")
        @Expose
        public String appId;

        @SerializedName("avatar")
        @Expose
        public String avatar;

        @SerializedName("del")
        @Expose
        public String del;

        @SerializedName("delTimestamp")
        @Expose
        public String delTimestamp;

        @SerializedName(MiaoShaPublicConstants.KEY_GID)
        @Expose
        public String gid;

        @SerializedName("groupAvatar")
        @Expose
        public String groupAvatar;

        @SerializedName("groupId")
        @Expose
        public String groupId;

        @SerializedName("groupName")
        @Expose
        public String groupName;

        @SerializedName("isDissolve")
        @Expose
        public String isDissolve;

        @SerializedName("label")
        @Expose
        public String label;

        @SerializedName("lastDelMid")
        @Expose
        public String lastDelMid;

        @SerializedName("lastMid")
        @Expose
        public String lastMid;

        @SerializedName("lastMsg")
        @Expose
        public String lastMsg;

        @SerializedName("lastReadMid")
        @Expose
        public long lastReadMid;
        public transient String message;

        @SerializedName("name")
        @Expose
        public String name;

        @SerializedName("ntype")
        @Expose
        public String ntype;

        @SerializedName("orderId")
        @Expose
        public String orderId;

        @SerializedName("pid")
        @Expose
        public String pid;

        @SerializedName("sessionId")
        @Expose
        public String sessionId;

        @SerializedName("sessionPhase")
        @Expose
        public int sessionPhase;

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

        @SerializedName("subKind")
        @Expose
        public int subKind;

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

        @SerializedName("venderId")
        @Expose
        public String venderId;

        @SerializedName("venderImageUrl")
        @Expose
        public String venderImageUrl;

        @SerializedName("venderName")
        @Expose
        public String venderName;

        @SerializedName("venderNameNew")
        @Expose
        public String venderNameNew;

        @SerializedName("goodShopFlag")
        @Expose
        public String venderQuality;

        @SerializedName("verifyCode")
        @Expose
        public String verifyCode;

        public String toString() {
            return "GroupSessionInfo{sessionId='" + this.sessionId + "', lastMid='" + this.lastMid + "', lastReadMid=" + this.lastReadMid + ", top=" + this.top + ", timestamp=" + this.timestamp + ", topTimestamp='" + this.topTimestamp + "', shield=" + this.shield + ", unreadCount=" + this.unreadCount + ", shieldTimestamp='" + this.shieldTimestamp + "', lastMsg='" + this.lastMsg + "', sessionVer='" + this.sessionVer + "', del='" + this.del + "', delTimestamp='" + this.delTimestamp + "', lastDelMid='" + this.lastDelMid + "', startMid='" + this.startMid + "', sessionType=" + this.sessionType + ", ntype='" + this.ntype + "', gid='" + this.gid + "', groupName='" + this.groupName + "', groupAvatar='" + this.groupAvatar + "', venderId='" + this.venderId + "', avatar='" + this.avatar + "', name='" + this.name + "', appId='" + this.appId + "', venderName='" + this.venderName + "', venderNameNew='" + this.venderNameNew + "', label='" + this.label + "', groupId='" + this.groupId + "', time=" + this.time + ", pid='" + this.pid + "', orderId='" + this.orderId + "', venderImageUrl='" + this.venderImageUrl + "', venderQuality='" + this.venderQuality + "', subKind=" + this.subKind + ", isDissolve='" + this.isDissolve + "', sessionPhase='" + this.sessionPhase + "', verifyCode='" + this.verifyCode + "'}";
        }
    }
}
