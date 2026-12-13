package com.jd.stat.common.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import org.json.JSONObject;

/**
 * 重打包检测工具（原混淆类 {@code com.jd.stat.common.utils.RepackageDetector}，RepackageUtil）。
 *
 * <p>检测思路：
 * <ul>
 *   <li>通过 IPackageManager 的 Binder transaction 直接读取**已安装包**的签名
 *       （绕过 PackageManager 公开 API，防 Hook）；</li>
 *   <li>对比自身签名 MD5（`own_p_s_c_md5`）、证书 MD5（`ownSign`）、
 *       IPC 签名哈希（`own_i_s_c_md5`）、IPC 包名（`own_i_p_name`）；</li>
 *   <li>额外探测系统包（settings → bluetooth → webview）的签名（`pg`/`sg`）。</li>
 * </ul>
 *
 * <p>开关：`EncryptHelper.Q().i0()`（openTee?）与 `EncryptHelper.Q().g0()`（hiddenApiOpen）。
 *
 * <p>可读化说明：原字段 field24594/field24595、方法 AesCipher/b 已语义化。
 */
public class RepackageDetector {

    /** IPackageManager TRANSACTION_getPackageInfo 的 code 缓存（原 field24594）。 */
    private static int transactionCode = -1;

    /** 断言开关（原 field24595）。 */
    static final boolean ASSERTIONS_ENABLED = true;

