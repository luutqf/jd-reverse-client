package com.jd.stat.common;

import android.os.Environment;
import android.os.FileObserver;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 截屏文件监听（原混淆类 {@code com.jd.stat.common.ScreenshotFileObserver}，108 行）。
 *
 * <ConnectivityUtils>在外部存储的 `Pictures/Screenshots` 与 `DCIM/Screenshots` 目录注册 {@link FileObserver}：
 * <ul>
 *   <li>监听事件：`CREATE`（0x100）→ 判定为截屏文件创建；</li>
 *   <li>触发：`e.b(ctx).q()`（通知 ScreenShotListenManager 上报 ScreenRecord 事件）；</li>
 *   <li>开关：`!BatteryVoltageReader.Q().D0()` 时（截屏监听关闭）不监听；</li>
 *   <li>单例：{@link #CheatAppDetector()}；{@link #startListener()} 启动监听（幂等）。</li>
 * </ul>
 *
 * <ConnectivityUtils>可读化说明：原字段 field24602/field24603/field24604、内部类 a、方法 a~e 已语义化。
 */
public class ScreenshotFileObserver {

    /** 单例（原 field24602）。 */
    private static volatile ScreenshotFileObserver instance;

    /** 是否已启动监听（原 field24603）。 */
    private boolean watching = false;

    /** 文件监听器列表（原 field24604）。 */
    private final List<FileObserver> observers = new ArrayList<>();

    /** 截屏目录监听器（原内部类 a）。 */
    class ScreenshotObserver extends FileObserver {
        ScreenshotObserver(String path, int mask) {
            super(path, mask);
        }

        @Override
        public void onEvent(int event, String path) {
            try {
                if (isMonitoringDisabled() || event != 256 || path == null) {
                    return;
                }
                notifyScreenshot();
                com.jd.stat.common.ScreenShotListenManager.b("FileCreate");
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SSFO", error2);
            }
        }
    }

    public ScreenshotFileObserver() {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                String pictures = Environment
                        .getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES)
                        .getAbsolutePath();
                String dcim = Environment
                        .getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM)
                        .getAbsolutePath();
                String screenshots = File.separator + "Screenshots" + File.separator;
                addObserver(pictures + screenshots);
                addObserver(dcim + screenshots);
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SSFO", error2);
        }
    }

    /** 监听开关是否关闭（原私有方法 AndroidIdFallbackReader()）。 */
    private static boolean isMonitoringDisabled() {
        return !com.jd.stat.security.JdStatConfigFacade.getInstance().D0();
    }

    /** 单例（原方法 CheatAppDetector()）。 */
    public static synchronized ScreenshotFileObserver CheatAppDetector() {
        if (instance == null) {
            instance = new ScreenshotFileObserver();
        }
        return instance;
    }

    /** 通知截图事件（原私有方法 AppInfoUtils()）。 */
    private void notifyScreenshot() {
        com.jd.stat.common.ActivityLifecycleCallbacksDelegate.b(com.jd.stat.security.JdStatGlobalContext.field24887).q();
    }

    /** 启动监听（原方法 startListener()）。 */
    public synchronized void startListener() {
        try {
            if (this.watching || isMonitoringDisabled()) {
                return;
            }
            for (Iterator<FileObserver> it = this.observers.iterator(); it.hasNext(); ) {
                try {
                    it.next().startWatching();
                } catch (Throwable error2) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SSFO", error2);
                }
            }
            this.watching = true;
        } catch (Throwable error3) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SSFO", error3);
        }
    }

    /** 添加监听目录（原方法 a(String)）。 */
    public void addObserver(String path) {
        this.observers.add(new ScreenshotObserver(path, 256));
    }
}
