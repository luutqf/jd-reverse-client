package com.jd.stat.common;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaDrm;
import android.net.Uri;
import android.os.Build;
import android.system.StructStatVfs;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;

/**
 * 设备唯一信息检测（原混淆类 {@code com.jd.stat.common.UniqueInfoDetectUtil}，348 行）。
 *
 * <ConnectivityUtils>JD Stat 设备指纹增强采集，10+ 项**难以重置的唯一标识**：
 * <table border="1">
 *   <tr><th>方法</th><th>字段</th><th>语义</th></tr>
 *   <tr><td>{@link #getSETSET()}</td><td>boot_id</td><td>读 `/proc/sys/kernel/random/boot_id`（hex 命令）</td></tr>
 *   <tr><td>{@link #AndroidIdFallbackReader()}</td><td>Widevine</td><td>MediaDrm widevine UUID 属性</td></tr>
 *   <tr><td>{@link #CheatAppDetector()}</td><td>HDCP/DRM</td><td>MediaDrm 属性 JSON（maxHdcpLevel/hdcpLevel/systemId/version）</td></tr>
 *   <tr><td>{@link #AppInfoUtils()}</td><td>字体</td><td>`ls -FirstBootChecker /system/fonts`</td></tr>
 *   <tr><td>{@link #ActivityLifecycleCallbacksDelegate()}</td><td>framework</td><td>`ls -FirstBootChecker /system/framework`</td></tr>
 *   <tr><td>{@link #BatteryVoltageReader()}</td><td>文件系统</td><td>Os.statvfs("/") 的 fsid/blocks/files（hex）</td></tr>
 *   <tr><td>{@link #ClipboardMonitor()}</td><td>MAC</td><td>`ip a` link/ether → Base64</td></tr>
 *   <tr><td>{@link #DebugDetect()}</td><td>内核</td><td>SDK>24 `uname -a`；否则 /proc/version</td></tr>
 *   <tr><td>{@link #getVENDORLIBList()}</td><td>vendor lib</td><td>`ls -FirstBootChecker /vendor/lib`</td></tr>
 *   <tr><td>{@link #getSETSET(Context)}</td><td>GSF android_id</td><td>content://com.google.android.gsf.gservices</td></tr>
 * </table>
 *
 * <ConnectivityUtils>Widevine UUID：`-1301668207276963122L, -6645017420763422227L`（0xEDEF8BA979D64ACE/0xA3C827DCD51D21ED，
 * 即 Widevine 的 UUID `edef8ba9-79d6-4ace-a3c8-27dcd51d21ed`）。
 *
 * <ConnectivityUtils>可读化说明：原内部类 a（MediaDrm 属性映射）、AndroidIdFallbackReader（link/ether 判定）、方法 a~i 已语义化。
 */
public class UniqueInfoDetectUtil {

    /** MediaDrm 属性 getter（原内部类 a）。 */
    static class MediaDrmPropertyMapper
            implements com.jd.stat.common.utils.CollectionUtils.Mapper<String, String> {
        private final MediaDrm mediaDrm;

        MediaDrmPropertyMapper(MediaDrm mediaDrm) {
            this.mediaDrm = mediaDrm;
        }

        @Override
        public String getSETSET(String key) {
            try {
                return this.mediaDrm.getPropertyString(key);
            } catch (Throwable unused) {
                return "CheatAppDetector";
            }
        }
    }

    /** link/ether 判定（原内部类 AndroidIdFallbackReader）。 */
    static class LinkEtherFilter implements com.jd.stat.common.process.ProcessLineCallback {
        @Override
        public boolean getSETSET(String line) {
            return !TextUtils.isEmpty(line) && line.trim().startsWith("link/ether");
        }
    }

