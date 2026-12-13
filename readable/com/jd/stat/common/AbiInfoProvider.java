package com.jd.stat.common;

import android.os.Build;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * ABI 信息（原混淆类 {@code com.jd.stat.common.AbiInfoProvider}，34 行）。
 *
 * <ConnectivityUtils>输出 JSON：
 * <pre>
 * {"32abis": ["armeabi-v7a", ...],
 *  "64abis": ["arm64-v8a", ...],
 *  "abis":   [...]}
 * </pre>
 * 来源：Build.SUPPORTED_32_BIT_ABIS / SUPPORTED_64_BIT_ABIS / SUPPORTED_ABIS。
 */
public class AbiInfoProvider {

    /** 全部 ABI 信息（原方法 getJSONARRAY2()）。 */
    public static Object getJSONARRAY2() {
        JSONObject json = new JSONObject();
        try {
            json.put("32abis", getJSONARRAY2(Build.SUPPORTED_32_BIT_ABIS));
            json.put("64abis", getJSONARRAY2(Build.SUPPORTED_64_BIT_ABIS));
            json.put("abis", getJSONARRAY2(Build.SUPPORTED_ABIS));
            return json;
        } catch (JSONException error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SupportABIS", error.getMessage());
            return "";
        }
    }

    /** 逗号分隔 → JSONArray（原方法 getJSONARRAY2(String)）。 */
    public static JSONArray getJSONARRAY2(String abis) {
        return getJSONARRAY2(abis.split(","));
    }

    /** 数组 → JSONArray（原私有方法 getJSONARRAY2(String[])）。 */
    private static JSONArray getJSONARRAY2(String[] abis) {
        JSONArray array = new JSONArray();
        for (String abi : abis) {
            array.put(abi);
        }
        return array;
    }
}
