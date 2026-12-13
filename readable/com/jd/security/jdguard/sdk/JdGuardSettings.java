package com.jd.security.jdguard.sdk;

import android.content.Context;
import java.util.HashMap;

/**
 * JDG SDK 初始化配置（原混淆类 {@code gs.b} + 内部 Builder {@code gs.b$b}）。
 *
 * <p>由 {@code JDGuardInitializer.initJdGuard()} 通过 Builder 构建：
 * <pre>
 * new gs.b.C1089b()
 *   .r(application)                       // context
 *   .n(JDGuardHelper.getAppKey())         // appKey
 *   .x(JDGuardHelper.getPicName())        // picName（图片/资源名混淆用）
 *   .z(JDGuardHelper.getSecName())        // secName（安全名）
 *   .u(Configuration.isBeta())            // isBeta
 *   .q(configProvider)                    // qs.d + qs.f 配置提供者
 *   .s(!JDGuardHelper.enable())           // disabled
 *   .t(JDGuardHelper.needEventPush())     // needEventPush
 *   .v(JDGuardHelper.getEventPushPercentage()) // eventPushPercentage
 *   .y(privacyAgreedProvider)             // 隐私协议是否同意
 *   .o(lifecycleListener)                 // onStart/onEnd（initJvm 时机）
 *   .w(JDGuardHelper.onlyInitInMainProcess()) // 仅主进程初始化
 *   .A(xTimeProvider)                     // isXTime
 *   .p()                                  // build
 * </pre>
 *
 * <p>可读化说明：原字段 field55974…field55986、builder 字段 field55987…field55999 全部语义化。

 * <p><b>版本说明</b>：本文件为第 31 号早期语义化版本（原类 gs.b），
 * 最新/完整版见 {@code readable/gs/JdGuardConfig.java}（#243）。
 */
public class JdGuardSettings {

    /** App Context（原 field55974）。 */
    private Context context;

    /** appKey（原 field55975，builder .n）。 */
    private String appKey;

    /** picName（原 field55976，builder .x）。 */
    private String picName;

    /** secName（原 field55977，builder .z）。 */
    private String secName;

    /** 是否需要事件上报（原 field55978，builder .t，默认 true）。 */
    private boolean needEventPush;

    /** 是否 Beta 环境（原 field55979，builder .u，默认 false）。 */
    private boolean isBeta;

    /** 事件上报百分比（原 field55980，builder .v，默认 20）。 */
    private int eventPushPercentage;

    /** 是否禁用 JDG（原 field55981，builder .s）。 */
    private boolean disabled;

    /** 配置提供者（原 field55982，builder .q）。 */
    private ConfigProvider configProvider;

    /** 是否仅主进程初始化（原 field55983，builder .w）。 */
    private boolean onlyInitInMainProcess;

    /** isXTime 提供者（原 field55984，builder .A）。 */
    private XTimeProvider xTimeProvider;

    /** 隐私协议提供者（原 field55985，builder .y）。 */
    private PrivacyProvider privacyProvider;

    /** 生命周期监听（原 field55986，builder .o）。 */
    private LifecycleListener lifecycleListener;

    /** 配置构建器（原内部类 gs.b$b）。 */
    public static class Builder {
        private Context context;              // 原 field55987
        private String appKey;                // 原 field55988
        private String picName;               // 原 field55989
        private String secName;               // 原 field55990
        private int eventPushPercentage = 20; // 原 field55991
        private boolean needEventPush = true;// 原 field55992
        private boolean isBeta = false;       // 原 field55993
        private boolean disabled = false;     // 原 field55994
        private boolean onlyInitInMainProcess = false; // 原 field55995
        private ConfigProvider configProvider;// 原 field55996
        private XTimeProvider xTimeProvider;  // 原 field55997
        private PrivacyProvider privacyProvider; // 原 field55998
        private LifecycleListener lifecycleListener; // 原 field55999

        /** 设置 XTime 提供者（原 .A）。 */
        public Builder withXTimeProvider(XTimeProvider provider) {
            this.xTimeProvider = provider;
            return this;
        }

        /** 设置 appKey（原 .n）。 */
        public Builder withAppKey(String appKey) {
            this.appKey = appKey;
            return this;
        }

        /** 设置生命周期监听（原 .o）。 */
        public Builder withLifecycle(LifecycleListener listener) {
            this.lifecycleListener = listener;
            return this;
        }

        /** 构建配置（原 .p）。 */
        public JdGuardSettings build() {
            return new JdGuardSettings(this);
        }

        /** 设置配置提供者（原 .q）。 */
        public Builder withConfigProvider(ConfigProvider provider) {
            this.configProvider = provider;
            return this;
        }

