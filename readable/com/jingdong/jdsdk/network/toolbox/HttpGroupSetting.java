package com.jingdong.jdsdk.network.toolbox;

import android.app.Activity;
import android.view.ViewGroup;
import com.jingdong.jdsdk.network.utils.HttpUiBaseHelper;
import java.lang.ref.WeakReference;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/HttpGroupSetting.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`PRIORITY_FILE`、`PRIORITY_IMAGE`、`PRIORITY_JSON`、`TOP_PRIORITY`、`TYPE_ADVERTISE`、`TYPE_BYTE_ARRAY`、`TYPE_FILE`、`TYPE_HYBRID_SSE`、`TYPE_IMAGE`、`TYPE_JDSP`、`TYPE_JSON`、`TYPE_JSON_ARRAY`。
 *
 * <h3>成员方法（12 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getHttpErrorAlertControllerFactory</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getHttpUiHelper</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getMyActivity</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getMyActivityTag</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getPriority</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getProgressBarRootLayout</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getType</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setHttpErrorAlertControllerFactory</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setMyActivity</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setPriority</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setProgressBarRootLayout</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setType</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpGroupSetting {
    public static final int PRIORITY_FILE = 500;
    public static final int PRIORITY_IMAGE = 5000;
    public static final int PRIORITY_JSON = 1000;
    public static final int TOP_PRIORITY = 10000;
    public static final int TYPE_ADVERTISE = 6000;
    public static final int TYPE_BYTE_ARRAY = 2000;
    public static final int TYPE_FILE = 500;
    public static final int TYPE_HYBRID_SSE = 6003;
    public static final int TYPE_IMAGE = 5000;
    public static final int TYPE_JDSP = 6004;
    public static final int TYPE_JSON = 1000;
    public static final int TYPE_JSON_ARRAY = 1001;
    public static final int TYPE_QUICK_CHANNEL = 6001;
    public static final int TYPE_SSE = 6002;
    private HttpGroup.HttpErrorAlertControllerFactory httpErrorAlertControllerFactory;
    private HttpUiBaseHelper httpUiHelper;
    private WeakReference<Activity> myActivity;
    private int priority;
    private WeakReference<ViewGroup> progressBarRootLayout;
    private int type;

    public HttpGroupSetting(HttpUiBaseHelper httpUiBaseHelper) {
        this.httpUiHelper = httpUiBaseHelper;
    }

    public HttpGroup.HttpErrorAlertControllerFactory getHttpErrorAlertControllerFactory() {
        return this.httpErrorAlertControllerFactory;
    }

    public HttpUiBaseHelper getHttpUiHelper() {
        return this.httpUiHelper;
    }

    public Activity getMyActivity() {
        WeakReference<Activity> weakReference = this.myActivity;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public String getMyActivityTag() {
        Activity myActivity = getMyActivity();
        if (myActivity != null) {
            return myActivity.toString();
        }
        return null;
    }

    public int getPriority() {
        return this.priority;
    }

    public ViewGroup getProgressBarRootLayout() {
        WeakReference<ViewGroup> weakReference = this.progressBarRootLayout;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int getType() {
        return this.type;
    }

    public void setHttpErrorAlertControllerFactory(HttpGroup.HttpErrorAlertControllerFactory httpErrorAlertControllerFactory) {
        this.httpErrorAlertControllerFactory = httpErrorAlertControllerFactory;
    }

    public void setMyActivity(Activity activity) {
        if (activity != null) {
            this.myActivity = new WeakReference<>(activity);
        }
    }

    public void setPriority(int index) {
        this.priority = index;
    }

    public void setProgressBarRootLayout(ViewGroup viewGroup) {
        this.progressBarRootLayout = new WeakReference<>(viewGroup);
    }

    public void setType(int index) {
        this.type = index;
        if (this.priority == 0) {
            int index12 = 1000;
            if (index != 1000) {
                index12 = 5000;
                if (index != 5000) {
                    return;
                }
            }
            setPriority(index12);
        }
    }
}
