package com.jd.security.jdguard.sdk;

import android.content.Context;
import java.util.HashMap;

/**
 * JDG 配置（原混淆类 {@code gs.b}，251 行，含 Builder 模式）。
 *
 * <p>由 {@link Builder} 构建，字段：
 * <table border="1">
 *   <tr><th>字段</th><th>默认</th><th>含义</th></tr>
 *   <tr><td>context</td><td>—</td><td>Application Context</td></tr>
 *   <tr><td>appKey</td><td>—</td><td>appKey（n）</td></tr>
 *   <tr><td>channel</td><td>—</td><td>渠道（x）</td></tr>
 *   <tr><td>secret</td><td>—</td><td>secret（z）</td></tr>
 *   <tr><td>debug</td><td>true</td><td>是否 debug（t）</td></tr>
 *   <tr><td>enable</td><td>false</td><td>SDK 开关（u）</td></tr>
 *   <tr><td>loopInterval</td><td>20</td><td>循环间隔（v）</td></tr>
 *   <tr><td>disabled</td><td>false</td><td>是否禁用（s）</td></tr>
 *   <tr><td>compress</td><td>false</td><td>是否压缩（w）</td></tr>
 *   <tr><td>dfpHelper</td><td>—</td><td>设备指纹接口（q）</td></tr>
 *   <tr><td>channel2</td><td>—</td><td>渠道2（A）</td></tr>
 *   <tr><td>privacyHelper</td><td>—</td><td>隐私接口（y）</td></tr>
 *   <tr><td>lifecycle</td><td>—</td><td>生命周期（o）</td></tr>
 * </table>
 *
 * <p>接口：
 * <ul>
 *   <li>{@link OnLifecycle}：onStart/onEnd；</li>
 *   <li>{@link DeviceFingerprintHelper}：getDfpEid/getUUID/loginPin/onSendStreamData；</li>
 *   <li>{@link PrivacyBridge}：isPrivacyAgreed；</li>
 *   <li>{@link XTimeBridge}：isXTime。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field55974…field55986、内部类 C1089b、方法 a~m 已语义化。
 */
public class JdGuardConfig {

    /** 上下文（原 field55974）。 */
    private Context context;

    /** appKey（原 field55975）。 */
    private String appKey;

    /** 渠道（原 field55976）。 */
    private String channel;

    /** secret（原 field55977）。 */
    private String secret;

    /** 是否 debug（原 field55978）。 */
    private boolean debug;

    /** 是否启用（原 field55979）。 */
    private boolean enabled;

    /** 循环间隔（原 field55980）。 */
    private int loopInterval;

    /** 是否禁用（原 field55981）。 */
    private boolean disabled;

    /** 设备指纹接口（原 field55982）。 */
    private DeviceFingerprintHelper deviceFingerprint;

    /** 是否压缩（原 field55983）。 */
    private boolean compress;

    /** xTime 接口（原 field55984）。 */
    private XTimeBridge xTime;

    /** 隐私接口（原 field55985）。 */
    private PrivacyBridge privacy;

    /** 生命周期（原 field55986）。 */
    private OnLifecycle lifecycle;

    /** 构建器（原内部类 C1089b）。 */
    public static class Builder {
        private Context context;
        private String appKey;
        private String channel;
        private String secret;
        private int loopInterval = 20;
        private boolean debug = true;
        private boolean enabled = false;
        private boolean disabled = false;
        private boolean compress = false;
        private DeviceFingerprintHelper deviceFingerprint;
        private XTimeBridge xTime;
        private PrivacyBridge privacy;
        private OnLifecycle lifecycle;

        /** 设置 xTime（原 A）。 */
        public Builder getXTIME(XTimeBridge value) {
            this.xTime = value;
            return this;
        }

        /** 设置 appKey（原 n）。 */
        public Builder getAPPKEY(String value) {
            this.appKey = value;
            return this;
        }

        /** 设置生命周期（原 o）。 */
        public Builder getBuilderByOnLifecycle(OnLifecycle value) {
            this.lifecycle = value;
            return this;
        }

        /** 构建（原 p）。 */
        public JdGuardConfig getJdGuardConfig() {
            return new JdGuardConfig(this);
        }

