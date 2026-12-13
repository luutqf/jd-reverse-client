package com.jingdong.common.network;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.dependency.IModalViewController;
import com.jingdong.jdsdk.network.toolbox.GlobalExecutorService;
import com.jingdong.sdk.oklog.OKLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * 逆向注释：`com/jingdong/common/network/EffectHttpListener.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`、`onTouchEvent`、`loadingViewTag`。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>addProgressBar2Modal</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>doShowModal</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>firstMission</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getModal</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onTouch</code></td><td>2</td></tr>
 * <tr><td>7</td><td>private</td><td><code>lastMission</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>addMission</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getLoadingTextView</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getRootLayout</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isUsersTouchEvent</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>release</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>removeMission</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setUsersTouchEvent</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>clearMission</code></td><td>0</td></tr>
 * <tr><td>16</td><td>protected</td><td><code>expungeHungState</code></td><td>0</td></tr>
 * <tr><td>17</td><td>protected</td><td><code>getDefaultRootFrameLayout</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getProgressBarRootLayout</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>isActivityHolder</code></td><td>1</td></tr>
 * <tr><td>20</td><td>protected</td><td><code>missionBegins</code></td><td>0</td></tr>
 * <tr><td>21</td><td>protected</td><td><code>missionComplete</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>onDestroy</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>setProgressBarRootLayout</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class EffectHttpListener implements InternalActivityLifecycleCallbacks.IDestroyListener {
    public static final String TAG = "EffectHttpListener";
    protected long loadingDelayTime = 0;
    protected String mActivityName;
    protected WeakReference<ViewGroup> mRootLayout;
    protected WeakReference<Activity> myActivity;
    public boolean onTouchEvent;
    protected static final Map<String, WeakHashMap<ViewGroup, State>> stateMap = Collections.synchronizedMap(new HashMap());
    protected static final List<State> stateList = Collections.synchronizedList(new ArrayList());
    public static String loadingViewTag = "LoadingViewTag";

    public class State implements Runnable {
        private static final int WAITING = -1;
        private static final int WAIT_TIME = 50;
        private boolean hasThread;
        private int missionCount;
        private ViewGroup modal;
        private View progressBar;
        private TextView progressTextView;
        private WeakReference<ViewGroup> rootLayout;
        private long showDelay;
        private Runnable showRunnable;
        private boolean usersTouchEvent;
        private int waitTime = 50;
        private boolean isTouch = false;
        private Handler mainThreadHandler = new Handler(Looper.getMainLooper());

        public State(WeakReference<ViewGroup> weakReference, long value) {
            this.showDelay = 0L;
            if (OKLog.D) {
                OKLog.d(EffectHttpListener.TAG, "=======create new State instance, showDelay=" + value + "======");
            }
            this.rootLayout = weakReference;
            this.showDelay = value;
        }

        private void addProgressBar2Modal() {
            this.modal.removeView(this.progressBar);
            try {
                View viewCreateProgressBar = JDHttpTookit.getEngine().getCustomUIComponentImpl().createProgressBar();
                this.progressBar = viewCreateProgressBar;
                this.modal.addView(viewCreateProgressBar);
            } catch (Throwable unused) {
                TextView textView = this.progressTextView;
                if (textView == null) {
                    TextView loadingTextView = getLoadingTextView();
                    this.progressTextView = loadingTextView;
                    loadingTextView.setText(StringUtil.net_loading);
                } else {
                    this.modal.removeView(textView);
                }
                this.modal.addView(this.progressTextView);
                if (OKLog.D) {
                    OKLog.d("=======>", "add progressTextView : " + StringUtil.net_loading);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void doShowModal() {
            ViewGroup viewGroup = this.rootLayout.get();
            ViewGroup modal = getModal();
            if (modal == null || viewGroup == null) {
                return;
            }
            addProgressBar2Modal();
            try {
                if (modal.getParent() == null) {
                    viewGroup.addView(modal, new ViewGroup.LayoutParams(-1, -1));
                }
            } catch (Throwable error2) {
                error2.printStackTrace();
            }
            viewGroup.invalidate();
            if (OKLog.D) {
                OKLog.d(EffectHttpListener.TAG, "firstMission -->> 添加Loading圈完毕");
            }
            try {
                Object obj = EffectHttpListener.this.myActivity;
                if (obj instanceof IModalViewController) {
                    ((IModalViewController) obj).onShowModal();
                }
            } catch (Throwable error3) {
                if (OKLog.D) {
                    error3.printStackTrace();
                }
            }
        }

        private void firstMission() {
            if (OKLog.D) {
                OKLog.d(EffectHttpListener.TAG, "********firstMission()*******");
            }
            if (this.hasThread) {
                this.waitTime = -1;
                notify();
            } else {
                if (this.showDelay <= 0) {
                    this.mainThreadHandler.post(new Runnable() { // from class: com.jingdong.common.network.EffectHttpListener.State.3
                        @Override // java.lang.Runnable
                        public void run() {
                            State.this.doShowModal();
                        }
                    });
                    return;
                }
                Runnable runnable = this.showRunnable;
                if (runnable != null) {
                    this.mainThreadHandler.removeCallbacks(runnable);
                }
                Runnable runnable2 = new Runnable() { // from class: com.jingdong.common.network.EffectHttpListener.State.2
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (State.this) {
                            try {
                                if (State.this.missionCount <= 0) {
                                    State.this.showRunnable = null;
                                } else {
                                    State.this.showRunnable = null;
                                    State.this.doShowModal();
                                }
                            } catch (Throwable error2) {
                                throw error2;
                            }
                        }
                    }
                };
                this.showRunnable = runnable2;
                this.mainThreadHandler.postDelayed(runnable2, this.showDelay);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ViewGroup getModal() {
            try {
                ViewGroup viewGroup = this.modal;
                if (viewGroup != null) {
                    return viewGroup;
                }
                RelativeLayout relativeLayout = new RelativeLayout(JDHttpTookit.getEngine().getApplicationContext());
                this.modal = relativeLayout;
                relativeLayout.setTag(EffectHttpListener.loadingViewTag);
                this.modal.setOnTouchListener(new View.OnTouchListener() { // from class: com.jingdong.common.network.EffectHttpListener.State.1
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (State.this.isTouch) {
                            return true;
                        }
                        return State.this.isUsersTouchEvent();
                    }
                });
                return this.modal;
            } catch (Throwable unused) {
                return null;
            }
        }

        private void lastMission() {
            if (this.hasThread) {
                this.waitTime = 50;
                notify();
            } else {
                try {
                    GlobalExecutorService.lightExecutorService().execute(this);
                    this.hasThread = true;
                } catch (Throwable unused) {
                }
            }
        }

        public synchronized boolean addMission() {
            try {
                this.missionCount++;
                if (OKLog.D) {
                    OKLog.d(EffectHttpListener.TAG, "addMission() 当前任务数量 ：" + this.missionCount);
                }
                if (this.missionCount != 1) {
                    return false;
                }
                firstMission();
                return true;
            } catch (Throwable error2) {
                throw error2;
            }
        }

        public TextView getLoadingTextView() {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            TextView textView = new TextView(JDHttpTookit.getEngine().getApplicationContext());
            textView.setPadding(10, 10, 10, 10);
            textView.setLayoutParams(layoutParams);
            textView.setGravity(17);
            textView.setBackgroundColor(15396337);
            return textView;
        }

        public WeakReference<ViewGroup> getRootLayout() {
            return this.rootLayout;
        }

        public boolean isUsersTouchEvent() {
            return this.usersTouchEvent;
        }

        public synchronized void release() {
            try {
                if (OKLog.D) {
                    OKLog.d(EffectHttpListener.TAG, "----------State->release() 释放state资源-----------");
                }
                this.waitTime = 50;
                notifyAll();
            } catch (Throwable error2) {
                throw error2;
            }
        }

        public synchronized boolean removeMission() {
            try {
                this.missionCount--;
                if (OKLog.D) {
                    OKLog.d(EffectHttpListener.TAG, "removeMission() 当前任务数量 ：" + this.missionCount);
                }
                int index = this.missionCount;
                if (index < 0) {
                    this.missionCount = 0;
                    if (OKLog.D) {
                        OKLog.d(EffectHttpListener.TAG, "removeMission() 没有打开loading...");
                    }
                    return false;
                }
                if (index >= 1) {
                    return false;
                }
                if (OKLog.D) {
                    OKLog.d(EffectHttpListener.TAG, "removeMission() 最后一个任务了，开始清除遮罩");
                }
                try {
                    EffectHttpListener.stateList.remove(this);
                    JDHttpTookit.getEngine().getInternalActivityLifecycleCallbacks().removeDestroyListener(EffectHttpListener.this);
                    Map<String, WeakHashMap<ViewGroup, State>> map = EffectHttpListener.stateMap;
                    synchronized (map) {
                        try {
                            if (map.get(EffectHttpListener.this.mActivityName) != null) {
                                WeakHashMap<ViewGroup, State> weakHashMap = map.get(EffectHttpListener.this.mActivityName);
                                ViewGroup viewGroup = this.rootLayout.get();
                                if (viewGroup != null && weakHashMap != null && weakHashMap.containsKey(viewGroup)) {
                                    weakHashMap.remove(viewGroup);
                                }
                            }
                        } catch (Throwable error2) {
                            throw error2;
                        }
                    }
                } catch (Throwable unused) {
                }
                Runnable runnable = this.showRunnable;
                if (runnable == null) {
                    lastMission();
                    return true;
                }
                this.mainThreadHandler.removeCallbacks(runnable);
                this.showRunnable = null;
                return true;
            } catch (Throwable error3) {
                throw error3;
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            try {
                if (OKLog.D) {
                    OKLog.d(EffectHttpListener.TAG, "DefaultEffectHttpListener_lastMission run() with threadId " + Thread.currentThread().getId());
                }
                do {
                    if (this.waitTime == -1) {
                        try {
                            if (OKLog.D) {
                                OKLog.d(EffectHttpListener.TAG, "撤销遮罩线程进入长期等待，threadId " + Thread.currentThread().getId());
                            }
                            wait();
                        } catch (InterruptedException error11) {
                            error = error11;
                            error.printStackTrace();
                        }
                    } else {
                        try {
                            if (OKLog.D) {
                                OKLog.d(EffectHttpListener.TAG, "撤销遮罩线程等待50ms后撤销遮罩，threadId " + Thread.currentThread().getId());
                            }
                            int index = this.waitTime;
                            this.waitTime = 0;
                            wait(index);
                        } catch (InterruptedException error12) {
                            error = error12;
                            error.printStackTrace();
                        }
                    }
                } while (this.waitTime != 0);
                if (OKLog.D) {
                    OKLog.d(EffectHttpListener.TAG, "DefaultEffectHttpListener_lastMission 开始撤销Loading圈 with threadId " + Thread.currentThread().getId());
                }
                this.mainThreadHandler.post(new Runnable() { // from class: com.jingdong.common.network.EffectHttpListener.State.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (OKLog.D) {
                            OKLog.d(EffectHttpListener.TAG, "UI线程移除Loading圈 -->> " + State.this.modal);
                        }
                        ViewGroup viewGroup = (ViewGroup) State.this.rootLayout.get();
                        ViewGroup modal = State.this.getModal();
                        if (viewGroup == null || modal == null) {
                            return;
                        }
                        modal.setOnTouchListener(null);
                        JDHttpTookit.getEngine().getCustomUIComponentImpl().releaseResource(State.this.progressBar);
                        viewGroup.removeView(modal);
                        viewGroup.invalidate();
                        ComponentCallbacks2 componentCallbacks2 = (Activity) EffectHttpListener.this.myActivity.get();
                        if (componentCallbacks2 == null) {
                            return;
                        }
                        try {
                            if (componentCallbacks2 instanceof IModalViewController) {
                                ((IModalViewController) componentCallbacks2).onHideModal();
                            }
                        } catch (Throwable error2) {
                            if (OKLog.D) {
                                error2.printStackTrace();
                            }
                        }
                    }
                });
                this.waitTime = 50;
                this.hasThread = false;
            } catch (Throwable error2) {
                throw error2;
            }
        }

        public void setUsersTouchEvent(boolean flag) {
            this.usersTouchEvent = flag;
        }
    }

    public EffectHttpListener(Activity activity, ViewGroup viewGroup) {
        WeakReference<Activity> weakReference = new WeakReference<>(activity);
        this.myActivity = weakReference;
        this.mActivityName = weakReference.get() != null ? this.myActivity.get().toString() : "";
        this.mRootLayout = viewGroup != null ? new WeakReference<>(viewGroup) : new WeakReference<>(getDefaultRootFrameLayout());
        JDHttpTookit.getEngine().getInternalActivityLifecycleCallbacks().addDestroyListener(this);
    }

    private void release() {
        Map<String, WeakHashMap<ViewGroup, State>> map = stateMap;
        synchronized (map) {
            try {
                WeakHashMap<ViewGroup, State> weakHashMap = map.get(this.mActivityName);
                WeakReference<ViewGroup> weakReference = this.mRootLayout;
                ViewGroup viewGroup = weakReference != null ? weakReference.get() : null;
                if (viewGroup == null) {
                    expungeHungState();
                    return;
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "release() rootLayout未被回收，可继续释放资源");
                }
                State state = weakHashMap != null ? weakHashMap.get(viewGroup) : null;
                if (state != null) {
                    state.release();
                    stateList.remove(state);
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    public void clearMission() {
        missionComplete();
    }

    protected void expungeHungState() {
        List<State> list = stateList;
        synchronized (list) {
            try {
                Iterator<State> it = list.iterator();
                while (it.hasNext()) {
                    State next = it.next();
                    if (next.getRootLayout().get() == null) {
                        if (OKLog.D) {
                            OKLog.d(TAG, "===== expungeHungState remove hung state =======");
                        }
                        next.release();
                        it.remove();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    protected ViewGroup getDefaultRootFrameLayout() {
        if (this.myActivity.get() == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) this.myActivity.get().getWindow().peekDecorView();
        if (viewGroup != null) {
            return viewGroup;
        }
        try {
            Thread.sleep(50L);
        } catch (InterruptedException unused) {
        }
        return getDefaultRootFrameLayout();
    }

    public ViewGroup getProgressBarRootLayout() {
        return this.mRootLayout.get();
    }

    @Override // com.jingdong.common.network.InternalActivityLifecycleCallbacks.IDestroyListener
    public boolean isActivityHolder(Activity activity) {
        if (OKLog.D) {
            OKLog.d("JDHttpTookit", "hold activity : " + this.mActivityName);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("destroyed activity : ");
            sb2.append(activity == null ? TNConstants.NULL_VALUE : activity.toString());
            OKLog.d("JDHttpTookit", sb2.toString());
        }
        return TextUtils.equals(this.mActivityName, activity.toString());
    }

    protected void missionBegins() {
        Map<String, WeakHashMap<ViewGroup, State>> map = stateMap;
        synchronized (map) {
            try {
                WeakHashMap<ViewGroup, State> weakHashMap = map.get(this.mActivityName);
                if (weakHashMap == null) {
                    weakHashMap = new WeakHashMap<>();
                }
                ViewGroup progressBarRootLayout = getProgressBarRootLayout();
                if (progressBarRootLayout == null) {
                    return;
                }
                State state = weakHashMap.get(progressBarRootLayout);
                if (OKLog.D) {
                    OKLog.d(TAG, "state rootLayout:" + progressBarRootLayout);
                    OKLog.d(TAG, "state get -->> " + state);
                }
                if (state == null) {
                    state = new State(this.mRootLayout, this.loadingDelayTime);
                    weakHashMap.put(progressBarRootLayout, state);
                    map.put(this.mActivityName, weakHashMap);
                    stateList.add(state);
                }
                state.setUsersTouchEvent(this.onTouchEvent);
                state.addMission();
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    protected void missionComplete() {
        Map<String, WeakHashMap<ViewGroup, State>> map = stateMap;
        synchronized (map) {
            try {
                WeakHashMap<ViewGroup, State> weakHashMap = map.get(this.mActivityName);
                WeakReference<ViewGroup> weakReference = this.mRootLayout;
                ViewGroup viewGroup = weakReference != null ? weakReference.get() : null;
                if (viewGroup == null) {
                    expungeHungState();
                    return;
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "missionComplete() rootLayout未被回收，可继续后续工作");
                }
                State state = weakHashMap != null ? weakHashMap.get(viewGroup) : null;
                if (state != null) {
                    state.removeMission();
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    @Override // com.jingdong.common.network.InternalActivityLifecycleCallbacks.IDestroyListener
    public void onDestroy() {
        Map<String, WeakHashMap<ViewGroup, State>> map = stateMap;
        synchronized (map) {
            release();
            map.remove(this.mActivityName);
        }
    }

    public void setProgressBarRootLayout(ViewGroup viewGroup) {
        if (viewGroup != null) {
            this.mRootLayout = new WeakReference<>(viewGroup);
        }
    }
}
