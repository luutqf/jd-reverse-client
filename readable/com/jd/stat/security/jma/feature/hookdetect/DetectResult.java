package com.jd.stat.security.jma.feature.hookdetect;

import java.util.ArrayList;

/**
 * 检测结果（原混淆类 {@code com.jd.stat.security.jma.feature.hookdetect.DetectionResult}，33 行）。
 *
 * <p>Root/Hook 检测的中间结果：
 * <ul>
 *   <li>{@link #name}：检测项名称（如 "su"、"xposed"）；</li>
 *   <li>{@link #items}：命中列表（路径/包名/进程）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field25053/field25054、方法 RootDetectionConstants/HookCheckUtils 已语义化。
 */
public class DetectResult {

    /** 检测项名（原 field25053）。 */
    private String name = "";

    /** 命中列表（原 field25054）。 */
    private final ArrayList<String> items = new ArrayList<>();

    public String RootDetectionConstants() {
        return this.name;
    }

    public ArrayList<String> HookCheckUtils() {
        return this.items;
    }

    /** 添加命中（原方法 RootDetectionConstants）。 */
    public void RootDetectionConstants(String item) {
        if (item != null) {
            this.items.add(item);
        }
    }

    /** 设置名称（原方法 HookCheckUtils）。 */
    public void HookCheckUtils(String value) {
        if (value != null) {
            this.name = value;
        }
    }
}
