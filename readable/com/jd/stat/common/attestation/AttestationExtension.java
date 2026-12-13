package com.jd.stat.common.attestation;

import android.util.Base64;
import java.net.URLEncoder;
import java.security.cert.X509Certificate;

/**
 * 密钥认证扩展（原混淆类 {@code com.jd.stat.common.attestation.a}，102 行）。
 *
 * <p>Android Key Attestation 证书扩展解析结果：
 * <ul>
 *   <li>{@link #status}：解析状态（0 成功，非 0 错误）；</li>
 *   <li>{@link #oidName}：扩展 OID（如 "1.3.6.1.4.1.11129.2.1.25"）；</li>
 *   <li>{@link #oid}：扩展类型码；</li>
 *   <li>{@link #value}：扩展值（Base64/URL 编码或错误描述）。</li>
 * </ul>
 *
 * <p>构造两种：
 * <ul>
 *   <li>encode(int oid, String value)：错误/已知值；</li>
 *   <li>encode(int oid, byte[] extensionValue)：从证书扩展字节解析。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24410…field24413、方法 a/b/c/d 已语义化。
 */
public class AttestationExtension {

    /** 解析状态（原 field24410）：0 成功。 */
    private int status = 0;

    /** OID 名称（原 field24411）。 */
    private String oidName;

    /** OID 码（原 field24412）。 */
    private int oid;

    /** 扩展值（原 field24413）。 */
    private String value;

    public AttestationExtension(int oid, String value) {
        this.oid = oid;
        this.oidName = value;
    }

    public int encode() {
        return this.status;
    }

    public String getB() {
        return this.oidName;
    }

    public String getC() {
        return this.value;
    }

    public int getD() {
        return this.oid;
    }

    /** 从证书扩展解析（原构造 encode(int,byte[])）。 */
    public AttestationExtension(int oid, byte[] extensionValue) {
        this.oid = oid;
        if (extensionValue == null || extensionValue.length == 0) {
            this.value = "Did not find extension with OID : " + oidName(oid);
            return;
        }
        this.value = encode(extensionValue);
    }

    /** OID 名称映射（原内联）。 */
    private static String oidName(int oid) {
        if (oid == 0) {
            return "1.3.6.1.4.1.11129.2.1.25";
        }
        return "unknown";
    }

    /** 扩展值编码（原私有方法 encode(byte[])）：Base64 + URLEncode。 */
    private static String encode(byte[] data) {
        try {
            return URLEncoder.encode(Base64.encodeToString(data, 11), "UTF-8");
        } catch (Exception unused) {
            return "";
        }
    }

    /** 从证书取扩展（原辅助）。 */
    static AttestationExtension encode(X509Certificate certificate, int oid) {
        return new AttestationExtension(oid,
                certificate.getExtensionValue(oidName(oid)));
    }
}
