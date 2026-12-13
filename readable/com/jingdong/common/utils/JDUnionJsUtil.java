package com.jingdong.common.utils;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.jd.taronative.basic.processors.TNReplayTrackProcessor;
import com.jingdong.app.mall.utils.JingdongUnionUtils;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.cps.JDUnionMtaUtils;
import com.jingdong.common.cps.JDUnionUtils;
import com.jingdong.common.recommend.RecommendConstant;
import com.jingdong.common.web.IRouterParams;
import com.jingdong.common.web.ui.CommonMFragment;
import com.jingdong.jdma.JDMaInterface;
import com.jingdong.union.dependency.IJumpDispatchCallBack;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JDUnionJsUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ERR_NOERR`、`ERR_PARAMSERR`、`ERR_REQUESTERR`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getWebUrl</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>jumpJdUnion</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onDispatch</code></td><td>5</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onFaile</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>resultJSonData</code></td><td>4</td></tr>
 * <tr><td>6</td><td>private</td><td><code>sendClickData</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDUnionJsUtil {
    public static final String ERR_NOERR = "0";
    public static final String ERR_PARAMSERR = "1";
    public static final String ERR_REQUESTERR = "2";

    private static String getWebUrl(Context context) {
        if (context instanceof BaseActivity) {
            Fragment fragmentFindFragmentByTag = ((BaseActivity) context).getSupportFragmentManager().findFragmentByTag("TAG_CommonMFragment");
            if (fragmentFindFragmentByTag instanceof CommonMFragment) {
                return ((CommonMFragment) fragmentFindFragmentByTag).getUrl();
            }
        }
        return "";
    }

    public static void jumpJdUnion(final IRouterParams iRouterParams) {
        String strOptString;
        String strOptString2;
        Context context;
        if (iRouterParams == null) {
            return;
        }
        try {
            if (iRouterParams.get$routerParam() == null || TextUtils.isEmpty(iRouterParams.get$routerParam())) {
                strOptString = "";
                strOptString2 = strOptString;
            } else {
                JSONObject json2 = new JSONObject(iRouterParams.get$routerParam());
                strOptString2 = json2.optString("url", "");
                strOptString = json2.optString("showloading", "0");
            }
            if (TextUtils.isEmpty(strOptString2) || iRouterParams.get$context() == null) {
                iRouterParams.onCallBack(resultJSonData("", "", "", "1"));
                sendClickData(iRouterParams.get$context(), "缺少 url 或 context 为空，参数错误", iRouterParams.get$context().getClass().getName());
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("url", strOptString2);
            bundle.putString("from", "bridge");
            bundle.putString("pageName", iRouterParams.get$context().getClass().getName());
            bundle.putString(TNReplayTrackProcessor.FIELD_REF, getWebUrl(iRouterParams.get$context()));
            IJumpDispatchCallBack iJumpDispatchCallBack = new IJumpDispatchCallBack() { // from class: com.jingdong.common.utils.JDUnionJsUtil.1
                @Override // com.jingdong.union.dependency.IJumpDispatchCallBack
                public void onDispatch(Context context2, String text2, String text22, Bundle bundle2, String text3) {
                    iRouterParams.onCallBack(JDUnionJsUtil.resultJSonData(text2, text22, JDMaInterface.getUnpl(), "0"));
                }

                @Override // com.jingdong.union.dependency.IJumpDispatchCallBack
                public void onFaile(Context context2, String text2) {
                    iRouterParams.onCallBack(JDUnionJsUtil.resultJSonData(text2, "", "", "2"));
                }
            };
            sendClickData(iRouterParams.get$context(), JDUnionUtils.bundleToJson(bundle), iRouterParams.get$context().getClass().getName());
            if ("0".equals(strOptString)) {
                context = iRouterParams.get$context();
            } else {
                bundle.putBoolean(JingdongUnionUtils.BUNDLE_KEY_SHOWLOADING_BOOLEAN, true);
                context = iRouterParams.get$context();
            }
            JingdongUnionUtils.jumpUnionCB(context, bundle, iJumpDispatchCallBack);
        } catch (Exception error11) {
            iRouterParams.onCallBack(resultJSonData("", "", "", "1"));
            sendClickData(iRouterParams.get$context(), error11.getLocalizedMessage(), iRouterParams.get$context().getClass().getName());
        }
    }

    public static JSONObject resultJSonData(String text2, String text22, String text3, String text4) {
        JSONObject json2 = new JSONObject();
        try {
            json2.put("errCode", text4);
            json2.put("unpl", text3);
            json2.put(RecommendConstant.RECOMMEND_CPS_URL, text2);
            json2.put("desUrl", text22);
        } catch (Exception unused) {
        }
        return json2;
    }

    private static void sendClickData(Context context, String text2, String text22) {
        JDUnionMtaUtils.sendData(context, "Union_BridgetoCPS", context, "", "", text2, text22, "");
    }
}
