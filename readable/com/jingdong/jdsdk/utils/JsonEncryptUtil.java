package com.jingdong.jdsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.runTimeConfig.ConfigUtil;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/JsonEncryptUtil.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ENC_KEY`、`ENC_PROFIX`、`ENC_REDUNDANCY_PARAM_KEY`、`ENC_REDUNDANCY_PARAM_VALUE`、`ERRCODE_SVR_ENC_FAIL`、`KEY_PHCENGINE_CONFIG`、`TAG`、`sRedundencyStr`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>AesCipher</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>cloneJSONObject</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>decrypt</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>decryptV2</code></td><td>4</td></tr>
 * <tr><td>5</td><td>public</td><td><code>encryptJson</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>encryptJsonArray</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>encryptObject</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getEncryptBodyStr</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getEncryptRedundencyValue</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>initPhcEngineSDK</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>shouldEncryptBody</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JsonEncryptUtil {
    public static final String ENC_KEY = "enc";
    public static final String ENC_PROFIX = "jdenc_";
    public static final String ENC_REDUNDANCY_PARAM_KEY = "phcre";
    public static final String ENC_REDUNDANCY_PARAM_VALUE = "v";
    public static final int ERRCODE_SVR_ENC_FAIL = 731;
    public static final String KEY_PHCENGINE_CONFIG = "phcEngineConfig";
    public static final String TAG = JsonEncryptUtil.class.toString();
    public static String sRedundencyStr = null;

    class AesCipher extends bh0.d {
        AesCipher() {
        }

        @Override // bh0.d, wq.e.a
        public void AesCipher(String text2, String text22) {
            super.a(text2, text22);
            JDHttpTookit.getEngine().getPhcEncryptionPlugin().reportInitError(text2, text22);
        }
    }

    public static JDJSONObject cloneJSONObject(JDJSONObject jDJSONObject) {
        try {
            return JDJSON.parseObject(jDJSONObject.toJSONString());
        } catch (Throwable error2) {
            if (!OKLog.D) {
                return null;
            }
            error2.printStackTrace();
            return null;
        }
    }

    public static Map<String, String> decrypt(String text2) {
        try {
            if (TextUtils.isEmpty(text2)) {
                throw new IllegalArgumentException("cipher content is empty.");
            }
            return bh0.b.a(JDHttpTookit.getEngine().getApplicationContext(), text2);
        } catch (Throwable error2) {
            if (OKLog.D) {
                error2.printStackTrace();
            }
            JDHttpTookit.getEngine().getPhcEncryptionPlugin().reportDecryptError(error2);
            return new HashMap();
        }
    }

    public static Map<String, String> decryptV2(String text2, Map<String, String> map, HttpSetting httpSetting) {
        try {
            Map<String, String> mapA = bh0.b.a(JDHttpTookit.getEngine().getApplicationContext(), text2);
            if (mapA == null || mapA.isEmpty()) {
                throw new IllegalStateException("decrypt empty result.");
            }
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : mapA.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    String text22 = map.get(key);
                    if (!TextUtils.isEmpty(text22) && !Pattern.compile(text22).matcher(value).matches()) {
                        throw new IllegalStateException("verify result by pattern failed.");
                    }
                }
            }
            return mapA;
        } catch (Throwable error2) {
            if (OKLog.D) {
                error2.printStackTrace();
            }
            JDHttpTookit.getEngine().getPhcEncryptionPlugin().reportDecryptError(error2);
            resendClearRequest(httpSetting);
            return new HashMap();
        }
    }

    public static JDJSONObject encryptJson(JDJSONObject jDJSONObject) {
        HashMap map = new HashMap();
        Iterator<String> it = jDJSONObject.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            Object obj = jDJSONObject.get(next);
            encryptObject(obj);
            if (next.startsWith(ENC_PROFIX)) {
                map.put(next.replace(ENC_PROFIX, ""), obj != null ? obj.toString() : "");
                it.remove();
                jDJSONObject.remove(next);
            }
        }
        if (!map.isEmpty()) {
            jDJSONObject.put(ENC_KEY, bh0.b.b(JDHttpTookit.getEngine().getApplicationContext(), map));
        }
        return jDJSONObject;
    }

    public static void encryptJsonArray(JDJSONArray jDJSONArray) {
        for (int index = 0; index < jDJSONArray.size(); index++) {
            try {
                encryptObject(jDJSONArray.get(index));
            } catch (Throwable error2) {
                if (OKLog.E) {
                    OKLog.e(TAG, "encrypt json array error!", error2);
                    return;
                }
                return;
            }
        }
    }

    public static void encryptObject(Object obj) {
        if (obj == JSONObject.NULL) {
            return;
        }
        if (obj instanceof JDJSONObject) {
            encryptJson((JDJSONObject) obj);
        } else if (obj instanceof JDJSONArray) {
            encryptJsonArray((JDJSONArray) obj);
        }
    }

    public static String getEncryptBodyStr(HttpSetting httpSetting, JDJSONObject jDJSONObject) {
        if (jDJSONObject == null) {
            if (!shouldEncryptBody()) {
                return TNConstants.EMPTY_JSON_STR;
            }
            JDJSONObject jDJSONObject2 = new JDJSONObject();
            jDJSONObject2.put("deis", (Object) (httpSetting.isEncryptionDowngrade() ? "dy" : "ey"));
            if (!httpSetting.isEncryptionDowngrade() && !TextUtils.isEmpty(getEncryptRedundencyValue(httpSetting))) {
                jDJSONObject2.put(ENC_KEY, (Object) getEncryptRedundencyValue(httpSetting));
            }
            return jDJSONObject2.toString();
        }
        JDJSONObject jDJSONObjectCloneJSONObject = cloneJSONObject(jDJSONObject);
        if (!jDJSONObjectCloneJSONObject.toString().contains(ENC_PROFIX)) {
            if (shouldEncryptBody()) {
                jDJSONObjectCloneJSONObject.put("deis", (Object) (httpSetting.isEncryptionDowngrade() ? "dy" : "ey"));
                if (!httpSetting.isEncryptionDowngrade() && !TextUtils.isEmpty(getEncryptRedundencyValue(httpSetting))) {
                    jDJSONObjectCloneJSONObject.put(ENC_KEY, (Object) getEncryptRedundencyValue(httpSetting));
                }
            }
            return jDJSONObjectCloneJSONObject.toString();
        }
        if (shouldEncryptBody() && !httpSetting.isEncryptionDowngrade()) {
            try {
                encryptJson(jDJSONObjectCloneJSONObject);
                jDJSONObjectCloneJSONObject.put("deis", (Object) "ey");
                return jDJSONObjectCloneJSONObject.toString();
            } catch (Throwable error2) {
                if (OKLog.D) {
                    error2.printStackTrace();
                }
                JDHttpTookit.getEngine().getPhcEncryptionPlugin().reportEncryptError(httpSetting.getUrl(), error2);
                JDHttpTookit.getEngine().getPhcEncryptionPlugin().resendEncryptError(httpSetting.getUrl());
            }
        }
        jDJSONObjectCloneJSONObject.put("deis", (Object) "dy");
        return jDJSONObjectCloneJSONObject.toString().replaceAll(ENC_PROFIX, "");
    }

    public static synchronized String getEncryptRedundencyValue(HttpSetting httpSetting) {
        try {
            if (TextUtils.isEmpty(sRedundencyStr)) {
                HashMap map = new HashMap();
                map.put(ENC_REDUNDANCY_PARAM_KEY, ENC_REDUNDANCY_PARAM_VALUE);
                try {
                    sRedundencyStr = bh0.b.b(JDHttpTookit.getEngine().getApplicationContext(), map);
                } catch (Throwable error2) {
                    if (OKLog.D) {
                        error2.printStackTrace();
                    }
                    JDHttpTookit.getEngine().getPhcEncryptionPlugin().reportEncryptError(httpSetting.getUrl(), error2);
                }
            }
        } catch (Throwable error3) {
            throw error3;
        }
        return sRedundencyStr;
    }

    public static void initPhcEngineSDK(Context context) {
        if (shouldEncryptBody()) {
            try {
                bh0.b.c(context, new AesCipher());
            } catch (Throwable error2) {
                if (OKLog.D) {
                    error2.printStackTrace();
                }
            }
        }
    }

    static void resendClearRequest(HttpSetting httpSetting) {
        if (httpSetting == null) {
            return;
        }
        try {
            httpSetting.isEncryptionDowngrade = true;
            HttpGroup httpGroupaAsynPool = HttpGroupUtils.getHttpGroupaAsynPool();
            httpSetting.resetHttpSetting();
            httpGroupaAsynPool.add(httpSetting);
        } catch (Throwable unused) {
        }
    }

    public static boolean shouldEncryptBody() {
        return "1".equals(ConfigUtil.getStringFromPreference(KEY_PHCENGINE_CONFIG));
    }
}
