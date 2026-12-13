package com.jingdong.common.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.corelib.utils.Log;
import java.util.ArrayList;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/SettlementUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addNoitfyClosedFunctionId</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>clearAllFunctionId</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getMobileConfigValue</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getMobileConfigValueUnified</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>hasAddFunctionId</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isMobileConfigSwitchOn</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isMobileConfigSwitchOnUnified</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>jsonToBundle</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>parseLong</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>parseParams</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>remvoeFunctionId</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SettlementUtil {
    private static final ArrayList<String> noitfyClosedFunctionId = new ArrayList<>();

    public static void addNoitfyClosedFunctionId(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        noitfyClosedFunctionId.add(text2);
    }

    public static void clearAllFunctionId() {
        noitfyClosedFunctionId.clear();
    }

    public static String getMobileConfigValue(String text2, String text22, String text3) {
        return JDMobileConfig.getInstance().getConfig(CmsHotSkuHelper.JDMOBILECONFIG_NAMESPACE, text2, text22, text3);
    }

    public static String getMobileConfigValueUnified(String text2, String text22, String text3) {
        return JDMobileConfig.getInstance().getConfig("JDUnifiedCheckout", text2, text22, text3);
    }

    public static boolean hasAddFunctionId(String text2) {
        return noitfyClosedFunctionId.contains(text2);
    }

    public static boolean isMobileConfigSwitchOn(String text2, String text22, String text3) {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig(CmsHotSkuHelper.JDMOBILECONFIG_NAMESPACE, text2, text22, text3), "1");
    }

    public static boolean isMobileConfigSwitchOnUnified(String text2, String text22) {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDUnifiedCheckout", text2, text22, "0"), "1");
    }

    public static Bundle jsonToBundle(JDJSONObject jDJSONObject) {
        String string;
        Bundle bundle = new Bundle();
        if (jDJSONObject != null) {
            for (String text2 : jDJSONObject.keySet()) {
                Object obj = jDJSONObject.get(text2);
                if (obj == null) {
                    string = null;
                } else if (obj instanceof String) {
                    string = (String) obj;
                } else if (obj instanceof Integer) {
                    bundle.putInt(text2, ((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    bundle.putLong(text2, ((Long) obj).longValue());
                } else if (obj instanceof Double) {
                    bundle.putDouble(text2, ((Double) obj).doubleValue());
                } else if (obj instanceof Float) {
                    bundle.putFloat(text2, ((Float) obj).floatValue());
                } else if (obj instanceof Boolean) {
                    bundle.putBoolean(text2, ((Boolean) obj).booleanValue());
                } else {
                    string = obj.toString();
                }
                bundle.putString(text2, string);
            }
        }
        return bundle;
    }

    public static long parseLong(String text2, long value) {
        try {
            return Long.parseLong(text2);
        } catch (Exception error11) {
            if (Log.D) {
                error11.printStackTrace();
            }
            return value;
        }
    }

    public static JSONObject parseParams(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return null;
        }
        try {
            return new JSONObject(text2);
        } catch (Exception error11) {
            if (Log.D) {
                error11.printStackTrace();
            }
            return null;
        }
    }

    public static void remvoeFunctionId(String text2) {
        ArrayList<String> arrayList = noitfyClosedFunctionId;
        if (arrayList == null || arrayList.isEmpty() || !arrayList.contains(text2)) {
            return;
        }
        arrayList.remove(text2);
    }
}
