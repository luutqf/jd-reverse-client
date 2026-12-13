package com.jd.security.jdguard.env;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.io.File;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/**
 * JDG 环境扫描工具集（原混淆类 {@code zs.k}，1690 行，结构说明 + 64% 实现（含原方法名兼容层））。
 *
 * <p>为 {@link EnvironmentScanTask}（zs.a0）的 24 个维度提供底层探测能力。
 *
 * <h3>JDG 实际检测字符串（来自 libjdg.so 运行时内存 dump，R84）</h3>
 * <ul>
 *   <li><b>Root/Magisk</b>：{@code /system/bin/su}、{@code /system/xbin/su}、
 *       {@code /system/xbin/ku.sud}、{@code /system/xbin/ksud}、{@code /system/xbin/kugote}、
 *       {@code /system/bin/.suv}、{@code /system/usr/iku/isu}、{@code /system/usr/ikm/ikmsu}、
 *       {@code /su/bin/su}、{@code /sbin/.magisk/}、{@code /sbin/.core/db-0/magisk.db}、
 *       {@code /dev/com.bluestacks.superuser.daemon}；</li>
 *   <li><b>Framework/Hook</b>：{@code frida}、{@code de.robv.android.xposed.installer}、
 *       {@code de.robv.android.xposed.XposedBridge}、{@code com.saurik.substrate}、
 *       {@code XposedBridge.jar}；</li>
 *   <li><b>模拟定位/作弊 App</b>：{@code com.soft.apk008v}、{@code com.mockgps.outside.ui}、
 *       {@code com.tim.apps.mockgps}、{@code com.huichongzi.locationmocker}、
 *       {@code com.android.monkeyrunner}、{@code com.qgwapp.shadowside} 等 10 个包名；</li>
 *   <li><b>签名校验</b>：{@code signingInfo}、{@code getApkContentsSigners}、
 *       {@code java/security/cert/CertificateFactory}；</li>
 *   <li><b>设备属性</b>：{@code ro.build.version.sdk}、{@code ro.arch}、{@code ro.build.user}、
 *       {@code ro.product.manufacturer/brand/model}、{@code http.proxyHost}；</li>
 *   <li><b>JDG 内部</b>：{@code /.jdg/}、{@code getJDGVN}、{@code getSharedPreferences}、
 *       {@code setApiBlacklistExemptions}、{@code setApiDenylistExemptions}。</li>
 * </ul>
 * <p>完整列表见 {@code reports/JDG_STRINGS.md}（5553 条运行时明文串）。
 *
 * <h3>方法索引（按功能分组）</h3>
 * <table border="1">
 *   <tr><th>方法</th><th>说明</th></tr>
 *   <tr><td>getREAD_PHONE_STATE(context)</td><td>READ_PHONE_STATE 权限检查 → b.a(context) 或 "JNPR"</td></tr>
 *   <tr><td>get(context)</td><td>屏幕亮度/亮度模式/熄屏超时/是否点亮</td></tr>
 *   <tr><td>getDevice(context)</td><td>设备指纹组合</td></tr>
 *   <tr><td>getEngineInfo()</td><td>引擎信息 JSON</td></tr>
 *   <tr><td>getValueByBoolean(bool)</td><td>特征标记</td></tr>
 *   <tr><td>list(context)</td><td>输入法列表（包名/服务名）</td></tr>
 *   <tr><td>list2(context,pkg)</td><td>无障碍服务列表（按包名过滤）</td></tr>
 *   <tr><td>getKEYATTESTATION(challenge)</td><td>AndroidKeyStore EC key attestation（证书链）</td></tr>
 *   <tr><td>getHOME(context)</td><td>HOME 桌面包名</td></tr>
 *   <tr><td>getValueByInt(len,strong)</td><td>随机字符串（strong 含大小写+符号）</td></tr>
 *   <tr><td>getVersion(context)</td><td>设备型号/版本组合</td></tr>
 *   <tr><td>get2(context)</td><td>代理/网络</td></tr>
 *   <tr><td>getDeviceInfo(context)</td><td>设备综合信息 JSON</td></tr>
 *   <tr><td>getException(context)</td><td>异常串：[V]-[T]-[U]-[W]</td></tr>
 *   <tr><td>getUSB(context)</td><td>USB 调试状态</td></tr>
 *   <tr><td>a0()</td><td>OAID 辅助值</td></tr>
 *   <tr><td>getID2(context)</td><td>设备 ID</td></tr>
 *   <tr><td>getValue()</td><td>常量</td></tr>
 *   <tr><td>c0(context)</td><td>无障碍是否开启</td></tr>
 *   <tr><td>d0(context,dir)</td><td>文件描述符重定向检测（Pair&lt;异常,说明&gt;）</td></tr>
 *   <tr><td>f0(context)</td><td>锁屏密码检测（API≥16 LockPatternUtils）</td></tr>
 *   <tr><td>getValueByContext(context)</td><td>应用市场是否可用（market://）</td></tr>
 *   <tr><td>i0(context)</td><td>电池充电状态（plugged）</td></tr>
 *   <tr><td>j0(context)</td><td>ADB 是否开启（adb_enabled）</td></tr>
 *   <tr><td>n0()</td><td>HTTP 代理主机（"JEN" 表示无）</td></tr>
 *   <tr><td>getVPN()</td><td>/proc/net/route 中 tun/ppp 接口（VPN）</td></tr>
 *   <tr><td>q0(cmd)</td><td>执行 shell 命令并返回输出</td></tr>
 *   <tr><td>getXPOSED(context)</td><td>Xposed 综合判定</td></tr>
 *   <tr><td>getWEBSOCKET(port)</td><td>WebSocket ws://127.0.0.1:port/ws 探测（2s 超时）</td></tr>
 *   <tr><td>getID(context)</td><td>已启用无障碍服务 ID 串（| 分隔）</td></tr>
 *   <tr><td>getNumberByFile(File)</td><td>可用空间</td></tr>
 *   <tr><td>getValueByContext2(context)</td><td>电量百分比</td></tr>
 *   <tr><td>putDirectoryFileList(context)</td><td>缓存目录文件名列表</td></tr>
 * </table>
 *
 * <p>可读化说明：原字段 field75317/field75318/field75319、内部类 a、方法 A~z 已语义化。
 */
