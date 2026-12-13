package com.jingdong.common.login;

import android.net.Uri;
import android.text.TextUtils;
import com.jd.fireeye.security.TrackOrder;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.common.recommend.RecommendMtaUtils;
import com.jingdong.common.web.IRouterParams;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONObject;

/**
 * 首单追踪工具（原混淆类 {@code com.jingdong.common.login.SPUtil}，79 行）。
 *
 * <p>处理外部 App（微信/QQ 等）通过 deeplink 跳转京东时的**首单归因参数**：
 * <ul>
 *   <li>{@link #handleTrackOrder(Uri)}：解析 `firstorderFlag` 等参数 → `TrackOrder.getFirstOrderTracking`；</li>
 *   <li>{@link #getTrackOrderParams(IRouterParams)}：Router 取追踪参数；</li>
 *   <li>{@link #setPackageName(String)}：设置调用方包名（写入 `callerPackage`）。</li>
 * </ul>
 *
 * <p>追踪字段：firstorderFlag / packageName / tracking / firstorderUnion /
 * firstorderChannel / firstorderExtended1-4 / callerPackage。
 */
public class SPUtil {

    private static final String TAG = "SPUtil";

    /** 调用方包名。 */
    private static String callerPackage = "";

    /** Router 取首单追踪参数（原方法 getTrackOrderParams）。 */
    public static Object getTrackOrderParams(IRouterParams params) {
        return (params == null || params.getContext() == null)
                ? new JSONObject()
                : TrackOrder.getTrackOrderParams(params.getContext());
    }

    /** 处理首单追踪 deeplink（原方法 handleTrackOrder）。 */
    public static void handleTrackOrder(Uri uri) {
        String paramsJson;
        if (uri == null || !JumpUtil.isOpenAppScheme(uri.getScheme())) {
            return;
        }
        try {
            paramsJson = uri.getQueryParameter("params");
        } catch (Exception unused) {
            paramsJson = "{}";
        }
        JSONObject json = JumpUtil.string2JsonObject(paramsJson, uri);
        if (json != null) {
            try {
                json.put("callerPackage", callerPackage);
                String firstOrderFlag = json.optString("firstorderFlag");
                if (TextUtils.isEmpty(firstOrderFlag)) {
                    return;
                }
                TrackOrder.getFirstOrderTracking(
                        JdSdk.getInstance().getApplicationContext(), firstOrderFlag, json);
                return;
            } catch (Exception error) {
                OKLog.e(TAG, error);
                return;
            }
        }
        String firstOrderFlag;
        try {
            firstOrderFlag = uri.getQueryParameter("firstorderFlag");
        } catch (Exception error2) {
            error2.printStackTrace();
            firstOrderFlag = null;
        }
        try {
            if (TextUtils.isEmpty(firstOrderFlag)) {
                return;
            }
            JSONObject tracking = new JSONObject();
            tracking.put("firstorderFlag", firstOrderFlag);
            tracking.put("packageName", uri.getQueryParameter("packageName"));
            tracking.put("tracking", uri.getQueryParameter(RecommendMtaUtils.TRACKING));
            tracking.put("firstorderUnion", uri.getQueryParameter("firstorderUnion"));
            tracking.put("firstorderChannel", uri.getQueryParameter("firstorderChannel"));
            tracking.put("firstorderExtended1", uri.getQueryParameter("firstorderExtended1"));
            tracking.put("firstorderExtended2", uri.getQueryParameter("firstorderExtended2"));
            tracking.put("firstorderExtended3", uri.getQueryParameter("firstorderExtended3"));
            tracking.put("firstorderExtended4", uri.getQueryParameter("firstorderExtended4"));
            tracking.put("callerPackage", callerPackage);
            TrackOrder.getFirstOrderTracking(
                    JdSdk.getInstance().getApplicationContext(), firstOrderFlag, tracking);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** 设置调用方包名（原方法 setPackageName）。 */
    public static void setPackageName(String packageName) {
        callerPackage = packageName;
    }
}
