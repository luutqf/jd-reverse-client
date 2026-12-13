package com.jingdong.common.network;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;

/**
 * 全局请求头缓存（原混淆类 {@code com.jingdong.common.network.JDGlobalHeadersMemCache}，63 行）。
 *
 * <p>缓存网络层全局 Token（`X-API-Lcs`），单例：
 * <ul>
 *   <li>{@link #getInstance()}：单例；</li>
 *   <li>{@link #getGlobalToken()}：读取全局 Token（`xApiLcs` 配置为 "0" 时返回 null 表示禁用）；</li>
 *   <li>{@link #handleApiLcsHeader(Map)}：从响应头 Map 中提取 `X-API-Lcs` 并缓存
 *       （配置禁用/头为空则忽略）。</li>
 * </ul>
 *
 * <p>用途：京东网络层在部分请求后下发 LCS（登录态/风控相关）Token，后续请求作为全局头复用。
 */
public class JDGlobalHeadersMemCache {

    /** 单例（原 INSTANCE）。 */
    private static final JDGlobalHeadersMemCache INSTANCE = new JDGlobalHeadersMemCache();

    /** 全局 Token（原 globalToken）。 */
    private String globalToken;

    private JDGlobalHeadersMemCache() {
    }

    /** 单例（原方法 getInstance）。 */
    public static JDGlobalHeadersMemCache getInstance() {
        return INSTANCE;
    }

    /**
     * 读取全局 Token（原方法 getGlobalToken）：
     * 配置 `xApiLcs` 为 "0" → 禁用返回 null；否则返回缓存值。
     */
    public String getGlobalToken() {
        if (TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl()
                .getDataFromMobileConfig("xApiLcs", "1"), "0")) {
            return null;
        }
        return this.globalToken;
    }

    /**
     * 处理响应头中的 LCS Token（原方法 handleApiLcsHeader）：
     * <pre>
     * map 空 或 xApiLcs 配置为 "0" → 忽略
     * 遍历 entry 找 X-API-Lcs（忽略大小写）
     * 值非空 → globalToken = value
     * </pre>
     */
    public void handleApiLcsHeader(Map<String, String> headers) {
        if (headers == null || headers.isEmpty()
                || TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl()
                .getDataFromMobileConfig("xApiLcs", "1"), "0")) {
            return;
        }
        String value = null;
        Iterator<Map.Entry<String, String>> it = headers.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                value = null;
                break;
            }
            Map.Entry<String, String> entry = it.next();
            if ("X-API-Lcs".equalsIgnoreCase(entry.getKey())) {
                value = entry.getValue();
                break;
            }
        }
        if (TextUtils.isEmpty(value)) {
            return;
        }
        this.globalToken = value;
    }
}
