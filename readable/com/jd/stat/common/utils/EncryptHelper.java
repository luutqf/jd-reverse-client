package com.jd.stat.common.utils;

import android.content.Context;
import com.jd.stat.common.EncryptUtil;
import java.util.HashMap;
import org.json.JSONObject;

/**
 * 上报加密辅助（原混淆类 {@code com.jd.stat.common.utils.EncryptHelper}，35 行）。
 *
 * <p>{@link #AesCipher(Context,String)}：构建加密上报体：
 * <pre>
 * appsign = "android_" + LazyLoader.j(context) + "_" + JdStatUtils.a(packageName)
 * 若 EncryptUtil 可用：
 *   map = EncryptUtil.encrypt(context, data, "5.8.21", true)
 *   head = map["head"], info = map["info"]
 *   → {"appsign":..., "head":..., "info":...}
 * </pre>
 *
 * <p>EncryptUtil 不可用 → 仅返回 appsign；异常 → 空 JSON。
 *
 * <p>{@link #AesCipher(Context,JSONObject)}：JSON 转字符串重载。
 */
public class EncryptHelper {

    /** 构建加密体（原方法 AesCipher）。 */
    public static JSONObject AesCipher(Context context, String data) {
        JSONObject json = new JSONObject();
        try {
            json.put("appsign", "android_" + com.jd.stat.common.AppInfoUtils.j(context)
                    + "_" + com.jd.stat.common.utils.JdStatUtils.a(context.getPackageName()));
            if (!EncryptUtil.isAvaiable()) {
                return json;
            }
            HashMap<String, String> map = EncryptUtil.encrypt(context, data, "5.8.21", true);
            String head = map.get("head");
            String info = map.get("info");
            if (head != null && info != null) {
                json.put("head", head);
                json.put("info", info);
                return json;
            }
            return new JSONObject();
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /** JSON 重载（原方法 AesCipher）。 */
    public static JSONObject AesCipher(Context context, JSONObject params) {
        return AesCipher(context, params.toString());
    }
}
