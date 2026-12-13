package com.jingdong.common.utils;

import com.jd.jdsdk.security.DesCbcCrypto;
import com.jingdong.common.entity.DesCommonUtils;
import com.jingdong.common.utils.security.JDKeyStore;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.utils.JsonEncryptUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/PersonalDesCommonUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>commonDecrypt</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>commonEncrypt</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getSecretKey</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>newDecrypt</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>newEncrypt</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>commonDecrypt</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>commonEncrypt</code></td><td>3</td></tr>
 * <tr><td>8</td><td>private</td><td><code>getSecretKey</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalDesCommonUtils extends DesCbcCrypto {

    @NotNull
    public static final PersonalDesCommonUtils INSTANCE = new PersonalDesCommonUtils();

    private PersonalDesCommonUtils() {
    }

    @JvmStatic
    @Nullable
    public static final String commonDecrypt(@Nullable String originalValue, int enc) {
        return commonDecrypt(originalValue, enc, null);
    }

    @JvmStatic
    @Nullable
    public static final String commonEncrypt(@NotNull String originalValue, int enc) {
        Intrinsics.checkNotNullParameter(originalValue, "originalValue");
        return commonEncrypt(originalValue, enc, null);
    }

    private final String getSecretKey() {
        return getSecretKey(null);
    }

    @JvmStatic
    @Nullable
    public static final String newDecrypt(@Nullable String originalValue) {
        if (originalValue == null || originalValue.length() == 0) {
            return null;
        }
        try {
            return DesCbcCrypto.decrypt(originalValue, INSTANCE.getSecretKey(), (byte[]) null);
        } catch (Throwable error2) {
            ExceptionReporter.reportExceptionToBugly(new IllegalArgumentException("PersonalDesCommonUtils newDecrypt error massage:" + error2));
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final String newEncrypt(@Nullable String originalValue) {
        if (originalValue == null || originalValue.length() == 0) {
            return null;
        }
        try {
            return DesCbcCrypto.encrypt(originalValue, INSTANCE.getSecretKey(), (byte[]) null);
        } catch (Throwable error2) {
            ExceptionReporter.reportExceptionToBugly(new IllegalArgumentException("PersonalDesCommonUtils newEncrypt error massage:" + error2));
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final String commonDecrypt(@Nullable String originalValue, int enc, @Nullable String secretKey) {
        IllegalArgumentException illegalArgumentException;
        if (originalValue == null || originalValue.length() == 0) {
            return null;
        }
        if (enc == 1) {
            try {
                return DesCommonUtils.decryptThreeDESECB(originalValue, INSTANCE.getSecretKey(secretKey));
            } catch (Throwable error2) {
                illegalArgumentException = new IllegalArgumentException("PersonalDesCommonUtils commonDecrypt enc:" + enc + " error massage:" + error2);
            }
        } else {
            if (enc != 2) {
                return originalValue;
            }
            try {
                return DesCbcCrypto.decrypt(originalValue, INSTANCE.getSecretKey(), (byte[]) null);
            } catch (Throwable error3) {
                illegalArgumentException = new IllegalArgumentException("PersonalDesCommonUtils commonDecrypt enc:" + enc + " error massage:" + error3);
            }
        }
        ExceptionReporter.reportExceptionToBugly(illegalArgumentException);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final String commonEncrypt(@Nullable String originalValue, int enc, @Nullable String secretKey) {
        IllegalArgumentException illegalArgumentException;
        if (originalValue == null || originalValue.length() == 0) {
            return null;
        }
        if (enc == 1) {
            try {
                return DesCommonUtils.encryptThreeDESECB(originalValue, INSTANCE.getSecretKey(secretKey));
            } catch (Throwable error2) {
                illegalArgumentException = new IllegalArgumentException("PersonalDesCommonUtils commonEncrypt enc:" + enc + " error massage:" + error2);
            }
        } else {
            if (enc != 2) {
                return originalValue;
            }
            try {
                return DesCbcCrypto.encrypt(originalValue, INSTANCE.getSecretKey(), (byte[]) null);
            } catch (Throwable error3) {
                illegalArgumentException = new IllegalArgumentException("PersonalDesCommonUtils commonEncrypt enc:" + enc + " error massage:" + error3);
            }
        }
        ExceptionReporter.reportExceptionToBugly(illegalArgumentException);
        return null;
    }

    private final String getSecretKey(String secretKey) {
        if (secretKey != null && secretKey.length() != 0) {
            Intrinsics.checkNotNull(secretKey);
            return secretKey;
        }
        String strGenerateKey = JDKeyStore.getInstance().generateKey(JDKeyStore.KEY_TYPE_3DES);
        Intrinsics.checkNotNullExpressionValue(strGenerateKey, "generateKey(...)");
        return strGenerateKey;
    }
}
