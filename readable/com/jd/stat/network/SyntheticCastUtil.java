package com.jd.stat.network;

import javax.net.ssl.X509ExtendedTrustManager;

/**
 * 合成类型转换工具（原混淆类 {@code com.jd.stat.network.l}，10 行）。
 *
 * <p>JADX 生成的 bridge 方法类：
 * <pre>
 * static X509ExtendedTrustManager getX509EXTENDEDTRUSTMANAGER(Object obj) {
 *     return (X509ExtendedTrustManager) obj;
 * }
 * </pre>
 *
 * <p>用途：{@link TlsCertificateUtil} 在 SDK≥24 且系统 TrustManager 为扩展类型时做强制转换
 * （避免直接 cast 引发的编译期检查）。
 */
public final class SyntheticCastUtil {

    /** 强转为 X509ExtendedTrustManager（原方法 a）。 */
    public static X509ExtendedTrustManager getX509EXTENDEDTRUSTMANAGER(Object obj) {
        return (X509ExtendedTrustManager) obj;
    }
}
