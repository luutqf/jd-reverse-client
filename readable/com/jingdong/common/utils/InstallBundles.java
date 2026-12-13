package com.jingdong.common.utils;

import android.content.Context;
import android.text.TextUtils;
import com.jingdong.aura.provided.api.AuraInstallRequest;
import com.jingdong.aura.provided.api.IAuraInstallManager;
import com.jingdong.aura.serviceloder.AuraServiceLoader;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.auraSetting.AuraBundleConfig;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/InstallBundles.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（17 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>installAvSdkBundle</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>installJdRtcV3SdkBundle</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>installMatrixBundle</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>installThreeDProductBundle</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>installVirtualHumanBundle</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isBundleAvsdkNotPrepared</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isBundleJdRtcV3SdkNotPrepared</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isBundleMatrixArNotPrepared</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isBundleVirtualHumanNotPrepared</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>fail</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>installBundle</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onSuccess</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onFailure</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>loopInstall</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onFail</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>start</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>success</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class InstallBundles {
    private static final String TAG = "InstallBundles";
    private String[] mBundles;
    private ICallback mCallback;
    private int mCurrentIndex = -1;

    public interface ICallback {
        void onFail();

        void onSuccess();
    }

    public InstallBundles(String[] strArr, ICallback iCallback) {
        this.mBundles = strArr;
        this.mCallback = iCallback;
    }

    public static void installAvSdkBundle(ICallback iCallback) {
        new InstallBundles(new String[]{AuraBundleInfos.getBundleNameFromBundleId(85)}, iCallback).start();
    }

    public static void installJdRtcV3SdkBundle(ICallback iCallback) {
        new InstallBundles(new String[]{AuraBundleInfos.getBundleNameFromBundleId(136)}, iCallback).start();
    }

    public static void installMatrixBundle(ICallback iCallback) {
        new InstallBundles(new String[]{AuraBundleInfos.getBundleNameFromBundleId(72)}, iCallback).start();
    }

    public static void installThreeDProductBundle(ICallback iCallback) {
        new InstallBundles(new String[]{AuraBundleInfos.getBundleNameFromBundleId(48)}, iCallback).start();
    }

    public static void installVirtualHumanBundle(ICallback iCallback) {
        new InstallBundles(new String[]{AuraBundleInfos.getBundleNameFromBundleId(105)}, iCallback).start();
    }

    public static boolean isBundleAvsdkNotPrepared() {
        return !AuraBundleConfig.getInstance().isBundlePrepared(AuraBundleInfos.getBundleNameFromBundleId(85));
    }

    public static boolean isBundleJdRtcV3SdkNotPrepared() {
        return !AuraBundleConfig.getInstance().isBundlePrepared(AuraBundleInfos.getBundleNameFromBundleId(136));
    }

    public static boolean isBundleMatrixArNotPrepared() {
        return !AuraBundleConfig.getInstance().isBundlePrepared(AuraBundleInfos.getBundleNameFromBundleId(72));
    }

    public static boolean isBundleVirtualHumanNotPrepared() {
        return !AuraBundleConfig.getInstance().isBundlePrepared(AuraBundleInfos.getBundleNameFromBundleId(105));
    }

    public void fail(ICallback iCallback) {
        if (iCallback != null) {
            iCallback.onFail();
        }
    }

    public void installBundle(String text2, final ICallback iCallback) {
        if (TextUtils.isEmpty(text2) || AuraBundleConfig.getInstance().isBundlePrepared(text2)) {
            if (iCallback != null) {
                iCallback.onSuccess();
            }
        } else {
            Context applicationContext = JdSdk.getInstance().getApplicationContext();
            OKLog.d(TAG, "====installBundle()install " + text2);
            ((IAuraInstallManager) AuraServiceLoader.get(applicationContext, IAuraInstallManager.class)).startInstall(applicationContext, new AuraInstallRequest.Builder().setBundleName(text2).setDownloadType(1).addOnSuccessListener(new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.utils.InstallBundles.3
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
                public void onSuccess() {
                    InstallBundles.this.success(iCallback);
                }
            }).addOnFailerListener(new AuraInstallRequest.IOnFailerListener() { // from class: com.jingdong.common.utils.InstallBundles.2
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnFailerListener
                public void onFailure(Exception exc) {
                    InstallBundles.this.fail(iCallback);
                }
            }).build());
        }
    }

    public void loopInstall() {
        int index = this.mCurrentIndex + 1;
        this.mCurrentIndex = index;
        if (index >= 0) {
            String[] strArr = this.mBundles;
            if (index < strArr.length) {
                installBundle(strArr[index], new ICallback() { // from class: com.jingdong.common.utils.InstallBundles.1
                    @Override // com.jingdong.common.utils.InstallBundles.ICallback
                    public void onFail() {
                        OKLog.d(InstallBundles.TAG, "====loopInstall() failed");
                        InstallBundles installBundles = InstallBundles.this;
                        installBundles.fail(installBundles.mCallback);
                    }

                    @Override // com.jingdong.common.utils.InstallBundles.ICallback
                    public void onSuccess() {
                        InstallBundles.this.loopInstall();
                    }
                });
                return;
            }
        }
        OKLog.d(TAG, "====loopInstall() all succeed");
        success(this.mCallback);
    }

    public void start() {
        String[] strArr = this.mBundles;
        if (strArr == null || strArr.length < 1) {
            fail(this.mCallback);
            return;
        }
        OKLog.d(TAG, "====start()mBundles length=" + this.mBundles.length);
        this.mCurrentIndex = -1;
        loopInstall();
    }

    public void success(ICallback iCallback) {
        if (iCallback != null) {
            iCallback.onSuccess();
        }
    }
}
