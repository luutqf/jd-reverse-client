package com.jd.stat.network;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.jd.aips.verify.tracker.VerifyTracker;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Socket;
import java.net.URL;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONObject;

/**
 * TLS 证书监控工具（原混淆类 {@code com.jd.stat.network.j}，TlsCertificateUtil）。
 *
 * <p>用途：检测 **HTTPS 中间人劫持/证书替换**：
 * <ol>
 *   <li>包装 SSLSocketFactory → 自定义 TrustManager 注入；</li>
 *   <li>握手时截获服务端证书链前 2 张，记录 subjectDN/issuerDN；</li>
 *   <li>与上次记录比较（`LastAlterCert_<host>` 缓存），变化时上报；</li>
 *   <li>定期（配置 `f.Q().e0()` 分钟）向 alterReport 发探测请求（{@link #getSSL()}）。</li>
 * </ol>
 *
 * <p>可读化说明：原字段 field24724、内部类 a/b/c、方法 a/b 已语义化。
 */
public class TlsCertificateUtil {

    /** 上次 TLS 探测请求时间（原 field24724）。 */
    private static long lastTlsRequestTime;

    /** alterReport 请求（原内部类 a）。 */
    static class AlterReportRequest extends HttpRequest {
        AlterReportRequest(String url) {
            super(url);
        }

