package com.jingdong.common.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.sdk.oklog.OKLog;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelmsg.ShowMessageFromWX;

/**
 * 逆向注释：`com/jingdong/common/utils/WXEntryReqJump.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onWXEntryReq</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WXEntryReqJump {
    private static final String TAG = "WXEntryActivity.WXEntryReqJump";

    public static void onWXEntryReq(Context context, BaseReq baseReq) {
        if (context == null || baseReq == null || !(baseReq instanceof ShowMessageFromWX.Req)) {
            return;
        }
        Bundle bundle = new Bundle();
        ((ShowMessageFromWX.Req) baseReq).toBundle(bundle);
        String string = bundle.getString("_wxobject_message_ext");
        if (OKLog.D) {
            OKLog.d(TAG, " onWXEntryReq   req:  " + baseReq);
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            Uri uri = Uri.parse(string);
            String scheme = uri.getScheme();
            if (!TextUtils.isEmpty(scheme) && JumpUtil.isJdScheme(scheme)) {
                if (OKLog.D) {
                    OKLog.d(TAG, " onWXEntryReq   openapp: " + string);
                }
                context.startActivity(new Intent("android.intent.action.VIEW", uri));
                return;
            }
            if (OKLog.D) {
                OKLog.d(TAG, " WXEntryReqJump_UrlNoMatch   not openapp: " + string);
            }
            ExceptionReporter.reportWebViewCommonError("WXEntryReqJump_UrlNoMatch", string, "weixin jumpUrl not match", "the url which weixin jump to jd is not matchable, url: " + string);
        } catch (Exception error11) {
            error11.printStackTrace();
            if (OKLog.E) {
                OKLog.e(TAG, " WXEntryReqJump_UrlError   Exception  无法解析 =>> " + string + "   | " + error11);
            }
            ExceptionReporter.reportWebViewCommonError("WXEntryReqJump_UrlError", string, "weixin jumpUrl error", "the url which weixin jump to jd is invalid, detail:  " + error11);
        } catch (Throwable error2) {
            throw error2;
        }
    }
}
