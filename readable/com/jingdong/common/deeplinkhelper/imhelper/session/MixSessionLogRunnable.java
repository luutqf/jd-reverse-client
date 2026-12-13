package com.jingdong.common.deeplinkhelper.imhelper.session;

import android.text.TextUtils;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.icssdk_log.LogProxy;
import com.jingdong.app.mall.bundle.smile.utils.GsonFactory;
import com.jingdong.common.utils.UserUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/MixSessionLogRunnable.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MAX_SUBLIST_SIZE`、`TAG`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>convertSessionLog2MsgList</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>updateMsgList</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MixSessionLogRunnable implements Runnable {
    public static final int MAX_SUBLIST_SIZE = 30;
    public static final String TAG = "MixSessionLogRunnable";
    private CountDownLatch mDoneSignal;
    private JDJSONObject mRsp;

    public MixSessionLogRunnable(JDJSONObject jDJSONObject, CountDownLatch countDownLatch) {
        this.mRsp = jDJSONObject;
        this.mDoneSignal = countDownLatch;
    }

    public static SessionList convertSessionLog2MsgList(DDMixSessionLogEntity.MixSessionInfo mixSessionInfo) {
        String text2;
        SessionList sessionList = new SessionList();
        sessionList.sessionkey = mixSessionInfo.sessionId;
        sessionList.sessionType = mixSessionInfo.sessionType;
        sessionList.businessType = mixSessionInfo.businessType;
        sessionList.jumpLink = mixSessionInfo.jumpLink;
        sessionList.avatar = mixSessionInfo.avatar;
        sessionList.realName = mixSessionInfo.name;
        sessionList.isShow = 1;
        sessionList.state = 0;
        sessionList.message_id = mixSessionInfo.lastMid;
        sessionList.setOpt(SessionList.SessionStatus.IS_MUTE_MODE, mixSessionInfo.shield > 0);
        sessionList.setOpt(SessionList.SessionStatus.IS_TOP, mixSessionInfo.top > 0);
        sessionList.topTimeStamp = mixSessionInfo.top;
        sessionList.lastReadMid = mixSessionInfo.lastReadMid;
        sessionList.unreadCount = mixSessionInfo.unreadCount;
        sessionList.sessionAppId = mixSessionInfo.sessionAppId;
        ArrayList<DDMixSessionLogEntity.MixSessionInfo.LabelIcon> arrayList = mixSessionInfo.labelIcons;
        if (arrayList != null && !arrayList.isEmpty()) {
            sessionList.venderLabelIcons = GsonFactory.getInstance().toJson(mixSessionInfo.labelIcons);
        }
        sessionList.ddSessionExt = mixSessionInfo.ddSessionExt;
        try {
            TcpDownChatMsg tcpDownChatMsg = mixSessionInfo.lastMessage;
            if (tcpDownChatMsg.from.pin.equals(UserUtil.getWJLoginHelper().getPin().toLowerCase())) {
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
            sessionList.content = GsonFactory.getInstance().toJson(mixSessionInfo.lastMessage);
        } catch (Exception error11) {
            LogProxy.e(TAG, "Exception convertGroupSessionLog2MsgList: " + error11.toString());
        }
        if (sessionList.message_datetime == 0) {
            sessionList.message_datetime = mixSessionInfo.time;
        }
        return sessionList;
    }

    private void updateMsgList(List<DDMixSessionLogEntity.MixSessionInfo> list) {
        for (int index = 0; index < list.size(); index++) {
            try {
                DDMixSessionLogEntity.MixSessionInfo mixSessionInfo = list.get(index);
                if (TextUtils.isEmpty(mixSessionInfo.sessionId) || TextUtils.isEmpty(mixSessionInfo.name) || TextUtils.isEmpty(mixSessionInfo.jumpLink)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("MixSessionLogTask ：");
                    sb2.append(mixSessionInfo);
                } else {
                    mixSessionInfo.businessType = 3;
                    SessionList sessionListConvertSessionLog2MsgList = convertSessionLog2MsgList(mixSessionInfo);
                    if (sessionListConvertSessionLog2MsgList != null) {
                        SessionUtils.addSession(sessionListConvertSessionLog2MsgList);
                    }
                }
            } catch (Exception unused) {
                return;
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList<DDMixSessionLogEntity.MixSessionInfo> arrayList;
        try {
            try {
                DDMixSessionLogEntity dDMixSessionLogEntity = (DDMixSessionLogEntity) GsonFactory.getInstance().formJson(this.mRsp.toString(), DDMixSessionLogEntity.class);
                if (dDMixSessionLogEntity != null && (arrayList = dDMixSessionLogEntity.chatSessions) != null && !arrayList.isEmpty()) {
                    int index = 0;
                    while (index < dDMixSessionLogEntity.chatSessions.size()) {
                        int size = index + 30;
                        if (size > dDMixSessionLogEntity.chatSessions.size()) {
                            size = dDMixSessionLogEntity.chatSessions.size();
                        }
                        updateMsgList(dDMixSessionLogEntity.chatSessions.subList(index, size));
                        index = size;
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
