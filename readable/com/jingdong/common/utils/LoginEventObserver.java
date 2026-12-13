package com.jingdong.common.utils;

import android.os.Bundle;
import com.jingdong.common.login.LoginConstans;
import com.jingdong.common.login.LoginEvent;
import com.jingdong.sdk.oklog.OKLog;
import de.greenrobot.event.EventBus;

/**
 * 逆向注释：`com/jingdong/common/utils/LoginEventObserver.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>parseLong</code></td><td>2</td></tr>
 * <tr><td>2</td><td>private</td><td><code>reset</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onEvent</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class LoginEventObserver {
    private static final String TAG = "LoginEventObserver";
    private long receiveLoginEventTime;
    long receivePreLoginEventTime;
    private long sendPreLoginTime;
    volatile boolean requestStatus = false;
    volatile boolean hasRemoteRequest = false;
    volatile boolean hasCompleteBetweenTwoEvent = false;

    public LoginEventObserver() {
        EventBus.getDefault().register(this);
    }

    private long parseLong(String text, long value) {
        try {
            return Long.parseLong(text);
        } catch (Throwable unused) {
            return value;
        }
    }

    private void reset() {
        this.sendPreLoginTime = -1L;
        this.receivePreLoginEventTime = -1L;
        this.receiveLoginEventTime = -1L;
        this.requestStatus = false;
        this.hasCompleteBetweenTwoEvent = false;
    }

    boolean hasCompleteReqRemoteAddr() {
        if (this.hasRemoteRequest) {
            return this.requestStatus;
        }
        return true;
    }

    public void onEvent(LoginEvent loginEvent) {
        String type = loginEvent.getType();
        type.hashCode();
        if (!type.equals(LoginEvent.TYPE_LOGIN)) {
            if (type.equals(LoginEvent.SDK_HAS_LOGIN)) {
                reset();
                this.hasRemoteRequest = true;
                this.receivePreLoginEventTime = System.currentTimeMillis();
                Bundle bundle = loginEvent.getBundle();
                if (bundle != null) {
                    this.sendPreLoginTime = parseLong(bundle.getString(LoginConstans.SDK_SENDLOGINEVENT_TIME_KEY), 0L);
                    if (OKLog.D) {
                        OKLog.d(TAG, "receive pre login event time:" + this.receivePreLoginEventTime + "  sendPreLoginTime:" + this.sendPreLoginTime + "  校验发送pre登录到收到pre登录耗时:" + (this.receivePreLoginEventTime - this.sendPreLoginTime));
                    }
                }
                AddressNetUpdateUtil.requestDefUserAddr(2);
                return;
            }
            return;
        }
        this.receiveLoginEventTime = System.currentTimeMillis();
        this.hasCompleteBetweenTwoEvent = this.requestStatus;
        if (OKLog.D) {
            OKLog.d(TAG, "是否在收到登录通知的时候完成默认地址更新：" + this.requestStatus);
        }
        Bundle bundle2 = loginEvent.getBundle();
        if (bundle2 != null) {
            long value = parseLong(bundle2.getString(LoginConstans.BEWTEENSDK_ANDAPP_SENDLOGINEVENT_TIMESTAMP_KEY), 0L);
            long value12 = parseLong(bundle2.getString(LoginConstans.APP_SENDLOGINEVENT_TIME_KEY), 0L);
            if (OKLog.D) {
                OKLog.d(TAG, " receive login event: send2AppLoginTime:" + value12 + "  twoEventThreshold:" + value + "  校验收到登录通知的间隔 currentTime-send2AppLoginTime::" + (this.receiveLoginEventTime - value12) + "  (校验与间隔阈值的差异：send2AppLoginTime-sendPreLoginTime):" + (value12 - this.sendPreLoginTime) + "  (校验收到登录通知和pre登录通知的间隔):" + (this.receiveLoginEventTime - this.receivePreLoginEventTime));
            }
        }
    }
}
