package com.jingdong.common.utils;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.jingdong.common.BaseApplication;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.ui.JDDialog;
import com.jingdong.common.ui.JDDialogFactory;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.utils.NetUtils;
import com.jingdong.jdsdk.widget.JDToast;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.tracker.EventCollector;

/**
 * 逆向注释：`com/jingdong/common/utils/ApplicationUpgradeHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`APP_APK_SIZE`、`APP_INSTALL_FILE`、`APP_UPDATE_CLICK_TS`、`APP_UPDATE_FAILED`、`APP_URL`、`APP_VERSION`、`INSTALL_REQUEST_CODE`、`WIFI_AUTO_UPDATE_SERVICE`、`mIDialogShow`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onClick</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>checkDialogIsShowing</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>initDataAndDialog</code></td><td>4</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onKey</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onDismiss</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>tryDownloadAndInstall</code></td><td>5</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ApplicationUpgradeHelper {
    private static final double ALL_DAY_HOUR = 24.0d;
    public static final String APP_APK_SIZE = "app_apksize";
    public static final String APP_INSTALL_FILE = "jd_app_install_file";
    public static final String APP_UPDATE_CLICK_TS = "APP_UPDATE_CLICK_TS";
    public static final String APP_UPDATE_FAILED = "jd_app_update_failed";
    public static final String APP_URL = "app_url";
    public static final String APP_VERSION = "app_version";
    public static final int INSTALL_REQUEST_CODE = 1001;
    private static final int MUST_UPDATE = 1;
    private static final String TAG = "ApplicationUpgradeHelper";
    private static final String UPGRADE_KEY = "Akd@*168MedT$Q9Vj";
    public static final String WIFI_AUTO_UPDATE_SERVICE = "com.jingdong.app.mall.service.PausableDownloadService";
    private static JDDialog alertDialog;
    private static Bundle mBundle;
    private static String mDownloadUrl;
    public static IDialogShow mIDialogShow;
    private static IMyActivity mMyActivity;
    private static int upgradeState;
    private static Integer mApkSize = -1;
    private static boolean isCancel = false;
    private static View.OnClickListener negClickListener = new View.OnClickListener() { // from class: com.jingdong.common.utils.ApplicationUpgradeHelper.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EventCollector.onViewPreClickedStatic(view);
            if (OKLog.D) {
                OKLog.d(ApplicationUpgradeHelper.TAG, "onClick() BUTTON_POSITIVE -->> ");
            }
            ApplicationUpgradeHelper.mBundle.putString(ApplicationUpgradeHelper.APP_UPDATE_CLICK_TS, ExceptionReporter.getCurrentMicrosecond());
            if (NetUtils.isNetworkAvailable()) {
                Intent intent = new Intent(ApplicationUpgradeHelper.WIFI_AUTO_UPDATE_SERVICE);
                intent.putExtras(ApplicationUpgradeHelper.mBundle);
                ApplicationUpgradeHelper.mMyActivity.getThisActivity().startService(intent);
            } else {
                BaseApplication.getHandler().post(new Runnable() { // from class: com.jingdong.common.utils.ApplicationUpgradeHelper.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JDToast jDToast = new JDToast((Context) JdSdk.getInstance().getApplication(), (byte) 1);
                        jDToast.setText(JdSdk.getInstance().getApplication().getString(com.jingdong.app.mall.update.j.field34984));
                        jDToast.setImage((byte) 1);
                        jDToast.show();
                    }
                });
                ExceptionReporter.reportApplicationUpgradeEvent(ApplicationUpgradeHelper.mDownloadUrl, ApplicationUpgradeHelper.mBundle.getString(ApplicationUpgradeHelper.APP_UPDATE_CLICK_TS), "0", "" + ApplicationUpgradeHelper.mApkSize, "0");
            }
            ApplicationUpgradeHelper.alertDialog.dismiss();
        }
    };
    private static View.OnClickListener posClickListener = new View.OnClickListener() { // from class: com.jingdong.common.utils.ApplicationUpgradeHelper.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EventCollector.onViewPreClickedStatic(view);
            if (OKLog.D) {
                OKLog.d(ApplicationUpgradeHelper.TAG, "onClick() BUTTON_NEGATIVE -->> ");
            }
            ExceptionReporter.reportApplicationUpgradeEvent("", "0", ExceptionReporter.getCurrentMicrosecond(), "-1", "0");
            if (ApplicationUpgradeHelper.upgradeState == 1) {
                BaseFrameUtil.exitAll();
            } else {
                boolean unused = ApplicationUpgradeHelper.isCancel = true;
            }
            ApplicationUpgradeHelper.alertDialog.dismiss();
        }
    };

    public static void checkDialogIsShowing(IDialogShow iDialogShow) {
        if (iDialogShow == null) {
            return;
        }
        mIDialogShow = iDialogShow;
        iDialogShow.DialogDismiss(false);
    }

    private static void initDataAndDialog(IMyActivity iMyActivity, String text, Integer num, String text2) {
        mMyActivity = iMyActivity;
        mDownloadUrl = text;
        mApkSize = num;
        isCancel = false;
        JDDialog jDDialogCreateJdDialogWithStyle2 = JDDialogFactory.getInstance().createJdDialogWithStyle2(mMyActivity.getThisActivity(), com.jingdong.jdsdk.res.StringUtil.prompt, "取消", com.jingdong.jdsdk.res.StringUtil.f40417ok);
        alertDialog = jDDialogCreateJdDialogWithStyle2;
        jDDialogCreateJdDialogWithStyle2.messageView.setGravity(3);
        alertDialog.setCancelable(false);
        alertDialog.setOnLeftButtonClickListener(posClickListener);
        alertDialog.setOnRightButtonClickListener(negClickListener);
        alertDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.jingdong.common.utils.ApplicationUpgradeHelper.3
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int index, KeyEvent keyEvent) {
                return true;
            }
        });
        alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.jingdong.common.utils.ApplicationUpgradeHelper.4
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                ApplicationUpgradeHelper.checkDialogIsShowing(ApplicationUpgradeHelper.mIDialogShow);
            }
        });
        alertDialog.show();
    }

    public static void tryDownloadAndInstall(IMyActivity iMyActivity, String text, int index, String text2, String text3) {
        if (OKLog.D) {
            OKLog.d(TAG, "tryUpgrade() -->> ");
        }
        Bundle bundle = new Bundle();
        mBundle = bundle;
        bundle.putString(APP_VERSION, text3);
        mBundle.putString(APP_URL, text);
        mBundle.putInt(APP_APK_SIZE, index);
        initDataAndDialog(iMyActivity, text, Integer.valueOf(index), text3);
        alertDialog.setMessage(text2);
        alertDialog.show();
    }
}
