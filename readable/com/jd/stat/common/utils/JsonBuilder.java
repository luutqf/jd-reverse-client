package com.jd.stat.common.utils;

import org.json.JSONObject;

/**
 * JSON 构建器（原混淆类 {@code com.jd.stat.common.utils.JsonBuilder}，39 行）。
 *
 * <p>链式构建 JSONObject：
 * <ul>
 *   <li>{@link #CryptoUtils()}：重置为空 JSONObject；</li>
 *   <li>{@link #AesCipher(String,String)}：put 字符串（异常吞掉并记日志）；</li>
 *   <li>{@link #CollectionUtils()}/{@link #LazyLoader()} 等：其他类型 put；</li>
 *   <li>{@link #getJSONObject()}：返回 JSONObject。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24592、方法 AesCipher/CryptoUtils/CollectionUtils/LazyLoader/e 已语义化。
 */
public class JsonBuilder {

    /** 内部 JSON（原 field24592）。 */
    private JSONObject json;

    /** put 字符串（原方法 AesCipher）。 */
    public JsonBuilder AesCipher(String key, String value) {
        try {
            this.json.put(key, value);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JsonBuilder",
                    error.getMessage());
        }
        return this;
    }

    /** 重置（原方法 CryptoUtils）。 */
    public JsonBuilder CryptoUtils() {
        this.json = new JSONObject();
        return this;
    }

    /** put int（原方法 CollectionUtils）。 */
    public JsonBuilder CollectionUtils(String key, int value) {
        try {
            this.json.put(key, value);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JsonBuilder",
                    error.getMessage());
        }
        return this;
    }

    /** put long（原方法 LazyLoader）。 */
    public JsonBuilder LazyLoader(String key, long value) {
        try {
            this.json.put(key, value);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JsonBuilder",
                    error.getMessage());
        }
        return this;
    }

    /** 输出（原方法 e）。 */
    public JSONObject getJSONObject() {
        return this.json;
    }
}
