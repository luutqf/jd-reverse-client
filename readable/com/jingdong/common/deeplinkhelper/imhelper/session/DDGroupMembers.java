package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jingdong.jdreact.plugin.gradient.JDReactLinearGradientManager;
import com.taro.core.react.uimanager.ViewProps;
import com.wangyin.payment.jdpaysdk.tn.TNConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDGroupMembers.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`avatar`、`chat_users`、`chat_users_after_format`、`code`、`cxRole`、`groupAvatar`、`groupBackImg`、`groupDeletBaffleTips`、`groupDeletTips`、`groupId`、`groupTipBlack`、`groupTipGray`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getChat_users</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setChat_users_after_format</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDGroupMembers implements Serializable {

    @SerializedName("avatar")
    @Expose
    public String avatar;

    @SerializedName("chat_users")
    @Expose
    public String chat_users;
    public List<ChatUsersBean> chat_users_after_format;

    @SerializedName("code")
    @Expose
    public String code;

    @SerializedName("cxRole")
    public String cxRole;

    @SerializedName("groupAvatar")
    @Expose
    public String groupAvatar;

    @SerializedName("groupBackImg")
    public String groupBackImg;

    @SerializedName("groupDeletBaffleTips")
    public String groupDeletBaffleTips;

    @SerializedName("groupDeletTips")
    public String groupDeletTips;

    @SerializedName("groupId")
    @Expose
    public String groupId;

    @SerializedName("groupTipBlack")
    public String groupTipBlack;

    @SerializedName("groupTipGray")
    public String groupTipGray;

    @SerializedName("groupTipIcon")
    public String groupTipIcon;

    @SerializedName("isDissolve")
    public String isDissolve;

    @SerializedName("kickNum")
    @Expose
    public String kickNum;

    @SerializedName("msg")
    @Expose
    public String msg;

    @SerializedName("name")
    @Expose
    public String name;

    @SerializedName("noWord")
    @Expose
    public String noWord;

    @SerializedName("pid")
    public String pid;

    @SerializedName(ViewProps.ROLE)
    @Expose
    public String role;

    @SerializedName("shopId")
    public String shopId;

    @SerializedName("subKind")
    public int subKind;

    @SerializedName("ver")
    @Expose
    public long ver;

    public static class ChatUsersBean implements Serializable {

        @SerializedName("avatar")
        @Expose
        public String avatar;

        @SerializedName("initials")
        @Expose
        public String initials;
        public String isCheckBoxBeenChoosed;

        @SerializedName("label")
        @Expose
        public ArrayList<Label> label;

        @SerializedName(TNConstants.BridgeData.KEY_LEVEL)
        @Expose
        public String level;

        @SerializedName("nick")
        @Expose
        public String nick = "";

        @SerializedName("pin")
        @Expose
        public String pin;

        @SerializedName(ViewProps.ROLE)
        @Expose
        public String role;

        public static class Label implements Serializable {

            @SerializedName("backgroundColor")
            @Expose
            public BackgroundColor backgroundColor;

            @SerializedName("frontColor")
            @Expose
            public String frontColor;

            @SerializedName("text")
            @Expose
            public String text;

            public static class BackgroundColor implements Serializable {

                @SerializedName(JDReactLinearGradientManager.PROP_COLORS)
                @Expose
                public String[] colors;

                @SerializedName(com.jd.taronative.utils.TNConstants.TRANSFORM_ROTATION_UNIT)
                @Expose
                public int deg;
            }
        }

        public String toString() {
            return "ChatUsersBean{pin='" + this.pin + "', role='" + this.role + "', nick='" + this.nick + "', initials='" + this.initials + "', avatar='" + this.avatar + "', level='" + this.level + "'}";
        }
    }

    public final class Code {
        public static final String C_3005 = "3005";

        public Code() {
        }
    }

    public interface FansLevel {
        public static final String FANS_LEVEL_HIGH = "3";
        public static final String FANS_LEVEL_LOW = "0";
        public static final String FANS_LEVEL_MEDIUM = "2";
        public static final String FANS_LEVEL_NORMAL = "1";
    }

    public List<ChatUsersBean> getChat_users() {
        return this.chat_users_after_format;
    }

    public void setChat_users_after_format(List<ChatUsersBean> list) {
        this.chat_users_after_format = list;
    }

    public String toString() {
        return "GroupMembers{code='" + this.code + "', chat_users=" + this.chat_users + ", kickNum='" + this.kickNum + "', role='" + this.role + "'}";
    }
}
