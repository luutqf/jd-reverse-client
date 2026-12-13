package com.jingdong.common.deeplinkhelper.imhelper.session;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jingdong.app.mall.bundle.jdattract.utils.MobileConfigUtils;
import com.jingdong.common.icssdk.AiGuideKeys;
import com.taro.api.module.api.TaroMediaModule;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/TcpChatMsgBody.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`action`、`atUsers`、`chatinfo`、`code`、`componentHtml`、`content`、`contentToC`、`data`、`desc`、`deviceCode`、`duration`、`ext`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>simple</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDesc</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TcpChatMsgBody extends DDBaseUpMessage.BaseBody {
    private static final long serialVersionUID = 1;

    @SerializedName("action")
    @Expose
    public Action action = new Action();

    @SerializedName("atUsers")
    @Expose
    public List<DDGroupAtUserInfo> atUsers;

    @SerializedName("chatinfo")
    @Expose
    public DDChatInfo chatinfo;

    @SerializedName("code")
    @Expose
    public String code;

    @SerializedName("componentHtml")
    @Expose
    public String componentHtml;

    @SerializedName("content")
    @Expose
    public String content;

    @SerializedName("contentToC")
    @Expose
    public String contentToC;

    @SerializedName("data")
    @Expose
    public String data;

    @SerializedName("desc")
    @Expose
    public String desc;

    @SerializedName("deviceCode")
    @Expose
    public String deviceCode;

    @SerializedName("duration")
    @Expose
    public int duration;

    @SerializedName("ext")
    @Expose
    public ext ext;

    @SerializedName(TaroMediaModule.Result.FILE_TYPE)
    @Expose
    public String fileType;

    @SerializedName("format")
    @Expose
    public String format;

    @SerializedName("height")
    @Expose
    public int height;

    @SerializedName("html")
    @Expose
    public String html;

    @SerializedName(MobileConfigUtils.KEY_IDS)
    @Expose
    public List<String> ids;

    @SerializedName("image")
    @Expose
    public String image;

    @SerializedName("isLast")
    @Expose
    public boolean isLast;

    @SerializedName("keyWordPrompt")
    @Expose
    public String keyWordPrompt;

    @SerializedName("llmStream")
    @Expose
    public int llmStream;

    @SerializedName("magic")
    @Expose
    public Magic magic;

    @SerializedName("mid")
    @Expose
    public long mid;

    @SerializedName("msg")
    @Expose
    public String msg;

    @SerializedName("name")
    @Expose
    public String name;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    @SerializedName("no")
    @Expose
    public int f36383no;

    @SerializedName("param")
    @Expose
    public DDGroupTcpChatMessageBody.ExtendSendInfo param;

    @SerializedName("render")
    @Expose
    public String render;

    @SerializedName("reply")
    @Expose
    public DDReply reply;

    @SerializedName("revokeContentToC")
    @Expose
    public String revokeContentToC;

    @SerializedName("sessionId")
    @Expose
    public String sessionId;

    @SerializedName("shieldPopUp")
    @Expose
    public String shieldPopUp;

    @SerializedName("showType")
    @Expose
    public int showType;

    @SerializedName("sid")
    @Expose
    public String sid;

    @SerializedName("size")
    @Expose
    public long size;

    @SerializedName("state")
    @Expose
    public int state;

    @SerializedName("style")
    @Expose
    public String style;

    @SerializedName("subType")
    @Expose
    public String subType;

    @SerializedName("template")
    @Expose
    public Template template;

    @SerializedName("thumbHeight")
    @Expose
    public int thumbHeight;

    @SerializedName("thumbWidth")
    @Expose
    public int thumbWidth;

    @SerializedName("thumbnail")
    @Expose
    public String thumbnail;

    @SerializedName("tid")
    @Expose
    public String tid;

    @SerializedName("title")
    @Expose
    public String title;

    @SerializedName("traceId")
    @Expose
    public String traceId;

    @SerializedName("trans")
    @Expose
    public trans trans;

    @SerializedName("transferIM")
    @Expose
    public boolean transferIM;

    @SerializedName("transparentInfo")
    @Expose
    public String transparentInfo;

    @SerializedName("tversion")
    @Expose
    public String tversion;

    @SerializedName("type")
    @Expose
    public String type;

    @SerializedName("uniformBizInfo")
    @Expose
    public DDUniformBizInfo uniformBizInfo;

    @SerializedName("updata")
    @Expose
    public Map updata;

    @SerializedName("url")
    @Expose
    public String url;

    @SerializedName("urlPrompMap")
    @Expose
    public String urlPrompMap;

    @SerializedName("uuid")
    @Expose
    public String uuid;

    @SerializedName("venderId")
    @Expose
    public String venderId;

    @SerializedName("vipFlag")
    @Expose
    public int vipFlag;

    @SerializedName("width")
    @Expose
    public int width;

    public static class Action implements Serializable {
        private static final long serialVersionUID = 1;

        @SerializedName("code")
        @Expose
        public String code;

        public String toString() {
            return "Action{code='" + this.code + "'}";
        }
    }

    public static class Magic implements Serializable {

        @SerializedName("data")
        @Expose
        public String data;

        @SerializedName("template")
        @Expose
        public Template template;
    }

    public static class Template implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: cb, reason: collision with root package name */
        @SerializedName("cb")
        @Expose
        public String f36384cb;

        @SerializedName("code")
        @Expose
        public String code;

        @SerializedName("desc")
        @Expose
        public HashMap<String, String> desc;

        @SerializedName("nativeId")
        @Expose
        public String nativeId;

        /* JADX INFO: renamed from: rn, reason: collision with root package name */
        @SerializedName("rn")
        @Expose
        public Rn f36385rn;

        @SerializedName("rnDrawer")
        @Expose
        public RnDrawer rnDrawer;

        @SerializedName("source")
        @Expose
        public String source;

        @SerializedName("url")
        @Expose
        public String url;

        public static class Rn implements Serializable {
            private static final long serialVersionUID = 1;

            @SerializedName("bottomHeight")
            @Expose
            public String bottomHeight;

            @SerializedName("containerBackgroundColor")
            @Expose
            public String containerBackgroundColor;

            @SerializedName("contentHeight")
            @Expose
            public int contentHeight;

            @SerializedName("contentHeightRatio")
            @Expose
            public float contentHeightRatio;

            @SerializedName("enableBlackClickClose")
            @Expose
            public String enableBlackClickClose;

            @SerializedName("headerHeight")
            @Expose
            public float headerHeight;

            @SerializedName("moduleName")
            @Expose
            public String moduleName;

            @SerializedName("style")
            @Expose
            public int style;

            @SerializedName("title")
            @Expose
            public String title;

            public static Rn simple(String text2, int index) {
                Rn rn2 = new Rn();
                rn2.moduleName = text2;
                rn2.style = index;
                return rn2;
            }

            public String toString() {
                return "Rn{moduleName='" + this.moduleName + "', style=" + this.style + ", bottomHeight='" + this.bottomHeight + "', contentHeightRatio=" + this.contentHeightRatio + ", contentHeight=" + this.contentHeight + ", headerHeight='" + this.headerHeight + "', title='" + this.title + "', containerBackgroundColor='" + this.containerBackgroundColor + "', enableBlackClickClose='" + this.enableBlackClickClose + "'}";
            }
        }

        public static class RnDrawer implements Serializable {

            @SerializedName("bottomHeight")
            @Expose
            public String bottomHeight;

            @SerializedName("containerBackgroundColor")
            @Expose
            public String containerBackgroundColor;

            @SerializedName("contentHeight")
            @Expose
            public int contentHeight;

            @SerializedName("contentHeightRatio")
            @Expose
            public float contentHeightRatio;

            @SerializedName("enableBlackClickClose")
            @Expose
            public String enableBlackClickClose;

            @SerializedName("headerHeight")
            @Expose
            public float headerHeight;

            @SerializedName("rnModuleName")
            @Expose
            public String rnModuleName;

            @SerializedName("title")
            @Expose
            public String title;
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
            return "Template{cb='" + this.f36384cb + "', nativeId='" + this.nativeId + "', url='" + this.url + "', code='" + this.code + "', rn=" + this.f36385rn + ", desc=" + this.desc + ", source='" + this.source + "', rnDrawer=" + this.rnDrawer + '}';
        }
    }

    public static class ext implements Serializable {
        private static final long serialVersionUID = 1;

        @SerializedName("h5Info")
        @Expose
        public String h5Info;

        public String toString() {
            return "ext{, h5Info='" + this.h5Info + "'}";
        }
    }

    public static class trans implements Serializable {
        private static final long serialVersionUID = 1;

        @SerializedName("code")
        @Expose
        public int code;

        @SerializedName("leaveMsg")
        @Expose
        public String leaveMsg;

        @SerializedName("showSubmitArbit")
        @Expose
        public String showSubmitArbit;

        @SerializedName("telUrl")
        @Expose
        public String telUrl;

        @SerializedName("transDdDest")
        @Expose
        public String transDdDest;

        @SerializedName("transInfo")
        @Expose
        public transInfo transInfo;

        public String toString() {
            return "trans{code=" + this.code + ", transDdDest='" + this.transDdDest + "', showSubmitArbit='" + this.showSubmitArbit + "', leaveMsg='" + this.leaveMsg + "', telUrl='" + this.telUrl + "', transInfo=" + this.transInfo + '}';
        }
    }

    public static class transInfo implements Serializable {
        private static final long serialVersionUID = 1;

        @SerializedName("appId")
        @Expose
        public String appId;

        @SerializedName(AiGuideKeys.KEY_ENTRY)
        @Expose
        public String entry;

        @SerializedName("groupId")
        @Expose
        public String groupId;

        @SerializedName("orderId")
        @Expose
        public String orderId;

        @SerializedName("pid")
        @Expose
        public String pid;

        @SerializedName("venderId")
        @Expose
        public String venderId;

        public String toString() {
            return "transInfo{groupId='" + this.groupId + "', appId='" + this.appId + "', entry='" + this.entry + "', venderId='" + this.venderId + "', pid='" + this.pid + "', orderId='" + this.orderId + "'}";
        }
    }

    public String toString() {
        return "TcpChatMessageBody{state=" + this.state + ", type='" + this.type + "', vipFlag=" + this.vipFlag + ", chatinfo=" + this.chatinfo + ", subType='" + this.subType + "', sessionId='" + this.sessionId + "', content='" + this.content + "', style='" + this.style + "', url='" + this.url + "', width=" + this.width + ", height=" + this.height + ", thumbnail='" + this.thumbnail + "', duration=" + this.duration + ", format='" + this.format + "', name='" + this.name + "', size=" + this.size + ", title='" + this.title + "', image='" + this.image + "', desc='" + this.desc + "', keyWordPrompt='" + this.keyWordPrompt + "', urlPrompMap='" + this.urlPrompMap + "', fileType='" + this.fileType + "', code='" + this.code + "', msg='" + this.msg + "', tid='" + this.tid + "', tversion='" + this.tversion + "', html='" + this.html + "', data='" + this.data + "', render='" + this.render + "', transferIM=" + this.transferIM + ", template=" + this.template + ", showType=" + this.showType + ", atUsers=" + this.atUsers + ", param=" + this.param + ", ids=" + this.ids + ", thumbWidth=" + this.thumbWidth + ", thumbHeight=" + this.thumbHeight + ", venderId='" + this.venderId + "', deviceCode='" + this.deviceCode + "', mid=" + this.mid + ", uuid='" + this.uuid + "', sid='" + this.sid + "', trans=" + this.trans + ", componentHtml='" + this.componentHtml + "', ext=" + this.ext + ", action=" + this.action + ", updata=" + this.updata + '}';
    }
}
