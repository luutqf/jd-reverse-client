package com.jingdong.common.utils;

import android.content.Context;
import android.text.TextUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/ReadAssetsJsonUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getJSONObject</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getJson</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>listKeyMaps</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ReadAssetsJsonUtil {
    private static final String TAG = "ReadAssetsJsonUtil";

    public static JSONObject getJSONObject(String text2, Context context) {
        try {
            return new JSONObject(getJson(text2, context));
        } catch (JSONException error11) {
            if (!OKLog.E) {
                return null;
            }
            OKLog.e(TAG, error11);
            return null;
        }
    }

    public static String getJson(String text2, Context context) {
        if (TextUtils.isEmpty(text2) || context == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(text2)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
            }
        } catch (IOException error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
        return sb2.toString();
    }

    public static Map<String, Object> listKeyMaps(String text2) {
        HashMap map = null;
        if (TextUtils.isEmpty(text2)) {
            return null;
        }
        try {
            JSONObject json2 = new JSONObject(text2);
            HashMap map2 = new HashMap();
            try {
                Iterator<String> itKeys = json2.keys();
                while (itKeys.hasNext()) {
                    String lowerCase = itKeys.next().toString().toLowerCase();
                    Object obj = json2.get(lowerCase);
                    if (obj == null) {
                        obj = "";
                    }
                    map2.put(lowerCase, obj);
                }
                return map2;
            } catch (Exception error11) {
                error = error11;
                map = map2;
                if (OKLog.E) {
                    OKLog.e(TAG, error);
                }
                return map;
            }
        } catch (Exception error12) {
            error = error12;
        }
    }
}
