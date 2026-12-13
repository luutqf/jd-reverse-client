package com.jd.stat.common.attestation;

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import com.jd.stat.common.utils.JdStatLogger;
import com.jd.stat.common.utils.CodecUtils;
import com.jd.stat.security.JdStatGlobalContext;
import java.io.ByteArrayInputStream;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Android Key Attestation 证书链校验器（原混淆类 {@code com.jd.stat.common.attestation.c}，
 * 218 行）。
 *
 * <p>JD Stat **密钥认证（Key Attestation）校验核心**：
 * <ul>
 *   <li>4 个已知根公钥（RSA/EC）用于识别证书链来源（Google 根 / OEM 根）；</li>
 *   <li>{@link #verify}（原方法 a）：逐证书 verify 公钥 → 吊销检查 → 有效期 → 解析扩展；</li>
 *   <li>{@link #checkKeyType}（原方法 b）：按公钥编码匹配已知根（2/1/3/4）；</li>
 *   <li>{@link #loadOemKeys}（原方法 e）：从系统资源读取 OEM 认证根证书公钥集合；</li>
 *   <li>返回 {@link AttestationResult}（认证结果：证书链/版本/安全级别/verifiedBoot）。</li>
 * </ul>
 *
 * <h3>校验流程（verify → checkCert）</h3>
 * <pre>
 * ① 证书链 ≤3 → rootPublicKey ""，否则取倒数第 3/2 公钥 SHA-256 小写
 * ② 从链尾开始：verify(cert, parentPublicKey) → REVOKED 检查 → checkValidity()
 * ③ 若证书 = 链首 → checkKeyType() 定根类型
 * ④ 链首且 Extension 可解析（d() != -1）→ 提前结束
 * ⑤ 组装 AttestationResult(b.a)：证书列表 + oemKey + subjectDN/serial 串 + 是否自签
 * </pre>
 *
 * <p>可读化说明：原字段 field24425…field24434、方法 a/b/c/d/e/f 已语义化。
 */
public class AttestationVerifier {

    /** Google 硬件认证根（RSA 4096）。 */
    private static final byte[] ROOT_RSA = Base64.decode(
            "MIICIjANBgkqhkiG9w0BAQEFAAOCAg8AMIICCgKCAgEAr7bHgiuxpwHsK7Qui8xUFmOr75gvMsd/dTEDDJdS"
                    + "Sxtf6An7xyqpRR90PL2abxM1dEqlXnf2tqw1Ne4Xwl5jlRfdnJLmN0pTy/4lj4/7tv0Sk3iiKkypnEUtR6W"
                    + "fMgH0QZfKHM1+di+y9TFRtv6y//0rb+T+W8a9nsNL/ggjnar86461qO0rOs2cXjp3kOG1FEJ5MVmFmBGtn"
                    + "rKpa73XpXyTqRxB/M0n1n/W9nGqC4FSYa04T6N5RIZGBN2z2MT5IKGbFlbC8UrW0DxW7AYImQQcHtGl/m"
                    + "00QLVWutHQoVJYnFPlXTcHYvASLu+RhhsbDmxMgJJ0mcDpvsC4PjvB+TxywElgS70vE0XmLD+OJtvsBsl"
                    + "HZvPBKCOdT0MS+tgSOIfga+z1Z1g7+DVagf7quvmag8jfPioyKvxnK/EgsTUVi2ghzq8wm27ud/mIM7AY"
                    + "2qEORR8Go3TVB4HzWQgpZrt3i5MIlCaY504LzSRiigHCzAPlHws+W0rB5N+er5/2pJKnfBSDiCiFAVtCL"
                    + "OZ7gLiMm0jhO2B6tUXHI/+MRPjy02i59lINMRRev56GKtcd9qO/0kUJWdZTdA2XoS82ixPvZtXQpUpuL1"
                    + "2ab+9EaDK8Z4RHJYYfCT3Q5vNAXaiWQ+8PTWm2QgBR/bkwSWc+NpUFgNPN9PvQi8WEg5UmAGMCAwEAAQ==",
            0);

    /** Google EC 根 1（P-256）。 */
    private static final byte[] ROOT_EC_1 = Base64.decode(
            "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE7l1ex+HA220Dpn7mthvsTWpdamguD/9/SQ59dx9EIm29"
                    + "sa/6FsvHrcV30lacqrewLVQBXT5DKyqO107sSHVBpA==", 0);

    /** Google EC 根 2（RSA 2048，Android <7.0 认证根）。 */
    private static final byte[] ROOT_RSA_2048 = Base64.decode(
            "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCia63rbi5EYe/VDoLmt5TRdSMfd5tjkWP/96r/C3JHTsAs"
                    + "Q+wzfNes7UA+jCigZtX3hwszl94OuE4TQKuvpSe/lWmgMdsGUmX4RFlXYfC78hdLt0GAZMAoDo9Sd47b0k"
                    + "e2RekZyOmLw9vCkT/X11DEHTVm+Vfkl5YLCazOkjWFmwIDAQAB", 0);

    /** Google EC 根 3（P-521）。 */
    private static final byte[] ROOT_EC_2 = Base64.decode(
            "MIGbMBAGByqGSM49AgEGBSuBBAAjA4GGAAQBhbGuLrpql5I2WJmrE5kEVZOo+dgA46mKrVJf/sgzfzs2u7M9"
                    + "c1Y9ZkCEiiYkhTFE9vPbasmUfXybwgZ2EM30A1ABPd124n3JbEDfsB/wnMH1AcgsJyJFPbETZiy42Fhwi"
                    + "+2BCA5bcHe7SrdkRIYSsdBRaKBoZsapxB0gAOs0jSPRX5M=", 0);

    /** OEM 根公钥集合（系统资源，懒加载）。 */
    private static final Set<PublicKey> OEM_KEYS = loadOemKeys();

    /** 当前证书。 */
    private final X509Certificate certificate;

    /** 根类型：0 未知 / 1 Google EC / 2 Google RSA / 3 EC-P521 / 4 OEM。 */
    private int keyType = 0;

    /** 校验状态：0 未开始 / 1 verify 中 / 2 verify 通过 / 3 吊销通过 / 4 有效期通过。 */
    private int verifyStatus = 0;

    /** 校验失败异常。 */
    private GeneralSecurityException failure;

    /** 解析出的扩展（AttestationExtension）。 */
    private AttestationExtension extension;

    private AttestationVerifier(X509Certificate certificate) {
        this.certificate = certificate;
    }

    /**
     * 校验证书链（原方法 a）：
     * <pre>
     * list 空 → null
     * list.size() &gt; 3 → rootPublicKey = 倒数第 3 公钥 SHA-256 小写
     * 链尾→链首遍历：verify 公钥 → checkCert；链首匹配 testKeyType
     * 链首且扩展可解析 → 提前结束
     * → AttestationResult.build(list, rootKey, subjectDN, serial, selfSigned)
     * </pre>
     */
    public static AttestationResult verify(List<X509Certificate> chain, boolean selfSigned) {
        if (chain == null || chain.isEmpty()) {
            return null;
        }
        StringBuilder subjects = new StringBuilder();
        StringBuilder serials = new StringBuilder();
        String rootPublicKey;
        if (chain.size() > 3) {
            rootPublicKey = CodecUtils.toHex(
                    chain.get(chain.size() - 3).getPublicKey().getEncoded()).toLowerCase();
        } else {
            rootPublicKey = "";
        }
        ArrayList<AttestationVerifier> verifiers = new ArrayList<>();
        X509Certificate current = chain.get(chain.size() - 1);
        for (int index = chain.size() - 1; index >= 0; index--) {
            if (chain.size() - 3 >= 0 && index > chain.size() - 3) {
                X509Certificate cert = chain.get(index);
                if (cert.getSubjectDN() != null) {
                    subjects.append(cert.getSubjectDN().toString());
                    subjects.append("##");
                }
                if (cert.getSerialNumber() != null) {
                    serials.append(cert.getSerialNumber().toString());
                    serials.append("##");
                }
            }
            PublicKey publicKey = current.getPublicKey();
            AttestationVerifier verifier = new AttestationVerifier(chain.get(index));
            verifiers.add(verifier);
            verifier.checkCert(publicKey);
            X509Certificate next = verifier.certificate;
            if (current == next) {
                verifier.checkKeyType();
            } else {
                current = next;
            }
            if (index == 0 && verifier.parseExtension()) {
                break;
            }
        }
        return AttestationResult.build(verifiers, rootPublicKey, subjects.toString(),
                serials.toString(), selfSigned);
    }

    /** 校验单个证书（原方法 a(PublicKey)）：verify → 吊销 → 有效期。 */
    private void checkCert(PublicKey publicKey) {
        try {
            this.verifyStatus = 1;
            this.certificate.verify(publicKey);
            this.verifyStatus = 2;
            RevocationList.RevokedEntry revoked =
                    RevocationList.findBySerial(this.certificate.getSerialNumber());
            if (revoked != null && "REVOKED".equals(revoked.status())) {
                throw new CertificateException("Certificate revocation " + revoked);
            }
            this.verifyStatus = 3;
            this.certificate.checkValidity();
            this.verifyStatus = 4;
        } catch (GeneralSecurityException error) {
            JdStatLogger.a("JDMob.Security.Attestation", "checkStatus error : " + error);
            this.failure = error;
        }
    }

    /** 根类型判定（原方法 b）：按公钥编码匹配 4 个根。 */
    private void checkKeyType() {
        byte[] encoded = this.certificate.getPublicKey().getEncoded();
        if (Arrays.equals(encoded, ROOT_RSA)) {
            this.keyType = 2;
        } else if (Arrays.equals(encoded, ROOT_EC_1)
                || Arrays.equals(encoded, ROOT_RSA_2048)) {
            this.keyType = 1;
        } else if (Arrays.equals(encoded, ROOT_EC_2)) {
            this.keyType = 3;
        } else {
            Set<PublicKey> oemKeys = OEM_KEYS;
            if (oemKeys != null) {
                for (PublicKey key : oemKeys) {
                    if (Arrays.equals(encoded, key.getEncoded())) {
                        this.keyType = 4;
                        return;
                    }
                }
            }
        }
    }

    /**
     * 解析扩展（原方法 a()）：AttestationExtension.parse(cert)，
     * 返回扩展是否可读（d() != -1）——可读则链校验提前结束。
     */
    private boolean parseExtension() {
        AttestationExtension parsed = AttestationExtension.parse(this.certificate);
        this.extension = parsed;
        return parsed.d() != -1;
    }

    /** 扩展（原方法 c）。 */
    public AttestationExtension extension() {
        return this.extension;
    }

    /** 校验状态（原方法 f）。 */
    public int verifyStatus() {
        return this.verifyStatus;
    }

    /** 根类型（原方法 d）。 */
    public int keyType() {
        return this.keyType;
    }

    /** 失败异常（原字段 field24433 的访问）。 */
    public GeneralSecurityException failure() {
        return this.failure;
    }

    /**
     * 加载 OEM 认证根（原方法 e）：
     * <pre>
     * resources.getIdentifier("android:array/vendor_required_attestation_certificates")
     * 0 → null
     * X.509 CertificateFactory 逐个解析 → 公钥集合
     * SDK≥24：移除 Google RSA 根（避免误判）
     * 空 → null
     * </pre>
     */
    private static Set<PublicKey> loadOemKeys() {
        try {
            Resources resources = g.field24887.getResources();
            int resId = resources.getIdentifier(
                    "android:array/vendor_required_attestation_certificates", null, null);
            if (resId == 0) {
                return null;
            }
            HashSet<PublicKey> keys = new HashSet<>();
            CertificateFactory factory = CertificateFactory.getInstance("X.509");
            for (String cert : resources.getStringArray(resId)) {
                String normalized = cert.replaceAll("\\s+", "\n")
                        .replaceAll("-BEGIN\\nCERTIFICATE-", "-BEGIN CERTIFICATE-")
                        .replaceAll("-END\\nCERTIFICATE-", "-END CERTIFICATE-");
                keys.add(factory.generateCertificate(
                        new ByteArrayInputStream(normalized.getBytes())).getPublicKey());
            }
            if (Build.VERSION.SDK_INT >= 24) {
                keys.removeIf(new Predicate<PublicKey>() {
                    @Override
                    public boolean test(PublicKey key) {
                        return Arrays.equals(key.getEncoded(), ROOT_RSA);
                    }
                });
            }
            if (keys.isEmpty()) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                for (PublicKey key : keys) {
                    JdStatLogger.a("JDMob.Security.Attestation", "getOemKeys: " + key);
                }
            }
            return keys;
        } catch (CertificateException error) {
            JdStatLogger.b("JDMob.Security.Attestation", "getOemKeys error : " + error);
            return null;
        }
    }
}
