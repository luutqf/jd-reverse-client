package com.jingdong.common.deeplinkhelper.imhelper.session;

import android.text.TextUtils;
import com.jd.aips.verify.tracker.VerifyTracker;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jd.framework.json.TypeToken;
import com.jingdong.app.mall.bundle.icssdk_log.LogProxy;
import com.jingdong.app.mall.bundle.smile.utils.GsonFactory;
import com.jingdong.common.icssdk.AiGuideKeys;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.JdSdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import o10.c;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/ChatSessionLogRunnable.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MAX_SUBLIST_SIZE`、`TAG`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>convertSessionLogItem2MsgList</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>updateDb</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ChatSessionLogRunnable implements Runnable {
    public static final int MAX_SUBLIST_SIZE = 30;
    public static final String TAG = String.class.getSimpleName();
    private CountDownLatch mCountDownLatch;
    private JDJSONObject mRsp;

    public ChatSessionLogRunnable(JDJSONObject jDJSONObject, CountDownLatch countDownLatch) {
        this.mRsp = jDJSONObject;
        this.mCountDownLatch = countDownLatch;
    }

    public static SessionList convertSessionLogItem2MsgList(DDTcpDownSmartSessionLog.Item item) {
        String string;
        SessionList sessionList = new SessionList();
        sessionList.sessionType = SessionConvertUtils.TYPE_VENDER;
        sessionList.sessionkey = item.venderId;
        sessionList.appId = item.appId;
        sessionList.realName = TextUtils.isEmpty(item.venderNameNew) ? item.venderName : item.venderNameNew;
        sessionList.label = item.label;
        sessionList.avatar = !TextUtils.isEmpty(item.venderImageUrl) ? item.venderImageUrl : item.avatar;
        long value = item.sessionTime;
        if (value <= 0) {
            value = item.time;
        }
        sessionList.message_datetime = value;
        sessionList.message_body_chatinfo_groupId = item.groupId;
        sessionList.content = item.message;
        sessionList.venderQuality = item.venderQuality;
        sessionList.setOpt(SessionList.SessionStatus.IS_MUTE_MODE, item.shield > 0);
        sessionList.setOpt(SessionList.SessionStatus.IS_TOP, item.top > 0);
        sessionList.topTimeStamp = item.top;
        sessionList.bbtf = item.bbtf;
        ArrayList<DDTcpDownSmartSessionLog.Item.VenderLabelIcon> arrayList = item.venderLabelIcons;
        if (arrayList != null && !arrayList.isEmpty()) {
            sessionList.venderLabelIcons = GsonFactory.getInstance().toJson(item.venderLabelIcons);
        }
        if (item.jumpInfo != null) {
            sessionList.jumpInfo = GsonFactory.getInstance().toJson(item.jumpInfo);
        }
        sessionList.ddSessionExt = item.ddSessionExt;
        sessionList.newUnreadCount = item.newUnreadCount ? 1 : 0;
        sessionList.unreadCount = item.unReadCount;
        if (!TextUtils.isEmpty(item.message)) {
            try {
                JSONObject json2 = new JSONObject(item.message);
                if (!TextUtils.isEmpty(json2.toString())) {
                    try {
                        if (TextUtils.equals(json2.optString("revokeFlag"), "1")) {
                            string = TextUtils.equals(new JSONObject(json2.optString("from")).optString("pin"), UserUtil.getWJLoginHelper().getPin().toLowerCase()) ? JdSdk.getInstance().getApplicationContext().getString(c.field63780) : JdSdk.getInstance().getApplicationContext().getString(c.field63781);
                        } else {
                            string = json2.getString("content");
                        }
                        sessionList.content = string;
                    } catch (Exception error11) {
                        LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.content error !!", error11);
                    }
                    try {
                        sessionList.message_body_type = json2.getString("type");
                    } catch (Exception error12) {
                        LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.type error !!", error12);
                    }
                    JSONObject json22 = json2.getJSONObject("chatinfo");
                    if (json22 != null && !TextUtils.isEmpty(json22.toString())) {
                        try {
                            sessionList.message_body_chatinfo_entry = json22.getString(AiGuideKeys.KEY_ENTRY);
                        } catch (Exception error13) {
                            LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.entry error !!", error13);
                        }
                        try {
                            sessionList.message_body_chatinfo_venderId = json22.getString("venderId");
                        } catch (Exception error14) {
                            LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.venderId error !!", error14);
                        }
                        try {
                            sessionList.message_body_chatinfo_pid = json22.getString("pid");
                        } catch (Exception error15) {
                            LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.pid error !!", error15);
                        }
                        try {
                            sessionList.message_body_chatinfo_orderId = json22.getString("orderId");
                        } catch (Exception error16) {
                            LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.orderId error !!", error16);
                        }
                    }
                    sessionList.msgTimestamp = json2.optLong(VerifyTracker.KEY_TIMESTAMP);
                }
            } catch (Exception error17) {
                LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< rebuild message object to json error !!", error17);
            }
        }
        try {
            if (!TextUtils.isEmpty(item.pid)) {
                sessionList.message_body_chatinfo_pid = item.pid;
            }
        } catch (Exception error18) {
            LogProxy.e(TAG, "convertSessionLogItem2MsgList: >>><<< parse message.body.chatinfo.pid error !!", error18);
        }
        return sessionList;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                JDJSONArray jsonArray = this.mRsp.getJSONArray("chatSessions");
                if (jsonArray != null && jsonArray.size() > 0) {
                    List list = (List) GsonFactory.getInstance().formJson(jsonArray.toJSONString(), new TypeToken<List<DDTcpDownSmartSessionLog.Item>>() { // from class: com.jingdong.common.deeplinkhelper.imhelper.session.ChatSessionLogRunnable.1
                    }.getType());
                    if (list != null && list.size() > 0) {
                        int index = 0;
                        for (int index12 = 0; index12 < list.size(); index12++) {
                            JDJSONObject json2 = jsonArray.getJSONObject(index12);
                            try {
                                ((DDTcpDownSmartSessionLog.Item) list.get(index12)).message = json2.getString("message");
                            } catch (Exception unused) {
                                LogProxy.e(TAG, "getChatSessionLog http item.message is null:");
                            }
                        }
                        while (index < list.size()) {
                            int size = index + 30;
                            if (size > list.size()) {
                                size = list.size();
                            }
                            updateDb(list.subList(index, size));
                            index = size;
                        }
                    }
                }
            } catch (Exception error11) {
                LogProxy.e(TAG, error11.toString());
            }
        } finally {
            if (this.mCountDownLatch != null) {
                this.mCountDownLatch.countDown();
            }
        }
    }

    public void updateDb(List<DDTcpDownSmartSessionLog.Item> list) {
        try {
            Iterator<DDTcpDownSmartSessionLog.Item> it = list.iterator();
            while (it.hasNext()) {
                SessionList sessionListConvertSessionLogItem2MsgList = convertSessionLogItem2MsgList(it.next());
                if (sessionListConvertSessionLogItem2MsgList != null && !TextUtils.isEmpty(sessionListConvertSessionLogItem2MsgList.sessionkey)) {
                    SessionUtils.addSession(sessionListConvertSessionLogItem2MsgList);
                }
            }
        } catch (Exception unused) {
        }
    }
}
