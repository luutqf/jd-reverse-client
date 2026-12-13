package com.jingdong.common.utils;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/ConfigValueManager.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_COLOR`、`KEY_FONT_SIZE`、`KEY_RADIUS`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getConfigMap</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getValueFromLevel2Map</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>parseJson</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>parseJsonObject</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>processLevel2Key</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getValue</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ConfigValueManager {
    public static final String KEY_COLOR = "color";
    public static final String KEY_FONT_SIZE = "fontsize";
    public static final String KEY_RADIUS = "radius";
    private static final ConfigValueManager INSTANCE = new ConfigValueManager();
    private static Map<String, Object> configMap = Collections.emptyMap();

    private ConfigValueManager() {
    }

    public static Map<String, Object> getConfigMap() {
        return configMap;
    }

    public static ConfigValueManager getInstance() {
        return INSTANCE;
    }

    private String getValueFromLevel2Map(Map<String, Object> map, boolean flag) {
        String text;
        String text2 = null;
        if (map == null || map.isEmpty()) {
            return null;
        }
        try {
            text = null;
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        String text3 = (String) value;
                        if (key.contains("_dark")) {
                            text2 = text3;
                        } else {
                            text = text3;
                        }
                    }
                } catch (Exception error11) {
                    error = error11;
                    error.printStackTrace();
                }
            }
        } catch (Exception error12) {
            error = error12;
            text = null;
        }
        return (!flag || text2 == null) ? text : text2;
    }

    public static boolean parseJson(String text) {
        try {
            Map<String, Object> jsonObject = parseJsonObject(new JSONObject(text));
            configMap = jsonObject;
            configMap = Collections.unmodifiableMap(jsonObject);
            return true;
        } catch (JSONException error11) {
            error11.printStackTrace();
            configMap = Collections.emptyMap();
            return false;
        }
    }

    private static Map<String, Object> parseJsonObject(JSONObject json2) throws JSONException {
        HashMap map = new HashMap();
        JSONArray jsonArrayNames = json2.names();
        if (jsonArrayNames != null) {
            for (int index = 0; index < jsonArrayNames.length(); index++) {
                try {
                    String string = jsonArrayNames.getString(index);
                    Object obj = json2.get(string);
                    map.put(string, obj instanceof JSONObject ? parseJsonObject((JSONObject) obj) : obj.toString());
                } catch (JSONException error11) {
                    error11.printStackTrace();
                }
            }
        }
        return map;
    }

    public static String processLevel2Key(String text) {
        if (text == null) {
            return null;
        }
        return text.endsWith("_dark") ? text.substring(0, text.length() - 5) : text;
    }

    public String getValue(String text, String text2, boolean flag) {
        return "";
    }
}
