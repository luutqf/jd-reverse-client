package com.jingdong.common.utils;

import android.content.Context;
import com.jingdong.common.web.WebLoginHelper;
import com.jingdong.common.web.managers.WebPerfManager;
import com.jingdong.common.web.managers.WebPerformance;
import com.jingdong.common.web.util.ConfigUtil;
import com.jingdong.corelib.utils.Log;
import com.jingdong.sdk.threadpool.ThreadManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import tv.danmaku.ijk.media.ext.report.ReportConstant;

/**
 * 逆向注释：`com/jingdong/common/utils/X5InitUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`mInitTime`、`webCoreLoadListeners`。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isCookieStartupGray</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isInitFinished</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>notifyWebCoreLoaded</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>preloadX5</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>registerWebCoreLoadListener</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>reportCoreInitPerformance</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>registerWebCoreLoadListener</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class X5InitUtil {
    static final String TAG = "X5InitUtil";
    private static volatile Boolean isCookieStartupGray;
    public static long mInitTime;
    public static List<WebCoreLoadListener> webCoreLoadListeners = new ArrayList();
    private static volatile boolean isInitFinished = false;
    private static final AtomicBoolean hasRun = new AtomicBoolean(false);

    @Deprecated
    public interface WebCoreLoadListener {
        void onCoreLoaded(boolean flag);
    }

    public static boolean isCookieStartupGray() {
        if (isCookieStartupGray == null) {
            isCookieStartupGray = Boolean.valueOf("1".equals(ConfigUtil.getSpaceConfig(ConfigUtil.STARTUP_SPACE_NAME, ReportConstant.CommonInfo.HYBRID, "clearCookieStartup", "")));
        }
        return isCookieStartupGray.booleanValue();
    }

    public static boolean isInitFinished() {
        return isInitFinished;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyWebCoreLoaded(boolean flag) {
        synchronized (X5InitUtil.class) {
            for (int index = 0; index < webCoreLoadListeners.size(); index++) {
                try {
                    webCoreLoadListeners.get(index).onCoreLoaded(flag);
                } catch (Throwable error2) {
                    throw error2;
                }
            }
            webCoreLoadListeners.clear();
        }
    }

    public static void preloadX5(Context context) {
        if (hasRun.compareAndSet(false, true)) {
            isInitFinished = true;
            ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.X5InitUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    WebLoginHelper.preCreateWebView();
                    X5InitUtil.notifyWebCoreLoaded(false);
                    X5InitUtil.reportCoreInitPerformance();
                }
            }, "JDWebview-afterCoreInit");
        }
    }

    @Deprecated
    public static void registerWebCoreLoadListener(WebCoreLoadListener webCoreLoadListener) {
        registerWebCoreLoadListener(false, webCoreLoadListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void reportCoreInitPerformance() {
        try {
            if (ConfigUtil.getBoolean("wvNoReportCoreInit", false)) {
                return;
            }
            WebPerformance webPerformance = new WebPerformance(System.currentTimeMillis());
            webPerformance.appendData("pageType", "CoreInit");
            webPerformance.appendExtra("hasDongCore", zc0.m.field74708 ? "1" : "0");
            WebPerfManager.getInstance().reportRecord(webPerformance, false);
        } catch (Throwable error2) {
            if (Log.E) {
                Log.e(TAG, error2.getMessage(), error2);
            }
        }
    }

    @Deprecated
    public static void registerWebCoreLoadListener(boolean flag, WebCoreLoadListener webCoreLoadListener) {
        if (webCoreLoadListener != null) {
            if (flag && isInitFinished) {
                webCoreLoadListener.onCoreLoaded(false);
            } else {
                synchronized (X5InitUtil.class) {
                    webCoreLoadListeners.add(webCoreLoadListener);
                }
            }
        }
    }
}
