package com.jingdong.jdsdk.network.toolbox;

import android.content.Context;
import com.jingdong.jdsdk.network.dependency.IExceptionReportHandler;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/ExceptionReportDelegate.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`reporter`。
 *
 * <h3>成员方法（12 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>reportAEWEvent</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>reportDownloadDowngradeData</code></td><td>6</td></tr>
 * <tr><td>3</td><td>public</td><td><code>reportDuplicatePicException</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>reportHttp2PingTimeoutException</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>reportHttpBusinessException</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>reportHttpException</code></td><td>4</td></tr>
 * <tr><td>7</td><td>public</td><td><code>reportHttpsErrorToServer</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>reportNetException</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>reportSSEException</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>sendMtaCommonData</code></td><td>9</td></tr>
 * <tr><td>11</td><td>public</td><td><code>sendPropertyData</code></td><td>5</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setReporter</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ExceptionReportDelegate implements IExceptionReportHandler {
    public IExceptionReportHandler reporter = null;

    @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
    public void reportAEWEvent(String text, String text2) {
        this.reporter.reportAEWEvent(text, text2);
    }

    @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
    public void reportDownloadDowngradeData(String text, String text2, String text3, boolean flag, int index, String text4) {
        this.reporter.reportDownloadDowngradeData(text, text2, text3, flag, index, text4);
    }

    @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
    public void reportDuplicatePicException(String text) {
        this.reporter.reportDuplicatePicException(text);
    }

    @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
    public void reportHttp2PingTimeoutException(String text, String text2) {
        this.reporter.reportHttp2PingTimeoutException(text, text2);
    }

    @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
    public void reportHttpBusinessException(HttpSetting httpSetting, HttpResponse httpResponse) {
        this.reporter.reportHttpBusinessException(httpSetting, httpResponse);
    }

    @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
    public void reportHttpException(String text, HttpSetting httpSetting, HttpError httpError, String text2) {
        this.reporter.reportHttpException(text, httpSetting, httpError, text2);
    }

    @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
    public void reportHttpsErrorToServer(String text, HttpSetting httpSetting, Throwable error2) {
        this.reporter.reportHttpsErrorToServer(text, httpSetting, error2);
    }

    @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
    public void reportNetException(HashMap<String, String> map) {
        IExceptionReportHandler iExceptionReportHandler = this.reporter;
        if (iExceptionReportHandler != null) {
            iExceptionReportHandler.reportNetException(map);
        }
    }

    @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
    public void reportSSEException(HashMap<String, String> map) {
        IExceptionReportHandler iExceptionReportHandler = this.reporter;
        if (iExceptionReportHandler != null) {
            iExceptionReportHandler.reportSSEException(map);
        }
    }

    @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
    public void sendMtaCommonData(Context context, String text, String text2, String text3, Object obj, String text4, String text5, String text6, String text7) {
        this.reporter.sendMtaCommonData(context, text, text2, text3, obj, text4, text5, text6, text7);
    }

    @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
    public void sendPropertyData(Context context, String text, String text2, String text3, String text4) {
        this.reporter.sendPropertyData(context, text, text2, text3, text4);
    }

    public void setReporter(IExceptionReportHandler iExceptionReportHandler) {
        this.reporter = iExceptionReportHandler;
    }
}
