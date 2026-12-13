package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/HttpGroup.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>cleanCookies</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCookie</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getHttpGroup</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>mergerUrlAndParams</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setCookies</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>add</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>add</code></td><td>3</td></tr>
 * <tr><td>8</td><td>protected</td><td><code>addCompletesCount</code></td><td>0</td></tr>
 * <tr><td>9</td><td>protected</td><td><code>addRequest</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>clearCache</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>execute</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getHttpGroupSetting</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>isCacheExpired</code></td><td>1</td></tr>
 * <tr><td>14</td><td>protected</td><td><code>onComplete</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onDestroy</code></td><td>0</td></tr>
 * <tr><td>16</td><td>protected</td><td><code>onFirstRequestComplete</code></td><td>0</td></tr>
 * <tr><td>17</td><td>protected</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>18</td><td>protected</td><td><code>removeRequest</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>runImmediate</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>setOnGroupCompleteListener</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>setOnGroupFirstRequestCompleteListener</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>setOnGroupStartListener</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>syncExecute</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class HttpGroup {
    protected static AtomicInteger httpIdCounter = new AtomicInteger(0);
    protected HttpGroupSetting httpGroupSetting;
    private OnGroupCompleteListener onGroupCompleteListener;
    private OnGroupFirstRequestCompleteListener onGroupFirstRequestCompleteListener;
    private OnGroupStartListener onGroupStartListener;
    protected int priority;
    protected int type;
    protected int httpCount = 0;
    private int completesCount = 0;
    private ConcurrentHashMap<Integer, HttpRequest> requests = new ConcurrentHashMap<>();

    public interface CustomOnAllListener extends OnAllListener {
    }

    public interface HttpErrorAlertControllerFactory {
        HttpErrorAlertControllerInterface createController(HttpGroupSetting httpGroupSetting, HttpSetting httpSetting, HttpRequest httpRequest);
    }

    public interface HttpErrorAlertControllerInterface {
        void throwError(HttpError httpError, HttpErrorAlertListener httpErrorAlertListener);
    }

    public interface HttpErrorAlertListener {
        void reTry();

        void sendError();
    }

    public interface HttpSettingParams {
        void putJsonParam(String text2, Object obj);

        void putMapParams(String text2, String text22);

        void setReady(boolean flag);
    }

    public interface HttpTaskListener {
    }

    public interface OnAllAndPauseListener extends OnAllListener, OnPauseListener {
    }

    public interface OnAllListener extends OnStartListener, OnEndListener, OnErrorListener, OnProgressListener {
    }

    public interface OnCancelListener extends HttpTaskListener {
        void onCancel();
    }

    public interface OnCommonListener extends OnEndListener, OnErrorListener, OnReadyListener {
    }

    public interface OnCommonNewListener<T> extends OnJsonResponseEndLisener<T>, OnErrorListener, OnReadyListener {
    }

    public interface OnDeltaListener extends HttpTaskListener {
        void onDelta(HttpResponse httpResponse);
    }

    public interface OnEndListener extends HttpTaskListener {
        void onEnd(HttpResponse httpResponse);
    }

    public interface OnErrorListener extends HttpTaskListener {
        void onError(HttpError httpError);
    }

    public interface OnEventSourceListener extends OnDeltaListener, OnGroupCompleteListener, OnErrorListener, OnCancelListener {
        void onCancel();

        void onComplete();

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnDeltaListener
        void onDelta(HttpResponse httpResponse);

        void onError(HttpError httpError);

        void onStart(HttpResponse httpResponse);
    }

    public interface OnGroupCompleteListener {
        void onComplete();
    }

    public interface OnGroupFirstRequestCompleteListener {
        void onFirstLoadComplete();
    }

    public interface OnGroupStartListener {
        void onStart();
    }

    public interface OnJsonResponseEndLisener<T> extends HttpTaskListener {
        void onEnd(HttpResponse httpResponse, T t11);
    }

    public interface OnPauseListener extends HttpTaskListener {
        void onPause();
    }

    public interface OnProgressListener extends HttpTaskListener {
        void onProgress(int index, int index12);
    }

    public interface OnReadyListener extends HttpTaskListener {
        void onReady(HttpSettingParams httpSettingParams);
    }

    public interface OnStartListener extends HttpTaskListener {
        void onStart();
    }

    public interface OnUploadListener extends OnStartListener, OnEndListener, OnErrorListener, OnProgressListener, OnCancelListener {
    }

    public interface StopController {
        boolean isStop();

        void stop();
    }

    public HttpGroup(HttpGroupSetting httpGroupSetting) {
        this.httpGroupSetting = httpGroupSetting;
        this.priority = httpGroupSetting.getPriority();
        this.type = httpGroupSetting.getType();
    }

    public static void cleanCookies() {
    }

    public static String getCookie() {
        try {
            return JDHttpTookit.getEngine().getLoginUserControllerImpl().getCookie();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static HttpGroup getHttpGroup(HttpGroupSetting httpGroupSetting) {
        return new HttpGroupAdapter(httpGroupSetting);
    }

    public static String mergerUrlAndParams(String text2, Map<String, String> map) {
        Set<String> setKeySet;
        if (map == null || (setKeySet = map.keySet()) == null || setKeySet.isEmpty()) {
            return text2;
        }
        StringBuilder sb2 = new StringBuilder(text2);
        int iIndexOf = text2.indexOf("?");
        if (iIndexOf == -1) {
            sb2.append("?");
        } else {
            String strSubstring = text2.substring(iIndexOf + 1);
            if (!TextUtils.isEmpty(strSubstring) && !strSubstring.endsWith(ContainerUtils.FIELD_DELIMITER)) {
                sb2.append(ContainerUtils.FIELD_DELIMITER);
            }
        }
        Iterator<String> it = setKeySet.iterator();
        while (it.hasNext()) {
            String next = it.next();
            String text22 = map.get(next);
            if (!TextUtils.equals(next, "body")) {
                sb2.append(next);
                sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb2.append(text22);
                if (it.hasNext()) {
                    sb2.append(ContainerUtils.FIELD_DELIMITER);
                }
            }
        }
        if (sb2.charAt(sb2.length() - 1) == '&') {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public static void setCookies(String text2) {
    }

    public abstract HttpRequest add(HttpSetting httpSetting);

    public HttpRequest add(String text2, JSONObject json2, OnAllListener onAllListener) {
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setFunctionId(text2);
        httpSetting.setJsonParams(json2);
        httpSetting.setListener(onAllListener);
        return add(httpSetting);
    }

    protected void addCompletesCount() {
        this.completesCount++;
        if (OKLog.I) {
            OKLog.i("HttpGroup", "addCompletesCount -->> " + this + "completesCount:" + this.completesCount + ", httpCount:" + this.httpCount);
        }
        if (this.completesCount == 1) {
            onFirstRequestComplete();
        }
        if (this.completesCount == this.httpCount) {
            onComplete();
        }
    }

    protected void addRequest(int index, HttpRequest httpRequest) {
        ConcurrentHashMap<Integer, HttpRequest> concurrentHashMap = this.requests;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(Integer.valueOf(index), httpRequest);
        }
    }

    public abstract void clearCache(String text2);

    public abstract HttpRequest execute(HttpSetting httpSetting);

    public HttpGroupSetting getHttpGroupSetting() {
        return this.httpGroupSetting;
    }

    public abstract boolean isCacheExpired(String text2);

    protected void onComplete() {
        OnGroupCompleteListener onGroupCompleteListener = this.onGroupCompleteListener;
        if (onGroupCompleteListener != null) {
            onGroupCompleteListener.onComplete();
        }
    }

    public void onDestroy() {
        ConcurrentHashMap<Integer, HttpRequest> concurrentHashMap = this.requests;
        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
            Iterator<Map.Entry<Integer, HttpRequest>> it = this.requests.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().stop();
            }
            this.requests.clear();
        }
        HttpGroupSetting httpGroupSetting = this.httpGroupSetting;
        if (httpGroupSetting != null) {
            httpGroupSetting.setMyActivity(null);
            this.httpGroupSetting.setProgressBarRootLayout(null);
        }
    }

    protected void onFirstRequestComplete() {
        OnGroupFirstRequestCompleteListener onGroupFirstRequestCompleteListener = this.onGroupFirstRequestCompleteListener;
        if (onGroupFirstRequestCompleteListener != null) {
            onGroupFirstRequestCompleteListener.onFirstLoadComplete();
        }
    }

    protected void onStart() {
        OnGroupStartListener onGroupStartListener = this.onGroupStartListener;
        if (onGroupStartListener != null) {
            onGroupStartListener.onStart();
        }
    }

    protected void removeRequest(int index) {
        ConcurrentHashMap<Integer, HttpRequest> concurrentHashMap = this.requests;
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(Integer.valueOf(index));
        }
    }

    public abstract HttpRequest runImmediate(HttpSetting httpSetting);

    public void setOnGroupCompleteListener(OnGroupCompleteListener onGroupCompleteListener) {
        this.onGroupCompleteListener = onGroupCompleteListener;
    }

    public void setOnGroupFirstRequestCompleteListener(OnGroupFirstRequestCompleteListener onGroupFirstRequestCompleteListener) {
        this.onGroupFirstRequestCompleteListener = onGroupFirstRequestCompleteListener;
    }

    public void setOnGroupStartListener(OnGroupStartListener onGroupStartListener) {
        this.onGroupStartListener = onGroupStartListener;
    }

    public abstract HttpResponse syncExecute(HttpSetting httpSetting) throws HttpError;
}
