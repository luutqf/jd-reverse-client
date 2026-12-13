package com.jd.security.jdguard.provider;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;

/**
 * JDG 适配器/初始化基类（原混淆类 {@code ps.c}）。
 *
 * <p>职责：
 * <ul>
 *   <li>从 {@link gs.JdGuardSettings} 解析 appKey / picName / secName
 *       （或从 assets 的 `jdjdg-appkey.txt` / `*.jdg.xbt` 读取场景 appkey）；</li>
 *   <li>提供 looper（"jdg-looper"）与 5 线程调度器；</li>
 *   <li>执行一次性初始化流程：`init2()` 初始化 → `init3(timeout)` 等待就绪 → `init()` 完成回调；</li>
 *   <li>初始化计数 `jdg-init-count-3.6.6` 超过 3 次返回错误码 **-3110**。</li>
 * </ul>
 *
 * <p>子类：{@code os.c}（JdGuardSigner）即继承本类。
 *
 * <p>可读化说明：原字段 field66338…field66349、方法 b/c/d/e…o/q 已语义化。
 */
public abstract class JdgAdapter {

    /** App Context（原 field66338）。 */
    protected Context context;

    /** appKey（原 field66339）。 */
    protected String appKey;

    /** picName（原 field66340）。 */
    protected String picName;

    /** secName（原 field66341）。 */
    protected String secName;

    /** JDG 初始化配置（原 field66344）。 */
    private gs.JdGuardSettings settings;

    /** 调度器（原 field66345）。 */
    private volatile ScheduledExecutorService scheduler;

    /** looper（原 field66347）。 */
    private volatile bt.c looper;

    /** 是否初始化完成（原 field66342）。 */
    protected AtomicBoolean initialized = new AtomicBoolean(false);

    /** 错误码，默认 -3111（原 field66343）。 */
    protected String errorCode = "-3111";

    /** scheduler 锁（原 field66346）。 */
    private final Object schedulerLock = new Object();

    /** looper 锁（原 field66348）。 */
    private final Object looperLock = new Object();

    /** 上次初始化时间（原 field66349）。 */
    protected long lastInitMs = 0;

    public JdgAdapter(gs.JdGuardSettings settings) {
        if (settings == null) {
            bt.b.f(new RuntimeException("can not init adapter"));
            return;
        }
        this.settings = settings;
        Context ctx = settings.context();
        this.context = ctx;
        try {
            String sceneId = gs.JdGuardSdk.sceneIdOf(ctx);
            if (TextUtils.isEmpty(sceneId)) {
                this.appKey = settings.appKey();
                this.picName = settings.picName();
                this.secName = settings.secName();
            } else {
                this.appKey = sceneId;
                this.picName = this.appKey + ".jdg.jpg";
                this.secName = this.appKey + ".jdg.xbt";
            }
        } catch (Throwable unused) {
            // ignore
        }
    }

    /** assets 中 secName 的后缀判断（原方法 p(String)）。 */
    private static boolean isJdgXbt(String name) {
        return name.endsWith(".jdg.xbt");
    }

    /**
     * 读取场景 appkey（原静态方法 q(Context)）：
     * 优先 assets/jdjdg-appkey.txt；否则找 `*.jdg.xbt` 文件名并去掉后缀。
     */
    public static String readSceneAppKey(Context context) {
        ByteArrayOutputStream out;
        String found;
        try {
            AssetManager assets = context.getAssets();
            if (assets != null) {
                try {
                    InputStream in = assets.open("jdjdg-appkey.txt");
                    out = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int b = in.read();
                            if (b == -1) {
                                String value = out.toString();
                                out.close();
                                return value;
                            }
                            out.write(b);
                        } catch (Throwable unused) {
                            if (out != null) {
                                out.close();
                            }
                            String[] names = assets.list("");
                            if (Build.VERSION.SDK_INT >= 24) {
                                found = (String) Arrays.stream(names)
                                        .filter(new Predicate<String>() {
                                            @Override
                                            public boolean test(String name) {
                                                return isJdgXbt(name);
                                            }
                                        })
                                        .findFirst().orElse("");
                            } else {
                                for (String name : names) {
                                    if (name.endsWith(".jdg.xbt")) {
                                        found = name;
                                        break;
                                    }
                                }
                                found = "";
                            }
                            return found.replace(".jdg.xbt", "");
                        }
                    }
                } catch (Throwable unused2) {
                    out = null;
                }
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    /** 初始化完成回调（原方法 init()）。 */
    protected abstract void init();

    /** 初始化准备工作（原方法 init2()）。 */
    protected abstract void init2();

    /** 执行初始化并等待超时（原方法 init3(long)）。 */
    protected abstract boolean init3(long timeoutMs);

    /** 当前错误码（原方法 getCurrent()）。 */
    public String getCurrent() {
        return this.errorCode;
    }

    /** appKey（原方法 getAPPKEY()）。 */
    public String getAPPKEY() {
        return this.appKey;
    }

    /** 初始化配置（原方法 initConfig()）。 */
    public gs.JdGuardSettings initConfig() {
        return this.settings;
    }

    /** Context（原方法 getCONTEXT()）。 */
    public Context getCONTEXT() {
        return this.context;
    }

    /** 获取 looper（原方法 getLOOPER()）。 */
    public bt.c getLOOPER() {
        if (this.looper == null) {
            synchronized (this.looperLock) {
                try {
                    if (this.looper == null) {
                        this.looper = new bt.c("jdg-looper");
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return this.looper;
    }

    /** picName（原方法 getPICNAME()）。 */
    public String getPICNAME() {
        return this.picName;
    }

    /** secName（原方法 getSECNAME()）。 */
    public String getSECNAME() {
        return this.secName;
    }

    /** 调度器（原方法 getScheduledExecutorService()，5 线程 + 10s keepalive）。 */
    public ScheduledExecutorService getScheduledExecutorService() {
        if (this.scheduler == null) {
            synchronized (this.schedulerLock) {
                if (this.scheduler == null) {
                    this.scheduler = new ScheduledThreadPoolExecutor(5, new bt.d());
                    ((ScheduledThreadPoolExecutor) this.scheduler)
                            .setKeepAliveTime(10L, TimeUnit.SECONDS);
                    try {
                        if (Build.VERSION.SDK_INT >= 26) {
                            ((ScheduledThreadPoolExecutor) this.scheduler).allowCoreThreadTimeOut(true);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return this.scheduler;
    }

    /**
     * 执行初始化（原方法 init4(long)）：
     * 计数 > 3 → 错误码 -3110；否则 init2() → init3(timeout) → init()。
     */
    public void init4(long timeoutMs) {
        if (this.initialized.get()) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.initialized.get()) {
                    g counter = new initConfig();
                    long count = counter.b("jdg-init-count-3.6.6", 0L) + 1;
                    counter.e("jdg-init-count-3.6.6", count);
                    if (count > 3) {
                        this.errorCode = "-3110";
                        return;
                    }
                    init2();
                    if (this.initialized.compareAndSet(false, init3(timeoutMs)) && this.initialized.get()) {
                        init();
                        counter.e("jdg-init-count-3.6.6", 0L);
                    }
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    /** 是否已初始化（原方法 isInit()）。 */
    public boolean isInit() {
        return this.initialized.get();
    }

    /** 确保已初始化（原方法 init5()）。 */
    public boolean init5() {
        if (!this.initialized.get()) {
            init4(this.lastInitMs);
        }
        return this.initialized.get();
    }
}
