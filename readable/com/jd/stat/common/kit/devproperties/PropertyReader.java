package com.jd.stat.common.kit.devproperties;

import android.os.Build;
import android.text.TextUtils;
import java.util.List;

/**
 * 系统属性读取器（原混淆类 {@code com.jd.stat.common.kit.devproperties.PropertyReader}，71 行）。
 *
 * <p>直接读取 `/dev/__properties__` 属性区（绕过 SystemProperties 限制）：
 * <ul>
 *   <li>构造：SDK<28 → 读 "default_prop"；SDK≥28 → 读 "build_prop"；</li>
 *   <li>{@link #getGETPROPZParse(String)}：`getprop -Z <key>` 解析属性区名（第 3 段）；</li>
 *   <li>{@link #BootloaderPropertyDetector(String)}：取属性首个值（重新解析属性区）；</li>
 *   <li>{@link #PropertyAreaReader(String)}：取属性整数值。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24505/field24506、方法 a/BootloaderPropertyDetector/PropertyAreaReader 已语义化。
 */
public class PropertyReader {

    /** 属性区读取器（原 field24505）。 */
    private PropertyAreaReader areaReader;

    /** 当前属性区名（原 field24506）。 */
    private String areaName;

    public PropertyReader() {
        if (this.areaReader == null) {
            this.areaName = Build.VERSION.SDK_INT < 28 ? "default_prop" : "build_prop";
            this.areaReader = PropertyAreaReader.a(this.areaName);
        }
    }

    /** 从 getprop -Z 解析属性区（原静态方法 a）。 */
    public static String getGETPROPZParse(String property) {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                String output = com.jd.stat.common.utils.JdStatUtils.execCommand(
                        "getprop -Z " + property);
                if (!TextUtils.isEmpty(output)) {
                    String[] parts = output.split(":");
                    if (parts != null && parts.length == 4) {
                        return parts[2];
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    /** 取属性值（原方法 BootloaderPropertyDetector）。 */
    public String BootloaderPropertyDetector(String property) {
        if (TextUtils.isEmpty(property)) {
            return "";
        }
        String area = getGETPROPZParse(property);
        if (!TextUtils.isEmpty(area) && !area.equals(this.areaName)) {
            this.areaReader = PropertyAreaReader.a(area);
            this.areaName = area;
        }
        if (this.areaReader == null) {
            return "";
        }
        List<String> values = this.areaReader.a(property);
        return values.size() > 0 ? values.get(0) : "";
    }

    /** 取属性整数值（原方法 PropertyAreaReader）。 */
    public int PropertyAreaReader(String property) {
        if (TextUtils.isEmpty(property)) {
            return 0;
        }
        String area = getGETPROPZParse(property);
        if (!TextUtils.isEmpty(area) && !area.equals(this.areaName)) {
            this.areaReader = PropertyAreaReader.a(area);
            this.areaName = area;
        }
        if (this.areaReader == null) {
            return 0;
        }
        return this.areaReader.b(property);
    }
}
