package com.jingdong.web.sdk.g;

import com.jingdong.web.sdk.webkit.ClientCertRequest;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/i.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>cancel</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getHost</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getKeyTypes</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getPort</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getPrincipals</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>ignore</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>proceed</code></td><td>2</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class ClientCertRequestDelegate implements ClientCertRequest {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final /* synthetic */ android.webkit.ClientCertRequest clientCertRequestField;

    public ClientCertRequestDelegate(android.webkit.ClientCertRequest clientCertRequest) {
        this.clientCertRequestField = clientCertRequest;
    }

    @Override // com.jingdong.web.sdk.webkit.ClientCertRequest
    public final void cancel() {
        this.clientCertRequestField.cancel();
    }

    @Override // com.jingdong.web.sdk.webkit.ClientCertRequest
    public final String getHost() {
        return this.clientCertRequestField.getHost();
    }

    @Override // com.jingdong.web.sdk.webkit.ClientCertRequest
    public final String[] getKeyTypes() {
        return this.clientCertRequestField.getKeyTypes();
    }

    @Override // com.jingdong.web.sdk.webkit.ClientCertRequest
    public final int getPort() {
        return this.clientCertRequestField.getPort();
    }

    @Override // com.jingdong.web.sdk.webkit.ClientCertRequest
    public final Principal[] getPrincipals() {
        return this.clientCertRequestField.getPrincipals();
    }

    @Override // com.jingdong.web.sdk.webkit.ClientCertRequest
    public final void ignore() {
        this.clientCertRequestField.ignore();
    }

    @Override // com.jingdong.web.sdk.webkit.ClientCertRequest
    public final void proceed(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
        this.clientCertRequestField.proceed(privateKey, x509CertificateArr);
    }
}
