package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.MBaseKeyNames;
import com.jingdong.common.R;
import com.jingdong.common.entity.JumpEntity;
import com.jingdong.common.jdreactFramework.JDReactAuraHelper;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.jdsdk.utils.SerializableContainer;
import com.jingdong.jdsdk.utils.URLParamMap;
import com.jingdong.jdsdk.widget.ToastUtils;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONException;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkChargeHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CHARGE_TYPE_FLOW`、`CHARGE_TYPE_GAME`、`CHARGE_TYPE_LIFE`、`CHARGE_TYPE_PHONE`、`CHARGE_TYPE_QQ`、`TAG`。
 *
 * <h3>成员方法（20 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getErrorString</code></td><td>3</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getJiaYouKaUrl</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getString</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>jumpToChargeJDReactNative</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startChargeActivity</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>startFlowChargeActivity</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>startFlowChargeAgain</code></td><td>5</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startGameChargeActivity</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>startLifeChargeActivity</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>startPhoneChargeActivity</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>startPhoneChargeAgain</code></td><td>4</td></tr>
 * <tr><td>17</td><td>public</td><td><code>startProductActivity</code></td><td>6</td></tr>
 * <tr><td>18</td><td>public</td><td><code>startQQChargeActivity</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>startYCTNfcActivity</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>startPhoneChargeActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkChargeHelper {
    public static final int CHARGE_TYPE_FLOW = 1;
    public static final int CHARGE_TYPE_GAME = 3;
    public static final int CHARGE_TYPE_LIFE = 5;
    public static final int CHARGE_TYPE_PHONE = 0;
    public static final int CHARGE_TYPE_QQ = 2;
    public static final String TAG = "DeepLinkChargeHelper";

    public static String getErrorString(String text2, String text22, String text3) {
        int index;
        HashMap map = new HashMap();
        map.put("1017", getString(R.string.charge_input_right_number));
        map.put("1025", "");
        map.put("1026", "");
        map.put("1034", "");
        map.put("1035", "");
        map.put("1037", "");
        map.put("1038", "");
        map.put("1039", "");
        map.put("1040", "");
        map.put("1111", getString(R.string.charge_loss_this_item));
        map.put("1112", getString(R.string.charge_please_open_pay_pwd));
        map.put("1113", getString(R.string.charge_error_too_times_check_after));
        map.put("1114", getString(R.string.charge_pwd_not_correct));
        int index12 = R.string.charge_system_error;
        map.put("5000", getString(index12));
        map.put("8000", getString(R.string.charge_one_coupon_limit));
        map.put("JDLL_00001", getString(R.string.charge_param_do_not_be_null));
        int index13 = R.string.charge_param_not_correct;
        map.put("JDLL_00002", getString(index13));
        map.put("JDLL_00003", getString(R.string.charge_number_not_exit));
        map.put("JDLL_00004", getString(R.string.charge_product_not_exit));
        map.put("JDLL_00005", getString(R.string.charge_order_not_exit));
        map.put("JDLL_00006", getString(R.string.charge_no_enough_virture_money));
        map.put("JDLL_00007", getString(R.string.charge_sale_money_diff));
        map.put("JDLL_00008", getString(R.string.charge_product_number_diff));
        map.put("JDLL_00009", getString(R.string.charge_order_fail));
        int index14 = R.string.charge_sys_err;
        map.put("JDLL_000010", getString(index14));
        if (text2 == null) {
            text2 = "";
        }
        if (text22 == null) {
            text22 = "";
        }
        if (text3 == null) {
            text3 = "";
        }
        if ("-1".equals(text2)) {
            return getString(index14);
        }
        if (!"0".equals(text2)) {
            if ("1".equals(text2)) {
                return getString(index13);
            }
            if ("2".equals(text2)) {
                index = R.string.charge_no_such_func;
            } else if ("3".equals(text2)) {
                index = R.string.charge_no_login;
            }
            return getString(index);
        }
        if ("".equals(text22)) {
            return "";
        }
        if (!"".equals(text3)) {
            return text3;
        }
        if (map.get(text22) != null) {
            return (String) map.get(text22);
        }
        return getString(index12);
    }

    private static void getJiaYouKaUrl(final Context context) {
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setHost(Configuration.getVirtualHost());
        httpSetting.setFunctionId("queryPczConfig");
        httpSetting.setNotifyUser(false);
        httpSetting.setListener(new HttpGroup.OnAllListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkChargeHelper.1
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(final HttpResponse httpResponse) {
                Context context2 = context;
                if (context2 instanceof BaseActivity) {
                    ((BaseActivity) context2).post(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkChargeHelper.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            JSONObjectProxy json2 = httpResponse.getJSONObject();
                            if (json2 == null) {
                                return;
                            }
                            if ("".equals(DeepLinkChargeHelper.getErrorString(json2.optString("code"), json2.optString("errorCode"), json2.optString("errorMessage")))) {
                                String strOptString = "0".equals(json2.optString("code")) ? json2.optString("oilCardUrl") : "";
                                if (strOptString != null) {
                                    if (TextUtils.isEmpty(strOptString)) {
                                        Context context3 = context;
                                        ToastUtils.shortToast(context3, context3.getString(R.string.charge_waitting));
                                        return;
                                    }
                                    URLParamMap uRLParamMap = new URLParamMap();
                                    uRLParamMap.put("to", strOptString);
                                    Bundle bundle = new Bundle();
                                    SerializableContainer serializableContainer = new SerializableContainer();
                                    serializableContainer.setMap(uRLParamMap);
                                    bundle.putSerializable("urlParamMap", serializableContainer);
                                    bundle.putString("urlAction", "to");
                                    bundle.putBoolean(MBaseKeyNames.IS_USE_RIGHT_BUTTON, false);
                                    DeepLinkCommonHelper.startWebActivity(context, bundle, true);
                                }
                            }
                        }
                    });
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
            public void onProgress(int index, int index12) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
            public void onStart() {
            }
        });
        if (context instanceof BaseActivity) {
            ((BaseActivity) context).getHttpGroupaAsynPool().add(httpSetting);
        }
    }

    public static String getString(int index) {
        return JdSdk.getInstance().getApplicationContext().getString(index);
    }

    public static void jumpToChargeJDReactNative(Context context, String text2) {
        if (text2 == null) {
            text2 = TNConstants.EMPTY_JSON_STR;
        }
        JSONObjectProxy jsonObjectProxy = new JSONObjectProxy();
        try {
            jsonObjectProxy.put("des", JumpUtil.VALUE_DES_JDREACT_COMMON);
            jsonObjectProxy.put("params", "{\"modulename\":\"JDReactRechargeModule\",\"appname\":\"JDReactRechargeModule\",\"param\":" + text2 + "}");
            JumpEntity jumpEntityCreate = JumpEntity.create(jsonObjectProxy);
            JumpUtil.execJump(context, jumpEntityCreate, 0);
            Log.d(TAG, jumpEntityCreate.toJsonString());
        } catch (JSONException error11) {
            Log.e(TAG, error11.getMessage());
        }
    }

    public static void startChargeActivity(Context context, int index) {
        JSONObjectProxy jsonObjectProxy = new JSONObjectProxy();
        try {
            jsonObjectProxy.put("source", TAG);
            jsonObjectProxy.put("viewTabIndex", index);
        } catch (JSONException error11) {
            Log.e(TAG, error11.getMessage());
        }
        jumpToChargeJDReactNative(context, "{\"page\":\"home\",\"routeParams\":" + jsonObjectProxy + "}");
    }

    public static void startFlowChargeActivity(Context context) {
        jumpToChargeJDReactNative(context, "{\"page\":\"home\",\"routeParams\":{\"source\":\"DeepLinkChargeHelper\",\"viewTabIndex\":\"1\"}}");
    }

    public static void startFlowChargeAgain(Context context, int index, int index12, int index13, String text2) {
        jumpToChargeJDReactNative(context, "{\"page\":\"home\",\"routeParams\":{\"source\":\"DeepLinkChargeHelper\",\"viewTabIndex\":\"1\"}}");
    }

    public static void startGameChargeActivity(Context context) {
        jumpToChargeJDReactNative(context, "{\"page\":\"home\",\"routeParams\":{\"source\":\"DeepLinkChargeHelper\",\"viewTabIndex\":\"3\"}}");
    }

    public static void startLifeChargeActivity(Context context) {
        jumpToChargeJDReactNative(context, TNConstants.EMPTY_JSON_STR);
    }

    public static void startPhoneChargeActivity(Context context) {
        jumpToChargeJDReactNative(context, TNConstants.EMPTY_JSON_STR);
    }

    public static void startPhoneChargeAgain(Context context, int index, String text2, String text22) {
        jumpToChargeJDReactNative(context, TNConstants.EMPTY_JSON_STR);
    }

    public static void startProductActivity(Context context, int index, String text2, String text22, String text3, double d11) {
        if (index == 5) {
            getJiaYouKaUrl(context);
            return;
        }
        if (index == 2) {
            startPhoneChargeActivity(context);
            return;
        }
        if (index == 3) {
            startFlowChargeActivity(context);
            return;
        }
        if (index == 6) {
            Bundle bundle = new Bundle();
            bundle.putString("skuId", text2);
            JDReactAuraHelper.getInstance().launchCardPwdBuyMain(context, bundle);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("qb_game_type", index);
            bundle2.putString("skuId", text2);
            bundle2.putString("pTitle", text3);
            bundle2.putDouble("mCount", d11);
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_QB_CHARGE_ACTIVITY, bundle2);
        }
    }

    public static void startQQChargeActivity(Context context) {
        jumpToChargeJDReactNative(context, "{\"page\":\"home\",\"routeParams\":{\"source\":\"DeepLinkChargeHelper\",\"viewTabIndex\":\"2\"}}");
    }

    public static void startYCTNfcActivity(Context context, Intent intent) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.nfc.extra.TAG", intent.getParcelableExtra("android.nfc.extra.TAG"));
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_YCT_NFC_ACTIVITY, bundle);
    }

    public static void startPhoneChargeActivity(Context context, Bundle bundle) {
        Set<String> setKeySet = bundle.keySet();
        JSONObjectProxy jsonObjectProxy = new JSONObjectProxy();
        try {
            for (String text2 : setKeySet) {
                jsonObjectProxy.put(text2, bundle.get(text2));
            }
            jsonObjectProxy.put("source", TAG);
            jsonObjectProxy.put("viewTabIndex", "1");
        } catch (JSONException error11) {
            Log.e(TAG, error11.getMessage());
        }
        jumpToChargeJDReactNative(context, "{\"page\":\"home\",\"routeParams\":" + jsonObjectProxy + "}");
    }
}
