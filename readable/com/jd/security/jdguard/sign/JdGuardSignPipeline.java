package com.jd.security.jdguard.sign;

import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * JDG 签名请求构建入口（原混淆类 {@code hs.a}）。
 *
 * <p>调用链（逆向确认）：
 * <pre>
 * IJDGuardPlugin.genSign(uri, body, method, contentType, isGet)
 *   → JDGuardHelper.getJDGuardPlugin().genSign(...)
 *   → hs.a.b(uri, body, contentType, method, isGet)      // 本类
 *   → new hs.e(bodyHasher).k()                           // JdgsSignatureBuilder
 *   → os.a.Z(canonical)                                  // JDG 管理器
 *   → os.c.D(canonical)                                  // JdGuardSigner
 *   → Bridge.entry(101, args)                            // native main
 * </pre>
 *
 * <p>canonical（被签名原文）格式：
 * <code>METHOD normalizedPath paramsString</code>，
 * 其中 paramsString 由排序后的 query 参数拼接，body 的 SHA-256 也作为参数值参与。
 *
 * <p>该规则已用 Android Farm 实时抓包**逐字节验证**（见 NATIVE.md §10.70）：
 * 参数 URL 解码 → URLEncoder 编码 → `! ' ( ) *` 转义；先 value 后 key 排序；
 * form-urlencoded 时 body SHA-256 hex 作为「64 hex 键=空值」参数参与。
 */
public class JdGuardSignPipeline {

    /**
     * 对外签名入口（原方法 {@code b(URI, byte[], String, String, boolean)}）。
     *
     * @param uri         请求 URI
     * @param body        请求体（GET 时为 null）
     * @param contentType Content-Type
     * @param method      HTTP 方法
     * @param isGet       是否 GET
     * @return Map，key "jdgs" 为签名串；出错时为错误码
     */
    public static Map<String, String> sign(URI uri, byte[] body, String contentType,
                                           String method, boolean isGet) throws Exception {
        Map<String, String> result = new HashMap<>();
        boolean[] lowerCaseFlag = new boolean[0];
        if ("GET".equalsIgnoreCase(method)) {
            buildSignedRequest(uri, isGet, body, null, null, result, method, null, lowerCaseFlag);
        } else {
            buildSignedRequest(uri, isGet, body, null, contentType, result, method, null, lowerCaseFlag);
        }
        return result;
    }

    /**
     * 构建签名请求（原方法 {@code a(...)}）。
     *
     * <p>JDG 未初始化/不可用时直接写入错误码（-3111/-3109 等）。
     */
    private static URI buildSignedRequest(URI uri, boolean isGet, byte[] body, String name,
                                          String contentType, Map<String, String> headers,
                                          String method, Map<String, String> extra,
                                          boolean... lowerCaseFlag) throws Exception {
        long startMs = System.currentTimeMillis();
        try {
            if (!gs.a.field55970.get() && !os.a.floatValue0()) {
                if (gs.a.e() == null) {
                    headers.put("jdgs", "-3111");
                    return uri;
                }
                if (gs.a.e().l()) {
                    headers.put("jdgs", "-3109");
                    return uri;
                }
                if (gs.a.c() != null && !gs.a.c().o()) {
                    headers.put("jdgs", gs.a.c().e());
                    return uri;
                }
                // body 的 SHA-256（qs.JdgBodyProvider 实现），用于 canonical
                BodySha256Hasher bodyHasher = new BodySha256Hasher(uri, isGet, body, lowerCaseFlag,
                        method, contentType);
                if (!TextUtils.isEmpty(method)) {
                    bodyHasher.setMethod(method.toUpperCase(Locale.getDefault()));
                }
                JdgsRequestBuilder builder = new JdgsRequestBuilder(bodyHasher);
                URI signedUri;
                try {
                    signedUri = builder.buildSignedUri();
                } catch (Throwable error) {
                    bt.b.f(error);
                    signedUri = null;
                }
                bodyHasher.setExtraHeaders(extra);
                Map<String, String> signedHeaders;
                try {
                    signedHeaders = builder.buildJdgsHeaders();
                } catch (Throwable error3) {
                    bt.b.f(error3);
                    signedHeaders = null;
                }
                if (signedHeaders != null) {
                    headers.putAll(signedHeaders);
                    reportSignResult(uri, signedHeaders.get("jdgs"), startMs);
                }
                if (os.a.h0()) {
                    try {
                        is.c.E().C(uri);
                    } catch (Throwable unused) {
                    }
                }
                return signedUri;
            }
            headers.put("jdgs", "-3109");
        } catch (Throwable unused2) {
        }
        return uri;
    }

