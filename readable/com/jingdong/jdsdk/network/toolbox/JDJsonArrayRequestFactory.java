package com.jingdong.jdsdk.network.toolbox;

import com.jd.framework.json.JDJSONArray;
import com.jd.framework.network.JDResponse;
import com.jd.framework.network.JDResponseListener;
import com.jd.framework.network.request.JDFastJsonArrayRequest;
import com.jd.framework.network.request.JDJsonArrayRequest;
import com.jd.framework.network.request.JDRequest;
import com.jingdong.jdsdk.utils.JSONArrayPoxy;
import org.json.JSONArray;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/JDJsonArrayRequestFactory.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>protected</td><td><code>handleResponse</code></td><td>2</td></tr>
 * <tr><td>2</td><td>protected</td><td><code>handleResponse</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>createJDRequest</code></td><td>4</td></tr>
 * <tr><td>4</td><td>public</td><td><code>createResponseListener</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDJsonArrayRequestFactory extends JDJsonRequestFactory {

    public static class FastJsonArrayResponseListener extends JDResponseBaseListener<JDJSONArray> {
        public FastJsonArrayResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest<JDJSONArray> jDRequest) {
            super(httpGroup, httpSetting, httpRequest, jDRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.JDResponseBaseListener
        protected void handleResponse(HttpResponse httpResponse, JDResponse<JDJSONArray> jDResponse) throws Exception {
            JDJSONArray data = jDResponse.getData();
            httpResponse.setFastJsonArray(data);
            httpResponse.setString(data != null ? data.toString() : "");
            httpResponse.setHeader(jDResponse.getHeaders());
        }
    }

    public static class JsonArrayResponseListener extends JDResponseBaseListener<JSONArray> {
        public JsonArrayResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest<JSONArray> jDRequest) {
            super(httpGroup, httpSetting, httpRequest, jDRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.JDResponseBaseListener
        protected void handleResponse(HttpResponse httpResponse, JDResponse<JSONArray> jDResponse) throws Exception {
            JSONArrayPoxy jsonArrayPoxy = new JSONArrayPoxy(jDResponse.getData());
            httpResponse.setJsonArray(jsonArrayPoxy);
            httpResponse.setString(jsonArrayPoxy.toString());
            httpResponse.setHeader(jDResponse.getHeaders());
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.JDJsonRequestFactory, com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    public JDRequest createJDRequest(HttpGroup httpGroup, HttpRequest httpRequest, HttpSetting httpSetting, String text) {
        JDRequest jDJsonArrayRequest = !httpSetting.isUseFastJsonParser() ? new JDJsonArrayRequest(httpSetting.isPost() ? 1 : 0, text, null, null) : new JDFastJsonArrayRequest(httpSetting.isPost() ? 1 : 0, text, null, null);
        initJDRequest(httpRequest, httpSetting, text, jDJsonArrayRequest, createResponseListener(httpGroup, httpSetting, httpRequest, jDJsonArrayRequest));
        return jDJsonArrayRequest;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.JDJsonRequestFactory, com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    public JDResponseListener createResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest jDRequest) {
        return !httpSetting.isUseFastJsonParser() ? new JsonArrayResponseListener(httpGroup, httpSetting, httpRequest, jDRequest) : new FastJsonArrayResponseListener(httpGroup, httpSetting, httpRequest, jDRequest);
    }
}
