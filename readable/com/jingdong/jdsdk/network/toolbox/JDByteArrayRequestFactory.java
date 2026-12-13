package com.jingdong.jdsdk.network.toolbox;

import com.jd.framework.network.JDResponse;
import com.jd.framework.network.JDResponseListener;
import com.jd.framework.network.request.JDByteArrayRequest;
import com.jd.framework.network.request.JDRequest;

/**
 * 字节数组请求工厂（原混淆类
 * {@code com.jingdong.jdsdk.network.toolbox.JDByteArrayRequestFactory}，50 行，
 * extends JDJsonRequestFactory）。
 *
 * <p>用于返回原始 `byte[]` 的请求（文件/图片/二进制接口）：
 * <ul>
 *   <li>{@link ByteArrayResponseListener}：handleResponse 把 byte[] 同时写入
 *       httpResponse 的 string/inputData；</li>
 *   <li>{@link #createJDRequest}：按 isPost 构造 JDByteArrayRequest（非 fastjson 模式）；</li>
 *   <li>{@link #createResponseListener}：创建 ByteArrayResponseListener。</li>
 * </ul>
 */
public class JDByteArrayRequestFactory extends JDJsonRequestFactory {

    /** 字节数组响应监听（原内部类 ByteArrayResponseListener）。 */
    public static class ByteArrayResponseListener extends JDResponseBaseListener<byte[]> {
        public ByteArrayResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest<byte[]> jDRequest) {
            super(httpGroup, httpSetting, httpRequest, jDRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.JDResponseBaseListener
        protected void handleResponse(HttpResponse httpResponse, JDResponse<byte[]> jDResponse) throws Exception {
            byte[] data = jDResponse.getData();
            httpResponse.setHeader(jDResponse.getHeaders());
            httpResponse.setString(data != null ? new String(data) : "");
            httpResponse.setInputData(data);
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.JDJsonRequestFactory, com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    /** 创建字节数组请求（原方法 createJDRequest）。 */
    public JDRequest createJDRequest(HttpGroup httpGroup, HttpRequest httpRequest, HttpSetting httpSetting, String text) {
        JDByteArrayRequest jDByteArrayRequest = !httpSetting.isUseFastJsonParser() ? new JDByteArrayRequest(httpSetting.isPost() ? 1 : 0, text) : null;
        initJDRequest(httpRequest, httpSetting, text, jDByteArrayRequest, createResponseListener(httpGroup, httpSetting, httpRequest, jDByteArrayRequest));
        return jDByteArrayRequest;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.JDJsonRequestFactory, com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    /** 创建响应监听器（原方法 createResponseListener）。 */
    public JDResponseListener createResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest jDRequest) {
        return new ByteArrayResponseListener(httpGroup, httpSetting, httpRequest, jDRequest);
    }
}
