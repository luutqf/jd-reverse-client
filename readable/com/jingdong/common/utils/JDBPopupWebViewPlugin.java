package com.jingdong.common.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jd.lib.annotation.DongBridge;
import com.jd.xbridge.base.Destroyable;
import com.jd.xbridge.base.IBridgeCallback;
import com.jd.xbridge.base.IBridgePlugin;
import com.jd.xbridge.base.IBridgeWebView;
import com.jingdong.common.UnLog;
import com.jingdong.common.ui.JDCheckDialog;
import com.jingdong.common.ui.JDDialogFactory;
import com.jingdong.common.unification.router.CallBackListener;
import com.jingdong.common.unification.router.JDRouter;
import com.jingdong.common.unification.router.JDRouterUrlBuilder;
import com.jingdong.sdk.jdtoast.ToastUtils;
import com.jingdong.tracker.EventCollector;
import java.net.URLEncoder;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JDBPopupWebViewPlugin.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（12 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getJsonObject</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onBridgeCallback</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>openJDBottomDialog</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onComplete</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>showDialog</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onClick</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>showToast</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>destroy</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>execute</code></td><td>4</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setCallback</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDBPopupWebViewPlugin implements IBridgePlugin, Destroyable {
    private static final String CLOSE_WEB_POPUP = "closeWebPopup";
    private static final String OPEN_DIALOG = "openDialog";
    private static final String OPEN_WEB_POPUP = "openWebPopup";
    private static final String TAG = "JDBPopupWebViewPlugin";
    private static final String TOAST = "toast";
    private JDBottomDialogCallback callback = null;

    @Nullable
    private static JSONObject getJsonObject(@Nullable String text2) {
        try {
            return new JSONObject(text2);
        } catch (Exception error11) {
            if (UnLog.E) {
                UnLog.e("JDBPopupWebViewPlugin", "getJsonObject:", error11);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$execute$0(IBridgeWebView iBridgeWebView, String text2) {
        openJDBottomDialog(iBridgeWebView.getView().getContext(), text2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$execute$1(IBridgeWebView iBridgeWebView, String text2, IBridgeCallback iBridgeCallback) {
        showDialog(iBridgeWebView.getView().getContext(), text2, iBridgeCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$execute$2() {
        this.callback.closeDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showToast$3(IBridgeWebView iBridgeWebView, String text2) {
        ToastUtils.showToastInCenter(iBridgeWebView.getView().getContext(), text2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String onBridgeCallback(String text2) {
        JSONObject json2 = new JSONObject();
        try {
            json2.put("clickButton", text2);
        } catch (Exception error11) {
            if (UnLog.E) {
                UnLog.e("JDBPopupWebViewPlugin", "onBridgeCallback:", error11);
            }
        }
        return json2.toString();
    }

    private static void openJDBottomDialog(Context context, @Nullable String text2) {
        String strEncode;
        JSONObject jsonObject = getJsonObject(text2);
        if (jsonObject == null) {
            return;
        }
        try {
            strEncode = URLEncoder.encode(jsonObject.optString("url"), "UTF-8");
        } catch (Exception error11) {
            if (UnLog.E) {
                UnLog.e("JDBPopupWebViewPlugin", "openJDBottomDialog: ", error11);
            }
            strEncode = "";
        }
        try {
            JDRouterUrlBuilder jDRouterUrlBuilder = new JDRouterUrlBuilder();
            jDRouterUrlBuilder.setModuleName("JDBPopupModule").setMethodName("webViewDialogShow").putStringParam("url", strEncode).putStringParam("title", jsonObject.optString("title")).putBooleanParam("isPadShowFromRight", jsonObject.optBoolean("isPadShowFromRight", true)).putBooleanParam("showClose", jsonObject.optBoolean("showClose", true));
            JDRouter.build(context, jDRouterUrlBuilder.build()).callBackListener(new CallBackListener() { // from class: com.jingdong.common.utils.JDBPopupWebViewPlugin.1
                @Override // com.jingdong.common.unification.router.CallBackListener
                public void onComplete() {
                }

                @Override // com.jingdong.common.unification.router.CallBackListener
                public void onError(int index) {
                }
            }).open();
        } catch (Exception error12) {
            if (UnLog.E) {
                UnLog.e("JDBPopupWebViewPlugin", "openJDBottomDialog: ", error12);
            }
        }
    }

    private void showDialog(Context context, String text2, @Nullable final IBridgeCallback iBridgeCallback) {
        JSONObject jsonObject = getJsonObject(text2);
        if (jsonObject == null) {
            return;
        }
        try {
            final JDCheckDialog jDCheckDialogCreateJdDialogWithStyle6 = JDDialogFactory.getInstance().createJdDialogWithStyle6(context, jsonObject.optString("title"), jsonObject.optString("content"), jsonObject.optString("leftButtonText"), jsonObject.optString("rightButtonText"));
            jDCheckDialogCreateJdDialogWithStyle6.setAutoElderMode(true);
            jDCheckDialogCreateJdDialogWithStyle6.setAutoDarkMode(true);
            jDCheckDialogCreateJdDialogWithStyle6.setOnLeftButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.JDBPopupWebViewPlugin.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    EventCollector.onViewPreClickedStatic(view);
                    jDCheckDialogCreateJdDialogWithStyle6.dismiss();
                    IBridgeCallback iBridgeCallback2 = iBridgeCallback;
                    if (iBridgeCallback2 != null) {
                        iBridgeCallback2.onSuccess(JDBPopupWebViewPlugin.this.onBridgeCallback("1"));
                    }
                }
            });
            jDCheckDialogCreateJdDialogWithStyle6.setOnRightButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.JDBPopupWebViewPlugin.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    EventCollector.onViewPreClickedStatic(view);
                    jDCheckDialogCreateJdDialogWithStyle6.dismiss();
                    IBridgeCallback iBridgeCallback2 = iBridgeCallback;
                    if (iBridgeCallback2 != null) {
                        iBridgeCallback2.onSuccess(JDBPopupWebViewPlugin.this.onBridgeCallback("2"));
                    }
                }
            });
            jDCheckDialogCreateJdDialogWithStyle6.show();
        } catch (Exception error11) {
            if (UnLog.E) {
                UnLog.e("JDBPopupWebViewPlugin", "showDialog:", error11);
            }
        }
    }

    private static void showToast(@NonNull final IBridgeWebView iBridgeWebView, @Nullable String text2) {
        JSONObject jsonObject;
        if (iBridgeWebView.getView() == null || (jsonObject = getJsonObject(text2)) == null) {
            return;
        }
        final String strOptString = jsonObject.optString("content");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        iBridgeWebView.getView().post(new Runnable() { // from class: com.jingdong.common.utils.o
            @Override // java.lang.Runnable
            public final void run() {
                JDBPopupWebViewPlugin.lambda$showToast$3(iBridgeWebView, strOptString);
            }
        });
    }

    @Override // com.jd.xbridge.base.Destroyable
    public void destroy() {
        if (this.callback != null) {
            this.callback = null;
        }
    }

    @Override // com.jd.xbridge.base.IBridgePlugin
    public boolean execute(@Nullable final IBridgeWebView iBridgeWebView, @Nullable String text2, @Nullable final String text22, @Nullable final IBridgeCallback iBridgeCallback) {
        if (text2 != null && iBridgeWebView != null && iBridgeWebView.getView() != null) {
            if (TextUtils.equals("toast", text2)) {
                showToast(iBridgeWebView, text22);
                return true;
            }
            if (TextUtils.equals(OPEN_WEB_POPUP, text2)) {
                iBridgeWebView.getView().post(new Runnable() { // from class: com.jingdong.common.utils.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        JDBPopupWebViewPlugin.lambda$execute$0(iBridgeWebView, text22);
                    }
                });
                return true;
            }
            if (TextUtils.equals(OPEN_DIALOG, text2)) {
                iBridgeWebView.getView().post(new Runnable() { // from class: com.jingdong.common.utils.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.field37898.lambda$execute$1(iBridgeWebView, text22, iBridgeCallback);
                    }
                });
                return true;
            }
            if (TextUtils.equals(CLOSE_WEB_POPUP, text2) && this.callback != null) {
                iBridgeWebView.getView().post(new Runnable() { // from class: com.jingdong.common.utils.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.field37902.lambda$execute$2();
                    }
                });
                return true;
            }
        }
        return false;
    }

    public void setCallback(JDBottomDialogCallback jDBottomDialogCallback) {
        this.callback = jDBottomDialogCallback;
    }
}
