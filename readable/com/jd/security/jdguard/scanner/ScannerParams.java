package com.jd.security.jdguard.scanner;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import qs.g;
import qs.i;

/**
 * 设备扫描器参数（原混淆类 {@code ys.b}，含 Builder {@code ys.b$b}）。
 *
 * <p>由 {@code ts.b.g(InfoType)} 构建并传给 {@link DeviceScanner#w(ys.b)}：
 * <pre>
 * new ys.b.C1473b()
 *   .i(context)            // App Context
 *   .n(scheduler)          // 调度器
 *   .m(jobExecutor)        // qs.a 设备信息提供者
 *   .o(infoType)           // STATIC("sta") / ENV("dyn")
 *   .j(sceneId)            // 场景 ID
 *   .k(uuidProvider)       // qs.g UUID 提供者
 *   .l(config)             // qs.i 扫描配置（us.e）
 *   .h();                  // build
 * </pre>
 *
 * <p>可读化说明：原字段 field74207…field74213、Builder 字段 field74214…field74220 全部语义化。

 * <p><b>版本说明</b>：本文件为第 43 号早期语义化版本（原类 ys.b），
 * 最新/完整版见 {@code readable/ys/ScannerContext.java}（#251）。
 */
public class ScannerParams {

    /** 扫描配置（原 field74207，qs.i，us.e）。 */
    public qs.i config;

    /** App Context（原 field74208）。 */
    public Context context;

    /** 设备信息提供者（原 field74209，qs.a，us.b）。 */
    public qs.a deviceInfo;

    /** 持久化存储（原 field74210，qs.g）。 */
    public g store;

    /** 调度器（原 field74211）。 */
    public ScheduledExecutorService scheduler;

    /** 信息类型（原 field74212，ts.b.d：STATIC/ENV）。 */
    public ts.b.d infoType;

    /** 场景 ID（原 field74213）。 */
    public String sceneId;

    /** 参数构建器（原内部类 ys.b$b）。 */
    public static class Builder {
        private Context context = null;            // 原 field74214
        private qs.i config = null;                // 原 field74215
        private qs.a deviceInfo = null;            // 原 field74216
        private g store = null;                    // 原 field74217
        private ScheduledExecutorService scheduler;// 原 field74218
        private ts.b.d infoType;                   // 原 field74219
        private String sceneId;                    // 原 field74220

        /** 构建（原方法 h）。 */
        public ScannerParams getScannerParams() {
            return new ScannerParams(this);
        }

        /** 设置 Context（原方法 i）。 */
        public Builder getCONTEXT(Context context) {
            this.context = context;
            return this;
        }

        /** 设置场景 ID（原方法 j）。 */
        public Builder getID(String sceneId) {
            this.sceneId = sceneId;
            return this;
        }

        /** 设置持久化存储（原方法 k）。 */
        public Builder put(g store) {
            this.store = store;
            return this;
        }

        /** 设置扫描配置（原方法 l）。 */
        public Builder getConfig(qs.i config) {
            this.config = config;
            return this;
        }

        /** 设置设备信息提供者（原方法 m）。 */
        public Builder getDeviceInfo(qs.a deviceInfo) {
            this.deviceInfo = deviceInfo;
            return this;
        }

        /** 设置调度器（原方法 n）。 */
        public Builder getBuilderByScheduledExecutorService(ScheduledExecutorService scheduler) {
            this.scheduler = scheduler;
            return this;
        }

        /** 设置信息类型（原方法 o）。 */
        public Builder getInfo(ts.b.d infoType) {
            this.infoType = infoType;
            return this;
        }
    }

    private ScannerParams(Builder builder) {
        this.context = builder.context;
        this.config = builder.config;
        this.deviceInfo = builder.deviceInfo;
        this.scheduler = builder.scheduler;
        this.infoType = builder.infoType;
        this.sceneId = builder.sceneId;
        this.store = builder.store;
    }
}
