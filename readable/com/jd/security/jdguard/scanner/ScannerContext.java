package com.jd.security.jdguard.scanner;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/**
 * 扫描上下文（原混淆类 {@code ys.b}，105 行，含 Builder）。
 *
 * <p>承载扫描任务运行所需的全部依赖：
 * <table border="1">
 *   <tr><th>字段</th><th>类型</th><th>含义</th></tr>
 *   <tr><td>params</td><td>qs.i</td><td>场景配置（开关/间隔/时间戳）</td></tr>
 *   <tr><td>context</td><td>Context</td><td>Android 上下文</td></tr>
 *   <tr><td>deviceInfo</td><td>qs.a</td><td>设备信息接口（101 入参）</td></tr>
 *   <tr><td>uuidProvider</td><td>qs.g</td><td>UUID 提供者</td></tr>
 *   <tr><td>executor</td><td>ScheduledExecutorService</td><td>调度线程池</td></tr>
 *   <tr><td>scanType</td><td>ts.b.d</td><td>扫描类型（STATIC/ENV）</td></tr>
 *   <tr><td>tag</td><td>String</td><td>任务标签</td></tr>
 * </table>
 *
 * <p>Builder：getCONTEXT(ctx)/getBuilderByString(tag)/getUUID(uuid)/getConfig(params)/getDeviceInfo(deviceInfo)/getThread(executor)/getBuilderByD(type)/getScannerContext()。
 */
public class ScannerContext {

    /** 场景配置（原 field74207）。 */
    public qs.i params;

    /** Android 上下文（原 field74208）。 */
    public Context context;

    /** 设备信息（原 field74209）。 */
    public qs.a deviceInfo;

    /** UUID 提供者（原 field74210）。 */
    public qs.g uuidProvider;

    /** 调度线程池（原 field74211）。 */
    public ScheduledExecutorService executor;

    /** 扫描类型（原 field74212）。 */
    public ts.b.d scanType;

    /** 标签（原 field74213）。 */
    public String tag;

    /** 构建器（原内部类 C1473b）。 */
    public static class Builder {
        private Context context;
        private qs.i params;
        private qs.a deviceInfo;
        private qs.g uuidProvider;
        private ScheduledExecutorService executor;
        private ts.b.d scanType;
        private String tag;

        /** 构建（原 h）。 */
        public ScannerContext getScannerContext() {
            return new ScannerContext(this);
        }

        /** 设置 Context（原 i）。 */
        public Builder getCONTEXT(Context value) {
            this.context = value;
            return this;
        }

        /** 设置标签（原 j）。 */
        public Builder getBuilderByString(String value) {
            this.tag = value;
            return this;
        }

        /** 设置 UUID（原 k）。 */
        public Builder getUUID(qs.g value) {
            this.uuidProvider = value;
            return this;
        }

        /** 设置配置（原 l）。 */
        public Builder getConfig(qs.i value) {
            this.params = value;
            return this;
        }

        /** 设置设备信息（原 m）。 */
        public Builder getDeviceInfo(qs.a value) {
            this.deviceInfo = value;
            return this;
        }

        /** 设置线程池（原 n）。 */
        public Builder getThread(ScheduledExecutorService value) {
            this.executor = value;
            return this;
        }

        /** 设置类型（原 o）。 */
        public Builder getBuilderByD(ts.b.d value) {
            this.scanType = value;
            return this;
        }
    }

    private ScannerContext(Builder builder) {
        this.context = builder.context;
        this.params = builder.params;
        this.deviceInfo = builder.deviceInfo;
        this.executor = builder.executor;
        this.scanType = builder.scanType;
        this.tag = builder.tag;
        this.uuidProvider = builder.uuidProvider;
    }
}
