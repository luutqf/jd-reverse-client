package com.jd.stat.common.attestation;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import java.security.KeyPairGenerator;
import com.jd.stat.common.utils.JdStatLogger;
import android.security.KeyStoreException;
import java.io.ByteArrayInputStream;
import org.json.JSONObject;
import java.security.KeyStore;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.Date;
import javax.security.auth.x500.X500Principal;

/**
 * 密钥认证证书生成器（原混淆类 {@code com.jd.stat.common.attestation.e}，176 行）。
 *
 * <p>生成 Android Key Attestation 密钥对并取证书链：
 * <ol>
 *   <li>SDK<24 → null（不支持认证）；</li>
 *   <li>检测系统特性：
 *     <ul>
 *       <li>SDK≥28 strongbox_keystore → alias "jma2023qwertzxcvb1_strongbox"；</li>
 *       <li>SDK≥31 device_id_attestation → 附加 device id 认证；</li>
 *       <li>SDK≥31 keystore.app_attest_key → alias + "_persistent"；</li>
 *     </ul>
 *   </li>
 *   <li>KeyGenParameterSpec：EC P-256、setAttestationChallenge（挑战）、setIsStrongBoxBacked；</li>
 *   <li>从 KeyStore 取证书链 → {@link AttestationResult}。</li>
 * </ol>
 *
 * <p>挑战值由 JD Stat 服务端下发或本地生成，用于防重放。
 * 可读化说明：本文件为结构文档；完整 176 行见原文件。
 */
public class AttestationKeyGenerator {

    /** 基础 alias（原 str）。 */
    private static final String BASE_ALIAS = "jma2023qwertzxcvb1";

    /** 生成认证结果（原方法 getResult(Context,boolean)）。 */
    public static AttestationResult getResult(Context context, boolean force) {
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        PackageManager manager = context.getPackageManager();
        boolean strongBox = Build.VERSION.SDK_INT >= 28
                && manager.hasSystemFeature("android.hardware.strongbox_keystore");
        boolean deviceIdAttestation = Build.VERSION.SDK_INT >= 31
                && manager.hasSystemFeature("android.software.device_id_attestation");
        boolean appAttestKey = Build.VERSION.SDK_INT >= 31
                && manager.hasSystemFeature("android.hardware.keystore.app_attest_key");
        ArrayList<X509Certificate> chain = new ArrayList<>();
        String alias = strongBox ? BASE_ALIAS + "_strongbox" : BASE_ALIAS;
        String persistentAlias = appAttestKey ? alias + "_persistent" : null;
        try {
            CertificateFactory factory = CertificateFactory.getInstance("X.509");
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (appAttestKey && (!force || strongBox)
                    && !keyStore.containsAlias(persistentAlias)) {
                generateKeyPair(persistentAlias, strongBox, deviceIdAttestation,
                        persistentAlias, force);
            }
            if (!keyStore.containsAlias(alias)) {
                generateKeyPair(alias, strongBox, deviceIdAttestation,
                        persistentAlias, force);
            }
            java.security.cert.Certificate[] certificates = keyStore.getCertificateChain(alias);
            if (certificates != null) {
                for (java.security.cert.Certificate certificate : certificates) {
                    chain.add((X509Certificate) factory.generateCertificate(
                            new ByteArrayInputStream(certificate.getEncoded())));
                }
            }
            if (appAttestKey && persistentAlias != null) {
                java.security.cert.Certificate[] persistentChain =
                        keyStore.getCertificateChain(persistentAlias);
                if (persistentChain != null) {
                    for (java.security.cert.Certificate certificate : persistentChain) {
                        chain.add((X509Certificate) factory.generateCertificate(
                                new ByteArrayInputStream(certificate.getEncoded())));
                    }
                }
            }
            return AttestationVerifier.verify(chain, force);
        } catch (java.security.GeneralSecurityException error) {
            JdStatLogger.b("JDMob.Security.Attestation",
                    "doAttestation GeneralSecurityException error : " + error);
            if (force || !shouldRetry(error)) {
                return mapError(error);
            }
            return getResult(context, true);
        } catch (java.security.ProviderException error) {
            JdStatLogger.b("JDMob.Security.Attestation",
                    "doAttestation ProviderException error : " + error);
            if (force || !shouldRetry(error)) {
                return mapError(error);
            }
            return getResult(context, true);
        } catch (Exception error) {
            JdStatLogger.b("JDMob.Security.Attestation",
                    "doAttestation Exception error : " + error);
            return mapError(error);
        }
    }

