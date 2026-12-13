package com.jingdong.common.utils.http;

import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/utils/http/MultiRequestTokenHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>bindToken</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>hasPermission</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MultiRequestTokenHelper {
    private static final String TOKEN = "multi_request_helper_token";
    private String currenToken = "";

    public void bindToken(HttpSetting httpSetting) {
        if (httpSetting == null) {
            return;
        }
        Map<String, Object> moreParams = httpSetting.getMoreParams();
        String text = System.currentTimeMillis() + "";
        this.currenToken = text;
        moreParams.put(TOKEN, text);
        httpSetting.setMoreParams(moreParams);
    }

    public boolean hasPermission(HttpResponse httpResponse) {
        if (httpResponse == null) {
            return false;
        }
        return this.currenToken.equals((String) httpResponse.getMoreParams().get(TOKEN));
    }
}
