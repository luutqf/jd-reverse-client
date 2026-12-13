package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.toolbox.HttpConstant;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.network.utils.HttpUtils;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/utils/SampleGuardVerifyTools.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>checkAndHandleEvent</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>shouldInterceptRequest</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SampleGuardVerifyTools extends BaseGuardVerifyTool {
    @Override // com.jingdong.common.utils.BaseGuardVerifyTool
    public boolean checkAndHandleEvent(HttpResponse httpResponse, HttpSetting httpSetting, boolean flag) {
        if (httpResponse != null && httpSetting != null && flag && httpResponse.getHeader() != null && !httpResponse.getHeader().isEmpty()) {
            JDHttpTookit.getEngine().getHardGuardVerifyPlugin().triggerGuardVerifyCheck(JDJSON.toJSONString(new HashMap(httpResponse.getHeader())), null);
        }
        return false;
    }

    @Override // com.jingdong.common.utils.BaseGuardVerifyTool
    public boolean shouldInterceptRequest(HttpResponse httpResponse) {
        if (httpResponse == null) {
            return false;
        }
        String headerFieldIgnoreCase = HttpUtils.getHeaderFieldIgnoreCase(httpResponse.getHeader(), HttpConstant.HEADER_KEY_X_RP_CODE);
        return !TextUtils.isEmpty(headerFieldIgnoreCase) && TextUtils.equals(String.valueOf(606), headerFieldIgnoreCase);
    }
}
