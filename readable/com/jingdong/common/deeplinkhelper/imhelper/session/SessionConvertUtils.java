package com.jingdong.common.deeplinkhelper.imhelper.session;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.icssdk_log.LogProxy;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.bundle.smile.utils.GsonFactory;
import com.jingdong.common.deeplinkhelper.imhelper.RecentContactEntity;
import com.jingdong.common.deeplinkhelper.imhelper.RichTextUtils;
import com.jingdong.common.ui.address.UnAddressConstants;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.constant.CartConstant;
import java.util.ArrayList;
import java.util.regex.Pattern;
import o10.c;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/SessionConvertUtils.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CODE_TYPE_CHAT_MESSAGE_TEMPLATE_LUCKY_REDPACKET`、`CODE_TYPE_GROUP_CHAT_MESSAGE_TEMPLATE_MANUAL_EDIT`、`CODE_TYPE_GROUP_CHAT_MESSAGE_TEMPLATE_NEW_GOODS`、`urlPattern`、`PATTERN_URL`、`TYPE_GROUP`、`TYPE_CONTACT`、`TYPE_VENDER`。
 *
 * <h3>成员方法（19 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>convertBodyData2JsonStr</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>convertRecentItem</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>deAssignContent</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>disableAiGroupSwitch</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>disableGroupEntryNewStyle</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>disableGroupMarkdownLastMsgOpt</code></td><td>0</td></tr>
 * <tr><td>7</td><td>private</td><td><code>disableNetSessionUnreadCount</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getLastMsgTagForTemplate2</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getMessageCenterLastMessageTipContent</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getMessageCenterLastMessageTipContentByTCPBody</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>handleGroupSystemMsg</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>handleLastMsgAndTimestamp</code></td><td>3</td></tr>
 * <tr><td>13</td><td>private</td><td><code>handleLastMsgWithSession</code></td><td>2</td></tr>
 * <tr><td>14</td><td>private</td><td><code>handleSessionLastMsg</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isReceiveRedPacketSystemMessage</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isRichText</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>putDdTnJson</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>replaceUrl</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>toSocketMessage</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SessionConvertUtils {
    public static String CODE_TYPE_CHAT_MESSAGE_TEMPLATE_LUCKY_REDPACKET = "40100100";
    public static String CODE_TYPE_GROUP_CHAT_MESSAGE_TEMPLATE_MANUAL_EDIT = "6002302";
    public static String CODE_TYPE_GROUP_CHAT_MESSAGE_TEMPLATE_NEW_GOODS = "6002301";
    private static final String TAG = "SessionConvertUtils";
    public static String urlPattern = "((http[s]{0,1}|ftp)://[a-zA-Z0-9\\.\\-]+\\.([a-zA-Z]{2,4})(:\\d+)?(/[a-zA-Z0-9\\.\\-~!@#$%^&*+?:_/=<>]*)?)|(www.[a-zA-Z0-9\\.\\-]+\\.([a-zA-Z]{2,4})(:\\d+)?(/[a-zA-Z0-9\\.\\-~!@#$%^&*+?:_/=<>]*)?)";
    public static Pattern PATTERN_URL = Pattern.compile("((http[s]{0,1}|ftp)://[a-zA-Z0-9\\.\\-]+\\.([a-zA-Z]{2,4})(:\\d+)?(/[a-zA-Z0-9\\.\\-~!@#$%^&*+?:_/=<>]*)?)|(www.[a-zA-Z0-9\\.\\-]+\\.([a-zA-Z]{2,4})(:\\d+)?(/[a-zA-Z0-9\\.\\-~!@#$%^&*+?:_/=<>]*)?)");
    public static int TYPE_GROUP = 2;
    public static int TYPE_CONTACT = 1;
    public static int TYPE_VENDER = 5;

    public static String convertBodyData2JsonStr(String text2) {
        Object objOpt;
        try {
            JSONObject json2 = new JSONObject(text2).getJSONObject("body");
            if (json2 == null || (objOpt = json2.opt("data")) == null) {
                return null;
            }
            return objOpt.toString();
        } catch (Exception error11) {
            LogProxy.e(TAG, "convertBodyData2JsonStr: >>><<< exception: ", error11);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x03f7 A[Catch: Exception -> 0x0412, TryCatch #7 {Exception -> 0x0412, blocks: (B:157:0x03ef, B:159:0x03f7, B:161:0x0401, B:162:0x040f, B:165:0x0414), top: B:352:0x03ef, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0401 A[Catch: Exception -> 0x0412, TryCatch #7 {Exception -> 0x0412, blocks: (B:157:0x03ef, B:159:0x03f7, B:161:0x0401, B:162:0x040f, B:165:0x0414), top: B:352:0x03ef, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0414 A[Catch: Exception -> 0x0412, TRY_LEAVE, TryCatch #7 {Exception -> 0x0412, blocks: (B:157:0x03ef, B:159:0x03f7, B:161:0x0401, B:162:0x040f, B:165:0x0414), top: B:352:0x03ef, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:366:0x0430 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static RecentContactEntity convertRecentItem(String text2, SessionList sessionList) {
        String text22;
        String string;
        String string2;
        String string3;
        String text3;
        String text4;
        CharSequence charSequence;
        Object Equals;
        String desc;
        Object obj;
        DDChatInfo dDChatInfo;
        DDChatInfo.Desc desc2;
        String string4;
        String string5;
        String string6;
        Object obj2;
        if (sessionList == null) {
            return null;
        }
        int index = sessionList.sessionType;
        if (index == TYPE_GROUP) {
            if (disableAiGroupSwitch() && 33 == sessionList.subKind) {
                return null;
            }
            RecentContactEntity recentContactEntity = new RecentContactEntity();
            recentContactEntity.lastMsgId = sessionList.message_id;
            recentContactEntity.sessionType = 2;
            recentContactEntity.businessType = 2;
            recentContactEntity.jumpLink = sessionList.jumpLink;
            recentContactEntity.sessionId = sessionList.sessionkey;
            recentContactEntity.avatar = sessionList.avatar;
            recentContactEntity.name = sessionList.realName;
            recentContactEntity.lastMsgDate = sessionList.message_datetime;
            recentContactEntity.opt = sessionList.opt;
            recentContactEntity.topTimestamp = sessionList.topTimeStamp;
            recentContactEntity.subKind = sessionList.subKind;
            recentContactEntity.isDissolve = sessionList.isDissolve;
            recentContactEntity.sessionAppId = sessionList.sessionAppId;
            recentContactEntity.venderLabelIcons = sessionList.venderLabelIcons;
            recentContactEntity.ddSessionExt = sessionList.ddSessionExt;
            recentContactEntity.externInfo = (RecentContactEntity.ExternInfo) JDJSON.parseObject(sessionList.externInfo, RecentContactEntity.ExternInfo.class);
            if (!disableGroupEntryNewStyle()) {
                recentContactEntity.groupUserAvatars = sessionList.groupUserAvatars;
                recentContactEntity.groupDesc = sessionList.groupDesc;
            }
            int index12 = sessionList.businessType;
            recentContactEntity.unread = index12 == 3 ? (int) sessionList.unreadCount : 0;
            if (index12 == 3) {
                try {
                    if (TextUtils.isEmpty(sessionList.content)) {
                        recentContactEntity.lastMsg = "";
                        return recentContactEntity;
                    }
                    JSONObject json2 = new JSONObject(sessionList.content);
                    String string7 = json2.getString("type");
                    TcpDownChatMsg tcpDownChatMsg = (TcpDownChatMsg) GsonFactory.getInstance().formJson(sessionList.content, TcpDownChatMsg.class);
                    if ("1".equals(json2.optString("delFlag"))) {
                        recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63765);
                        return recentContactEntity;
                    }
                    if (TextUtils.equals(string7, DDMessageType.MESSAGE_REVOKE_MESSAGE)) {
                        recentContactEntity.lastMsg = TextUtils.equals(tcpDownChatMsg.from.pin, text2) ? JdSdk.getInstance().getApplicationContext().getString(c.field63780) : JdSdk.getInstance().getApplicationContext().getString(c.field63781);
                        return recentContactEntity;
                    }
                    if (TextUtils.equals(string7, "chat_message")) {
                        if (TextUtils.equals(tcpDownChatMsg.body.type, "text")) {
                            if (isRichText(tcpDownChatMsg.body.content)) {
                                string3 = JdSdk.getInstance().getApplicationContext().getString(c.field63773);
                            } else {
                                String text5 = tcpDownChatMsg.body.content;
                                recentContactEntity.lastMsg = text5;
                                string3 = replaceUrl(text5);
                            }
                        } else if (TextUtils.equals(tcpDownChatMsg.body.type, "image")) {
                            string3 = JdSdk.getInstance().getApplicationContext().getString(c.field63769);
                        } else if (TextUtils.equals(tcpDownChatMsg.body.type, "video")) {
                            string3 = JdSdk.getInstance().getApplicationContext().getString(c.field63776);
                        } else {
                            if (!TextUtils.equals(tcpDownChatMsg.body.type, "file")) {
                                if (TextUtils.equals(tcpDownChatMsg.body.type, UnAddressConstants.ADDRESS_TYPE_VOICE)) {
                                    string3 = JdSdk.getInstance().getApplicationContext().getString(c.field63777);
                                } else if ("template2".equals(tcpDownChatMsg.body.type)) {
                                    TcpChatMsgBody.Template template = tcpDownChatMsg.body.template;
                                    String desc3 = template != null ? template.getDesc() : null;
                                    if (TextUtils.isEmpty(desc3)) {
                                        desc3 = JdSdk.getInstance().getApplicationContext().getString(c.f63756d0);
                                    }
                                    recentContactEntity.lastMsg = desc3;
                                }
                                return recentContactEntity;
                            }
                            string3 = JdSdk.getInstance().getApplicationContext().getString(c.field63768);
                        }
                        recentContactEntity.lastMsg = string3;
                        return recentContactEntity;
                    }
                } catch (Exception error11) {
                    LogProxy.e(TAG, error11.toString());
                    recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.f63756d0);
                    return recentContactEntity;
                }
            }
            try {
                JSONObject json22 = new JSONObject(sessionList.content);
                if ("1".equals(json22.optString("delFlag"))) {
                    recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63765);
                    return recentContactEntity;
                }
                String string8 = json22.getString("type");
                TcpDownChatMsg tcpDownChatMsg2 = (TcpDownChatMsg) GsonFactory.getInstance().formJson(sessionList.content, TcpDownChatMsg.class);
                Equals = TextUtils.equals(string8, "chat_message");
                try {
                    try {
                        try {
                            if (Equals != 0) {
                                try {
                                    if (TextUtils.equals(tcpDownChatMsg2.body.type, "text")) {
                                        if (isRichText(tcpDownChatMsg2.body.content)) {
                                            string5 = JdSdk.getInstance().getApplicationContext().getString(c.field63773);
                                        } else {
                                            String text6 = tcpDownChatMsg2.body.content;
                                            recentContactEntity.lastMsg = text6;
                                            string5 = replaceUrl(text6);
                                        }
                                    } else {
                                        if (!TextUtils.equals(tcpDownChatMsg2.body.type, "image")) {
                                            if (!TextUtils.equals(tcpDownChatMsg2.body.type, "video")) {
                                                if ("template2".equals(tcpDownChatMsg2.body.type)) {
                                                    try {
                                                        TcpChatMsgBody.Template template2 = tcpDownChatMsg2.body.template;
                                                        if (template2 == null || !template2.nativeId.equals(CODE_TYPE_GROUP_CHAT_MESSAGE_TEMPLATE_NEW_GOODS)) {
                                                            TcpChatMsgBody.Template template3 = tcpDownChatMsg2.body.template;
                                                            if (template3 == null || !template3.nativeId.equals(CODE_TYPE_GROUP_CHAT_MESSAGE_TEMPLATE_MANUAL_EDIT)) {
                                                                TcpChatMsgBody.Template template4 = tcpDownChatMsg2.body.template;
                                                                if (template4 == null || !template4.nativeId.equals(CODE_TYPE_CHAT_MESSAGE_TEMPLATE_LUCKY_REDPACKET)) {
                                                                    TcpChatMsgBody.Template template5 = tcpDownChatMsg2.body.template;
                                                                    desc = template5 != null ? template5.getDesc() : null;
                                                                    boolean zIsEmpty = TextUtils.isEmpty(desc);
                                                                    Equals = zIsEmpty;
                                                                    if (zIsEmpty) {
                                                                        Context applicationContext = JdSdk.getInstance().getApplicationContext();
                                                                        int index13 = c.field63778;
                                                                        desc = applicationContext.getString(index13);
                                                                        Equals = index13;
                                                                    }
                                                                } else {
                                                                    Context applicationContext2 = JdSdk.getInstance().getApplicationContext();
                                                                    int index14 = c.field63771;
                                                                    desc = applicationContext2.getString(index14);
                                                                    Equals = index14;
                                                                }
                                                            } else {
                                                                Context applicationContext3 = JdSdk.getInstance().getApplicationContext();
                                                                int index15 = c.field63774;
                                                                desc = applicationContext3.getString(index15);
                                                                Equals = index15;
                                                            }
                                                        } else {
                                                            Context applicationContext4 = JdSdk.getInstance().getApplicationContext();
                                                            int index16 = c.field63772;
                                                            desc = applicationContext4.getString(index16);
                                                            Equals = index16;
                                                        }
                                                        recentContactEntity.lastMsg = desc;
                                                        Equals = ">>><<<:";
                                                    } catch (Exception error12) {
                                                        String text7 = ">>><<<:";
                                                        LogProxy.e(TAG, text7, error12);
                                                        Equals = text7;
                                                    }
                                                } else {
                                                    obj = ">>><<<:";
                                                    if (!disableGroupMarkdownLastMsgOpt() && "markdown".equals(tcpDownChatMsg2.body.type) && (dDChatInfo = tcpDownChatMsg2.body.chatinfo) != null && (desc2 = dDChatInfo.desc) != null) {
                                                        if (TextUtils.isEmpty(desc2.zhCN)) {
                                                            Equals = obj;
                                                            Equals = obj;
                                                            Equals = obj;
                                                            Equals = obj;
                                                            string4 = JdSdk.getInstance().getApplicationContext().getString(c.field63773);
                                                            obj2 = obj;
                                                        } else {
                                                            Equals = obj;
                                                            Equals = obj;
                                                            Equals = obj;
                                                            Equals = obj;
                                                            string4 = tcpDownChatMsg2.body.chatinfo.desc.zhCN;
                                                            obj2 = obj;
                                                        }
                                                    }
                                                }
                                                Equals = obj;
                                                Equals = obj;
                                                Equals = obj;
                                                Equals = obj;
                                                Equals = obj;
                                                Equals = obj;
                                                Equals = obj;
                                                Equals = obj;
                                                Equals = obj;
                                                Equals = obj;
                                                if (TextUtils.equals(tcpDownChatMsg2.revokeFlag, "1")) {
                                                    if (TextUtils.equals(tcpDownChatMsg2.from.pin, text2)) {
                                                        string6 = JdSdk.getInstance().getApplicationContext().getString(c.field63780);
                                                    } else {
                                                        string6 = JdSdk.getInstance().getApplicationContext().getString(c.field63781);
                                                    }
                                                    recentContactEntity.lastMsg = string6;
                                                }
                                                charSequence = "0";
                                                if (TextUtils.equals(sessionList.RESERVED_WORD2, charSequence)) {
                                                    try {
                                                        StringBuilder sb2 = new StringBuilder();
                                                        text4 = TNConstants.LEFT_SQUARE_BRACKET;
                                                        try {
                                                            sb2.append(text4);
                                                            sb2.append(JdSdk.getInstance().getApplicationContext().getString(c.field63757));
                                                            text3 = "]";
                                                            try {
                                                                sb2.append(text3);
                                                                sb2.append(recentContactEntity.lastMsg);
                                                                recentContactEntity.lastMsg = sb2.toString();
                                                            } catch (Exception error13) {
                                                                error = error13;
                                                                try {
                                                                    error.printStackTrace();
                                                                } catch (Exception error14) {
                                                                    error = error14;
                                                                }
                                                            }
                                                        } catch (Exception error15) {
                                                            error = error15;
                                                            text3 = "]";
                                                        }
                                                    } catch (Exception error16) {
                                                        error = error16;
                                                        text3 = "]";
                                                        text4 = TNConstants.LEFT_SQUARE_BRACKET;
                                                    }
                                                }
                                                return recentContactEntity;
                                            }
                                            string5 = JdSdk.getInstance().getApplicationContext().getString(c.field63776);
                                            LogProxy.e(TAG, Equals, error);
                                            if (TextUtils.isEmpty(recentContactEntity.lastMsg)) {
                                                recentContactEntity.lastMsg = "";
                                            }
                                            if (TextUtils.equals(sessionList.RESERVED_WORD2, charSequence)) {
                                                try {
                                                    recentContactEntity.lastMsg = text4 + JdSdk.getInstance().getApplicationContext().getString(c.field63757) + text3 + recentContactEntity.lastMsg;
                                                } catch (Exception error17) {
                                                    error17.printStackTrace();
                                                }
                                            }
                                            try {
                                                throw null;
                                            } catch (Exception error18) {
                                                error18.printStackTrace();
                                                return recentContactEntity;
                                            }
                                        }
                                        string5 = JdSdk.getInstance().getApplicationContext().getString(c.field63769);
                                    }
                                    recentContactEntity.lastMsg = string5;
                                    Equals = ">>><<<:";
                                    Equals = obj;
                                    Equals = obj;
                                    Equals = obj;
                                    Equals = obj;
                                    Equals = obj;
                                    Equals = obj;
                                    Equals = obj;
                                    Equals = obj;
                                    Equals = obj;
                                    Equals = obj;
                                    if (TextUtils.equals(tcpDownChatMsg2.revokeFlag, "1")) {
                                        if (TextUtils.equals(tcpDownChatMsg2.from.pin, text2)) {
                                            string6 = JdSdk.getInstance().getApplicationContext().getString(c.field63780);
                                        } else {
                                            string6 = JdSdk.getInstance().getApplicationContext().getString(c.field63781);
                                        }
                                        recentContactEntity.lastMsg = string6;
                                    }
                                    charSequence = "0";
                                    if (TextUtils.equals(sessionList.RESERVED_WORD2, charSequence)) {
                                        StringBuilder sb3 = new StringBuilder();
                                        text4 = TNConstants.LEFT_SQUARE_BRACKET;
                                        sb3.append(text4);
                                        sb3.append(JdSdk.getInstance().getApplicationContext().getString(c.field63757));
                                        text3 = "]";
                                        sb3.append(text3);
                                        sb3.append(recentContactEntity.lastMsg);
                                        recentContactEntity.lastMsg = sb3.toString();
                                    }
                                    return recentContactEntity;
                                } catch (Exception error19) {
                                    error = error19;
                                    Equals = ">>><<<:";
                                    text3 = "]";
                                    text4 = TNConstants.LEFT_SQUARE_BRACKET;
                                    charSequence = "0";
                                }
                            } else {
                                obj2 = ">>><<<:";
                                if (TextUtils.equals(string8, DDMessageType.MESSAGE_REVOKE_MESSAGE)) {
                                    recentContactEntity.lastMsg = TextUtils.equals(tcpDownChatMsg2.from.pin, text2) ? JdSdk.getInstance().getApplicationContext().getString(c.field63780) : JdSdk.getInstance().getApplicationContext().getString(c.field63781);
                                    return recentContactEntity;
                                }
                                string4 = handleGroupSystemMsg((DDGroupSystemDownMsg) GsonFactory.getInstance().formJson(sessionList.content, DDGroupSystemDownMsg.class));
                            }
                            Equals = obj;
                            Equals = obj;
                            Equals = obj;
                            Equals = obj;
                            Equals = obj;
                            Equals = obj;
                            Equals = obj;
                            Equals = obj;
                            Equals = obj;
                            Equals = obj;
                            if (TextUtils.equals(tcpDownChatMsg2.revokeFlag, "1")) {
                                if (TextUtils.equals(tcpDownChatMsg2.from.pin, text2)) {
                                    string6 = JdSdk.getInstance().getApplicationContext().getString(c.field63780);
                                } else {
                                    string6 = JdSdk.getInstance().getApplicationContext().getString(c.field63781);
                                }
                                recentContactEntity.lastMsg = string6;
                            }
                        } catch (Exception error21) {
                            error21.printStackTrace();
                        }
                        if (TextUtils.equals(sessionList.RESERVED_WORD2, charSequence)) {
                            StringBuilder sb4 = new StringBuilder();
                            text4 = TNConstants.LEFT_SQUARE_BRACKET;
                            sb4.append(text4);
                            sb4.append(JdSdk.getInstance().getApplicationContext().getString(c.field63757));
                            text3 = "]";
                            sb4.append(text3);
                            sb4.append(recentContactEntity.lastMsg);
                            recentContactEntity.lastMsg = sb4.toString();
                        }
                        return recentContactEntity;
                    } catch (Exception error22) {
                        error = error22;
                        text3 = "]";
                        text4 = TNConstants.LEFT_SQUARE_BRACKET;
                    }
                    recentContactEntity.lastMsg = string4;
                    Equals = obj2;
                    charSequence = "0";
                } catch (Exception error23) {
                    error = error23;
                    text3 = "]";
                    text4 = TNConstants.LEFT_SQUARE_BRACKET;
                    charSequence = "0";
                }
            } catch (Exception error24) {
                error = error24;
                text3 = "]";
                text4 = TNConstants.LEFT_SQUARE_BRACKET;
                charSequence = "0";
                Equals = ">>><<<:";
            }
        } else {
            if (index != TYPE_CONTACT) {
                RecentContactEntity recentContactEntity2 = new RecentContactEntity();
                recentContactEntity2.lastMsgId = sessionList.message_id;
                recentContactEntity2.sessionType = 5;
                recentContactEntity2.sessionId = sessionList.sessionkey;
                recentContactEntity2.venderType = sessionList.label;
                if (!TextUtils.equals("en_US", DDSessionLogUtils.getLanguage()) || TextUtils.isEmpty(sessionList.nameEn)) {
                    text22 = (!TextUtils.equals("zh_CN", DDSessionLogUtils.getLanguage()) || TextUtils.isEmpty(sessionList.nameCn)) ? sessionList.realName : sessionList.nameCn;
                } else {
                    text22 = sessionList.nameEn;
                }
                recentContactEntity2.name = text22;
                recentContactEntity2.pid = sessionList.message_body_chatinfo_pid;
                recentContactEntity2.venderQuality = sessionList.venderQuality;
                recentContactEntity2.opt = sessionList.opt;
                recentContactEntity2.topTimestamp = sessionList.topTimeStamp;
                recentContactEntity2.bbtf = sessionList.bbtf;
                recentContactEntity2.venderLabelIcons = sessionList.venderLabelIcons;
                recentContactEntity2.jumpInfo = sessionList.jumpInfo;
                recentContactEntity2.ddSessionExt = sessionList.ddSessionExt;
                try {
                    recentContactEntity2.unread = (int) sessionList.unreadCount;
                } catch (Exception error25) {
                    LogProxy.e(TAG, ">>><<<:", error25);
                }
                if (handleLastMsgAndTimestamp(recentContactEntity2, text2, sessionList) == null) {
                    return null;
                }
                try {
                    recentContactEntity2.avatar = sessionList.avatar;
                } catch (Exception error26) {
                    LogProxy.e(TAG, ">>><<<:", error26);
                }
                return recentContactEntity2;
            }
            RecentContactEntity recentContactEntity3 = new RecentContactEntity();
            recentContactEntity3.lastMsgId = sessionList.message_id;
            recentContactEntity3.sessionType = 1;
            int index17 = sessionList.businessType;
            recentContactEntity3.businessType = index17;
            recentContactEntity3.jumpLink = sessionList.jumpLink;
            recentContactEntity3.toPin = sessionList.toPin;
            recentContactEntity3.toApp = sessionList.toApp;
            recentContactEntity3.sessionId = sessionList.sessionkey;
            recentContactEntity3.avatar = sessionList.avatar;
            recentContactEntity3.name = sessionList.realName;
            recentContactEntity3.lastMsgDate = sessionList.message_datetime;
            recentContactEntity3.opt = sessionList.opt;
            recentContactEntity3.topTimestamp = sessionList.topTimeStamp;
            recentContactEntity3.sessionAppId = sessionList.sessionAppId;
            recentContactEntity3.ddSessionExt = sessionList.ddSessionExt;
            recentContactEntity3.unread = index17 == 3 ? (int) sessionList.unreadCount : 0;
            if (index17 == 3) {
                try {
                    if (TextUtils.isEmpty(sessionList.content)) {
                        recentContactEntity3.lastMsg = "";
                        return recentContactEntity3;
                    }
                    JSONObject json3 = new JSONObject(sessionList.content);
                    String string9 = json3.getString("type");
                    TcpDownChatMsg tcpDownChatMsg3 = (TcpDownChatMsg) GsonFactory.getInstance().formJson(sessionList.content, TcpDownChatMsg.class);
                    if ("1".equals(json3.optString("delFlag"))) {
                        recentContactEntity3.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63765);
                        return recentContactEntity3;
                    }
                    if (TextUtils.equals(string9, DDMessageType.MESSAGE_REVOKE_MESSAGE)) {
                        recentContactEntity3.lastMsg = TextUtils.equals(tcpDownChatMsg3.from.pin, text2) ? JdSdk.getInstance().getApplicationContext().getString(c.field63780) : JdSdk.getInstance().getApplicationContext().getString(c.field63781);
                        return recentContactEntity3;
                    }
                    if (TextUtils.equals(string9, "chat_message")) {
                        if (TextUtils.equals(tcpDownChatMsg3.body.type, "text")) {
                            if (isRichText(tcpDownChatMsg3.body.content)) {
                                string = JdSdk.getInstance().getApplicationContext().getString(c.field63773);
                            } else {
                                String text8 = tcpDownChatMsg3.body.content;
                                recentContactEntity3.lastMsg = text8;
                                string = replaceUrl(text8);
                            }
                        } else if (TextUtils.equals(tcpDownChatMsg3.body.type, "image")) {
                            string = JdSdk.getInstance().getApplicationContext().getString(c.field63769);
                        } else if (TextUtils.equals(tcpDownChatMsg3.body.type, "video")) {
                            string = JdSdk.getInstance().getApplicationContext().getString(c.field63776);
                        } else {
                            if (!TextUtils.equals(tcpDownChatMsg3.body.type, "file")) {
                                if (TextUtils.equals(tcpDownChatMsg3.body.type, UnAddressConstants.ADDRESS_TYPE_VOICE)) {
                                    string = JdSdk.getInstance().getApplicationContext().getString(c.field63777);
                                } else if ("template2".equals(tcpDownChatMsg3.body.type)) {
                                    TcpChatMsgBody.Template template6 = tcpDownChatMsg3.body.template;
                                    String desc4 = template6 != null ? template6.getDesc() : null;
                                    if (TextUtils.isEmpty(desc4)) {
                                        desc4 = JdSdk.getInstance().getApplicationContext().getString(c.f63756d0);
                                    }
                                    recentContactEntity3.lastMsg = desc4;
                                }
                                return recentContactEntity3;
                            }
                            string = JdSdk.getInstance().getApplicationContext().getString(c.field63768);
                        }
                        recentContactEntity3.lastMsg = string;
                        return recentContactEntity3;
                    }
                } catch (Exception error27) {
                    LogProxy.e(TAG, error27.toString());
                    recentContactEntity3.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.f63756d0);
                    return recentContactEntity3;
                }
            }
            try {
                JSONObject json4 = new JSONObject(sessionList.content);
                if ("1".equals(json4.optString("delFlag"))) {
                    recentContactEntity3.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63765);
                    return recentContactEntity3;
                }
                String string10 = json4.getString("type");
                TcpDownChatMsg tcpDownChatMsg4 = (TcpDownChatMsg) GsonFactory.getInstance().formJson(sessionList.content, TcpDownChatMsg.class);
                if (!TextUtils.equals(string10, "chat_message")) {
                    if (TextUtils.equals(string10, DDMessageType.MESSAGE_REVOKE_MESSAGE)) {
                        recentContactEntity3.lastMsg = TextUtils.equals(tcpDownChatMsg4.from.pin, text2) ? JdSdk.getInstance().getApplicationContext().getString(c.field63780) : JdSdk.getInstance().getApplicationContext().getString(c.field63781);
                        return recentContactEntity3;
                    }
                    return recentContactEntity3;
                }
                if (TextUtils.equals(tcpDownChatMsg4.body.type, "text")) {
                    if (isRichText(tcpDownChatMsg4.body.content)) {
                        string2 = JdSdk.getInstance().getApplicationContext().getString(c.field63773);
                    } else {
                        String text9 = tcpDownChatMsg4.body.content;
                        recentContactEntity3.lastMsg = text9;
                        string2 = replaceUrl(text9);
                    }
                } else {
                    if (!TextUtils.equals(tcpDownChatMsg4.body.type, "image")) {
                        if (TextUtils.equals(tcpDownChatMsg4.body.type, "video")) {
                            string2 = JdSdk.getInstance().getApplicationContext().getString(c.field63776);
                        } else if ("template2".equals(tcpDownChatMsg4.body.type)) {
                            try {
                                TcpChatMsgBody.Template template7 = tcpDownChatMsg4.body.template;
                                String desc5 = template7 != null ? template7.getDesc() : null;
                                if (TextUtils.isEmpty(desc5)) {
                                    desc5 = JdSdk.getInstance().getApplicationContext().getString(c.field63778);
                                }
                                recentContactEntity3.lastMsg = desc5;
                            } catch (Exception error28) {
                                LogProxy.e(TAG, ">>><<<:", error28);
                            }
                        }
                        return recentContactEntity3;
                    }
                    string2 = JdSdk.getInstance().getApplicationContext().getString(c.field63769);
                }
                recentContactEntity3.lastMsg = string2;
                return recentContactEntity3;
            } catch (Exception error29) {
                LogProxy.e(TAG, error29.toString());
            }
        }
    }

    public static void deAssignContent(@Nullable DDBaseMsg dDBaseMsg) {
        String text2;
        TcpChatMsgBody tcpChatMsgBody;
        try {
            if (dDBaseMsg instanceof TcpDownChatMsg) {
                text2 = ((TcpDownChatMsg) dDBaseMsg).body.contentToC;
                if (TextUtils.isEmpty(text2)) {
                    return;
                } else {
                    tcpChatMsgBody = ((TcpDownChatMsg) dDBaseMsg).body;
                }
            } else {
                if (!(dDBaseMsg instanceof TcpUpChatMsg)) {
                    return;
                }
                text2 = ((TcpUpChatMsg) dDBaseMsg).body.contentToC;
                if (TextUtils.isEmpty(text2)) {
                    return;
                } else {
                    tcpChatMsgBody = ((TcpUpChatMsg) dDBaseMsg).body;
                }
            }
            tcpChatMsgBody.content = text2;
        } catch (Exception error11) {
            LogProxy.e("deAssignContent", error11.getMessage());
        }
    }

    private static boolean disableAiGroupSwitch() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "aiGroupSwitch", "isDowngrade", "1"));
    }

    private static boolean disableGroupEntryNewStyle() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "groupEntrySwitch", "isDowngrade", "0"));
    }

    private static boolean disableGroupMarkdownLastMsgOpt() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "groupMarkdownLastMsgOptSwitch", "isDowngrade", "0"));
    }

    private static boolean disableNetSessionUnreadCount() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "netSessionUnreadCount", "isDowngrade", "0"));
    }

    /* JADX WARN: Code duplicated, block: B:170:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:172:0x03e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:175:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:222:0x04d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:223:0x04d8  */
    public static String getLastMsgTagForTemplate2(String text2) {
        TcpChatMsgBody.Action action;
        String text22;
        String text3;
        String text4;
        String strOptString;
        String strOptString2;
        TcpDownChatMsg tcpDownChatMsg;
        TcpChatMsgBody tcpChatMsgBody;
        TcpChatMsgBody.Template template;
        TcpChatMsgBody.Action action2;
        String text5;
        String text6;
        String strOptString3;
        String strOptString4;
        DDCombineTemplate.TplData tplData;
        String string = JdSdk.getInstance().getApplicationContext().getString(c.field63775);
        if (TextUtils.isEmpty(text2)) {
            return string;
        }
        JDJSONObject object = JDJSON.parseObject(text2);
        DDBaseMsg socketMessage = toSocketMessage(text2);
        String text7 = "title";
        if (!object.containsKey("body")) {
            try {
                TcpChatMsgBody.Template template2 = socketMessage.template;
                if (template2 != null) {
                    String desc = template2.getDesc();
                    if (!TextUtils.isEmpty(desc)) {
                        return desc;
                    }
                    if (DDTemplateType.NATIVE_ID_00020010.equals(template2.nativeId)) {
                        String messageCenterLastMessageTipContent = getMessageCenterLastMessageTipContent(socketMessage, "1");
                        return TextUtils.isEmpty(messageCenterLastMessageTipContent) ? JdSdk.getInstance().getApplicationContext().getString(c.C) : messageCenterLastMessageTipContent;
                    }
                    if (DDTemplateType.NATIVE_ID_00020020.equals(template2.nativeId)) {
                        String messageCenterLastMessageTipContent2 = getMessageCenterLastMessageTipContent(socketMessage, "1");
                        return TextUtils.isEmpty(messageCenterLastMessageTipContent2) ? JdSdk.getInstance().getApplicationContext().getString(c.L) : messageCenterLastMessageTipContent2;
                    }
                    if (!DDTemplateType.NATIVE_ID_00020040.equals(template2.nativeId) && !DDTemplateType.NATIVE_ID_00020041.equals(template2.nativeId)) {
                        if (DDTemplateType.NATIVE_ID_00020050.equals(template2.nativeId)) {
                            return JdSdk.getInstance().getApplicationContext().getString(c.Z);
                        }
                        if (DDTemplateType.NATIVE_ID_00020051.equals(template2.nativeId)) {
                            return JdSdk.getInstance().getApplicationContext().getString(c.R);
                        }
                        if (!DDTemplateType.NATIVE_ID_00020060.equals(template2.nativeId)) {
                            if (DDTemplateType.NATIVE_ID_00020012.equals(template2.nativeId)) {
                                String messageCenterLastMessageTipContent3 = getMessageCenterLastMessageTipContent(socketMessage, "1");
                                return TextUtils.isEmpty(messageCenterLastMessageTipContent3) ? JdSdk.getInstance().getApplicationContext().getString(c.f63752b0) : messageCenterLastMessageTipContent3;
                            }
                            if (!DDTemplateType.NATIVE_ID_00020011.equals(template2.nativeId) && ((action = socketMessage.action) == null || !"trans.to.im".equals(action.code))) {
                                if (!DDTemplateType.NATIVE_ID_00020030.equals(template2.nativeId) && !DDTemplateType.NATIVE_ID_00020031.equals(template2.nativeId) && !DDTemplateType.NATIVE_ID_00020032.equals(template2.nativeId)) {
                                    if (DDTemplateType.NATIVE_ID_00020080.equals(template2.nativeId)) {
                                        return JdSdk.getInstance().getApplicationContext().getString(c.S);
                                    }
                                    if (DDTemplateType.NATIVE_ID_00020002.equals(template2.nativeId)) {
                                        String messageCenterLastMessageTipContent4 = getMessageCenterLastMessageTipContent(socketMessage, "1");
                                        return TextUtils.isEmpty(messageCenterLastMessageTipContent4) ? JdSdk.getInstance().getApplicationContext().getString(c.V) : messageCenterLastMessageTipContent4;
                                    }
                                    if (DDTemplateType.NATIVE_ID_00020101.equals(template2.nativeId)) {
                                        return JdSdk.getInstance().getApplicationContext().getString(c.U);
                                    }
                                    if (DDTemplateType.NATIVE_ID_00020023.equals(template2.nativeId)) {
                                        return JdSdk.getInstance().getApplicationContext().getString(c.f63754c0);
                                    }
                                    if (DDTemplateType.NATIVE_ID_00020021.equals(template2.nativeId)) {
                                        String messageCenterLastMessageTipContent5 = getMessageCenterLastMessageTipContent(socketMessage, "0");
                                        return TextUtils.isEmpty(messageCenterLastMessageTipContent5) ? JdSdk.getInstance().getApplicationContext().getString(c.W) : messageCenterLastMessageTipContent5;
                                    }
                                    if (DDTemplateType.NATIVE_ID_00020022.equals(template2.nativeId)) {
                                        return JdSdk.getInstance().getApplicationContext().getString(c.I);
                                    }
                                    if (DDTemplateType.NATIVE_ID_00020001.equals(template2.nativeId)) {
                                        return JdSdk.getInstance().getApplicationContext().getString(c.P);
                                    }
                                    if (DDTemplateType.NATIVE_ID_00020100.equals(template2.nativeId)) {
                                        return JdSdk.getInstance().getApplicationContext().getString(c.D);
                                    }
                                    if (!TextUtils.isEmpty(template2.code) && DDTemplateType.TEMPLATE_CODE_SKILL_GROUP.equals(template2.code)) {
                                        return JdSdk.getInstance().getApplicationContext().getString(c.f63750a0);
                                    }
                                    String text8 = template2.nativeId;
                                    text22 = DDTemplateType.NATIVE_ID_00020091;
                                    if (text22.equals(text8)) {
                                        return JdSdk.getInstance().getApplicationContext().getString(c.G);
                                    }
                                    if (DDTemplateType.NATIVE_ID_00020200.equals(template2.nativeId)) {
                                        return JdSdk.getInstance().getApplicationContext().getString(c.H);
                                    }
                                    if (DDTemplateType.NATIVE_ID_40100080.equals(template2.nativeId)) {
                                        return TNConstants.LEFT_SQUARE_BRACKET + getMessageCenterLastMessageTipContent(socketMessage, "0") + "]";
                                    }
                                    if (DDTemplateType.NATIVE_ID_40100081.equals(template2.nativeId)) {
                                        return TNConstants.LEFT_SQUARE_BRACKET + getMessageCenterLastMessageTipContent(socketMessage, "1") + "]";
                                    }
                                    if (DDTemplateType.NATIVE_ID_40100085.equals(template2.nativeId)) {
                                        return TNConstants.LEFT_SQUARE_BRACKET + getMessageCenterLastMessageTipContent(socketMessage, "0") + "]";
                                    }
                                    if (DDTemplateType.NATIVE_ID_40100082.equals(template2.nativeId)) {
                                        return TNConstants.LEFT_SQUARE_BRACKET + getMessageCenterLastMessageTipContent(socketMessage, "0") + "]";
                                    }
                                    if (DDTemplateType.NATIVE_ID_40100101.equals(template2.nativeId)) {
                                        return JdSdk.getInstance().getApplicationContext().getString(c.P);
                                    }
                                }
                                return JdSdk.getInstance().getApplicationContext().getString(c.T);
                            }
                            return JdSdk.getInstance().getApplicationContext().getString(c.f63752b0);
                        }
                        text22 = DDTemplateType.NATIVE_ID_00020091;
                        try {
                            text4 = "tplData";
                            try {
                                text3 = "";
                                try {
                                    strOptString = new JSONObject(socketMessage.data).optJSONObject(text4).optString(text7, text3);
                                } catch (Exception error11) {
                                    error = error11;
                                    error.printStackTrace();
                                    strOptString = text3;
                                }
                            } catch (Exception error12) {
                                error = error12;
                                text3 = "";
                            }
                        } catch (Exception error13) {
                            error = error13;
                            text3 = "";
                            text4 = "tplData";
                        }
                        try {
                            strOptString2 = new JSONObject(socketMessage.data).optJSONObject(text4).optString("desc", text3);
                        } catch (Exception error14) {
                            error14.printStackTrace();
                            strOptString2 = text3;
                        }
                        if (text22.equals(template2.nativeId)) {
                            return !TextUtils.isEmpty(strOptString) ? strOptString : JdSdk.getInstance().getApplicationContext().getString(c.E);
                        }
                        if (!DDTemplateType.NATIVE_ID_00020070.equals(template2.nativeId) && !TextUtils.equals(DDTemplateType.NATIVE_ID_40100072, template2.nativeId)) {
                            if (DDTemplateType.NATIVE_ID_00020024.equals(template2.nativeId)) {
                                if (TextUtils.isEmpty(strOptString)) {
                                    return !TextUtils.isEmpty(strOptString2) ? strOptString2 : JdSdk.getInstance().getApplicationContext().getString(c.J);
                                }
                                return strOptString;
                            }
                            if (DDTemplateType.NATIVE_ID_00020092.equals(template2.nativeId)) {
                                return !TextUtils.isEmpty(strOptString) ? strOptString : JdSdk.getInstance().getApplicationContext().getString(c.Q);
                            }
                            if (DDTemplateType.NATIVE_ID_00020025.equals(template2.nativeId)) {
                                return !TextUtils.isEmpty(strOptString) ? strOptString : JdSdk.getInstance().getApplicationContext().getString(c.K);
                            }
                        }
                        return !TextUtils.isEmpty(strOptString) ? strOptString : JdSdk.getInstance().getApplicationContext().getString(c.Y);
                    }
                    return JdSdk.getInstance().getApplicationContext().getString(c.O);
                }
            } catch (Exception error15) {
                error15.printStackTrace();
            }
        } else if ((socketMessage instanceof TcpDownChatMsg) && (tcpChatMsgBody = (tcpDownChatMsg = (TcpDownChatMsg) socketMessage).body) != null && (template = tcpChatMsgBody.template) != null) {
            String desc2 = template.getDesc();
            if (!TextUtils.isEmpty(desc2)) {
                return desc2;
            }
            if (DDTemplateType.NATIVE_ID_00020010.equals(template.nativeId)) {
                String messageCenterLastMessageTipContentByTCPBody = getMessageCenterLastMessageTipContentByTCPBody(tcpDownChatMsg, "1");
                return TextUtils.isEmpty(messageCenterLastMessageTipContentByTCPBody) ? JdSdk.getInstance().getApplicationContext().getString(c.C) : messageCenterLastMessageTipContentByTCPBody;
            }
            if (DDTemplateType.NATIVE_ID_00020020.equals(template.nativeId)) {
                String messageCenterLastMessageTipContentByTCPBody2 = getMessageCenterLastMessageTipContentByTCPBody(tcpDownChatMsg, "1");
                return TextUtils.isEmpty(messageCenterLastMessageTipContentByTCPBody2) ? JdSdk.getInstance().getApplicationContext().getString(c.L) : messageCenterLastMessageTipContentByTCPBody2;
            }
            if (DDTemplateType.NATIVE_ID_00020040.equals(template.nativeId) || DDTemplateType.NATIVE_ID_00020041.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.O);
            }
            if (DDTemplateType.NATIVE_ID_00020050.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.Z);
            }
            if (DDTemplateType.NATIVE_ID_00020051.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.R);
            }
            if (DDTemplateType.NATIVE_ID_00020060.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.F);
            }
            if (DDTemplateType.NATIVE_ID_00020012.equals(template.nativeId)) {
                String messageCenterLastMessageTipContentByTCPBody3 = getMessageCenterLastMessageTipContentByTCPBody(tcpDownChatMsg, "1");
                return TextUtils.isEmpty(messageCenterLastMessageTipContentByTCPBody3) ? JdSdk.getInstance().getApplicationContext().getString(c.f63752b0) : messageCenterLastMessageTipContentByTCPBody3;
            }
            if (DDTemplateType.NATIVE_ID_00020011.equals(template.nativeId) || ((action2 = tcpDownChatMsg.body.action) != null && "trans.to.im".equals(action2.code))) {
                return JdSdk.getInstance().getApplicationContext().getString(c.f63752b0);
            }
            if (DDTemplateType.NATIVE_ID_00020030.equals(template.nativeId) || DDTemplateType.NATIVE_ID_00020031.equals(template.nativeId) || DDTemplateType.NATIVE_ID_00020032.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.T);
            }
            if (DDTemplateType.NATIVE_ID_00020080.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.S);
            }
            if (DDTemplateType.NATIVE_ID_00020002.equals(template.nativeId)) {
                String messageCenterLastMessageTipContentByTCPBody4 = getMessageCenterLastMessageTipContentByTCPBody(tcpDownChatMsg, "1");
                return TextUtils.isEmpty(messageCenterLastMessageTipContentByTCPBody4) ? JdSdk.getInstance().getApplicationContext().getString(c.V) : messageCenterLastMessageTipContentByTCPBody4;
            }
            if (DDTemplateType.NATIVE_ID_00020101.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.U);
            }
            if (DDTemplateType.NATIVE_ID_00020023.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.f63754c0);
            }
            if (DDTemplateType.NATIVE_ID_00020021.equals(template.nativeId)) {
                String messageCenterLastMessageTipContentByTCPBody5 = getMessageCenterLastMessageTipContentByTCPBody(tcpDownChatMsg, "0");
                return TextUtils.isEmpty(messageCenterLastMessageTipContentByTCPBody5) ? JdSdk.getInstance().getApplicationContext().getString(c.W) : messageCenterLastMessageTipContentByTCPBody5;
            }
            if (DDTemplateType.NATIVE_ID_00020022.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.I);
            }
            if (DDTemplateType.NATIVE_ID_00020001.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.P);
            }
            if (DDTemplateType.NATIVE_ID_00020100.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.D);
            }
            if (!TextUtils.isEmpty(template.code) && DDTemplateType.TEMPLATE_CODE_SKILL_GROUP.equals(template.code)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.f63750a0);
            }
            if (DDTemplateType.NATIVE_ID_00020091.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.G);
            }
            if (DDTemplateType.NATIVE_ID_40100050.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.B);
            }
            if (DDTemplateType.NATIVE_ID_40100080.equals(template.nativeId)) {
                return TNConstants.LEFT_SQUARE_BRACKET + getMessageCenterLastMessageTipContentByTCPBody(tcpDownChatMsg, "0") + "]";
            }
            if (DDTemplateType.NATIVE_ID_40100081.equals(template.nativeId)) {
                return TNConstants.LEFT_SQUARE_BRACKET + getMessageCenterLastMessageTipContentByTCPBody(tcpDownChatMsg, "1") + "]";
            }
            if (DDTemplateType.NATIVE_ID_40100085.equals(template.nativeId)) {
                return TNConstants.LEFT_SQUARE_BRACKET + getMessageCenterLastMessageTipContentByTCPBody(tcpDownChatMsg, "0") + "]";
            }
            if (DDTemplateType.NATIVE_ID_40100082.equals(template.nativeId)) {
                return TNConstants.LEFT_SQUARE_BRACKET + getMessageCenterLastMessageTipContentByTCPBody(tcpDownChatMsg, "0") + "]";
            }
            if (DDTemplateType.NATIVE_ID_00000001.equals(template.nativeId)) {
                DDCombineTemplate dDCombineTemplate = (DDCombineTemplate) GsonFactory.getInstance().formJson(tcpDownChatMsg.body.data, DDCombineTemplate.class);
                if (dDCombineTemplate != null && (tplData = dDCombineTemplate.tplData) != null && tplData.templates != null && !TextUtils.isEmpty(tplData.style) && TextUtils.equals(dDCombineTemplate.tplData.style, "menuAndQuickcard")) {
                    return JdSdk.getInstance().getApplicationContext().getString(c.M);
                }
            } else if (DDTemplateType.NATIVE_ID_40100101.equals(template.nativeId)) {
                return JdSdk.getInstance().getApplicationContext().getString(c.P);
            }
            tcpDownChatMsg.body.data = convertBodyData2JsonStr(text2);
            try {
                text5 = "tplData";
                try {
                    try {
                        text7 = text7;
                        text6 = "";
                        try {
                            strOptString3 = new JSONObject(tcpDownChatMsg.body.data).optJSONObject(text5).optString(text7, text6);
                        } catch (Exception error16) {
                            error = error16;
                            error.printStackTrace();
                            strOptString3 = text6;
                        }
                    } catch (Exception error17) {
                        error = error17;
                        text6 = "";
                        error.printStackTrace();
                        strOptString3 = text6;
                        strOptString4 = new JSONObject(tcpDownChatMsg.body.data).optJSONObject(text5).optString("desc", text6);
                        if (DDTemplateType.NATIVE_ID_00020091.equals(template.nativeId)) {
                            if (TextUtils.isEmpty(strOptString3)) {
                                return JdSdk.getInstance().getApplicationContext().getString(c.E);
                            }
                            return strOptString3;
                        }
                        if (DDTemplateType.NATIVE_ID_00020070.equals(template.nativeId)) {
                        }
                        if (TextUtils.isEmpty(strOptString3)) {
                            return JdSdk.getInstance().getApplicationContext().getString(c.Y);
                        }
                        return strOptString3;
                    }
                    strOptString4 = new JSONObject(tcpDownChatMsg.body.data).optJSONObject(text5).optString("desc", text6);
                } catch (Exception error18) {
                    error18.printStackTrace();
                    strOptString4 = text6;
                }
            } catch (Exception error19) {
                error = error19;
                text5 = "tplData";
            }
            if (DDTemplateType.NATIVE_ID_00020091.equals(template.nativeId)) {
                if (TextUtils.isEmpty(strOptString3)) {
                    return strOptString3;
                }
                return JdSdk.getInstance().getApplicationContext().getString(c.E);
            }
            if (!DDTemplateType.NATIVE_ID_00020070.equals(template.nativeId) || TextUtils.equals(DDTemplateType.NATIVE_ID_40100072, template.nativeId)) {
                if (TextUtils.isEmpty(strOptString3)) {
                    return strOptString3;
                }
                return JdSdk.getInstance().getApplicationContext().getString(c.Y);
            }
            if (DDTemplateType.NATIVE_ID_00020024.equals(template.nativeId)) {
                if (TextUtils.isEmpty(strOptString3)) {
                    return !TextUtils.isEmpty(strOptString4) ? strOptString4 : JdSdk.getInstance().getApplicationContext().getString(c.J);
                }
                return strOptString3;
            }
            if (DDTemplateType.NATIVE_ID_00020092.equals(template.nativeId)) {
                return !TextUtils.isEmpty(strOptString3) ? strOptString3 : JdSdk.getInstance().getApplicationContext().getString(c.Q);
            }
            if (DDTemplateType.NATIVE_ID_00020025.equals(template.nativeId)) {
                return !TextUtils.isEmpty(strOptString3) ? strOptString3 : JdSdk.getInstance().getApplicationContext().getString(c.K);
            }
            if (TextUtils.equals(template.nativeId, DDTemplateType.NATIVE_ID_RED_PACKET)) {
                String string2 = JdSdk.getInstance().getApplicationContext().getString(c.X);
                try {
                    String text9 = tcpDownChatMsg.body.data;
                    if (!TextUtils.isEmpty(text9)) {
                        strOptString3 = (text9.startsWith(TNConstants.LEFT_SQUARE_BRACKET) ? new JSONArray(text9).getJSONObject(0) : new JSONObject(text9)).optJSONObject("redpacket").optString(text7, text6);
                    }
                    return string2 + strOptString3;
                } catch (Exception error21) {
                    error21.printStackTrace();
                    return string2;
                }
            }
        }
        return string;
    }

    public static String getMessageCenterLastMessageTipContent(DDBaseMsg dDBaseMsg, String text2) {
        if (dDBaseMsg != null && dDBaseMsg.data != null) {
            try {
                if ("0".equals(text2)) {
                    return new JSONObject(dDBaseMsg.data).optJSONObject("tplData").optString("title", "");
                }
                if ("1".equals(text2)) {
                    return new JSONObject(dDBaseMsg.data).optJSONObject("tplData").optString("message", "");
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }
        return "";
    }

    public static String getMessageCenterLastMessageTipContentByTCPBody(TcpDownChatMsg tcpDownChatMsg, String text2) {
        TcpChatMsgBody tcpChatMsgBody;
        if (tcpDownChatMsg != null && (tcpChatMsgBody = tcpDownChatMsg.body) != null && tcpChatMsgBody.data != null) {
            try {
                if ("0".equals(text2)) {
                    return new JSONObject(tcpDownChatMsg.body.data).optJSONObject("tplData").optString("title", "");
                }
                if ("1".equals(text2)) {
                    return new JSONObject(tcpDownChatMsg.body.data).optJSONObject("tplData").optString("message", "");
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }
        return "";
    }

    public static String handleGroupSystemMsg(DDGroupSystemDownMsg dDGroupSystemDownMsg) {
        StringBuilder sb2;
        StringBuilder sb3;
        String string;
        StringBuilder sb4;
        StringBuilder sb5;
        String string2 = "";
        try {
            if (!TextUtils.equals(dDGroupSystemDownMsg.type, DDMessageType.MESSAGE_GROUP_ADMIN_SET)) {
                if (TextUtils.equals(dDGroupSystemDownMsg.type, DDMessageType.MESSAGE_GROUP_DELETE)) {
                    string = JdSdk.getInstance().getApplicationContext().getString(c.field63753);
                } else {
                    int index = 0;
                    if (TextUtils.equals(dDGroupSystemDownMsg.type, DDMessageType.MESSAGE_GROUP_MEMBER_DELETE)) {
                        if (TextUtils.equals(dDGroupSystemDownMsg.from.pin, UserUtil.getWJLoginHelper().getPin().toLowerCase())) {
                            String string3 = JdSdk.getInstance().getApplicationContext().getString(c.f63762g0);
                            while (index < dDGroupSystemDownMsg.body.members.size()) {
                                DDGroupSystemDownMsg.GroupSetInvitees groupSetInvitees = dDGroupSystemDownMsg.body.members.get(index);
                                if (index == dDGroupSystemDownMsg.body.members.size() - 1) {
                                    sb5 = new StringBuilder();
                                    sb5.append(string3);
                                    sb5.append(groupSetInvitees.nickName);
                                } else {
                                    sb5 = new StringBuilder();
                                    sb5.append(string3);
                                    sb5.append(groupSetInvitees.nickName);
                                    sb5.append("，");
                                }
                                string3 = sb5.toString();
                                index++;
                            }
                            sb3 = new StringBuilder();
                            sb3.append(string3);
                            sb3.append(JdSdk.getInstance().getApplicationContext().getString(c.field63763));
                            string = sb3.toString();
                        } else {
                            sb2 = new StringBuilder();
                            sb2.append(JdSdk.getInstance().getApplicationContext().getString(c.f63764h0));
                            sb2.append(dDGroupSystemDownMsg.body.nickName);
                            sb2.append(JdSdk.getInstance().getApplicationContext().getString(c.field63763));
                        }
                    } else if (TextUtils.equals(dDGroupSystemDownMsg.type, DDMessageType.MESSAGE_GROUP_MEMBER_IN)) {
                        if (TextUtils.isEmpty(dDGroupSystemDownMsg.body.invitation)) {
                            String text2 = dDGroupSystemDownMsg.body.nickName;
                            if (text2 != null && !TextUtils.isEmpty(text2)) {
                                string2 = dDGroupSystemDownMsg.body.nickName + JdSdk.getInstance().getApplicationContext().getString(c.f63760f0);
                            }
                            while (index < dDGroupSystemDownMsg.body.invitees.size()) {
                                DDGroupSystemDownMsg.GroupSetInvitees groupSetInvitees2 = dDGroupSystemDownMsg.body.invitees.get(index);
                                try {
                                    if (index == dDGroupSystemDownMsg.body.invitees.size() - 1) {
                                        sb4 = new StringBuilder();
                                        sb4.append(string2);
                                        sb4.append(!TextUtils.isEmpty(groupSetInvitees2.nickName) ? groupSetInvitees2.nickName : JdSdk.getInstance().getApplicationContext().getString(c.field63755));
                                    } else {
                                        sb4 = new StringBuilder();
                                        sb4.append(string2);
                                        sb4.append(!TextUtils.isEmpty(groupSetInvitees2.nickName) ? groupSetInvitees2.nickName : JdSdk.getInstance().getApplicationContext().getString(c.field63755));
                                        sb4.append("，");
                                    }
                                    string2 = sb4.toString();
                                } catch (Exception unused) {
                                }
                                index++;
                            }
                            sb3 = new StringBuilder();
                            sb3.append(string2);
                            sb3.append(JdSdk.getInstance().getApplicationContext().getString(c.field63759));
                            string = sb3.toString();
                        } else {
                            string = dDGroupSystemDownMsg.body.invitation;
                        }
                    } else if (TextUtils.equals(dDGroupSystemDownMsg.type, DDMessageType.MESSAGE_GROUP_SET)) {
                        if (TextUtils.isEmpty(dDGroupSystemDownMsg.body.notice)) {
                            String text22 = dDGroupSystemDownMsg.body.nickName;
                            if (text22 == null || TextUtils.isEmpty(text22)) {
                                sb3 = new StringBuilder();
                                sb3.append(JdSdk.getInstance().getApplicationContext().getString(c.field63755));
                                sb3.append(JdSdk.getInstance().getApplicationContext().getString(c.field63761));
                                string = sb3.toString();
                            } else {
                                sb2 = new StringBuilder();
                                sb2.append(dDGroupSystemDownMsg.body.nickName);
                                sb2.append(JdSdk.getInstance().getApplicationContext().getString(c.field63761));
                            }
                        } else {
                            string = dDGroupSystemDownMsg.body.notice;
                        }
                    } else {
                        if (!TextUtils.equals(dDGroupSystemDownMsg.type, DDMessageType.MESSAGE_GROUP_SET)) {
                            return "";
                        }
                        Integer numValueOf = Integer.valueOf(dDGroupSystemDownMsg.body.modifyFiled);
                        if ((numValueOf.intValue() & 1) == 1) {
                            sb2 = new StringBuilder();
                            sb2.append(dDGroupSystemDownMsg.body.nickName);
                            sb2.append(JdSdk.getInstance().getApplicationContext().getString(c.field63751));
                        } else {
                            if ((numValueOf.intValue() & 16) != 16) {
                                return "";
                            }
                            sb2 = new StringBuilder();
                            sb2.append(dDGroupSystemDownMsg.body.nickName);
                            sb2.append(JdSdk.getInstance().getApplicationContext().getString(c.field63749));
                            sb2.append(dDGroupSystemDownMsg.body.name);
                        }
                    }
                }
                return string;
            }
            if (TextUtils.equals(dDGroupSystemDownMsg.body.action, "SET_OWNER")) {
                sb2 = new StringBuilder();
                sb2.append(dDGroupSystemDownMsg.body.nickName);
                sb2.append(JdSdk.getInstance().getApplicationContext().getString(c.f63758e0));
                sb2.append(dDGroupSystemDownMsg.body.uid.nickName);
            } else {
                if (!TextUtils.equals(dDGroupSystemDownMsg.body.action, "ADD_ADMIN")) {
                    return "";
                }
                sb2 = new StringBuilder();
                sb2.append(dDGroupSystemDownMsg.body.nickName);
                sb2.append(JdSdk.getInstance().getApplicationContext().getString(c.A));
                sb2.append(dDGroupSystemDownMsg.body.uid.nickName);
                sb2.append(JdSdk.getInstance().getApplicationContext().getString(c.field63782));
            }
            string = sb2.toString();
            return string;
        } catch (Exception unused2) {
            return "";
        }
    }

    private static RecentContactEntity handleLastMsgAndTimestamp(RecentContactEntity recentContactEntity, String text2, SessionList sessionList) {
        if (recentContactEntity != null && sessionList != null && !TextUtils.isEmpty(text2)) {
            if (disableNetSessionUnreadCount()) {
                try {
                    long value = sessionList.message_datetime;
                    if (value == 0) {
                        return null;
                    }
                    recentContactEntity.lastMsgDate = value;
                } catch (Exception error11) {
                    LogProxy.e(TAG, ">>><<<:", error11);
                }
            } else {
                long value12 = sessionList.msgTimestamp;
                if (value12 <= 0) {
                    value12 = sessionList.message_datetime;
                }
                recentContactEntity.lastMsgDate = value12;
            }
            String strHandleSessionLastMsg = handleSessionLastMsg(recentContactEntity.unread, sessionList);
            if (!TextUtils.isEmpty(strHandleSessionLastMsg)) {
                recentContactEntity.lastMsg = strHandleSessionLastMsg;
            } else if (disableNetSessionUnreadCount() || sessionList.msgTimestamp > 0) {
                handleLastMsgWithSession(recentContactEntity, sessionList);
            }
        }
        return recentContactEntity;
    }

    private static void handleLastMsgWithSession(RecentContactEntity recentContactEntity, SessionList sessionList) {
        String string;
        String strReplaceUrl;
        if (recentContactEntity == null || sessionList == null) {
            return;
        }
        try {
            if ("html".equals(sessionList.message_body_type)) {
                recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63773);
                return;
            }
            if ("template".equals(sessionList.message_body_type)) {
                recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63775);
                return;
            }
            try {
                if ("template2".equals(sessionList.message_body_type)) {
                    String lastMsgTagForTemplate2 = getLastMsgTagForTemplate2(sessionList.content);
                    if (TextUtils.isEmpty(lastMsgTagForTemplate2)) {
                        lastMsgTagForTemplate2 = JdSdk.getInstance().getApplicationContext().getString(c.field63775);
                    }
                    recentContactEntity.lastMsg = lastMsgTagForTemplate2;
                    return;
                }
                if ("image".equals(sessionList.message_body_type)) {
                    recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63769);
                    return;
                }
                JDJSONObject object = null;
                String strOptString = "";
                if ("file".equals(sessionList.message_body_type)) {
                    try {
                        object = JDJSON.parseObject(sessionList.content);
                    } catch (Exception unused) {
                        LogProxy.e(TAG, "last msg2json error");
                    }
                    if (object != null) {
                        if (!object.containsKey("name") || object.optString("name") == null) {
                            LogProxy.e(TAG, "last object has no file name");
                        } else {
                            strOptString = object.optString("name");
                        }
                    }
                    recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63768) + strOptString;
                    return;
                }
                if (UnAddressConstants.ADDRESS_TYPE_VOICE.equals(sessionList.message_body_type)) {
                    recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63777);
                    return;
                }
                if ("eva".equals(sessionList.message_body_type)) {
                    recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63767);
                    return;
                }
                if (!"text".equals(sessionList.message_body_type)) {
                    if ("video".equals(sessionList.message_body_type)) {
                        recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63776);
                        return;
                    }
                    if (TextUtils.equals(sessionList.message_body_type, "sys")) {
                        try {
                            if (isReceiveRedPacketSystemMessage((TcpDownChatMsgResult) GsonFactory.getInstance().formJson(sessionList.content, TcpDownChatMsgResult.class))) {
                                recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.field63779);
                                return;
                            }
                            return;
                        } catch (Exception error11) {
                            error11.printStackTrace();
                            return;
                        }
                    }
                    if (TextUtils.equals(sessionList.message_body_type, "control")) {
                        try {
                            String strOptString2 = new JSONObject(sessionList.content).optJSONObject("body").optJSONObject("data").optString("message");
                            if (TextUtils.isEmpty(strOptString2)) {
                                strOptString2 = JdSdk.getInstance().getApplicationContext().getString(c.N);
                            }
                            recentContactEntity.lastMsg = strOptString2;
                            return;
                        } catch (Exception error12) {
                            recentContactEntity.lastMsg = JdSdk.getInstance().getApplicationContext().getString(c.N);
                            LogProxy.e(TAG, ">>><<<:", error12);
                            return;
                        }
                    }
                    return;
                }
                if (TextUtils.isEmpty(sessionList.content)) {
                    recentContactEntity.lastMsg = "";
                    return;
                }
                if (sessionList.state == 3) {
                    strReplaceUrl = JdSdk.getInstance().getApplicationContext().getString(c.field63766) + sessionList.content;
                } else {
                    try {
                        object = JDJSON.parseObject(sessionList.content);
                    } catch (Exception unused2) {
                        LogProxy.e(TAG, "last msg2json error");
                    }
                    if (object != null) {
                        if (!object.containsKey("body") || object.getString("body") == null) {
                            LogProxy.e(TAG, "last object has no body");
                        } else {
                            JDJSONObject object2 = JDJSON.parseObject(object.getString("body"));
                            if (!object2.containsKey("content") || object2.getString("content") == null) {
                                LogProxy.e(TAG, "last object has no content");
                            } else {
                                string = object2.getString("content");
                            }
                        }
                        recentContactEntity.lastMsg = "";
                        strReplaceUrl = replaceUrl(recentContactEntity.lastMsg);
                    } else {
                        string = sessionList.content;
                    }
                    recentContactEntity.lastMsg = string;
                    strReplaceUrl = replaceUrl(recentContactEntity.lastMsg);
                }
                recentContactEntity.lastMsg = strReplaceUrl;
                return;
                LogProxy.e(TAG, ">>><<<:", error);
            } catch (Exception error13) {
                LogProxy.e(TAG, "updateChatListItem() >>><<<:", error13);
            }
        } catch (Exception error14) {
            LogProxy.e(TAG, ">>><<<:", error14);
        }
    }

    private static String handleSessionLastMsg(int index, SessionList sessionList) {
        DDChatUserInfontity.Data data;
        try {
            if ("1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "sessionCustomJump", "disableCustomJump", "0")) || index > 0 || TextUtils.isEmpty(sessionList.jumpInfo)) {
                return "";
            }
            JSONObject json2 = new JSONObject(sessionList.jumpInfo);
            if (json2.optInt("sessionJump") != 2) {
                return "";
            }
            JSONObject jsonObjectOptJSONObject = json2.optJSONObject("labelConfig");
            String string = DDSharedPreferencesUtil.getString(DDSharedPreferencesUtil.Keys.CHAT_USER_INFO + UserUtil.getWJLoginHelper().getPin(), "");
            if (!TextUtils.isEmpty(string) && (data = (DDChatUserInfontity.Data) GsonFactory.getInstance().formJson(string, DDChatUserInfontity.Data.class)) != null && !TextUtils.isEmpty(data.userLabel)) {
                JSONObject json22 = jsonObjectOptJSONObject.getJSONObject(data.userLabel);
                if (json22.optInt(CartConstant.KEY_JUMPTYPE) == 2) {
                    String strOptString = json22.optString("jumpUrl");
                    String strOptString2 = json22.optString("jumpTip");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        return strOptString2;
                    }
                }
            }
        } catch (Exception error11) {
            LogProxy.e(TAG, error11.toString());
        }
        return "";
    }

    public static boolean isReceiveRedPacketSystemMessage(TcpDownChatMsgResult tcpDownChatMsgResult) {
        TcpDownChatMsgResult.Body body;
        return (tcpDownChatMsgResult == null || (body = tcpDownChatMsgResult.body) == null || body.flag != 2 || body.data == null) ? false : true;
    }

    public static boolean isRichText(String text2) {
        return RichTextUtils.isRichText(text2);
    }

    public static void putDdTnJson(RecentContactEntity recentContactEntity) {
        if (recentContactEntity != null) {
            try {
                int index = recentContactEntity.opt;
                int index12 = SessionList.SessionStatus.IS_TOP.mode;
                int index13 = (index & index12) == index12 ? 1 : 0;
                int index14 = SessionList.SessionStatus.IS_MUTE_MODE.mode;
                int index15 = (index & index14) == index14 ? 1 : 0;
                JSONObject json2 = new JSONObject();
                json2.put("avatar", recentContactEntity.avatar);
                json2.put("tnBusinessType", recentContactEntity.businessType);
                json2.put("lastMsg", recentContactEntity.lastMsg);
                json2.put("lastMsgDate", recentContactEntity.lastMsgDate);
                json2.put("name", recentContactEntity.name);
                json2.put("top", index13);
                json2.put("shied", index15);
                json2.put("pid", recentContactEntity.pid);
                json2.put("sessionId", recentContactEntity.sessionId);
                json2.put("tnSessionType", recentContactEntity.sessionType);
                json2.put("subKind", recentContactEntity.subKind);
                RecentContactEntity.ExternInfo externInfo = recentContactEntity.externInfo;
                if (externInfo != null) {
                    json2.put("sessionPhase", externInfo.sessionPhase);
                }
                RecentContactEntity.ExternInfo externInfo2 = recentContactEntity.externInfo;
                if (externInfo2 != null) {
                    json2.put("verifyCode", externInfo2.verifyCode);
                }
                json2.put("topTimestamp", recentContactEntity.topTimestamp);
                json2.put("unread", recentContactEntity.unread);
                json2.put("venderQuality", recentContactEntity.venderQuality);
                json2.put("venderType", recentContactEntity.venderType);
                json2.put("sessionAppId", recentContactEntity.sessionAppId);
                json2.put("bbtf", recentContactEntity.bbtf);
                json2.put("venderLabelIcons", recentContactEntity.venderLabelIcons);
                json2.put("jumpInfo", recentContactEntity.jumpInfo);
                json2.put("label", recentContactEntity.venderType);
                json2.put("ddSessionExt", recentContactEntity.ddSessionExt);
                if (!disableGroupEntryNewStyle()) {
                    if (!TextUtils.isEmpty(recentContactEntity.groupUserAvatars)) {
                        json2.put("groupUserAvatars", new JSONArray(recentContactEntity.groupUserAvatars));
                    }
                    if (!TextUtils.isEmpty(recentContactEntity.groupDesc)) {
                        json2.put("groupDesc", recentContactEntity.groupDesc);
                    }
                }
                recentContactEntity.ddTNJson = json2.toString();
            } catch (Exception error11) {
                LogProxy.e(TAG, error11.toString());
            }
        }
    }

    public static String replaceUrl(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return text2;
        }
        try {
            return PATTERN_URL.matcher(text2).replaceAll(JdSdk.getInstance().getApplicationContext().getString(c.field63770));
        } catch (Exception error11) {
            error11.printStackTrace();
            return text2;
        }
    }

    public static DDBaseMsg toSocketMessage(String text2) {
        DDBaseMsg dDBaseMsg;
        Exception error11;
        DDBaseMsg dDBaseMsg2 = null;
        try {
            if (TextUtils.isEmpty(text2)) {
                return null;
            }
            dDBaseMsg = (DDBaseMsg) GsonFactory.getInstance().formJson(text2, DDBaseMsg.class);
            try {
                Class<? extends DDBaseMsg> cls = DDMessageType.msgDownTypeClsMap.get(dDBaseMsg.type);
                if (cls != null) {
                    if (!(cls.newInstance() instanceof TcpDownSendMsgReadAck)) {
                        dDBaseMsg2 = (DDBaseMsg) GsonFactory.getInstance().formJson(text2, cls);
                        deAssignContent(dDBaseMsg2);
                        return dDBaseMsg2;
                    }
                    try {
                        try {
                            JSONArray jsonArray = new JSONObject(text2).getJSONArray("body");
                            if (jsonArray != null && jsonArray.length() > 0) {
                                TcpDownSendMsgReadAck tcpDownSendMsgReadAck = (TcpDownSendMsgReadAck) cls.newInstance();
                                tcpDownSendMsgReadAck.parse(dDBaseMsg, cls);
                                tcpDownSendMsgReadAck.msgReadAckBodys = new ArrayList<>();
                                for (int index = 0; index < jsonArray.length(); index++) {
                                    JSONObject json2 = jsonArray.getJSONObject(index);
                                    TcpDownSendMsgReadAck.Body body = new TcpDownSendMsgReadAck.Body();
                                    body.sessionId = json2.optString("sessionId");
                                    body.sid = json2.optString("sid");
                                    body.f36387id = json2.optString("id");
                                    body.datetime = json2.optString("datetime");
                                    body.mid = json2.optString("mid");
                                    tcpDownSendMsgReadAck.msgReadAckBodys.add(body);
                                }
                                return tcpDownSendMsgReadAck;
                            }
                        } catch (Exception unused) {
                            return (DDBaseMsg) GsonFactory.getInstance().formJson(text2, cls);
                        }
                    } catch (Exception error12) {
                        error12.printStackTrace();
                    }
                }
            } catch (Exception error13) {
                error11 = error13;
                LogProxy.e("TAG", "toSocketMessage.jsonString=" + text2 + "  #  Exception:" + error11.toString());
                error11.printStackTrace();
            }
            return dDBaseMsg;
        } catch (Exception error14) {
            dDBaseMsg = dDBaseMsg2;
            error11 = error14;
        }
        LogProxy.e("TAG", "toSocketMessage.jsonString=" + text2 + "  #  Exception:" + error11.toString());
        error11.printStackTrace();
        return dDBaseMsg;
    }
}
