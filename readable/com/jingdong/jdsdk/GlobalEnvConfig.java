package com.jingdong.jdsdk;

import android.app.Application;

/**
 * 逆向注释：`com/jingdong/jdsdk/GlobalEnvConfig.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>create</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>platformEnv</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setAuraBundleAbi</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setBuildConfig</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setDefaultTestEnv</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setGoogleChannel</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setHarmonyHybridPkg</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setIsArm64Only</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setPkgFlavor</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setPkgType</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setPrivacyOffline</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setUseReleaseHost</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class GlobalEnvConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Application field40287;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean field40288;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean field40289;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean field40290;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean field40291;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int field40292;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int field40293;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String field40294;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean field40295;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean field40296;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean field40297;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    IPlatformEnv field40298;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Application field40299;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean field40300;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean field40301 = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean field40302 = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean field40303 = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int field40304 = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int field40305 = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean field40306 = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean field40307 = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean field40308 = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        IPlatformEnv field40309;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        String field40310;

        Builder(Application application) {
            this.field40299 = application;
        }

        public static Builder create(Application application) {
            return new Builder(application);
        }

        public GlobalEnvConfig build() {
            return new GlobalEnvConfig(this);
        }

        public Builder platformEnv(IPlatformEnv iPlatformEnv) {
            this.field40309 = iPlatformEnv;
            return this;
        }

        public Builder setAuraBundleAbi(String text) {
            this.field40310 = text;
            return this;
        }

        public Builder setBuildConfig(boolean flag) {
            this.field40300 = flag;
            return this;
        }

        public Builder setDefaultTestEnv(boolean flag) {
            this.field40308 = flag;
            return this;
        }

        public Builder setGoogleChannel(boolean flag) {
            this.field40301 = flag;
            return this;
        }

        public Builder setHarmonyHybridPkg(boolean flag) {
            this.field40302 = flag;
            return this;
        }

        public Builder setIsArm64Only(boolean flag) {
            this.field40303 = flag;
            return this;
        }

        public Builder setPkgFlavor(int index) {
            this.field40305 = index;
            return this;
        }

        public Builder setPkgType(int index) {
            this.field40304 = index;
            return this;
        }

        public Builder setPrivacyOffline(boolean flag) {
            this.field40307 = flag;
            return this;
        }

        public Builder setUseReleaseHost(boolean flag) {
            this.field40306 = flag;
            return this;
        }
    }

    public GlobalEnvConfig(Builder builder) {
        this.field40289 = false;
        this.field40290 = false;
        this.field40291 = false;
        this.field40292 = 0;
        this.field40293 = 0;
        this.field40295 = false;
        this.field40296 = false;
        this.field40297 = false;
        if (builder != null) {
            this.field40287 = builder.field40299;
            this.field40288 = builder.field40300;
            this.field40289 = builder.field40301;
            this.field40290 = builder.field40302;
            this.field40291 = builder.field40303;
            this.field40292 = builder.field40304;
            this.field40293 = builder.field40305;
            this.field40295 = builder.field40306;
            this.field40296 = builder.field40307;
            this.field40297 = builder.field40308;
            this.field40298 = builder.field40309;
            this.field40294 = builder.field40310;
        }
    }
}