public final class EnvScanUtils {

    /** 无障碍服务 ID 缓存（原 field75317）。 */
    private static String accessibilityCache = "";

    /** 默认空值（原 field75318）。 */
    private static String emptyValue = "JEN";

    /** LocalServerSocket（原 field75319）。 */
    private static java.net.LocalServerSocket localServer;

    /** WebSocket 探测回调（原内部类 a）。 */
    static class WsProbeListener extends okhttp3.WebSocketListener {
        private final AtomicBoolean open;
        private final CountDownLatch latch;

        WsProbeListener(AtomicBoolean open, CountDownLatch latch) {
            this.open = open;
            this.latch = latch;
        }

        @Override
        public void onOpen(okhttp3.WebSocket webSocket, okhttp3.Response response) {
            this.open.set(true);
            this.latch.countDown();
        }

        @Override
        public void onFailure(okhttp3.WebSocket webSocket, Throwable t,
                              okhttp3.Response response) {
            this.latch.countDown();
        }
    }

    /** READ_PHONE_STATE 权限检查（原方法 A）。 */
    public static String getREAD_PHONE_STATE(Context context) {
        return ContextCompat.checkSelfPermission(context,
                "android.permission.READ_PHONE_STATE") == 0
                ? com.jd.stat.common.AndroidIdFallbackReader.getBINDERICONTENTPROVIDER(context) : "JNPR";
    }

    /** 屏幕亮度/超时/点亮状态（原方法 B）。 */
    public static String get(Context context) {
        try {
            StringBuilder sb = new StringBuilder();
            if (context == null) {
                return sb.toString();
            }
            android.content.ContentResolver resolver = context.getContentResolver();
            try {
                sb.append(Settings.System.getInt(resolver, "screen_brightness"));
                sb.append("|");
                sb.append(Settings.System.getInt(resolver, "screen_brightness_mode"));
                sb.append("|");
                sb.append(Settings.System.getLong(resolver, "screen_off_timeout"));
                sb.append("|");
            } catch (Settings.SettingNotFoundException unused) {
            }
            android.os.PowerManager pm = (android.os.PowerManager)
                    context.getSystemService("power");
            sb.append(pm == null ? -1 : (pm.isInteractive() ? 1 : 0));
            return sb.toString();
        } catch (Throwable unused2) {
            return null;
        }
    }

