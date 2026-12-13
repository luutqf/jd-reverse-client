package com.jingdong.jdsdk.network.toolbox;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.utils.NetUtils;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 带网络性能统计（NPS）的 HttpGroup（原混淆类
 * {@code com.jingdong.jdsdk.network.toolbox.HttpGroupWithNPS}，190 行）。
 *
 * <p>包装原生 HttpGroup，在请求生命周期内采集 **页面级性能数据**：
 * <ul>
 *   <li>页面名/页面参数/query 时间（mPageName/mPageParam/mQueryTime）；</li>
 *   <li>完成回调 CompleteRunnable：记录结束时间并上报 NPS；</li>
 *   <li>暂停/停止状态（mIsPause/mIsStop/mNeedStop）与最后任务（mLastRunnable）；</li>
 *   <li>COMPLETE_WAIT_TIME=10s 完成等待；type 固定 "2"。</li>
 * </ul>
 *
 * <p>用途：京东 App 页面打开耗时/接口性能监控（NPS 上报）。
 */
public class HttpGroupWithNPS {
    private static final long COMPLETE_WAIT_TIME = 10000;
    private static final String TAG = "HttpGroupWithNPS";
    private static final String mType = "2";
    private Handler mHandler = new Handler(Looper.getMainLooper());
    private HttpGroup mHttpGroup;
    private boolean mIsPause;
    private boolean mIsStop;
    private Runnable mLastRunnable;
    private boolean mNeedStop;
    private String mPageName;
    private String mPageParam;
    private String mQueryTime;

    /** 完成回调：记录结束时间并上报 NPS（原内部类 CompleteRunnable）。 */
    private class CompleteRunnable implements Runnable {
        private String mEndTime;

        public CompleteRunnable(String text) {
            this.mEndTime = text;
        }

        private String getCurNetworkType() {
            return NetUtils.isWifi() ? "WIFI" : "NON-WIFI";
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OKLog.D) {
                OKLog.d(HttpGroupWithNPS.TAG, " CompleteRunnable: , mPageName = " + HttpGroupWithNPS.this.mPageName + ", mPageParam = " + HttpGroupWithNPS.this.mPageParam + ", startTime = " + HttpGroupWithNPS.this.mQueryTime + ", endTime = " + this.mEndTime);
            }
            synchronized (this) {
                HttpGroupWithNPS.this.mLastRunnable = null;
                HttpGroupWithNPS.this.mIsStop = true;
            }
            JDHttpTookit.getEngine().getExceptionReportDelegate().sendPropertyData(JDHttpTookit.getEngine().getApplicationContext(), HttpGroupWithNPS.this.mQueryTime, HttpGroupWithNPS.this.mPageName, HttpGroupWithNPS.this.mPageParam, this.mEndTime);
        }
    }

    public HttpGroupWithNPS(Context context, HttpGroup httpGroup, String text, String text2, boolean flag) {
        this.mPageName = text;
        this.mPageParam = text2;
        this.mNeedStop = flag;
        this.mHttpGroup = httpGroup;
        initHttpGroup();
        this.mIsPause = false;
        this.mIsStop = false;
    }

    private void initHttpGroup() {
        HttpGroup httpGroup = this.mHttpGroup;
        if (httpGroup == null) {
            return;
        }
        httpGroup.setOnGroupStartListener(new HttpGroup.OnGroupStartListener() { // from class: com.jingdong.jdsdk.network.toolbox.HttpGroupWithNPS.1
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnGroupStartListener
            public void onStart() {
                if (HttpGroupWithNPS.this.mQueryTime != null && OKLog.E) {
                    OKLog.e(HttpGroupWithNPS.TAG, "Error: there has old querytime. pullRefreshHttpGroup -->> onStart: mPageName = " + HttpGroupWithNPS.this.mPageName + ", mPageParam = " + HttpGroupWithNPS.this.mPageParam + ", old querytime = " + HttpGroupWithNPS.this.mQueryTime + ", new querytime = " + NetUtils.getCurrentMicrosecond());
                }
                HttpGroupWithNPS.this.mQueryTime = NetUtils.getCurrentMicrosecond();
                if (OKLog.D) {
                    OKLog.d(HttpGroupWithNPS.TAG, " pullRefreshHttpGroup -->> onStart: , mPageName = " + HttpGroupWithNPS.this.mPageName + ", mPageParam = " + HttpGroupWithNPS.this.mPageParam + ", mQueryTime = " + HttpGroupWithNPS.this.mQueryTime);
                }
            }
        });
        this.mHttpGroup.setOnGroupFirstRequestCompleteListener(new HttpGroup.OnGroupFirstRequestCompleteListener() { // from class: com.jingdong.jdsdk.network.toolbox.HttpGroupWithNPS.2
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnGroupFirstRequestCompleteListener
            public void onFirstLoadComplete() {
                synchronized (HttpGroupWithNPS.this) {
                    try {
                        if (HttpGroupWithNPS.this.mNeedStop && HttpGroupWithNPS.this.mIsStop) {
                            return;
                        }
                        if (HttpGroupWithNPS.this.mIsPause) {
                            return;
                        }
                        String currentMicrosecond = NetUtils.getCurrentMicrosecond();
                        if (OKLog.D) {
                            OKLog.d(HttpGroupWithNPS.TAG, " pullRefreshHttpGroup -->> onComplete: , mPageName = " + HttpGroupWithNPS.this.mPageName + ", mPageParam = " + HttpGroupWithNPS.this.mPageParam + ", endTime = " + currentMicrosecond);
                        }
                        if (HttpGroupWithNPS.this.mQueryTime == null) {
                            if (OKLog.E) {
                                OKLog.e(HttpGroupWithNPS.TAG, "Error: there has no query time. can't send log.");
                                return;
                            }
                            return;
                        }
                        synchronized (HttpGroupWithNPS.this) {
                            try {
                                if (HttpGroupWithNPS.this.mHandler != null) {
                                    if (HttpGroupWithNPS.this.mLastRunnable != null) {
                                        HttpGroupWithNPS.this.mHandler.removeCallbacks(HttpGroupWithNPS.this.mLastRunnable);
                                    }
                                    HttpGroupWithNPS httpGroupWithNPS = HttpGroupWithNPS.this;
                                    httpGroupWithNPS.mLastRunnable = httpGroupWithNPS.new CompleteRunnable(currentMicrosecond);
                                    HttpGroupWithNPS.this.mHandler.postDelayed(HttpGroupWithNPS.this.mLastRunnable, 10000L);
                                }
                            } catch (Throwable error2) {
                                throw error2;
                            }
                        }
                    } catch (Throwable error3) {
                        throw error3;
                    }
                }
            }
        });
    }

    public void destory() {
        if (OKLog.D) {
            OKLog.d(TAG, "destory() ");
        }
        synchronized (this) {
            try {
                Handler handler = this.mHandler;
                if (handler != null) {
                    Runnable runnable = this.mLastRunnable;
                    if (runnable != null) {
                        handler.removeCallbacks(runnable);
                        this.mLastRunnable = null;
                    }
                    this.mHandler = null;
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    public HttpGroup getHttpGroup() {
        return this.mHttpGroup;
    }

    public void onPause() {
        if (this.mIsPause) {
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, " canceled current httpgroupNPS. mPageName = " + this.mPageName + ", mPageParam = " + this.mPageParam);
        }
        synchronized (this) {
            try {
                this.mIsPause = true;
                Runnable runnable = this.mLastRunnable;
                if (runnable != null) {
                    this.mHandler.removeCallbacks(runnable);
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    public void onResume() {
        synchronized (this) {
            this.mIsPause = false;
        }
    }
}
