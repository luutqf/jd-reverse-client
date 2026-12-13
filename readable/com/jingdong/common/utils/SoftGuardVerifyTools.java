package com.jingdong.common.utils;

import com.jingdong.common.network.DefaultEffectHttpListener;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/utils/SoftGuardVerifyTools.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>checkAndHandleEvent</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isWindowShowing</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>shouldInterceptRequest</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SoftGuardVerifyTools extends BaseGuardVerifyTool {
    @Override // com.jingdong.common.utils.BaseGuardVerifyTool
    public boolean checkAndHandleEvent(HttpResponse httpResponse, HttpSetting httpSetting, boolean flag) {
        if (!flag) {
            return false;
        }
        try {
            JDHttpTookit.getEngine().getGuardVerifyPlugin().onTriggerVerifyCheck(httpSetting.getFunctionId(), httpResponse.getHeader().get("X_Verify_Add"), httpResponse.getHeader().get("X_Verify_Expire"));
            if (httpSetting.getOnEndListener() != null && (httpSetting.getOnEndListener() instanceof DefaultEffectHttpListener)) {
                ((DefaultEffectHttpListener) httpSetting.getOnEndListener()).clearMission();
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public boolean isWindowShowing() {
        return JDHttpTookit.getEngine().getGuardVerifyPlugin().isVerifyWindowShowing();
    }

    @Override // com.jingdong.common.utils.BaseGuardVerifyTool
    public boolean shouldInterceptRequest(HttpResponse httpResponse) {
        Map<String, String> header = httpResponse.getHeader();
        return header != null && header.containsKey("X_Verify_Add") && header.containsKey("X_Verify_Expire");
    }
}
