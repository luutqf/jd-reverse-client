package com.jd.security.ccc;

import android.text.TextUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.taro.core.react.uimanager.ViewProps;
import java.util.Map;
import java.util.Objects;

/**
 * 逆向注释：`com/jd/security/ccc/j.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>h</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>i</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>j</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>BackForegroundListenerDelegate</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>l</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>DelayedTaskExecutor</code></td><td>0</td></tr>
 * <tr><td>7</td><td>private</td><td><code>u</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
class ConfigFlagChecker {

    /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
    static Map<String, String> field23335 = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean booleanField = false;

    private static void getHByString(String text2, String text22, Runnable runnable) {
        if (Objects.equals(field23335.get(text2), text22)) {
            runnable.run();
        }
    }

    public static boolean getI() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("TEE-CC", "config", "dmpUpload"));
    }

    public static boolean getJ() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs("TEE-CC", "gConfig");
        return Objects.equals(configs != null ? configs.get("jdgBackfillEnable") : null, "1");
    }

    public static boolean BackForegroundListenerDelegate() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs("TEE-CC", "gConfig");
        return !Objects.equals(configs != null ? configs.get("jdmaReportEnable") : null, "0");
    }

    public static boolean getL() {
        String config = JDMobileConfig.getInstance().getConfig("TEE-CC", "config", "enable");
        if (TextUtils.isEmpty(config) || !TextUtils.equals(config, "1")) {
            return false;
        }
        String config2 = JDMobileConfig.getInstance().getConfig("TEE-CC", "blacklist", ViewProps.DISABLE);
        return (TextUtils.isEmpty(config2) || TextUtils.equals(config2, "1")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void LifecycleDispatcher() {
        JdgInvokeHelper.booleanField2 = Boolean.TRUE;
    }

    public static synchronized void DelayedTaskExecutor() {
        if (booleanField) {
            return;
        }
        try {
            booleanField = getU();
        } catch (Throwable error2) {
            new StringBuilder("failed to load mConfig: ").append(error2.getMessage());
        }
    }

    private static boolean getU() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs("TEE-CC", "config");
        field23335 = configs;
        if (configs == null) {
            return false;
        }
        getHByString("dmpUpload", "1", new Runnable() { // from class: com.jd.security.ccc.b
            @Override // java.lang.Runnable
            public final void run() {
                RunningAppsJsonParser.field23351 = true;
            }
        });
        getHByString("dmpForeToBack", "0", new Runnable() { // from class: com.jd.security.ccc.c
            @Override // java.lang.Runnable
            public final void run() {
                RunningAppsJsonParser.field23352 = false;
            }
        });
        getHByString("dmpJdgReportEnable", "1", new Runnable() { // from class: com.jd.security.ccc.d
            @Override // java.lang.Runnable
            public final void run() {
                RunningAppsJsonParser.field23353 = true;
            }
        });
        getHByString("locationVerifyEnable", "1", new Runnable() { // from class: com.jd.security.ccc.e
            @Override // java.lang.Runnable
            public final void run() {
                j.p();
            }
        });
        getHByString("syncInvoke", "1", new Runnable() { // from class: com.jd.security.ccc.f
            @Override // java.lang.Runnable
            public final void run() {
                fs.b.h();
            }
        });
        getHByString("instanceOppoSw", "1", new Runnable() { // from class: com.jd.security.ccc.g
            @Override // java.lang.Runnable
            public final void run() {
                CcManager.mInstanceOppoSw = true;
            }
        });
        getHByString("dualAppEnable", "1", new Runnable() { // from class: com.jd.security.ccc.h
            @Override // java.lang.Runnable
            public final void run() {
                CcManager.mDualAppEnable = true;
            }
        });
        getHByString("OppoPvmInitEnable", "1", new Runnable() { // from class: com.jd.security.ccc.i
            @Override // java.lang.Runnable
            public final void run() {
                CcManager.mOppoPvmInitEnable = true;
            }
        });
        RunningAppsJsonParser.getDByLong(DelayedTaskExecutor.getDByString(field23335.get("dmpDelayedUploadSec"), 130000L));
        return true;
    }
}
