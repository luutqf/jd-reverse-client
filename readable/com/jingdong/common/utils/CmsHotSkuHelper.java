package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/CmsHotSkuHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CART`、`CONFIGNAME_SWITCH_CMSHOTSKUREPORTTODRA`、`CONFIG_KEY`、`CONFIG_NAME`、`JDMOBILECONFIG_NAMESPACE`、`KEY_CMSHOTSKU_PARSE_COST_TIME`、`KEY_CMSHOTSKU_SIGN_COST_TIME`、`KEY_SWITCH_CMSHOTSKUREPORTTODRA`、`NEW_FILL_ORDER_PAGE`、`PRODUCT_DETAIL`、`REPORT_CATCH_EXCEPTION_SCENE`、`REPORT_PARSE_EXCEPTION_SCENE`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>configParseCostTime</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>configSignCostTime</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getHotSkuMap</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>reportCatchException</code></td><td>2</td></tr>
 * <tr><td>5</td><td>private</td><td><code>reportParseException</code></td><td>4</td></tr>
 * <tr><td>6</td><td>private</td><td><code>reportSignEnd</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>reportToDra</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>reportToDraSwitchOn</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>signHotSkuId</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>signSkuId</code></td><td>4</td></tr>
 * <tr><td>11</td><td>public</td><td><code>signHotSkuId</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CmsHotSkuHelper {
    public static final String CART = "cart";
    public static final String CONFIGNAME_SWITCH_CMSHOTSKUREPORTTODRA = "CmsHotSkuReportToDra";
    public static final String CONFIG_KEY = "explData";
    public static final String CONFIG_NAME = "explosive";
    public static final String JDMOBILECONFIG_NAMESPACE = "JDSettlement";
    public static final String KEY_CMSHOTSKU_PARSE_COST_TIME = "parseCostTime";
    public static final String KEY_CMSHOTSKU_SIGN_COST_TIME = "signCostTime";
    public static final String KEY_SWITCH_CMSHOTSKUREPORTTODRA = "enable";
    public static final String NEW_FILL_ORDER_PAGE = "NewFillOrderActivity";
    public static final String PRODUCT_DETAIL = "productDetail";
    public static final String REPORT_CATCH_EXCEPTION_SCENE = "9_0";
    public static final String REPORT_PARSE_EXCEPTION_SCENE = "9_1";
    public static final String REPORT_SIGN_END_SCENE = "9_2";
    public static final String SETTLEMENT = "settlement";
    public static final String SIGN_HOT_SKU_ID = "signHotSkuId";
    public static final String SIGN_HOT_SKU_IDS = "signHotSkuIds";
    public static final String SPACE_NAME = "JDProductdetail";
    public static final String STATE_CLOSE_SWITCH = "0";
    public static final String STATE_OPEN_SWITCH = "1";
    public static final String UN_SIGN_DEFAULT = "";

    private static int configParseCostTime() {
        try {
            String config = JDMobileConfig.getInstance().getConfig(JDMOBILECONFIG_NAMESPACE, CONFIGNAME_SWITCH_CMSHOTSKUREPORTTODRA, KEY_CMSHOTSKU_PARSE_COST_TIME);
            if (TextUtils.isEmpty(config)) {
                return 15;
            }
            return Integer.parseInt(config);
        } catch (Exception unused) {
            return 15;
        }
    }

    private static int configSignCostTime() {
        try {
            String config = JDMobileConfig.getInstance().getConfig(JDMOBILECONFIG_NAMESPACE, CONFIGNAME_SWITCH_CMSHOTSKUREPORTTODRA, KEY_CMSHOTSKU_SIGN_COST_TIME);
            if (TextUtils.isEmpty(config)) {
                return 35;
            }
            return Integer.parseInt(config);
        } catch (Exception unused) {
            return 35;
        }
    }

    public static Map<String, List<String>> getHotSkuMap(String text2) {
        List array;
        HashMap map = new HashMap();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String config = JDMobileConfig.getInstance().getConfig("JDProductdetail", CONFIG_NAME, CONFIG_KEY);
            if (!TextUtils.isEmpty(config)) {
                JSONObject json2 = new JSONObject(config);
                int length = json2.length();
                Iterator<String> itKeys = json2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next)) {
                        String strOptString = json2.optString(next);
                        if (!TextUtils.isEmpty(strOptString) && (array = JDJSON.parseArray(strOptString, String.class)) != null && !array.isEmpty()) {
                            map.put(next, array);
                        }
                    }
                }
                reportParseException(text2, jCurrentTimeMillis, length, map.size());
            }
        } catch (Exception error11) {
            reportCatchException(text2, error11);
        }
        return map;
    }

    private static void reportCatchException(String text2, Exception exc) {
        try {
            JSONObject json2 = new JSONObject();
            json2.put("source", text2);
            json2.put("exMessage", exc.getMessage());
            reportToDra(REPORT_CATCH_EXCEPTION_SCENE, json2.toString());
        } catch (Exception error11) {
            if (Log.D) {
                Log.d("CmsHotSkuHelper", "reportCatchException->" + error11.getMessage());
            }
        }
    }

    private static void reportParseException(String text2, long value, int index, int index12) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - value;
            if (jCurrentTimeMillis > configParseCostTime() || index != index12) {
                JSONObject json2 = new JSONObject();
                json2.put("costTime", jCurrentTimeMillis);
                json2.put("jsonLength", index);
                json2.put("mapSize", index12);
                json2.put("source", text2);
                json2.put("key", "reportParseException");
                reportToDra(REPORT_PARSE_EXCEPTION_SCENE, json2.toString());
            }
        } catch (Exception error11) {
            if (Log.D) {
                Log.d("CmsHotSkuHelper", "reportParseException->" + error11.getMessage());
            }
        }
    }

    private static void reportSignEnd(String text2, long value, String text22) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - value;
            if (jCurrentTimeMillis > configSignCostTime()) {
                JSONObject json2 = new JSONObject();
                json2.put("source", text2);
                json2.put("costTime", jCurrentTimeMillis);
                json2.put("skuIds", text22);
                reportToDra(REPORT_SIGN_END_SCENE, json2.toString());
            }
        } catch (Exception error11) {
            if (Log.D) {
                Log.d("CmsHotSkuHelper", "reportSignEnd->" + error11.getMessage());
            }
        }
    }

    public static void reportToDra(String text2, String text22) {
        try {
            if (reportToDraSwitchOn() && ExceptionSwitchUtils.isOutlierReportSwitch()) {
                HashMap map = new HashMap();
                map.put("function", "CmsHotSkuHelper");
                map.put("errCode", "993");
                map.put("errMsg", text2);
                map.put("url", NEW_FILL_ORDER_PAGE);
                map.put(CartDraUtil.DRA_KEY_PARAM, "");
                JSONObject json2 = new JSONObject();
                json2.put("scene", text2);
                json2.put("resultCode", "");
                json2.put("errorMsg", "");
                json2.put(CartDraUtil.DRA_KEY_EXTRA_PARAMS, text22);
                map.put("exception", json2.toString());
                map.put("occurTime", ExceptionReporter.getCurrentMicrosecond());
                ExceptionReporter.sendExceptionData(JdSdk.getInstance().getApplicationContext(), map);
            }
        } catch (Exception error11) {
            if (Log.D) {
                error11.printStackTrace();
            }
        }
    }

    public static boolean reportToDraSwitchOn() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig(JDMOBILECONFIG_NAMESPACE, CONFIGNAME_SWITCH_CMSHOTSKUREPORTTODRA, "enable", "0"));
    }

    public static String signHotSkuId(String text2, String text22) {
        if (TextUtils.isEmpty(text2)) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strSignSkuId = signSkuId(text2, getHotSkuMap(text22), text22);
        boolean zIsEmpty = TextUtils.isEmpty(strSignSkuId);
        reportSignEnd(text22, jCurrentTimeMillis, text2);
        return !zIsEmpty ? strSignSkuId : "";
    }

    public static String signSkuId(String text2, Map<String, List<String>> map, String text22) {
        try {
            if (!TextUtils.isEmpty(text2) && map != null && !map.isEmpty()) {
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    if (entry != null && entry.getValue() != null && !entry.getValue().isEmpty() && entry.getValue().contains(text2)) {
                        return entry.getKey();
                    }
                }
                return "";
            }
            return "";
        } catch (Exception error11) {
            reportCatchException(text22, error11);
        }
    }

    public static String signHotSkuId(List<String> list, String text2) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map<String, List<String>> hotSkuMap = getHotSkuMap(text2);
            if (hotSkuMap != null) {
                for (String text22 : list) {
                    if (!TextUtils.isEmpty(text22)) {
                        if (sb2.length() > 0) {
                            sb2.append(",");
                        }
                        sb2.append(text22);
                        String strSignSkuId = signSkuId(text22, hotSkuMap, text2);
                        if (!TextUtils.isEmpty(strSignSkuId)) {
                            reportSignEnd(text2, jCurrentTimeMillis, sb2.toString());
                            return strSignSkuId;
                        }
                    }
                }
            }
            reportSignEnd(text2, jCurrentTimeMillis, sb2.toString());
        }
        return "";
    }
}
