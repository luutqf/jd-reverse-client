package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.common.entity.settlement.BaseCurrentOrder;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.config.HostConstants;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/OrderHttpSetting.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>addSettlementGatewayParams</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>addSettlementPublicParams</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>clearSettlementGatewayParams</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getOrderHost</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>putSettlementGatewayParams</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>putSettlementPublicParams</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>removeSettlementGatewayParams</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>removeSettlementPublicParams</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setSettlementVersionCode</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setAddTransferJson</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setAllTransferJson</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setJsonParams</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setTransferJson</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class OrderHttpSetting extends HttpSetting {
    private static String SETTLEMENT_VERSION_CODE = "settlementVersionCode";
    private static final String TAG = "OrderHttpSetting";
    private static long settlementVersionCode = -1;
    private static HashMap<String, Object> settlementPublicParams = new HashMap<>();
    private static HashMap<String, String> settlementGatewayParams = new HashMap<>();

    public OrderHttpSetting() {
        setHost(getOrderHost());
        setModeId(JDGetWayQueueTools.QueueMode.MODE_ORDER);
        long value = settlementVersionCode;
        if (value >= 0) {
            putJsonParam(SETTLEMENT_VERSION_CODE, Long.valueOf(value));
        }
        addSettlementPublicParams();
        addSettlementGatewayParams();
    }

    private void addSettlementGatewayParams() {
        HashMap<String, String> map = settlementGatewayParams;
        if (map == null || map.isEmpty()) {
            return;
        }
        putCustomMapParams(settlementGatewayParams);
    }

    private void addSettlementPublicParams() {
        Set<Map.Entry<String, Object>> setEntrySet;
        HashMap<String, Object> map = settlementPublicParams;
        if (map == null || map.size() <= 0 || (setEntrySet = settlementPublicParams.entrySet()) == null || (r0 = setEntrySet.iterator()) == null) {
            return;
        }
        for (Map.Entry<String, Object> entry : setEntrySet) {
            if (entry != null) {
                putJsonParam(entry.getKey(), entry.getValue());
            }
        }
    }

    public static void clearSettlementGatewayParams() {
        HashMap<String, String> map = settlementGatewayParams;
        if (map == null || map.isEmpty()) {
            return;
        }
        settlementGatewayParams.clear();
    }

    public static String getOrderHost() {
        return HostConfig.getInstance().getHost(HostConstants.ORDER_HTTPSETTING_HOST);
    }

    public static void putSettlementGatewayParams(String text2, String text22) {
        HashMap<String, String> map = settlementGatewayParams;
        if (map != null) {
            map.put(text2, text22);
        }
    }

    public static void putSettlementPublicParams(String text2, Object obj) {
        HashMap<String, Object> map = settlementPublicParams;
        if (map != null) {
            map.put(text2, obj);
        }
    }

    public static void removeSettlementGatewayParams(String text2) {
        HashMap<String, String> map = settlementGatewayParams;
        if (map == null || !map.containsKey(text2)) {
            return;
        }
        settlementGatewayParams.remove(text2);
    }

    public static void removeSettlementPublicParams(String text2) {
        HashMap<String, Object> map = settlementPublicParams;
        if (map != null) {
            map.remove(text2);
        }
    }

    public static void setSettlementVersionCode(long value) {
        settlementVersionCode = value;
    }

    public void setAddTransferJson(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            putJsonParam(BaseCurrentOrder.ADDTRANSFER_JSON, new JSONObject(text2));
        } catch (JSONException error11) {
            OKLog.e(TAG, error11);
        }
    }

    public void setAllTransferJson(BaseCurrentOrder baseCurrentOrder) {
        if (baseCurrentOrder == null) {
            return;
        }
        setTransferJson(baseCurrentOrder.transferJson);
        setAddTransferJson(baseCurrentOrder.addTransferJson);
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpSetting
    @Deprecated
    public void setJsonParams(JSONObject json2) {
        if (json2 != null) {
            try {
                if (json2.isNull(SETTLEMENT_VERSION_CODE)) {
                    long value = settlementVersionCode;
                    if (value >= 0) {
                        json2.put(SETTLEMENT_VERSION_CODE, value);
                    }
                }
            } catch (Exception error11) {
                OKLog.e(TAG, error11);
            }
        }
        super.setJsonParams(json2);
        addSettlementPublicParams();
        addSettlementGatewayParams();
    }

    public void setTransferJson(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            putJsonParam(BaseCurrentOrder.TRANSFER_JSON, new JSONObject(text2));
        } catch (JSONException error11) {
            OKLog.e(TAG, error11);
        }
    }
}
