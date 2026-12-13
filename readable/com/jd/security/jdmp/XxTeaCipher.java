package com.jd.security.jdmp;



/**
 * 逆向注释：`com/jd/security/jdmp/i.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>JdmpMessageCallback</code></td><td>2</td></tr>
 * <tr><td>2</td><td>private</td><td><code>JdmpAlertReporter</code></td><td>6</td></tr>
 * <tr><td>3</td><td>private</td><td><code>c</code></td><td>2</td></tr>
 * <tr><td>4</td><td>private</td><td><code>d</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class XxTeaCipher {
    public static byte[] JdmpMessageCallback(byte[] bytes, byte[] bytes2) {
        if (bytes == null || bytes.length == 0 || bytes2 == null || bytes2.length == 0) {
            return bytes;
        }
        int[] iArrD = getCountByByte(bytes, true);
        int[] iArrD2 = getCountByByte(bytes2, false);
        int length = iArrD.length;
        int index = length - 1;
        int iB = iArrD[index];
        int index12 = iArrD[0];
        int index13 = (52 / length) + 6;
        int index14 = 0;
        while (true) {
            int index15 = index13 - 1;
            if (index13 <= 0) {
                return getByteByInt(iArrD, false);
            }
            int index16 = index14 + 645672733;
            int index17 = (index16 >>> 2) & 3;
            int iB2 = iB;
            int index18 = 0;
            while (index18 < index) {
                int index19 = index18 + 1;
                iB2 = iArrD[index18] + JdmpAlertReporter(index16, iArrD[index19], iB2, index18, index17, iArrD2);
                iArrD[index18] = iB2;
                index18 = index19;
            }
            iB = iArrD[index] + JdmpAlertReporter(index16, iArrD[0], iB2, index18, index17, iArrD2);
            iArrD[index] = iB;
            index13 = index15;
            index14 = index16;
        }
    }

    private static int JdmpAlertReporter(int index, int index12, int index13, int index14, int index15, int[] iArr) {
        return ((index ^ index12) + (iArr[(index14 & 3) ^ index15] ^ index13)) ^ (((index13 >>> 5) ^ (index12 << 2)) + ((index12 >>> 3) ^ (index13 << 4)));
    }

    private static byte[] getByteByInt(int[] iArr, boolean flag) {
        int length = iArr.length << 2;
        if (flag) {
            int index = iArr[iArr.length - 1];
            if (index > length) {
                return null;
            }
            length = index;
        }
        byte[] bytes = new byte[length];
        for (int index12 = 0; index12 < length; index12++) {
            bytes[index12] = (byte) ((iArr[index12 >>> 2] >>> ((index12 & 3) << 3)) & 255);
        }
        return bytes;
    }

    private static int[] getCountByByte(byte[] bytes, boolean flag) {
        int[] iArr;
        int length = (bytes.length & 3) == 0 ? bytes.length >>> 2 : (bytes.length >>> 2) + 1;
        if (flag) {
            iArr = new int[length + 1];
            iArr[length] = bytes.length;
        } else {
            iArr = new int[length];
        }
        for (int index = 0; index < bytes.length; index++) {
            int index12 = index >>> 2;
            iArr[index12] = iArr[index12] | ((bytes[index] & 255) << ((index & 3) << 3));
        }
        return iArr;
    }
}