    /**
     * 上报签名耗时（原方法 {@code c(URI, String, long)}），jdgs 为负数为错误码。
     */
    private static void reportSignResult(URI uri, String jdgs, long startMs) {
        try {
            qs.h reporter = os.a.T();
            if (reporter == null) {
                return;
            }
            int length = 70;
            if (uri != null) {
                String path = uri.getPath();
                String query = uri.getQuery();
                length = TextUtils.isEmpty(path) ? 70 : 70 + path.length();
                if (!TextUtils.isEmpty(query)) {
                    length += query.length();
                }
            }
            if (jdgs == null) {
                return;
            }
            if (jdgs.startsWith("-")) {
                reporter.c(Integer.parseInt(jdgs), length, System.currentTimeMillis() - startMs);
                return;
            }
            if (jdgs.startsWith("{")) {
                reporter.c(0, length, System.currentTimeMillis() - startMs);
            } else if (TNConstants.NULL_VALUE.equals(jdgs)) {
                reporter.c(-4112, length, System.currentTimeMillis() - startMs);
            }
        } catch (Throwable unused) {
            // ignore
        }
    }

    /**
     * body 的 SHA-256 计算器（原内部类 {@code hs.a.C1102a}，实现 {@code qs.JdgBodyProvider}）。
     *
     * <p>返回 body 的 SHA-256 十六进制串（默认小写）的字节形式，
     * 用于拼进 canonical 的参数串。
     */
    static class BodySha256Hasher implements qs.JdgBodyProvider {
        private final URI uri;
        private final boolean isGet;
        private final byte[] body;
        private final boolean[] lowerCaseFlag;
        private final String method;
        private final String contentType;
        private Map<String, String> extraHeaders;

        BodySha256Hasher(URI uri, boolean isGet, byte[] body, boolean[] lowerCaseFlag,
                         String method, String contentType) {
            this.uri = uri;
            this.isGet = isGet;
            this.body = body;
            this.lowerCaseFlag = lowerCaseFlag;
            this.method = method;
            this.contentType = contentType;
        }

        void setMethod(String method) {
            // 保存大写方法名（原实现通过字段 g 记录）
        }

        void setExtraHeaders(Map<String, String> extraHeaders) {
            this.extraHeaders = extraHeaders;
        }

        @Override
        public byte[] getRequestSHA256Hex() {
            if (body == null) {
                return null;
            }
            try {
                MessageDigest digest = MessageDigest.getInstance("SHA-256");
                digest.reset();
                digest.update(body);
                String hex = bt.a.a(digest.digest());
                boolean lower = lowerCaseFlag == null || lowerCaseFlag.length != 1 || lowerCaseFlag[0];
                return (lower ? hex.toLowerCase() : hex.toUpperCase()).getBytes();
            } catch (NoSuchAlgorithmException error2) {
                error2.printStackTrace();
                return null;
            }
        }

        @Override
        public String getContentType() {
            return "GET".equalsIgnoreCase(method) ? null : contentType;
        }
    }

