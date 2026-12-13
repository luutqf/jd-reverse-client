package com.jingdong.common.deeplinkhelper.imhelper;

import android.content.Context;
import com.jingdong.aura.provided.api.AuraInstallRequest;
import com.jingdong.aura.provided.api.IAuraInstallManager;
import com.jingdong.aura.serviceloder.AuraServiceLoader;
import com.jingdong.jdsdk.auraSetting.AuraBundleConfig;
import com.jingdong.sdk.threadpool.ThreadManager;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/DDProvidedUtils.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ICSSDK`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>downLoadAura</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>downLoadAuraSlince</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isBundlePrepared</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isBundlePreparedSnnc</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>downLoadAura</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>downLoadAuraSlince</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDProvidedUtils {
    public static final String ICSSDK = "com.jd.lib.icssdk";

    public interface Callback {
        void onFailed();

        void onSuccess();
    }

    public static void downLoadAura(Context context, AuraInstallRequest.IOnSuccessListener iOnSuccessListener) {
        if (context != null) {
            try {
                ((IAuraInstallManager) AuraServiceLoader.get(context, IAuraInstallManager.class)).startInstall(context, new AuraInstallRequest.Builder().setBundleName(ICSSDK).setAuraInstallStyle(AuraInstallRequest.AURA_INSTALL_STYLE1).addOnSuccessListener(iOnSuccessListener).build());
            } catch (Exception unused) {
            }
        }
    }

    public static void downLoadAuraSlince(Context context, AuraInstallRequest.IOnSuccessListener iOnSuccessListener) {
        if (context != null) {
            try {
                ((IAuraInstallManager) AuraServiceLoader.get(context, IAuraInstallManager.class)).startInstall(context, new AuraInstallRequest.Builder().setBundleName(ICSSDK).setDownloadType(1).addOnSuccessListener(iOnSuccessListener).build());
            } catch (Exception unused) {
            }
        }
    }

    public static void isBundlePrepared(final Callback callback) {
        ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.imhelper.a
            @Override // java.lang.Runnable
            public final void run() {
                DDProvidedUtils.lambda$isBundlePrepared$0(callback);
            }
        });
    }

    public static void isBundlePreparedSnnc(Callback callback) {
        boolean zIsBundlePreparedV2 = AuraBundleConfig.getInstance().isBundlePreparedV2(ICSSDK);
        if (callback != null) {
            if (zIsBundlePreparedV2) {
                callback.onSuccess();
            } else {
                callback.onFailed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isBundlePrepared$0(Callback callback) {
        boolean zIsBundlePreparedV2 = AuraBundleConfig.getInstance().isBundlePreparedV2(ICSSDK);
        if (callback != null) {
            if (zIsBundlePreparedV2) {
                callback.onSuccess();
            } else {
                callback.onFailed();
            }
        }
    }

    public static void downLoadAura(Context context, AuraInstallRequest.IOnSuccessListener iOnSuccessListener, AuraInstallRequest.IOnFailerListener iOnFailerListener) {
        if (context != null) {
            try {
                ((IAuraInstallManager) AuraServiceLoader.get(context, IAuraInstallManager.class)).startInstall(context, new AuraInstallRequest.Builder().setBundleName(ICSSDK).setAuraInstallStyle(AuraInstallRequest.AURA_INSTALL_STYLE1).addOnSuccessListener(iOnSuccessListener).addOnFailerListener(iOnFailerListener).build());
            } catch (Exception unused) {
            }
        }
    }

    public static void downLoadAuraSlince(Context context, AuraInstallRequest.IOnSuccessListener iOnSuccessListener, AuraInstallRequest.IOnFailerListener iOnFailerListener) {
        if (context != null) {
            try {
                ((IAuraInstallManager) AuraServiceLoader.get(context, IAuraInstallManager.class)).startInstall(context, new AuraInstallRequest.Builder().setBundleName(ICSSDK).setDownloadType(1).addOnSuccessListener(iOnSuccessListener).addOnFailerListener(iOnFailerListener).build());
            } catch (Exception unused) {
            }
        }
    }
}
