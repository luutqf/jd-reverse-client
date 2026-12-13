package com.jingdong.jdsdk.network.toolbox;

import com.android.volley.LibType;
import com.jd.framework.network.JDResponse;
import com.jd.framework.network.JDResponseListener;
import com.jd.framework.network.request.JDRequest;
import com.jd.framework.network.request.JDVerifyCodeRequest;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import com.jingdong.sdk.oklog.OKLog;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/JDImageRequestFactory.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>checkVerifycodeResponseState</code></td><td>2</td></tr>
 * <tr><td>2</td><td>private</td><td><code>saveLocalCacheImage</code></td><td>2</td></tr>
 * <tr><td>3</td><td>protected</td><td><code>handleResponse</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>createJDRequest</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>createResponseListener</code></td><td>4</td></tr>
 * <tr><td>7</td><td>public</td><td><code>initJDRequest</code></td><td>5</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDImageRequestFactory extends AbstractJDRequestFactory {
    private static final String TAG = JDJsonRequestFactory.class.getSimpleName();
    protected static int duplicateImageUrlCount = 0;
    protected static String lastImageUrl = null;

    public static class ImageResponseListener extends JDResponseBaseListener<byte[]> {
        public ImageResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest<byte[]> jDRequest) {
            super(httpGroup, httpSetting, httpRequest, jDRequest);
        }

        private void checkVerifycodeResponseState(Map<String, String> map) throws HttpError {
            String text = map.get("JD-Code");
            if (text == null) {
                text = map.get("jd-code");
            }
            if (text != null) {
                String text2 = TNConstants.LEFT_SQUARE_BRACKET + text + "]";
                if (OKLog.D) {
                    OKLog.v(JDResponseBaseListener.TAG, "VerifyCode state:" + text2);
                }
                if (HttpError.VERIFY_STATUS_SUCCESS.equals(text2)) {
                    return;
                }
                if (HttpError.VERIFY_STATUS_OVERCOUNT.equals(text2) || HttpError.VERIFY_STATUS_OVERTIME.equals(text2) || HttpError.VERIFY_STATUS_UNKNOW.equals(text2)) {
                    HttpError httpError = new HttpError();
                    httpError.setErrorCode(2);
                    httpError.setValidDataErrorCode(text2);
                    throw httpError;
                }
            }
        }

        private void saveLocalCacheImage(HttpSetting httpSetting, HttpResponse httpResponse) {
            FileService.Directory directory = FileService.getDirectory(1);
            if (directory != null) {
                String text = httpSetting.getMd5() + FileService.CACHE_EXT_NAME_IMAGE;
                if (httpResponse == null) {
                    return;
                }
                boolean zSaveToSDCardWithType = FileService.saveToSDCardWithType(directory, text, httpResponse.getInputData(), 1);
                if (zSaveToSDCardWithType) {
                    File file = new File(directory.getDir(), text);
                    if (httpSetting.isNeedShareImage()) {
                        httpResponse.setShareImagePath(FileService.saveShareImage(file));
                    }
                    httpResponse.setSaveFile(file);
                    httpResponse.setLength(file.length());
                }
                if (OKLog.D) {
                    OKLog.d(JDResponseBaseListener.TAG, "id:" + httpSetting.getId() + "- save image file -->> " + zSaveToSDCardWithType);
                }
            }
        }

        @Override // com.jingdong.jdsdk.network.toolbox.JDResponseBaseListener
        protected void handleResponse(HttpResponse httpResponse, JDResponse<byte[]> jDResponse) throws Exception {
            httpResponse.setInputData(jDResponse.getData());
            httpResponse.setHeader(jDResponse.getHeaders());
            if (jDResponse.isCache()) {
                if (this.httpSetting.isNeedShareImage()) {
                    httpResponse.setShareImagePath(FileService.saveShareImage(jDResponse.getData()));
                }
                if (!this.httpSetting.isLocalFileCache()) {
                    return;
                }
                File fileFindCachesFileByMd5 = this.httpRequest.findCachesFileByMd5();
                if (fileFindCachesFileByMd5 != null) {
                    httpResponse.setSaveFile(fileFindCachesFileByMd5);
                    httpResponse.setLength(fileFindCachesFileByMd5.length());
                    return;
                }
            } else if (!this.httpSetting.isLocalFileCache()) {
                return;
            }
            saveLocalCacheImage(this.httpSetting, httpResponse);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.JDResponseBaseListener, com.jd.framework.network.JDResponseListener
        public void onEnd(JDResponse<byte[]> jDResponse) {
            try {
                checkVerifycodeResponseState(jDResponse.getHeaders());
                super.onEnd(jDResponse);
            } catch (HttpError error11) {
                this.httpSetting.onError(error11);
            }
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    public JDRequest createJDRequest(HttpGroup httpGroup, HttpRequest httpRequest, HttpSetting httpSetting, String text) {
        if (OKLog.D) {
            OKLog.d(TAG, "downImage:id:" + httpSetting.getId() + ",url:" + text);
        }
        JDVerifyCodeRequest jDVerifyCodeRequest = new JDVerifyCodeRequest(httpSetting.isPost() ? 1 : 0, text);
        initJDRequest(httpRequest, httpSetting, text, jDVerifyCodeRequest, createResponseListener(httpGroup, httpSetting, httpRequest, jDVerifyCodeRequest));
        return jDVerifyCodeRequest;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    public JDResponseListener createResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest jDRequest) {
        return new ImageResponseListener(httpGroup, httpSetting, httpRequest, jDRequest);
    }

    public <T> void initJDRequest(HttpRequest httpRequest, HttpSetting httpSetting, String text, JDRequest<T> jDRequest, JDResponseListener jDResponseListener) {
        if (5000 - httpSetting.getType() == 0) {
            if (text.equals(lastImageUrl)) {
                duplicateImageUrlCount++;
            } else {
                duplicateImageUrlCount = 0;
            }
            lastImageUrl = text;
            if (duplicateImageUrlCount > 10) {
                JDHttpTookit.getEngine().getExceptionReportDelegate().reportDuplicatePicException(text);
            }
        }
        jDRequest.setResponseListener(jDResponseListener);
        jDRequest.setUseCookies(httpSetting.isUseCookies());
        jDRequest.setParams(httpSetting.getPostMapParams());
        jDRequest.setCacheModel(convertCacheToJDRequestCache(httpSetting.getCacheMode()));
        if (httpSetting.getLocalFileCacheTime() > 0) {
            jDRequest.setCacheTime(httpSetting.getLocalFileCacheTime());
        }
        jDRequest.setCacheKey(httpSetting.getMd5());
        jDRequest.setMaxNumRetries(httpSetting.getAttempts() - 1);
        jDRequest.setConnectTimeoutMs(httpSetting.getConnectTimeout());
        jDRequest.setReadTimeoutMs(httpSetting.getReadTimeout());
        jDRequest.setPriority(convertPriorityToJDRequestPriority(httpSetting.getPriority()));
        jDRequest.setSequence(httpSetting.getId());
        jDRequest.setUseDomainName(!(JDHttpTookit.getEngine().getHttpDnsControllerImpl().isOpenDnsControl() && JDHttpTookit.getEngine().getHttpDnsControllerImpl().canUseHttpDns(httpSetting.getHost())));
        HashMap map = new HashMap();
        map.putAll(JDHttpTookit.getEngine().getStatInfoConfigImpl().getUniformHeaderField(false, httpSetting.isEnableEncryptTransmission()));
        map.putAll(httpSetting.getHeaderMap());
        jDRequest.setHeader(map);
        jDRequest.setNetLibType((!httpSetting.incompatibleWithOkHttp() && RuntimeConfigHelper.isUseOkhttp()) ? LibType.type_okhttp : LibType.type_http_url_connection);
        jDRequest.setForce2HttpFlag(JDHttpTookit.getEngine().getExternalDebugConfigImpl().isForceHttpDownGrade());
        httpRequest.setJDRequestTag(jDRequest.getTag());
    }
}
