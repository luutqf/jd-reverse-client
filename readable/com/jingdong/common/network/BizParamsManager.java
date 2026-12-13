package com.jingdong.common.network;

import android.text.TextUtils;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleManager;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.AppProperties;
import com.jingdong.common.guard.JDGuardHelper;
import com.jingdong.common.network.encrypt.EncryptStatParamController;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.sdk.hometag.HomeTagUtil;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/network/BizParamsManager.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`edgeParamFetcher`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>fetchParam</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getEncryptFormParams</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getFormParams</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isEnableUserTags</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isSdTokenParamEnabled</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class BizParamsManager {
    private static final IBizParamFetcher jdGuardFetcher = new IBizParamFetcher() { // from class: com.jingdong.common.network.BizParamsManager.1
        @Override // com.jingdong.common.network.BizParamsManager.IBizParamFetcher
        public String fetchParam(HttpSetting httpSetting) {
            return JDGuardHelper.getDlbValue();
        }
    };
    private static final IBizParamFetcher userPathFetcher = new IBizParamFetcher() { // from class: com.jingdong.common.network.BizParamsManager.2
        @Override // com.jingdong.common.network.BizParamsManager.IBizParamFetcher
        public String fetchParam(HttpSetting httpSetting) {
            if (httpSetting == null || !httpSetting.isAddUserPathData()) {
                return null;
            }
            return JDMtaUtils.getUserPathData();
        }
    };
    private static final IBizParamFetcher deviceTypeFetcher = new IBizParamFetcher() { // from class: com.jingdong.common.network.BizParamsManager.3
        @Override // com.jingdong.common.network.BizParamsManager.IBizParamFetcher
        public String fetchParam(HttpSetting httpSetting) {
            return EncryptStatParamController.getDeviceType();
        }
    };
    private static final IBizParamFetcher userTags = new IBizParamFetcher() { // from class: com.jingdong.common.network.BizParamsManager.4
        @Override // com.jingdong.common.network.BizParamsManager.IBizParamFetcher
        public String fetchParam(HttpSetting httpSetting) {
            if (!BizParamsManager.isEnableUserTags()) {
                return null;
            }
            try {
                return HomeTagUtil.getTags();
            } catch (Throwable error2) {
                if (!OKLog.D) {
                    return null;
                }
                OKLog.e("userTags", "fetch error => " + error2);
                return null;
            }
        }
    };
    public static IBizParamFetcher edgeParamFetcher = null;

    public interface IBizParamFetcher {
        String fetchParam(HttpSetting httpSetting);
    }

    public static Map<String, String> getEncryptFormParams(HttpSetting httpSetting) {
        HashMap map = new HashMap();
        IBizParamFetcher iBizParamFetcher = edgeParamFetcher;
        if (iBizParamFetcher != null) {
            try {
                String strFetchParam = iBizParamFetcher.fetchParam(httpSetting);
                if (!TextUtils.isEmpty(strFetchParam)) {
                    map.put("xAPIUserFeatureData", strFetchParam);
                }
            } catch (Throwable error2) {
                error2.printStackTrace();
            }
        }
        return map;
    }

    public static Map<String, String> getFormParams(HttpSetting httpSetting) {
        HashMap map = new HashMap();
        String strFetchParam = jdGuardFetcher.fetchParam(httpSetting);
        if (!TextUtils.isEmpty(strFetchParam)) {
            map.put("xAPIDlb", strFetchParam);
        }
        String strFetchParam2 = userPathFetcher.fetchParam(httpSetting);
        if (!TextUtils.isEmpty(strFetchParam2)) {
            map.put("xAPIUserPathData", strFetchParam2);
        }
        String strFetchParam3 = deviceTypeFetcher.fetchParam(httpSetting);
        if (!TextUtils.isEmpty(strFetchParam3)) {
            map.put("xAPIDevice", strFetchParam3);
        }
        String globalToken = JDGlobalHeadersMemCache.getInstance().getGlobalToken();
        if (!TextUtils.isEmpty(globalToken)) {
            map.put("xAPILcs", globalToken);
        }
        String strFetchParam4 = userTags.fetchParam(httpSetting);
        if (!TextUtils.isEmpty(strFetchParam4)) {
            map.put("xAPIUserTags", strFetchParam4);
        }
        if (isSdTokenParamEnabled()) {
            String sdToken = JDRiskHandleManager.getInstance().getSdToken();
            if (!TextUtils.isEmpty(sdToken)) {
                map.put("xAPISdToken", sdToken);
            }
        }
        if (!AppProperties.isJDMall() && httpSetting != null && TextUtils.isEmpty(httpSetting.getAppId()) && httpSetting.getQueryParam() != null && !httpSetting.getQueryParam().containsKey("loginType")) {
            map.put("loginType", AppProperties.getAPPLoginType());
        }
        return map;
    }

    public static boolean isEnableUserTags() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "businessSwitch", "userTags", "1"));
    }

    public static boolean isSdTokenParamEnabled() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "businessSwitch", "sdTokenParam", "0"));
    }
}
