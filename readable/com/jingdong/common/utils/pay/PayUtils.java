package com.jingdong.common.utils.pay;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.utils.CommonBase;
import com.jingdong.jdsdk.utils.CollectionUtils;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/pay/PayUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（16 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>doPay</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>doPayFinishForward</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>doPayWithWebURL</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>generatePayJDJsonObject</code></td><td>7</td></tr>
 * <tr><td>5</td><td>public</td><td><code>generatePayJsonObject</code></td><td>6</td></tr>
 * <tr><td>6</td><td>private</td><td><code>setPay</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>showSuccessPage</code></td><td>4</td></tr>
 * <tr><td>8</td><td>public</td><td><code>doPay</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>doPayFinishForward</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>generatePayJsonObject</code></td><td>7</td></tr>
 * <tr><td>11</td><td>public</td><td><code>doPay</code></td><td>4</td></tr>
 * <tr><td>12</td><td>public</td><td><code>doPay</code></td><td>6</td></tr>
 * <tr><td>13</td><td>public</td><td><code>doPay</code></td><td>7</td></tr>
 * <tr><td>14</td><td>public</td><td><code>doPay</code></td><td>8</td></tr>
 * <tr><td>15</td><td>public</td><td><code>doPay</code></td><td>3</td></tr>
 * <tr><td>16</td><td>public</td><td><code>doPay</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PayUtils extends AndroidPayConstants {
    private static final String TAG = "PayUtils";
    private static IPay iPay;
    private static Object nativeJDPay;

    static {
        try {
            Object objA = c.a("com.jingdong.app.mall.utils.pay.JDCashierNativePay");
            nativeJDPay = objA;
            setPay((IPay) objA);
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
        }
    }

    @Deprecated
    public static void doPay(Activity activity, Bundle bundle, PayCallbackListener payCallbackListener) {
        if (activity == null || bundle == null) {
            return;
        }
        String string = bundle.getString("orderId");
        String string2 = bundle.getString("orderType");
        String string3 = bundle.getString("payablePrice");
        String string4 = bundle.getString("orderTypeCode");
        if (iPay == null || TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            return;
        }
        JDJSONObject jDJSONObjectGeneratePayJDJsonObject = generatePayJDJsonObject(string, string4, string2, string3, bundle.getString("fromActivity"), bundle.getString("back_url"), bundle.getString("paySourceId"));
        jDJSONObjectGeneratePayJDJsonObject.put("riskUrl", (Object) bundle.getString("riskUrl"));
        jDJSONObjectGeneratePayJDJsonObject.put("orderDate", (Object) bundle.getString("orderDate"));
        jDJSONObjectGeneratePayJDJsonObject.put("isRiskUser", (Object) bundle.getString("isRiskUser"));
        jDJSONObjectGeneratePayJDJsonObject.put("appId", (Object) bundle.getString("appId"));
        jDJSONObjectGeneratePayJDJsonObject.put("requestCode", (Object) Integer.valueOf(bundle.getInt("requestCode")));
        jDJSONObjectGeneratePayJDJsonObject.put("unJieSuan", (Object) bundle.getString("unJieSuan"));
        jDJSONObjectGeneratePayJDJsonObject.put("baiTiaoNum", (Object) bundle.getString("baiTiaoNum"));
        jDJSONObjectGeneratePayJDJsonObject.put("businessTag", (Object) bundle.getString("businessTag"));
        jDJSONObjectGeneratePayJDJsonObject.put("submitOrderExtFlag", (Object) bundle.getString("submitOrderExtFlag"));
        jDJSONObjectGeneratePayJDJsonObject.put("isGoodsDetailBaiTiaoFlag", (Object) bundle.getString("isGoodsDetailBaiTiaoFlag"));
        iPay.doPay(activity, jDJSONObjectGeneratePayJDJsonObject, payCallbackListener);
    }

    public static void doPayFinishForward(String text2, CommonBase.BrowserCashierUrlListener browserCashierUrlListener) {
        if (iPay == null || TextUtils.isEmpty(text2)) {
            return;
        }
        iPay.doPayFinishForward(text2, browserCashierUrlListener);
    }

    public static void doPayWithWebURL(Activity activity, String text2, String text22) {
        if (iPay == null || TextUtils.isEmpty(text2)) {
            return;
        }
        iPay.doPayWithWebURL(activity, text2, text22);
    }

    public static JDJSONObject generatePayJDJsonObject(String text2, String text22, String text3, String text4, String text5, String text6, String text7) {
        JDJSONObject jDJSONObject = new JDJSONObject();
        if (!TextUtils.isEmpty(text2) && !TextUtils.isEmpty(text3) && !TextUtils.isEmpty(text4)) {
            jDJSONObject.put("orderId", (Object) text2);
            jDJSONObject.put("orderTypeCode", (Object) text22);
            jDJSONObject.put("orderType", (Object) text3);
            jDJSONObject.put("payablePrice", (Object) text4);
            if (!TextUtils.isEmpty(text6)) {
                jDJSONObject.put("back_url", (Object) text6);
            }
            if (TextUtils.isEmpty(text7)) {
                jDJSONObject.put("paySourceId", (Object) "-1");
            } else {
                jDJSONObject.put("paySourceId", (Object) text7);
            }
            if (!TextUtils.isEmpty(text5)) {
                jDJSONObject.put("fromActivity", (Object) text5);
            }
        }
        return jDJSONObject;
    }

    @Deprecated
    public static JSONObject generatePayJsonObject(String text2, String text22, String text3, String text4, String text5, String text6) throws JSONException {
        JSONObject json2 = new JSONObject();
        if (!TextUtils.isEmpty(text2) && !TextUtils.isEmpty(text3) && !TextUtils.isEmpty(text4)) {
            json2.put("orderId", text2);
            json2.put("orderTypeCode", text22);
            json2.put("orderType", text3);
            json2.put("payablePrice", text4);
            if (!TextUtils.isEmpty(text6)) {
                json2.put("back_url", text6);
            }
            if (!TextUtils.isEmpty(text5)) {
                json2.put("fromActivity", text5);
            }
        }
        return json2;
    }

    private static void setPay(IPay iPay2) {
        if (iPay2 != null) {
            iPay = iPay2;
        }
    }

    public static void showSuccessPage(Activity activity, Bundle bundle, String text2, String text22) {
        if (iPay == null || TextUtils.isEmpty(text2)) {
            return;
        }
        iPay.showSuccessPage(activity, bundle, text2, text22);
    }

    public static void doPay(Activity activity, JDJSONObject jDJSONObject, PayCallbackListener payCallbackListener) {
        if (activity == null || jDJSONObject == null) {
            return;
        }
        String strOptString = jDJSONObject.optString("orderId");
        String strOptString2 = jDJSONObject.optString("orderType");
        String strOptString3 = jDJSONObject.optString("payablePrice");
        if (iPay == null || TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        iPay.doPay(activity, jDJSONObject, payCallbackListener);
    }

    public static void doPayFinishForward(String text2, CommonBase.BrowserNewUrlListener browserNewUrlListener) {
        if (iPay == null || TextUtils.isEmpty(text2)) {
            return;
        }
        iPay.doPayFinishForward(text2, browserNewUrlListener);
    }

    @Deprecated
    public static JSONObject generatePayJsonObject(String text2, String text22, String text3, String text4, String text5, String text6, String text7) throws JSONException {
        JSONObject json2 = new JSONObject();
        if (!TextUtils.isEmpty(text2) && !TextUtils.isEmpty(text3) && !TextUtils.isEmpty(text4)) {
            json2.put("orderId", text2);
            json2.put("orderTypeCode", text22);
            json2.put("orderType", text3);
            json2.put("payablePrice", text4);
            if (!TextUtils.isEmpty(text6)) {
                json2.put("back_url", text6);
            }
            if (TextUtils.isEmpty(text7)) {
                json2.put("paySourceId", "-1");
            } else {
                json2.put("paySourceId", text7);
            }
            if (!TextUtils.isEmpty(text5)) {
                json2.put("fromActivity", text5);
            }
        }
        return json2;
    }

    public static void doPay(Activity activity, JDJSONObject jDJSONObject, boolean flag, PayCallbackListener payCallbackListener) {
        if (activity == null || jDJSONObject == null) {
            return;
        }
        String strOptString = jDJSONObject.optString("orderId");
        String strOptString2 = jDJSONObject.optString("orderType");
        String strOptString3 = jDJSONObject.optString("payablePrice");
        if (iPay == null || TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        iPay.doPay(activity, jDJSONObject, payCallbackListener);
    }

    @Deprecated
    public static void doPay(Activity activity, String text2, String text22, String text3, String text4, String text5) {
        doPay(activity, text2, text22, text3, text4, text5, null);
    }

    @Deprecated
    public static void doPay(Activity activity, String text2, String text22, String text3, String text4, String text5, PayCallbackListener payCallbackListener) {
        if (activity == null || iPay == null || TextUtils.isEmpty(text2) || TextUtils.isEmpty(text3) || TextUtils.isEmpty(text4)) {
            return;
        }
        iPay.doPay(activity, generatePayJDJsonObject(text2, text22, text3, text4, "", text5, ""), payCallbackListener);
    }

    @Deprecated
    public static void doPay(Activity activity, String text2, String text22, String text3, String text4, String text5, String text6, PayCallbackListener payCallbackListener) {
        if (activity == null || iPay == null || TextUtils.isEmpty(text2) || TextUtils.isEmpty(text3) || TextUtils.isEmpty(text4)) {
            return;
        }
        iPay.doPay(activity, generatePayJDJsonObject(text2, text22, text3, text4, text6, text5, ""), payCallbackListener);
    }

    @Deprecated
    public static void doPay(Activity activity, JSONObject json2, PayCallbackListener payCallbackListener) {
        if (activity == null || json2 == null) {
            return;
        }
        JDJSONObject object = JDJSON.parseObject(json2.toString());
        String strOptString = object.optString("orderId");
        String strOptString2 = object.optString("orderType");
        String strOptString3 = object.optString("payablePrice");
        if (iPay == null || TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        iPay.doPay(activity, object, payCallbackListener);
    }

    @Deprecated
    public static void doPay(Activity activity, JSONObject json2, boolean flag, PayCallbackListener payCallbackListener) {
        if (activity == null || json2 == null) {
            return;
        }
        JDJSONObject object = JDJSON.parseObject(json2.toString());
        String strOptString = object.optString("orderId");
        String strOptString2 = object.optString("orderType");
        String strOptString3 = object.optString("payablePrice");
        if (iPay == null || TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        iPay.doPay(activity, object, payCallbackListener);
    }
}
