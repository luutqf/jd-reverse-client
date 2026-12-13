package com.jd.security.jdguard.fingerprint;

import android.content.Context;
import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.jdattract.JdAttractCode;
import com.jingdong.sdk.baseinfo.BaseInfo;
import qs.i;
import com.jd.security.jdguard.scene.StatisSceneConfig;

/**
 * JDG 设备指纹采集器（原混淆类 {@code at.a}，继承 {@code ys.a}）。
 *
 * <p><b>这是 101 签名入参 [1]「设备指纹」的生成器</b>。
 *
 * <p>输出格式：8 个类别用 `§§` 分隔，类别内字段用 `|` 分隔，缺失值用 `-`：
 * <pre>
 * hwp §§ hws §§ hwe §§ eei §§ usra §§ envi §§ plfm §§ lcti
 * </pre>
 *
 * <h3>类别与字段表（逆向还原）</h3>
 * <table border="1">
 *   <tr><th>类别</th><th>开关 key</th><th>字段（按顺序）</th><th>BaseInfo 取值</th></tr>
 *   <tr><td>hwp</td><td>hwp</td><td>bd, _, dpn, _, dmf, dm, av, asv, _, _, hn, ot, _, abis, _, blv, _</td>
 *       <td>board / deviceProductName / deviceManufacture / deviceModel /
 *           androidVersion / androidSDKVersion / hardwareName / osVersionType /
 *           deviceSuppportedABIs[0] / bootloaderVersion</td></tr>
 *   <tr><td>hws</td><td>hws</td><td>isr, igps</td>
 *       <td>isStorageRemovable / isGPSAvailable（0/1）</td></tr>
 *   <tr><td>hwe</td><td>hwe</td><td>cno, cnm, cmxf, _, cmif, ccrf, mts, mas, rs, dst, dpi, _, _, _, dpm, _</td>
 *       <td>CPUSerialNo / CPUNum / CPUMaxFreq / CpuMinFreq / CpuCurFreq /
 *           MemTotalSize / MemAvailSize / RomSize / Density / DensityDpi / DisplayMetrics</td></tr>
 *   <tr><td>eei</td><td>eei</td><td>sdid, exsz</td>
 *       <td>SDCardId / ExternalStorageSize</td></tr>
 *   <tr><td>usra</td><td>usra</td><td>_, _, fnts, _</td>
 *       <td>c.a(context)（字体缩放/密度）</td></tr>
 *   <tr><td>envi</td><td>envi</td><td>nfc, blta, blte, _, neti, _, _, _, qemu, tmz, lang</td>
 *       <td>isNFCEnabled / isBluetoothAvailabel / d.a（蓝牙地址）/ getNetworkTypeInt /
 *           isQEmuDriverFile / c.d（时区）/ c.c（语言）</td></tr>
 *   <tr><td>plfm</td><td>plfm</td><td>romn, _, _, apfi, aplu</td>
 *       <td>getRomName / getAppFirstInstallTime / getAppLastUpdateTime</td></tr>
 *   <tr><td>lcti</td><td>lcti</td><td>_, neto, _, _, _, _, _</td>
 *       <td>getNetworkOperator</td></tr>
 * </table>
 *
 * <p>每个字段由 {@code eVar.l(类别, 字段key)} 开关控制（设备信息采集配置），
 * 类别由 {@code eVar.k(类别)} 总开关控制；关闭时整段填 `-`。
 * 最终把 `unknown` 与 NULL_VALUE 统一替换为 `-`。
 *
 * <p>可读化说明：原方法 K/L/M/N/O/Q/R/S 已按类别重命名，H/I/J/v/D/E/y 语义化。
 */
public class DeviceFingerprintCollector extends ys.a {

    /** 单例（原字段 f1245m）。 */
    private static DeviceFingerprintCollector instance;

    /** 空值占位（原方法 I）。 */
    private static String nullValue(int categoryIndex) {
        return TNConstants.NULL_VALUE;
    }

    /** 空/unknown → NULL_VALUE（原方法 J）。 */
    private static String normalize(String value) {
        return (TextUtils.isEmpty(value) || TextUtils.equals(value, "unknown"))
                ? TNConstants.NULL_VALUE : value;
    }

