package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jd.mall.kmp.openapp.AndroidOpenAppKeys;
import com.jd.mall.kmp.openapp.OpenAppJumpHandler;
import com.jd.mall.kmp.openapp.OpenAppKeys;
import com.jd.mall.kmp.openapp.OpenAppRequest;
import com.jd.mall.kmp.openapp.OpenAppResponse;
import com.jd.mall.kmp.openapp.OpenAppResponseCode;
import com.jingdong.app.mall.pagerouter.OpenAppJumpImpl;
import com.jingdong.common.personal.prefetch.BrowseHistoryJumpGunManager;
import com.jingdong.common.utils.PersonalSwitchManager;
import com.jingdong.common.utils.personal.fold.PersonalFoldManager;
import java.io.Serializable;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/OpenAppPersonalMultiTabJumpHandler.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>fillBundleFromParams</code></td><td>3</td></tr>
 * <tr><td>2</td><td>private</td><td><code>parseTaroModuleName</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>handle</code></td><td>6</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class OpenAppPersonalMultiTabJumpHandler implements OpenAppJumpHandler {
    private static final String TAG = "OpenAppPersonalMultiTabJumpHandler";

    private void fillBundleFromParams(Bundle bundle, Map<String, Object> map) {
        if (bundle == null || map == null || map.isEmpty()) {
            return;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && value != null) {
                    if (value instanceof String) {
                        bundle.putString(key, (String) value);
                    } else if (value instanceof Integer) {
                        bundle.putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        bundle.putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Boolean) {
                        bundle.putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Float) {
                        bundle.putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        bundle.putDouble(key, ((Double) value).doubleValue());
                    } else if (value instanceof Serializable) {
                        bundle.putSerializable(key, (Serializable) value);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private String parseTaroModuleName(Object obj) {
        if ((obj instanceof String) && ((String) obj).length() != 0) {
            try {
                JSONObject jsonObjectOptJSONObject = new JSONObject(URLDecoder.decode((String) obj, "UTF-8")).optJSONObject("params");
                if (jsonObjectOptJSONObject == null) {
                    return null;
                }
                return jsonObjectOptJSONObject.optString("taroModuleName", null);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // com.jd.mall.kmp.openapp.OpenAppJumpHandler
    public void handle(@NonNull OpenAppRequest openAppRequest, @Nullable Function1<? super OpenAppResponse, Unit> function1, @Nullable Function1<? super Map<String, ? extends Object>, Unit> function2) {
        OpenAppResponse.Companion companion;
        OpenAppResponseCode openAppResponseCode;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Context context = openAppRequest.getPlatformParams() != null ? openAppRequest.getPlatformParams().getContext() : null;
            if (context == null) {
                if (function1 != null) {
                    function1.invoke(OpenAppResponse.INSTANCE.error(OpenAppResponseCode.UNKNOWN_ERROR));
                    return;
                }
                return;
            }
            Map<String, Object> params = openAppRequest.getParams();
            if (params == null) {
                params = new HashMap<>();
            }
            params.remove(AndroidOpenAppKeys.CONTEXT);
            params.remove(AndroidOpenAppKeys.BUNDLE);
            HashMap map = new HashMap(params);
            Bundle bundle = new Bundle();
            bundle.putSerializable(OpenAppKeys.LINK_PARAMS, map);
            fillBundleFromParams(bundle, map);
            if (!PersonalSwitchManager.personalMultiTabPerformance()) {
                bundle.putLong(DeepLinkMHelper.PARAM_ROUTER_START, jCurrentTimeMillis);
                bundle.putLong("routerEnd", System.currentTimeMillis());
            }
            boolean flag = (context instanceof Activity) && PersonalFoldManager.isExpanded((Activity) context);
            if (!PersonalSwitchManager.browseHistoryJumpGunDegrade() && !flag && "BrowserHistory_index".equals(parseTaroModuleName(map.get("pageInfo")))) {
                BrowseHistoryJumpGunManager.tryJumpGun();
            }
            DeepLinkPersonalCommonHelper.startPersonalMultiTabActivity(context, bundle);
            if (function1 != null) {
                function1.invoke(OpenAppResponse.INSTANCE.success(null));
            }
        } catch (ActivityNotFoundException unused) {
            if (function1 != null) {
                companion = OpenAppResponse.INSTANCE;
                openAppResponseCode = OpenAppResponseCode.MODULE_NOT_FOUND;
                function1.invoke(companion.error(openAppResponseCode));
            }
        } catch (Throwable unused2) {
            if (function1 != null) {
                companion = OpenAppResponse.INSTANCE;
                openAppResponseCode = OpenAppResponseCode.UNKNOWN_ERROR;
                function1.invoke(companion.error(openAppResponseCode));
            }
        }
    }
}
