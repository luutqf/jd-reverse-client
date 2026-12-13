package com.jingdong.jdsdk.network.toolbox;

import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/AirEarlyWarning.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`EVENT_1`、`EVENT_2`、`EVENT_3`、`EVENT_4`、`EVENT_5`、`EVENT_6`、`EVENT_7`、`EVENT_8`、`EVENT_9`、`TAG`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getWaringValue</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>launch</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>record</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setWarningState</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AirEarlyWarning {
    public static final int EVENT_1 = 1;
    public static final int EVENT_2 = 2;
    public static final int EVENT_3 = 3;
    public static final int EVENT_4 = 4;
    public static final int EVENT_5 = 5;
    public static final int EVENT_6 = 6;
    public static final int EVENT_7 = 7;
    public static final int EVENT_8 = 8;
    public static final int EVENT_9 = 9;
    public static final String TAG = "AirEarlyWarning";
    private short waringValue;

    public static class ReportTask implements Runnable {
        private final String mDetail;
        private final int mEventType;

        public ReportTask(int index, String text) {
            this.mEventType = index;
            this.mDetail = text;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OKLog.D) {
                    OKLog.d(AirEarlyWarning.TAG, "handle message type: " + this.mEventType + ",detail: " + this.mDetail);
                }
                String text = String.format("EVENT_%d", Integer.valueOf(this.mEventType));
                if (JDHttpTookit.getEngine() != null) {
                    JDHttpTookit.getEngine().getExceptionReportDelegate().reportAEWEvent(text, this.mDetail);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static class Singleton {
        private static final AirEarlyWarning instance = new AirEarlyWarning();

        private Singleton() {
        }
    }

    private AirEarlyWarning() {
    }

    public static AirEarlyWarning getInstance() {
        return Singleton.instance;
    }

    public short getWaringValue() {
        return this.waringValue;
    }

    public void launch() {
    }

    public void record(int index, String text) {
        try {
            setWarningState(index, true);
            ThreadManager.light().post(new ReportTask(index, text));
        } catch (Throwable unused) {
        }
    }

    public void setWarningState(int index, boolean flag) {
        if (index < 1 || index > 16) {
            return;
        }
        short s11 = (short) (1 << (index - 1));
        try {
            if (flag) {
                this.waringValue = (short) (s11 | this.waringValue);
            } else {
                this.waringValue = (short) ((~s11) & this.waringValue);
            }
            if (OKLog.D) {
                OKLog.d(TAG, "setWarningState event: " + index + " ,state: " + flag + ", waringValue: " + ((int) this.waringValue));
            }
        } catch (Throwable unused) {
        }
    }
}
