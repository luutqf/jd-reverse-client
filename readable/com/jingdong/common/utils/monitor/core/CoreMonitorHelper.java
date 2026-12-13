package com.jingdong.common.utils.monitor.core;

import android.content.Context;
import com.google.gson.JsonObject;
import com.jingdong.amon.router.annotation.AnnoConst;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/monitor/core/CoreMonitorHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>canReport</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getCoreFloorMonitor</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>handleAPIRequestExceptionReport</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>handleActivityJumpReport</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>handleCommonReport</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>handleFirstFloorNotUserInfoReport</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>handleFloorParseExceptionReport</code></td><td>4</td></tr>
 * <tr><td>9</td><td>public</td><td><code>handleFloorRenderCollection</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>handleTNCReport</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>handleTNExceptionReport</code></td><td>5</td></tr>
 * <tr><td>12</td><td>public</td><td><code>handleTNRequestExceptionReport</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>handleTaroExceptionReport</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>handleUserResponseCacheReport</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class CoreMonitorHelper {

    @NotNull
    public static final CoreMonitorHelper INSTANCE = new CoreMonitorHelper();

    /* JADX INFO: renamed from: coreFloorMonitor$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy coreFloorMonitor = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.jingdong.common.utils.monitor.core.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CoreMonitorHelper.coreFloorMonitor_delegate$lambda$0();
        }
    });

    private CoreMonitorHelper() {
    }

    @JvmStatic
    public static final boolean canReport() {
        return INSTANCE.getCoreFloorMonitor().canReport();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoreMonitor coreFloorMonitor_delegate$lambda$0() {
        return new CoreMonitor();
    }

    private final CoreMonitor getCoreFloorMonitor() {
        return (CoreMonitor) coreFloorMonitor.getValue();
    }

    @JvmStatic
    public static final void handleAPIRequestExceptionReport(@Nullable Map<String, String> dataEx) {
        INSTANCE.getCoreFloorMonitor().handleAPIRequestExceptionReport(dataEx);
    }

    public static /* synthetic */ void handleAPIRequestExceptionReport$default(Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        handleAPIRequestExceptionReport(map);
    }

    @JvmStatic
    public static final void handleActivityJumpReport(@Nullable Map<String, String> dataEx) {
        INSTANCE.getCoreFloorMonitor().handleActivityJumpReport(dataEx);
    }

    public static /* synthetic */ void handleActivityJumpReport$default(Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        handleActivityJumpReport(map);
    }

    @JvmStatic
    public static final void handleCommonReport(@Nullable Context context, @Nullable Map<String, String> dataEx) {
        INSTANCE.getCoreFloorMonitor().handleCommonReport(context, dataEx);
    }

    public static /* synthetic */ void handleCommonReport$default(Context context, Map map, int index, Object obj) {
        if ((index & 2) != 0) {
            map = null;
        }
        handleCommonReport(context, map);
    }

    @JvmStatic
    public static final void handleFirstFloorNotUserInfoReport(@Nullable Map<String, String> dataEx) {
        INSTANCE.getCoreFloorMonitor().handleFirstFloorNotUserInfoReport(dataEx);
    }

    public static /* synthetic */ void handleFirstFloorNotUserInfoReport$default(Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        handleFirstFloorNotUserInfoReport(map);
    }

    @JvmStatic
    public static final void handleFloorParseExceptionReport(@Nullable JsonObject jsonObject, @Nullable Map<String, String> dataEx, @Nullable Throwable throwable) {
        INSTANCE.getCoreFloorMonitor().handleFloorParseExceptionReport(jsonObject, dataEx, throwable);
    }

    public static /* synthetic */ void handleFloorParseExceptionReport$default(JsonObject jsonObject, Map map, Throwable error2, int index, Object obj) {
        if ((index & 2) != 0) {
            map = null;
        }
        if ((index & 4) != 0) {
            error2 = null;
        }
        handleFloorParseExceptionReport(jsonObject, map, error2);
    }

    @JvmStatic
    public static final void handleFloorRenderCollection(@Nullable Map<String, String> dataEx) {
        INSTANCE.getCoreFloorMonitor().handleFloorRenderCollection(dataEx);
    }

    public static /* synthetic */ void handleFloorRenderCollection$default(Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        handleFloorRenderCollection(map);
    }

    @JvmStatic
    public static final void handleTNCReport(@Nullable Map<String, String> dataEx) {
        INSTANCE.getCoreFloorMonitor().handleTNCException(dataEx);
    }

    public static /* synthetic */ void handleTNCReport$default(Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        handleTNCReport(map);
    }

    @JvmStatic
    public static final void handleTNExceptionReport(@Nullable Context context, @Nullable String type, @Nullable String templateId, @Nullable String floorId, @Nullable Throwable throwable) {
        INSTANCE.getCoreFloorMonitor().handleTNExceptionReport(context, type, templateId, floorId, throwable);
    }

    public static /* synthetic */ void handleTNExceptionReport$default(Context context, String text, String text2, String text3, Throwable error2, int index, Object obj) {
        if ((index & 16) != 0) {
            error2 = null;
        }
        handleTNExceptionReport(context, text, text2, text3, error2);
    }

    @JvmStatic
    public static final void handleTNRequestExceptionReport(@Nullable Map<String, String> dataEx) {
        INSTANCE.getCoreFloorMonitor().handleTNRequestExceptionReport(dataEx);
    }

    public static /* synthetic */ void handleTNRequestExceptionReport$default(Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        handleTNRequestExceptionReport(map);
    }

    @JvmStatic
    public static final void handleTaroExceptionReport(@Nullable Map<String, String> dataEx) {
        INSTANCE.getCoreFloorMonitor().handleTaroExceptionReport(dataEx);
    }

    public static /* synthetic */ void handleTaroExceptionReport$default(Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        handleTaroExceptionReport(map);
    }

    @JvmStatic
    public static final void handleUserResponseCacheReport(@Nullable Map<String, String> dataEx) {
        INSTANCE.getCoreFloorMonitor().handleUserResponseCacheReport(dataEx);
    }

    public static /* synthetic */ void handleUserResponseCacheReport$default(Map map, int index, Object obj) {
        if ((index & 1) != 0) {
            map = null;
        }
        handleUserResponseCacheReport(map);
    }
}
