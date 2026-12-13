package com.jingdong.common.deeplinkhelper.imhelper.session;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.jingdong.app.mall.bundle.icssdk_log.LogProxy;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.bundle.smile.utils.GsonFactory;
import com.jingdong.cleanmvp.common.BaseEvent;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.messagecenter.JDDDMessageRouterUtil;
import com.jingdong.common.messagecenter.view.MessageRedObserver;
import com.jingdong.common.messagecenter.view.NewMessagRedManager;
import com.jingdong.common.messagecenter.view.NewMessageRedInfo;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.unification.router.JDRouter;
import com.jingdong.common.unification.router.JDRouterUrlBuilder;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.pdj.libcore.order.OrderConstant;
import de.greenrobot.event.EventBus;
import java.util.Map;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/RedDotUtils.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`interval`。
 *
 * <h3>成员方法（16 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>disableRedDot</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>disableRedNotify</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getRedEntity</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isRegister</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onFinish</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onTick</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>redNotify</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>register</code></td><td>1</td></tr>
 * <tr><td>10</td><td>private</td><td><code>startTimer</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>stopTimer</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>unRegister</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>init</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onEventBackgroundThread</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onMessageRedReceived</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class RedDotUtils implements MessageRedObserver {
    private static volatile RedDotUtils instance;
    private static CountDownTimer timer;
    static final Handler mainHandler = new Handler(Looper.getMainLooper());
    private static RedEntity mRedEntity = null;

    public static class RedEntity {
        public long interval;
    }

    private RedDotUtils() {
    }

    public static boolean disableRedDot() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "RedDotSwitch", "disableRedDot", "0"));
    }

    public static boolean disableRedNotify() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "redNotifySwitch", "isDowngrade", "0"));
    }

    public static synchronized RedDotUtils getInstance() {
        try {
            if (instance == null) {
                instance = new RedDotUtils();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return instance;
    }

    public static RedEntity getRedEntity() {
        try {
            if (mRedEntity == null) {
                String config = JDMobileConfig.getInstance().getConfig("ICSSDK", "redNotifySwitch", "redData");
                if (!TextUtils.isEmpty(config)) {
                    mRedEntity = (RedEntity) GsonFactory.getInstance().formJson(config, RedEntity.class);
                }
            }
            RedEntity redEntity = mRedEntity;
            if (redEntity != null) {
                return redEntity;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean isRegister(Object obj) {
        return EventBus.getDefault().isRegistered(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    public static /* synthetic */ void lambda$startTimer$0(final int index) {
        long value;
        RedEntity redEntity = getRedEntity();
        if (redEntity != null) {
            value = redEntity.interval;
            if (value <= 0) {
                value = 300000;
            }
        } else {
            value = 300000;
        }
        long value12 = value;
        CountDownTimer countDownTimer = new CountDownTimer(value12, value12) { // from class: com.jingdong.common.deeplinkhelper.imhelper.session.RedDotUtils.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                RedDotUtils.stopTimer();
                HttpSetting httpSetting = new HttpSetting();
                httpSetting.setFunctionId("mcReportUnreadCount");
                httpSetting.setHost(Configuration.getNgwHost());
                httpSetting.setEffect(0);
                httpSetting.setNotifyUser(false);
                httpSetting.setConnectTimeout(5000);
                httpSetting.putJsonParam("unreadCount", Integer.valueOf(index));
                httpSetting.setUseFastJsonParser(true);
                HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long value13) {
            }
        };
        timer = countDownTimer;
        countDownTimer.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$stopTimer$1() {
        CountDownTimer countDownTimer = timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            timer = null;
        }
    }

    public static void redNotify() {
        NewMessagRedManager.getInstance(LoginUserBase.getUserPin());
        NewMessagRedManager.registPersonalMessageObserver(instance);
    }

    public static void register(Object obj) {
        EventBus.getDefault().register(obj);
    }

    private static void startTimer(final int index) {
        mainHandler.post(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.imhelper.session.b
            @Override // java.lang.Runnable
            public final void run() {
                RedDotUtils.lambda$startTimer$0(index);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void stopTimer() {
        mainHandler.post(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.imhelper.session.a
            @Override // java.lang.Runnable
            public final void run() {
                RedDotUtils.lambda$stopTimer$1();
            }
        });
    }

    public static void unRegister(Object obj) {
        EventBus.getDefault().unregister(obj);
    }

    public void init() {
        LogProxy.e("RedDotUtils", " init");
        try {
            if (!disableRedDot() && !isRegister(instance)) {
                register(instance);
            }
            if (disableRedNotify()) {
                return;
            }
            redNotify();
        } catch (Exception error11) {
            LogProxy.e("RedDotUtils init", error11.toString());
        }
    }

    public void onEventBackgroundThread(BaseEvent baseEvent) {
        Bundle bundle;
        try {
            LogProxy.e("RedDotUtils ", "onEventBackgroundThread type：" + baseEvent.getType());
            if (disableRedDot() || !TextUtils.equals(OrderConstant.EVENT_PUSH, baseEvent.getType()) || (bundle = baseEvent.getBundle()) == null) {
                return;
            }
            String string = bundle.getString("msgBody");
            LogProxy.e("RedDotUtils msgBody:", string);
            if (new JSONObject(new JSONObject(string).optString("msg")).optString("action").startsWith("reddot_update")) {
                JDRouterUrlBuilder jDRouterUrlBuilder = new JDRouterUrlBuilder();
                jDRouterUrlBuilder.setModuleName(JDDDMessageRouterUtil.MODULNAME).setMethodName("updateUnread").putStringParam("pin", UserUtil.getWJLoginHelper().getPin());
                JDRouter.build(JdSdk.getInstance().getApplicationContext(), jDRouterUrlBuilder.build()).open();
            }
        } catch (Exception error11) {
            LogProxy.e("RedDotUtils onEventBackgroundThread", error11.toString());
        }
    }

    @Override // com.jingdong.common.messagecenter.view.MessageRedObserver
    public void onMessageRedReceived(Map<String, NewMessageRedInfo> map) {
        NewMessageRedInfo newMessageRedInfo;
        if (map == null || !map.containsKey(NewMessagRedManager.MESSAGE_REDINFO) || (newMessageRedInfo = map.get(NewMessagRedManager.MESSAGE_REDINFO)) == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("redNotify num：");
        sb2.append(newMessageRedInfo.num);
        int index = newMessageRedInfo.num;
        if (index != 0) {
            stopTimer();
        } else if (timer == null) {
            startTimer(index);
        }
    }
}
