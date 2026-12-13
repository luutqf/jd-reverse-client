package com.jingdong.common.deeplinkhelper.imhelper.session;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jd.framework.json.TypeToken;
import com.jingdong.app.mall.bundle.icssdk_log.LogProxy;
import com.jingdong.app.mall.bundle.smile.utils.GsonFactory;
import com.jingdong.common.R;
import com.jingdong.common.deeplinkhelper.imhelper.RecentContactEntity;
import com.jingdong.common.icssdk.AiGuideKeys;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.JdSdk;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/SessionLogRunnable.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MAX_SUBLIST_SIZE`、`TAG`。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>convertGroupSessionLog2MsgList</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>convertSessionLog2MsgList</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>convertSessionLogItem2MsgList</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getBody</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>needShowAtTestInMessgaeCenter</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>success</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>updateMsgList</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SessionLogRunnable implements Runnable {
    public static final int MAX_SUBLIST_SIZE = 30;
    public static final String TAG = "SessionLogRunnable";
    private CountDownLatch mDoneSignal;
    private JDJSONObject mRsp;
    private boolean mSyncPullMsg;

    public SessionLogRunnable(JDJSONObject jDJSONObject, CountDownLatch countDownLatch, boolean flag) {
        this.mRsp = jDJSONObject;
        this.mDoneSignal = countDownLatch;
        this.mSyncPullMsg = flag;
    }

    public static SessionList convertGroupSessionLog2MsgList(DDGroupSessionLogEntity.GroupSessionInfo groupSessionInfo) {
        SessionList sessionList = new SessionList();
        sessionList.sessionType = SessionConvertUtils.TYPE_GROUP;
        sessionList.sessionkey = groupSessionInfo.gid;
        sessionList.subKind = groupSessionInfo.subKind;
        sessionList.isDissolve = groupSessionInfo.isDissolve;
        sessionList.sessionType = groupSessionInfo.sessionType;
        sessionList.realName = groupSessionInfo.groupName;
        sessionList.avatar = groupSessionInfo.groupAvatar;
        sessionList.isShow = 1;
        sessionList.state = 0;
        sessionList.message_id = groupSessionInfo.lastMid;
        sessionList.setOpt(SessionList.SessionStatus.IS_MUTE_MODE, groupSessionInfo.shield > 0);
        sessionList.setOpt(SessionList.SessionStatus.IS_TOP, groupSessionInfo.top > 0);
        sessionList.topTimeStamp = groupSessionInfo.top;
        sessionList.lastReadMid = groupSessionInfo.lastReadMid;
        try {
            JSONObject json2 = new JSONObject();
            json2.put("subKind", groupSessionInfo.subKind);
            json2.put("sessionPhase", groupSessionInfo.sessionPhase);
            if (groupSessionInfo.sessionPhase != 0) {
                json2.put("verifyCode", groupSessionInfo.verifyCode);
            }
            sessionList.externInfo = json2.toString();
        } catch (Exception error11) {
            LogProxy.e(TAG, error11.toString());
        }
        try {
            if (TextUtils.isEmpty(groupSessionInfo.lastMsg)) {
                sessionList.message_datetime = groupSessionInfo.timestamp;
            } else {
                String text2 = groupSessionInfo.lastMsg;
                TcpDownChatMsg tcpDownChatMsg = (TcpDownChatMsg) GsonFactory.getInstance().formJson(text2, TcpDownChatMsg.class);
                sessionList.message_datetime = tcpDownChatMsg.timestamp;
                sessionList.content = text2;
                TcpChatMsgBody tcpChatMsgBody = tcpDownChatMsg.body;
                if (tcpChatMsgBody != null) {
                    DDGroupTcpChatMessageBody.ExtendSendInfo extendSendInfo = tcpChatMsgBody.param;
                    sessionList.RESERVED_WORD3 = (extendSendInfo == null || TextUtils.isEmpty(extendSendInfo.senderNickName)) ? JdSdk.getInstance().getApplicationContext().getString(R.string.icssdk_lib_group_replace_nickname) : tcpDownChatMsg.body.param.senderNickName;
                    if (TextUtils.equals(tcpDownChatMsg.body.type, "text") && needShowAtTestInMessgaeCenter(tcpDownChatMsg.body.atUsers, tcpDownChatMsg.from.pin)) {
                        sessionList.RESERVED_WORD1 = tcpDownChatMsg.f36378id;
                        sessionList.RESERVED_WORD2 = "0";
                    }
                }
            }
        } catch (Exception error12) {
            LogProxy.e(TAG, "Exception convertGroupSessionLog2MsgList: " + error12.toString());
            error12.printStackTrace();
        }
        return sessionList;
    }

    public static SessionList convertSessionLog2MsgList(DDGroupSessionLogEntity.GroupSessionInfo groupSessionInfo) {
        String text2;
        SessionList sessionList = new SessionList();
        sessionList.sessionType = SessionConvertUtils.TYPE_CONTACT;
        sessionList.sessionkey = groupSessionInfo.sessionId;
        sessionList.sessionType = groupSessionInfo.sessionType;
        sessionList.avatar = groupSessionInfo.avatar;
        sessionList.realName = groupSessionInfo.name;
        sessionList.isShow = 1;
        sessionList.state = 0;
        sessionList.message_id = groupSessionInfo.lastMid;
        sessionList.setOpt(SessionList.SessionStatus.IS_MUTE_MODE, groupSessionInfo.shield > 0);
        sessionList.setOpt(SessionList.SessionStatus.IS_TOP, groupSessionInfo.top > 0);
        sessionList.topTimeStamp = groupSessionInfo.top;
        sessionList.lastReadMid = groupSessionInfo.lastReadMid;
        String text22 = groupSessionInfo.lastMsg;
        try {
            TcpDownChatMsg tcpDownChatMsg = (TcpDownChatMsg) GsonFactory.getInstance().formJson(text22, TcpDownChatMsg.class);
            if (tcpDownChatMsg.from.pin.equals(UserUtil.getWJLoginHelper().getPin())) {
                sessionList.toPin = tcpDownChatMsg.f36377to.pin.toLowerCase();
                text2 = tcpDownChatMsg.f36377to.app;
            } else {
                sessionList.toPin = tcpDownChatMsg.from.pin.toLowerCase();
                text2 = tcpDownChatMsg.from.app;
            }
            sessionList.toApp = text2;
            if (TextUtils.isEmpty(sessionList.toPin)) {
                LogProxy.e(TAG, "handle down chatlist");
            }
            sessionList.message_datetime = tcpDownChatMsg.timestamp;
            sessionList.content = text22;
        } catch (Exception error11) {
            LogProxy.e(TAG, "Exception convertGroupSessionLog2MsgList: " + error11.toString());
            error11.printStackTrace();
        }
        return sessionList;
    }

    public static SessionList convertSessionLogItem2MsgList(DDGroupSessionLogEntity.GroupSessionInfo groupSessionInfo) {
        String strOptString;
        SessionList sessionList = new SessionList();
        sessionList.sessionType = SessionConvertUtils.TYPE_VENDER;
        sessionList.sessionkey = groupSessionInfo.venderId;
        sessionList.appId = groupSessionInfo.appId;
        sessionList.realName = TextUtils.isEmpty(groupSessionInfo.venderNameNew) ? groupSessionInfo.venderName : groupSessionInfo.venderNameNew;
        sessionList.label = groupSessionInfo.label;
        sessionList.avatar = !TextUtils.isEmpty(groupSessionInfo.venderImageUrl) ? groupSessionInfo.venderImageUrl : groupSessionInfo.avatar;
        sessionList.message_datetime = groupSessionInfo.time;
        sessionList.message_body_chatinfo_groupId = groupSessionInfo.groupId;
        sessionList.content = groupSessionInfo.message;
        sessionList.venderQuality = groupSessionInfo.venderQuality;
        sessionList.setOpt(SessionList.SessionStatus.IS_MUTE_MODE, groupSessionInfo.shield > 0);
        sessionList.setOpt(SessionList.SessionStatus.IS_TOP, groupSessionInfo.top > 0);
        sessionList.topTimeStamp = groupSessionInfo.top;
        if (!TextUtils.isEmpty(groupSessionInfo.message)) {
            try {
                JSONObject json2 = new JSONObject(groupSessionInfo.message);
                if (!TextUtils.isEmpty(json2.toString())) {
                    try {
                        if (TextUtils.equals(json2.optString("revokeFlag"), "1")) {
                            strOptString = TextUtils.equals(new JSONObject(json2.optString("from")).optString("pin"), UserUtil.getWJLoginHelper().getPin().toLowerCase()) ? JdSdk.getInstance().getApplicationContext().getString(R.string.icssdk_lib_revoke_by_master) : JdSdk.getInstance().getApplicationContext().getString(R.string.icssdk_lib_revoke_by_others);
                        } else {
                            strOptString = json2.getJSONObject("body").optString("content");
                        }
                        sessionList.content = strOptString;
                    } catch (Exception error11) {
                        LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.content error !!", error11);
                    }
                    try {
                        sessionList.message_body_type = json2.getJSONObject("body").optString("type");
                    } catch (Exception error12) {
                        LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.type error !!", error12);
                    }
                    JSONObject json22 = json2.getJSONObject("body").getJSONObject("chatinfo");
                    if (json22 != null && !TextUtils.isEmpty(json22.toString())) {
                        try {
                            sessionList.message_body_chatinfo_entry = json22.optString(AiGuideKeys.KEY_ENTRY);
                        } catch (Exception error13) {
                            LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.entry error !!", error13);
                        }
                        try {
                            sessionList.message_body_chatinfo_venderId = json22.optString("venderId");
                        } catch (Exception error14) {
                            LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.venderId error !!", error14);
                        }
                        try {
                            sessionList.message_body_chatinfo_pid = json22.optString("pid");
                        } catch (Exception error15) {
                            LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.pid error !!", error15);
                        }
                        try {
                            sessionList.message_body_chatinfo_orderId = json22.optString("orderId");
                        } catch (Exception error16) {
                            LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.orderId error !!", error16);
                        }
                    }
                }
            } catch (Exception error17) {
                LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< rebuild message object to json error !!", error17);
            }
        }
        try {
            if (!TextUtils.isEmpty(groupSessionInfo.pid)) {
                sessionList.message_body_chatinfo_pid = groupSessionInfo.pid;
            }
        } catch (Exception error18) {
            LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.pid error !!", error18);
        }
        return sessionList;
    }

    public static String getBody(JDJSONObject jDJSONObject) {
        return GsonFactory.getInstance().toJson(jDJSONObject.get("data"));
    }

    public static boolean needShowAtTestInMessgaeCenter(List<DDGroupAtUserInfo> list, String text2) {
        if (list != null) {
            for (int index = 0; index < list.size(); index++) {
                DDGroupAtUserInfo dDGroupAtUserInfo = list.get(index);
                if ((TextUtils.equals(dDGroupAtUserInfo.pin, UserUtil.getWJLoginHelper().getPin()) || TextUtils.equals(dDGroupAtUserInfo.pin, "dongdong_group_chat_at_all_users")) && !TextUtils.equals(text2, UserUtil.getWJLoginHelper().getPin())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean success(JDJSONObject jDJSONObject) {
        return jDJSONObject != null && TextUtils.equals("0", jDJSONObject.optString("code", "")) && TextUtils.equals("0", jDJSONObject.optString("subCode", ""));
    }

    private void updateMsgList(List<DDGroupSessionLogEntity.GroupSessionInfo> list) {
        SessionList sessionListConvertSessionLogItem2MsgList;
        SessionList sessionList = null;
        for (int index = 0; index < list.size(); index++) {
            try {
                DDGroupSessionLogEntity.GroupSessionInfo groupSessionInfo = list.get(index);
                int index12 = groupSessionInfo.sessionType;
                if (index12 == SessionConvertUtils.TYPE_GROUP) {
                    DDGroupChatInfo dDGroupChatInfo = new DDGroupChatInfo();
                    String text2 = groupSessionInfo.gid;
                    dDGroupChatInfo.gid = text2;
                    dDGroupChatInfo.avatar = groupSessionInfo.groupAvatar;
                    dDGroupChatInfo.name = groupSessionInfo.groupName;
                    DDGroupInfo.cacheGroupInfo.put(text2, dDGroupChatInfo);
                    SessionList sessionListConvertGroupSessionLog2MsgList = convertGroupSessionLog2MsgList(groupSessionInfo);
                    if (sessionListConvertGroupSessionLog2MsgList != null) {
                        SessionUtils.addSession(sessionListConvertGroupSessionLog2MsgList);
                    }
                    if (sessionListConvertGroupSessionLog2MsgList.subKind == 33 && !TextUtils.isEmpty(sessionListConvertGroupSessionLog2MsgList.externInfo) && ((RecentContactEntity.ExternInfo) JDJSON.parseObject(sessionListConvertGroupSessionLog2MsgList.externInfo, RecentContactEntity.ExternInfo.class)).sessionPhase == 1) {
                        sessionList = sessionListConvertGroupSessionLog2MsgList;
                    }
                } else if (index12 == SessionConvertUtils.TYPE_CONTACT) {
                    sessionListConvertSessionLogItem2MsgList = convertSessionLog2MsgList(groupSessionInfo);
                    if (sessionListConvertSessionLogItem2MsgList != null) {
                        SessionUtils.addSession(sessionListConvertSessionLogItem2MsgList);
                    }
                } else if (index12 == SessionConvertUtils.TYPE_VENDER) {
                    groupSessionInfo.message = groupSessionInfo.lastMsg;
                    groupSessionInfo.time = groupSessionInfo.timestamp;
                    sessionListConvertSessionLogItem2MsgList = convertSessionLogItem2MsgList(groupSessionInfo);
                    if (sessionListConvertSessionLogItem2MsgList != null) {
                        SessionUtils.addSession(sessionListConvertSessionLogItem2MsgList);
                    }
                }
            } catch (Exception unused) {
                return;
            } catch (Throwable error2) {
                throw error2;
            }
        }
        if (sessionList != null) {
            RecentContactEntity recentContactEntityConvertRecentItem = SessionConvertUtils.convertRecentItem(UserUtil.getWJLoginHelper().getPin().toLowerCase(), sessionList);
            SessionConvertUtils.putDdTnJson(recentContactEntityConvertRecentItem);
            if (recentContactEntityConvertRecentItem != null && recentContactEntityConvertRecentItem.ddTNJson != null) {
                JSONObject json2 = new JSONObject(recentContactEntityConvertRecentItem.ddTNJson);
                json2.put("top", 0);
                json2.put("shied", 0);
                recentContactEntityConvertRecentItem.ddTNJson = json2.toString();
            }
            DDAiGroupManager.getInstance().recentContactEntity = recentContactEntityConvertRecentItem;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                DDGroupSessionLogEntity dDGroupSessionLogEntity = (DDGroupSessionLogEntity) GsonFactory.getInstance().formJson(getBody(this.mRsp), DDGroupSessionLogEntity.class);
                if (success(this.mRsp) && dDGroupSessionLogEntity != null) {
                    DDSharedPreferencesUtil.putString(DDSharedPreferencesUtil.Keys.SESSION_FOLD, dDGroupSessionLogEntity.folding);
                    List list = (List) GsonFactory.getInstance().formJson(dDGroupSessionLogEntity.res, new TypeToken<List<DDGroupSessionLogEntity.GroupSessionInfo>>() { // from class: com.jingdong.common.deeplinkhelper.imhelper.session.SessionLogRunnable.1
                    }.getType());
                    if (list != null && !list.isEmpty()) {
                        int index = 0;
                        while (index < list.size()) {
                            int size = index + 30;
                            if (size > list.size()) {
                                size = list.size();
                            }
                            updateMsgList(list.subList(index, size));
                            index = size;
                        }
                    }
                }
            } catch (Exception error11) {
                LogProxy.e(TAG, error11.toString());
            }
        } finally {
            if (this.mDoneSignal != null) {
                this.mDoneSignal.countDown();
            }
        }
    }
}