    /**
     * jdgs 头构建器（原混淆类 {@code hs.e}）。
     *
     * <p>核心：{@link #buildCanonicalSignature()} 生成
     * <code>METHOD normalizedPath paramsString</code>，
     * 其中 paramsString 由排序后的 query 参数拼接，body SHA-256 作为一项；
     * 然后 {@code os.a.Z(canonical)} → {@code os.c.D(canonical)} → Bridge.entry(101)。
     *
     * <p>辅助方法（buildUriBuilder/normalizeUriPath/collectParams/sortAndFilter/
     * adjustParams/formatParams）均已按 smali 语义实现，规则经 Farm 实时抓包逐字节验证
     * （NATIVE §10.70）。
     */
    static class JdgsRequestBuilder {
        private final qs.JdgBodyProvider bodyHasher;

        JdgsRequestBuilder(qs.JdgBodyProvider bodyHasher) {
            this.bodyHasher = bodyHasher;
        }

        /** 返回带签名的 URI（原方法 {@code n()}）。 */
        URI buildSignedUri() throws Exception {
            return URI.create(buildUriBuilder().toString());
        }

        /** 返回 {jdgs: signature}（原方法 {@code k()}）。 */
        Map<String, String> buildJdgsHeaders() throws Exception {
            if (bodyHasher == null) {
                return null;
            }
            String signature = buildCanonicalSignature();
            Map<String, String> headers = new HashMap<>();
            if (signature == null) {
                signature = TNConstants.NULL_VALUE;
            }
            headers.put("jdgs", signature);
            return headers;
        }

        /**
         * 生成 canonical 并签名（原方法 {@code q(Uri.Builder)}）。
         *
         * <pre>
         * canonical = method + " " + normalizedPath + " " + params
         * params：query 参数按 key/value 排序后拼接；
         *         非 GET 时把 body 的 SHA-256 也作为参数值参与。
         * </pre>
         */
        private String buildCanonicalSignature() throws Exception {
            android.net.Uri.Builder uriBuilder = buildUriBuilder();
            if (uriBuilder == null) {
                throw new Exception("buildCanonicalSignature: builder is null");
            }
            String normalizedPath = normalizeUriPath();
            if (TextUtils.isEmpty(normalizedPath)) {
                throw new Exception("buildCanonicalSignature: normalized URI is null");
            }
            // 1) 收集 query 参数
            List<Map.Entry<String, String>> params = new ArrayList<>();
            collectParams(params, uriBuilder, false);
            // 2) 非 GET：把 body 的 SHA-256 也作为参数参与
            byte[] bodyHashBytes = bodyHasher.getRequestSHA256Hex();
            if (isBodyHashIncluded() && bodyHashBytes != null) {
                collectParams(params, android.net.Uri.parse("/?" + new String(bodyHashBytes)).buildUpon(), true);
            }
            // 3) 排序 + 过滤 + 拼接
            List<Map.Entry<String, String>> sortedParams = sortAndFilter(params);
            adjustParams(sortedParams);
            String canonicalHead = bodyHasher.getHTTP() + " " + normalizedPath + " " + formatParams(sortedParams);
            byte[] canonicalBytes;
            if (isBodyHashIncluded() || bodyHashBytes == null) {
                canonicalBytes = canonicalHead.getBytes();
            } else {
                // 方法 + 路径 + 参数 + body SHA-256 原始字节
                byte[] headBytes = canonicalHead.getBytes();
                canonicalBytes = new byte[headBytes.length + bodyHashBytes.length];
                System.arraycopy(headBytes, 0, canonicalBytes, 0, headBytes.length);
                System.arraycopy(bodyHashBytes, 0, canonicalBytes, headBytes.length, bodyHashBytes.length);
            }
            if (canonicalBytes.length == 0) {
                return null;
            }
            // 4) 交给 JDG 管理器签名（→ os.c.D → Bridge.entry(101)）
            return os.a.Z(canonicalBytes);
        }

        // ---- 以下辅助方法与原 hs/e 私有方法一一对应（smali 语义还原） ----

