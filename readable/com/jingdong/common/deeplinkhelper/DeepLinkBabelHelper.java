package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.jd.lib.ttt.page.TTTMultiPageActivity;
import com.jingdong.app.mall.bundle.jdattract.utils.MobileConfigUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.babelrn.utils.BabelFilterUtil;
import com.jingdong.common.babelrn.utils.M2BabelHelper;
import com.jingdong.common.framework.interfaces.IBabelPerformance;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.common.openlinktime.OpenLinkTimeManager;
import com.jingdong.common.utils.WebViewHelper;
import com.jingdong.common.web.MKeyNames;
import com.jingdong.common.web.util.URLUtils;
import com.jingdong.jdsdk.utils.SerializableContainer;
import com.jingdong.jdsdk.utils.URLParamMap;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import java.net.URLDecoder;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkBabelHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_BABEL_ACTIVITY`、`HOST_PHONE_BABEL_ACTIVITY`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getBabelActivityId</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getUrl</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getUseLoadH5</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getUseNewLoad</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>isTTTMultiPageActivity</code></td><td>2</td></tr>
 * <tr><td>6</td><td>private</td><td><code>preLoadHtml</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>preLoadHtmlAll</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>preLoadHtmlSkipConfig</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startBabelActivity</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startBabelVideoActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkBabelHelper {
    public static final String HOST_BABEL_ACTIVITY = "babelactivity";
    public static final String HOST_PHONE_BABEL_ACTIVITY = "phonebabelactivity";

    public static String getBabelActivityId(Bundle bundle, String text2) {
        String string = bundle.getString("activityId");
        return (!TextUtils.isEmpty(string) || TextUtils.isEmpty(text2)) ? string : WebViewHelper.getBabelActivityId(text2);
    }

    public static String getUrl(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("url");
        if (string != null) {
            return string;
        }
        try {
            URLParamMap map = ((SerializableContainer) bundle.getSerializable("urlParamMap")).getMap();
            return map != null ? URLDecoder.decode(map.get((Object) "to"), "utf-8") : string;
        } catch (Exception unused) {
            return bundle.getString("webUrl");
        }
    }

    public static String getUseLoadH5(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("useLoadH5");
        if (string != null) {
            return string;
        }
        try {
            URLParamMap map = ((SerializableContainer) bundle.getSerializable("urlParamMap")).getMap();
            return map != null ? map.get((Object) "useLoadH5") : string;
        } catch (Exception unused) {
            return string;
        }
    }

    public static String getUseNewLoad(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("useNewLoad");
        if (string != null) {
            return string;
        }
        try {
            URLParamMap map = ((SerializableContainer) bundle.getSerializable("urlParamMap")).getMap();
            return map != null ? map.get((Object) "useNewLoad") : string;
        } catch (Exception unused) {
            return string;
        }
    }

    private static boolean isTTTMultiPageActivity(Context context, Bundle bundle) {
        try {
            String url = getUrl(bundle);
            boolean zEquals = TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("babel", "multiPage", "new", "1"));
            if (TextUtils.isEmpty(url) || !zEquals || TextUtils.isEmpty(URLUtils.getQueryParameter(url, "mTabId"))) {
                return false;
            }
            Intent intent = new Intent(context, (Class<?>) TTTMultiPageActivity.class);
            if (!bundle.containsKey("url")) {
                bundle.putString("url", url);
            }
            intent.putExtras(bundle);
            context.startActivity(intent);
            JumpUtil.finishInterfaceActivity(context);
            return true;
        } catch (Exception error11) {
            error11.printStackTrace();
            return false;
        }
    }

    private static boolean preLoadHtml(String text2) {
        if (BabelFilterUtil.containsActivityId(JDMobileConfig.getInstance().getConfig("babel", "babelPreloadHtml", "blackIds", ""), text2)) {
            return false;
        }
        return BabelFilterUtil.containsActivityId(JDMobileConfig.getInstance().getConfig("babel", "babelPreloadHtml", MobileConfigUtils.KEY_IDS, ""), text2);
    }

    private static boolean preLoadHtmlAll(String text2) {
        if (BabelFilterUtil.containsActivityId(JDMobileConfig.getInstance().getConfig("babel", "babelPreloadHtmlAll", "blackIds", ""), text2)) {
            return false;
        }
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("babel", "babelPreloadHtmlAll", "switchType", ""));
    }

    private static boolean preLoadHtmlSkipConfig() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("babel", "babelPreloadHtml", MKeyNames.KEY_SKIP_CONFIG, "1"));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    public static void startBabelActivity(Context context, Bundle bundle, int index) {
        String openLinkSwitch;
        String strTttOldLinkString;
        String babelActivityId;
        if (isTTTMultiPageActivity(context, bundle)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String url = getUrl(bundle);
        String useNewLoad = getUseNewLoad(bundle);
        if ("1".equals(useNewLoad)) {
            bundle.putBoolean("newLinkRoad", true);
        } else if ("0".equals(useNewLoad)) {
            bundle.putBoolean("newLinkRoad", false);
        } else {
            if (M2BabelHelper.useSingleTTTNewLinkSwitch()) {
                openLinkSwitch = M2BabelHelper.tttNewLinkString();
                strTttOldLinkString = M2BabelHelper.tttOldLinkString();
            } else {
                openLinkSwitch = OpenLinkTimeManager.getInstance().getOpenLinkSwitch("ttt_new_link_string");
                strTttOldLinkString = "";
            }
            if (TextUtils.isEmpty(openLinkSwitch)) {
                babelActivityId = "";
            } else {
                if (openLinkSwitch.contains("all")) {
                    bundle.putBoolean("newLinkRoad", true);
                } else if (!TextUtils.isEmpty(url)) {
                    babelActivityId = WebViewHelper.getBabelActivityId(url);
                    if (!TextUtils.isEmpty(babelActivityId) && openLinkSwitch.contains(babelActivityId)) {
                        bundle.putBoolean("newLinkRoad", true);
                    }
                }
                babelActivityId = "";
            }
            if (!TextUtils.isEmpty(strTttOldLinkString)) {
                if (TextUtils.isEmpty(babelActivityId) && !TextUtils.isEmpty(url)) {
                    babelActivityId = WebViewHelper.getBabelActivityId(url);
                }
                if (!TextUtils.isEmpty(babelActivityId) && strTttOldLinkString.contains(babelActivityId)) {
                    bundle.putBoolean("newLinkRoad", false);
                }
            }
        }
        if ("1".equals(getUseLoadH5(bundle))) {
            bundle.putBoolean("useLoadH5", true);
        } else if ("0".equals(useNewLoad)) {
            bundle.putBoolean("useLoadH5", false);
        } else {
            String config = JDMobileConfig.getInstance().getConfig("babel", "TTT-confirmH5-aids", "TTT-confirmH5-aids", "");
            if (!TextUtils.isEmpty(config)) {
                if (config.contains("all")) {
                    bundle.putBoolean("useLoadH5", true);
                } else if (!TextUtils.isEmpty(url)) {
                    String babelActivityId2 = WebViewHelper.getBabelActivityId(url);
                    if (!TextUtils.isEmpty(babelActivityId2) && config.contains(babelActivityId2)) {
                        bundle.putBoolean("useLoadH5", true);
                    }
                }
            }
        }
        if (!bundle.getBoolean("newLinkRoad") && !TextUtils.isEmpty(url) && !url.contains("has_native=1")) {
            String babelActivityId3 = getBabelActivityId(bundle, url);
            if (preLoadHtml(babelActivityId3)) {
                bundle.putBoolean("tttExpGroup", true);
                bundle.putBoolean(MKeyNames.KEY_SKIP_CONFIG, preLoadHtmlSkipConfig());
            } else if (preLoadHtmlAll(babelActivityId3)) {
            }
            com.jingdong.hybrid.preload.a.INSTANCE.preloadHTML(context, url, bundle);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(IBabelPerformance.KEY_ENTRY_TIME, System.currentTimeMillis());
        bundle2.putString(IBabelPerformance.KEY_INTERACTION_TYPE, "click");
        bundle2.putBoolean(IBabelPerformance.KEY_IS_IN_MULTI_TAB, false);
        bundle2.putBoolean(IBabelPerformance.KEY_IS_INSET_PAGE, false);
        bundle2.putString(IBabelPerformance.KEY_ENTRY_TYPE, "full");
        bundle.putBundle(IBabelPerformance.KEY_ENTRY_TIME, bundle2);
        if (!bundle.containsKey(DeepLinkMHelper.PARAM_ROUTER_START)) {
            bundle.putLong(DeepLinkMHelper.PARAM_ROUTER_START, jCurrentTimeMillis);
        }
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_BABEL_ACTIVITY).toString(), bundle, index);
    }

    @Deprecated
    public static void startBabelVideoActivity(Context context, Bundle bundle) {
    }
}
