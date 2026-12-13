package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.fin.widget.pay.marketingtag.data.FinPayMarketingTagModel;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jd.taronative.basic.processors.TNReplayTrackProcessor;
import com.jdcn.biz.client.BankCardConstants;
import com.jingdong.app.mall.miaosha.MiaoShaPublicConstants;
import java.io.Serializable;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDGroupSystemDownMsg.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`body`、`showType`、`action`、`approvalRule`、`avatar`、`created`、`gVer`、`gid`、`group`、`groups`、`intro`、`invitation`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDGroupSystemDownMsg extends DDBaseMsg {

    @SerializedName("body")
    @Expose
    public Body body;
    public int showType;

    public static class Body implements Serializable {

        @SerializedName("action")
        @Expose
        public String action;

        @SerializedName("approvalRule")
        @Expose
        public String approvalRule;

        @SerializedName("avatar")
        @Expose
        public String avatar;

        @SerializedName("created")
        @Expose
        public String created;

        @SerializedName("gVer")
        @Expose
        public String gVer;

        @SerializedName(MiaoShaPublicConstants.KEY_GID)
        @Expose
        public String gid;

        @SerializedName("group")
        @Expose
        public Body group;

        @SerializedName("groups")
        @Expose
        public List<Body> groups;

        @SerializedName(FinPayMarketingTagModel.FinPayMarketingTagData.ICON_TYPE_INTRO)
        @Expose
        public String intro;

        @SerializedName("invitation")
        @Expose
        public String invitation;

        @SerializedName("invitees")
        @Expose
        public List<GroupSetInvitees> invitees;

        @SerializedName(TNReplayTrackProcessor.FIELD_KIND)
        @Expose
        public String kind;

        @SerializedName("labelId")
        @Expose
        public String labelId;

        @SerializedName("mVer")
        @Expose
        public String mVer;

        @SerializedName("max")
        @Expose
        public String max;

        @SerializedName("members")
        @Expose
        public List<GroupSetInvitees> members;

        @SerializedName("modifyFiled")
        @Expose
        public String modifyFiled;

        @SerializedName("name")
        @Expose
        public String name;

        @SerializedName("nickName")
        @Expose
        public String nickName;

        @SerializedName("notice")
        @Expose
        public String notice;

        @SerializedName(BankCardConstants.KEY_OWNER)
        @Expose
        public String owner;

        @SerializedName("rosterSize")
        @Expose
        public int rosterSize;

        @SerializedName("sCode")
        @Expose
        public String sCode;

        @SerializedName("uid")
        @Expose
        public GroupSetInvitees uid;
    }

    public static class GroupSetInvitees implements Serializable {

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
