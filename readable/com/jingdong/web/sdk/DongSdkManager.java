package com.jingdong.web.sdk;

import android.content.Context;
import com.jingdong.web.sdk.adapter.IDongAdapter;
import com.jingdong.web.sdk.b.ProcessUtils;
import com.jingdong.web.sdk.b.DeviceInfoTaskHolder;
import com.jingdong.web.sdk.e.JdStatConfigFacade;
import com.jingdong.web.sdk.e.EdgeAiInvoker;
import com.jingdong.web.sdk.external.interfaces.IDongCoreListener;
import com.jingdong.web.sdk.utils.XLog;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 逆向注释：`com/jingdong/web/sdk/DongSdkManager.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`booleanField21`、`dongSettingsField`、`concurrentHashMapField`、`atomicIntegerField3`。
 *
 * <h3>成员方法（22 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>forceSysWebView</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getAdapter</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDongCoreVersion</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDongSdkVersion</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getDongSettings</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getMD5</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>initDongCoreEnvironment</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>initDongSetting</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isDongCore</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isDongCoreInit</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isSDKMode</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>isSysWebViewForcedByOuter</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>preloadFontFace</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>registerChildProcessLifecycle</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>registerDongAdapter</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>requestOnlineConfig</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setDongCoreListener</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setDongSdkStatus</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setIsDongCore</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>unRegisterChildProcessLifecycle</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>unregisterDongAdapter</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>updateMobileConfig</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DongSdkManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean booleanField21;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static DongSettings dongSettingsField;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap concurrentHashMapField = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicInteger atomicIntegerField3 = new AtomicInteger(0);

    public static void forceSysWebView(boolean flag) {
        booleanField21 = flag;
    }

    public static <T extends IDongAdapter> T getAdapter(String text) {
        Class cls = (Class) concurrentHashMapField.get(text);
        if (cls == null) {
            return null;
        }
        try {
            return (T) cls.newInstance();
        } catch (IllegalAccessException | InstantiationException error11) {
            XLog.getEByString2("DongSdkManager", "Error instantiating adapter: " + text, error11);
            error11.printStackTrace();
            return null;
        }
    }

    public static int getDongCoreVersion() {
        return 0;
    }

    public static int getDongSdkVersion() {
        return BuildConfig.DONG_SDK_VERSION_CODE;
    }

    public static synchronized DongSettings getDongSettings() {
        try {
            if (dongSettingsField == null) {
                dongSettingsField = new DongSettings.Builder().build();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return dongSettingsField;
    }

    public static String getMD5(File file) {
        return l.a(file);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x009e */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void initDongCoreEnvironment(android.content.Context r4, com.jingdong.web.sdk.external.interfaces.IDongCorePreInitCallback r5) {
        /*
            java.lang.String r5 = "DongSdkManager"
            java.lang.String r0 = "don't init dong kernel in overseas mode"
            com.jingdong.web.sdk.utils.XLog.getIByString2(r5, r0)
            if (r4 != 0) goto L11
            java.lang.String r4 = "DongSdkManager"
            java.lang.String r5 = "context is null when init dong"
            com.jingdong.web.sdk.utils.XLog.getEByString2(r4, r5)
            return
        L11:
            boolean r5 = r4 instanceof android.app.Application
            if (r5 != 0) goto L19
            android.content.Context r4 = r4.getApplicationContext()
        L19:
            java.util.concurrent.atomic.AtomicInteger r5 = com.jingdong.web.sdk.DongSdkManager.atomicIntegerField3
            r0 = 0
            r1 = 1
            boolean r5 = r5.compareAndSet(r0, r1)
            if (r5 == 0) goto Lbd
            java.lang.String r5 = "DongSdkManager"
            java.lang.String r0 = "sdk version: 1010005"
            com.jingdong.web.sdk.utils.XLog.getIByString2(r5, r0)
            com.jingdong.web.sdk.c.WebSdkEnvironment.contextField4 = r4
            com.jingdong.web.sdk.c.WebSdkCounter r5 = com.jingdong.web.sdk.c.WebSdkInitializer.webSdkCounterField
            android.content.Context r0 = r4.getApplicationContext()
            r5.contextField3 = r0
            com.jingdong.web.sdk.b.DeviceInfoTask r0 = com.jingdong.web.sdk.b.DeviceInfoTaskHolder.deviceInfoTaskField
            android.content.Context r1 = r4.getApplicationContext()
            r0.contextField2 = r1
            java.lang.String r0 = "dong_core_xlog_adapter"
            com.jingdong.web.sdk.adapter.IDongAdapter r0 = getAdapter(r0)
            com.jingdong.web.sdk.adapter.DongCoreXLogAdapter r0 = (com.jingdong.web.sdk.adapter.DongCoreXLogAdapter) r0
            if (r0 == 0) goto L57
            com.jingdong.web.sdk.adapter.DongCoreXLogAdapter$Config r5 = new com.jingdong.web.sdk.adapter.DongCoreXLogAdapter$Config
            r5.<init>(r4)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5.setPrintToLogcatToo(r1)
            r0.init(r5)
            com.jingdong.web.sdk.utils.XLog.init(r0)
            goto L66
        L57:
            java.lang.String r0 = "initDongCheckEx"
            java.lang.String r1 = "XLogAdapter未注册"
            r2 = 29
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = ""
            r5.a(r0, r1, r2, r3)
        L66:
            com.jingdong.web.sdk.e.JdStatGlobalContext r5 = com.jingdong.web.sdk.e.JdStatConfigFacade.field48143
            r5.a(r4)
            com.jingdong.web.sdk.b.JdGuardDeviceInfoManager r4 = com.jingdong.web.sdk.b.CodecUtils.field48106     // Catch: java.lang.Throwable -> L9e
            r4.b()     // Catch: java.lang.Throwable -> L9e
            com.jingdong.web.sdk.d.WebViewEventQueue r4 = com.jingdong.web.sdk.d.UuidProvider.field48135     // Catch: java.lang.Throwable -> L9e
            java.util.concurrent.CopyOnWriteArrayList r5 = r4.copyOnWriteArrayListField     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r4 = r4.objectField2     // Catch: java.lang.Throwable -> L9e
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L9e
            if (r5 == 0) goto L9a
            int r0 = r5.size()     // Catch: java.lang.Throwable -> L95
            if (r0 <= 0) goto L9a
            java.util.Iterator r0 = r5.iterator()     // Catch: java.lang.Throwable -> L95
        L83:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L97
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L95
            com.jingdong.web.sdk.d.WebSdkMarker r1 = (com.jingdong.web.sdk.d.WebSdkMarker) r1     // Catch: java.lang.Throwable -> L95
            com.jingdong.web.sdk.d.WebSdkMarkerImpl r1 = (com.jingdong.web.sdk.d.WebSdkMarkerImpl) r1     // Catch: java.lang.Throwable -> L95
            r1.a()     // Catch: java.lang.Throwable -> L95
            goto L83
        L95:
            r5 = move-exception
            goto L9c
        L97:
            r5.clear()     // Catch: java.lang.Throwable -> L95
        L9a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L95
            goto Lbd
        L9c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L95
            throw r5     // Catch: java.lang.Throwable -> L9e
        L9e:
            r4 = move-exception
            r4.printStackTrace()
            com.jingdong.web.sdk.DongSettings r5 = getDongSettings()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.String r1 = "debug"
            java.lang.Object r5 = r5.getKey(r1, r0)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto Lb7
            goto Lbd
        Lb7:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            r5.<init>(r4)
            throw r5
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jingdong.web.sdk.DongSdkManager.initDongCoreEnvironment(android.content.Context, com.jingdong.web.sdk.external.interfaces.IDongCorePreInitCallback):void");
    }

    public static synchronized void initDongSetting(DongSettings dongSettings) {
        ConcurrentHashMap concurrentHashMap;
        if (dongSettings != null) {
            try {
                DongSettings dongSettings2 = getDongSettings();
                ConcurrentHashMap concurrentHashMap2 = dongSettings2.concurrentHashMapField2;
                if (concurrentHashMap2 != null && (concurrentHashMap = dongSettings.concurrentHashMapField2) != null) {
                    concurrentHashMap2.putAll(concurrentHashMap);
                }
                dongSettings2.updateFlags(dongSettings.atomicIntegerField4.get());
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    public static boolean isDongCore() {
        return false;
    }

    public static boolean isDongCoreInit() {
        return false;
    }

    public static boolean isSDKMode() {
        return true;
    }

    public static boolean isSysWebViewForcedByOuter() {
        return booleanField21;
    }

    public static void preloadFontFace(String text, String[] strArr) {
        i.deviceInfoTaskField.a(text, strArr);
    }

    public static void registerChildProcessLifecycle(Context context) {
        error.a(context);
    }

    public static void registerDongAdapter(String text, Class<? extends IDongAdapter> cls) {
        concurrentHashMapField.put(text, cls);
    }

    public static void requestOnlineConfig(Context context) {
    }

    public static void setDongCoreListener(IDongCoreListener iDongCoreListener) {
    }

    public static void setDongSdkStatus(int index) {
        atomicIntegerField3.set(index);
    }

    public static void setIsDongCore(boolean flag) {
    }

    public static void unRegisterChildProcessLifecycle(Context context) {
    }

    public static void unregisterDongAdapter(String text) {
        concurrentHashMapField.remove(text);
    }

    public static void updateMobileConfig(Context context) {
        floatValue.field48143.a(context);
    }
}
