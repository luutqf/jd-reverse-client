package com.jd.security.ccc.honor;

import com.hihonor.android.os.Build;

/**
 * 逆向注释：`com/jd/security/ccc/honor/HonorTz.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>b</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>c</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>d</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>e</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>initTeeNative</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>invokeTeeCommandNative</code></td><td>4</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isSupportedNative</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>version</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HonorTz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean field23333 = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean field23334 = false;

    static {
        try {
            System.loadLibrary("ccc_library_honor_jni");
            field23334 = Build.VERSION.MAGIC_SDK_INT >= 35 && isSupportedNative() != 0;
        } catch (Throwable unused) {
        }
    }

    public static String getA() {
        if (!getE()) {
            return "0xffffffff";
        }
        return "0x" + Integer.toHexString(version());
    }

    public static int getBByString(String text) {
        int iInitTeeNative = initTeeNative(text);
        field23333 = iInitTeeNative == 0;
        return iInitTeeNative;
    }

    public static int getCByInt(int index, byte[] bytes, byte[] bytes2) {
        long[] jArr = new long[1];
        if (bytes == null) {
            bytes = new byte[0];
        }
        if (bytes2 == null) {
            bytes2 = new byte[0];
        }
        int iInvokeTeeCommandNative = invokeTeeCommandNative(index, bytes, bytes2, jArr);
        if (iInvokeTeeCommandNative != 0) {
            return iInvokeTeeCommandNative;
        }
        long value = jArr[0];
        if (value > 2147483647L) {
            return -53233;
        }
        return (int) value;
    }

    public static boolean getD() {
        return field23333;
    }

    public static boolean getE() {
        return field23334;
    }

    public static native int initTeeNative(String text);

    public static native int invokeTeeCommandNative(int index, byte[] bytes, byte[] bytes2, long[] jArr);

    public static native int isSupportedNative();

    public static native int version();
}
