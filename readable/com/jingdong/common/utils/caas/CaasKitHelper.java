package com.jingdong.common.utils.caas;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.huawei.caas.caasservice.HwCaasHandler;
import com.huawei.caas.caasservice.HwCaasServiceCallBack;
import com.huawei.caas.caasservice.HwCaasServiceManager;
import com.huawei.caas.caasservice.HwCaasUtils;
import com.huawei.caas.caasservice.HwCallStateCallBack;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.res.StringUtil;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashSet;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/common/utils/caas/CaasKitHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（19 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>notifyCallState</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>initFail</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>initSuccess</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>releaseSuccess</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>caasKitInit</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>caasKitRelease</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getCurrentState</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isCaasKitInit</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isPausing</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>pauseShare</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>pauseShareOnActivityCreated</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>pauseShareSpecial</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>removeCaasInitListener</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>resumeShare</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>resumeShareOnActivityDestroyed</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>sendHide</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>sendShow</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CaasKitHelper {
    private static final int LOCATION_X = 60;
    private static final int LOCATION_Y = 50;
    private static final String TAG = "CaasKitHelper";
    private static final int VIEWHEIGHT = 248;
    private static final int VIEWWIDTH = 256;
    private static CaasKitHelper sCaasKitHelper;
    private HwCaasHandler mHwCaasHandler;
    private HwCaasServiceManager mHwCaasServiceManager;
    private boolean mIsCaasKitInit = false;
    private boolean mIsCaasKitInitSuccess = false;
    private boolean mIsHasCaaSContacts = false;
    private CaasInitListener caasInitListener = null;
    private HwCaasUtils.CallState currentState = HwCaasUtils.CallState.INVALID;
    private Set<String> needPauseActivityNames = new HashSet();
    private boolean isPausing = false;
    private int version = 100;
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    private HwCallStateCallBack mCallStateCallBack = new HwCallStateCallBack() { // from class: com.jingdong.common.utils.caas.CaasKitHelper.1
        @Override // com.huawei.caas.caasservice.HwCallStateCallBack
        public void notifyCallState(HwCaasUtils.CallState callState) {
            if (OKLog.D) {
                OKLog.d(CaasKitHelper.TAG, "notifyCallState currentState" + CaasKitHelper.this.currentState);
            }
            CaasKitHelper.this.currentState = callState;
        }
    };
    private HwCaasServiceCallBack mCallBack = new HwCaasServiceCallBack() { // from class: com.jingdong.common.utils.caas.CaasKitHelper.2
        @Override // com.huawei.caas.caasservice.HwCaasServiceCallBack
        public void initFail(int index) {
            CaasKitHelper.this.mainHandler.post(new Runnable() { // from class: com.jingdong.common.utils.caas.CaasKitHelper.2.2
                @Override // java.lang.Runnable
                public void run() {
                    if (CaasKitHelper.this.caasInitListener != null) {
                        CaasKitHelper.this.caasInitListener.onInitResult(false);
                    }
                }
            });
            CaasKitHelper.this.mIsCaasKitInitSuccess = false;
            if (OKLog.D) {
                OKLog.d(CaasKitHelper.TAG, "initFail  mIsCaasKitInitSuccess:false  retCode： " + index);
            }
        }

        @Override // com.huawei.caas.caasservice.HwCaasServiceCallBack
        public void initSuccess(HwCaasHandler hwCaasHandler) {
            CaasKitHelper.this.mHwCaasHandler = hwCaasHandler;
            if (CaasKitHelper.this.mHwCaasHandler != null) {
                CaasKitHelper.this.mHwCaasHandler.setCallerAppName(StringUtil.app_name);
                CaasKitHelper.this.mHwCaasHandler.setContactViewStyle(HwCaasUtils.ContactsViewStyle.FULL_SCREEN);
                CaasKitHelper.this.mHwCaasHandler.setCallStateCallBack(CaasKitHelper.this.mCallStateCallBack);
                CaasKitHelper caasKitHelper = CaasKitHelper.this;
                caasKitHelper.mIsHasCaaSContacts = caasKitHelper.mHwCaasHandler.hasCaaSContacts(HwCaasUtils.ContactsType.SCREEN_SHARING_CONTACTS);
                CaasKitHelper caasKitHelper2 = CaasKitHelper.this;
                caasKitHelper2.mIsCaasKitInitSuccess = caasKitHelper2.mIsHasCaaSContacts;
            }
            CaasKitHelper.this.mainHandler.post(new Runnable() { // from class: com.jingdong.common.utils.caas.CaasKitHelper.2.1
                @Override // java.lang.Runnable
                public void run() {
                    if (CaasKitHelper.this.caasInitListener != null) {
                        CaasKitHelper.this.caasInitListener.onInitResult(CaasKitHelper.this.mIsCaasKitInitSuccess);
                    }
                }
            });
            if (OKLog.D) {
                OKLog.d(CaasKitHelper.TAG, "initSuccess 初始化成功，但需要看联系人 mIsHasCaaSContacts: " + CaasKitHelper.this.mIsHasCaaSContacts + "  mIsCaasKitInitSuccess:" + CaasKitHelper.this.mIsCaasKitInitSuccess);
            }
        }

        @Override // com.huawei.caas.caasservice.HwCaasServiceCallBack
        public void releaseSuccess() {
            CaasKitHelper.this.mHwCaasHandler = null;
        }
    };
    private Context mContext = JdSdk.getInstance().getApplicationContext();

    private CaasKitHelper() {
    }

    public static synchronized CaasKitHelper getInstance() {
        try {
            if (sCaasKitHelper == null) {
                sCaasKitHelper = new CaasKitHelper();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return sCaasKitHelper;
    }

    public void caasKitInit(CaasInitListener caasInitListener) {
        String text;
        if (OKLog.D) {
            OKLog.d(TAG, "caas version:100");
        }
        if (Build.VERSION.SDK_INT > 28 && "1".equals(JDMobileConfig.getInstance().getConfig("hwcaas", "caaskit", "switch"))) {
            this.caasInitListener = caasInitListener;
            if (!this.mIsCaasKitInit) {
                HwCaasServiceManager hwCaasServiceManagerInit = HwCaasServiceManager.init();
                this.mHwCaasServiceManager = hwCaasServiceManagerInit;
                hwCaasServiceManagerInit.initHandler(this.mContext, 2, this.mCallBack);
                if (OKLog.D) {
                    OKLog.d(TAG, "caasKitInit mIsCaasKitInit = false");
                }
                this.mIsCaasKitInit = true;
                return;
            }
            if (caasInitListener != null) {
                caasInitListener.onInitResult(this.mIsCaasKitInitSuccess);
            }
            if (!OKLog.D) {
                return;
            }
            text = "caasKitInit mIsCaasKitInit = true,  mIsCaasKitInitSuccess: " + this.mIsCaasKitInitSuccess;
        } else if (!OKLog.D) {
            return;
        } else {
            text = "caasKitInit 不满足条件 mIsCaasKitInitSuccess: false";
        }
        OKLog.d(TAG, text);
    }

    public void caasKitRelease() {
        if (this.mIsCaasKitInit) {
            HwCaasServiceManager hwCaasServiceManager = this.mHwCaasServiceManager;
            if (hwCaasServiceManager != null) {
                hwCaasServiceManager.release();
                this.mHwCaasServiceManager = null;
            }
            this.mIsCaasKitInit = false;
            this.mIsCaasKitInitSuccess = false;
        }
    }

    public HwCaasUtils.CallState getCurrentState() {
        return this.currentState;
    }

    public boolean isCaasKitInit() {
        return this.mIsCaasKitInitSuccess;
    }

    public boolean isPausing() {
        return this.isPausing;
    }

    public void pauseShare() {
        HwCaasHandler hwCaasHandler = this.mHwCaasHandler;
        if (hwCaasHandler == null || !hwCaasHandler.sendEventToCaasService(4)) {
            return;
        }
        this.isPausing = true;
    }

    public void pauseShareOnActivityCreated(String text) {
        this.needPauseActivityNames.add(text);
        pauseShare();
    }

    public void pauseShareSpecial() {
        HwCaasHandler hwCaasHandler = this.mHwCaasHandler;
        if (hwCaasHandler != null) {
            hwCaasHandler.sendEventToCaasService(4);
        }
    }

    public void removeCaasInitListener() {
        this.caasInitListener = null;
    }

    public void resumeShare() {
        HwCaasHandler hwCaasHandler = this.mHwCaasHandler;
        if (hwCaasHandler != null && hwCaasHandler.sendEventToCaasService(5) && this.isPausing) {
            this.isPausing = false;
        }
    }

    public void resumeShareOnActivityDestroyed() {
        IMyActivity currentMyActivity = BaseFrameUtil.getInstance().getCurrentMyActivity();
        if (currentMyActivity == null || !this.needPauseActivityNames.contains(currentMyActivity.getClass().getName())) {
            resumeShare();
        }
    }

    public boolean sendHide() {
        HwCaasHandler hwCaasHandler = this.mHwCaasHandler;
        if (hwCaasHandler != null) {
            return hwCaasHandler.sendEventToCaasService(3);
        }
        return false;
    }

    public void sendShow() {
        HwCaasHandler hwCaasHandler = this.mHwCaasHandler;
        if (hwCaasHandler == null || !this.mIsHasCaaSContacts) {
            return;
        }
        hwCaasHandler.sendEventToCaasService(2);
    }
}
