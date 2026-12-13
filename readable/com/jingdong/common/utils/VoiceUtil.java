package com.jingdong.common.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.webkit.WebView;
import com.jd.xbridge.base.IBridgeWebView;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/utils/VoiceUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`VOICE_RECOGNITION_REQUEST_CODE`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>handleVoiceResult</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onClick</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>showVoiceDialog</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onClick</code></td><td>2</td></tr>
 * <tr><td>6</td><td>private</td><td><code>startRecognizeActivty</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>handleVoiceResult</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class VoiceUtil {
    private static final String TAG = "VoiceUtil";
    public static final int VOICE_RECOGNITION_REQUEST_CODE = 1234;

    public static void handleVoiceResult(IMyActivity iMyActivity, Intent intent, final WebView webView) {
        ArrayList<String> stringArrayListExtra;
        int size;
        if (OKLog.D) {
            OKLog.d(TAG, " handleVoiceResult -->> ");
        }
        if (iMyActivity == null || intent == null || webView == null || (size = (stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.RESULTS")).size()) <= 0) {
            return;
        }
        final String[] strArr = new String[size];
        for (int index = 0; index < size; index++) {
            strArr[index] = stringArrayListExtra.get(index);
        }
        final AlertDialog.Builder builder = new AlertDialog.Builder(iMyActivity.getThisActivity());
        builder.setTitle(com.jingdong.jdsdk.res.StringUtil.voice_search_please_choose);
        builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.jingdong.common.utils.VoiceUtil.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int index12) {
                String text = strArr[index12];
                if (OKLog.D) {
                    OKLog.d(VoiceUtil.TAG, " handleVoiceResult -->> item : " + text);
                }
                webView.loadUrl("javascript:speechInputCallBack('" + text + "')");
                dialogInterface.dismiss();
            }
        });
        iMyActivity.post(new Runnable() { // from class: com.jingdong.common.utils.VoiceUtil.5
            @Override // java.lang.Runnable
            public void run() {
                AlertDialog.Builder builder2 = builder;
                if (builder2 != null) {
                    builder2.show();
                }
            }
        });
    }

    public static void showVoiceDialog(Context context) {
        if (OKLog.D) {
            OKLog.d(TAG, " showVoiceDialog -->> ");
        }
        if (context instanceof Activity) {
            final BaseActivity baseActivity = (BaseActivity) context;
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.speech.action.RECOGNIZE_SPEECH"), 0);
            if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
                final AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle(com.jingdong.jdsdk.res.StringUtil.voice_search_title);
                builder.setMessage(com.jingdong.jdsdk.res.StringUtil.voice_search_message_hint);
                builder.setPositiveButton(com.jingdong.jdsdk.res.StringUtil.f40417ok, new DialogInterface.OnClickListener() { // from class: com.jingdong.common.utils.VoiceUtil.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int index) {
                        baseActivity.startActivityNoException(new Intent("android.intent.action.VIEW", Uri.parse("https://union.m.jd.com/download/go.action?to=http%3A%2F%2Fapp.jd.com%2Fdownload%2Fandroid%2Fvoice.apk&client=android&unionId=12532&key=eb5ba3c113b616165e3d763a1f0ce731")));
                        dialogInterface.dismiss();
                    }
                });
                builder.setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.jingdong.common.utils.VoiceUtil.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int index) {
                        dialogInterface.dismiss();
                    }
                });
                baseActivity.post(new Runnable() { // from class: com.jingdong.common.utils.VoiceUtil.3
                    @Override // java.lang.Runnable
                    public void run() {
                        builder.show();
                    }
                });
                return;
            }
            if (OKLog.D) {
                OKLog.d(TAG, " showVoiceDialog -->> list.size : " + listQueryIntentActivities.size());
            }
            startRecognizeActivty(baseActivity);
        }
    }

    private static void startRecognizeActivty(BaseActivity baseActivity) {
        if (OKLog.D) {
            OKLog.d(TAG, " startRecognizeActivty -->> ");
        }
        Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        intent.putExtra("android.speech.extra.PROMPT", "");
        baseActivity.startActivityForResultNoException(intent, 1234);
    }

    public static void handleVoiceResult(IMyActivity iMyActivity, Intent intent, final IBridgeWebView iBridgeWebView) {
        ArrayList<String> stringArrayListExtra;
        int size;
        if (OKLog.D) {
            OKLog.d(TAG, " handleVoiceResult -->> ");
        }
        if (iMyActivity == null || intent == null || iBridgeWebView == null || (size = (stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.RESULTS")).size()) <= 0) {
            return;
        }
        final String[] strArr = new String[size];
        for (int index = 0; index < size; index++) {
            strArr[index] = stringArrayListExtra.get(index);
        }
        final AlertDialog.Builder builder = new AlertDialog.Builder(iMyActivity.getThisActivity());
        builder.setTitle(com.jingdong.jdsdk.res.StringUtil.voice_search_please_choose);
        builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.jingdong.common.utils.VoiceUtil.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int index12) {
                String text = strArr[index12];
                if (OKLog.D) {
                    OKLog.d(VoiceUtil.TAG, " handleVoiceResult -->> item : " + text);
                }
                iBridgeWebView.loadUrl("javascript:speechInputCallBack('" + text + "')");
                dialogInterface.dismiss();
            }
        });
        iMyActivity.post(new Runnable() { // from class: com.jingdong.common.utils.VoiceUtil.7
            @Override // java.lang.Runnable
            public void run() {
                AlertDialog.Builder builder2 = builder;
                if (builder2 != null) {
                    builder2.show();
                }
            }
        });
    }
}
