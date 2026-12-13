package com.jingdong.common.network;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.dependency.ILoginUserController;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpGroupSetting;
import com.jingdong.jdsdk.network.toolbox.HttpRequest;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.NetUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/network/HttpErrorAlertController.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createController</code></td><td>3</td></tr>
 * <tr><td>2</td><td>protected</td><td><code>actionCancel</code></td><td>0</td></tr>
 * <tr><td>3</td><td>protected</td><td><code>actionCommon</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>5</td><td>protected</td><td><code>actionRetry</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>init</code></td><td>4</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onClick</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onNegativeButtonClick</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onPositiveButtonClick</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setSynchronizHTTP</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>alertErrorDialog</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>notifyUser</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>throwError</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onFailure</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onSuccess</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpErrorAlertController implements HttpGroup.HttpErrorAlertControllerInterface {
    private static final HashMap<String, ArrayList<HttpGroup.HttpErrorAlertListener>> alertDialogStateMap = new HashMap<>();
    private HttpGroupSetting httpGroupSetting;
    private HttpRequest httpRequest;
    private HttpSetting httpSetting;
    private HttpGroup.HttpErrorAlertListener listener;

    public static class Factory implements HttpGroup.HttpErrorAlertControllerFactory {
        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.HttpErrorAlertControllerFactory
        public HttpGroup.HttpErrorAlertControllerInterface createController(HttpGroupSetting httpGroupSetting, HttpSetting httpSetting, HttpRequest httpRequest) {
            return new HttpErrorAlertController(httpGroupSetting, httpSetting, httpRequest);
        }
    }

    class HttpDialogController extends AbsDialogController {
        protected ArrayList<HttpGroup.HttpErrorAlertListener> httpErrorAlertListeners;
        private boolean isSynchronizHTTP = true;
        protected Activity myActivity;
        protected String myActivityTag;

        HttpDialogController() {
        }

        protected void actionCancel() {
            actionCommon(false);
        }

        protected void actionCommon(boolean flag) {
            Activity myActivity = HttpErrorAlertController.this.httpGroupSetting.getMyActivity();
            if (myActivity != null) {
                myActivity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.network.HttpErrorAlertController.HttpDialogController.3
                    @Override // java.lang.Runnable
                    public void run() {
                        HttpDialogController.this.dismiss();
                    }
                });
            }
            if (OKLog.D) {
                OKLog.d("HttpGroup", "id:" + HttpErrorAlertController.this.httpSetting.getId() + "- notifyUser() retry -->> httpErrorAlertListeners.size() = " + this.httpErrorAlertListeners.size());
            }
            synchronized (HttpErrorAlertController.alertDialogStateMap) {
                for (int index = 0; index < this.httpErrorAlertListeners.size(); index++) {
                    try {
                        HttpGroup.HttpErrorAlertListener httpErrorAlertListener = this.httpErrorAlertListeners.get(index);
                        if (flag) {
                            httpErrorAlertListener.reTry();
                        } else {
                            httpErrorAlertListener.sendError();
                        }
                    } catch (Throwable error2) {
                        throw error2;
                    }
                }
                HttpErrorAlertController.alertDialogStateMap.remove(this.myActivityTag);
            }
        }

        protected void actionRetry() {
            actionCommon(true);
        }

        public void init(ArrayList<HttpGroup.HttpErrorAlertListener> arrayList, Activity activity, String text2, AbsDialogController.IDialog iDialog) {
            this.myActivity = activity;
            this.httpErrorAlertListeners = arrayList;
            this.myActivityTag = text2;
            init(activity, iDialog);
            setOnPositiveClickListener(new DialogInterface.OnClickListener() { // from class: com.jingdong.common.network.HttpErrorAlertController.HttpDialogController.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int index) {
                    HttpDialogController.this.onPositiveButtonClick();
                }
            });
            setOnNegativeClickListener(new DialogInterface.OnClickListener() { // from class: com.jingdong.common.network.HttpErrorAlertController.HttpDialogController.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int index) {
                    HttpDialogController.this.onNegativeButtonClick();
                }
            });
        }

        public void onNegativeButtonClick() {
            final Activity myActivity;
            actionCancel();
            if (HttpErrorAlertController.this.httpSetting.getAlertErrorDialogType() != 2 || (myActivity = HttpErrorAlertController.this.httpGroupSetting.getMyActivity()) == null) {
                return;
            }
            myActivity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.network.HttpErrorAlertController.HttpDialogController.4
                @Override // java.lang.Runnable
                public void run() {
                    myActivity.finish();
                }
            });
        }

        public void onPositiveButtonClick() {
            if (HttpErrorAlertController.this.httpSetting.getAlertErrorDialogType() != 3) {
                actionRetry();
                return;
            }
            actionCancel();
            Activity myActivity = HttpErrorAlertController.this.httpGroupSetting.getMyActivity();
            if (myActivity != null) {
                myActivity.startActivity(new Intent("android.settings.SETTINGS"));
            }
        }

        public void setSynchronizHTTP(boolean flag) {
            this.isSynchronizHTTP = flag;
        }
    }

    public HttpErrorAlertController(HttpGroupSetting httpGroupSetting, HttpSetting httpSetting, HttpRequest httpRequest) {
        this.httpGroupSetting = httpGroupSetting;
        this.httpSetting = httpSetting;
        this.httpRequest = httpRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public void alertErrorDialog(HttpError httpError) {
        String message;
        String text2;
        if (!NetUtils.isNetworkAvailable() || !this.httpSetting.isNotifyUser()) {
            this.listener.sendError();
            return;
        }
        if (OKLog.D) {
            OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- alertErrorDialog() -->> true");
        }
        HttpDialogController httpDialogController = new HttpDialogController();
        httpDialogController.setCanceledOnTouchOutside(false);
        if (!TextUtils.isEmpty(httpError.getMessage())) {
            message = httpError.getMessage();
        } else if (httpError.getErrorCode() == 4) {
            message = StringUtil.alert_message_poor_data_error;
        } else if (httpError.getErrorCode() == 33) {
            message = StringUtil.alert_message_no_login_error_2;
        } else if (httpError.getErrorCode() == 4) {
            message = StringUtil.message_no_network;
        } else if (httpError.getErrorCode() == 11) {
            message = StringUtil.alert_message_default_error;
        } else {
            message = StringUtil.alert_message_default_error;
            try {
                message = String.format(StringUtil.alert_message_default_error_with_code, Integer.valueOf(httpError.getJsonCode()));
            } catch (Throwable unused) {
            }
        }
        httpDialogController.setMessage(message);
        if (this.httpSetting.getAlertErrorDialogType() != 1 && httpError.getErrorCode() != 33) {
            if (this.httpSetting.getAlertErrorDialogType() == 0) {
                httpDialogController.setPositiveButton(StringUtil.retry);
                text2 = this.httpSetting.isNotifyUserWithExit() ? StringUtil.exit : StringUtil.cancel;
            } else if (this.httpSetting.getAlertErrorDialogType() == 2) {
                httpDialogController.setPositiveButton(StringUtil.retry);
                text2 = StringUtil.back_page;
            } else if (this.httpSetting.getAlertErrorDialogType() == 3) {
                httpDialogController.setSynchronizHTTP(false);
                httpDialogController.setPositiveButton(StringUtil.go_setup);
            }
            notifyUser(httpDialogController);
        }
        httpDialogController.setPositiveButton(StringUtil.retry);
        text2 = StringUtil.f36733ok;
        httpDialogController.setNegativeButton(text2);
        notifyUser(httpDialogController);
    }

    private void notifyUser(final HttpDialogController httpDialogController) {
        String myActivityTag;
        Activity myActivity;
        boolean flag;
        final ArrayList<HttpGroup.HttpErrorAlertListener> arrayList;
        if (this.httpSetting.showDialogOnTopWindow()) {
            myActivity = JDHttpTookit.getEngine().getAppProxy().getCurrentMyActivity();
            myActivityTag = myActivity != null ? myActivity.toString() : "";
        } else {
            myActivityTag = this.httpGroupSetting.getMyActivityTag();
            myActivity = this.httpGroupSetting.getMyActivity();
        }
        final String text2 = myActivityTag;
        boolean zIsStop = this.httpRequest.isStop();
        if (myActivity == null || zIsStop) {
            this.listener.sendError();
            return;
        }
        HashMap<String, ArrayList<HttpGroup.HttpErrorAlertListener>> map = alertDialogStateMap;
        synchronized (map) {
            try {
                ArrayList<HttpGroup.HttpErrorAlertListener> arrayList2 = map.get(text2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    map.put(text2, arrayList2);
                    flag = true;
                } else {
                    flag = false;
                }
                arrayList = arrayList2;
                arrayList.add(this.listener);
            } catch (Throwable error2) {
                throw error2;
            }
        }
        if (OKLog.D) {
            OKLog.d("HttpGroup", "id:" + this.httpSetting.getId() + "- notifyUser() -->> result = " + flag);
        }
        if (flag) {
            final Activity activity = myActivity;
            myActivity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.network.HttpErrorAlertController.2
                @Override // java.lang.Runnable
                public void run() {
                    httpDialogController.init(arrayList, activity, text2, JDHttpTookit.getEngine().getHttpErrorDialogImpl());
                    if (HttpErrorAlertController.this.httpRequest.isStop()) {
                        return;
                    }
                    httpDialogController.show();
                }
            });
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.HttpErrorAlertControllerInterface
    public void throwError(final HttpError httpError, final HttpGroup.HttpErrorAlertListener httpErrorAlertListener) {
        if (httpErrorAlertListener == null) {
            throw new IllegalArgumentException("HttpErrorAlertListener is not null");
        }
        this.listener = httpErrorAlertListener;
        if (OKLog.I) {
            OKLog.i("HttpGroup", "id:" + this.httpSetting.getId() + "- HttpError -->> " + httpError);
        }
        if (httpError.getErrorCode() == 33) {
            JDHttpTookit.getEngine().getLoginUserControllerImpl().logoutOnlineInfo(this.httpSetting.getFunctionId(), new ILoginUserController.ILoginStateChecker() { // from class: com.jingdong.common.network.HttpErrorAlertController.1
                @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController.ILoginStateChecker
                public void onFailure() {
                    HttpErrorAlertController.this.alertErrorDialog(httpError);
                }

                @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController.ILoginStateChecker
                public void onSuccess() {
                    httpErrorAlertListener.sendError();
                }
            });
        } else {
            alertErrorDialog(httpError);
        }
    }
}