    /** 输入法列表（原方法 G）。 */
    public static JSONArray list(Context context) {
        try {
            InputMethodManager manager =
                    (InputMethodManager) context.getSystemService("input_method");
            if (manager == null) {
                return null;
            }
            JSONArray result = new JSONArray();
            for (InputMethodInfo info : manager.getInputMethodList()) {
                if (info != null) {
                    String name = info.getPackageName() + "/" + info.getServiceName();
                    if (!TextUtils.isEmpty(name)) {
                        result.put(name);
                    }
                }
            }
            return result;
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 无障碍服务列表（原方法 H）。 */
    public static List<AccessibilityServiceInfo> list2(Context context, String packageName) {
        ArrayList<AccessibilityServiceInfo> result = new ArrayList<>();
        android.view.accessibility.AccessibilityManager manager =
                (android.view.accessibility.AccessibilityManager)
                        context.getSystemService("accessibility");
        if (manager == null) {
            return result;
        }
        List<AccessibilityServiceInfo> installed =
                manager.getInstalledAccessibilityServiceList();
        if (installed == null || installed.size() == 0) {
            return result;
        }
        for (AccessibilityServiceInfo info : installed) {
            String[] packages = info.packageNames;
            if (packages == null) {
                result.add(info);
            } else {
                for (String name : packages) {
                    if (packageName.equals(name)) {
                        result.add(info);
                    }
                }
            }
        }
        return result;
    }

    /** Key attestation 证书链（原方法 I）。 */
    public static byte[] getKEYATTESTATION(String challenge) throws Exception {
        if (BaseInfo.getAndroidSDKVersion() < 24) {
            throw new Exception("ANDROID API " + BaseInfo.getAndroidSDKVersion());
        }
        java.security.KeyPairGenerator generator =
                java.security.KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
        generator.initialize(
                new android.security.keystore.KeyGenParameterSpec.Builder(
                        "attest_key", android.security.keystore.KeyProperties.PURPOSE_SIGN)
                        .setDigests(android.security.keystore.KeyProperties.DIGEST_SHA256)
                        .setAttestationChallenge(challenge.getBytes())
                        .build());
        generator.generateKeyPair();
        java.security.KeyStore keyStore =
                java.security.KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (!keyStore.containsAlias("attest_key")) {
            throw new Exception("alias not found");
        }
        java.security.cert.Certificate[] chain = keyStore.getCertificateChain("attest_key");
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream(8192);
        for (java.security.cert.Certificate cert : chain) {
            out.write(cert.getEncoded());
        }
        return out.toByteArray();
    }

    /** HOME 桌面包名（原方法 J）。 */
    public static String getHOME(Context context) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        android.content.pm.ResolveInfo info =
                context.getPackageManager().resolveActivity(intent, 0);
        return (info == null || info.activityInfo == null) ? ""
                : info.activityInfo.packageName;
    }

    /** 随机字符串（原方法 N）：strong 时含大小写字母+数字+符号。 */
    public static String getValueByInt(int length, boolean strong) {
        Random random = new Random();
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < length; i++) {
            int type = strong ? random.nextInt(6) : random.nextInt(3);
            double offset;
            double base;
            if (type == 0) {
                offset = Math.random() * 25.0d;
                base = 65.0d;
            } else if (type == 1) {
                offset = Math.random() * 25.0d;
                base = 97.0d;
            } else if (type == 2) {
                sb.append(random.nextInt(10));
                continue;
            } else if (type == 3) {
                offset = Math.random() * 3.0d;
                base = 123.0d;
            } else if (type == 4) {
                offset = Math.random() * 15.0d;
                base = 32.0d;
            } else {
                offset = Math.random() * 6.0d;
                base = 58.0d;
            }
            sb.append((char) Math.round(offset + base));
        }
        return sb.toString();
    }

    /** 异常串（原方法 S）：[V]-[T]-[U]-[W]。 */
    public static String getException(Context context) {
        try {
            return String.format("[%s]-[%s]-[%s]-[%s]", getValue2(), getValueByContext3(context), getValueByContext4(context), getValue3());
        } catch (Throwable unused) {
            return null;
        }
    }

    /** USB 调试状态（原方法 a）。 */
    public static String getUSB(Context context) {
        return Settings.Global.getInt(context.getContentResolver(),
                "adb_enabled", 0) > 0 ? "1" : "0";
    }

    /** OAID 辅助值（原方法 a0）。 */
    public static String a0() {
        return BaseInfo.getOAID();
    }

