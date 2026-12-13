package com.jingdong.common.utils;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.cart.CartBaseUtil;
import com.jingdong.common.cart.CartCommonUtil;
import com.jingdong.common.cart.CartGlobalMemory;
import com.jingdong.common.cart.exception.CartExceptionReporter;
import com.jingdong.common.controller.ShoppingBaseController;
import com.jingdong.common.entity.cart.CartABCards;
import com.jingdong.common.entity.cart.CartAddSkuInfo;
import com.jingdong.common.entity.cart.CartRequest;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.constant.CartConstant;
import com.jingdong.jdsdk.constant.CartMtaConstant;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.network.toolbox.HttpConstant;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import com.jingdong.union.common.config.UnionConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/CartHttpCacheUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ERROR_TYPE_BUSINESS_AND_GATEWAY`、`ERROR_TYPE_NETWORK`、`RESULT_CODE_0`、`RESULT_CODE_1`、`RESULT_CODE_10`、`RESULT_CODE_100`、`RESULT_CODE_11`、`RESULT_CODE_12`、`RESULT_CODE_15`、`RESULT_CODE_16`、`RESULT_CODE_18`、`RESULT_CODE_19`。
 *
 * <h3>成员方法（20 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>clearRequestId</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>initHttpSetting</code></td><td>4</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isExceptionResponse</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onEndImpl</code></td><td>5</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onErrorImpl</code></td><td>5</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onReadyImpl</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>putServeInfoToHttpSetting</code></td><td>3</td></tr>
 * <tr><td>8</td><td>private</td><td><code>reportAddCartNotYet</code></td><td>4</td></tr>
 * <tr><td>9</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>10</td><td>private</td><td><code>reportExceptionMta</code></td><td>6</td></tr>
 * <tr><td>11</td><td>private</td><td><code>reportResultMta</code></td><td>3</td></tr>
 * <tr><td>12</td><td>public</td><td><code>saveRequestId</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>addUseCache</code></td><td>7</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setLoadingContainer</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>addUseCache</code></td><td>8</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>addUseCache</code></td><td>5</td></tr>
 * <tr><td>20</td><td>public</td><td><code>addUseCache</code></td><td>6</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CartHttpCacheUtil {
    public static final int ERROR_TYPE_BUSINESS_AND_GATEWAY = 1;
    public static final int ERROR_TYPE_NETWORK = 2;
    public static final int RESULT_CODE_0 = 0;
    public static final int RESULT_CODE_1 = 1;
    public static final int RESULT_CODE_10 = 10;
    public static final int RESULT_CODE_100 = 100;
    public static final int RESULT_CODE_11 = 11;
    public static final int RESULT_CODE_12 = 12;
    public static final int RESULT_CODE_15 = 15;
    public static final int RESULT_CODE_16 = 16;
    public static final int RESULT_CODE_18 = 18;
    public static final int RESULT_CODE_19 = 19;
    public static final int RESULT_CODE_2 = 2;
    public static final int RESULT_CODE_20 = 20;
    public static final int RESULT_CODE_3 = 3;
    public static final int RESULT_CODE_4 = 4;
    public static final int RESULT_CODE_5 = 5;
    public static final int RESULT_CODE_6 = 6;
    public static final int RESULT_CODE_7 = 7;
    public static final int RESULT_CODE_8 = 8;
    public static final int RESULT_CODE_9 = 9;
    public static final String SHOPCART_MAIN = "Shopcart_Main";
    private static final String TAG = "UseCacheHttpGroupUtil";
    private static final Set<String> cartFuncSet;
    private static final Set<String> cartTransferRestrictedSet;
    public JDGetWayQueueTools.OnQueueCancelListener cancelListener;
    private HttpGroup group;
    public String host;
    private boolean handleCycleRisk = false;
    private long tokenTime = -1;
    public int interval = 0;
    private boolean isNetBack = false;
    public boolean isUseLocalCookie = false;
    public boolean needError = false;
    public boolean isNotifyUser = false;
    private ViewGroup loadingContainer = null;
    public boolean isProduct = false;

    static {
        HashSet hashSet = new HashSet();
        cartFuncSet = hashSet;
        HashSet hashSet2 = new HashSet();
        cartTransferRestrictedSet = hashSet2;
        hashSet.add("cartChange");
        hashSet.add("cartCheckAll");
        hashSet.add("cartUnCheckAll");
        hashSet.add("cartUnCheckSingle");
        hashSet.add("cartCheckSingle");
        hashSet.add(CartConstant.FUNCTION_ID_CART_SWITCH);
        hashSet.add("cartRemoveGift");
        hashSet.add("cartRemove");
        hashSet.add("cart");
        hashSet.add("changePromotion");
        hashSet2.add(CartConstant.FUNCTION_ID_LOCATION_FLOOR_DATA);
        hashSet2.add("cartAdd");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX INFO: renamed from: buildAddCartParam, reason: merged with bridge method [inline-methods] */
    public void lambda$reportAddCartNotYet$0(IMyActivity iMyActivity, String text2, String text22) {
        boolean flag = true;
        try {
            if (!CartExceptionReporter.canReportException(1, 1) || TextUtils.isEmpty(text22)) {
                return;
            }
            JSONObject json2 = new JSONObject(text22);
            if (json2.length() == 0) {
                return;
            }
            String strOptString = json2.optString(CartConstant.KEY_BUSINESS_NAME);
            String strOptString2 = json2.optString(UnionConstants.BUNDLE_REFER);
            String strOptString3 = json2.optString("sourceType");
            JSONArray jsonArray = new JSONArray(json2.optString(CartConstant.KEY_OPERATIONS));
            if (jsonArray.length() == 0) {
                return;
            }
            int index = 0;
            while (index < jsonArray.length()) {
                JSONObject json22 = new JSONObject(jsonArray.getString(index));
                CartAddSkuInfo cartAddSkuInfo = new CartAddSkuInfo();
                cartAddSkuInfo.businessName = strOptString;
                cartAddSkuInfo.refer = strOptString2;
                cartAddSkuInfo.sourceType = strOptString3;
                if (iMyActivity != null && iMyActivity.getThisActivity() != null && iMyActivity.getThisActivity().getComponentName() != null) {
                    cartAddSkuInfo.currentPage = iMyActivity.getThisActivity().getComponentName().getClassName();
                }
                JSONArray jsonArrayOptJSONArray = json22.optJSONArray(CartConstant.KEY_THE_SKUS);
                if (jsonArrayOptJSONArray != null && jsonArrayOptJSONArray.length() > 0) {
                    int index12 = 0;
                    Object r11 = flag;
                    while (index12 < jsonArrayOptJSONArray.length()) {
                        JSONObject json3 = new JSONObject(jsonArrayOptJSONArray.getString(index12));
                        if (json3.length() > 0) {
                            String strOptString4 = json3.optString("Id");
                            cartAddSkuInfo.isSku = r11;
                            cartAddSkuInfo.skuCount = json3.optInt("num", r11);
                            cartAddSkuInfo.addCartTimeStamp = System.currentTimeMillis();
                            CartGlobalMemory.getInstance().addCartAddSkuInfo(strOptString4, cartAddSkuInfo);
                        }
                        index12++;
                        r11 = 1;
                    }
                }
                JSONArray jsonArrayOptJSONArray2 = json22.optJSONArray(CartConstant.KEY_THE_PACKS);
                if (jsonArrayOptJSONArray2 != null && jsonArrayOptJSONArray2.length() > 0) {
                    for (int index13 = 0; index13 < jsonArrayOptJSONArray2.length(); index13++) {
                        JSONObject json4 = new JSONObject(jsonArrayOptJSONArray2.getString(index13));
                        if (json4.length() > 0) {
                            String strOptString5 = json4.optString("Id");
                            cartAddSkuInfo.isSku = false;
                            cartAddSkuInfo.skuCount = json4.optInt("num", 1);
                            cartAddSkuInfo.addCartTimeStamp = System.currentTimeMillis();
                            CartGlobalMemory.getInstance().addCartAddSkuInfo(strOptString5, cartAddSkuInfo);
                        }
                    }
                }
                index++;
                flag = true;
            }
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestId() {
        CartCommonUtil.requestIdMap.clear();
    }

    private void initHttpSetting(HttpSetting httpSetting, String text2, String text22, int index) {
        httpSetting.setFunctionId(text2);
        if (this.handleCycleRisk) {
            httpSetting.setHandleCycleRisk(true);
        }
        if (!TextUtils.isEmpty(text22)) {
            JSONObjectProxy paramsJsonFromString = JsonParser.parseParamsJsonFromString(text22);
            httpSetting.setJsonParams(paramsJsonFromString);
            putServeInfoToHttpSetting(httpSetting, paramsJsonFromString, text2);
        }
        if (!TextUtils.isEmpty(this.host)) {
            httpSetting.setHost(this.host);
        }
        if (this.isProduct) {
            if (index > 0) {
                httpSetting.setEffect(1, index);
            } else {
                httpSetting.setEffect(1);
            }
            ViewGroup viewGroup = this.loadingContainer;
            if (viewGroup != null) {
                httpSetting.setProgressBarRootLayout(viewGroup);
            }
        } else {
            httpSetting.setEffect(0);
        }
        httpSetting.setNotifyUser(this.isNotifyUser);
        httpSetting.setCacheMode(2);
        httpSetting.setNeedGlobalInitialization(false);
        httpSetting.setUseFastJsonParser(true);
        if ("1".equals(JDMobileConfig.getInstance().getConfig("jdCart", "setStartCoreRequest", "isOpen", "1"))) {
            httpSetting.setStartCoreRequest(true);
        }
        HttpGroup httpGroup = this.group;
        if (httpGroup != null) {
            httpGroup.add(httpSetting);
        }
    }

    public static boolean isExceptionResponse(int index) {
        return index == 2 || index == 5 || index == 8 || index == 10 || index == 11 || index == 12 || (index > 12 && index <= 100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEndImpl(HttpResponse httpResponse, IMyActivity iMyActivity, String text2, String text22, HttpGroup.OnCommonListener onCommonListener) {
        if (!httpResponse.isCache()) {
            this.isNetBack = true;
        } else if (this.isNetBack) {
            return;
        }
        if (onCommonListener != null) {
            if (OKLog.D) {
                OKLog.d(TAG, " onEndInside --->after onAllListener : " + onCommonListener);
            }
            try {
                if (onCommonListener instanceof ShoppingBaseController.ShoppingHttpListener) {
                    HashMap<String, Object> map = new HashMap<>();
                    map.put("functionId", text2);
                    map.put("param", text22);
                    ((ShoppingBaseController.ShoppingHttpListener) onCommonListener).onHttpEnd(httpResponse, map);
                } else {
                    onCommonListener.onEnd(httpResponse);
                }
                reportAddCartNotYet(iMyActivity, text2, httpResponse, text22);
            } catch (Throwable error2) {
                ExceptionReporter.reportExceptionToBugly(error2);
            }
        }
        reportExceptionMta(1, httpResponse, null, iMyActivity, text2, text22);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onErrorImpl(HttpError httpError, IMyActivity iMyActivity, String text2, String text22, HttpGroup.OnCommonListener onCommonListener) {
        if (OKLog.D) {
            OKLog.d(TAG, "addUseCache -->> onError() " + httpError);
            OKLog.d(TAG, "addUseCache -->> functionID() " + text2);
            OKLog.d(TAG, "addUseCache -->> param() " + text22);
        }
        if (this.needError) {
            this.isNetBack = true;
        }
        if (onCommonListener != null) {
            try {
                if (onCommonListener instanceof ShoppingBaseController.ShoppingHttpListener) {
                    HashMap<String, Object> map = new HashMap<>();
                    map.put("functionId", text2);
                    map.put("param", text22);
                    ((ShoppingBaseController.ShoppingHttpListener) onCommonListener).onHttpError(httpError, map);
                } else {
                    onCommonListener.onError(httpError);
                }
            } catch (Throwable error2) {
                ExceptionReporter.reportExceptionToBugly(error2);
            }
        }
        reportExceptionMta(2, null, httpError, iMyActivity, text2, text22);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onReadyImpl(HttpGroup.HttpSettingParams httpSettingParams, HttpGroup.OnCommonListener onCommonListener) {
        if (onCommonListener != null) {
            onCommonListener.onReady(httpSettingParams);
        }
    }

    public static void putServeInfoToHttpSetting(HttpSetting httpSetting, JSONObject json2, String text2) {
        JSONObject jsonObjectOptJSONObject;
        if (httpSetting == null || json2 == null) {
            return;
        }
        try {
            if (CartCommonUtil.isTransferRestrictedParamOpen()) {
                if (!cartFuncSet.contains(text2) && !cartTransferRestrictedSet.contains(text2)) {
                    return;
                }
                if (json2.length() <= 0 || (jsonObjectOptJSONObject = json2.optJSONObject(CartConstant.KEY_SERVE_INFO)) == null || jsonObjectOptJSONObject.length() <= 0) {
                    return;
                }
                HashMap map = new HashMap();
                String strOptString = jsonObjectOptJSONObject.optString(CartConstant.KEY_SERVE_ID);
                if (!TextUtils.isEmpty(strOptString)) {
                    map.put("serveIdCart", strOptString);
                }
                JSONObject jsonObjectOptJSONObject2 = jsonObjectOptJSONObject.optJSONObject(CartConstant.KEY_SERVE_PARAMS);
                if (jsonObjectOptJSONObject2 != null && jsonObjectOptJSONObject2.length() > 0) {
                    Iterator<String> itKeys = jsonObjectOptJSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next)) {
                            map.put(next + "Cart", jsonObjectOptJSONObject2.optString(next));
                        }
                    }
                }
                if (map.isEmpty()) {
                    return;
                }
                httpSetting.putCustomMapParams(map);
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    private void reportAddCartNotYet(final IMyActivity iMyActivity, final String text2, HttpResponse httpResponse, final String text22) {
        JDJSONObject fastJsonObject;
        try {
            if (!"cartAdd".equals(text2) || httpResponse == null || httpResponse.getCode() != 0 || (fastJsonObject = httpResponse.getFastJsonObject()) == null) {
                return;
            }
            int iOptInt = fastJsonObject.optInt("code", -1);
            int iOptInt2 = fastJsonObject.optInt("resultCode", -1);
            if (iOptInt == 0 && iOptInt2 == 0) {
                ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.field37827.lambda$reportAddCartNotYet$0(iMyActivity, text2, text22);
                    }
                });
            }
        } catch (Throwable error2) {
            ExceptionReporter.reportExceptionToBugly(error2);
        }
    }

    private void reportExceptionMta(int index, HttpResponse httpResponse, HttpError httpError, IMyActivity iMyActivity, String text2, String text22) {
        String abResult = CartABCards.getAbResult(CartBaseUtil.AB_KEY_108);
        if (OKLog.D) {
            OKLog.d(TAG, "[reportExceptionMta] ab == " + abResult);
        }
        if (TextUtils.isEmpty(abResult) || !TextUtils.equals(abResult, "A")) {
            if (index == 1) {
                if (httpResponse == null) {
                    return;
                }
                try {
                    int code = httpResponse.getCode();
                    if (OKLog.D) {
                        OKLog.d(TAG, "[reportExceptionMta] code == " + code);
                    }
                    if (code != 0) {
                        reportResultMta(false, httpResponse, text2);
                        return;
                    }
                    JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                    if (fastJsonObject.containsKey("code") && fastJsonObject.containsKey("resultCode")) {
                        int iOptInt = fastJsonObject.optInt("code", 0);
                        if (OKLog.D) {
                            OKLog.d(TAG, "[reportExceptionMta] code1: " + iOptInt);
                        }
                        if (iOptInt == 0) {
                            int iOptInt2 = fastJsonObject.optInt("resultCode");
                            if (OKLog.D) {
                                OKLog.d(TAG, "[reportExceptionMta] resultCode: " + iOptInt2);
                            }
                            if (iOptInt2 == 0 || iOptInt2 == 1) {
                                reportResultMta(true, httpResponse, text2);
                                return;
                            }
                        }
                    }
                    return;
                } catch (Throwable error2) {
                    if (OKLog.D) {
                        OKLog.d(TAG, "[reportExceptionMta] Throwable: " + error2);
                    }
                    ExceptionReporter.reportExceptionToBugly(error2);
                    return;
                }
            }
            if (index != 2 || httpError == null) {
                return;
            }
            reportResultMta(false, httpResponse, text2);
        }
    }

    private void reportResultMta(boolean flag, HttpResponse httpResponse, String text2) {
        if (cartFuncSet.contains(text2)) {
            String traceId = httpResponse != null ? httpResponse.getTraceId() : "";
            JDJSONObject jDJSONObject = new JDJSONObject();
            jDJSONObject.put(CartMtaConstant.KEY_TRACE_ID, (Object) traceId);
            jDJSONObject.put("functionId", (Object) text2);
            CartMtaConstant.sendMtaSysData(JdSdk.getInstance().getApplication(), flag ? CartMtaConstant.SHOPCART_GANGED_CART_CARTRENDER_EXPO : CartMtaConstant.SHOPCART_GANGED_CART_ABNORMAL_EXPO, "Shopcart_Main", "", jDJSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveRequestId(HttpResponse httpResponse, String text2) {
        HashMap<String, String> map;
        if (httpResponse == null || TextUtils.isEmpty(text2)) {
            return;
        }
        String header = httpResponse.getHeader(HttpConstant.HEADER_KEY_REQUEST_ID);
        if (TextUtils.isEmpty(header)) {
            header = httpResponse.getHeader("x-api-request-id");
        }
        if (TextUtils.isEmpty(header)) {
            return;
        }
        if (cartFuncSet.contains(text2)) {
            map = CartCommonUtil.requestIdMap;
            text2 = "cartMainData";
        } else {
            map = CartCommonUtil.requestIdMap;
        }
        map.put(text2, header);
    }

    public HttpSetting addUseCache(IMyActivity iMyActivity, HttpGroup httpGroup, CartRequest cartRequest, String text2, boolean flag, String text22, HttpGroup.OnCommonListener onCommonListener) {
        return addUseCache(iMyActivity, httpGroup, cartRequest, text2, flag, text22, true, onCommonListener);
    }

    public void setLoadingContainer(ViewGroup viewGroup) {
        this.loadingContainer = viewGroup;
    }

    public HttpSetting addUseCache(final IMyActivity iMyActivity, HttpGroup httpGroup, CartRequest cartRequest, final String text2, boolean flag, final String text22, boolean flag12, final HttpGroup.OnCommonListener onCommonListener) {
        final int index;
        HashMap<String, Object> map;
        Object obj;
        this.handleCycleRisk = flag;
        this.group = httpGroup;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (cartRequest == null || (map = cartRequest.extendParams) == null || (obj = map.get(CartConstant.CART_SYNC_TYPE_KEY)) == null || !(obj instanceof Integer)) {
            index = -1;
        } else {
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue == 16) {
                this.tokenTime = jCurrentTimeMillis;
            }
            index = iIntValue;
        }
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setEncryptBody(CartCommonUtil.isEncryptBody());
        if (cartRequest != null) {
            httpSetting.setFirstMainRequest(cartRequest.isFirstMainRequest);
            if (cartRequest.isFirstMainRequest && CartDraUtil.draCostOpt()) {
                httpSetting.setCallbackInMultiMode(true);
            }
        }
        httpSetting.setPageId("Shopcart_Main");
        JDGetWayQueueTools.OnQueueCancelListener onQueueCancelListener = this.cancelListener;
        if (onQueueCancelListener != null) {
            httpSetting.setOnQueueCancelListener(onQueueCancelListener);
        }
        httpSetting.setModeId(JDGetWayQueueTools.QueueMode.MODE_CART);
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.CartHttpCacheUtil.1
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                CartHttpCacheUtil.this.saveRequestId(httpResponse, text2);
                if (index != 16 || jCurrentTimeMillis == CartHttpCacheUtil.this.tokenTime) {
                    CartHttpCacheUtil.this.onEndImpl(httpResponse, iMyActivity, text2, text22, onCommonListener);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                if (index != 16 || jCurrentTimeMillis == CartHttpCacheUtil.this.tokenTime) {
                    CartHttpCacheUtil.this.clearRequestId();
                    CartHttpCacheUtil.this.onErrorImpl(httpError, iMyActivity, text2, text22, onCommonListener);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                if (index != 16 || jCurrentTimeMillis == CartHttpCacheUtil.this.tokenTime) {
                    CartHttpCacheUtil.this.onReadyImpl(httpSettingParams, onCommonListener);
                }
            }
        });
        initHttpSetting(httpSetting, text2, text22, cartRequest != null ? cartRequest.loadingDelayTime : 0);
        return httpSetting;
    }

    public HttpSetting addUseCache(IMyActivity iMyActivity, HttpGroup httpGroup, String text2, String text22, HttpGroup.OnCommonListener onCommonListener) {
        return addUseCache(iMyActivity, httpGroup, text2, text22, true, onCommonListener);
    }

    public HttpSetting addUseCache(IMyActivity iMyActivity, HttpGroup httpGroup, String text2, String text22, boolean flag, HttpGroup.OnCommonListener onCommonListener) {
        return addUseCache(iMyActivity, httpGroup, null, text2, false, text22, true, onCommonListener);
    }
}
