package com.jingdong.common.utils.inter;

import android.app.Activity;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;

/**
 * 逆向注释：`com/jingdong/common/utils/inter/JDOverseasGuideUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`activity`、`isFromColdStart`、`lbsInfo`、`listener`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getNavGuideShowState</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onNavGuideShow</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>requestPopServer</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDOverseasGuideUtil {
    private static boolean sNavGuideShowed = false;

    public static class AreaPopOptions {
        public Activity activity;
        public boolean isFromColdStart = true;
        public JDLocation lbsInfo;
        public IAreaPopResultListener listener;
    }

    public interface IAreaPopResultListener {
        void onPopResult(JDOverseasModel jDOverseasModel);
    }

    public static boolean getNavGuideShowState() {
        return sNavGuideShowed;
    }

    public static void onNavGuideShow() {
        sNavGuideShowed = true;
    }

    public static void requestPopServer(final AreaPopOptions areaPopOptions) {
        if (areaPopOptions == null || areaPopOptions.listener == null) {
            return;
        }
        HttpSetting httpSetting = new HttpSetting();
        JDOverseasModel.initParams(httpSetting, areaPopOptions.lbsInfo, areaPopOptions.isFromColdStart ? "0" : "9");
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.inter.JDOverseasGuideUtil.1
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                if (httpResponse == null) {
                    onError(null);
                    return;
                }
                JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                if (fastJsonObject == null) {
                    onError(null);
                    return;
                }
                JDJSONObject jDJSONObjectOptJSONObject = fastJsonObject.optJSONObject("data");
                if (jDJSONObjectOptJSONObject == null) {
                    onError(null);
                    return;
                }
                JDOverseasModel jDOverseasModel = new JDOverseasModel(jDJSONObjectOptJSONObject);
                IAreaPopResultListener iAreaPopResultListener = areaPopOptions.listener;
                if (iAreaPopResultListener != null) {
                    iAreaPopResultListener.onPopResult(jDOverseasModel);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                IAreaPopResultListener iAreaPopResultListener = areaPopOptions.listener;
                if (iAreaPopResultListener != null) {
                    iAreaPopResultListener.onPopResult(null);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
            }
        });
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }
}