    /** 获取 package 服务 Binder（原方法 AesCipher()）。 */
    private static IBinder getPackageBinder() {
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().j("getBinder")) {
                return (IBinder) Class.forName("android.os.ServiceManager")
                        .getDeclaredMethod("getService", String.class)
                        .invoke(null, "package");
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RepackageUtil",
                    "BaseInfoApi use! BaseInfo.getBinder");
            return com.jingdong.sdk.baseinfo.BaseInfo.getBinder(
                    "android.os.ServiceManager", "getService", String.class, null, "package",
                    com.jd.stat.security.JdStatConfigFacade.getInstance().h("getBinder"));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RepackageUtil", error2);
            return null;
        }
    }

    /** 获取 TRANSACTION_getPackageInfo 的 code（原方法 b()）。 */
    @SuppressLint({"SoonBlockedPrivateApi"})
    public static int getTransactionCode() {
        if (transactionCode == -1) {
            try {
                Field field = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                        Class.forName("android.content.pm.IPackageManager$Stub"),
                        "TRANSACTION_getPackageInfo");
                if (!ASSERTIONS_ENABLED && field == null) {
                    throw new AssertionError();
                }
                field.setAccessible(true);
                transactionCode = field.getInt(null);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RepackageUtil",
                        "getCode error " + error2.getMessage());
            }
        }
        return transactionCode;
    }

    /** 构建重打包检测 JSON（原方法 AesCipher(Context)）。 */
    public static String buildRepackageInfo(Context context) {
        String ownSignature;
        String ownIpcName;
        String ownIpcMd5;
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().index0() || !com.jd.stat.security.JdStatConfigFacade.getInstance().g0()) {
            return "AesCipher";
        }
        JSONObject json = new JSONObject();
        String ipc = getIpcSignature(context, context.getPackageName());
        if (TextUtils.isEmpty(ipc)) {
            ownSignature = "";
            ownIpcMd5 = "";
            ownIpcName = ownIpcMd5;
        } else {
            String[] parts = ipc.split("##");
            if (parts.length == 3) {
                ownSignature = parts[0];
                ownIpcName = parts[1];
                ownIpcMd5 = parts[2];
            } else {
                ownSignature = "";
                ownIpcMd5 = "";
                ownIpcName = ownIpcMd5;
            }
        }
        try {
            json.put("own_p_s_c_md5", md5Hex(context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 64).signatures));
            json.put("ownSign", ownSignature);
            json.put("own_i_s_c_md5", ownIpcName);
            json.put("own_i_p_name", ownIpcMd5);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RepackageUtil", error);
        }
        String settingsSig = getIpcSignature(context, "com.android.settings");
        try {
            json.put("pg", "com.android.settings");
            json.put("sg", settingsSig);
            return json.toString();
        } catch (Exception error22) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RepackageUtil", error22);
            String bluetoothSig = getIpcSignature(context, "com.android.bluetooth");
            try {
                json.put("pg", "com.android.bluetooth");
                json.put("sg", bluetoothSig);
                return json.toString();
            } catch (Exception error3) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RepackageUtil", error3);
                String webviewSig = getIpcSignature(context, "com.android.webview");
                try {
                    json.put("pg", "com.android.webview");
                    json.put("sg", webviewSig);
                    return json.toString();
                } catch (Exception error4) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RepackageUtil", error4);
                    return json.toString();
                }
            }
        }
    }

    /** 加密签名：SHA1 后 hex（原方法 b(byte[])）。 */
    private static String encryptedSignature(byte[] data) {
        try {
            return toHex(MessageDigest.getInstance("SHA1").digest(data));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RepackageUtil",
                    "getEncryptSignature error : " + error2);
            return "";
        }
    }

    /**
     * 通过 IPackageManager Binder 读取指定包签名（原方法 AesCipher(Context,String)）：
     * 自身包返回 `hash##证书MD5##IPC包名`，其他包返回 SHA1(签名) hex。
     */
    public static String getIpcSignature(Context context, String packageName) {
        Signature[] signatures;
        String result;
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().index0() || !com.jd.stat.security.JdStatConfigFacade.getInstance().g0()) {
            return "";
        }
        try {
            IBinder binder = getPackageBinder();
            if (binder == null) {
                return "";
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            data.writeInterfaceToken("android.content.pm.IPackageManager");
            data.writeString(packageName);
            if (Build.VERSION.SDK_INT <= 32) {
                data.writeLong(64L);
            } else {
                data.writeInt(64);
            }
            data.writeInt(Process.myUid());
            binder.transact(getTransactionCode(), data, reply, 0);
            reply.readException();
            com.jd.stat.common.utils.entity.NewPackageInfo info =
                    reply.readInt() != 0
                            ? com.jd.stat.common.utils.entity.NewPackageInfo.CREATOR.createFromParcel(reply)
                            : null;
            data.recycle();
            reply.recycle();
            if (info == null || (signatures = info.field24589) == null || signatures.length <= 0) {
                return "";
            }
            if (context.getPackageName().equals(packageName)) {
                result = String.valueOf(signatures[0].hashCode())
                        + "##" + certMd5(signatures) + "##" + info.field24588;
            } else {
                result = encryptedSignature(signatures[0].toByteArray());
            }
            return result;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RepackageUtil",
                    "getIPCSignatureWithPackageName error " + error2);
            return "";
        }
    }

    /** 字节 → hex（原方法 AesCipher(byte[])）。 */
    private static String toHex(byte[] data) {
        StringBuilder sb = new StringBuilder(data.length * 2);
        for (byte b : data) {
            String hex = Integer.toHexString(b);
            int length = hex.length();
            if (length == 1) {
                hex = "0" + hex;
            }
            if (length > 2) {
                hex = hex.substring(length - 2, length);
            }
            sb.append(hex.toLowerCase());
        }
        return sb.toString();
    }

    /** 证书 MD5（原方法 AesCipher(Signature[])）。 */
    private static String certMd5(Signature[] signatures) throws Throwable {
        if (signatures == null || signatures.length <= 0) {
            return "";
        }
        ByteArrayInputStream in = null;
        try {
            in = new ByteArrayInputStream(signatures[0].toByteArray());
            X509Certificate certificate = (X509Certificate) CertificateFactory
                    .getInstance("X.509").generateCertificate(in);
            return com.jd.stat.common.utils.JdStatUtils.a(certificate.getEncoded());
        } catch (CertificateException error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RepackageUtil",
                    "getCertMd5FromSignature CertificateException : " + error.getMessage());
            return "";
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException error22) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RepackageUtil", error22);
                }
            }
        }
    }
}