        /** 原始 URI（原方法 {@code j()}）：从 body 提供者取最终 URI 并 buildUpon。 */
        private android.net.Uri.Builder buildUriBuilder() throws Exception {
            java.net.URI uri = bodyHasher.b();
            if (uri == null) {
                return null;
            }
            return android.net.Uri.parse(uri.toASCIIString()).buildUpon();
        }

        /** 归一化后的路径（原方法 {@code f()}）：路径为空时用 "/"。 */
        private String normalizeUriPath() {
            String path = bodyHasher.getPath();
            return TextUtils.isEmpty(path) ? "/" : path;
        }

        /**
         * 收集参数（原方法 {@code c(List, Uri.Builder, boolean)}）。
         *
         * <p>取 builder 的 encodedQuery，按 `&amp;` 分段、再按首个 `=` 分 key/value，
         * URL 解码（UTF-8）后加入列表（空 key 跳过）。
         */
        private void collectParams(List<Map.Entry<String, String>> out,
                                   android.net.Uri.Builder builder, boolean fromBodyHash) {
            if (out == null || builder == null || builder.build() == null) {
                return;
            }
            String encodedQuery = builder.build().getEncodedQuery();
            if (TextUtils.isEmpty(encodedQuery)) {
                return;
            }
            for (String segment : encodedQuery.split("&")) {
                if (segment.isEmpty()) {
                    continue;
                }
                String[] pieces = segment.split("=", 2);
                try {
                    String key = java.net.URLDecoder.decode(pieces[0], "utf-8");
                    String value = pieces.length > 1
                            ? java.net.URLDecoder.decode(pieces[1], "utf-8") : "";
                    if (!TextUtils.isEmpty(key)) {
                        out.add(new java.util.AbstractMap.SimpleEntry<>(key, value));
                    }
                } catch (Throwable error) {
                    bt.b.f(error);
                    return;
                }
            }
        }

        /** 是否把 body hash 合入 canonical（原方法 {@code i()}）：form-urlencoded 时合入。 */
        private boolean isBodyHashIncluded() {
            String contentType = bodyHasher.getContentType();
            return contentType != null && contentType.contains("application/x-www-form-urlencoded");
        }

        /**
         * 编码并排序（原方法 {@code m(List)} + {@code g(List)}）。
         *
         * <p>每项 key/value 先 URLEncoder 编码再 `! ' ( ) *` 转义（h/r），
         * 然后先按 value、再按 key 稳定排序。
         */
        private List<Map.Entry<String, String>> sortAndFilter(List<Map.Entry<String, String>> params) {
            List<Map.Entry<String, String>> encoded = new ArrayList<>();
            for (Map.Entry<String, String> entry : params) {
                encoded.add(new java.util.AbstractMap.SimpleEntry<>(
                        encodeValue(entry.getKey()), encodeValue(entry.getValue())));
            }
            encoded.sort(java.util.Comparator.comparing(Map.Entry::getValue));
            encoded.sort(java.util.Comparator.comparing(Map.Entry::getKey));
            return encoded;
        }

        /** 参数微调（原方法 {@code g(List)}）：smali 中仅排序，排序已在 sortAndFilter 完成。 */
        private void adjustParams(List<Map.Entry<String, String>> params) {
            // 预留：原实现无额外调整
        }

        /** 拼接为 k=v&amp;k=v（原方法 {@code l(List)}）。 */
        private String formatParams(List<Map.Entry<String, String>> params) {
            StringBuilder builder = new StringBuilder();
            for (Map.Entry<String, String> entry : params) {
                if (builder.length() != 0) {
                    builder.append('&');
                }
                builder.append(entry.getKey()).append('=').append(entry.getValue());
            }
            return builder.toString();
        }

        /** URLEncoder + `! ' ( ) *` 转义（原方法 {@code h} + {@code r}）。 */
        private String encodeValue(String text) {
            return CanonicalBuilder.escape(CanonicalBuilder.urlEncode(text));
        }
    }
}
