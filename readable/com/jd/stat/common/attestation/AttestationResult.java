package com.jd.stat.common.attestation;

import java.security.cert.X509Certificate;
import java.util.List;

/**
 * 密钥认证结果（原混淆类 {@code com.jd.stat.common.attestation.b}，148 行）。
 *
 * <p>Key Attestation 校验结果聚合：
 * <ul>
 *   <li>证书链（{@code List<AttestationVerifier>}，原 List&lt;c&gt;）；</li>
 *   <li>认证版本 / 安全级别（TEE=1 / StrongBox=2 / 软件=4）；</li>
 *   <li>verified boot 状态 / deviceLocked / 补丁级别 / 扩展（rootOfTrust）；</li>
 *   <li>{@link #build}（原方法 a(List,String,String,String,boolean)）：由校验器列表组装结果；</li>
 *   <li>{@link #failure}（原方法 a(int)）：失败结果构造。</li>
 * </ul>
 *
 * <p>由 {@link AttestationVerifier}（c）构造、{@link AttestationKeyGenerator}（e）消费。
 *
 * <p>可读化说明：原字段 field24414…field24424、方法 a–j 已语义化。
 */
public class AttestationResult {

    /** 证书链（原 field24414）。 */
    private List<AttestationVerifier> certificateChain;

    /** 认证版本（原 field24415）。 */
    private int attestationVersion;

    /** 安全级别（原 field24416，默认 4=软件）。 */
    private int securityLevel = 4;

    /** 错误信息（原 field24417）。 */
    private String errorMessage;

    /** 认证状态（原 field24418）。 */
    private int attestationStatus;

    /** verified boot 状态（原 field24419）。 */
    private String verifiedBootState;

    /** 设备锁状态（原 field24420）。 */
    private String deviceLocked;

    /** os 版本（原 field24421）。 */
    private int osVersion;

    /** os 补丁级别（原 field24422，默认 -1）。 */
    private int osPatchLevel = -1;

    /** vendor 补丁级别（原 field24423）。 */
    private int vendorPatchLevel;

    /** 根信任扩展（原 field24424）。 */
    public AttestationExtension rootOfTrust;

    private AttestationResult(int vendorPatchLevel) {
        this.vendorPatchLevel = vendorPatchLevel;
    }

    private AttestationResult(List<AttestationVerifier> chain) {
        this.certificateChain = chain;
        this.vendorPatchLevel = -2;
    }

    /** 失败结果（原方法 a(int)）：仅记录 vendorPatchLevel 作为错误码。 */
    public static AttestationResult failure(int code) {
        return new AttestationResult(code);
    }

    /**
     * 组装校验结果（原方法 a(List,String,String,String,boolean)）：
     * <pre>
     * ① 证书链 + attestationStatus=链长度
     * ② verifiedBootState = subjectDN 串；deviceLocked = serial 串
     * ③ osVersion = selfSigned ? 1 : 0；osPatchLevel = 2；vendorPatchLevel = rootKey 串
     * ④ attestationVersion = 链首.d()
     * ⑤ securityLevel = 首个 f()&lt;4 的值（TEE/StrongBox 优先）
     * ⑥ 链尾扩展可解析 → rootOfTrust
     * </pre>
     */
    public static AttestationResult build(List<AttestationVerifier> chain, String rootKey,
                                          String subjects, String serials,
                                          boolean selfSigned) {
        AttestationResult result = new AttestationResult(chain);
        result.attestationStatus = chain.size();
        result.verifiedBootState = subjects;
        result.deviceLocked = serials;
        result.osVersion = selfSigned ? 1 : 0;
        result.osPatchLevel = 2;
        result.vendorPatchLevel = 0;
        result.errorMessage = "";
        if (!chain.isEmpty()) {
            result.attestationVersion = chain.get(0).keyType();
        }
        for (AttestationVerifier verifier : chain) {
            if (verifier.verifyStatus() < 4) {
                result.securityLevel = verifier.verifyStatus();
                break;
            }
        }
        AttestationExtension extension = chain.get(chain.size() - 1).extension();
        if (extension != null && extension.d() != -1) {
            result.rootOfTrust = extension;
        }
        return result;
    }

    /** 证书链（原方法 b）。 */
    public List<AttestationVerifier> certificateChain() {
        return this.certificateChain;
    }

    /** 安全级别（原方法 a）。 */
    public int securityLevel() {
        return this.securityLevel;
    }

    /** 设备锁状态（原方法 c）。 */
    public String deviceLocked() {
        return this.deviceLocked;
    }

    /** 认证状态（原方法 d）。 */
    public int attestationStatus() {
        return this.attestationStatus;
    }

    /** verified boot 状态（原方法 e）。 */
    public String verifiedBootState() {
        return this.verifiedBootState;
    }

    /** os 补丁级别（原方法 f）。 */
    public int osPatchLevel() {
        return this.osPatchLevel;
    }

    /** vendor 补丁级别（原方法 g）。 */
    public int vendorPatchLevel() {
        return this.vendorPatchLevel;
    }

    /** os 版本（原方法 h）。 */
    public int osVersion() {
        return this.osVersion;
    }

    /** 认证版本（原方法 i）。 */
    public int attestationVersion() {
        return this.attestationVersion;
    }

    /** 错误信息（原方法 j）。 */
    public String errorMessage() {
        return this.errorMessage;
    }

    /** 设置认证状态（原方法 b(int)）。 */
    public void setAttestationStatus(int status) {
        this.attestationStatus = status;
    }

    /** 设置 os 补丁级别（原方法 c(int)）。 */
    public void setOsPatchLevel(int level) {
        this.osPatchLevel = level;
    }

    /** 设置 os 版本（原方法 d(int)）。 */
    public void setOsVersion(int version) {
        this.osVersion = version;
    }

    /** 设置 verified boot 状态（原方法 b(String)）。 */
    public void setVerifiedBootState(String state) {
        this.verifiedBootState = state;
    }
}
