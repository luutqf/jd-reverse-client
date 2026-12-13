package com.jingdong.common.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jd.lib.ttt.page.fragment.TTTKeyNames;
import com.jingdong.common.entity.settlement.NewFillOrderConstant;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.network.InternalActivityLifecycleCallbacks;
import com.jingdong.common.network.WindowPopManager;
import com.jingdong.common.ui.address.UnAddressConstants;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.dependency.ICustomUIComponent;
import com.jingdong.jdsdk.network.toolbox.HttpConstant;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpGroupAdapter;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.network.utils.HttpUtils;
import com.jingdong.jdsdk.network.utils.MyCountdownTimer;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.tracker.EventCollector;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/utils/JDGetWayQueueTools.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CODE_QUEUE_GETWAY`、`DEFAULT_WAIT_TIME_NEW_STYLE`、`DIALOG_STYLE_GOLD_FLOW`、`DIALOG_STYLE_SHEN_DUN`、`TAG`、`countDownTime`、`functionId`、`left`、`message`、`pageId`、`right`、`title`。
 *
 * <h3>成员方法（40 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>stopTimer</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>waitToRetryInBackground</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onFinish</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onTick</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>createAndHoldDialog</code></td><td>1</td></tr>
 * <tr><td>6</td><td>protected</td><td><code>createDialog</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>dismiss</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getDialog</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isShowing</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>show</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>waitToRetry</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onClick</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onCancel</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>updateTimerToDialog</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>addToQueue</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>cancelDialogAndQueue</code></td><td>0</td></tr>
 * <tr><td>18</td><td>private</td><td><code>checkAndShowDialog</code></td><td>1</td></tr>
 * <tr><td>19</td><td>private</td><td><code>checkWithoutShowDialog</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>dismissDialog</code></td><td>0</td></tr>
 * <tr><td>21</td><td>private</td><td><code>forceDismissDialog</code></td><td>0</td></tr>
 * <tr><td>22</td><td>private</td><td><code>removeAndCancelAllQueue</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>removeMeQueue</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>retryAllAtQueue</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>isActivityHolder</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>onDestroy</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>cancel</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>retry</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getButtonText</code></td><td>0</td></tr>
 * <tr><td>30</td><td>private</td><td><code>dealItem</code></td><td>2</td></tr>
 * <tr><td>31</td><td>private</td><td><code>getGetWayQueue</code></td><td>2</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getQT</code></td><td>0</td></tr>
 * <tr><td>34</td><td>private</td><td><code>handleQueueItem</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>checkAndDoQueue</code></td><td>3</td></tr>
 * <tr><td>36</td><td>public</td><td><code>isWindowShowing</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>setWindowStateChangeListener</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>shouldInterceptRequest</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>triggerPendingRequest</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>checkAndDoQueue</code></td><td>5</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDGetWayQueueTools {
    public static final int CODE_QUEUE_GETWAY = 601;
    public static final int DEFAULT_WAIT_TIME_NEW_STYLE = 60;
    public static final int DIALOG_STYLE_GOLD_FLOW = 2;
    public static final int DIALOG_STYLE_SHEN_DUN = 1;
    public static final String TAG = "PopWindowManager-JDGetWayQueueTools";
    private static int mCode = 601;
    private static JDGetWayQueueTools mJDGetWayQueueTools = null;
    private static String sQT = "";
    private Object mLock = new Object();
    private HashMap<String, GetWayQueue> queueMap = new HashMap<>();
    private WindowPopManager.WindowState mWindowState = new WindowPopManager.WindowState(WindowPopManager.WindowType.TYPE_601);

    private class GetWayQueue implements InternalActivityLifecycleCallbacks.IDestroyListener {
        private BackgroundCountDownHolder mBgCountDownHolder;
        private QueueItem mCurrentItem;
        private String mDefaultBtnText;
        private DialogHolder mQueueDialogHolder;
        private boolean mWaitingInBackground;
        Activity myActivity;
        private ArrayList<QueueItem> queueItems = null;
        boolean mIsDestroy = false;

        public class BackgroundCountDownHolder {
            private final int TIMER_WHAT = NewFillOrderConstant.FILL_ORDER_DIALOG_SHOW_SHUIFEI_DETAIL_CONTENT;
            private QueueItem mQueueItem;
            private MyCountdownTimer myCountdownTimer;

            public BackgroundCountDownHolder(QueueItem queueItem) {
                this.mQueueItem = queueItem;
            }

            public void stopTimer() {
                if (this.myCountdownTimer != null) {
                    if (OKLog.D) {
                        OKLog.d(JDGetWayQueueTools.TAG, "关闭定时器");
                    }
                    this.myCountdownTimer.cancel(NewFillOrderConstant.FILL_ORDER_DIALOG_SHOW_SHUIFEI_DETAIL_CONTENT);
                }
            }

            public void waitToRetryInBackground() {
                MyCountdownTimer myCountdownTimer = this.myCountdownTimer;
                if (myCountdownTimer != null) {
                    myCountdownTimer.cancel(NewFillOrderConstant.FILL_ORDER_DIALOG_SHOW_SHUIFEI_DETAIL_CONTENT);
                }
                this.myCountdownTimer = new MyCountdownTimer(this.mQueueItem.waitTime * 1000, 100L, NewFillOrderConstant.FILL_ORDER_DIALOG_SHOW_SHUIFEI_DETAIL_CONTENT) { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.BackgroundCountDownHolder.1
                    @Override // com.jingdong.jdsdk.network.utils.MyCountdownTimer
                    public void onFinish(int index) {
                        if (OKLog.D) {
                            OKLog.d(JDGetWayQueueTools.TAG, "后台倒计时结束");
                        }
                        String unused = JDGetWayQueueTools.sQT = BackgroundCountDownHolder.this.mQueueItem.f37770qt;
                        GetWayQueue.this.retryAllAtQueue();
                        BackgroundCountDownHolder.this.mQueueItem.isCurrent = false;
                        GetWayQueue.this.mWaitingInBackground = false;
                        GetWayQueue.this.removeMeQueue();
                    }

                    @Override // com.jingdong.jdsdk.network.utils.MyCountdownTimer
                    public void onTick(long value2, int index) {
                        QueueItem queueItem = BackgroundCountDownHolder.this.mQueueItem;
                        long value12 = value2 / 1000;
                        if (BackgroundCountDownHolder.this.mQueueItem.remainTime % 1000 != 0) {
                            value12++;
                        }
                        queueItem.remainTime = value12;
                        BackgroundCountDownHolder.this.mQueueItem.millisUntilFinished = value2;
                    }
                }.start();
            }
        }

        private abstract class DialogHolder {
            protected QueueItem mCurrentItem;
            protected Dialog mQueueDialog;

            private DialogHolder() {
            }

            public void createAndHoldDialog(QueueItem queueItem) {
                this.mCurrentItem = queueItem;
                this.mQueueDialog = createDialog(queueItem);
            }

            protected abstract Dialog createDialog(QueueItem queueItem);

            public void dismiss() {
                Dialog dialog = this.mQueueDialog;
                if (dialog != null) {
                    dialog.dismiss();
                }
            }

            public Dialog getDialog() {
                return this.mQueueDialog;
            }

            public boolean isShowing() {
                Dialog dialog = this.mQueueDialog;
                return dialog != null && dialog.isShowing();
            }

            public abstract void show();

            public abstract void stopTimer();
        }

        private class NewStyleDialogHolder extends DialogHolder {
            private Handler mHandler;

            private NewStyleDialogHolder() {
                super();
                this.mHandler = new Handler();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void waitToRetry() {
                QueueItem queueItem = this.mCurrentItem;
                if (queueItem == null) {
                    return;
                }
                int index = queueItem.waitTime;
                if (OKLog.D) {
                    OKLog.d(JDGetWayQueueTools.TAG, "waitToRetry Period: " + index);
                }
                this.mHandler.postDelayed(new Runnable() { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.NewStyleDialogHolder.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (GetWayQueue.this.queueItems != null && !GetWayQueue.this.queueItems.isEmpty()) {
                            if (OKLog.D) {
                                OKLog.d(JDGetWayQueueTools.TAG, "后台重试排队请求");
                            }
                            String unused = JDGetWayQueueTools.sQT = NewStyleDialogHolder.this.mCurrentItem.f37770qt;
                            GetWayQueue.this.retryAllAtQueue();
                            NewStyleDialogHolder.this.waitToRetry();
                            return;
                        }
                        if (OKLog.D) {
                            OKLog.d(JDGetWayQueueTools.TAG, "后台检测到请求重试成功，关闭弹窗");
                        }
                        NewStyleDialogHolder newStyleDialogHolder = NewStyleDialogHolder.this;
                        newStyleDialogHolder.mCurrentItem.isCurrent = false;
                        GetWayQueue.this.dismissDialog();
                        GetWayQueue.this.removeMeQueue();
                        JDGetWayQueueTools.this.mWindowState.dismiss();
                    }
                }, index * 1000);
            }

            @Override // com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.DialogHolder
            protected Dialog createDialog(QueueItem queueItem) {
                JdDialogParam jdDialogParam = new JdDialogParam();
                jdDialogParam.pageId = queueItem.httpSetting.getPageId();
                jdDialogParam.functionId = queueItem.httpSetting.getFunctionId();
                jdDialogParam.countDownTime = queueItem.newStyleCountDownTime;
                jdDialogParam.message = queueItem.tips;
                JdDialogParam.ButtonParam buttonParam = new JdDialogParam.ButtonParam();
                jdDialogParam.left = buttonParam;
                buttonParam.title = queueItem.leftBtnTitle;
                buttonParam.jumpUrl = queueItem.leftBtnUrl;
                JdDialogParam.ButtonParam buttonParam2 = new JdDialogParam.ButtonParam();
                jdDialogParam.right = buttonParam2;
                buttonParam2.title = queueItem.rightBtnTitle;
                buttonParam2.jumpUrl = queueItem.rightBtnUrl;
                return JDHttpTookit.getEngine().getCustomUIComponentImpl().createJdDialogNewStyle(GetWayQueue.this.myActivity, jdDialogParam, new View.OnClickListener() { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.NewStyleDialogHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        EventCollector.onViewPreClickedStatic(view);
                        GetWayQueue.this.cancelDialogAndQueue();
                    }
                }, new View.OnClickListener() { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.NewStyleDialogHolder.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        EventCollector.onViewPreClickedStatic(view);
                        GetWayQueue.this.cancelDialogAndQueue();
                    }
                }, new DialogInterface.OnCancelListener() { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.NewStyleDialogHolder.3
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        GetWayQueue.this.cancelDialogAndQueue();
                    }
                });
            }

            @Override // com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.DialogHolder
            public void show() {
                Dialog dialog = this.mQueueDialog;
                if (dialog != null) {
                    dialog.show();
                }
                JDHttpTookit.getEngine().getCustomUIComponentImpl().startTimeCountNew(this.mQueueDialog);
                waitToRetry();
            }

            @Override // com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.DialogHolder
            public void stopTimer() {
                Handler handler = this.mHandler;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            }
        }

        private class OldStyleDialogHolder extends DialogHolder {
            final int TIMER_WHAT;
            MyCountdownTimer myCountdownTimer;

            private OldStyleDialogHolder() {
                super();
                this.TIMER_WHAT = NewFillOrderConstant.FILL_ORDER_DIALOG_SHOW_SHUIFEI_DETAIL_CONTENT;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void updateTimerToDialog() {
                Activity activity = GetWayQueue.this.myActivity;
                if (activity == null || activity.isFinishing()) {
                    return;
                }
                GetWayQueue.this.myActivity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.OldStyleDialogHolder.4
                    @Override // java.lang.Runnable
                    public void run() {
                        QueueItem queueItem;
                        Dialog dialog;
                        OldStyleDialogHolder oldStyleDialogHolder = OldStyleDialogHolder.this;
                        if (GetWayQueue.this.mIsDestroy || (queueItem = oldStyleDialogHolder.mCurrentItem) == null || !queueItem.isCurrent || (dialog = oldStyleDialogHolder.mQueueDialog) == null || !dialog.isShowing()) {
                            return;
                        }
                        ICustomUIComponent customUIComponentImpl = JDHttpTookit.getEngine().getCustomUIComponentImpl();
                        OldStyleDialogHolder oldStyleDialogHolder2 = OldStyleDialogHolder.this;
                        customUIComponentImpl.updateCountDown(oldStyleDialogHolder2.mQueueDialog, (int) oldStyleDialogHolder2.mCurrentItem.remainTime);
                    }
                });
            }

            private void waitToRetry() {
                MyCountdownTimer myCountdownTimer = this.myCountdownTimer;
                if (myCountdownTimer != null) {
                    myCountdownTimer.cancel(NewFillOrderConstant.FILL_ORDER_DIALOG_SHOW_SHUIFEI_DETAIL_CONTENT);
                }
                this.myCountdownTimer = new MyCountdownTimer(this.mCurrentItem.waitTime * 1000, 100L, NewFillOrderConstant.FILL_ORDER_DIALOG_SHOW_SHUIFEI_DETAIL_CONTENT) { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.OldStyleDialogHolder.5
                    @Override // com.jingdong.jdsdk.network.utils.MyCountdownTimer
                    public void onFinish(int index) {
                        if (GetWayQueue.this.mIsDestroy) {
                            return;
                        }
                        if (OKLog.D) {
                            OKLog.d(JDGetWayQueueTools.TAG, "601排队后台倒计时结束");
                        }
                        String unused = JDGetWayQueueTools.sQT = OldStyleDialogHolder.this.mCurrentItem.f37770qt;
                        GetWayQueue.this.retryAllAtQueue();
                        OldStyleDialogHolder oldStyleDialogHolder = OldStyleDialogHolder.this;
                        oldStyleDialogHolder.mCurrentItem.isCurrent = false;
                        GetWayQueue.this.dismissDialog();
                        GetWayQueue.this.removeMeQueue();
                        JDGetWayQueueTools.this.mWindowState.dismiss();
                    }

                    @Override // com.jingdong.jdsdk.network.utils.MyCountdownTimer
                    public void onTick(long value2, int index) {
                        OldStyleDialogHolder oldStyleDialogHolder = OldStyleDialogHolder.this;
                        QueueItem queueItem = oldStyleDialogHolder.mCurrentItem;
                        long value12 = value2 / 1000;
                        if (queueItem.remainTime % 1000 != 0) {
                            value12++;
                        }
                        queueItem.remainTime = value12;
                        queueItem.millisUntilFinished = value2;
                        oldStyleDialogHolder.updateTimerToDialog();
                    }
                }.start();
            }

            @Override // com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.DialogHolder
            protected Dialog createDialog(QueueItem queueItem) {
                String text2;
                String jsonString;
                String buttonText = queueItem.getButtonText();
                if (TextUtils.isEmpty(buttonText)) {
                    buttonText = GetWayQueue.this.mDefaultBtnText;
                }
                String text22 = buttonText;
                if (queueItem.type == 1) {
                    String text3 = com.jingdong.common.network.StringUtil.queue_feedback;
                    JDJSONObject jDJSONObject = new JDJSONObject();
                    jDJSONObject.put("id", (Object) (TextUtils.isEmpty(queueItem.requestID) ? "unknown" : queueItem.requestID));
                    jDJSONObject.put("p", (Object) (TextUtils.isEmpty(queueItem.encPin) ? "unknown" : queueItem.encPin));
                    text2 = text3;
                    jsonString = jDJSONObject.toJSONString();
                } else {
                    text2 = "";
                    jsonString = text2;
                }
                return JDHttpTookit.getEngine().getCustomUIComponentImpl().createJdDialogWithStyleTimer(GetWayQueue.this.myActivity, queueItem.tips, text22, text2, queueItem.waitTime, jsonString, new View.OnClickListener() { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.OldStyleDialogHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        EventCollector.onViewPreClickedStatic(view);
                        GetWayQueue.this.cancelDialogAndQueue();
                    }
                }, new View.OnClickListener() { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.OldStyleDialogHolder.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        EventCollector.onViewPreClickedStatic(view);
                        GetWayQueue.this.cancelDialogAndQueue();
                    }
                }, new DialogInterface.OnCancelListener() { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.OldStyleDialogHolder.3
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        GetWayQueue.this.cancelDialogAndQueue();
                    }
                });
            }

            @Override // com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.DialogHolder
            public void show() {
                Dialog dialog = this.mQueueDialog;
                if (dialog != null) {
                    dialog.show();
                }
                updateTimerToDialog();
                waitToRetry();
            }

            @Override // com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.DialogHolder
            public void stopTimer() {
                if (this.myCountdownTimer != null) {
                    if (OKLog.D) {
                        OKLog.d(JDGetWayQueueTools.TAG, "关闭定时器");
                    }
                    this.myCountdownTimer.cancel(NewFillOrderConstant.FILL_ORDER_DIALOG_SHOW_SHUIFEI_DETAIL_CONTENT);
                }
            }
        }

        GetWayQueue(Activity activity) {
            this.mDefaultBtnText = "";
            if (activity != null) {
                this.myActivity = activity;
                this.mDefaultBtnText = com.jingdong.common.network.StringUtil.queue_not_wait;
                JDHttpTookit.getEngine().getInternalActivityLifecycleCallbacks().addDestroyListener(this);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void addToQueue(QueueItem queueItem) {
            try {
                if (!this.mIsDestroy && this.myActivity != null) {
                    if (this.queueItems == null) {
                        this.queueItems = new ArrayList<>(1);
                    }
                    this.queueItems.add(queueItem);
                    if (OKLog.D) {
                        OKLog.d(JDGetWayQueueTools.TAG, "queueItems.size = " + this.queueItems.size());
                    }
                    if (queueItem.showDialog) {
                        checkAndShowDialog(queueItem);
                    } else {
                        checkWithoutShowDialog(queueItem);
                    }
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cancelDialogAndQueue() {
            stopTimer();
            removeAndCancelAllQueue();
            forceDismissDialog();
            JDGetWayQueueTools.this.mWindowState.dismiss();
            if (this.myActivity != null) {
                try {
                    QueueItem queueItem = this.mCurrentItem;
                    if (queueItem != null) {
                        String pageId = queueItem.httpSetting.getPageId();
                        String functionId = this.mCurrentItem.httpSetting.getFunctionId();
                        QueueItem queueItem2 = this.mCurrentItem;
                        String strValueOf = String.valueOf(((long) queueItem2.waitTime) - queueItem2.remainTime);
                        JDHttpTookit.getEngine().getExceptionReportDelegate().sendMtaCommonData(this.myActivity, "UnifiedControls_QueuePopupClose", functionId + "_" + strValueOf, "onClick", "", "", "", "", pageId);
                    }
                } catch (Exception error11) {
                    if (OKLog.D) {
                        error11.printStackTrace();
                    }
                }
            }
        }

        private synchronized void checkAndShowDialog(final QueueItem queueItem) {
            try {
                if (OKLog.D) {
                    OKLog.d(JDGetWayQueueTools.TAG, "checkAndShowDialog 处理601弹起对话框");
                }
                JDGetWayQueueTools.this.mWindowState.show();
                Activity activity = this.myActivity;
                if (activity != null) {
                    activity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.2
                        @Override // java.lang.Runnable
                        public void run() {
                            Activity activity2;
                            GetWayQueue getWayQueue;
                            DialogHolder oldStyleDialogHolder;
                            synchronized (JDGetWayQueueTools.this.mLock) {
                                try {
                                    GetWayQueue getWayQueue2 = GetWayQueue.this;
                                    if (!getWayQueue2.mIsDestroy && (activity2 = getWayQueue2.myActivity) != null && !activity2.isFinishing()) {
                                        if (GetWayQueue.this.mCurrentItem == null || GetWayQueue.this.mQueueDialogHolder == null) {
                                            if (OKLog.D) {
                                                OKLog.d(JDGetWayQueueTools.TAG, "即将弹起601排队弹窗");
                                            }
                                            try {
                                                QueueItem queueItem2 = queueItem;
                                                if (queueItem2.dialogType == 2 && queueItem2.isNewStyle) {
                                                    getWayQueue = GetWayQueue.this;
                                                    oldStyleDialogHolder = new NewStyleDialogHolder();
                                                } else {
                                                    getWayQueue = GetWayQueue.this;
                                                    oldStyleDialogHolder = new OldStyleDialogHolder();
                                                }
                                                getWayQueue.mQueueDialogHolder = oldStyleDialogHolder;
                                                GetWayQueue.this.mQueueDialogHolder.createAndHoldDialog(queueItem);
                                                QueueItem queueItem3 = queueItem;
                                                queueItem3.isCurrent = true;
                                                int index = queueItem3.waitTime;
                                                queueItem3.remainTime = index;
                                                queueItem3.millisUntilFinished = index * 1000;
                                                GetWayQueue.this.mCurrentItem = queueItem3;
                                                GetWayQueue.this.mQueueDialogHolder.show();
                                            } catch (Throwable error2) {
                                                if (OKLog.D) {
                                                    error2.printStackTrace();
                                                }
                                            }
                                        } else {
                                            if (OKLog.D) {
                                                OKLog.d(JDGetWayQueueTools.TAG, "当前存在正在展示的排队弹窗");
                                            }
                                            if (!GetWayQueue.this.mQueueDialogHolder.isShowing()) {
                                                QueueItem queueItem4 = queueItem;
                                                queueItem4.isCurrent = true;
                                                int index12 = queueItem4.waitTime;
                                                queueItem4.remainTime = index12;
                                                queueItem4.millisUntilFinished = index12 * 1000;
                                                GetWayQueue.this.mCurrentItem = queueItem4;
                                                GetWayQueue.this.mQueueDialogHolder.show();
                                            }
                                        }
                                    }
                                } catch (Throwable error3) {
                                    throw error3;
                                }
                            }
                        }
                    });
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }

        private synchronized void checkWithoutShowDialog(final QueueItem queueItem) {
            try {
                if (OKLog.D) {
                    OKLog.d(JDGetWayQueueTools.TAG, "checkWithoutShowDialog 不弹窗拦截排队请求");
                }
                Activity activity = this.myActivity;
                if (activity != null) {
                    activity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (GetWayQueue.this.mCurrentItem != null && GetWayQueue.this.mWaitingInBackground) {
                                if (OKLog.D) {
                                    OKLog.d(JDGetWayQueueTools.TAG, "正在后台等待中，不做特殊操作");
                                    return;
                                }
                                return;
                            }
                            QueueItem queueItem2 = queueItem;
                            queueItem2.isCurrent = true;
                            int index = queueItem2.waitTime;
                            queueItem2.remainTime = index;
                            queueItem2.millisUntilFinished = index * 1000;
                            GetWayQueue.this.mCurrentItem = queueItem2;
                            GetWayQueue.this.mWaitingInBackground = true;
                            GetWayQueue getWayQueue = GetWayQueue.this;
                            getWayQueue.mBgCountDownHolder = getWayQueue.new BackgroundCountDownHolder(queueItem);
                            GetWayQueue.this.mBgCountDownHolder.waitToRetryInBackground();
                        }
                    });
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void dismissDialog() {
            synchronized (JDGetWayQueueTools.this.mLock) {
                try {
                    QueueItem queueItem = this.mCurrentItem;
                    if (queueItem != null && !queueItem.isCurrent && this.mQueueDialogHolder != null) {
                        if (OKLog.D) {
                            OKLog.d(JDGetWayQueueTools.TAG, UnAddressConstants.ADDRESS_CALL_NATIVE_ACTION_DISMISS);
                        }
                        forceDismissDialog();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }

        private void forceDismissDialog() {
            Activity activity = this.myActivity;
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.utils.JDGetWayQueueTools.GetWayQueue.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (GetWayQueue.this.mQueueDialogHolder != null) {
                            if (OKLog.D) {
                                OKLog.d(JDGetWayQueueTools.TAG, "forceDismissDialog");
                            }
                            try {
                                GetWayQueue.this.mQueueDialogHolder.dismiss();
                            } catch (Exception error11) {
                                if (OKLog.D) {
                                    error11.printStackTrace();
                                }
                            }
                            GetWayQueue.this.mQueueDialogHolder = null;
                        }
                    }
                });
            }
        }

        private synchronized void removeAndCancelAllQueue() {
            try {
                ArrayList<QueueItem> arrayList = this.queueItems;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (OKLog.D) {
                        OKLog.d(JDGetWayQueueTools.TAG, "removeAndCancelAllQueue queueItems.size = " + this.queueItems.size());
                    }
                    for (QueueItem queueItem : this.queueItems) {
                        if (queueItem != null) {
                            queueItem.cancel();
                        }
                    }
                    this.queueItems.clear();
                    if (OKLog.D) {
                        OKLog.d(JDGetWayQueueTools.TAG, "removeAndCancelAllQueue queueItems.size clear = " + this.queueItems.size());
                    }
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeMeQueue() {
            synchronized (JDGetWayQueueTools.this.queueMap) {
                try {
                    if (this.myActivity == null) {
                        return;
                    }
                    JDGetWayQueueTools.this.queueMap.remove(this.myActivity.toString());
                    if (OKLog.D) {
                        OKLog.d(JDGetWayQueueTools.TAG, "queueMap.size = " + JDGetWayQueueTools.this.queueMap.size());
                    }
                    this.myActivity = null;
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void retryAllAtQueue() {
            try {
                if (OKLog.D) {
                    OKLog.d(JDGetWayQueueTools.TAG, "retryAllAtQueue queueItems.size = " + this.queueItems.size());
                }
                ArrayList<QueueItem> arrayList = this.queueItems;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (QueueItem queueItem : this.queueItems) {
                        if (queueItem != null) {
                            queueItem.retry(this.myActivity);
                        }
                    }
                    this.queueItems.clear();
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }

        @Override // com.jingdong.common.network.InternalActivityLifecycleCallbacks.IDestroyListener
        public boolean isActivityHolder(Activity activity) {
            Activity activity2 = this.myActivity;
            if (activity2 != null) {
                return activity2.toString().equals(activity.toString());
            }
            return false;
        }

        @Override // com.jingdong.common.network.InternalActivityLifecycleCallbacks.IDestroyListener
        public void onDestroy() {
            if (OKLog.D) {
                OKLog.d(JDGetWayQueueTools.TAG, "onDestroy = ");
            }
            this.mIsDestroy = true;
            if (this.mQueueDialogHolder != null) {
                if (OKLog.D) {
                    OKLog.d(JDGetWayQueueTools.TAG, "onDestroy mQueueDialog dismiss");
                }
                try {
                    this.mQueueDialogHolder.dismiss();
                } catch (Exception error11) {
                    if (OKLog.D) {
                        error11.printStackTrace();
                    }
                }
                this.mQueueDialogHolder = null;
            }
            cancelDialogAndQueue();
            removeMeQueue();
        }

        public void stopTimer() {
            if (OKLog.D) {
                OKLog.d(JDGetWayQueueTools.TAG, "关闭定时器");
            }
            DialogHolder dialogHolder = this.mQueueDialogHolder;
            if (dialogHolder != null) {
                dialogHolder.stopTimer();
            }
            BackgroundCountDownHolder backgroundCountDownHolder = this.mBgCountDownHolder;
            if (backgroundCountDownHolder != null) {
                backgroundCountDownHolder.stopTimer();
            }
        }
    }

    public static class JdDialogParam {
        public int countDownTime;
        public String functionId;
        public ButtonParam left;
        public String message;
        public String pageId;
        public ButtonParam right;
        public String title;
        public String type;

        public static class ButtonParam {
            public String jumpUrl;
            public String title;

            public ButtonParam() {
            }

            public ButtonParam(String text2, String text22) {
                this.title = text2;
                this.jumpUrl = text22;
            }
        }
    }

    public interface OnQueueCancelListener {
        void onCancel();
    }

    private class QueueItem {
        int dialogType;
        String encPin;
        HttpSetting httpSetting;
        boolean isCurrent;
        boolean isNewStyle;
        String leftBtnTitle;
        String leftBtnUrl;
        long millisUntilFinished;
        int newStyleCountDownTime;

        /* JADX INFO: renamed from: qt, reason: collision with root package name */
        String f37770qt;
        long remainTime;
        String requestID;
        String respStr;
        String rightBtnTitle;
        String rightBtnUrl;
        boolean showDialog;
        String tips;
        int type;
        int waitTime;

        QueueItem(JDGetWayQueueTools jDGetWayQueueTools, HttpSetting httpSetting, String text2, String text22, int index) {
            this(httpSetting, "", text2, text22, index, 0, "", "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cancel() {
            HttpSetting httpSetting = this.httpSetting;
            if (httpSetting != null) {
                OnQueueCancelListener onQueueCancelListener = httpSetting.getOnQueueCancelListener();
                if (onQueueCancelListener != null) {
                    onQueueCancelListener.onCancel();
                    return;
                }
                HttpError httpError = new HttpError();
                HttpResponse httpResponse = new HttpResponse(null);
                httpResponse.setString(this.respStr);
                httpResponse.setJsonParamStr(this.httpSetting.getJsonParamsString());
                httpError.setHttpResponse(httpResponse);
                httpError.setJsonCode(601);
                httpError.setErrorCode(601);
                httpError.setResponseCode(200);
                httpError.setMessage(this.tips);
                HttpGroupAdapter.getRequestMerger().interceptAdjacentError(this.httpSetting, httpError);
                this.httpSetting.onError(httpError);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void retry(Activity activity) {
            if (activity != null) {
                HttpGroup httpGroupaAsynPool = HttpGroupUtils.getHttpGroupaAsynPool(activity);
                HttpSetting httpSetting = this.httpSetting;
                if (httpSetting != null) {
                    httpSetting.setUrl(httpSetting.getRequestUrl());
                    if (!TextUtils.isEmpty(this.f37770qt)) {
                        this.httpSetting.putMapParams("qt", JDGetWayQueueTools.sQT);
                    }
                    this.httpSetting.resetHttpSetting();
                    try {
                        httpGroupaAsynPool.add(this.httpSetting);
                    } catch (Exception error11) {
                        if (OKLog.D) {
                            OKLog.e(JDGetWayQueueTools.TAG, "重试发生异常: " + error11);
                        }
                        cancel();
                    }
                }
            }
        }

        public String getButtonText() {
            HttpSetting httpSetting = this.httpSetting;
            return (httpSetting == null || TextUtils.isEmpty(httpSetting.getButtonText())) ? "" : this.httpSetting.getButtonText();
        }

        QueueItem(HttpSetting httpSetting, String text2, String text22, String text3, int index, int index12, String text4, String text5) {
            this.isCurrent = false;
            this.isNewStyle = false;
            this.newStyleCountDownTime = 60;
            this.httpSetting = httpSetting;
            this.tips = text22;
            this.waitTime = Math.max(index, 3);
            this.f37770qt = text3;
            this.requestID = text4;
            this.encPin = text5;
            this.type = index12;
            this.respStr = text2;
        }
    }

    public interface QueueMode {
        public static final String MODE_CART = "mode_cart";
        public static final String MODE_ORDER = "mode_order";
        public static final String MODE_PAY = "mode_pay";
        public static final String MODE_PRODUCT_DETAIL = "mode_product_detail";
        public static final String MODE_SEARCH = "mode_search";
    }

    private JDGetWayQueueTools() {
    }

    private void dealItem(Activity activity, QueueItem queueItem) {
        GetWayQueue getWayQueue = getGetWayQueue(activity, queueItem.httpSetting);
        if (getWayQueue != null) {
            getWayQueue.addToQueue(queueItem);
        }
    }

    private GetWayQueue getGetWayQueue(Activity activity, HttpSetting httpSetting) {
        GetWayQueue getWayQueue;
        if (activity == null || activity.isFinishing()) {
            return null;
        }
        String string = activity.toString();
        synchronized (this.queueMap) {
            try {
                getWayQueue = this.queueMap.get(string);
                if (getWayQueue == null && httpSetting != null) {
                    if (OKLog.D) {
                        OKLog.d(TAG, "请求触发页面名：" + httpSetting.getCurrentPageName() + "，当前所在页面名：" + activity);
                    }
                    if (!TextUtils.isEmpty(string)) {
                        getWayQueue = new GetWayQueue(activity);
                        this.queueMap.put(string, getWayQueue);
                        if (OKLog.D) {
                            OKLog.d(TAG, "符合弹起条件，返回弹窗队列 ，queueMap.size = " + this.queueMap.size());
                        }
                    }
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
        return getWayQueue;
    }

    public static synchronized JDGetWayQueueTools getInstance() {
        try {
            if (mJDGetWayQueueTools == null) {
                mJDGetWayQueueTools = new JDGetWayQueueTools();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return mJDGetWayQueueTools;
    }

    public static String getQT() {
        return sQT;
    }

    private boolean handleQueueItem(QueueItem queueItem) {
        Activity currentMyActivity = JDHttpTookit.getEngine().getAppProxy().getCurrentMyActivity();
        if (currentMyActivity == null) {
            return false;
        }
        int index = queueItem.waitTime;
        String text2 = queueItem.tips;
        HttpSetting httpSetting = queueItem.httpSetting;
        if (index <= 0 || TextUtils.isEmpty(text2)) {
            return false;
        }
        dealItem(currentMyActivity, queueItem);
        JDHttpTookit.getEngine().getExceptionReportDelegate().sendMtaCommonData(currentMyActivity, "UnifiedControls_QueuePopup", httpSetting.getFunctionId(), "onClick", "", "", "", "", httpSetting.getPageId());
        return true;
    }

    public boolean checkAndDoQueue(HttpResponse httpResponse, HttpSetting httpSetting, boolean flag) {
        if (httpResponse == null || httpSetting == null) {
            return false;
        }
        Object fastJsonObject = httpSetting.isUseFastJsonParser() ? httpResponse.getFastJsonObject() : httpResponse.getJSONObject();
        Map<String, String> header = httpResponse.getHeader();
        if (fastJsonObject != null) {
            return checkAndDoQueue(fastJsonObject, httpSetting, header, flag);
        }
        return false;
    }

    public boolean isWindowShowing() {
        return this.mWindowState.getState() == 1;
    }

    public void setWindowStateChangeListener(WindowPopManager.WindowStateListener windowStateListener) {
        this.mWindowState.setStateChangeLister(windowStateListener);
    }

    public boolean shouldInterceptRequest(HttpResponse httpResponse) {
        return httpResponse.getCode() == 601;
    }

    public void triggerPendingRequest() {
        if (OKLog.D) {
            OKLog.d(TAG, "triggerPendingRequest");
        }
        synchronized (this.queueMap) {
            try {
                HashMap<String, GetWayQueue> map = this.queueMap;
                if (map != null && !map.isEmpty()) {
                    Iterator<Map.Entry<String, GetWayQueue>> it = this.queueMap.entrySet().iterator();
                    while (it.hasNext()) {
                        GetWayQueue value = it.next().getValue();
                        value.stopTimer();
                        value.retryAllAtQueue();
                    }
                    this.queueMap.clear();
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> boolean checkAndDoQueue(T t11, HttpSetting httpSetting, Map<String, String> map, boolean flag) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String text2;
        String text22;
        String string;
        String text3;
        String text4;
        int index;
        String text5;
        String text6;
        String headerFieldIgnoreCase;
        String headerFieldIgnoreCase2;
        int index12;
        JDJSONObject object;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        if (httpSetting != null && !httpSetting.isEnableGatewayQueue()) {
            return false;
        }
        if (t11 == 0 || httpSetting == null) {
            return false;
        }
        String strOptString7 = null;
        if (t11 instanceof JDJSONObject) {
            JDJSONObject jDJSONObject = (JDJSONObject) t11;
            String strOptString8 = jDJSONObject.optString("tips");
            int iOptInt = jDJSONObject.optInt("wait");
            String strOptString9 = jDJSONObject.optString("qt");
            JDJSONObject json2 = jDJSONObject.getJSONObject("buttons");
            if (json2 != null) {
                JDJSONObject json22 = json2.getJSONObject("left");
                if (json22 != null) {
                    strOptString6 = json22.optString(TTTKeyNames.FragmentExtDataKeys.KEY_HEAD);
                    strOptString4 = json22.optString("url");
                } else {
                    strOptString4 = null;
                    strOptString6 = null;
                }
                JDJSONObject json3 = json2.getJSONObject("right");
                if (json3 != null) {
                    String strOptString10 = json3.optString(TTTKeyNames.FragmentExtDataKeys.KEY_HEAD);
                    strOptString5 = json3.optString("url");
                    strOptString = strOptString10;
                } else {
                    strOptString = null;
                    strOptString5 = null;
                }
                strOptString7 = strOptString6;
            } else {
                strOptString = null;
                strOptString4 = null;
                strOptString5 = null;
            }
            string = jDJSONObject.toString();
            text3 = strOptString4;
            text22 = strOptString5;
            text4 = strOptString9;
            index = iOptInt;
            text6 = strOptString7;
            text5 = strOptString8;
        } else {
            JSONObjectProxy jsonObjectProxy = (JSONObjectProxy) t11;
            String strOptString11 = jsonObjectProxy.optString("tips");
            int iOptInt2 = jsonObjectProxy.optInt("wait");
            String strOptString12 = jsonObjectProxy.optString("qt");
            try {
                JSONObjectProxy json4 = ((JSONObjectProxy) t11).getJSONObject("buttons");
                if (json4 != null) {
                    JSONObjectProxy json5 = json4.getJSONObject("left");
                    if (json5 != null) {
                        strOptString3 = json5.optString(TTTKeyNames.FragmentExtDataKeys.KEY_HEAD);
                        try {
                            strOptString2 = json5.optString("url");
                        } catch (Exception unused) {
                            strOptString = null;
                            strOptString2 = null;
                        }
                    } else {
                        strOptString2 = null;
                        strOptString3 = null;
                    }
                    try {
                        JSONObjectProxy json6 = json4.getJSONObject("right");
                        if (json6 != null) {
                            strOptString = json6.optString(TTTKeyNames.FragmentExtDataKeys.KEY_HEAD);
                            try {
                                strOptString7 = json6.optString("url");
                            } catch (Exception unused2) {
                            }
                            text2 = strOptString7;
                        } else {
                            text2 = null;
                            strOptString = null;
                        }
                    } catch (Exception unused3) {
                        strOptString = null;
                    }
                    strOptString7 = strOptString3;
                } else {
                    text2 = null;
                    strOptString = null;
                    strOptString2 = null;
                }
            } catch (Exception unused4) {
                strOptString = null;
                strOptString2 = null;
                strOptString3 = null;
            }
            text22 = text2;
            string = jsonObjectProxy.toString();
            text3 = strOptString2;
            text4 = strOptString12;
            index = iOptInt2;
            text5 = strOptString11;
            text6 = strOptString7;
        }
        String text7 = strOptString;
        if (map == null || map.isEmpty()) {
            headerFieldIgnoreCase = "";
            headerFieldIgnoreCase2 = headerFieldIgnoreCase;
            index12 = 2;
        } else {
            int index13 = TextUtils.equals(HttpUtils.getHeaderFieldIgnoreCase(map, HttpConstant.HEADER_KEY_ITRP_TYPE), "1") ? 1 : 2;
            if (index13 == 1) {
                headerFieldIgnoreCase = !TextUtils.isEmpty(HttpUtils.getHeaderFieldIgnoreCase(map, HttpConstant.HEADER_KEY_ENC_PIN)) ? HttpUtils.getHeaderFieldIgnoreCase(map, HttpConstant.HEADER_KEY_ENC_PIN) : "";
                if (TextUtils.isEmpty(HttpUtils.getHeaderFieldIgnoreCase(map, HttpConstant.HEADER_KEY_REQUEST_ID))) {
                    index12 = index13;
                    headerFieldIgnoreCase2 = "";
                } else {
                    index12 = index13;
                    headerFieldIgnoreCase2 = HttpUtils.getHeaderFieldIgnoreCase(map, HttpConstant.HEADER_KEY_REQUEST_ID);
                }
            } else {
                index12 = index13;
                headerFieldIgnoreCase = "";
                headerFieldIgnoreCase2 = headerFieldIgnoreCase;
            }
        }
        String text8 = headerFieldIgnoreCase;
        int index14 = index12;
        String text9 = headerFieldIgnoreCase2;
        String text10 = string;
        QueueItem queueItem = new QueueItem(httpSetting, string, text5, text4, index, index14, text9, text8);
        queueItem.dialogType = index14;
        queueItem.showDialog = flag;
        queueItem.leftBtnTitle = text6;
        queueItem.leftBtnUrl = text3;
        queueItem.rightBtnTitle = text7;
        queueItem.rightBtnUrl = text22;
        String dataFromMobileConfig = JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig("gateWayQueueConfig", "");
        if (OKLog.D) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("拦截到601请求下行数据  json: ");
            sb2.append(text10);
            sb2.append("\n functionId: ");
            sb2.append(httpSetting.getFunctionId());
            sb2.append("\n requestId: ");
            sb2.append(text9);
            sb2.append("\n encPin: ");
            sb2.append(text8);
            sb2.append("\n 是否为神盾弹窗： ");
            sb2.append(index14 == 1 ? "是" : "否");
            sb2.append("\n 获取到SwitchQuery线上配置 : ");
            sb2.append(dataFromMobileConfig);
            OKLog.d(TAG, sb2.toString());
        }
        if (!TextUtils.isEmpty(dataFromMobileConfig) && (object = JDJSON.parseObject(dataFromMobileConfig)) != null) {
            queueItem.isNewStyle = TextUtils.equals(object.optString("isNewStyle"), "1");
            queueItem.newStyleCountDownTime = Math.max(object.optInt("countDownTime", 60), 10);
            if (TextUtils.isEmpty(queueItem.leftBtnTitle)) {
                queueItem.leftBtnTitle = object.optString("leftBtnTitle", "");
            }
            if (TextUtils.isEmpty(queueItem.leftBtnUrl)) {
                queueItem.leftBtnUrl = object.optString("leftBtnUrl", "");
            }
            if (TextUtils.isEmpty(queueItem.rightBtnTitle)) {
                queueItem.rightBtnTitle = object.optString("rightBtnTitle", "");
            }
            if (TextUtils.isEmpty(queueItem.rightBtnUrl)) {
                queueItem.rightBtnUrl = object.optString("rightBtnUrl", "");
            }
        }
        return handleQueueItem(queueItem);
    }
}
