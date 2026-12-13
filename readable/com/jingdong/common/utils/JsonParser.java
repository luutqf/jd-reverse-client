package com.jingdong.common.utils;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JsonParser.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>parseParamsJDJsonFromString</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>parseParamsJDJsonUnsafe</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>parseParamsJsonFromString</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>parseParamsJsonUnsafe</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>parseStringFromJsonObject</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JsonParser {
    private static final String TAG = "JsonParser";

    public static JDJSONObject parseParamsJDJsonFromString(String text2) {
        JDJSONObject jDJSONObject = new JDJSONObject();
        if (text2 == null) {
            return jDJSONObject;
        }
        if (text2.startsWith("{")) {
            try {
                return JDJSON.parseObject(text2);
            } catch (Exception error11) {
                error = error11;
                if (!OKLog.E) {
                    return jDJSONObject;
                }
            }
        } else {
            try {
                if (TextUtils.isEmpty(text2)) {
                    return jDJSONObject;
                }
                for (String text22 : text2.trim().split(",")) {
                    String[] strArrSplit = text22.trim().split(ContainerUtils.KEY_VALUE_DELIMITER);
                    if (strArrSplit.length >= 2) {
                        try {
                            jDJSONObject.put(strArrSplit[0], (Object) strArrSplit[1]);
                        } catch (Exception error12) {
                            if (OKLog.E) {
                                OKLog.e(TAG, error12);
                            }
                        }
                    }
                }
                return jDJSONObject;
            } catch (Exception error13) {
                error = error13;
                if (!OKLog.E) {
                    return jDJSONObject;
                }
            }
        }
        OKLog.e(TAG, error);
        return jDJSONObject;
    }

    public static JDJSONObject parseParamsJDJsonUnsafe(String text2) {
        if (text2 == null) {
            return new JDJSONObject();
        }
        if (text2.startsWith("{")) {
            return JDJSON.parseObject(text2);
        }
        JDJSONObject jDJSONObject = new JDJSONObject();
        if (TextUtils.isEmpty(text2)) {
            return jDJSONObject;
        }
        String[] strArrSplit = text2.trim().split(",");
        if (strArrSplit.length <= 0) {
            return jDJSONObject;
        }
        int length = strArrSplit.length;
        for (int index = 0; index < length; index++) {
            String text22 = strArrSplit[index];
            String[] strArrSplit2 = text22 != null ? text22.trim().split(ContainerUtils.KEY_VALUE_DELIMITER) : null;
            if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                jDJSONObject.put(strArrSplit2[0], (Object) strArrSplit2[1]);
            }
        }
        return jDJSONObject;
    }

    public static JSONObjectProxy parseParamsJsonFromString(String text2) {
        JSONObjectProxy jsonObjectProxy = new JSONObjectProxy();
        if (text2 == null) {
            return jsonObjectProxy;
        }
        if (text2.startsWith("{")) {
            try {
                return new JSONObjectProxy(new JSONObject(text2));
            } catch (JSONException error11) {
                error = error11;
                if (!OKLog.E) {
                    return jsonObjectProxy;
                }
            }
        } else {
            try {
                if (TextUtils.isEmpty(text2)) {
                    return jsonObjectProxy;
                }
                for (String text22 : text2.trim().split(",")) {
                    String[] strArrSplit = text22.trim().split(ContainerUtils.KEY_VALUE_DELIMITER);
                    if (strArrSplit.length >= 2) {
                        try {
                            jsonObjectProxy.put(strArrSplit[0], strArrSplit[1]);
                        } catch (JSONException error12) {
                            if (OKLog.E) {
                                OKLog.e(TAG, error12);
                            }
                        }
                    }
                }
                return jsonObjectProxy;
            } catch (Exception error13) {
                error = error13;
                if (!OKLog.E) {
                    return jsonObjectProxy;
                }
            }
        }
        OKLog.e(TAG, error);
        return jsonObjectProxy;
    }

    public static JSONObjectProxy parseParamsJsonUnsafe(String text2) throws Exception {
        if (text2 == null) {
            return new JSONObjectProxy();
        }
        if (text2.startsWith("{")) {
            return new JSONObjectProxy(new JSONObject(text2));
        }
        JSONObjectProxy jsonObjectProxy = new JSONObjectProxy();
        if (TextUtils.isEmpty(text2)) {
            return jsonObjectProxy;
        }
        String[] strArrSplit = text2.trim().split(",");
        if (strArrSplit.length <= 0) {
            return jsonObjectProxy;
        }
        int length = strArrSplit.length;
        for (int index = 0; index < length; index++) {
            String text22 = strArrSplit[index];
            String[] strArrSplit2 = text22 != null ? text22.trim().split(ContainerUtils.KEY_VALUE_DELIMITER) : null;
            if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                jsonObjectProxy.put(strArrSplit2[0], strArrSplit2[1]);
            }
        }
        return jsonObjectProxy;
    }

    public static String parseStringFromJsonObject(JSONObject json2) {
        if (json2 == null) {
            return "";
        }
        String string = json2.toString();
        return TextUtils.isEmpty(string) ? "" : string.replaceAll(TNConstants.Q_MARK, "\\\"");
    }
}
