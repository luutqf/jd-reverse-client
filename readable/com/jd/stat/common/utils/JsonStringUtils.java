package com.jd.stat.common.utils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

/**
 * JSON 字符串工具（原混淆类 {@code com.jd.stat.common.utils.JsonStringUtils}，131 行）。
 *
 * <p>方法表：
 * <table border="1">
 *   <tr><th>方法</th><th>语义</th></tr>
 *   <tr><td>getJSONARRAYSTRING(String)</td><td>**JSON 字符串转义**（引号/控制字符），供手工拼 JSON</td></tr>
 *   <tr><td>getJSONARRAYLISTLTSTRINGGT(JSONArray)</td><td>JSONArray → List&lt;String&gt;</td></tr>
 *   <tr><td>getJSONARRAYSTRING(Object...)</td><td>key/value 对 → JSONObject</td></tr>
 *   <tr><td>getJSONARRAYSTRING(JSONObject,JSONObject...)</td><td>合并 JSONObject（后者覆盖前者）</td></tr>
 *   <tr><td>getJSONARRAYSTRING(JSONArray)</td><td>JSONArray → String[]</td></tr>
 * </table>
 *
 * <p>可读化说明：原类无字段；方法 a/b 已语义化。
 */
public class JsonStringUtils {

    /** 转义 JSON 字符串（原方法 a）。 */
    public static String getJSONARRAYSTRING(String text) {
        if (text == null || "".equals(text)) {
            return text;
        }
        StringBuilder sb = new StringBuilder();
        int length = text.length();
        boolean inString = false;
        for (int i = 0; i < length; i++) {
            char c = text.charAt(i);
            if (c == '"') {
                inString = !inString;
                sb.append(c);
                continue;
            }
            if (inString) {
                switch (c) {
                    case '\n':
                        sb.append("\\n");
                        break;
                    case '\r':
                        sb.append("\\r");
                        break;
                    case '\t':
                        sb.append("\\t");
                        break;
                    case '\b':
                        sb.append("\\b");
                        break;
                    case '\f':
                        sb.append("\\f");
                        break;
                    case '\\':
                        sb.append("\\\\");
                        break;
                    default:
                        sb.append(c);
                }
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /** JSONArray → List&lt;String&gt;（原方法 b）。 */
    public static List<String> getJSONARRAYLISTLTSTRINGGT(JSONArray array) throws JSONException {
        ArrayList<String> result = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            result.add(array.getString(i));
        }
        return result;
    }

    /** key/value 对 → JSONObject（原方法 a）。 */
    public static JSONObject getJSONARRAYSTRING(Object... pairs) throws JSONException {
        JSONObject json = new JSONObject();
        for (int i = 0; i + 1 < pairs.length; i += 2) {
            json.put(String.valueOf(pairs[i]), pairs[i + 1]);
        }
        return json;
    }

    /** 合并 JSON（原方法 a）。 */
    public static void getJSONARRAYSTRING(JSONObject target, JSONObject... sources) {
        for (JSONObject source : sources) {
            if (source == null) {
                continue;
            }
            java.util.Iterator<String> keys = source.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                try {
                    String value = source.optString(key);
                    if (value != null && !value.isEmpty()) {
                        target.put(key, value);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /** JSONArray → String[]（原方法 a）。 */
    public static String[] getJSONARRAYSTRING(JSONArray array) throws JSONException {
        String[] result = new String[array.length()];
        for (int i = 0; i < array.length(); i++) {
            result[i] = array.getString(i);
        }
        return result;
    }
}
