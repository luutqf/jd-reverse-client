package com.jingdong.common.utils;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.jingdong.common.BaseApplication;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/utils/UseCacheHttpGroupUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（34 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onEndInside</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>reLoadData</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>addUseCache</code></td><td>4</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getBussinessId</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getCacheTime</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getErrorDialogType</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getInterval</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getMd5Cachekey</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isNetBack</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isNotifyUser</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isOnlyNetData</code></td><td>0</td></tr>
 * <tr><td>12</td><td>protected</td><td><code>onCacheError</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onStop</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setBussinessId</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>setCacheTime</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>setErrorDialogType</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>setHost</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>setInterval</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>setIsProduct</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>setLoadingContainer</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>setMd5Cachekey</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>setNeedError</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>setNotifyUser</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>setOnlyNetData</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>setOnlyUseCache</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>setResponseMd5</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>setUseLocalCookie</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>addUseCache</code></td><td>5</td></tr>
 * <tr><td>34</td><td>public</td><td><code>addUseCache</code></td><td>6</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UseCacheHttpGroupUtil implements HttpGroup.OnCommonListener {
    private static final String MORE_PARAMES_RESPONSE_MD5 = "responseMd5";
    private static final String TAG = "UseCacheHttpGroupUtil";
    private long cacheTime;
    private String functionID;
    private HttpGroup group;
    private String host;
    private String md5Cachekey;
    private HttpGroup.OnCommonListener onAllListener;
    private String param;
    private String responseMd5;
    private boolean isOnlyNetData = false;
    private int interval = 0;
    private boolean isNetBack = false;
    private boolean isOnlyCache = false;
    private boolean isUseLocalCookie = false;
    private boolean isPost = true;
    private boolean needError = false;
    private boolean isNotifyUser = false;
    private int errorDialogType = 0;
    private int bussinessId = -1;
    private ViewGroup loadingContainer = null;
    private boolean isProduct = false;
    private boolean useFastJSON = false;
    private boolean hasStop = false;

    public interface UseCacheListener extends HttpGroup.OnCommonListener {
        void onEndWithoutUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEndInside(HttpResponse httpResponse) {
        if (this.onAllListener != null) {
            if (OKLog.D) {
                OKLog.d(TAG, " onEndInside --->before responseMd5 : " + this.responseMd5);
            }
            if (this.onAllListener instanceof UseCacheListener) {
                this.responseMd5 = Md5Encrypt.md5(httpResponse.getString());
                Object obj = httpResponse.getMoreParams().get(MORE_PARAMES_RESPONSE_MD5);
                if (OKLog.D) {
                    OKLog.i(TAG, " onEndInside ---> getJSONObject :  " + httpResponse.getString());
                    OKLog.i(TAG, " onEndInside ---> responseMd5 :  " + this.responseMd5);
                    OKLog.i(TAG, " onEndInside ---> lastResponseMd5 :  " + obj);
                }
                if (obj != null && TextUtils.equals(this.responseMd5, (String) obj)) {
                    if (OKLog.D) {
                        OKLog.i(TAG, " onEndInside ---> equals in ");
                    }
                    ((UseCacheListener) this.onAllListener).onEndWithoutUpdate();
                    return;
                }
            }
            if (OKLog.D) {
                OKLog.d(TAG, " onEndInside --->after responseMd5 : " + this.responseMd5);
                OKLog.d(TAG, " onEndInside --->after onAllListener : " + this.onAllListener);
            }
            this.onAllListener.onEnd(httpResponse);
        }
    }

    private boolean reLoadData() {
        if (this.isOnlyNetData || this.isOnlyCache) {
            return false;
        }
        this.isOnlyNetData = true;
        addUseCache(this.group, this.functionID, this.param, this.isPost, this.useFastJSON, this.onAllListener);
        return true;
    }

    public HttpSetting addUseCache(HttpGroup httpGroup, String text2, String text22, HttpGroup.OnCommonListener onCommonListener) {
        return addUseCache(httpGroup, text2, text22, true, onCommonListener);
    }

    public int getBussinessId() {
        return this.bussinessId;
    }

    public long getCacheTime() {
        return this.cacheTime;
    }

    public int getErrorDialogType() {
        return this.errorDialogType;
    }

    public int getInterval() {
        return this.interval;
    }

    public String getMd5Cachekey() {
        return this.md5Cachekey;
    }

    public boolean isNetBack() {
        return this.isNetBack;
    }

    public boolean isNotifyUser() {
        return this.isNotifyUser;
    }

    public boolean isOnlyNetData() {
        return this.isOnlyNetData;
    }

    protected void onCacheError() {
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
    public void onEnd(final HttpResponse httpResponse) {
        if (httpResponse.isCache()) {
            if (this.isProduct) {
                this.isNetBack = false;
            }
            reLoadData();
            BaseApplication.getHandler().postDelayed(new Runnable() { // from class: com.jingdong.common.utils.UseCacheHttpGroupUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    if (UseCacheHttpGroupUtil.this.isNetBack || UseCacheHttpGroupUtil.this.hasStop) {
                        return;
                    }
                    UseCacheHttpGroupUtil.this.onEndInside(httpResponse);
                }
            }, this.interval);
            return;
        }
        this.isNetBack = true;
        if (this.hasStop) {
            return;
        }
        onEndInside(httpResponse);
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
    public void onError(HttpError httpError) {
        if (OKLog.D) {
            OKLog.d(TAG, "addUseCache -->> onError() " + httpError);
            OKLog.d(TAG, "addUseCache -->> functionID() " + this.functionID);
            OKLog.d(TAG, "addUseCache -->> param() " + this.param);
        }
        if (reLoadData()) {
            return;
        }
        if (this.needError) {
            this.isNetBack = true;
        }
        HttpGroup.OnCommonListener onCommonListener = this.onAllListener;
        if (onCommonListener != null) {
            onCommonListener.onError(httpError);
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
    public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
        HttpGroup.OnCommonListener onCommonListener = this.onAllListener;
        if (onCommonListener != null) {
            onCommonListener.onReady(httpSettingParams);
        }
    }

    public void onStart() {
        this.hasStop = false;
    }

    public void onStop() {
        this.hasStop = true;
    }

    public void setBussinessId(int index) {
        this.bussinessId = index;
    }

    public void setCacheTime(long value) {
        this.cacheTime = value;
    }

    public void setErrorDialogType(int index) {
        this.errorDialogType = index;
    }

    public void setHost(String text2) {
        this.host = text2;
    }

    public void setInterval(int index) {
        this.interval = index;
    }

    public void setIsProduct(boolean flag) {
        this.isProduct = flag;
    }

    public void setLoadingContainer(ViewGroup viewGroup) {
        this.loadingContainer = viewGroup;
    }

    public void setMd5Cachekey(String text2) {
        this.md5Cachekey = text2;
    }

    public void setNeedError(boolean flag) {
        this.needError = flag;
    }

    public void setNotifyUser(boolean flag) {
        this.isNotifyUser = flag;
    }

    public void setOnlyNetData(boolean flag) {
        this.isOnlyNetData = flag;
    }

    public void setOnlyUseCache(boolean flag) {
        this.isOnlyCache = flag;
    }

    public void setResponseMd5(String text2) {
        this.responseMd5 = text2;
    }

    public void setUseLocalCookie(boolean flag) {
        this.isUseLocalCookie = flag;
    }

    public HttpSetting addUseCache(HttpGroup httpGroup, String text2, String text22, boolean flag, HttpGroup.OnCommonListener onCommonListener) {
        return addUseCache(httpGroup, text2, text22, flag, false, onCommonListener);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00ce, please report this as an issue */
    public HttpSetting addUseCache(HttpGroup httpGroup, String text2, String text22, boolean flag, boolean flag12, HttpGroup.OnCommonListener onCommonListener) {
        this.group = httpGroup;
        this.functionID = text2;
        this.onAllListener = onCommonListener;
        this.isPost = flag;
        this.useFastJSON = flag12;
        HttpSetting httpSetting = new HttpSetting();
        if (flag) {
            httpSetting.setFunctionId(text2);
            if (!TextUtils.isEmpty(text22)) {
                httpSetting.setJsonParams(JsonParser.parseParamsJsonFromString(text22));
            }
            if (!TextUtils.isEmpty(this.host)) {
                httpSetting.setHost(this.host);
            }
        } else {
            httpSetting.setPost(false);
            httpSetting.setFinalUrl(text2);
            httpSetting.setUrl(text2);
        }
        this.param = text22;
        if (flag12) {
            httpSetting.setUseFastJsonParser(true);
        }
        if (!TextUtils.isEmpty(getMd5Cachekey())) {
            httpSetting.setMd5(getMd5Cachekey());
        }
        httpSetting.setListener(this);
        if (this.isProduct) {
            ViewGroup viewGroup = this.loadingContainer;
            if (viewGroup != null) {
                httpSetting.setProgressBarRootLayout(viewGroup);
            }
        } else {
            httpSetting.setEffect(0);
        }
        httpSetting.setNotifyUser(this.isNotifyUser);
        if (getBussinessId() == -1) {
            if (getCacheTime() == 0) {
                httpSetting.setForeverCache(true);
            }
            httpSetting.setLocalFileCache(true);
            httpSetting.setUseLocalCookies(this.isUseLocalCookie);
            CommonBase.handleHomeConnectReadTimeByNetType(httpSetting);
            if (this.isOnlyNetData || this.isOnlyCache) {
                httpSetting.setCacheMode(0);
            } else {
                httpSetting.setCacheMode(2);
            }
            httpSetting.setNeedGlobalInitialization(false);
            if (OKLog.D) {
                OKLog.i(TAG, " addUseCache ---> responseMd5 :  " + this.responseMd5);
            }
            if (!TextUtils.isEmpty(this.responseMd5)) {
                HashMap map = new HashMap();
                map.put(MORE_PARAMES_RESPONSE_MD5, this.responseMd5);
                httpSetting.setMoreParams(map);
            }
            httpGroup.add(httpSetting);
            return httpSetting;
        }
        if (OKLog.D) {
            OKLog.d(TAG, " -->>set cache time  getCacheTime() : " + getCacheTime());
        }
        httpSetting.setBussinessId(getBussinessId());
        httpSetting.setLocalFileCacheTime(getCacheTime());
        httpSetting.setLocalFileCache(true);
        httpSetting.setUseLocalCookies(this.isUseLocalCookie);
        CommonBase.handleHomeConnectReadTimeByNetType(httpSetting);
        if (this.isOnlyNetData) {
            httpSetting.setCacheMode(0);
        } else {
            httpSetting.setCacheMode(0);
        }
        httpSetting.setNeedGlobalInitialization(false);
        if (OKLog.D) {
            OKLog.i(TAG, " addUseCache ---> responseMd5 :  " + this.responseMd5);
        }
        if (!TextUtils.isEmpty(this.responseMd5)) {
            HashMap map2 = new HashMap();
            map2.put(MORE_PARAMES_RESPONSE_MD5, this.responseMd5);
            httpSetting.setMoreParams(map2);
        }
        httpGroup.add(httpSetting);
        return httpSetting;
    }
}
