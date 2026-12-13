package com.jingdong.web.sdk.webkit;

import androidx.annotation.Nullable;
import com.jingdong.web.sdk.internal.interfaces.IDongWebBackForwardList;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/WebBackForwardList.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`iDongWebBackForwardListField`、`webBackForwardListField`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCurrentIndex</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCurrentItem</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getItemAtIndex</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getSize</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WebBackForwardList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IDongWebBackForwardList iDongWebBackForwardListField;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.webkit.WebBackForwardList webBackForwardListField;

    public WebBackForwardList(IDongWebBackForwardList iDongWebBackForwardList, android.webkit.WebBackForwardList webBackForwardList) {
        this.iDongWebBackForwardListField = iDongWebBackForwardList;
        this.webBackForwardListField = webBackForwardList;
    }

    public int getCurrentIndex() {
        IDongWebBackForwardList iDongWebBackForwardList = this.iDongWebBackForwardListField;
        if (iDongWebBackForwardList != null) {
            return iDongWebBackForwardList.getCurrentIndex();
        }
        android.webkit.WebBackForwardList webBackForwardList = this.webBackForwardListField;
        if (webBackForwardList != null) {
            return webBackForwardList.getCurrentIndex();
        }
        return 0;
    }

    @Nullable
    public WebHistoryItem getCurrentItem() {
        IDongWebBackForwardList iDongWebBackForwardList = this.iDongWebBackForwardListField;
        if (iDongWebBackForwardList != null) {
            if (iDongWebBackForwardList.getCurrentItem() != null) {
                return new WebHistoryItem(this.iDongWebBackForwardListField.getCurrentItem(), null);
            }
            return null;
        }
        android.webkit.WebBackForwardList webBackForwardList = this.webBackForwardListField;
        if (webBackForwardList == null || webBackForwardList.getCurrentItem() == null) {
            return null;
        }
        return new WebHistoryItem(null, this.webBackForwardListField.getCurrentItem());
    }

    public WebHistoryItem getItemAtIndex(int index) {
        IDongWebBackForwardList iDongWebBackForwardList = this.iDongWebBackForwardListField;
        if (iDongWebBackForwardList != null) {
            if (iDongWebBackForwardList.getItemAtIndex(index) != null) {
                return new WebHistoryItem(this.iDongWebBackForwardListField.getItemAtIndex(index), null);
            }
            return null;
        }
        android.webkit.WebBackForwardList webBackForwardList = this.webBackForwardListField;
        if (webBackForwardList == null || webBackForwardList.getItemAtIndex(index) == null) {
            return null;
        }
        return new WebHistoryItem(null, this.webBackForwardListField.getItemAtIndex(index));
    }

    public int getSize() {
        IDongWebBackForwardList iDongWebBackForwardList = this.iDongWebBackForwardListField;
        if (iDongWebBackForwardList != null) {
            return iDongWebBackForwardList.getSize();
        }
        android.webkit.WebBackForwardList webBackForwardList = this.webBackForwardListField;
        if (webBackForwardList != null) {
            return webBackForwardList.getSize();
        }
        return 0;
    }
}
