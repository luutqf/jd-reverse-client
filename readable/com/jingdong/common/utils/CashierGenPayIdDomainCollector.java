package com.jingdong.common.utils;

import androidx.annotation.Keep;
import com.jingdong.common.utils.pay.JumpUtils;
import com.jingdong.corelib.utils.Log;
import com.jingdong.hybrid.ui.JDWebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/utils/CashierGenPayIdDomainCollector.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getUrlList</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onDestroy</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>preHandHistoryUrl</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CashierGenPayIdDomainCollector {
    private static final String TAG = "CashierGenPayIdDomainCollector";
    private static volatile CashierGenPayIdDomainCollector mInstance;
    private volatile ArrayList<String> mUrlList = new ArrayList<>();

    private CashierGenPayIdDomainCollector() {
    }

    public static CashierGenPayIdDomainCollector getInstance() {
        if (mInstance == null) {
            synchronized (CashierGenPayIdDomainCollector.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new CashierGenPayIdDomainCollector();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return mInstance;
    }

    public synchronized ArrayList<String> getUrlList() {
        return this.mUrlList;
    }

    public synchronized void onDestroy() {
        if (this.mUrlList != null) {
            this.mUrlList.clear();
        }
    }

    public synchronized void preHandHistoryUrl(JDWebView jDWebView, String text) {
        List<String> urlHistory;
        try {
            try {
                if (this.mUrlList != null) {
                    this.mUrlList.clear();
                }
                if (JumpUtils.checkPayHttpHost(text) && this.mUrlList != null && jDWebView != null && (urlHistory = jDWebView.getUrlHistory()) != null && !urlHistory.isEmpty()) {
                    this.mUrlList.addAll(urlHistory);
                }
                if (Log.D && this.mUrlList != null && !this.mUrlList.isEmpty()) {
                    Iterator<String> it = this.mUrlList.iterator();
                    while (it.hasNext()) {
                        Log.d(TAG, it.next());
                    }
                }
            } catch (Exception error11) {
                if (Log.E) {
                    error11.printStackTrace();
                }
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }
}
