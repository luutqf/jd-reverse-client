package com.jd.security.jdguard.sign;

import java.net.URI;
import java.util.Map;

/**
 * 签名请求基类（原混淆类 {@code hs.b}，51 行，implements {@link qs.JdgBodyProvider}）。
 *
 * <p>JDG 签名链（hs.a/hs.e）的请求描述基类：
 * <ul>
 *   <li>{@link #getHTTP()}：HTTP 方法（子类 isPOST() 为 true 时 POST，否则 GET，可 g() 覆盖）；</li>
 *   <li>{@link #getURI()} / {@link #getURI2()}：请求 URI；</li>
 *   <li>{@link #getPath()}：URI 的 rawPath；</li>
 *   <li>{@link #getRequestSHA256Hex()}：请求体 SHA-256（qs.JdgBodyProvider 契约，子类实现）；</li>
 *   <li>{@link #f(Map)}：签名计算所需字段（子类内部使用）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field57064/field57065、方法 a~g 已语义化。
 */
public abstract class SignRequestBase implements qs.JdgBodyProvider {

    /** HTTP 方法缓存（原 field57064）。 */
    private String method = null;

    /** 签名字段（原 field57065）。 */
    private Map<String, String> fields = null;

    /** HTTP 方法（原方法 a）。 */
    @Override
    public String getHTTP() {
        String cached = this.method;
        if (cached != null && cached.length() > 0) {
            return cached;
        }
        this.method = isPOST() ? "POST" : "GET";
        return this.method;
    }

    /** 请求 URI（原方法 b）。 */
    @Override
    public URI getURI() {
        return getURI2();
    }

    /** URI 实现（子类）（原方法 d）。 */
    protected abstract URI getURI2();

    /** 是否 POST（子类）（原方法 e）。 */
    protected abstract boolean isPOST();

    /** 设置签名字段（原方法 f）。 */
    void floatValue(Map<String, String> value) {
        this.fields = value;
    }

    /** 覆盖 HTTP 方法（原方法 g）。 */
    void g(String value) {
        this.method = value;
    }

    /** URI rawPath（原方法 getPath）。 */
    @Override
    public String getPath() {
        URI uri = getURI2();
        return uri == null ? null : uri.getRawPath();
    }

    /** Content-Type（qs.JdgBodyProvider 契约，子类实现）。 */
    @Override
    public String getContentType() {
        return "application/json";
    }

    /** 请求体 SHA-256（qs.JdgBodyProvider 契约，子类实现）。 */
    @Override
    public byte[] getRequestSHA256Hex() {
        return null;
    }
}
