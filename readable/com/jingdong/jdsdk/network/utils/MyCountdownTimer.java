package com.jingdong.jdsdk.network.utils;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/utils/MyCountdownTimer.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`mStart`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>handleMessage</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>cancel</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onFinish</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onTick</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>reset</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>start</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class MyCountdownTimer {
    private static final int MSG = 1;
    private long mCountdownInterval;
    private long mMillisInFuture;
    private long mStopTimeInFuture;
    private int what;
    public boolean mStart = false;
    private Handler mHandler = new Handler() { // from class: com.jingdong.jdsdk.network.utils.MyCountdownTimer.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int index = message.what;
            synchronized (MyCountdownTimer.this) {
                try {
                    long jElapsedRealtime = MyCountdownTimer.this.mStopTimeInFuture - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime <= 0) {
                        MyCountdownTimer.this.onFinish(index);
                    } else if (jElapsedRealtime < MyCountdownTimer.this.mCountdownInterval) {
                        sendMessageDelayed(obtainMessage(index), jElapsedRealtime);
                    } else {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        MyCountdownTimer.this.onTick(jElapsedRealtime, index);
                        long jElapsedRealtime3 = (jElapsedRealtime2 + MyCountdownTimer.this.mCountdownInterval) - SystemClock.elapsedRealtime();
                        while (jElapsedRealtime3 < 0) {
                            jElapsedRealtime3 += MyCountdownTimer.this.mCountdownInterval;
                        }
                        sendMessageDelayed(obtainMessage(index), jElapsedRealtime3);
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
    };

    public MyCountdownTimer(long value, long value12, int index) {
        this.mMillisInFuture = value;
        this.mCountdownInterval = value12;
        this.what = index;
    }

    public final void cancel(int index) {
        this.mStart = false;
        this.mHandler.removeMessages(index);
    }

    public abstract void onFinish(int index);

    public abstract void onTick(long value, int index);

    public final synchronized void reset(long value, long value12, int index) {
        try {
            if (OKLog.D) {
                OKLog.d("MyCountdownTimer", "reset(); mMillisInFuture=" + this.mMillisInFuture + "\tmCountdownInterval=" + this.mCountdownInterval);
            }
            this.mMillisInFuture = value;
            this.mCountdownInterval = value12;
            this.what = index;
            start();
        } catch (Throwable error2) {
            throw error2;
        }
    }

    public final synchronized MyCountdownTimer start() {
        if (this.mMillisInFuture <= 0) {
            onFinish(this.what);
            return this;
        }
        this.mStart = true;
        this.mStopTimeInFuture = SystemClock.elapsedRealtime() + this.mMillisInFuture;
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(this.what));
        return this;
    }
}
