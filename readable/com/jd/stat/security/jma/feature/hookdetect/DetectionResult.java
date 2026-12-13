package com.jd.stat.security.jma.feature.hookdetect;

import java.util.ArrayList;

/**
 * 检测结果（原混淆类 {@code com.jd.stat.security.jma.feature.hookdetect.DetectionResult}）。
 *
 * <p>字段：
 * <ul>
 *   <li>{@link #message}：检测结论字符串；</li>
 *   <li>{@link #hits}：命中的包名/路径列表。</li>
 * </ul>

 * <p><HookCheckUtils>版本说明</HookCheckUtils>：本文件为第 134 号早期语义化版本（原类 hookdetect.c），
 * 最新/完整版见 {@code readable/com/jd/stat/security/jma/feature/hookdetect/DetectResult.java}（#364）。
 */
public class DetectionResult {

    /** 结论（原 field25053）。 */
    private String message = "";

    /** 命中列表（原 field25054）。 */
    private ArrayList<String> hits = new ArrayList<>();

    /** 结论（原方法 RootDetectionConstants()）。 */
    public String RootDetectionConstants() {
        return this.message;
    }

    /** 命中列表（原方法 HookCheckUtils()）。 */
    public ArrayList<String> HookCheckUtils() {
        return this.hits;
    }

    /** 添加命中项（原方法 RootDetectionConstants(String)）。 */
    public void RootDetectionConstants(String hit) {
        if (hit != null) {
            this.hits.add(hit);
        }
    }

    /** 设置结论（原方法 HookCheckUtils(String)）。 */
    public void HookCheckUtils(String message) {
        if (message != null) {
            this.message = message;
        }
    }
}
