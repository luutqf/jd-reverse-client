package com.jd.security.jdguard.body;

import java.net.URI;

/**
 * JDG 签名请求的「请求体提供者」接口（原 {@code qs.m}）。
 *
 * <p>实现类在 {@code hs.a} 中为匿名类 {@code C1102a}（见
 * {@code readable/hs/JdGuardSignPipeline.java} 的 BodySha256Hasher），
 * 负责向 {@code hs.e}（JdgsRequestBuilder）提供：
 *
 * <ul>
 *   <li>{@link #a()}：HTTP 方法（如 "Post"）；</li>
 *   <li>{@link #b()}：请求 URI；</li>
 *   <li>{@link #c()}：**请求体的 SHA-256 十六进制串字节**（canonical 的关键组成）；</li>
 *   <li>{@link #getContentType()}：内容类型（GET 时为 null）；</li>
 *   <li>{@link #getPath()}：路径（用于 canonical）。</li>
 * </ul>
 */
public interface JdgBodyProvider {
    /** HTTP 方法（原方法 a）。 */
    String a();

    /** 请求 URI（原方法 b）。 */
    URI b();

    /** 请求体 SHA-256 十六进制串的字节形式（原方法 c）。 */
    byte[] c();

    /** Content-Type（GET 时为 null）。 */
    String getContentType();

    /** 请求路径（原方法 getPath）。 */
    String getPath();
}
