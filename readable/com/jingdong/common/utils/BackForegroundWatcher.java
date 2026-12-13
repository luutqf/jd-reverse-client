package com.jingdong.common.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import com.jd.lib.un.basewidget.widget.watermark.WatermarkConfig;
import com.jd.lib.un.basewidget.widget.watermark.WatermarkHelper;
import com.jd.sdk.language.MultiLanguageManager;
import com.jingdong.app.mall.bundle.jdattract.JdAttract;
import com.jingdong.app.mall.global.CommonProvider;
import com.jingdong.app.mall.global.GlobalStatusGetter;
import com.jingdong.app.mall.global.PasteStateRouterImpl;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.jdattract.JdAttractMPaasConfig;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.push.PushSdk;
import com.jingdong.common.share.JDSharedCommandSDKUtils;
import com.jingdong.common.unification.watermark.OnWatermarkResumeListener;
import com.jingdong.common.unification.watermark.UnWatermarkBusinessHelper;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/BackForegroundWatcher.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（21 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>createHelper</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>resume</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>isUiProcess</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>init</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>innerGetAppForegroundStatus</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isAppForeground</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isAppInitStateOrForeground</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onActivityConfigurationChanged</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onActivityCreated</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onActivityDestroyed</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onActivityPaused</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onActivityPreCreated</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onActivityResumed</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onActivitySaveInstanceState</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onActivityStarted</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onActivityStopped</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>registerListener</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>unRegisterListener</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>waterMark</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>init</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class BackForegroundWatcher implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "BackForegroundWatcher";
    private static volatile BackForegroundWatcher sInstance;
    private boolean mFirstLaunchActivity;
    private AtomicInteger stateCounter = new AtomicInteger();
    private AtomicBoolean hasInit = new AtomicBoolean(false);
    private Map<String, WatermarkHelper> waterHelpers = new HashMap();
    private CopyOnWriteArrayList<BackForegroundListener> mListeners = new CopyOnWriteArrayList<>();
    private boolean activityInitState = false;

    public interface BackForegroundListener {
        void onBackToForeground();

        void onForeToBackground();
    }

    private void createHelper(final Activity activity) {
        if (this.waterHelpers.get(activity.toString()) == null) {
            this.waterHelpers.put(activity.toString(), new WatermarkHelper());
            UnWatermarkBusinessHelper.getInstance().addResumeListener(activity.toString(), new OnWatermarkResumeListener() { // from class: com.jingdong.common.utils.BackForegroundWatcher.1
                @Override // com.jingdong.common.unification.watermark.OnWatermarkResumeListener
                public void resume() {
                    BackForegroundWatcher.this.waterMark(activity);
                }
            });
            waterMark(activity);
        }
    }

    public static BackForegroundWatcher getInstance() {
        if (sInstance == null) {
            synchronized (BackForegroundListener.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new BackForegroundWatcher();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return sInstance;
    }

    private boolean isUiProcess() {
        return ProcessUtil.isMainProcess() || ProcessUtil.isMantoProcess() || ProcessUtil.isSafeModeProcess() || ProcessUtil.isCrashReportProcess();
    }

    public void init(Application application) {
        init(application, false);
    }

    public boolean innerGetAppForegroundStatus() {
        boolean flag = this.stateCounter.get() > 0 || this.activityInitState;
        if (!flag && (ProcessUtil.isMainProcess() || ProcessUtil.isMantoProcess() || ProcessUtil.isSafeModeProcess() || ProcessUtil.isCrashReportProcess())) {
            flag = !JdSdk.getInstance().appInitialized();
            if (OKLog.D) {
                OKLog.d(TAG, "currentProcess::" + ProcessUtil.getProcessName(Process.myPid()) + " appInitialized()::" + flag);
            }
        }
        if (!PushSdk.getInstance().isAppAlive()) {
            return false;
        }
        if ((JdAttractMPaasConfig.needJudgeBackground() && ProcessUtil.isAttractProcess() && !JdAttract.mainIsAlive) || flag || !ABTestUtils.backForeWatcherSupportMultiProcess()) {
            return flag;
        }
        return GlobalStatusGetter.getVisualActNum() > 0;
    }

    public boolean isAppForeground() {
        boolean zIsAppForeground = GlobalStatusGetter.isAppForeground();
        if (OKLog.D) {
            OKLog.d(TAG, "currentProcess::" + ProcessUtil.getProcessName(Process.myPid()) + " isAppForeground()::" + zIsAppForeground);
        }
        return zIsAppForeground;
    }

    public boolean isAppInitStateOrForeground() {
        return isAppForeground();
    }

    public void onActivityConfigurationChanged(Activity activity) {
        if (activity instanceof BaseActivity) {
            return;
        }
        MultiLanguageManager.getInstance().handleJDLocal(activity, false);
        MultiLanguageManager.getInstance().onConfigurationChange(activity);
        if (OKLog.D) {
            OKLog.d(TAG, "config change update locale current:" + MultiLanguageManager.getInstance().getCurrentLanguage().name());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.activityInitState = true;
        if (Build.VERSION.SDK_INT >= 29 || (activity instanceof BaseActivity)) {
            return;
        }
        MultiLanguageManager.getInstance().handleJDLocal(activity, false);
        if (OKLog.D) {
            OKLog.d(TAG, "update locale current:" + MultiLanguageManager.getInstance().getCurrentLanguage().name());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.activityInitState = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        this.activityInitState = true;
        if (activity instanceof BaseActivity) {
            return;
        }
        MultiLanguageManager.getInstance().handleJDLocal(activity, false);
        if (OKLog.D) {
            OKLog.d(TAG, "update locale current:" + MultiLanguageManager.getInstance().getCurrentLanguage().name());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        MultiLanguageManager.getInstance().updateTransViewStatus(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.activityInitState = false;
        if (this.stateCounter.get() == 0) {
            this.stateCounter.incrementAndGet();
            if (OKLog.D) {
                OKLog.d(TAG, "剪贴板开关状态：" + PasteStateRouterImpl.getClipPasteStatusValue());
            }
            if (this.mFirstLaunchActivity) {
                this.mFirstLaunchActivity = false;
            } else {
                if (OKLog.D) {
                    OKLog.i(TAG, "onBackToForeground");
                }
                if (activity != null) {
                    PageRecoverController.getInstance().toForeground(activity.getClass().getName());
                }
                Iterator<BackForegroundListener> it = this.mListeners.iterator();
                while (it.hasNext()) {
                    it.next().onBackToForeground();
                }
                if (JDPrivacyHelper.isAcceptPrivacy(activity) && (activity instanceof BaseActivity)) {
                    JDSharedCommandSDKUtils.resumeForJDCommand((BaseActivity) activity);
                }
                if (activity instanceof BaseActivity) {
                    ((BaseActivity) activity).setManualResume(true);
                }
            }
        } else {
            this.stateCounter.incrementAndGet();
        }
        if (OKLog.D) {
            OKLog.i(TAG, "onActivityStarted stateCounter = " + this.stateCounter);
        }
        CommonProvider.d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        CommonProvider.a();
        if (this.stateCounter.decrementAndGet() == 0) {
            if (OKLog.D) {
                OKLog.i(TAG, "onForeToBackground");
                OKLog.d(TAG, "剪贴板开关状态：" + PasteStateRouterImpl.getClipPasteStatusValue());
            }
            if (activity != null) {
                PageRecoverController.getInstance().toBackground(activity.getClass().getName());
            }
            Iterator<BackForegroundListener> it = this.mListeners.iterator();
            while (it.hasNext()) {
                it.next().onForeToBackground();
            }
        }
        if (OKLog.D) {
            OKLog.i(TAG, "onActivityStopped stateCounter = " + this.stateCounter);
        }
    }

    public void registerListener(BackForegroundListener backForegroundListener) {
        if (this.mListeners.contains(backForegroundListener)) {
            return;
        }
        this.mListeners.add(backForegroundListener);
    }

    public void unRegisterListener(BackForegroundListener backForegroundListener) {
        this.mListeners.remove(backForegroundListener);
    }

    public void waterMark(@NotNull Activity activity) {
        WatermarkHelper watermarkHelper = this.waterHelpers.get(activity.toString());
        OKLog.d("WatermarkHelper", "onResume:" + watermarkHelper.toString() + "   " + activity.toString());
        if (!LoginUserBase.hasLogin()) {
            WatermarkConfig.getConfig().setCanAdd(false);
            watermarkHelper.remove();
        } else if (UnWatermarkBusinessHelper.getInstance().requestSwitch() && UnWatermarkBusinessHelper.getInstance().isJiaDianUser()) {
            WatermarkConfig.getConfig().setCanAdd(true);
            watermarkHelper.showByCanAdd(activity, LoginUserBase.getUserPin());
        } else {
            WatermarkConfig.getConfig().setCanAdd(false);
            watermarkHelper.remove();
        }
    }

    public void init(Application application, boolean flag) {
        if (application != null && this.hasInit.compareAndSet(false, true)) {
            this.mFirstLaunchActivity = true;
            if (flag) {
                this.stateCounter.set(1);
                this.mFirstLaunchActivity = false;
            }
            application.registerActivityLifecycleCallbacks(this);
            ABTestUtils.setBFSupportMultiProc();
        }
    }
}
