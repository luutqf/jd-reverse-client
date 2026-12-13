package com.jingdong.common.utils;

import android.os.Looper;
import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.promotelogin.PromoteChannelInfo;
import com.jingdong.jdsdk.auraSetting.AuraBundleConfig;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * 逆向注释：`com/jingdong/common/utils/AuraPreLoadBundleHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>loadBundle</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>preLoadBundle</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>preLoadBundleAtHome</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>preLoadBundleManual</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>preLoadClass</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AuraPreLoadBundleHelper {
    private static final String TAG = "AuraPreLoadBundleHelper";
    private boolean isInitPreLoad;

    private static class SingletonHolder {
        private static final AuraPreLoadBundleHelper INSTANCE = new AuraPreLoadBundleHelper();

        private SingletonHolder() {
        }
    }

    private AuraPreLoadBundleHelper() {
        this.isInitPreLoad = false;
    }

    public static AuraPreLoadBundleHelper getInstance() {
        return SingletonHolder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preLoadBundleAtHome$0(String text2) {
        loadBundle(ParseUtil.parseInt(text2, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preLoadBundleAtHome$1(String[] strArr) {
        for (String text2 : strArr) {
            if (!TextUtils.isEmpty(text2)) {
                loadBundle(ParseUtil.parseInt(text2, -1));
            }
        }
    }

    private void loadBundle(int index) {
        try {
            String bundleNameFromBundleId = AuraBundleInfos.getBundleNameFromBundleId(index);
            if (TextUtils.isEmpty(bundleNameFromBundleId) || AuraBundleConfig.getInstance().isBundleLoaded(bundleNameFromBundleId)) {
                return;
            }
            ArrayList<String> notPreparedProvidedBundles = AuraBundleConfig.getInstance().getNotPreparedProvidedBundles(bundleNameFromBundleId);
            if (notPreparedProvidedBundles != null && !notPreparedProvidedBundles.isEmpty()) {
                if (OKLog.W) {
                    OKLog.d(TAG, "preloadBundle=" + bundleNameFromBundleId + " is provided and is not prepared,skip preload");
                    return;
                }
                return;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "preloadBundle=" + bundleNameFromBundleId + " curThread=" + Thread.currentThread().getName());
            }
            AuraBundleConfig.getInstance().loadBundle(bundleNameFromBundleId);
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public void preLoadBundle(int index) {
        try {
            final String bundleNameFromBundleId = AuraBundleInfos.getBundleNameFromBundleId(index);
            if (TextUtils.isEmpty(bundleNameFromBundleId)) {
                return;
            }
            boolean zIsBundleLoaded = AuraBundleConfig.getInstance().isBundleLoaded(bundleNameFromBundleId);
            if (OKLog.D) {
                OKLog.d(TAG, "preLoadBundle-isBundleLoaded=" + zIsBundleLoaded);
            }
            if (zIsBundleLoaded) {
                return;
            }
            ThreadManager.single().post(new Runnable() { // from class: com.jingdong.common.utils.AuraPreLoadBundleHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    if (OKLog.D) {
                        OKLog.d(AuraPreLoadBundleHelper.TAG, "preLoadBundle-loadBundle=" + bundleNameFromBundleId + " curThread=" + Thread.currentThread().getName());
                    }
                    AuraBundleConfig.getInstance().loadBundle(bundleNameFromBundleId);
                }
            }, "preLoadBundle-" + bundleNameFromBundleId);
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public void preLoadBundleAtHome() {
        try {
            if (this.isInitPreLoad) {
                return;
            }
            String config = JDMobileConfig.getInstance().getConfig(ABTestUtils.KEY_BASE_ARCH_CONFIG_NAMESPACE, "preLoadBundle", PromoteChannelInfo.RETURN_TYPE_BUNDLE, "");
            if (TextUtils.isEmpty(config)) {
                return;
            }
            final String[] strArrSplit = config.split("#");
            if (OKLog.D) {
                OKLog.d(TAG, "preLoadBundleAtHome_bundles=" + config + " arr=" + Arrays.toString(strArrSplit));
            }
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return;
            }
            this.isInitPreLoad = true;
            String config2 = JDMobileConfig.getInstance().getConfig("AuraOpt", "AuraPreLoad", "multiThreadSwitch", "");
            boolean zEquals = "1".equals(JDMobileConfig.getInstance().getConfig("AuraOpt", "AuraPreLoad", "delaySwitch", ""));
            long value = ParseUtil.parseInt(JDMobileConfig.getInstance().getConfig("AuraOpt", "AuraPreLoad", TNConstants.ANIM_DELAY_TIME, ""), 0);
            if (OKLog.D) {
                OKLog.d(TAG, "preLoadBundleAtHome_delaySwitch=" + zEquals + " delayTime=" + value);
            }
            if (!"1".equals(config2)) {
                Runnable runnable = new Runnable() { // from class: com.jingdong.common.utils.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.field37818.lambda$preLoadBundleAtHome$1(strArrSplit);
                    }
                };
                if (!zEquals || value <= 0) {
                    ThreadManager.light().post(runnable, "preLoadBundle");
                    return;
                } else {
                    ThreadManager.light().postDelay(runnable, "preLoadBundle", value);
                    return;
                }
            }
            for (final String text2 : strArrSplit) {
                if (!TextUtils.isEmpty(text2)) {
                    Runnable runnable2 = new Runnable() { // from class: com.jingdong.common.utils.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.field37813.lambda$preLoadBundleAtHome$0(text2);
                        }
                    };
                    if (!zEquals || value <= 0) {
                        ThreadManager.light().post(runnable2, "preLoadBundle");
                    } else {
                        ThreadManager.light().postDelay(runnable2, "preLoadBundle", value);
                    }
                }
            }
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(new Exception("preLoadBundleAtHome-fail-" + error11));
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public void preLoadBundleManual(int index) {
        try {
            String config = JDMobileConfig.getInstance().getConfig(ABTestUtils.KEY_BASE_ARCH_CONFIG_NAMESPACE, "loadBundleManual", PromoteChannelInfo.RETURN_TYPE_BUNDLE, "");
            if (TextUtils.isEmpty(config)) {
                return;
            }
            String[] strArrSplit = config.split("#");
            if (OKLog.D) {
                OKLog.d(TAG, "preLoadBundleManual_bundles=" + config + " arr=" + Arrays.toString(strArrSplit));
            }
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return;
            }
            for (String text2 : strArrSplit) {
                if (TextUtils.equals(text2, String.valueOf(index))) {
                    preLoadBundle(index);
                }
            }
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(new Exception("preLoadBundleManual-fail-" + error11));
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public void preLoadClass(Runnable runnable) {
        try {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                if (OKLog.D) {
                    OKLog.d(TAG, "preLoadClass-runnable=" + runnable + " curThread=" + Thread.currentThread().getName());
                }
                if (runnable != null) {
                    ThreadManager.single().post(runnable);
                }
            }
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
    }
}
