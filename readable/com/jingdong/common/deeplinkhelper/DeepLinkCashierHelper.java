package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.jingdong.common.cashiernative.CashierTaskStackManager;
import com.jingdong.common.login.ILogin;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkCashierHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（19 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startCashierComplete</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startCashierCreditPay</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startCashierDynamicComplete</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startCashierPay</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startCashierQuickPay</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startCashierWeb</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startFriendPay</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startFriendPayDialog</code></td><td>3</td></tr>
 * <tr><td>9</td><td>private</td><td><code>startJump</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>11</td><td>private</td><td><code>startJumpForResult</code></td><td>4</td></tr>
 * <tr><td>12</td><td>public</td><td><code>startCashierComplete</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startCashierCreditPay</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>startCashierDynamicComplete</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>startCashierPay</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>startCashierQuickPay</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>startCashierWeb</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>startFriendPay</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>startFriendPayDialog</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkCashierHelper {
    private static final String HOST_CASHIER_COMPLETE = "cashiercomplete";
    private static final String HOST_CASHIER_CREDIT_PAY = "cashiercreditpay";
    private static final String HOST_CASHIER_DYNAMIC_COMPLETE = "cashierdynamiccomplete";
    private static final String HOST_CASHIER_FRIEND_PAY = "friendpay";
    private static final String HOST_CASHIER_FRIEND_PAY_DIALOG = "friendpaydialog";
    private static final String HOST_CASHIER_PAY = "cashierpay";
    private static final String HOST_CASHIER_QUICK_PAY = "cashierquickpay";
    private static final String HOST_CASHIER_WEB_VIEW = "cashierweb";

    public static void startCashierComplete(Activity activity, Bundle bundle, int index) {
        CashierTaskStackManager.removeCashierFinishTask();
        startJumpForResult(activity, "cashiercomplete", bundle, index);
    }

    public static void startCashierCreditPay(Activity activity, Bundle bundle, int index) {
        CashierTaskStackManager.removeAllCashierTask();
        startJumpForResult(activity, HOST_CASHIER_CREDIT_PAY, bundle, index);
    }

    public static void startCashierDynamicComplete(Activity activity, Bundle bundle, int index) {
        CashierTaskStackManager.removeCashierFinishTask();
        startJumpForResult(activity, HOST_CASHIER_DYNAMIC_COMPLETE, bundle, index);
    }

    public static void startCashierPay(Activity activity, Bundle bundle, int index) {
        CashierTaskStackManager.removeAllCashierTask();
        startJumpForResult(activity, "cashierpay", bundle, index);
    }

    public static void startCashierQuickPay(Activity activity, Bundle bundle, int index) {
        CashierTaskStackManager.removeCashierQuickPayTask();
        startJumpForResult(activity, HOST_CASHIER_QUICK_PAY, bundle, index);
    }

    public static void startCashierWeb(Activity activity, Bundle bundle, int index) {
        CashierTaskStackManager.removeCashierWebTask();
        startJumpForResult(activity, HOST_CASHIER_WEB_VIEW, bundle, index);
    }

    public static void startFriendPay(Activity activity, Bundle bundle, int index) {
        CashierTaskStackManager.removeCashierFriendPayTask();
        startJumpForResult(activity, "friendpay", bundle, index);
    }

    public static void startFriendPayDialog(Activity activity, Bundle bundle, int index) {
        CashierTaskStackManager.removeCashierFriendPayDialogTask();
        startJumpForResult(activity, HOST_CASHIER_FRIEND_PAY_DIALOG, bundle, index);
    }

    private static void startJump(final Context context, final String text, final Bundle bundle) {
        DeepLinkLoginHelper.startLoginActivity(context, bundle, new ILogin() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkCashierHelper.1
            @Override // com.jingdong.common.login.ILogin
            public void onSuccess(String text2) {
                if (text.equals(text2)) {
                    DeepLinkCommonHelper.startActivityDirect(context, text, bundle);
                }
            }
        }, text);
    }

    private static void startJumpForResult(final Activity activity, final String text, final Bundle bundle, final int index) {
        DeepLinkLoginHelper.startLoginActivity(activity, bundle, new ILogin() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkCashierHelper.2
            @Override // com.jingdong.common.login.ILogin
            public void onSuccess(String text2) {
                if (text.equals(text2)) {
                    DeepLinkCommonHelper.startActivityForResult(activity, text, bundle, index);
                }
            }
        }, text);
    }

    public static void startCashierComplete(Context context, Bundle bundle) {
        CashierTaskStackManager.removeCashierFinishTask();
        startJump(context, "cashiercomplete", bundle);
    }

    public static void startCashierCreditPay(Context context, Bundle bundle) {
        CashierTaskStackManager.removeAllCashierTask();
        startJump(context, HOST_CASHIER_CREDIT_PAY, bundle);
    }

    public static void startCashierDynamicComplete(Context context, Bundle bundle) {
        CashierTaskStackManager.removeCashierFinishTask();
        startJump(context, HOST_CASHIER_DYNAMIC_COMPLETE, bundle);
    }

    public static void startCashierPay(Context context, Bundle bundle) {
        CashierTaskStackManager.removeAllCashierTask();
        startJump(context, "cashierpay", bundle);
    }

    public static void startCashierQuickPay(Context context, Bundle bundle) {
        CashierTaskStackManager.removeCashierQuickPayTask();
        startJump(context, HOST_CASHIER_QUICK_PAY, bundle);
    }

    public static void startCashierWeb(Context context, Bundle bundle) {
        CashierTaskStackManager.removeCashierWebTask();
        startJump(context, HOST_CASHIER_WEB_VIEW, bundle);
    }

    public static void startFriendPay(Context context, Bundle bundle) {
        CashierTaskStackManager.removeCashierFriendPayTask();
        startJump(context, "friendpay", bundle);
    }

    public static void startFriendPayDialog(Context context, Bundle bundle) {
        CashierTaskStackManager.removeCashierFriendPayDialogTask();
        startJump(context, HOST_CASHIER_FRIEND_PAY_DIALOG, bundle);
    }
}