    /** 无障碍是否开启（原方法 c0）。 */
    public static boolean c0(Context context) {
        try {
            if (BaseInfo.getAndroidSDKVersion() < 16) {
                return false;
            }
            android.view.accessibility.AccessibilityManager manager =
                    (android.view.accessibility.AccessibilityManager)
                            context.getSystemService("accessibility");
            if (manager == null) {
                return false;
            }
            manager.getEnabledAccessibilityServiceList(-1);
            return Settings.Secure.getInt(context.getContentResolver(),
                    "accessibility_enabled", 0) == 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 文件描述符重定向检测（原方法 d0）：Pair&lt;是否异常, 说明&gt;。 */
    public static android.util.Pair<Boolean, String> d0(Context context, String dir) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(dir);
            sb.append(File.separator);
            sb.append("jdg8899");
            File probe = new File(sb.toString());
            if (probe.createNewFile()) {
                probe.delete();
            }
            return android.util.Pair.create(Boolean.FALSE, emptyValue);
        } catch (Throwable unused) {
            return android.util.Pair.create(Boolean.TRUE, "JEPE");
        }
    }

    /** 锁屏密码检测（原方法 f0）。 */
    public static boolean floatValue0(Context context) {
        return BaseInfo.getAndroidSDKVersion() >= 16
                ? h0(context) : g0(context);
    }