        /** 设置设备指纹（原 q）。 */
        public Builder getDevice(DeviceFingerprintHelper value) {
            this.deviceFingerprint = value;
            return this;
        }

        /** 设置 Context（原 r）。 */
        public Builder getCONTEXT(Context value) {
            this.context = value;
            return this;
        }

        /** 设置禁用（原 s）。 */
        public Builder getBuilderByBoolean(boolean value) {
            this.disabled = value;
            return this;
        }

        /** 设置 debug（原 t）。 */
        public Builder getDEBUG(boolean value) {
            this.debug = value;
            return this;
        }

        /** 设置启用（原 u）。 */
        public Builder getBuilderByBoolean2(boolean value) {
            this.enabled = value;
            return this;
        }

        /** 设置循环间隔（原 v）。 */
        public Builder getInterval(int value) {
            this.loopInterval = value;
            return this;
        }

        /** 设置压缩（原 w）。 */
        public Builder getBuilderByBoolean3(boolean value) {
            this.compress = value;
            return this;
        }

        /** 设置渠道（原 x）。 */
        public Builder getBuilderByString(String value) {
            this.channel = value;
            return this;
        }

        /** 设置隐私接口（原 y）。 */
        public Builder getBuilderByPrivacyBridge(PrivacyBridge value) {
            this.privacy = value;
            return this;
        }

        /** 设置 secret（原 z）。 */
        public Builder getSECRET(String value) {
            this.secret = value;
            return this;
        }
    }

    /** 生命周期接口（原接口 c）。 */
    public interface OnLifecycle {
        void onEnd();

        void onStart();
    }

    /** 设备指纹接口（原接口 d）。 */
    public interface DeviceFingerprintHelper extends qs.d, qs.f {
        String getDfpEid();

        String getUUID();

        String loginPin();

        void onSendStreamData(HashMap<String, String> map, String url, String type, int code);
    }

    /** 隐私接口（原接口 e）。 */
    public interface PrivacyBridge {
        boolean isPrivacyAgreed();
    }

    /** xTime 接口（原接口 f）。 */
    public interface XTimeBridge {
        boolean isXTime();
    }

    private JdGuardConfig(Builder builder) {
        this.context = builder.context;
        this.appKey = builder.appKey;
        this.channel = builder.channel;
        this.secret = builder.secret;
        this.debug = builder.debug;
        this.enabled = builder.enabled;
        this.loopInterval = builder.loopInterval;
        this.disabled = builder.disabled;
        this.deviceFingerprint = builder.deviceFingerprint;
        this.compress = builder.compress;
        this.xTime = builder.xTime;
        this.privacy = builder.privacy;
        this.lifecycle = builder.lifecycle;
    }

    /** 是否 debug（原方法 a）。 */
    public boolean isDEBUG() {
        return this.debug;
    }

    /** 是否启用（原方法 b）。 */
    public boolean is() {
        return this.enabled;
    }

    /** 循环间隔（原方法 c）。 */
    public int getInterval2() {
        return this.loopInterval;
    }

    /** appKey（原方法 d）。 */
    public String getAPPKEY2() {
        return this.appKey;
    }

    /** 设备指纹接口（原方法 e）。 */
    public DeviceFingerprintHelper getDevice2() {
        return this.deviceFingerprint;
    }

    /** Context（原方法 f）。 */
    public Context getCONTEXT2() {
        return this.context;
    }

    /** 渠道（原方法 g）。 */
    public String getValue() {
        return this.channel;
    }

    /** 隐私接口（原方法 h）。 */
    public PrivacyBridge getPrivacyBridge() {
        return this.privacy;
    }

    /** secret（原方法 i）。 */
    public String getSECRET2() {
        return this.secret;
    }

    /** 生命周期（原方法 j）。 */
    public OnLifecycle getOnLifecycle() {
        return this.lifecycle;
    }

    /** xTime 接口（原方法 k）。 */
    public XTimeBridge getXTIME2() {
        return this.xTime;
    }

    /** 是否禁用（原方法 l）。 */
    public boolean is2() {
        return this.disabled;
    }

    /** 是否压缩（原方法 m）。 */
    public boolean is3() {
        return this.compress;
    }
}
