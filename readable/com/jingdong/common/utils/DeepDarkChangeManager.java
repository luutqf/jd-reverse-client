package com.jingdong.common.utils;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.jingdong.common.recommend.RecommendMtaUtils;
import com.jingdong.common.ui.JDCheckDialog;
import com.jingdong.common.ui.JDDialogFactory;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.constant.Constants;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.utils.JDSharedPreferences;
import com.jingdong.sdk.aac.data.BaseLiveData;
import com.jingdong.sdk.eldermode.util.JDElderModeUtils;
import com.jingdong.sdk.jdtoast.ToastUtils;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.tracker.EventCollector;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 逆向注释：`com/jingdong/common/utils/DeepDarkChangeManager.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_DARK_MODE_HAS_SWITCHED`、`MODE_DARK`、`MODE_LIGHT`。
 *
 * <h3>成员方法（25 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getSysUIMode</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>isShowDarkGuide</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>addDeepDarkChangeListener</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>clearDeepDarkChangeListeners</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getDarkModeStatus</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getDarkModeSwitchHasTurned</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getDeepDarkGuideSwitch</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getIsUIModeFollowSystem</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getUIMode</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>handleUIModeConfiguration</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>isAtLeastQ</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>notifyDeepDarkChanged</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>postValueActive</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>removeDeepDarkChangeListener</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>saveDeepDarkSwitch</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setDarkModeSwitchTurned</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setIsUIModeFollowSystem</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>showDarkGuide</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onClick</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>onDismiss</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>addDeepDarkChangeListener</code></td><td>3</td></tr>
 * <tr><td>23</td><td>public</td><td><code>removeDeepDarkChangeListener</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>addDeepDarkChangeListener</code></td><td>3</td></tr>
 * <tr><td>25</td><td>public</td><td><code>addDeepDarkChangeListener</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepDarkChangeManager {
    public static final String KEY_DARK_MODE_HAS_SWITCHED = "dark_mode_has_switched";
    public static final int MODE_DARK = 1;
    public static final int MODE_LIGHT = 0;
    private static final String TAG = "DeepDarkChangeManager";
    private AtomicInteger currentUIMode;
    private boolean isUIModeFollowSystem;
    private BaseLiveData<Integer> liveData;
    private CopyOnWriteArrayList<OnUIModeChangeListener> onDeepDarkChangeListeners;
    private SharedPreferences sharedPreferences;

    public interface OnDarkGuardListener {
        void onDismiss(boolean flag);
    }

    public interface OnUIModeChangeListener {
        void onUIModeChanged(int index);
    }

    private static class SingletonHolder {
        private static final DeepDarkChangeManager INSTANCE = new DeepDarkChangeManager();

        private SingletonHolder() {
        }
    }

    private DeepDarkChangeManager() {
        if (this.sharedPreferences == null) {
            this.sharedPreferences = new JDSharedPreferences(JdSdk.getInstance().getApplicationContext(), "jd_deepdark_ui_mode_sp", 0);
        }
        this.liveData = new BaseLiveData<Integer>() { // from class: com.jingdong.common.utils.DeepDarkChangeManager.1
        };
        this.currentUIMode = new AtomicInteger();
        boolean flag = this.sharedPreferences.getBoolean(Constants.DEEP_DARK_FOLLOW_SYS_SWITCH, false);
        this.isUIModeFollowSystem = flag;
        if (flag) {
            saveDeepDarkSwitch(getSysUIMode());
        } else {
            this.currentUIMode.set(this.sharedPreferences.getInt(Constants.DEEP_DARK_MODE, 0));
        }
    }

    public static DeepDarkChangeManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    private int getSysUIMode() {
        try {
            Configuration configuration = JdSdk.getInstance().getApplication().getResources().getConfiguration();
            if (configuration == null) {
                return 0;
            }
            int index = configuration.uiMode & 48;
            if (OKLog.D) {
                OKLog.d(TAG, "getSysUIMode mode=" + index);
            }
            return index != 32 ? 0 : 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    private boolean isShowDarkGuide(Context context) {
        if (context == null) {
            return false;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "是否展示过暗黑引导弹窗=" + this.sharedPreferences.getBoolean(Constants.DEEP_DARK_GUIDE_DIALOG, false));
            OKLog.d(TAG, "暗黑统一开关=" + getDeepDarkGuideSwitch());
            OKLog.d(TAG, "当前系统是否为暗黑=" + getDarkModeStatus(context));
            OKLog.d(TAG, "系统是否为Android10及以上=" + isAtLeastQ());
            OKLog.d(TAG, "是否操作过暗黑模式设置页面的2个开关=" + getDarkModeSwitchHasTurned());
            OKLog.d(TAG, "当前的模式(标准/长辈)=" + JDElderModeUtils.getElderMode());
        }
        return !this.sharedPreferences.getBoolean(Constants.DEEP_DARK_GUIDE_DIALOG, false) && getDeepDarkGuideSwitch() && getDarkModeStatus(context) && isAtLeastQ() && !getDarkModeSwitchHasTurned() && JDElderModeUtils.getElderMode() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showDarkGuide$0(OnDarkGuardListener onDarkGuardListener, DialogInterface dialogInterface) {
        if (onDarkGuardListener != null) {
            onDarkGuardListener.onDismiss(true);
        }
    }

    public void addDeepDarkChangeListener(LifecycleOwner lifecycleOwner, Observer<Integer> observer) {
        if (lifecycleOwner == null || observer == null) {
            return;
        }
        this.liveData.observe(lifecycleOwner, observer);
    }

    public void clearDeepDarkChangeListeners() {
        CopyOnWriteArrayList<OnUIModeChangeListener> copyOnWriteArrayList = this.onDeepDarkChangeListeners;
        if (copyOnWriteArrayList == null) {
            return;
        }
        copyOnWriteArrayList.clear();
    }

    public boolean getDarkModeStatus(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public boolean getDarkModeSwitchHasTurned() {
        return this.sharedPreferences.getBoolean(KEY_DARK_MODE_HAS_SWITCHED, false);
    }

    public boolean getDeepDarkGuideSwitch() {
        return true;
    }

    public boolean getIsUIModeFollowSystem() {
        return this.isUIModeFollowSystem;
    }

    public int getUIMode() {
        if (OKLog.D) {
            OKLog.d(TAG, "getUIMode=" + this.currentUIMode.get());
        }
        return this.currentUIMode.get();
    }

    public void handleUIModeConfiguration(Configuration configuration) {
        if (configuration == null) {
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "handleUIModeConfiguration=" + configuration);
            OKLog.d(TAG, "isUIModeFollowSystem=" + this.isUIModeFollowSystem);
        }
        if (this.isUIModeFollowSystem) {
            int index = configuration.uiMode & 48;
            if (OKLog.D) {
                OKLog.d(TAG, "mode=" + index);
            }
            if (index != 16) {
                if (index != 32 || getUIMode() == 1) {
                    return;
                } else {
                    saveDeepDarkSwitch(1);
                }
            } else if (getUIMode() == 0) {
                return;
            } else {
                saveDeepDarkSwitch(0);
            }
            notifyDeepDarkChanged(this.currentUIMode.get());
        }
    }

    public boolean isAtLeastQ() {
        String text = Build.VERSION.CODENAME;
        return (text.length() == 1 && text.charAt(0) >= 'Q' && text.charAt(0) <= 'Z') || Build.VERSION.SDK_INT > 28;
    }

    public void notifyDeepDarkChanged(int index) {
        if (OKLog.D) {
            OKLog.d(TAG, "notifyDeepDarkChanged_uiMode=" + index);
        }
        this.liveData.postValue(Integer.valueOf(index));
        CopyOnWriteArrayList<OnUIModeChangeListener> copyOnWriteArrayList = this.onDeepDarkChangeListeners;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        for (int size = this.onDeepDarkChangeListeners.size() - 1; size >= 0; size--) {
            OnUIModeChangeListener onUIModeChangeListener = this.onDeepDarkChangeListeners.get(size);
            if (onUIModeChangeListener != null) {
                try {
                    onUIModeChangeListener.onUIModeChanged(index);
                } catch (Exception unused) {
                }
            }
        }
    }

    public void postValueActive() {
        try {
            if (this.liveData != null) {
                if (OKLog.D) {
                    OKLog.d(TAG, "postValueActive-getUIMode()=" + getUIMode());
                }
                this.liveData.setValue(Integer.valueOf(getUIMode()));
            }
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(new Exception("postValueActive_" + error11));
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public void removeDeepDarkChangeListener(Observer<Integer> observer) {
        if (observer != null) {
            this.liveData.removeObserver(observer);
        }
    }

    public void saveDeepDarkSwitch(int index) {
        this.currentUIMode.set(index);
        this.sharedPreferences.edit().putInt(Constants.DEEP_DARK_MODE, index).apply();
    }

    public void setDarkModeSwitchTurned() {
        this.sharedPreferences.edit().putBoolean(KEY_DARK_MODE_HAS_SWITCHED, true).apply();
    }

    public void setIsUIModeFollowSystem(boolean flag) {
        this.isUIModeFollowSystem = flag;
        this.sharedPreferences.edit().putBoolean(Constants.DEEP_DARK_FOLLOW_SYS_SWITCH, flag).apply();
    }

    public boolean showDarkGuide(final Context context, final OnDarkGuardListener onDarkGuardListener) {
        if (isShowDarkGuide(context)) {
            final JDCheckDialog jDCheckDialogCreateJdDialogWithStyle6 = JDDialogFactory.getInstance().createJdDialogWithStyle6(context, context.getResources().getString(y10.b.field73404), context.getResources().getString(y10.b.field73402), context.getResources().getString(y10.b.field73401), context.getResources().getString(y10.b.field73403));
            jDCheckDialogCreateJdDialogWithStyle6.setOnLeftButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.DeepDarkChangeManager.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    EventCollector.onViewPreClickedStatic(view);
                    JDMtaUtils.onClickWithPageId(context, "Home_DeepBlackPopupClose", getClass().getSimpleName(), RecommendMtaUtils.Home_PageId);
                    jDCheckDialogCreateJdDialogWithStyle6.dismiss();
                }
            });
            jDCheckDialogCreateJdDialogWithStyle6.setOnRightButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.DeepDarkChangeManager.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    EventCollector.onViewPreClickedStatic(view);
                    JDMtaUtils.onClickWithPageId(context, "Home_DeepBlackPopup", getClass().getSimpleName(), RecommendMtaUtils.Home_PageId);
                    DeepDarkChangeManager.this.setIsUIModeFollowSystem(true);
                    DeepDarkChangeManager.this.handleUIModeConfiguration(context.getResources().getConfiguration());
                    Context context2 = context;
                    ToastUtils.showToast(context2, context2.getResources().getString(y10.b.field73405));
                    jDCheckDialogCreateJdDialogWithStyle6.dismiss();
                }
            });
            this.sharedPreferences.edit().putBoolean(Constants.DEEP_DARK_GUIDE_DIALOG, true).apply();
            jDCheckDialogCreateJdDialogWithStyle6.show();
            jDCheckDialogCreateJdDialogWithStyle6.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.jingdong.common.utils.h
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    DeepDarkChangeManager.lambda$showDarkGuide$0(onDarkGuardListener, dialogInterface);
                }
            });
            JDMtaUtils.sendExposureData(context, getClass().getSimpleName(), RecommendMtaUtils.Home_PageId, "", "Home_DeepBlackPopup_Expo", "", "", "", "");
            return true;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "showDarkGuide_context=" + context);
        }
        if (onDarkGuardListener != null) {
            onDarkGuardListener.onDismiss(false);
        }
        return false;
    }

    public void addDeepDarkChangeListener(LifecycleOwner lifecycleOwner, Observer<Integer> observer, boolean flag) {
        if (flag) {
            addDeepDarkChangeListener(lifecycleOwner, observer);
        } else {
            if (lifecycleOwner == null || observer == null) {
                return;
            }
            addDeepDarkChangeListener(lifecycleOwner, new DeepDarkObserverWrapper(observer, this.liveData));
        }
    }

    public boolean removeDeepDarkChangeListener(OnUIModeChangeListener onUIModeChangeListener) {
        CopyOnWriteArrayList<OnUIModeChangeListener> copyOnWriteArrayList = this.onDeepDarkChangeListeners;
        return copyOnWriteArrayList != null && copyOnWriteArrayList.remove(onUIModeChangeListener);
    }

    public void addDeepDarkChangeListener(LifecycleOwner lifecycleOwner, Object obj, DeepDarkObserver deepDarkObserver) {
        DeepDarkWrapper deepDarkWrapper = new DeepDarkWrapper(obj, deepDarkObserver);
        if (lifecycleOwner == null || deepDarkObserver == null) {
            return;
        }
        this.liveData.observe(lifecycleOwner, deepDarkWrapper);
    }

    public boolean addDeepDarkChangeListener(OnUIModeChangeListener onUIModeChangeListener) {
        if (this.onDeepDarkChangeListeners == null) {
            this.onDeepDarkChangeListeners = new CopyOnWriteArrayList<>();
        }
        return this.onDeepDarkChangeListeners.add(onUIModeChangeListener);
    }
}
