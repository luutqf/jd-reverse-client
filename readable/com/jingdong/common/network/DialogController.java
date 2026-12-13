package com.jingdong.common.network;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/network/DialogController.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（20 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getSimpleDialogController</code></td><td>4</td></tr>
 * <tr><td>2</td><td>public</td><td><code>dismiss</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getButton</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getOnCancelListener</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>init</code></td><td>1</td></tr>
 * <tr><td>6</td><td>protected</td><td><code>initButton</code></td><td>0</td></tr>
 * <tr><td>7</td><td>protected</td><td><code>initContent</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isCanBack</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onClick</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onKey</code></td><td>3</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setCanBack</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setCanceledOnTouchOutside</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setMessage</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setNegativeButton</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setNeutralButton</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setOnCancelListener</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setPositiveButton</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setTitle</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setView</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>show</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DialogController implements DialogInterface.OnClickListener, DialogInterface.OnKeyListener {
    private static final String TAG = "DialogController";
    protected Context activity;
    protected AlertDialog alertDialog;
    protected AlertDialog.Builder builder;
    private boolean canBack = false;
    private boolean canceledOnTouchOutside = true;
    private boolean hasSetView;
    private CharSequence initMessage;
    private CharSequence initNegativeButton;
    private CharSequence initNeutralButton;
    private CharSequence initPositiveButton;
    private CharSequence initTitle;
    private DialogInterface.OnCancelListener onCancelListener;
    private View view;

    public static DialogController getSimpleDialogController(Context context, String[] strArr, int index, DialogInterface.OnClickListener onClickListener) {
        DialogController dialogController = new DialogController();
        dialogController.setCanBack(true);
        dialogController.init(context);
        dialogController.builder.setSingleChoiceItems(strArr, index, onClickListener).create();
        return dialogController;
    }

    public void dismiss() {
        try {
            AlertDialog alertDialog = this.alertDialog;
            if (alertDialog == null || !alertDialog.isShowing()) {
                return;
            }
            this.alertDialog.dismiss();
            this.alertDialog = null;
        } catch (Exception error11) {
            if (OKLog.E) {
                error11.printStackTrace();
            }
        }
    }

    public Button getButton(int index) {
        AlertDialog alertDialog = this.alertDialog;
        if (alertDialog != null) {
            return alertDialog.getButton(index);
        }
        return null;
    }

    public DialogInterface.OnCancelListener getOnCancelListener() {
        return this.onCancelListener;
    }

    public void init(Context context) {
        this.builder = new AlertDialog.Builder(context);
        this.activity = context;
        initContent();
        initButton();
    }

    protected void initButton() {
        if (!TextUtils.isEmpty(this.initPositiveButton)) {
            this.builder.setPositiveButton(this.initPositiveButton, this);
        }
        if (!TextUtils.isEmpty(this.initNeutralButton)) {
            this.builder.setNeutralButton(this.initNeutralButton, this);
        }
        if (TextUtils.isEmpty(this.initNegativeButton)) {
            return;
        }
        this.builder.setNegativeButton(this.initNegativeButton, this);
    }

    protected void initContent() {
        if (!TextUtils.isEmpty(this.initTitle)) {
            this.builder.setTitle(this.initTitle);
        }
        if (!TextUtils.isEmpty(this.initMessage)) {
            this.builder.setMessage(this.initMessage);
        }
        View view = this.view;
        if (view != null) {
            this.builder.setView(view);
        }
        this.builder.setOnKeyListener(this);
        DialogInterface.OnCancelListener onCancelListener = this.onCancelListener;
        if (onCancelListener != null) {
            this.builder.setOnCancelListener(onCancelListener);
        }
    }

    public boolean isCanBack() {
        return this.canBack;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int index) {
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int index, KeyEvent keyEvent) {
        return !isCanBack() && 4 == index;
    }

    public void setCanBack(boolean flag) {
        this.canBack = flag;
    }

    public void setCanceledOnTouchOutside(boolean flag) {
        this.canceledOnTouchOutside = flag;
    }

    public void setMessage(CharSequence charSequence) {
        AlertDialog alertDialog = this.alertDialog;
        if (alertDialog != null) {
            alertDialog.setMessage(charSequence);
            return;
        }
        AlertDialog.Builder builder = this.builder;
        if (builder != null) {
            builder.setMessage(charSequence);
        } else {
            this.initMessage = charSequence;
        }
    }

    public void setNegativeButton(CharSequence charSequence) {
        if (this.alertDialog != null) {
            if (TextUtils.isEmpty(charSequence)) {
                this.alertDialog.getButton(-2).setVisibility(8);
                return;
            } else {
                this.alertDialog.setButton(-2, charSequence, this);
                return;
            }
        }
        AlertDialog.Builder builder = this.builder;
        if (builder != null) {
            builder.setNegativeButton(this.initNegativeButton, this);
        } else {
            this.initNegativeButton = charSequence;
        }
    }

    public void setNeutralButton(CharSequence charSequence) {
        if (this.alertDialog != null) {
            if (TextUtils.isEmpty(charSequence)) {
                this.alertDialog.getButton(-3).setVisibility(8);
                return;
            } else {
                this.alertDialog.setButton(-3, charSequence, this);
                return;
            }
        }
        AlertDialog.Builder builder = this.builder;
        if (builder != null) {
            builder.setNeutralButton(this.initNeutralButton, this);
        } else {
            this.initNeutralButton = charSequence;
        }
    }

    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.onCancelListener = onCancelListener;
    }

    public void setPositiveButton(CharSequence charSequence) {
        if (this.alertDialog != null) {
            if (TextUtils.isEmpty(charSequence)) {
                this.alertDialog.getButton(-1).setVisibility(8);
                return;
            } else {
                this.alertDialog.setButton(-1, charSequence, this);
                return;
            }
        }
        AlertDialog.Builder builder = this.builder;
        if (builder != null) {
            builder.setPositiveButton(charSequence, this);
        } else {
            this.initPositiveButton = charSequence;
        }
    }

    public void setTitle(CharSequence charSequence) {
        AlertDialog alertDialog = this.alertDialog;
        if (alertDialog != null) {
            alertDialog.setTitle(charSequence);
            return;
        }
        AlertDialog.Builder builder = this.builder;
        if (builder != null) {
            builder.setTitle(charSequence);
        } else {
            this.initTitle = charSequence;
        }
    }

    public void setView(View view) {
        AlertDialog alertDialog = this.alertDialog;
        if (alertDialog != null) {
            alertDialog.setView(view);
        } else {
            AlertDialog.Builder builder = this.builder;
            if (builder != null) {
                builder.setView(view);
            } else {
                this.view = view;
            }
        }
        this.hasSetView = true;
    }

    public void show() {
        try {
            AlertDialog alertDialog = this.alertDialog;
            if (alertDialog != null) {
                alertDialog.show();
                return;
            }
            AlertDialog.Builder builder = this.builder;
            if (builder == null) {
                throw new RuntimeException("builder is null, need init this controller");
            }
            try {
                this.alertDialog = builder.create();
                if (Build.VERSION.SDK_INT >= 27 && !this.hasSetView) {
                    RelativeLayout relativeLayout = new RelativeLayout(this.activity);
                    relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                    TextView textView = new TextView(this.activity);
                    textView.setHeight(1);
                    textView.setText("This is a trickView to avoid the bug on the 9.0 devices");
                    textView.setIncludeFontPadding(false);
                    textView.setTextColor(0);
                    textView.setBackgroundColor(0);
                    relativeLayout.addView(textView);
                    this.alertDialog.setView(relativeLayout, 0, 0, 0, 0);
                }
                this.alertDialog.show();
                this.alertDialog.setCanceledOnTouchOutside(this.canceledOnTouchOutside);
            } catch (Throwable error2) {
                if (OKLog.E) {
                    error2.printStackTrace();
                }
            }
        } catch (Throwable error3) {
            if (OKLog.E) {
                error3.printStackTrace();
            }
        }
    }
}
