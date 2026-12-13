package com.jingdong.common.network;

import com.jingdong.common.utils.HardGuardVerifyTools;
import com.jingdong.common.utils.JDGetWayQueueTools;
import com.jingdong.common.utils.SampleGuardVerifyTools;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/network/WindowPopManager.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`、`STATE_DISMISS`、`STATE_INITIAL`、`STATE_SHOW`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>notifyStateChange</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>dismiss</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getState</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setStateChangeLister</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>show</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onWindowDismiss</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onWindowShow</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>checkAndHandlePopWindow</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isGateWayQueueWindowShowing</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>shouldInterceptResponse</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WindowPopManager {
    public static final String TAG = "PopWindowManager";
    private static volatile boolean isGateWayWindowShowing = false;
    private JDGetWayQueueTools gatewayQueueTools;
    private HardGuardVerifyTools hardGuardVerifyTools;
    private SampleGuardVerifyTools sampleGuardVerifyTools;
    private WindowStateListener windowStateListener;

    private static class Singleton {
        private static WindowPopManager instance = new WindowPopManager();

        private Singleton() {
        }
    }

    public interface StateChangeListener {
        void onWindowDismiss(WindowType windowType);

        void onWindowShow(WindowType windowType);
    }

    public static class WindowState {
        public static final int STATE_DISMISS = 4;
        public static final int STATE_INITIAL = 0;
        public static final int STATE_SHOW = 1;
        protected int mState = 0;
        protected StateChangeListener mStateChangeLister;
        protected final WindowType mType;

        public WindowState(WindowType windowType) {
            this.mType = windowType;
        }

        private void notifyStateChange() {
            StateChangeListener stateChangeListener;
            int index = this.mState;
            if (index != 1) {
                if (index == 4 && (stateChangeListener = this.mStateChangeLister) != null) {
                    stateChangeListener.onWindowDismiss(this.mType);
                    return;
                }
                return;
            }
            StateChangeListener stateChangeListener2 = this.mStateChangeLister;
            if (stateChangeListener2 != null) {
                stateChangeListener2.onWindowShow(this.mType);
            }
        }

        public void dismiss() {
            this.mState = 4;
            notifyStateChange();
        }

        public int getState() {
            return this.mState;
        }

        public void setStateChangeLister(StateChangeListener stateChangeListener) {
            this.mStateChangeLister = stateChangeListener;
        }

        public void show() {
            this.mState = 1;
            notifyStateChange();
        }
    }

    public class WindowStateListener implements StateChangeListener {
        public WindowStateListener() {
        }

        @Override // com.jingdong.common.network.WindowPopManager.StateChangeListener
        public void onWindowDismiss(WindowType windowType) {
            if (windowType == WindowType.TYPE_601) {
                if (OKLog.D) {
                    OKLog.d(WindowPopManager.TAG, "601弹窗消失");
                }
                boolean unused = WindowPopManager.isGateWayWindowShowing = false;
                WindowPopManager.this.hardGuardVerifyTools.triggerPendingRequest();
                return;
            }
            if (windowType == WindowType.TYPE_HARD_GUARD_VERIFY) {
                if (OKLog.D) {
                    OKLog.d(WindowPopManager.TAG, "强验证弹窗消失");
                }
                WindowPopManager.this.gatewayQueueTools.triggerPendingRequest();
            }
        }

        @Override // com.jingdong.common.network.WindowPopManager.StateChangeListener
        public void onWindowShow(WindowType windowType) {
            if (windowType == WindowType.TYPE_601) {
                if (OKLog.D) {
                    OKLog.d(WindowPopManager.TAG, "弹起了601弹窗");
                }
                boolean unused = WindowPopManager.isGateWayWindowShowing = true;
            } else if (windowType == WindowType.TYPE_HARD_GUARD_VERIFY && OKLog.D) {
                OKLog.d(WindowPopManager.TAG, "弹起了强验证");
            }
        }
    }

    public enum WindowType {
        TYPE_601,
        TYPE_HARD_GUARD_VERIFY
    }

    private WindowPopManager() {
        this.windowStateListener = new WindowStateListener();
        HardGuardVerifyTools hardGuardVerifyTools = new HardGuardVerifyTools();
        this.hardGuardVerifyTools = hardGuardVerifyTools;
        hardGuardVerifyTools.setWindowStateChangeListener(this.windowStateListener);
        JDGetWayQueueTools jDGetWayQueueTools = JDGetWayQueueTools.getInstance();
        this.gatewayQueueTools = jDGetWayQueueTools;
        jDGetWayQueueTools.setWindowStateChangeListener(this.windowStateListener);
        this.sampleGuardVerifyTools = new SampleGuardVerifyTools();
    }

    public static WindowPopManager getInstance() {
        return Singleton.instance;
    }

    public boolean checkAndHandlePopWindow(HttpResponse httpResponse, HttpSetting httpSetting) throws HttpError {
        if (OKLog.D) {
            OKLog.d(TAG, "checkAndHandlePopWindow 线程ID：" + Thread.currentThread().getId());
        }
        if (this.gatewayQueueTools.shouldInterceptRequest(httpResponse)) {
            boolean flag = !this.hardGuardVerifyTools.isWindowShowing();
            if (OKLog.D) {
                OKLog.d(TAG, "拦截到网关排队请求，是否弹起窗口: " + flag);
            }
            JDHttpTookit.getEngine().getHardGuardVerifyPlugin().removeSampleHandleView();
            if (JDGetWayQueueTools.getInstance().checkAndDoQueue(httpResponse, httpSetting, flag)) {
                if (httpSetting.getOnEndListener() != null && (httpSetting.getOnEndListener() instanceof DefaultEffectHttpListener)) {
                    ((DefaultEffectHttpListener) httpSetting.getOnEndListener()).clearMission();
                }
                return true;
            }
            HttpError httpError = new HttpError();
            httpError.setHttpResponse(httpResponse);
            httpError.setResponseCode(httpResponse.getStatusCode());
            httpError.setJsonCode(httpResponse.getCode());
            httpError.setErrorCode(601);
            throw httpError;
        }
        if (!this.hardGuardVerifyTools.shouldInterceptRequest(httpResponse)) {
            if (!this.sampleGuardVerifyTools.shouldInterceptRequest(httpResponse)) {
                return false;
            }
            boolean flag12 = !this.gatewayQueueTools.isWindowShowing();
            if (OKLog.D) {
                OKLog.d(TAG, "拦截到抽样验证请求，是否弹起窗口: " + flag12);
            }
            if (httpSetting.getOnEndListener() != null && (httpSetting.getOnEndListener() instanceof DefaultEffectHttpListener)) {
                ((DefaultEffectHttpListener) httpSetting.getOnEndListener()).clearMission();
            }
            this.sampleGuardVerifyTools.checkAndHandleEvent(httpResponse, httpSetting, flag12);
            return false;
        }
        boolean flag13 = !this.gatewayQueueTools.isWindowShowing();
        if (OKLog.D) {
            OKLog.d(TAG, "拦截到神盾强验证请求，是否弹起窗口: " + flag13);
        }
        if (this.hardGuardVerifyTools.checkAndHandleEvent(httpResponse, httpSetting, flag13)) {
            if (httpSetting.getOnEndListener() != null && (httpSetting.getOnEndListener() instanceof DefaultEffectHttpListener)) {
                ((DefaultEffectHttpListener) httpSetting.getOnEndListener()).clearMission();
            }
            return true;
        }
        HttpError httpError2 = new HttpError();
        httpError2.setHttpResponse(httpResponse);
        httpError2.setResponseCode(httpResponse.getStatusCode());
        httpError2.setJsonCode(httpResponse.getCode());
        httpError2.setErrorCode(605);
        throw httpError2;
    }

    public boolean isGateWayQueueWindowShowing() {
        return isGateWayWindowShowing;
    }

    public boolean shouldInterceptResponse(HttpResponse httpResponse) {
        return this.gatewayQueueTools.shouldInterceptRequest(httpResponse) || this.hardGuardVerifyTools.shouldInterceptRequest(httpResponse) || this.sampleGuardVerifyTools.shouldInterceptRequest(httpResponse);
    }
}
