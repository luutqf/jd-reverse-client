package com.jingdong.common.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.Contacts;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.jd.xbridge.base.IBridgeWebView;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.ui.DialogController;
import com.jingdong.jdsdk.widget.ToastUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/**
 * 逆向注释：`com/jingdong/common/utils/ReadContactsUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`IS_FIRST_READ_CANTACTS`、`REQUEST_CODE_READ_CONTACTS`。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>checkSDKForReadContacts</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>forwardContacts</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getContactMobile</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getContactsCursor</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getContactsName</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getContactsNumberCursor</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>handleContacts</code></td><td>3</td></tr>
 * <tr><td>8</td><td>private</td><td><code>judgeNumber</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>readContacts</code></td><td>1</td></tr>
 * <tr><td>10</td><td>private</td><td><code>readContactsForNewSDK</code></td><td>3</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onClick</code></td><td>2</td></tr>
 * <tr><td>12</td><td>private</td><td><code>readContactsForOldSDK</code></td><td>3</td></tr>
 * <tr><td>13</td><td>private</td><td><code>showPermissonDialog</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ReadContactsUtil {
    public static final String IS_FIRST_READ_CANTACTS = "isFirstReadContacts";
    public static final int REQUEST_CODE_READ_CONTACTS = 1100;
    private static final String TAG = "ReadContactsUtil";

    private static boolean checkSDKForReadContacts() {
        int index;
        try {
            index = Integer.parseInt(Build.VERSION.SDK);
        } catch (Throwable error2) {
            OKLog.e(TAG, error2);
            index = 5;
        }
        if (OKLog.D) {
            OKLog.d(TAG, " checkSDKForReadContacts ---> sdkNum : " + index);
        }
        return index >= 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void forwardContacts(IMyActivity iMyActivity) {
        if (OKLog.D) {
            OKLog.d(TAG, " forwardContacts -->> ");
        }
        iMyActivity.startActivityForResultNoException(checkSDKForReadContacts() ? new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI) : new Intent("android.intent.action.PICK", Contacts.People.CONTENT_URI), REQUEST_CODE_READ_CONTACTS);
    }

    public static String getContactMobile(Activity activity, String text2) {
        Cursor cursor;
        int columnIndex;
        int columnIndex2;
        String text22 = "";
        Cursor cursorQuery = null;
        try {
            Cursor cursorQuery2 = activity.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, new String[]{"_id", "display_name"}, null, null, null);
            try {
                if (cursorQuery2 == null) {
                    ToastUtils.shortToast(com.jingdong.jdsdk.res.StringUtil.errorGetContactData);
                    if (cursorQuery2 != null && !cursorQuery2.isClosed()) {
                        cursorQuery2.close();
                    }
                    return "";
                }
                if (cursorQuery2.getCount() > 0) {
                    columnIndex2 = cursorQuery2.getColumnIndex("_id");
                    columnIndex = cursorQuery2.getColumnIndex("display_name");
                } else {
                    columnIndex = 0;
                    columnIndex2 = 0;
                }
                while (cursorQuery2.moveToNext()) {
                    String string = cursorQuery2.getString(columnIndex2);
                    String string2 = cursorQuery2.getString(columnIndex);
                    if (OKLog.D) {
                        if (string == null) {
                            string = "";
                        }
                        if (string2 == null) {
                            string2 = "";
                        }
                        OKLog.i(TAG, string);
                        OKLog.i(TAG, string2);
                    }
                    if (TextUtils.equals(string2, text2)) {
                        cursorQuery = activity.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id=" + string, null, null);
                        if (cursorQuery == null) {
                            if (!cursorQuery2.isClosed()) {
                                cursorQuery2.close();
                            }
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return "";
                        }
                        int columnIndex3 = cursorQuery.getCount() > 0 ? cursorQuery.getColumnIndex("data1") : 0;
                        if (cursorQuery.moveToNext()) {
                            String string3 = cursorQuery.getString(columnIndex3);
                            try {
                                if (OKLog.D) {
                                    text22 = string3 != null ? string3 : "";
                                    OKLog.i(TAG, text22);
                                    string3 = text22;
                                }
                                if (!cursorQuery2.isClosed()) {
                                    cursorQuery2.close();
                                }
                                if (!cursorQuery.isClosed()) {
                                    cursorQuery.close();
                                }
                                return string3;
                            } catch (Throwable error2) {
                                error = error2;
                                text22 = string3;
                                cursor = cursorQuery;
                                cursorQuery = cursorQuery2;
                                try {
                                    if (OKLog.E) {
                                        OKLog.e(TAG, error);
                                    }
                                    ToastUtils.shortToast(com.jingdong.jdsdk.res.StringUtil.errorGetContactData);
                                    return text22;
                                } finally {
                                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                                        cursorQuery.close();
                                    }
                                    if (cursor != null && !cursor.isClosed()) {
                                        cursor.close();
                                    }
                                }
                            }
                        }
                    }
                }
                if (!cursorQuery2.isClosed()) {
                    cursorQuery2.close();
                }
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                return text22;
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (Throwable error4) {
            error = error4;
            cursor = null;
        }
    }

    public static final Cursor getContactsCursor(Context context) {
        if (context == null) {
            return null;
        }
        return context.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, null, null, null, null);
    }

    public static final String getContactsName(Cursor cursor) {
        return cursor == null ? "" : cursor.getString(cursor.getColumnIndex("display_name"));
    }

    public static final Cursor getContactsNumberCursor(Context context, Cursor cursor) {
        if (cursor == null || context == null) {
            return null;
        }
        String string = cursor.getString(cursor.getColumnIndex("_id"));
        return context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id=" + string, null, null);
    }

    public static void handleContacts(Context context, Intent intent, IBridgeWebView iBridgeWebView) {
        Uri data;
        try {
            if (OKLog.D) {
                OKLog.d(TAG, " handleContacts -->> ");
            }
            if (intent == null || (data = intent.getData()) == null) {
                return;
            }
            Cursor cursorQuery = context.getContentResolver().query(data, null, null, null, null);
            if (cursorQuery == null) {
                ToastUtils.shortToast(com.jingdong.jdsdk.res.StringUtil.errorGetContactData);
                return;
            }
            if (cursorQuery.moveToFirst()) {
                if (OKLog.D) {
                    OKLog.d(TAG, " handleContacts -->> moveToFirst ");
                }
                if (checkSDKForReadContacts()) {
                    readContactsForNewSDK(context, cursorQuery, iBridgeWebView);
                } else {
                    readContactsForOldSDK(context, cursorQuery, iBridgeWebView);
                }
            }
            cursorQuery.close();
        } catch (Throwable error2) {
            if (OKLog.E) {
                OKLog.e(TAG, error2);
            }
            ToastUtils.shortToast(com.jingdong.jdsdk.res.StringUtil.errorGetContactData);
        }
    }

    private static String judgeNumber(String text2) {
        if (OKLog.D) {
            OKLog.d(TAG, " judgeNumber -->>1 number " + text2);
            OKLog.d(TAG, " judgeNumber -->>1 number  length : " + text2.length());
        }
        if (TextUtils.isEmpty(text2)) {
            return "";
        }
        if (text2.length() > 11) {
            text2 = text2.substring(text2.length() - 11);
        }
        if (OKLog.D) {
            OKLog.d(TAG, " judgeNumber -->>1 number " + text2);
        }
        return (!TextUtils.isEmpty(text2) && text2.length() == 11 && text2.startsWith("1")) ? text2 : "";
    }

    public static void readContacts(IMyActivity iMyActivity) {
        if (OKLog.D) {
            OKLog.d(TAG, " -->> webActivity : " + iMyActivity);
        }
        try {
            if (CommonBase.getBooleanFromPreference(IS_FIRST_READ_CANTACTS, Boolean.TRUE).booleanValue()) {
                showPermissonDialog(iMyActivity);
            } else {
                forwardContacts(iMyActivity);
            }
        } catch (Throwable error2) {
            if (OKLog.E) {
                OKLog.e(TAG, error2);
            }
            ToastUtils.shortToast(com.jingdong.jdsdk.res.StringUtil.errorGetContactData);
        }
    }

    @SuppressLint({"NewApi"})
    private static void readContactsForNewSDK(Context context, Cursor cursor, final IBridgeWebView iBridgeWebView) {
        int size;
        String string = cursor.getString(cursor.getColumnIndex("has_phone_number"));
        String string2 = cursor.getString(cursor.getColumnIndex("_id"));
        if (!"1".equals(string)) {
            if (OKLog.D) {
                OKLog.d("Main", " ---> phone number : no");
            }
            iBridgeWebView.loadUrl("javascript:contactsCallBack('')");
            return;
        }
        Cursor cursorQuery = context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id=" + string2, null, null);
        if (cursorQuery == null) {
            iBridgeWebView.loadUrl("javascript:contactsCallBack('')");
            return;
        }
        HashSet hashSet = new HashSet();
        if (OKLog.D) {
            OKLog.d(TAG, " ---> phoneCursor.getCount() : " + cursorQuery.getCount());
        }
        while (cursorQuery.moveToNext()) {
            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("data1"));
            if (!TextUtils.isEmpty(string3)) {
                if (OKLog.D) {
                    OKLog.d(TAG, " ---> phoneNumber : ||" + string3 + "||");
                }
                String strReplaceAll = string3.trim().replaceAll(" ", "");
                if (OKLog.D) {
                    OKLog.d(TAG, " ---> REPALCE phoneNumber : ||" + strReplaceAll + "||");
                }
                String strJudgeNumber = judgeNumber(strReplaceAll);
                if (!TextUtils.isEmpty(strJudgeNumber)) {
                    hashSet.add(strJudgeNumber);
                }
            }
        }
        int size2 = hashSet.size();
        final ArrayList arrayList = new ArrayList();
        if (size2 > 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        if (size > 1) {
            CharSequence[] charSequenceArr = new CharSequence[size];
            arrayList.toArray(charSequenceArr);
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(com.jingdong.jdsdk.res.StringUtil.recharge_get_contacts);
            builder.setSingleChoiceItems(charSequenceArr, 0, new DialogInterface.OnClickListener() { // from class: com.jingdong.common.utils.ReadContactsUtil.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int index) {
                    iBridgeWebView.loadUrl("javascript:contactsCallBack('" + ((String) arrayList.get(index)) + "')");
                    dialogInterface.dismiss();
                }
            });
            builder.show();
        } else if (size > 0) {
            iBridgeWebView.loadUrl("javascript:contactsCallBack('" + ((String) arrayList.get(0)) + "')");
        } else {
            iBridgeWebView.loadUrl("javascript:contactsCallBack('')");
        }
        cursorQuery.close();
    }

    private static void readContactsForOldSDK(Context context, Cursor cursor, IBridgeWebView iBridgeWebView) {
        if (OKLog.D) {
            OKLog.d(TAG, " readContactsForOldSDK --->  ");
        }
        String string = cursor.getString(cursor.getColumnIndex("number"));
        if (OKLog.D) {
            OKLog.d(TAG, " readContactsForOldSDK ---> " + string);
        }
        if (TextUtils.isEmpty(string)) {
            iBridgeWebView.loadUrl("javascript:contactsCallBack('')");
            return;
        }
        String strJudgeNumber = judgeNumber(string.trim().replaceAll(" ", ""));
        if (TextUtils.isEmpty(strJudgeNumber)) {
            iBridgeWebView.loadUrl("javascript:contactsCallBack('')");
            return;
        }
        iBridgeWebView.loadUrl("javascript:contactsCallBack('" + strJudgeNumber + "')");
    }

    private static void showPermissonDialog(final IMyActivity iMyActivity) {
        DialogController dialogController = new DialogController() { // from class: com.jingdong.common.utils.ReadContactsUtil.2
            @Override // com.jingdong.common.ui.DialogController, android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int index) {
                if (index == -2) {
                    CommonBase.putBooleanToPreference(ReadContactsUtil.IS_FIRST_READ_CANTACTS, Boolean.TRUE);
                    dialogInterface.dismiss();
                } else {
                    if (index != -1) {
                        return;
                    }
                    CommonBase.putBooleanToPreference(ReadContactsUtil.IS_FIRST_READ_CANTACTS, Boolean.FALSE);
                    ReadContactsUtil.forwardContacts(iMyActivity);
                }
            }
        };
        dialogController.setTitle(com.jingdong.jdsdk.res.StringUtil.prompt);
        dialogController.setMessage(com.jingdong.jdsdk.res.StringUtil.recharge_get_contacts_permission);
        dialogController.setPositiveButton(com.jingdong.jdsdk.res.StringUtil.f40417ok);
        dialogController.setNegativeButton("取消");
        dialogController.init(iMyActivity.getThisActivity());
        dialogController.show();
    }
}
