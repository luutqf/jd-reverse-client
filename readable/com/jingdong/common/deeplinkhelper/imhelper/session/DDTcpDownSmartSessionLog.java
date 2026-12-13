package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleOption;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDTcpDownSmartSessionLog.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`body`、`appId`、`avatar`、`bbtf`、`ddSessionExt`、`groupId`、`jumpInfo`、`label`、`message`、`newUnreadCount`、`orderId`、`pid`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDTcpDownSmartSessionLog implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("body")
    @Expose
    public ArrayList<Item> body;

    public static class Item implements Serializable {
        private static final long serialVersionUID = 1;

        @SerializedName("appId")
        @Expose
        public String appId;

        @SerializedName("avatar")
        @Expose
        public String avatar;

        @SerializedName("bbtf")
        @Expose
        public String bbtf;

        @SerializedName("ddSessionExt")
        @Expose
        public String ddSessionExt;

        @SerializedName("groupId")
        @Expose
        public String groupId;

        @SerializedName("jumpInfo")
        @Expose
        public HashMap<String, Object> jumpInfo;

        @SerializedName("label")
        @Expose
        public String label;
        public transient String message;

        @SerializedName("newUnreadCount")
        @Expose
        public boolean newUnreadCount;

        @SerializedName("orderId")
        @Expose
        public String orderId;

        @SerializedName("pid")
        @Expose
        public String pid;

        @SerializedName("sessionTime")
        @Expose
        public long sessionTime;

        @SerializedName(JDRiskHandleOption.SOURCE_SHIELD)
        @Expose
        public int shield;

        @SerializedName("shieldTimestamp")
        @Expose
        public String shieldTimestamp;

        @SerializedName("time")
        @Expose
        public long time;

        @SerializedName("top")
        @Expose
        public long top;

        @SerializedName("unReadCount")
        @Expose
        public int unReadCount;

        @SerializedName("venderId")
        @Expose
        public String venderId;

        @SerializedName("venderImageUrl")
        @Expose
        public String venderImageUrl;

        @SerializedName("venderLabelIcons")
        @Expose
        public ArrayList<VenderLabelIcon> venderLabelIcons;

        @SerializedName("venderName")
        @Expose
        public String venderName;

        @SerializedName("venderNameNew")
        @Expose
        public String venderNameNew;

        @SerializedName("goodShopFlag")
        @Expose
        public String venderQuality;

        public static class VenderLabelIcon implements Serializable {

            @SerializedName("darkIconUrl")
            @Expose
            public String darkIconUrl;

            @SerializedName("lightIconUrl")
            @Expose
            public String lightIconUrl;
        }

        public String toString() {
            return "Item{appId='" + this.appId + "', venderId='" + this.venderId + "', venderName='" + this.venderName + "', venderNameNew='" + this.venderNameNew + "', avatar='" + this.avatar + "', label='" + this.label + "', groupId='" + this.groupId + "', time=" + this.time + ", sessionTime=" + this.sessionTime + ", pid='" + this.pid + "', orderId='" + this.orderId + "', venderImageUrl='" + this.venderImageUrl + "', venderQuality='" + this.venderQuality + "', top=" + this.top + ", shield=" + this.shield + ", shieldTimestamp='" + this.shieldTimestamp + "', bbtf='" + this.bbtf + "', jumpInfo='" + this.jumpInfo + "', message='" + this.message + "', venderLabelIcons=" + this.venderLabelIcons + '}';
        }
    }

    public String toString() {
        return "down_smart_session_logbody=" + this.body + '}';
    }
}