        /** 设置 Context（原 .r）。 */
        public Builder withContext(Context context) {
            this.context = context;
            return this;
        }

        /** 设置是否禁用（原 .s）。 */
        public Builder withDisabled(boolean disabled) {
            this.disabled = disabled;
            return this;
        }

        /** 设置是否需要事件上报（原 .t）。 */
        public Builder withNeedEventPush(boolean needEventPush) {
            this.needEventPush = needEventPush;
            return this;
        }

        /** 设置是否 Beta（原 .u）。 */
        public Builder withBeta(boolean beta) {
            this.isBeta = beta;
            return this;
        }

        /** 设置事件上报百分比（原 .v）。 */
        public Builder withEventPushPercentage(int percentage) {
            this.eventPushPercentage = percentage;
            return this;
        }

        /** 设置仅主进程初始化（原 .w）。 */
        public Builder withOnlyInitInMainProcess(boolean onlyMainProcess) {
            this.onlyInitInMainProcess = onlyMainProcess;
            return this;
        }

        /** 设置 picName（原 .x）。 */
        public Builder withPicName(String picName) {
            this.picName = picName;
            return this;
        }

        /** 设置隐私协议提供者（原 .y）。 */
        public Builder withPrivacyProvider(PrivacyProvider provider) {
            this.privacyProvider = provider;
            return this;
        }

        /** 设置 secName（原 .z）。 */
        public Builder withSecName(String secName) {
            this.secName = secName;
            return this;
        }
    }

    /** 生命周期监听（原接口 gs.b$c）。 */
    public interface LifecycleListener {
        void onEnd();

        void onStart();
    }

    /** 配置提供者（原接口 gs.b$d，继承 qs.d + qs.f）。 */
    public interface ConfigProvider extends qs.d, qs.f {
        /** 设备指纹 eid。 */
        String getDfpEid();

        /** 设备 UUID。 */
        String getUUID();

        /** 当前登录 pin。 */
        String loginPin();

        /** 上报推送数据（map/type/tag/优先级）。 */
        void onSendStreamData(HashMap<String, String> map, String type, String tag, int priority);
    }

    /** 隐私协议提供者（原接口 gs.b$e）。 */
    public interface PrivacyProvider {
        boolean isPrivacyAgreed();
    }

    /** isXTime 提供者（原接口 gs.b$f）。 */
    public interface XTimeProvider {
        boolean isXTime();
    }

    private JdGuardSettings(Builder builder) {
        this.context = builder.context;
        this.appKey = builder.appKey;
        this.picName = builder.picName;
        this.secName = builder.secName;
        this.needEventPush = builder.needEventPush;
        this.isBeta = builder.isBeta;
        this.eventPushPercentage = builder.eventPushPercentage;
        this.disabled = builder.disabled;
        this.configProvider = builder.configProvider;
        this.onlyInitInMainProcess = builder.onlyInitInMainProcess;
        this.xTimeProvider = builder.xTimeProvider;
        this.privacyProvider = builder.privacyProvider;
        this.lifecycleListener = builder.lifecycleListener;
    }

    /** 是否需要事件上报（原方法 a()）。 */
    public boolean needEventPush() {
        return this.needEventPush;
    }

    /** 是否 Beta（原方法 b()）。 */
    public boolean isBeta() {
        return this.isBeta;
    }

    /** 事件上报百分比（原方法 c()）。 */
    public int eventPushPercentage() {
        return this.eventPushPercentage;
    }

    /** appKey（原方法 d()）。 */
    public String appKey() {
        return this.appKey;
    }

    /** 配置提供者（原方法 e()）。 */
    public ConfigProvider configProvider() {
        return this.configProvider;
    }

    /** Context（原方法 f()）。 */
    public Context context() {
        return this.context;
    }

    /** picName（原方法 g()）。 */
    public String picName() {
        return this.picName;
    }

    /** 隐私协议提供者（原方法 h()）。 */
    public PrivacyProvider privacyProvider() {
        return this.privacyProvider;
    }

    /** secName（原方法 i()）。 */
    public String secName() {
        return this.secName;
    }

    /** 生命周期监听（原方法 j()）。 */
    public LifecycleListener lifecycleListener() {
        return this.lifecycleListener;
    }

    /** isXTime 提供者（原方法 k()）。 */
    public XTimeProvider xTimeProvider() {
        return this.xTimeProvider;
    }

    /** 是否禁用（原方法 l()）。 */
    public boolean disabled() {
        return this.disabled;
    }

    /** 是否仅主进程初始化（原方法 m()）。 */
    public boolean onlyInitInMainProcess() {
        return this.onlyInitInMainProcess;
    }
}