    /** 类别 envi：环境信息（原方法 K）。 */
    private void collectEnvironment(Context context, us.e config, qs.a deviceInfo, StringBuilder out) {
        StringBuilder sb = new StringBuilder();
        try {
            if (!config.k("envi")) {
                throw new Exception("envi sw off");
            }
            boolean nfc = config.l("envi", "nfc");
            String lang = TNConstants.NULL_VALUE;
            sb.append(nfc ? Integer.valueOf(boolToInt(BaseInfo.isNFCEnabled(context))) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("envi", "blta") ? Integer.valueOf(boolToInt(BaseInfo.isBluetoothAvailabel())) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("envi", "blte") ? normalize(d.a(context)) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("envi", "neti") ? Integer.valueOf(BaseInfo.getNetworkTypeInt()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("envi", "qemu") ? Integer.valueOf(boolToInt(BaseInfo.isQEmuDriverFile())) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("envi", "tmz") ? c.d() : TNConstants.NULL_VALUE);
            sb.append("|");
            if (config.l("envi", "lang")) {
                lang = c.c(context);
            }
            sb.append(lang);
            String text = sb.toString();
            if (text.contains("§")) {
                text = text.replace("§", JdAttractCode.BusinessCode.X);
            }
            out.append(text);
        } catch (Throwable unused) {
            out.append(nullValue(11));
        }
    }

    /** 类别 eei：外部存储（原方法 L）。 */
    private void collectExternalStorage(Context context, us.e config, qs.a deviceInfo, StringBuilder out) {
        StringBuilder sb = new StringBuilder();
        try {
            if (!config.k("eei")) {
                throw new Exception("eei sw off");
            }
            boolean sdid = config.l("eei", "sdid");
            Object size = TNConstants.NULL_VALUE;
            sb.append(sdid ? normalize(BaseInfo.getSDCardId()) : TNConstants.NULL_VALUE);
            sb.append("|");
            if (config.l("eei", "exsz")) {
                size = Long.valueOf(BaseInfo.getExternalStorageSize());
            }
            sb.append(size);
            out.append(sb);
        } catch (Throwable unused) {
            out.append(nullValue(2));
        }
    }

    /** 类别 hwe：硬件环境（原方法 M）。 */
    private void collectHardwareEnv(Context context, us.e config, qs.a deviceInfo, StringBuilder out) {
        StringBuilder sb = new StringBuilder();
        try {
            if (!config.k("hwe")) {
                throw new Exception("hwe sw off");
            }
            sb.append(config.l("hwe", "cno") ? normalize(BaseInfo.getCPUSerialNo()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwe", "cnm") ? normalize(BaseInfo.getCPUNum()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwe", "cmxf") ? normalize(BaseInfo.getCPUMaxFreq()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwe", "cmif") ? normalize(BaseInfo.getCpuMinFreq()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwe", "ccrf") ? normalize(BaseInfo.getCpuCurFreq()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwe", "mts") ? Long.valueOf(BaseInfo.getMemTotalSize()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwe", "mas") ? Long.valueOf(BaseInfo.getMemAvailSize()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwe", "rs") ? Long.valueOf(BaseInfo.getRomSize()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwe", "dst") ? Float.valueOf(BaseInfo.getDensity()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwe", TNConstants.ENV_DPI) ? BaseInfo.getDensityDpi() : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwe", "dpm") ? BaseInfo.getDisplayMetrics() : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            out.append(sb);
        } catch (Throwable unused) {
            out.append(nullValue(17));
        }
    }

    /** 类别 hwp：硬件平台（原方法 N）。 */
    private void collectHardwarePlatform(Context context, us.e config, qs.a deviceInfo, StringBuilder out) {
        String abi;
        StringBuilder sb = new StringBuilder();
        try {
            if (!config.k("hwp")) {
                throw new Exception("hwp sw off");
            }
            sb.append(config.l("hwp", "bd") ? normalize(BaseInfo.getBoard()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwp", "dpn") ? normalize(BaseInfo.getDeviceProductName()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwp", "dmf") ? normalize(BaseInfo.getDeviceManufacture()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwp", "dm") ? normalize(BaseInfo.getDeviceModel()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwp", "av") ? normalize(BaseInfo.getAndroidVersion()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwp", "asv") ? Integer.valueOf(BaseInfo.getAndroidSDKVersion()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwp", "hn") ? normalize(BaseInfo.getHardwareName()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwp", "ot") ? normalize(BaseInfo.getOSVersionType()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            if (config.l("hwp", "abis")) {
                String[] abis = BaseInfo.getDeviceSuppportedABIs();
                abi = abis.length == 0 ? TNConstants.NULL_VALUE : abis[0];
            } else {
                abi = TNConstants.NULL_VALUE;
            }
            sb.append(abi);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("hwp", "blv") ? normalize(BaseInfo.getBootloaderVersion()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            out.append(sb);
        } catch (Throwable unused) {
            out.append(nullValue(17));
        }
    }

    /** 类别 hws：硬件状态（原方法 O）。 */
    private void collectHardwareStatus(Context context, us.e config, qs.a deviceInfo, StringBuilder out) {
        StringBuilder sb = new StringBuilder();
        try {
            if (!config.k("hws")) {
                throw new Exception("hws sw off");
            }
            boolean removable = config.l("hws", "isr");
            Object gps = TNConstants.NULL_VALUE;
            sb.append(removable ? Integer.valueOf(boolToInt(BaseInfo.isStorageRemovable())) : TNConstants.NULL_VALUE);
            sb.append("|");
            if (config.l("hws", "igps")) {
                gps = Integer.valueOf(boolToInt(BaseInfo.isGPSAvailable()));
            }
            sb.append(gps);
            out.append(sb);
        } catch (Throwable unused) {
            out.append(nullValue(2));
        }
    }

    /** 类别 lcti：运营商信息（原方法 Q）。 */
    private void collectCarrierInfo(Context context, us.e config, qs.a deviceInfo, StringBuilder out) {
        StringBuilder sb = new StringBuilder();
        try {
            if (!config.k("lcti")) {
                throw new Exception("lcti sw off");
            }
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("lcti", "neto") ? normalize(BaseInfo.getNetworkOperator(context)) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            out.append(sb);
        } catch (Throwable unused) {
            out.append(nullValue(7));
        }
    }

    /** 类别 plfm：平台信息（原方法 R）。 */
    private void collectPlatform(Context context, us.e config, qs.a deviceInfo, StringBuilder out) {
        StringBuilder sb = new StringBuilder();
        try {
            if (!config.k("plfm")) {
                throw new Exception("plfm sw off");
            }
            boolean romn = config.l("plfm", "romn");
            Object updateTime = TNConstants.NULL_VALUE;
            sb.append(romn ? normalize(BaseInfo.getRomName()) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("plfm", "apfi") ? Long.valueOf(BaseInfo.getAppFirstInstallTime()) : TNConstants.NULL_VALUE);
            sb.append("|");
            if (config.l("plfm", "aplu")) {
                updateTime = Long.valueOf(BaseInfo.getAppLastUpdateTime());
            }
            sb.append(updateTime);
            out.append(sb);
        } catch (Throwable unused) {
            out.append(nullValue(5));
        }
    }

    /** 类别 usra：用户环境（字体缩放等）（原方法 S）。 */
    private void collectUserArena(Context context, us.e config, qs.a deviceInfo, StringBuilder out) {
        StringBuilder sb = new StringBuilder();
        try {
            if (!config.k("usra")) {
                throw new Exception("usra sw off");
            }
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(config.l("usra", "fnts") ? Float.valueOf(c.a(context)) : TNConstants.NULL_VALUE);
            sb.append("|");
            sb.append(TNConstants.NULL_VALUE);
            out.append(sb);
        } catch (Throwable unused) {
            out.append(nullValue(4));
        }
    }

    /** 结果转字符串（原方法 D）。 */
    @Override
    protected String getResult(Object obj) {
        return obj != null ? ((StringBuilder) obj).toString() : null;
    }

    /** 创建结果容器（原方法 E）。 */
    @Override
    protected Object getResult2() {
        return new StringBuilder();
    }

    /** 降级占位指纹（原方法 v）：8 组空值。 */
    @Override
    public String getValue() {
        return "-§§-§§-§§-§§-§§-§§-§§-";
    }

    /** 采集 8 类设备信息并按 §§ 拼接（原方法 y）。 */
    @Override
    protected void get8By(Context context, i config, qs.a deviceInfo, Object result) {
        if (result != null && (result instanceof StringBuilder)) {
            StringBuilder sb = new StringBuilder();
            us.e error = (us.e) config;
            collectHardwarePlatform(context, error, deviceInfo, sb);
            sb.append("§§");
            collectHardwareStatus(context, error, deviceInfo, sb);
            sb.append("§§");
            collectHardwareEnv(context, error, deviceInfo, sb);
            sb.append("§§");
            collectExternalStorage(context, error, deviceInfo, sb);
            sb.append("§§");
            collectUserArena(context, error, deviceInfo, sb);
            sb.append("§§");
            collectEnvironment(context, error, deviceInfo, sb);
            sb.append("§§");
            collectPlatform(context, error, deviceInfo, sb);
            sb.append("§§");
            collectCarrierInfo(context, error, deviceInfo, sb);
            ((StringBuilder) result).append(sb.toString()
                    .replaceAll(TNConstants.NULL_VALUE, "-")
                    .replaceAll("unknown", "-"));
        }
    }

    /** 布尔 → 0/1（原方法 H）。 */
    private static int boolToInt(boolean value) {
        return value ? 1 : 0;
    }

    /** 获取单例（原方法 P）。 */
    public static DeviceFingerprintCollector getInstance() {
        if (instance == null) {
            synchronized (DeviceFingerprintCollector.class) {
                try {
                    if (instance == null) {
                        instance = new DeviceFingerprintCollector();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }
}