        @Override
        protected HttpURLConnection getSSL(URL url) throws IOException {
            HttpURLConnection connection = super.a(url);
            lastTlsRequestTime = System.currentTimeMillis();
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TlsCertificateUtil",
                    "sendTlsRequest inject");
            TlsCertificateUtil.a(connection, "alterReport");
            return connection;
        }
    }

    /** Android 24+ 扩展 TrustManager 包装（原内部类 b）。 */
    @RequiresApi(api = 24)
    private static class ExtendedTrustManagerWrapper extends X509ExtendedTrustManager {
        private final X509ExtendedTrustManager delegate;
        private final String host;

        ExtendedTrustManagerWrapper(X509ExtendedTrustManager delegate, String host) {
            this.delegate = delegate;
            this.host = host;
        }

        @Override
        public void checkClientTrusted(X509Certificate[] chain, String authType)
                throws CertificateException {
            if (this.delegate != null) {
                this.delegate.checkClientTrusted(chain, authType);
            }
        }

        @Override
        public void checkServerTrusted(X509Certificate[] chain, String authType)
                throws CertificateException {
            TlsCertificateUtil.captureCertChain(chain, this.host);
            if (this.delegate != null) {
                this.delegate.checkServerTrusted(chain, authType);
            }
        }

        @Override
        public X509Certificate[] getAcceptedIssuers() {
            return this.delegate != null
                    ? this.delegate.getAcceptedIssuers() : new X509Certificate[0];
        }

        @Override
        public void checkClientTrusted(X509Certificate[] chain, String authType,
                                        Socket socket) throws CertificateException {
            if (this.delegate != null) {
                this.delegate.checkClientTrusted(chain, authType, socket);
            }
        }

        @Override
        public void checkServerTrusted(X509Certificate[] chain, String authType,
                                        Socket socket) throws CertificateException {
            TlsCertificateUtil.captureCertChain(chain, this.host);
            if (this.delegate != null) {
                this.delegate.checkServerTrusted(chain, authType, socket);
            }
        }

        @Override
        public void checkClientTrusted(X509Certificate[] chain, String authType,
                                        SSLEngine engine) throws CertificateException {
            if (this.delegate != null) {
                this.delegate.checkClientTrusted(chain, authType, engine);
            }
        }

        @Override
        public void checkServerTrusted(X509Certificate[] chain, String authType,
                                        SSLEngine engine) throws CertificateException {
            TlsCertificateUtil.captureCertChain(chain, this.host);
            if (this.delegate != null) {
                this.delegate.checkServerTrusted(chain, authType, engine);
            }
        }
    }

    /** 旧版 TrustManager 包装（原内部类 c）。 */
    private static class LegacyTrustManagerWrapper implements X509TrustManager {
        private final X509TrustManager delegate;
        private final String host;

        LegacyTrustManagerWrapper(X509TrustManager delegate, String host) {
            this.delegate = delegate;
            this.host = host;
        }

        @Override
        public void checkClientTrusted(X509Certificate[] chain, String authType)
                throws CertificateException {
            if (this.delegate != null) {
                this.delegate.checkClientTrusted(chain, authType);
            }
        }

        @Override
        public void checkServerTrusted(X509Certificate[] chain, String authType)
                throws CertificateException {
            TlsCertificateUtil.captureCertChain(chain, this.host);
            if (this.delegate != null) {
                this.delegate.checkServerTrusted(chain, authType);
            }
        }

        @Override
        public X509Certificate[] getAcceptedIssuers() {
            return this.delegate != null
                    ? this.delegate.getAcceptedIssuers() : new X509Certificate[0];
        }
    }

    /** 读取最近变更的证书链（原方法 read(String)）。 */
    public static String read(String host) {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().n0()) {
            return "";
        }
        checkTlsInterval();
        String cached = com.jd.stat.common.utils.JdStatPrefs.a("LastAlterCert_" + host, "");
        if (TextUtils.isEmpty(cached)) {
            return "";
        }
        long lastTs = com.jd.stat.common.utils.JdStatPrefs.a("LastAlterCert_" + host + "_ts", 0L);
        try {
            JSONObject json = new JSONObject(cached);
            long timestamp = Long.parseLong(json.getString(VerifyTracker.KEY_TIMESTAMP));
            if (timestamp == lastTs) {
                return "";
            }
            com.jd.stat.common.utils.JdStatPrefs.b("LastAlterCert_" + host + "_ts", timestamp);
            return json.optString("cert", "");
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TlsCertificateUtil", error2);
            return "";
        }
    }

    /** 构建自定义 SSLContext（原方法 getSSL(String)）。 */
    private static Pair<SSLContext, X509TrustManager> getSSL(String host) {
        try {
            TrustManagerFactory factory = TrustManagerFactory.getInstance(
                    TrustManagerFactory.getDefaultAlgorithm());
            factory.init((KeyStore) null);
            X509TrustManager trustManager = wrapTrustManager(host, factory);
            SSLContext context = SSLContext.getInstance("TLS");
            context.init(null, new TrustManager[]{trustManager}, new SecureRandom());
            return new Pair<>(context, trustManager);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TlsCertificateUtil", error2);
            return null;
        }
    }

    /** 截获证书链并缓存（原方法 read(X509Certificate[],String)）。 */
    private static void captureCertChain(X509Certificate[] chain, String host) {
        try {
            StringBuilder sb = new StringBuilder();
            int count = 0;
            for (X509Certificate cert : chain) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TlsCertificateUtil",
                        " TlsCertificateUtil subjectDN : " + cert.getSubjectDN());
                sb.append(cert.getSubjectDN());
                sb.append("$$");
                sb.append(cert.getIssuerDN());
                count++;
                if (count >= 2) {
                    break;
                }
                sb.append("##");
            }
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TlsCertificateUtil",
                    "TlsCertificateUtil subjectDN result : " + sb);
            saveCertChain(sb.toString(), host);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TlsCertificateUtil",
                    "TlsCertificateUtil checkServerTrustedInjectMethod exception : " + error2);
        }
    }

    /** 包装 TrustManager（原方法 getSSL(String,TrustManagerFactory)）。 */
    @NonNull
    private static X509TrustManager wrapTrustManager(String host, TrustManagerFactory factory) {
        X509TrustManager trustManager = (X509TrustManager) factory.getTrustManagers()[0];
        if (Build.VERSION.SDK_INT < 24 || !com.jd.stat.network.k.a(trustManager)) {
            return new LegacyTrustManagerWrapper(trustManager, host);
        }
        return new ExtendedTrustManagerWrapper(
                com.jd.stat.network.l.a(trustManager), host);
    }

    /** 定期 TLS 探测（原方法 getSSL()）。 */
    private static void checkTlsInterval() {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().n0()) {
            long interval = ((long) (com.jd.stat.security.JdStatConfigFacade.getInstance().e0() * 60)) * 1000;
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TlsCertificateUtil",
                    "sendTlsRequest lastTlsRequestTime=" + lastTlsRequestTime
                            + " tlsInterval=" + interval + "ms");
            if (System.currentTimeMillis() - lastTlsRequestTime >= interval
                    && !com.jd.stat.security.JdStatGlobalContext.a("nbss")) {
                new AlterReportRequest(
                        com.jd.stat.security.jma.send.JdStatEndpoints.b()).o();
            }
        }
    }

    /** 保存证书链（原方法 getSSL(String,String)）。 */
    private static void saveCertChain(String chain, String host) {
        try {
            JSONObject json = new JSONObject();
            json.put(VerifyTracker.KEY_TIMESTAMP, System.currentTimeMillis());
            json.put("cert", chain);
            com.jd.stat.common.utils.JdStatPrefs.c("LastAlterCert_" + host, json.toString());
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TlsCertificateUtil", error2);
        }
    }

    /** 给连接注入自定义 SSL（原方法 getSSL(HttpURLConnection,String)）。 */
    public static void getSSL(HttpURLConnection connection, String host) {
        Object context;
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().n0() && (connection instanceof HttpsURLConnection)) {
            HttpsURLConnection https = (HttpsURLConnection) connection;
            Pair<SSLContext, X509TrustManager> pair = getSSL(host);
            if (pair == null || (context = pair.first) == null) {
                return;
            }
            https.setSSLSocketFactory(((SSLContext) context).getSocketFactory());
        }
    }
}