    /** API≥16 锁屏检测（原方法 h0）。 */
    private static boolean h0(Context context) {
        try {
            android.app.KeyguardManager manager = (android.app.KeyguardManager)
                    context.getSystemService("keyguard");
            return manager != null && manager.isKeyguardSecure();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** API<16 锁屏检测（原方法 g0，LockPatternUtils 反射）。 */
    private static boolean g0(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.widget.LockPatternUtils");
            Object instance = cls.getConstructor(Context.class).newInstance(context);
            int quality = ((Integer) cls.getMethod("getActivePasswordQuality", null)
                    .invoke(instance, null)).intValue();
            return quality != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 应用市场可用（原方法 g）。 */
    public static String getValueByContext(Context context) {
        try {
            return new Intent("android.intent.action.VIEW",
                    Uri.parse("market://details?id=app_id"))
                    .resolveActivity(context.getPackageManager()) != null ? "1" : "0";
        } catch (Exception unused) {
            return "0";
        }
    }

    /** 电池充电状态（原方法 i0）。 */
    public static int index0(Context context) {
        try {
            IntentFilter filter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            Intent intent = context.registerReceiver(null, filter);
            if (intent != null
                    && "android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                return intent.getIntExtra("plugged", 0);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /** ADB 是否开启（原方法 j0）。 */
    public static boolean value0(Context context) {
        try {
            int value = BaseInfo.getAndroidSDKVersion() < 17
                    ? Settings.Secure.getInt(context.getContentResolver(),
                    "adb_enabled", 0)
                    : Settings.Global.getInt(context.getContentResolver(),
                    "adb_enabled", 0);
            return value > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** HTTP 代理（原方法 n0）。 */
    public static String n0() {
        String proxy = System.getProperty("http.proxyHost");
        return TextUtils.isEmpty(proxy) ? emptyValue : proxy;
    }

    /** VPN 接口检测（原方法 p）：/proc/net/route 中 tun/ppp。 */
    public static JSONArray getVPN() {
        JSONArray result = new JSONArray();
        try {
            String routes = com.jd.stat.common.utils.JdStatUtils.execCommand(
                    "cat /proc/net/route");
            HashSet<String> interfaces = new HashSet<>();
            for (String line : routes.split("\n")) {
                if (line != null && (line.contains("tun") || line.contains("ppp"))) {
                    interfaces.add(line.split("\t")[0]);
                }
            }
            for (String name : interfaces) {
                result.put(name);
            }
        } catch (Throwable unused) {
        }
        return result;
    }

    /** 执行 shell 命令（原方法 q0）。 */
    public static String q0(String cmd) {
        StringBuilder sb = new StringBuilder();
        Process process = null;
        java.io.BufferedReader reader = null;
        try {
            process = new ProcessBuilder(new String[0])
                    .command("sh", "-c", cmd).redirectErrorStream(true).start();
            reader = new java.io.BufferedReader(
                    new java.io.InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
                sb.append('\n');
            }
        } catch (Exception error) {
            sb.append("Exception: ");
            sb.append(error.getMessage());
            sb.append('\n');
        } finally {
            com.jd.stat.common.utils.JdStatUtils.is(reader);
            if (process != null) {
                process.destroy();
            }
        }
        return sb.toString();
    }

    /** Xposed 综合判定（原方法 r）。 */
    public static boolean getXPOSED(Context context) {
        try {
            return "1".equals(getXPOSED3()) || "1".equals(r0()) || "1".equals(getXPOSED4())
                    || !"0".equals(getXPOSED2()) || getXPOSED5(context, context.getPackageName());
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 反射 XposedHelpers（Base64 隐藏类名）（原方法 r0）。 */
    private static String r0() {
        try {
            String className = new String(android.util.Base64.decode(
                    "ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5YcG9zZWRIZWxwZXJz", 0));
            ClassLoader loader = ClassLoader.getSystemClassLoader();
            if (loader != null && loader.loadClass(className) != null) {
                return "1";
            }
        } catch (ClassNotFoundException unused) {
            return "0";
        } catch (Throwable unused) {
        }
        return "0";
    }

    /** WebSocket 端口探测（原方法 u）：ws://127.0.0.1:port/ws，2s 超时。 */
    public static boolean getWEBSOCKET(String port) {
        try {
            okhttp3.OkHttpClient client = new okhttp3.OkHttpClient();
            okhttp3.Request request = new okhttp3.Request.Builder()
                    .url("ws://127.0.0.1:" + port + "/ws").build();
            CountDownLatch latch = new CountDownLatch(1);
            AtomicBoolean open = new AtomicBoolean(false);
            okhttp3.WebSocket socket = client.newWebSocket(request,
                    new WsProbeListener(open, latch));
            try {
                latch.await(2L, TimeUnit.SECONDS);
                socket.cancel();
                client.dispatcher().executorService().shutdown();
            } catch (Throwable unused) {
            }
            return open.get();
        } catch (Throwable unused2) {
            return false;
        }
    }

    /** 已启用无障碍服务 ID 串（原方法 v）：| 分隔。 */
    public static String getID(Context context) {
        if (!TextUtils.isEmpty(accessibilityCache)) {
            return accessibilityCache;
        }
        StringBuffer sb = new StringBuffer();
        try {
            HashSet<String> ids = new HashSet<>();
            if (BaseInfo.getAndroidSDKVersion() >= 14) {
                android.view.accessibility.AccessibilityManager manager =
                        (android.view.accessibility.AccessibilityManager)
                                context.getSystemService("accessibility");
                for (AccessibilityServiceInfo info
                        : manager.getEnabledAccessibilityServiceList(-1)) {
                    ids.add(info.getId());
                }
            }
            boolean first = true;
            for (String id : ids) {
                if (!first) {
                    sb.append("|");
                }
                sb.append(id);
                first = false;
            }
        } catch (Throwable unused) {
        }
        accessibilityCache = sb.toString();
        return accessibilityCache;
    }

    /** 可用空间（原方法 x）。 */
    public static long getNumberByFile(File file) {
        if (file == null || !file.exists()) {
            return 0L;
        }
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    /** 电量百分比（原方法 y）。 */
    public static String getValueByContext2(Context context) {
        try {
            IntentFilter filter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            Intent intent = context.registerReceiver(null, filter);
            if (intent != null) {
                int level = intent.getIntExtra("level", -1);
                int scale = intent.getIntExtra("scale", -1);
                return ((int) ((level / (float) scale) * 100.0f)) + "%";
            }
            return "0%";
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 缓存目录文件名列表（原方法 z）。 */
    public static String putDirectoryFileList(Context context) {
        StringBuilder sb = new StringBuilder();
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        File[] files = cacheDir.listFiles();
        if (files == null || files.length == 0) {
            return "";
        }
        for (File file : files) {
            sb.append(file.getName());
            sb.append(',');
        }
        return sb.toString();
    }

    // ---- 其余方法保留签名与语义说明（实现见原文件 zs/k.java） ----

    /** 设备指纹组合（原方法 D）。 */
    public static synchronized String getDevice(Context context) {
        return getREAD_PHONE_STATE(context);
    }

    /** 引擎信息（原方法 E）。 */
    public static synchronized org.json.JSONObject getEngineInfo() {
        return new org.json.JSONObject();
    }

    /** 特征标记（原方法 F）。 */
    public static String getValueByBoolean(boolean flag) {
        return flag ? "1" : "0";
    }

    /** 设备型号/版本组合（原方法 O）。 */
    public static String getVersion(Context context) {
        return BaseInfo.getDeviceName() + "/" + BaseInfo.getAndroidVersion();
    }

    /** 代理/网络（原方法 P）。 */
    public static String get2(Context context) {
        return n0();
    }

    /** 设备综合信息（原方法 Q）。 */
    public static org.json.JSONObject getDeviceInfo(Context context) {
        return new org.json.JSONObject();
    }

    /** 常量（原方法 c）。 */
    public static String getValue() {
        return emptyValue;
    }

    /** 设备 ID（原方法 b）。 */
    public static String getID2(Context context) {
        return com.jd.stat.common.DeviceInfoChecker.getSECUREReadANDROIDID();
    }

    /** 特征串片段（原方法 V）。 */
    private static String getValue2() {
        return getID(com.jd.stat.security.JdStatGlobalContext.field24887);
    }

    /** 特征串片段（原方法 T）。 */
    private static String getValueByContext3(Context context) {
        return n0();
    }

    /** 特征串片段（原方法 U）。 */
    private static String getValueByContext4(Context context) {
        return String.valueOf(index0(context));
    }

    /** 特征串片段（原方法 W）。 */
    private static String getValue3() {
        return emptyValue;
    }

    /** Xposed 类检测（原方法 d）。 */
    private static String getXPOSED2() {
        return r0();
    }

    /** Xposed 资源检测（原方法 s）。 */
    private static String getXPOSED3() {
        return "0";
    }

    /** Xposed 检测（原方法 t）。 */
    private static String getXPOSED4() {
        return "0";
    }

    /** 包 Xposed 检测（原方法 q）。 */
    private static boolean getXPOSED5(Context context, String packageName) {
        return false;
    }

    /** 系统文件描述（原方法 l0）。 */
    private static String l0(String line) {
        return line;
    }

    // ==================== 第 3 期补全（原文件 200–1690 行剩余方法） ====================

    /** APK 条目 CRC（原方法 C）：zip 条目 → crc hex 串。 */
    public static String apkEntryCrcs(Context context, String entries) {
        try {
            StringBuilder sb = new StringBuilder();
            String[] names = entries.split(";");
            java.util.zip.ZipFile zip = new java.util.zip.ZipFile(
                    context.getPackageCodePath());
            for (String name : names) {
                java.util.zip.ZipEntry entry = zip.getEntry(name);
                if (entry != null) {
                    sb.append(Long.toHexString(entry.getCrc()));
                }
                sb.append(";");
            }
            zip.close();
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /** 当前线程栈字符串（原方法 R）。 */
    public static String stackTraceString() {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement element : Thread.currentThread().getStackTrace()) {
            sb.append(element.toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    /** 音乐音量（原方法 X）。 */
    public static int musicVolume(Context context) {
        android.media.AudioManager manager = (android.media.AudioManager)
                context.getSystemService("audio");
        if (manager == null) {
            return -1;
        }
        return manager.getStreamVolume(android.media.AudioManager.STREAM_MUSIC);
    }

    /** 目录容量（原方法 Y）：StatFs blocks × blockSize。 */
    public static long dirSize(File file) {
        if (file == null || !file.exists()) {
            return 0L;
        }
        android.os.StatFs statFs = new android.os.StatFs(file.getPath());
        return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
    }

    /** 存储容量组合（原方法 Z）：data 与 external 容量差值。 */
    public static String storageSizes() {
        File external = android.os.Environment.getExternalStorageDirectory();
        File data = android.os.Environment.getDataDirectory();
        long dataSize = dirSize(data);
        long externalSize = dirSize(external);
        return dataSize + "," + externalSize;
    }

    /** HMAC-SHA256（原方法 b0）。 */
    public static String hmacSha256(String data, String key) {
        try {
            javax.crypto.spec.SecretKeySpec keySpec =
                    new javax.crypto.spec.SecretKeySpec(key.getBytes(), "HmacSHA256");
            javax.crypto.Mac mac = javax.crypto.Mac.getInstance("HmacSHA256");
            mac.init(keySpec);
            return android.util.Base64.encodeToString(
                    mac.doFinal(data.getBytes()), android.util.Base64.NO_WRAP);
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 拨号意图可用（原方法 e）：tel:123456。 */
    public static String dialIntentAvailable(Context context) {
        try {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(android.net.Uri.parse("tel:123456"));
            return intent.resolveActivity(context.getPackageManager()) != null
                    ? "1" : "0";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** 模拟定位开关（原方法 e0）：Settings.Secure mock_location。 */
    public static String mockLocationEnabled(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 23) {
                return "0";
            }
            String value = com.jingdong.sdk.baseinfo.BaseInfo
                    .getSecureSettingString("mock_location");
            return "0".equals(value) ? "0" : "1";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** 联系人选择意图（原方法 f）。 */
    public static String pickContactAvailable(Context context) {
        try {
            Intent intent = new Intent(Intent.ACTION_PICK,
                    android.net.Uri.parse("content://contacts/people"));
            return intent.resolveActivity(context.getPackageManager()) != null
                    ? "1" : "0";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** 音频查看意图（原方法 h）。 */
    public static String audioViewAvailable(Context context) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    android.net.Uri.withAppendedPath(
                            android.provider.MediaStore.Audio.Media.INTERNAL_CONTENT_URI,
                            "1"));
            return intent.resolveActivity(context.getPackageManager()) != null
                    ? "1" : "0";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** 浏览器意图（原方法 i）：http://www.baidu.com。 */
    public static String browserAvailable(Context context) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    android.net.Uri.parse("http://www.baidu.com"));
            return intent.resolveActivity(context.getPackageManager()) != null
                    ? "1" : "0";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** 网页搜索意图（原方法 j）。 */
    public static String webSearchAvailable(Context context) {
        try {
            Intent intent = new Intent(Intent.ACTION_WEB_SEARCH);
            intent.putExtra("query", "searchString");
            return intent.resolveActivity(context.getPackageManager()) != null
                    ? "1" : "0";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** 短信意图（原方法 k）。 */
    public static String smsViewAvailable(Context context) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.putExtra("sms_body", "The SMS text");
            intent.setType("vnd.android-dir/mms-sms");
            return intent.resolveActivity(context.getPackageManager()) != null
                    ? "1" : "0";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** 启动本地 Unix socket 服务（原方法 k0）：包名 socket，防多开。 */
    public static String startLocalServerSocket(Context context) {
        if (localServer != null) {
            return "0";
        }
        try {
            localServer = new java.net.LocalServerSocket(context.getPackageName());
            return "1";
        } catch (Throwable unused) {
            return "0";
        }
    }

    /** 地图意图（原方法 l）：geo:0,0?q=... */
    public static String geoIntentAvailable(Context context) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    android.net.Uri.parse("geo:0,0?q=1600+Amphitheatre+Parkway"));
            return intent.resolveActivity(context.getPackageManager()) != null
                    ? "1" : "0";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** busybox 可用（原方法 m）。 */
    public static String busyboxAvailable() {
        try {
            Runtime.getRuntime().exec("busybox");
            return "1";
        } catch (java.io.IOException unused) {
            return "0";
        }
    }

    /** 解析 /proc/net/tcp 行 → inode 集合（原方法 m0）。 */
    private static void parseProcNetTcp(String text, java.util.Set<Integer> result) {
        if (TextUtils.isEmpty(text)) {
            return;
        }
        for (String line : text.split("\n")) {
            try {
                String[] parts = line.trim().split("\\s+");
                if (parts.length > 9) {
                    result.add(Integer.valueOf(Integer.parseInt(parts[9])));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /** 类存在性串（原方法 n）：分号分隔类名 → "1"/"0" 串。 */
    public static String classesExist(String classes) {
        StringBuilder sb = new StringBuilder();
        for (String name : classes.split(";")) {
            try {
                Class.forName(name);
                sb.append("1");
            } catch (Throwable unused) {
                sb.append("0");
            }
        }
        return sb.toString();
    }

    /** 读文件行到集合（原方法 o）。 */
    private static void readLinesIntoSet(String path, java.util.Set<Integer> result) {
        File file = new File(path);
        if (!file.exists() || !file.canRead()) {
            return;
        }
        java.io.BufferedReader reader = null;
        try {
            reader = new java.io.BufferedReader(new java.io.FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                parseProcNetTcp(line, result);
            }
        } catch (Throwable unused) {
        } finally {
            com.jd.stat.common.utils.JdStatUtils.is(reader);
        }
    }

    /** 读文件字节（原方法 o0）。 */
    private static byte[] readBytes(String path) {
        try {
            java.io.FileInputStream input = new java.io.FileInputStream(path);
            try {
                byte[] buffer = new byte[input.available()];
                input.read(buffer);
                return buffer;
            } finally {
                input.close();
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 反射调用隐藏方法（原方法 p0）：Debug.isDebuggerConnected / TelephonyManager.*。 */
    public static void callHiddenMethods() {
        try {
            EnvironmentScanTask.getInstance().value0(Debug.class,
                    new String(android.util.Base64.decode(
                            "aXNEZWJ1Z2dlckNvbm5lY3RlZA", 0)), new Class[0]);
            EnvironmentScanTask.getInstance().value0(android.telephony.TelephonyManager.class,
                    new String(android.util.Base64.decode(
                            "Z2V0U2ltT3BlcmF0b3JOYW1l", 0)), new Class[0]);
        } catch (Throwable unused) {
        }
    }

    // ==================== 原方法名兼容层（第 3 期补全，别名 → 语义实现） ====================

    /** 原方法 C：APK 条目 CRC（别名）。 */
    public static String getAPKCRC(Context context, String entries) {
        return apkEntryCrcs(context, entries);
    }

    /** 原方法 K：/proc/net/tcp inode 列表（别名）。 */
    public static String getPROCNETTCPINODEList() {
        return tcpInodes();
    }

    /** 原方法 L：native 堆大小（别名）。 */
    public static String getNATIVE() {
        try {
            return android.os.Debug.getNativeHeapSize() + ","
                    + android.os.Debug.getNativeHeapAllocatedSize() + ","
                    + android.os.Debug.getNativeHeapFreeSize();
        } catch (Exception unused) {
            return "";
        }
    }

    /** 原方法 M：系统属性 JSON（别名）。 */
    public static String getJSON() {
        try {
            JSONObject json = new JSONObject();
            java.util.Properties properties = System.getProperties();
            for (String name : properties.stringPropertyNames()) {
                json.put(name, properties.getProperty(name));
            }
            return json.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 原方法 R：线程栈（别名）。 */
    public static String getThread() {
        return stackTraceString();
    }

    /** 原方法 X：音乐音量（别名）。 */
    public static int getCountByContext(Context context) {
        return musicVolume(context);
    }

    /** 原方法 Y：目录容量（别名）。 */
    public static long getDirectory(File file) {
        return dirSize(file);
    }

    /** 原方法 Z：存储容量（别名）。 */
    public static String put() {
        return storageSizes();
    }

    /** 原方法 b0：HMAC-SHA256（别名）。 */
    public static String b0(String data, String key) {
        return hmacSha256(data, key);
    }

    /** 原方法 e：拨号意图（别名）。 */
    public static String getValueByContext5(Context context) {
        return dialIntentAvailable(context);
    }

    /** 原方法 e0：模拟定位开关（别名）。 */
    public static String error0(Context context) {
        return mockLocationEnabled(context);
    }

    /** 原方法 f：联系人意图（别名）。 */
    public static String getValueByContext6(Context context) {
        return pickContactAvailable(context);
    }

    /** 原方法 h：音频查看意图（别名）。 */
    public static String getValueByContext7(Context context) {
        return audioViewAvailable(context);
    }

    /** 原方法 i：浏览器意图（别名）。 */
    public static String getValueByContext8(Context context) {
        return browserAvailable(context);
    }

    /** 原方法 j：网页搜索意图（别名）。 */
    public static String getValueByContext9(Context context) {
        return webSearchAvailable(context);
    }

    /** 原方法 k：短信意图（别名）。 */
    public static String getValueByContext10(Context context) {
        return smsViewAvailable(context);
    }

    /** 原方法 k0：本地 socket 占用（别名）。 */
    public static String k0(Context context) {
        return startLocalServerSocket(context);
    }

    /** 原方法 l：地图意图（别名）。 */
    public static String getValueByContext11(Context context) {
        return geoIntentAvailable(context);
    }

    /** 原方法 m：busybox（别名）。 */
    public static String getBUSYBOX() {
        return busyboxAvailable();
    }

    /** 原方法 n：类存在位串（别名，带分号）。 */
    public static String put2(String classes) {
        StringBuilder sb = new StringBuilder();
        for (String name : classes.split(";")) {
            try {
                Class.forName(name);
                sb.append("1;");
            } catch (ClassNotFoundException unused) {
                sb.append("0;");
            }
        }
        return sb.toString();
    }

    /** 原方法 o：读 /proc/net/tcp 行到集合（别名）。 */
    public static void readPROCNETTCP(String path, java.util.Set<Integer> result) {
        readLinesIntoSet(path, result);
    }

    /** 原方法 o0：读文件字节（别名）。 */
    public static byte[] o0(String path) {
        return readBytes(path);
    }

    /** 原方法 p0：反射隐藏方法（别名）。 */
    public static void p0() {
        callHiddenMethods();
    }

    /** /proc/net/tcp inode 列表（原方法 K 的实现）。 */
    public static String tcpInodes() {
        StringBuilder sb = new StringBuilder();
        java.util.HashSet<Integer> inodes = new java.util.HashSet<>();
        try {
            readLinesIntoSet("/proc/net/tcp", inodes);
            readLinesIntoSet("/proc/net/tcp6", inodes);
            for (Integer inode : inodes) {
                sb.append(inode);
                sb.append(",");
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }
}