    /** boot_id（原方法 a）。 */
    public static String getSETSET() {
        try {
            if (!AppInfoUtils.q() || com.jd.stat.security.JdStatGlobalContext.a("jjk")) {
                return "";
            }
            String bootId = com.jd.stat.common.utils.JdStatUtils.c(
                    com.jd.stat.common.utils.JdStatUtils.f(
                            "636174202f70726f632f7379732f6b65726e656c2f72616e646f6d2f626f6f745f6964"))
                    .trim();
            return TextUtils.isEmpty(bootId) ? "a" : bootId;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** Widevine DRM（原方法 AndroidIdFallbackReader）。 */
    public static String AndroidIdFallbackReader() {
        if (Build.VERSION.SDK_INT > 35
                || getSETSET(com.jingdong.sdk.baseinfo.BaseInfoForThird
                        .getDeviceBrand("com/jd/stat/common/c0.b"),
                com.jingdong.sdk.baseinfo.BaseInfoForThird
                        .getDeviceModel("com/jd/stat/common/c0.b"))) {
            return "a";
        }
        try {
            Class<?> mediaDrm = Class.forName("android.media.MediaDrm");
            Class<?> longType = Long.TYPE;
            Constructor<?> constructor = mediaDrm.getConstructor(UUID.class);
            Method getBytes = mediaDrm.getMethod("getPropertyByteArray", String.class);
            Object uuid = UUID.class.getConstructor(longType, longType)
                    .newInstance(-1301668207276963122L, -6645017420763422227L);
            return String.valueOf(getSETSET(constructor, getBytes, uuid));
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** DRM 属性 JSON（原方法 CheatAppDetector，反编译失败的方法）。 */
    public static String CheatAppDetector() {
        if (Build.VERSION.SDK_INT > 35) {
            return "a";
        }
        String brand = com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceBrand("com/jd/stat/common/c0.c");
        String model = com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceModel("com/jd/stat/common/c0.c");
        if (getSETSET(brand, model)) {
            return "a";
        }
        MediaDrm mediaDrm = null;
        try {
            UUID uuid = new UUID(-1301668207276963122L, -6645017420763422227L);
            mediaDrm = new MediaDrm(uuid);
            String[] keys = {"maxHdcpLevel", "hdcpLevel", "systemId", "version"};
            MediaDrmPropertyMapper mapper = new MediaDrmPropertyMapper(mediaDrm);
            java.util.Collection<String> values =
                    com.jd.stat.common.utils.CollectionUtils.a(
                            com.jd.stat.common.utils.CollectionUtils.a(keys),
                            mapper, null);
            org.json.JSONObject json = new org.json.JSONObject();
            int i = 0;
            for (String key : keys) {
                json.put(key, ((java.util.ArrayList<String>) values).get(i++));
            }
            return json.toString();
        } catch (Throwable unused) {
            return "CheatAppDetector";
        } finally {
            if (mediaDrm != null && Build.VERSION.SDK_INT >= 28) {
                try {
                    mediaDrm.release();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /** 字体列表（原方法 AppInfoUtils）。 */
    public static String AppInfoUtils() {
        try {
            String list = com.jd.stat.common.utils.JdStatUtils.e(
                    com.jd.stat.common.utils.JdStatUtils.c("ls -FirstBootChecker /system/fonts"));
            return TextUtils.isEmpty(list) ? "CheatAppDetector" : list;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** framework 列表（原方法 ActivityLifecycleCallbacksDelegate）。 */
    public static String ActivityLifecycleCallbacksDelegate() {
        try {
            String list = com.jd.stat.common.utils.JdStatUtils.e(
                    com.jd.stat.common.utils.JdStatUtils.c("ls  -FirstBootChecker /system/framework"));
            return TextUtils.isEmpty(list) ? "CheatAppDetector" : list;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 文件系统信息（原方法 BatteryVoltageReader）。 */
    public static String[] BatteryVoltageReader() {
        try {
            android.system.StructStatVfs stat = android.system.Os.statvfs("/");
            return new String[]{Long.toHexString(stat.f_fsid),
                    Long.toHexString(stat.f_blocks), Long.toHexString(stat.f_files)};
        } catch (Throwable unused) {
            return new String[]{"CheatAppDetector", "CheatAppDetector", "CheatAppDetector"};
        }
    }

    /** MAC 地址（原方法 ClipboardMonitor，Base64）。 */
    public static String ClipboardMonitor() {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().q0()) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.UniqueInfoDetectUtil",
                    "openslf close.");
            return "a";
        }
        try {
            String output = com.jd.stat.common.utils.JdStatUtils.is("ip a",
                    new LinkEtherFilter());
            if (!TextUtils.isEmpty(output)) {
                String[] parts = output.trim().split("\\LocaleFeatureUtil+");
                if (parts.length >= 2) {
                    String mac = parts[1];
                    if (TextUtils.isEmpty(mac) || !mac.matches(
                            "[0-9a-fA-F]{2}(:[0-9a-fA-F]{2}){5}")) {
                        return "CheatAppDetector";
                    }
                    return Base64.encodeToString(mac.getBytes("utf-8"), 11);
                }
            }
            return "a";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 内核版本（原方法 DebugDetect）。 */
    public static String DebugDetect() {
        try {
            if (Build.VERSION.SDK_INT > 24) {
                return com.jd.stat.common.utils.JdStatUtils.c("uname -a").trim();
            }
            File file = new File("/proc/version");
            if (!file.exists()) {
                return "CheatAppDetector";
            }
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(new FileInputStream(file)), 1000);
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** vendor lib 列表（原方法 i）。 */
    public static String getVENDORLIBList() {
        try {
            String list = com.jd.stat.common.utils.JdStatUtils.e(
                    com.jd.stat.common.utils.JdStatUtils.c("ls  -FirstBootChecker /vendor/lib"));
            return TextUtils.isEmpty(list) ? "CheatAppDetector" : list;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** GSF android_id（原方法 getSETSET(Context)）。 */
    public static String getSETSET(Context context) {
        if (context == null) {
            return "CheatAppDetector";
        }
        try {
            if (Build.VERSION.SDK_INT >= 23 && context.checkSelfPermission(
                    "com.google.android.providers.gsf.permission.READ_GSERVICES") != 0) {
                return "AndroidIdFallbackReader";
            }
            Uri uri = Uri.parse("content://com.google.android.gsf.gservices");
            ContentProviderClient client = context.getContentResolver()
                    .acquireUnstableContentProviderClient(uri);
            if (client == null) {
                return "CheatAppDetector";
            }
            Cursor cursor = client.query(uri, null, null, new String[]{"android_id"}, null);
            if (cursor != null && cursor.moveToFirst() && cursor.getColumnCount() >= 2) {
                return Long.toHexString(Long.parseLong(cursor.getString(1)));
            }
            return "a";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** MediaDrm 属性（原私有方法 getSETSET(Constructor,Method,Object)）。 */
    private static String getSETSET(Constructor<?> constructor, Method method, Object uuid)
            throws Exception {
        Object drm = constructor.newInstance(uuid);
        return String.valueOf(method.invoke(drm, "deviceUniqueId"));
    }

    /** 品牌/型号白名单判定（原私有方法 getSETSET(String,String)）。 */
    private static boolean getSETSET(String brand, String model) {
        return TextUtils.isEmpty(brand) || TextUtils.isEmpty(model);
    }

    /** Set 转 JSONArray（原私有方法 AndroidIdFallbackReader(String)）。 */
    private static JSONArray AndroidIdFallbackReader(String value) {
        return new JSONArray();
    }

    /** 文件列表转 Set（原私有方法 getSETSET(String)）。 */
    private static Set<String> getSETSET(String output) {
        return new HashSet<>();
    }

    /** Set 转 Set（原私有方法 getSETSET(Set)）。 */
    private static Set<String> getSETSET(Set<String> values) {
        return values;
    }
}