    /** 生成密钥对（原私有方法 getResult(String,boolean,boolean,String,boolean)）。 */
    private static void generateKeyPair(String alias, boolean strongBox,
                                        boolean deviceIdAttestation, String appAttestAlias,
                                        boolean force) throws java.security.GeneralSecurityException {
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        Date now = new Date();
        boolean isAppAttestKey = alias != null && alias.equals(appAttestAlias);
        int purposes = Build.VERSION.SDK_INT < 31 || !isAppAttestKey
                ? KeyGenParameterSpec.PURPOSE_SIGN | KeyGenParameterSpec.PURPOSE_VERIFY : 128;
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(alias, purposes)
                .setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1"))
                .setDigests("SHA-256")
                .setCertificateNotBefore(now)
                .setAttestationChallenge(String.valueOf(now.getTime()).getBytes());
        if (Build.VERSION.SDK_INT >= 28 && strongBox && !force) {
            builder.setIsStrongBoxBacked(true);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            if (deviceIdAttestation) {
                builder.setDevicePropertiesAttestationIncluded(true);
            }
            if (isAppAttestKey) {
                builder.setCertificateSubject(new X500Principal("CN=App Attest Key"));
            } else {
                builder.setAttestKeyAlias(appAttestAlias);
            }
        }
        KeyPairGenerator generator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
        generator.initialize(builder.build());
        generator.generateKeyPair();
    }

    /** 异常映射（原私有方法 getResult(Exception)）。 */
    private static AttestationResult mapError(Exception error) {
        int code;
        if (error instanceof java.security.ProviderException) {
            Throwable cause = error.getCause();
            if (Build.VERSION.SDK_INT >= 28
                    && com.jd.stat.security.util.ProviderExceptionHelper.a(error)) {
                code = 3;
            } else if (Build.VERSION.SDK_INT >= 33 && cause != null
                    && com.jd.stat.security.util.DeviceIdsHelper.a(cause)) {
                KeyStoreException keyStoreException =
                        com.jd.stat.security.util.KeyStoreErrorHelper.a(cause);
                int numeric = keyStoreException.getNumericErrorCode();
                if (numeric == 8) {
                    return AttestationResult.failure(4);
                }
                boolean transientFailure = keyStoreException.isTransientFailure();
                if (numeric == 16) {
                    code = transientFailure ? 6 : 5;
                } else if (!transientFailure) {
                    return AttestationResult.failure(0);
                } else {
                    code = 7;
                }
            } else if (cause == null || cause.getMessage() == null
                    || !cause.getMessage().contains("device ids")) {
                return AttestationResult.failure(0);
            } else {
                return AttestationResult.failure(4);
            }
        } else {
            code = -1;
        }
        return AttestationResult.failure(code);
    }

    /** 是否可重试（原私有方法 getResult(Throwable)）。 */
    private static boolean shouldRetry(Throwable throwable) {
        JdStatLogger.a("JDMob.Security.Attestation",
                "doAttestation shouldRetryOrNot : " + throwable);
        if (throwable == null) {
            return false;
        }
        String[] retryMessages = {"Failed to generate key pair", "Cannot sign StrongBox key"};
        for (String message : retryMessages) {
            if (throwable.getMessage() != null
                    && throwable.getMessage().contains(message)) {
                return true;
            }
        }
        return false;
    }

    /** 认证结果 → JSON（原方法 getResult(Context)）。 */
    public static JSONObject buildJson(Context context) {
        JSONObject json = new JSONObject();
        AttestationResult result = getResult(context, false);
        if (result == null) {
            return json;
        }
        try {
            if (result.vendorPatchLevel() != -2) {
                json.put("eC", result.vendorPatchLevel());
                return json;
            }
            json.put("status", result.attestationVersion());
            json.put("tee_pk", result.errorMessage());
            json.put("certS", result.securityLevel());
            json.put("certSize", result.attestationStatus());
            json.put("certSubjects", result.verifiedBootState());
            json.put("certSerials", result.deviceLocked());
            json.put("isRetry", result.osVersion());
            json.put("datlVersion", result.osPatchLevel());
            AttestationExtension extension = result.rootOfTrust;
            if (extension != null) {
                JSONObject attest = new JSONObject();
                attest.put("eT", extension.d());
                attest.put("eS", extension.c());
                attest.put("cT", extension.a());
                attest.put("erM", extension.b());
                json.put("attest", attest);
            }
        } catch (Exception error) {
            JdStatLogger.b("JDMob.Security.Attestation", error);
        }
        return json;
    }
}
