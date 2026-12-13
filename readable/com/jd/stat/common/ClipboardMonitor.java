package com.jd.stat.common;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 剪贴板监控（原混淆类 {@code com.jd.stat.common.ClipboardMonitor}，71 行）。
 *
 * <ConnectivityUtils>注册 `ClipboardManager.OnPrimaryClipChangedListener`，统计剪贴板变化次数：
 * <ul>
 *   <li>计数存 SharedPreferences `clipCount`（AtomicInteger 内存 + SP 持久化）；</li>
 *   <li>{@link #AndroidIdFallbackReader()}：读取并清零（返回上次计数）；</li>
 *   <li>{@link #registerListener(Context)}：从 SP 恢复计数并注册监听（轻量线程）。</li>
 * </ul>
 *
 * <ConnectivityUtils>用途：风控「剪贴板行为」特征（是否频繁复制/粘贴）。
 */
public class ClipboardMonitor {

    /** 剪贴板变化计数（原 field24495）。 */
    private static AtomicInteger clipCount = new AtomicInteger();

    /** 注册监听的 Runnable（原内部类 a）。 */
    static class RegisterRunnable implements Runnable {
        private final Context context;

        RegisterRunnable(Context context) {
            this.context = context;
        }

        @Override
        public void run() {
            try {
                ClipboardManager manager =
                        (ClipboardManager) this.context.getSystemService("clipboard");
                if (manager == null) {
                    return;
                }
                manager.addPrimaryClipChangedListener(
                        new ClipboardManager.OnPrimaryClipChangedListener() {
                            @Override
                            public void onPrimaryClipChanged() {
                                try {
                                    ClipData clip = manager.getPrimaryClip();
                                    if (clip == null || clip.getItemCount() <= 0
                                            || clip.getItemAt(0).getText() == null) {
                                        return;
                                    }
                                    com.jd.stat.common.utils.JdStatPrefs.b(
                                            "clipCount", ClipboardMonitor.clipCount.incrementAndGet());
                                } catch (Throwable error2) {
                                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.ClipMonitor", error2);
                                }
                            }
                        });
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.ClipMonitor", error2);
            }
        }
    }

    /** 读取并清零计数（原方法 AndroidIdFallbackReader()）。 */
    public static String AndroidIdFallbackReader() {
        int count = clipCount.getAndSet(0);
        com.jd.stat.common.utils.JdStatPrefs.b("clipCount", 0);
        return String.valueOf(count);
    }

    /** 恢复计数并注册监听（原方法 registerListener(Context)）。 */
    public static void registerListener(Context context) {
        clipCount = new AtomicInteger(com.jd.stat.common.utils.JdStatPrefs.a("clipCount", 0));
        com.jd.stat.common.utils.JdStatUtils.post(new RegisterRunnable(context));
    }
}
