package com.jingdong.common.utils;

import android.content.Context;
import android.text.TextUtils;
import com.jingdong.aura.provided.api.AuraInstallRequest;
import com.jingdong.aura.provided.api.IAuraInstallManager;
import com.jingdong.aura.serviceloder.AuraServiceLoader;
import com.jingdong.jdsdk.auraSetting.AuraBundleConfig;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/CheckAuraInstallUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`BUNDLE_NAME_JD_FRIEND`、`BUNDLE_NAME_JD_PROMOTION`、`BUNDLE_NAME_JD_SETTING`、`TAG`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>installAura</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onSuccess</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isBundlePrepered</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CheckAuraInstallUtils {
    public static String BUNDLE_NAME_JD_FRIEND = "com.jd.lib.jdfriend";
    public static String BUNDLE_NAME_JD_PROMOTION = "com.jd.lib.jingdongpromotion";
    public static String BUNDLE_NAME_JD_SETTING = "com.jd.lib.setting";
    public static String TAG = "CheckAuraInstallUtils";

    public static void installAura(Context context, String text2, final AuraInstallRequest.IOnSuccessListener iOnSuccessListener) {
        if (context == null || TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            ((IAuraInstallManager) AuraServiceLoader.get(context, IAuraInstallManager.class)).startInstall(context, new AuraInstallRequest.Builder().setBundleName(text2).setAuraInstallStyle(AuraInstallRequest.AURA_INSTALL_STYLE1).addOnSuccessListener(new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.utils.CheckAuraInstallUtils.1
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
                public void onSuccess() {
                    AuraInstallRequest.IOnSuccessListener iOnSuccessListener2 = iOnSuccessListener;
                    if (iOnSuccessListener2 != null) {
                        iOnSuccessListener2.onSuccess();
                        if (OKLog.D) {
                            OKLog.d(CheckAuraInstallUtils.TAG, "onSuccess");
                        }
                    }
                }
            }).build());
        } catch (Throwable unused) {
        }
    }

    public static boolean isBundlePrepered(String text2) {
        return AuraBundleConfig.getInstance().isBundlePrepared(text2);
    }
}
