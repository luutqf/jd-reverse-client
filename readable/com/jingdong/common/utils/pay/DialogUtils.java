package com.jingdong.common.utils.pay;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.jingdong.common.R;
import com.jingdong.common.ui.JDCheckDialog;
import com.jingdong.common.ui.JDDialog;
import com.jingdong.common.ui.JDDialogFactory;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.tracker.EventCollector;

/**
 * 逆向注释：`com/jingdong/common/utils/pay/DialogUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>createJDDialog</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onClick</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>createJDDialogWithMessage</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>createJDDialogX</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>dismiss</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>showDialog</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>showDialogWithMessage</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>showDialogX</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DialogUtils {
    private static final String TAG = "DialogUtils";
    private String allPayUrl;
    private CashDeskConfig cashDeskConfig;
    private DialogListener dialogListener;
    private JDDialog jdDialog;
    private JDDialog jdDialogWithMessage;
    private JDDialog jdDialogX;
    private String leftButtonText;
    private String message;
    private String rightButtonText;
    private String title;

    public DialogUtils(Context context, CashDeskConfig cashDeskConfig, String text2, DialogListener dialogListener) {
        this.dialogListener = dialogListener;
        this.cashDeskConfig = cashDeskConfig;
        this.title = !TextUtils.isEmpty(cashDeskConfig.title) ? cashDeskConfig.title : context.getResources().getString(R.string.dialog_title_pay);
        this.rightButtonText = !TextUtils.isEmpty(cashDeskConfig.rightBtn) ? cashDeskConfig.rightBtn : context.getResources().getString(R.string.dialog_cancel_pay);
        this.leftButtonText = !TextUtils.isEmpty(cashDeskConfig.leftBtn) ? cashDeskConfig.leftBtn : context.getResources().getString(R.string.dialog_continue_pay);
        this.message = text2;
        createJDDialogWithMessage(context);
    }

    private void createJDDialog(Context context) {
        JDDialog jDDialogCreateJdDialogWithStyle2 = JDDialogFactory.getInstance().createJdDialogWithStyle2(context, this.title, this.leftButtonText, this.rightButtonText);
        this.jdDialog = jDDialogCreateJdDialogWithStyle2;
        jDDialogCreateJdDialogWithStyle2.setOnRightButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.pay.DialogUtils.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventCollector.onViewPreClickedStatic(view);
                if (DialogUtils.this.jdDialog != null) {
                    if (DialogUtils.this.dialogListener != null) {
                        DialogUtils.this.dialogListener.doConfirm(DialogUtils.this.cashDeskConfig);
                    }
                    DialogUtils.this.jdDialog.dismiss();
                }
            }
        });
        this.jdDialog.setOnLeftButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.pay.DialogUtils.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventCollector.onViewPreClickedStatic(view);
                if (DialogUtils.this.jdDialog != null) {
                    if (DialogUtils.this.dialogListener != null) {
                        DialogUtils.this.dialogListener.doCancel();
                    }
                    DialogUtils.this.jdDialog.dismiss();
                }
            }
        });
    }

    private void createJDDialogWithMessage(Context context) {
        JDCheckDialog jDCheckDialogCreateJdDialogWithStyle6 = JDDialogFactory.getInstance().createJdDialogWithStyle6(context, this.title, this.message, this.leftButtonText, this.rightButtonText);
        this.jdDialogWithMessage = jDCheckDialogCreateJdDialogWithStyle6;
        jDCheckDialogCreateJdDialogWithStyle6.setOnRightButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.pay.DialogUtils.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventCollector.onViewPreClickedStatic(view);
                if (DialogUtils.this.jdDialogWithMessage != null) {
                    if (DialogUtils.this.dialogListener != null) {
                        DialogUtils.this.dialogListener.doConfirm(DialogUtils.this.cashDeskConfig);
                    }
                    DialogUtils.this.jdDialogWithMessage.dismiss();
                }
            }
        });
        this.jdDialogWithMessage.setOnLeftButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.pay.DialogUtils.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventCollector.onViewPreClickedStatic(view);
                if (DialogUtils.this.jdDialogWithMessage != null) {
                    if (DialogUtils.this.dialogListener != null) {
                        DialogUtils.this.dialogListener.doCancel();
                    }
                    DialogUtils.this.jdDialogWithMessage.dismiss();
                }
            }
        });
    }

    private void createJDDialogX(Context context) {
        JDDialog jDDialogCreateJdDialogWithStyle13 = JDDialogFactory.getInstance().createJdDialogWithStyle13(context, this.title, this.message, this.leftButtonText, this.rightButtonText);
        this.jdDialogX = jDDialogCreateJdDialogWithStyle13;
        jDDialogCreateJdDialogWithStyle13.setOnLeftButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.pay.DialogUtils.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventCollector.onViewPreClickedStatic(view);
                if (DialogUtils.this.jdDialogX != null) {
                    if (DialogUtils.this.dialogListener != null && (DialogUtils.this.dialogListener instanceof DialogListenerX)) {
                        ((DialogListenerX) DialogUtils.this.dialogListener).doChangePayX(DialogUtils.this.allPayUrl);
                    } else if (DialogUtils.this.dialogListener != null) {
                        DialogUtils.this.dialogListener.doCancel();
                    }
                    DialogUtils.this.jdDialogX.dismiss();
                }
            }
        });
        this.jdDialogX.setOnRightButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.pay.DialogUtils.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventCollector.onViewPreClickedStatic(view);
                if (DialogUtils.this.jdDialogX != null) {
                    if (DialogUtils.this.dialogListener != null && (DialogUtils.this.dialogListener instanceof DialogListenerX)) {
                        ((DialogListenerX) DialogUtils.this.dialogListener).doCancelPayX(DialogUtils.this.cashDeskConfig);
                    } else if (DialogUtils.this.dialogListener != null) {
                        DialogUtils.this.dialogListener.doConfirm(DialogUtils.this.cashDeskConfig);
                    }
                    DialogUtils.this.jdDialogX.dismiss();
                }
            }
        });
    }

    public void dismiss() {
        try {
            JDDialog jDDialog = this.jdDialogWithMessage;
            if (jDDialog != null && jDDialog.isShowing()) {
                this.jdDialogWithMessage.dismiss();
            }
            JDDialog jDDialog2 = this.jdDialog;
            if (jDDialog2 == null || !jDDialog2.isShowing()) {
                return;
            }
            this.jdDialog.dismiss();
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
        }
    }

    public boolean showDialog() {
        JDDialog jDDialog = this.jdDialog;
        if (jDDialog == null || jDDialog.isShowing()) {
            return false;
        }
        this.jdDialog.show();
        return true;
    }

    public boolean showDialogWithMessage(String text2) {
        this.message = text2;
        JDDialog jDDialog = this.jdDialogWithMessage;
        if (jDDialog == null) {
            return false;
        }
        jDDialog.setMessage(text2);
        if (!this.jdDialogWithMessage.isShowing()) {
            this.jdDialogWithMessage.show();
        }
        return true;
    }

    public boolean showDialogX(String text2) {
        this.message = text2;
        JDDialog jDDialog = this.jdDialogX;
        if (jDDialog == null) {
            return false;
        }
        jDDialog.setMessage(text2);
        if (!this.jdDialogX.isShowing()) {
            this.jdDialogX.show();
        }
        return true;
    }

    public DialogUtils(Context context, CashDeskConfig cashDeskConfig, String text2, DialogListener dialogListener, String text22) {
        this.dialogListener = dialogListener;
        this.cashDeskConfig = cashDeskConfig;
        this.title = !TextUtils.isEmpty(cashDeskConfig.title) ? cashDeskConfig.title : context.getResources().getString(R.string.dialog_title_X);
        this.rightButtonText = !TextUtils.isEmpty(cashDeskConfig.rightBtn) ? cashDeskConfig.rightBtn : context.getResources().getString(R.string.dialog_cancel_pay_X);
        this.leftButtonText = !TextUtils.isEmpty(cashDeskConfig.leftBtn) ? cashDeskConfig.leftBtn : context.getResources().getString(R.string.dialog_change_pay_X);
        this.allPayUrl = text22;
        createJDDialogX(context);
    }

    public DialogUtils(Context context, DialogListener dialogListener) {
        this.dialogListener = dialogListener;
        this.leftButtonText = context.getResources().getString(R.string.dialog_continue_pay);
        this.rightButtonText = context.getResources().getString(R.string.dialog_cancel_pay);
        this.title = context.getResources().getString(R.string.dialog_title_pay);
        createJDDialog(context);
    }

    public DialogUtils(Context context, String text2, DialogListener dialogListener) {
        this.dialogListener = dialogListener;
        this.leftButtonText = context.getResources().getString(R.string.dialog_continue_pay);
        this.rightButtonText = context.getResources().getString(R.string.dialog_cancel_pay);
        this.title = context.getResources().getString(R.string.dialog_title_pay);
        this.message = text2;
        createJDDialogWithMessage(context);
    }
}
