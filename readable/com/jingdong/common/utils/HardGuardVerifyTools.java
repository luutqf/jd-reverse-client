package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.network.WindowPopManager;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.dependency.IHardGuardVerifyPlugin;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroupAdapter;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.network.utils.JDNetworkConstant;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/**
 * 逆向注释：`com/jingdong/common/utils/HardGuardVerifyTools.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>cancel</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>cancelWithHandleResult</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>retry</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>addToQueue</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>checkResult</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>removeAndCancelAllQueue</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>retryAllQueue</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>checkAndHandleEvent</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>handlePendingRequest</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onCheckFinished</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isWindowShowing</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setWindowStateChangeListener</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>shouldInterceptRequest</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>triggerHardVerifyCheck</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>triggerPendingRequest</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HardGuardVerifyTools extends BaseGuardVerifyTool {
    private static final String TAG = "PopWindowManager-JDHardGuardVerifyTools";
    private QueueItem mCurrentItem;
    private String mEvType;
    private String mPToken;
    private String mRequestId;
    private ArrayList<QueueItem> mQueueItems = new ArrayList<>(1);
    private WindowPopManager.WindowState mWindowState = new WindowPopManager.WindowState(WindowPopManager.WindowType.TYPE_HARD_GUARD_VERIFY);

    /* JADX INFO: Access modifiers changed from: private */
    class QueueItem {
        HttpSetting httpSetting;
        String requestId;
        String responseInfo;

        public QueueItem(HttpSetting httpSetting, String text2, String text22) {
            this.httpSetting = httpSetting;
            this.requestId = text2;
            this.responseInfo = text22;
            if (httpSetting.shouldHandleCycleRisk()) {
                try {
                    JDJSONObject object = JDJSON.parseObject(text22);
                    if (object != null) {
                        object.put("handleCycleRisk", (Object) "1");
                    }
                    this.responseInfo = object.toJSONString();
                } catch (Throwable unused) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cancel() {
            cancelWithHandleResult(false);
        }

        private void cancelWithHandleResult(boolean flag) {
            try {
                if (this.httpSetting != null) {
                    HttpError httpError = new HttpError();
                    HttpResponse httpResponse = new HttpResponse(null);
                    httpResponse.setString(this.responseInfo);
                    if (flag) {
                        JDJSONObject object = JDJSON.parseObject(this.responseInfo);
                        object.put("userLoginSuccess", (Object) "1");
                        httpResponse.setString(object.toString());
                    }
                    httpResponse.setJsonParamStr(this.httpSetting.getJsonParamsString());
                    httpError.setHttpResponse(httpResponse);
                    httpError.setJsonCode(605);
                    httpError.setErrorCode(605);
                    httpError.setResponseCode(200);
                    httpError.setMessage(this.responseInfo);
                    HttpGroupAdapter.getRequestMerger().interceptAdjacentError(this.httpSetting, httpError);
                    this.httpSetting.onError(httpError);
                }
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void retry() {
            try {
                HttpSetting httpSetting = this.httpSetting;
                if (httpSetting != null) {
                    if (httpSetting.isShouldHandoverReplay() && TextUtils.equals(HardGuardVerifyTools.this.mEvType, "3")) {
                        cancelWithHandleResult(true);
                        return;
                    }
                    this.httpSetting.resetHttpSetting();
                    if (!TextUtils.isEmpty(HardGuardVerifyTools.this.mPToken)) {
                        Map<String, String> headerMap = this.httpSetting.getHeaderMap();
                        if (headerMap == null || headerMap.isEmpty()) {
                            headerMap = new HashMap<>();
                        }
                        JDJSONObject jDJSONObject = new JDJSONObject();
                        jDJSONObject.put("rpId", (Object) this.requestId);
                        jDJSONObject.put("evToken", (Object) HardGuardVerifyTools.this.mPToken);
                        headerMap.put("X-Rp-Ext", jDJSONObject.toString());
                        this.httpSetting.setHeaderMap(headerMap);
                    }
                    HttpGroupUtils.getHttpGroupaAsynPool().add(this.httpSetting);
                }
            } catch (Throwable error2) {
                error2.printStackTrace();
            }
        }
    }

    private synchronized void addToQueue(QueueItem queueItem) {
        this.mQueueItems.add(queueItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkResult(String text2) {
        JDJSONObject object;
        if (!TextUtils.isEmpty(text2) && (object = JDJSON.parseObject(text2)) != null) {
            int iOptInt = object.optInt("code", -1);
            String strOptString = object.optString("data");
            String strOptString2 = object.optString("evType");
            if (iOptInt == 0) {
                if (!TextUtils.isEmpty(strOptString)) {
                    this.mPToken = strOptString;
                }
                if (TextUtils.isEmpty(strOptString2)) {
                    return true;
                }
                this.mEvType = strOptString2;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$triggerHardVerifyCheck$0(QueueItem queueItem, String text2) {
        if (OKLog.D) {
            OKLog.d(TAG, "triggerHardVerifyCheck onCheckFinished() result: " + text2);
        }
        try {
            if (checkResult(text2)) {
                retryAllQueue();
            } else {
                removeAndCancelAllQueue();
                try {
                    JDHttpTookit.getEngine().getExceptionReportDelegate().reportHttpException(queueItem.httpSetting.getUrl(), queueItem.httpSetting, new HttpError(new Exception("处置结果:" + text2)), JDNetworkConstant.RISK_HANDLE_605_ERROR);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
        this.mCurrentItem = null;
        this.mPToken = null;
        this.mEvType = null;
        this.mWindowState.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void removeAndCancelAllQueue() {
        try {
            if (OKLog.D) {
                OKLog.d(TAG, "removeAndCancelAllQueue queueItems.size = " + this.mQueueItems.size());
            }
            if (!this.mQueueItems.isEmpty()) {
                for (QueueItem queueItem : this.mQueueItems) {
                    if (queueItem != null) {
                        queueItem.cancel();
                    }
                }
                this.mQueueItems.clear();
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void retryAllQueue() {
        try {
            if (OKLog.D) {
                OKLog.d(TAG, "retryAllQueue queueItems.size = " + this.mQueueItems.size());
            }
            if (!this.mQueueItems.isEmpty()) {
                for (QueueItem queueItem : this.mQueueItems) {
                    if (queueItem != null) {
                        queueItem.retry();
                    }
                }
                this.mQueueItems.clear();
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x0052, please report this as an issue */
    @Override // com.jingdong.common.utils.BaseGuardVerifyTool
    public boolean checkAndHandleEvent(HttpResponse httpResponse, HttpSetting httpSetting, boolean flag) {
        String string;
        String text2;
        String strOptString = "";
        try {
            if (!httpSetting.isUseFastJsonParser()) {
                JSONObjectProxy json2 = httpResponse.getJSONObject();
                if (json2 != null) {
                    try {
                        string = json2.toString();
                        try {
                            JSONObjectProxy json22 = json2.getJSONObject("disposal");
                            if (json22 != null) {
                                strOptString = json22.optString("rpId");
                            }
                        } catch (JSONException error11) {
                            error = error11;
                            error.printStackTrace();
                        }
                    } catch (JSONException error12) {
                        error = error12;
                        string = "";
                    }
                } else {
                    text2 = "";
                }
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = httpResponse.getString();
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "解析到请求 requestId: " + text2 + ", responseInfo: " + strOptString);
                }
                if (!TextUtils.isEmpty(text2) || TextUtils.isEmpty(strOptString)) {
                    JDHttpTookit.getEngine().getExceptionReportDelegate().reportHttpException(httpSetting.getUrl(), httpSetting, new HttpError(new Exception("requestID或responseBody为空")), JDNetworkConstant.RISK_HANDLE_605_ERROR);
                    return false;
                }
                QueueItem queueItem = new QueueItem(httpSetting, text2, strOptString);
                addToQueue(queueItem);
                triggerHardVerifyCheck(queueItem, flag);
                return true;
            }
            JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
            if (fastJsonObject != null) {
                string = fastJsonObject.toJSONString();
                JDJSONObject json3 = fastJsonObject.getJSONObject("disposal");
                if (json3 != null) {
                    strOptString = json3.optString("rpId");
                }
            } else {
                string = "";
            }
            JDHttpTookit.getEngine().getExceptionReportDelegate().reportHttpException(httpSetting.getUrl(), httpSetting, new HttpError(new Exception("requestID或responseBody为空")), JDNetworkConstant.RISK_HANDLE_605_ERROR);
            return false;
        } catch (Throwable unused) {
            return false;
        }
        text2 = strOptString;
        strOptString = string;
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = httpResponse.getString();
        }
        if (OKLog.D) {
            OKLog.d(TAG, "解析到请求 requestId: " + text2 + ", responseInfo: " + strOptString);
        }
        if (TextUtils.isEmpty(text2)) {
        }
    }

    public synchronized void handlePendingRequest() {
        if (!this.mQueueItems.isEmpty()) {
            this.mCurrentItem = this.mQueueItems.get(0);
            this.mWindowState.show();
            JDHttpTookit.getEngine().getHardGuardVerifyPlugin().triggerGuardVerifyCheck(this.mCurrentItem.responseInfo, new IHardGuardVerifyPlugin.ICheckListener() { // from class: com.jingdong.common.utils.HardGuardVerifyTools.1
                @Override // com.jingdong.jdsdk.network.dependency.IHardGuardVerifyPlugin.ICheckListener
                public void onCheckFinished(String text2) {
                    if (OKLog.D) {
                        OKLog.d(HardGuardVerifyTools.TAG, "onCheckFinished result " + text2);
                    }
                    if (HardGuardVerifyTools.this.checkResult(text2)) {
                        HardGuardVerifyTools.this.retryAllQueue();
                    } else {
                        HardGuardVerifyTools.this.removeAndCancelAllQueue();
                        try {
                            JDHttpTookit.getEngine().getExceptionReportDelegate().reportHttpException(HardGuardVerifyTools.this.mCurrentItem.httpSetting.getUrl(), HardGuardVerifyTools.this.mCurrentItem.httpSetting, new HttpError(new Exception("处置结果:" + text2)), JDNetworkConstant.RISK_HANDLE_605_ERROR);
                        } catch (Throwable unused) {
                        }
                    }
                    HardGuardVerifyTools.this.mCurrentItem = null;
                    HardGuardVerifyTools.this.mPToken = null;
                    HardGuardVerifyTools.this.mEvType = null;
                    HardGuardVerifyTools.this.mWindowState.dismiss();
                }
            });
        }
    }

    public boolean isWindowShowing() {
        return this.mWindowState.getState() == 1;
    }

    public void setWindowStateChangeListener(WindowPopManager.WindowStateListener windowStateListener) {
        this.mWindowState.setStateChangeLister(windowStateListener);
    }

    @Override // com.jingdong.common.utils.BaseGuardVerifyTool
    public boolean shouldInterceptRequest(HttpResponse httpResponse) {
        return httpResponse.getCode() == 605;
    }

    public void triggerHardVerifyCheck(final QueueItem queueItem, boolean flag) {
        if (OKLog.D) {
            OKLog.d(TAG, "triggerHardVerifyCheck mCurrentItem " + this.mCurrentItem + ", showDialog: " + flag);
        }
        if (this.mCurrentItem == null && flag) {
            this.mCurrentItem = queueItem;
            this.mWindowState.show();
            if (OKLog.D) {
                OKLog.d(TAG, "triggerHardVerifyCheck 调起处置sdk >>>>>>>>>>>>>>");
            }
            JDHttpTookit.getEngine().getHardGuardVerifyPlugin().triggerGuardVerifyCheck(queueItem.responseInfo, new IHardGuardVerifyPlugin.ICheckListener() { // from class: com.jingdong.common.utils.n
                @Override // com.jingdong.jdsdk.network.dependency.IHardGuardVerifyPlugin.ICheckListener
                public final void onCheckFinished(String text2) {
                    this.field37878.lambda$triggerHardVerifyCheck$0(queueItem, text2);
                }
            });
        }
    }

    public void triggerPendingRequest() {
        if (OKLog.D) {
            OKLog.d(TAG, "triggerPendingRequest");
        }
        handlePendingRequest();
    }
}
