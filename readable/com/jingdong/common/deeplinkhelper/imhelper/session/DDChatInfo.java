package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.icssdk.AiGuideKeys;
import java.io.Serializable;
import tv.danmaku.ijk.media.ext.report.ReportConstant;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDChatInfo.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`activityId`、`bbtf`、`botId`、`bworktable`、`ddSessionType`、`desc`、`emoticonMark`、`emoticonName`、`entityMap`、`entry`、`extRelativeId`、`goodsbbtf`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDChatInfo implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("activityId")
    @Expose
    public String activityId;

    @SerializedName("bbtf")
    @Expose
    public String bbtf;

    @SerializedName("botId")
    @Expose
    public String botId;

    @SerializedName("bworktable")
    @Expose
    public boolean bworktable;

    @SerializedName("ddSessionType")
    @Expose
    public String ddSessionType;

    @SerializedName("desc")
    @Expose
    public Desc desc;

    @SerializedName("emoticonMark")
    @Expose
    public String emoticonMark;

    @SerializedName("emoticonName")
    public String emoticonName;

    @SerializedName("entityMap")
    @Expose
    public String entityMap;

    @SerializedName(AiGuideKeys.KEY_ENTRY)
    @Expose
    public String entry;

    @SerializedName("extRelativeId")
    @Expose
    public String extRelativeId;

    @SerializedName("goodsbbtf")
    @Expose
    public String goodsbbtf;

    @SerializedName("groupId")
    @Expose
    public String groupId;

    @SerializedName("jimiMessageActionCode")
    @Expose
    public String jimiMessageActionCode;

    @SerializedName("llmRelativeId")
    @Expose
    public String llmRelativeId;

    @SerializedName("orderId")
    @Expose
    public String orderId;

    @SerializedName("pid")
    @Expose
    public String pid;

    @SerializedName("proVer")
    @Expose
    public String proVer;

    @SerializedName("secondOperation")
    @Expose
    public String secondOperation;

    @SerializedName("secondOperationFromType")
    @Expose
    public String secondOperationFromType;

    @SerializedName("sessionAvatar")
    @Expose
    public String sessionAvatar;

    @SerializedName("sessionName")
    @Expose
    public String sessionName;

    @SerializedName("sid")
    @Expose
    public String sid;

    @SerializedName("skillGroupText")
    @Expose
    public String skillGroupText;

    @SerializedName("templateName")
    @Expose
    public String templateName;

    @SerializedName("thumbs")
    @Expose
    public String thumbs;

    @SerializedName("venderId")
    @Expose
    public String venderId;

    @SerializedName("distinguishPersonJimi")
    @Expose
    public int distinguishPersonJimi = 2;

    @SerializedName("verification")
    public String verification = "slide";

    public static class Desc implements Serializable {

        @SerializedName("zh-CN")
        @Expose
        public String zhCN;
    }

    public static class EntityMap implements Serializable {
        public static int TYPE_ORDER = 1;
        public static int TYPE_PHONE = 4;
        public static int TYPE_PRODUCT = 3;
        public static int TYPE_SERVICE = 2;

        @SerializedName(ReportConstant.PlayStatus.END_POSITION)
        @Expose
        public int endPosition;

        @SerializedName("name")
        @Expose
        public String name;

        @SerializedName("startPosition")
        @Expose
        public int startPosition;

        @SerializedName("type")
        @Expose
        public int type;

        @SerializedName("value")
        @Expose
        public String value;

        public String toString() {
            return "Ext{type='" + this.type + "'value='" + this.value + "'name='" + this.name + "'startPosition='" + this.startPosition + "'endPosition='" + this.endPosition + "'}";
        }
    }

    public static class Thumbs implements Serializable {

        @SerializedName("down")
        @Expose
        public ThumbsData down;

        /* JADX INFO: renamed from: up, reason: collision with root package name */
        @SerializedName(TNConstants.UP)
        @Expose
        public ThumbsData f36379up;

        public static class ThumbsData implements Serializable {

            @SerializedName("actionCode")
            @Expose
            public String actionCode;
        }
    }

    public String toString() {
        return "Chatinfo{groupId='" + this.groupId + "', venderId='" + this.venderId + "', pid='" + this.pid + "', orderId='" + this.orderId + "', entry='" + this.entry + "', proVer='" + this.proVer + "', bworktable=" + this.bworktable + ", sid='" + this.sid + "', botId='" + this.botId + "', distinguishPersonJimi=" + this.distinguishPersonJimi + ", verification=voice}";
    }
}
