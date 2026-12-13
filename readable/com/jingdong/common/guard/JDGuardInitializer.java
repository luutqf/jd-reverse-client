package com.jingdong.common.guard;

import android.text.TextUtils;
import com.jd.sec.LogoManager;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.utils.StatisticsReportUtil;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.sdk.oklog.OKLog;
import com.jd.security.jdguard.sdk.JdGuardInitializer;
import com.jd.security.jdguard.sdk.JdGuardConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 逆向注释：`com/jingdong/common/guard/JDGuardInitializer.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>ensureJdGuardInitialized</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>initIfNeeded</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>jdGuardInit</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDfpEid</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getEvaConfigs</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getJDGConfigs</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getUUID</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>loginA2</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>loginAppId</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>loginPin</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onSendStreamData</code></td><td>5</td></tr>
 * <tr><td>12</td><td>public</td><td><code>isPrivacyAgreed</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onEnd</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isXTime</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDGuardInitializer {
    private static final String TAG = "BaseApplication";
    private static final AtomicBoolean jdgInitFlag = new AtomicBoolean(false);
    private static final Object jdgInitLock = new Object();

    public static void ensureJdGuardInitialized() {
        AtomicBoolean atomicBoolean = jdgInitFlag;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (jdgInitLock) {
            try {
                if (!atomicBoolean.get() && TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "network", "enable_sync_load_jdg", "1"), "1")) {
                    jdGuardInit();
                    atomicBoolean.set(true);
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    public static void initIfNeeded() {
        if (jdgInitFlag.getAndSet(true)) {
            return;
        }
        jdGuardInit();
    }

    public static void jdGuardInit() {
        try {
            b.d dVar = new b.d() { // from class: com.jingdong.common.guard.JDGuardInitializer.1
                @Override // gs.b.d
                public String getDfpEid() {
                    return LogoManager.getInstance(JdSdk.getInstance().getApplication()).getLogo();
                }

                @Override // qs.d
                public Map<String, String> getEvaConfigs() {
                    return JDGuardHelper.getEvaConfigs();
                }

                @Override // qs.f
                public Map<String, String> getJDGConfigs() {
                    return JDGuardHelper.getJDGConfigs();
                }

                @Override // gs.b.d
                public String getUUID() {
                    return StatisticsReportUtil.readDeviceUUID();
                }

                public String loginA2() {
                    try {
                        return UserUtil.getWJLoginHelper().getA2();
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                public String loginAppId() {
                    try {
                        return "" + ((int) UserUtil.getJdLoginAppId());
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                @Override // gs.b.d
                public String loginPin() {
                    try {
                        return UserUtil.getWJLoginHelper().getPin();
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                @Override // gs.b.d
                public void onSendStreamData(HashMap<String, String> map, String text2, String text22, int index) {
                    JDGuardHelper.sendStreamData(map, text2, text22, index);
                }
            };
            a.h(new b.C1089b().r(JdSdk.getInstance().getApplication()).n(JDGuardHelper.getAppKey()).x(JDGuardHelper.getPicName()).z(JDGuardHelper.getSecName()).u(Configuration.isBeta()).q(dVar).s(!JDGuardHelper.enable()).t(JDGuardHelper.needEventPush()).v(JDGuardHelper.getEventPushPercentage()).y(new b.e() { // from class: com.jingdong.common.guard.JDGuardInitializer.3
                @Override // gs.b.e
                public boolean isPrivacyAgreed() {
                    return JDGuardHelper.isPrivacyAgreed();
                }
            }).o(new b.c() { // from class: com.jingdong.common.guard.JDGuardInitializer.4
                @Override // gs.b.c
                public void onEnd() {
                }

                @Override // gs.b.c
                public void onStart() {
                    JDGuardHelper.initJvm();
                }
            }).w(JDGuardHelper.onlyInitInMainProcess()).A(new b.f() { // from class: com.jingdong.common.guard.JDGuardInitializer.2
                @Override // gs.b.f
                public boolean isXTime() {
                    return JDGuardHelper.isXTime();
                }
            }).p());
        } catch (Throwable error2) {
            if (OKLog.E) {
                OKLog.e(TAG, error2);
            }
        }
    }
}
