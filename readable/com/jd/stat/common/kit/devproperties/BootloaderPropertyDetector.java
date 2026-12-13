package com.jd.stat.common.kit.devproperties;

import android.os.Build;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;

/**
 * Bootloader/验证启动检测（原混淆类 {@code com.jd.stat.common.kit.devproperties.BootloaderPropertyDetector}，78 行）。
 *
 * <p>读取 bootloader 属性判断设备解锁状态（结果为标志位组合，字符串化返回）：
 * <ul>
 *   <li>{@link #PropertyReader()}：`ro.boot.verifiedbootstate` / `ro.boot.vbmeta.device_state`
 *     状态位：1=vbmeta 缺失、2=orange/unlocked、4=yellow、8=Riru、16=多值；</li>
 *   <li>{@link #getNATIVEBRIDGE()}：`ro.dalvik.vm.native.bridge` 含 `libriruloader.so` → 位 8；</li>
 *   <li>{@link #PropertyAreaReader()}：返回 PropertyReader() | getNATIVEBRIDGE() 的字符串（异常 "PropertyAreaReader"）；</li>
 *   <li>{@link #PropertyReader(String)}：读属性区（getprop -Z，SDK≥24）。</li>
 * </ul>
 *
 * <p>可读化说明：原方法 PropertyReader()/getNATIVEBRIDGE()/PropertyAreaReader()/PropertyReader(String) 已语义化。
 */
public class BootloaderPropertyDetector {

    /** verifiedbootstate 检测（原私有方法 PropertyReader）。 */
    private static int PropertyReader() {
        String area = PropertyReader("ro.boot.verifiedbootstate");
        PropertyAreaReader reader = TextUtils.isEmpty(area)
                ? PropertyAreaReader.a("bootloader_prop", "exported2_default_prop",
                "default_prop")
                : PropertyAreaReader.a(area);
        if (reader == null) {
            return 0;
        }
        List<String> states = reader.a("ro.boot.verifiedbootstate");
        int flags = states.size() > 1 ? 16 : 0;
        for (String state : states) {
            if ("orange".equals(state)) {
                flags = (flags | 2) & (-5);
            } else if ("yellow".equals(state) && (flags & 2) == 0) {
                flags |= 4;
            }
        }
        List<String> deviceStates = reader.a("ro.boot.vbmeta.device_state");
        if (deviceStates.size() == 0) {
            com.jd.stat.common.utils.JdStatLogger.a(
                    "detectBootloaderProperties ro.boot.vbmeta.device_state is null!");
            flags |= 1;
        }
        if (deviceStates.size() > 1) {
            flags |= 16;
        }
        for (String deviceState : deviceStates) {
            if ("unlocked".equals(deviceState)) {
                return (flags | 2) & (-5);
            }
        }
        return flags;
    }

    /** native bridge 检测（原私有方法 b）：libriruloader.so → 位 8。 */
    private static int getNATIVEBRIDGE() {
        String area = PropertyReader("ro.dalvik.vm.native.bridge");
        PropertyAreaReader reader = TextUtils.isEmpty(area)
                ? PropertyAreaReader.a("dalvik_config_prop", "exported_dalvik_prop",
                "dalvik_prop")
                : PropertyAreaReader.a(area);
        if (reader == null) {
            return 0;
        }
        List<String> values = reader.a("ro.dalvik.vm.native.bridge");
        int flags = values.size() > 1 ? 16 : 0;
        for (String value : values) {
            if ("libriruloader.so".equals(value)) {
                return flags | 8;
            }
        }
        return flags;
    }

    /** 检测结果（原方法 PropertyAreaReader）。 */
    public static String PropertyAreaReader() {
        try {
            return String.valueOf(PropertyReader() | getNATIVEBRIDGE());
        } catch (Throwable unused) {
            return "PropertyAreaReader";
        }
    }

    /** 读属性区（原方法 PropertyReader(String)）。 */
    public static String PropertyReader(String property) {
        if (Build.VERSION.SDK_INT < 24) {
            return "";
        }
        String output = com.jd.stat.common.utils.JdStatUtils.d("getprop -Z " + property);
        return (TextUtils.isEmpty(output)) ? ""
                : (output.split(":").length == 4 ? output.split(":")[2] : "");
    }
}
