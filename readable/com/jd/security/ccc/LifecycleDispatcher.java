package com.jd.security.ccc;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * 逆向注释：`com/jd/security/ccc/p.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>d</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>e</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>i</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>ConfigFlagChecker</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>BackForegroundListenerDelegate</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>l</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class LifecycleDispatcher {

    /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
    static AppForegroundState field23337;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService executorServiceField = new ThreadPoolExecutor(1, 1, 0, TimeUnit.SECONDS, new LinkedBlockingQueue(100));

    private static void getDByRunnable(Runnable runnable) {
        try {
            executorServiceField.execute(runnable);
        } catch (Exception error11) {
            new StringBuilder("lifecycle dispatch rejected: ").append(error11.getMessage());
        }
    }

    public static boolean getE() {
        AppForegroundState xVar = field23337;
        if (xVar != null) {
            return !xVar.isAppForeground();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void floatValue() {
        if (CcManager.isInitSuccessInternal()) {
            RunningAppsJsonParser.getEByInt(1);
            RunningAppsJsonParser.getCByFinal(5);
            CcInterfaceHandler zVar = CcManager.mCc;
            if (zVar != null) {
                zVar.onBackToForeground();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void handleForegroundAppCheck() {
        if (CcManager.isInitSuccessInternal() && RunningAppsJsonParser.field23352) {
            RunningAppsJsonParser.getEByInt(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void handleBackgroundAppCheck() {
        if (CcManager.isInitSuccessInternal()) {
            RunningAppsJsonParser.getEByInt(0);
            RunningAppsJsonParser.getCByFinal(6);
        }
    }

    public static void getI() {
        getDByRunnable(new Runnable() { // from class: com.jd.security.ccc.n
            @Override // java.lang.Runnable
            public final void run() {
                p.f();
            }
        });
    }

    public static void ConfigFlagChecker() {
        getDByRunnable(new Runnable() { // from class: com.jd.security.ccc.m
            @Override // java.lang.Runnable
            public final void run() {
                p.g();
            }
        });
    }

    public static void BackForegroundListenerDelegate() {
        getDByRunnable(new Runnable() { // from class: com.jd.security.ccc.o
            @Override // java.lang.Runnable
            public final void run() {
                p.h();
            }
        });
    }

    public static void getLByAppForegroundState(AppForegroundState xVar) {
        if (field23337 == null) {
            field23337 = xVar;
        }
    }
}
