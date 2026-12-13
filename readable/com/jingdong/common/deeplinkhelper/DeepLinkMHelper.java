package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.jump.OpenAppJumpController;
import com.jingdong.common.openlinktime.OpenLinkTimeManager;
import com.jingdong.common.web.CommonMHybridHelper;
import com.jingdong.common.web.WebHybridUtils;
import com.jingdong.common.web.WebJumpUtils;
import com.jingdong.common.web.WebOfflineLoaderManager;
import com.jingdong.common.web.WebPreLoadHelper;
import com.jingdong.common.web.ui.CommonMHelper;
import com.jingdong.common.web.util.WebUtils;
import com.jingdong.common.web.xrender.XRenderHelper;
import com.jingdong.hybrid.halfsheet.WebHalfSheetActivity;
import com.jingdong.jdsdk.utils.SerializableContainer;
import com.jingdong.jdsdk.utils.URLParamMap;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkMHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`PARAM_HYBRID_ROUTER_END`、`PARAM_HYBRID_ROUTER_START`、`PARAM_ROUTER_START`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startWebActivity</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startWebActivityForResult</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startWebActivityFullScreen</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startWebHalfSheetActivity</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startWebActivity</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startWebActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkMHelper {
    public static final String PARAM_HYBRID_ROUTER_END = "hybridRouterEnd";
    public static final String PARAM_HYBRID_ROUTER_START = "hybridRouterStart";
    public static final String PARAM_ROUTER_START = "routerStart";

    public static void startWebActivity(Context context, Bundle bundle) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (bundle != null) {
            bundle.putLong(PARAM_ROUTER_START, jCurrentTimeMillis);
            bundle.putLong(PARAM_HYBRID_ROUTER_START, jCurrentTimeMillis);
        }
        String strAddCustomParams = WebUtils.addCustomParams(null, bundle);
        boolean zSendClickEvent = XRenderHelper.sendClickEvent(strAddCustomParams);
        if (WebJumpUtils.is2Native(context, bundle)) {
            return;
        }
        if (!zSendClickEvent) {
            com.jingdong.hybrid.preload.a.INSTANCE.preloadHTML(context, strAddCustomParams, bundle);
        }
        DeepLinkUri.Builder builderHost = new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkCommonHelper.HOST_WEBACTIVITY);
        if (WebHybridUtils.hybridEnable && !zSendClickEvent) {
            bundle = WebPreLoadHelper.startPreLoadForBundle(WebOfflineLoaderManager.createOfflineLoaderForBundle(bundle, CommonMHybridHelper.sOfflineParamGetter));
        }
        OpenLinkTimeManager.getInstance().enterM(bundle != null ? bundle.getInt(OpenAppJumpController.KEY_OPEN_LINK_PARAMS, 0) : 0);
        if (bundle != null) {
            bundle.putLong(PARAM_HYBRID_ROUTER_END, System.currentTimeMillis());
        }
        DeepLinkDispatch.startActivityDirect(context, builderHost.toString(), bundle);
        CommonMHelper.prepareXWebView(bundle);
    }

    public static void startWebActivityForResult(Activity activity, Bundle bundle, int index) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strAddCustomParams = WebUtils.addCustomParams(null, bundle);
        boolean zSendClickEvent = XRenderHelper.sendClickEvent(strAddCustomParams);
        if (WebJumpUtils.is2Native(activity, bundle)) {
            return;
        }
        if (!zSendClickEvent) {
            com.jingdong.hybrid.preload.a.INSTANCE.preloadHTML(activity, strAddCustomParams, bundle);
        }
        DeepLinkUri.Builder builderHost = new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkCommonHelper.HOST_WEBACTIVITY);
        if (WebHybridUtils.hybridEnable && !zSendClickEvent) {
            bundle = WebPreLoadHelper.startPreLoadForBundle(WebOfflineLoaderManager.createOfflineLoaderForBundle(bundle, CommonMHybridHelper.sOfflineParamGetter));
        }
        OpenLinkTimeManager.getInstance().enterM(bundle != null ? bundle.getInt(OpenAppJumpController.KEY_OPEN_LINK_PARAMS, 0) : 0);
        if (bundle != null) {
            bundle.putLong(PARAM_ROUTER_START, jCurrentTimeMillis);
            bundle.putLong(PARAM_HYBRID_ROUTER_START, jCurrentTimeMillis);
            bundle.putLong(PARAM_HYBRID_ROUTER_END, System.currentTimeMillis());
        }
        DeepLinkDispatch.startActivityForResult(activity, builderHost.toString(), bundle, index);
        CommonMHelper.prepareXWebView(bundle);
    }

    public static void startWebActivityFullScreen(Context context, Bundle bundle) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zSendClickEvent = XRenderHelper.sendClickEvent(WebUtils.addCustomParams(null, bundle));
        if (WebJumpUtils.is2Native(context, bundle)) {
            return;
        }
        DeepLinkUri.Builder builderHost = new DeepLinkUri.Builder().scheme("jingdong").host("WebActivityLandscape");
        if (WebHybridUtils.hybridEnable && !zSendClickEvent) {
            bundle = WebPreLoadHelper.startPreLoadForBundle(WebOfflineLoaderManager.createOfflineLoaderForBundle(bundle, CommonMHybridHelper.sOfflineParamGetter));
        }
        OpenLinkTimeManager.getInstance().enterM(bundle != null ? bundle.getInt(OpenAppJumpController.KEY_OPEN_LINK_PARAMS, 0) : 0);
        if (bundle != null) {
            bundle.putLong(PARAM_ROUTER_START, jCurrentTimeMillis);
            bundle.putLong(PARAM_HYBRID_ROUTER_START, jCurrentTimeMillis);
            bundle.putLong(PARAM_HYBRID_ROUTER_END, System.currentTimeMillis());
        }
        DeepLinkDispatch.startActivityDirect(context, builderHost.toString(), bundle);
        CommonMHelper.prepareXWebView(bundle);
    }

    public static void startWebHalfSheetActivity(Context context, Bundle bundle) {
        String string = bundle.getString("url");
        if (!TextUtils.isEmpty(string) && bundle.containsKey(TNConstants.CONTAINER_TYPE) && bundle.containsKey("container_offset")) {
            Intent intent = new Intent(context, (Class<?>) WebHalfSheetActivity.class);
            intent.putExtras(bundle);
            intent.putExtra("url", WebUtils.addCustomParams(string, bundle));
            intent.putExtra(TNConstants.CONTAINER_TYPE, bundle.getString(TNConstants.CONTAINER_TYPE));
            intent.putExtra("container_offset", bundle.getString("container_offset"));
            intent.putExtra("container_has_navi", bundle.getString("container_has_navi", "0"));
            context.startActivity(intent);
        }
    }

    public static void startWebActivity(Context context, Bundle bundle, int index) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (bundle != null) {
            bundle.putLong(PARAM_ROUTER_START, jCurrentTimeMillis);
            bundle.putLong(PARAM_HYBRID_ROUTER_START, jCurrentTimeMillis);
        }
        String strAddCustomParams = WebUtils.addCustomParams(null, bundle);
        boolean zSendClickEvent = XRenderHelper.sendClickEvent(strAddCustomParams);
        if (WebJumpUtils.is2Native(context, bundle)) {
            return;
        }
        if (!zSendClickEvent) {
            com.jingdong.hybrid.preload.a.INSTANCE.preloadHTML(context, strAddCustomParams, bundle);
        }
        DeepLinkUri.Builder builderHost = new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkCommonHelper.HOST_WEBACTIVITY);
        if (WebHybridUtils.hybridEnable && !zSendClickEvent) {
            bundle = WebPreLoadHelper.startPreLoadForBundle(WebOfflineLoaderManager.createOfflineLoaderForBundle(bundle, CommonMHybridHelper.sOfflineParamGetter));
        }
        OpenLinkTimeManager.getInstance().enterM(bundle != null ? bundle.getInt(OpenAppJumpController.KEY_OPEN_LINK_PARAMS, 0) : 0);
        if (bundle != null) {
            bundle.putLong(PARAM_HYBRID_ROUTER_END, System.currentTimeMillis());
        }
        DeepLinkDispatch.startActivityDirect(context, builderHost.toString(), bundle, index);
        CommonMHelper.prepareXWebView(bundle);
    }

    public static void startWebActivity(Context context, String text2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong(PARAM_ROUTER_START, jCurrentTimeMillis);
        bundle.putLong(PARAM_HYBRID_ROUTER_START, jCurrentTimeMillis);
        String strAddCustomParams = WebUtils.addCustomParams(text2, null);
        XRenderHelper.sendClickEvent(strAddCustomParams);
        if (WebJumpUtils.is2Native(context, strAddCustomParams, bundle)) {
            return;
        }
        URLParamMap uRLParamMap = new URLParamMap();
        uRLParamMap.put("to", strAddCustomParams);
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle.putSerializable("urlParamMap", serializableContainer);
        bundle.putString("urlAction", "to");
        bundle.putLong(PARAM_ROUTER_START, jCurrentTimeMillis);
        bundle.putLong(PARAM_HYBRID_ROUTER_START, jCurrentTimeMillis);
        bundle.putLong(PARAM_HYBRID_ROUTER_END, System.currentTimeMillis());
        startWebActivity(context, bundle);
    }
}
