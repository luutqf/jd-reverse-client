package com.jd.stat.common.feature.alter;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * LSPatch 重打包检测（原混淆类 {@code com.jd.stat.common.feature.alter.LSPatchDetector}，141 行）。
 *
 * <p>检测 App 是否被 **LSPatch**（免 root 的 Xposed 方案）重打包：
 * <ol>
 *   <li>{@link #CdnStats()}：反射 PackageInfo.CREATOR 的 ClassLoader → 判断是否被替换
 *       （返回 3 位标记 "1xx"）；</li>
 *   <li>{@link #BluetoothUsbDeviceUtil(Context)}：检查包路径/sourceDir 是否含 `/lspatch/`，并扫描 APK zip 条目；</li>
 *   <li>加密类名常量（n.a 解密）：PackageInfo/LSPatch 相关。</li>
 * </ol>
 *
 * <p>返回值："0" 未检测到；"1" 检测到 LSPatch。
 *
 * <p>可读化说明：原字段 field24491/field24492、方法 CdnStats()/BluetoothUsbDeviceUtil(Context)/CdnStats(Context) 已语义化。
 */
public class LSPatchDetector {

    /** 加密类名 1（原 field24491[0]）。 */
    private static final String[] ENCRYPTED_CLASSES = {
            com.jd.stat.common.utils.HexXorDecryptor.a(
                    "5c43521d5d46435e4656551b5f42455245565b1f585645545f5e545754471d7d6663704543725a5e415a5d545b47775450455a414866474457",
                    "315"),
            com.jd.stat.common.utils.HexXorDecryptor.a(
                    "5c43521d5d46435e4656551b5f42455245565b1f595c505156431b7f62657241455f585652455c5c5f",
                    "315")
    };

    /** 加密类名 2（原 field24492）。 */
    private static final String LSPATCH_CLASS = com.jd.stat.common.utils.HexXorDecryptor.a(
            "57541b415e57451f545d55475c58511d49455c4250571f6d435e465655774158515454", "315");

    /** ClassLoader 替换检测（原方法 CdnStats）：返回 "1xx" 标记。 */
    private static String CdnStats() {
        String flag = "1";
        try {
            Field creatorField = PackageInfo.class.getField("CREATOR");
            creatorField.setAccessible(true);
            Object creator = creatorField.get(null);
            if (creator != null) {
                ClassLoader loader = creator.getClass().getClassLoader();
                ClassLoader systemLoader = ClassLoader.getSystemClassLoader();
                if (loader != null && systemLoader != null
                        && !"java.lang.BootClassLoader".equals(loader.getClass().getName())
                        && !systemLoader.getClass().getName()
                        .equals(loader.getClass().getName())) {
                    boolean part1 = CdnStats(loader);
                    boolean part2 = BluetoothUsbDeviceUtil(loader);
                    StringBuilder sb = new StringBuilder();
                    sb.append("1");
                    sb.append(part1 ? "1" : "0");
                    if (!part2) {
                        flag = "0";
                    }
                    sb.append(flag);
                    return sb.toString();
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.LSPatchUtil",
                    "checkLSPatchRepackage error : " + error2.getMessage());
        }
        return "000";
    }

    /** APK 路径/zip 检测（原方法 BluetoothUsbDeviceUtil）：含 /lspatch/ → "1"。 */
    private static String BluetoothUsbDeviceUtil(Context context) throws Throwable {
        String codePath = context.getApplicationContext().getPackageCodePath();
        if (!TextUtils.isEmpty(codePath) && codePath.contains("/lspatch/")) {
            return "1";
        }
        String sourceDir = context.getApplicationInfo().sourceDir;
        if (!TextUtils.isEmpty(codePath) && codePath.contains("/lspatch/")) {
            return "1";
        }
        if (TextUtils.isEmpty(codePath) && TextUtils.isEmpty(sourceDir)) {
            return "0";
        }
        ZipFile zip = new ZipFile(codePath);
        try {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                if (entries.nextElement().getName().contains("/lspatch/")) {
                    return "1";
                }
            }
        } finally {
            try {
                zip.close();
            } catch (Exception unused) {
            }
        }
        return "0";
    }

    /** 对外检测（原方法 CdnStats(Context)）。 */
    public static String CdnStats(Context context) {
        try {
            String marker = CdnStats();
            if (!"000".equals(marker)) {
                return marker;
            }
            return BluetoothUsbDeviceUtil(context);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.LSPatchUtil", error2);
            return "InputMethodUtil";
        }
    }

    /** ClassLoader 加载 LSPatch 类（原方法 BluetoothUsbDeviceUtil(ClassLoader)）。 */
    private static boolean BluetoothUsbDeviceUtil(ClassLoader loader) {
        try {
            return loader.loadClass(LSPATCH_CLASS) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** ClassLoader 加载加密类（原方法 CdnStats(ClassLoader)）。 */
    private static boolean CdnStats(ClassLoader loader) {
        for (String className : ENCRYPTED_CLASSES) {
            try {
                if (loader.loadClass(className) != null) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
