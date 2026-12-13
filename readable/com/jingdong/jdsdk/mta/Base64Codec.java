package com.jingdong.jdsdk.mta;

import androidx.core.view.MotionEventCompat;
import com.jingdong.sdk.oklog.OKLog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import jd.wjlogin_sdk.util.ReplyCode;
import kotlin.io.encoding.Base64;
import org.apache.commons.codec.CharEncoding;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/a.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>close</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>write</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>write</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>JDMaInterfaceParseTextOnMobileCheckModeInvoker</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>WebViewTransportRunnable</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>FollowEventTracker</code></td><td>4</td></tr>
 * <tr><td>8</td><td>public</td><td><code>g</code></td><td>5</td></tr>
 * <tr><td>9</td><td>private</td><td><code>h</code></td><td>6</td></tr>
 * <tr><td>10</td><td>public</td><td><code>i</code></td><td>4</td></tr>
 * <tr><td>11</td><td>public</td><td><code>j</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>k</code></td><td>4</td></tr>
 * <tr><td>13</td><td>public</td><td><code>l</code></td><td>4</td></tr>
 * <tr><td>14</td><td>private</td><td><code>m</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>n</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class Base64Codec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] byteField = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, ReplyCode.reply0x4f, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, ReplyCode.reply0x64, 101, 102, ReplyCode.reply0x67, ReplyCode.reply0x68, 105, ReplyCode.reply0x6a, 107, 108, 109, 110, 111, 112, 113, 114, ReplyCode.reply0x73, 116, 117, 118, ReplyCode.reply0x77, ReplyCode.reply0x78, 121, ReplyCode.reply0x7a, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 43, 47};

    /* JADX INFO: renamed from: MtaSessionTracker, reason: collision with root package name */
    private static final byte[] byteField2 = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 58, 59, 60, Base64.padSymbol, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, ReplyCode.reply0x21, ReplyCode.reply0x22, ReplyCode.reply0x23, ReplyCode.reply0x24, ReplyCode.reply0x25, ReplyCode.reply0x26, ReplyCode.reply0x27, ReplyCode.reply0x28, ReplyCode.reply0x29, 42, 43, 44, 45, 46, 47, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: MtaInfoProvider, reason: collision with root package name */
    private static final byte[] byteField3 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, ReplyCode.reply0x4f, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, ReplyCode.reply0x64, 101, 102, ReplyCode.reply0x67, ReplyCode.reply0x68, 105, ReplyCode.reply0x6a, 107, 108, 109, 110, 111, 112, 113, 114, ReplyCode.reply0x73, 116, 117, 118, ReplyCode.reply0x77, ReplyCode.reply0x78, 121, ReplyCode.reply0x7a, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 45, 95};

    /* JADX INFO: renamed from: JDMaInterfaceParseTextOnMobileCheckModeInvoker, reason: collision with root package name */
    private static final byte[] byteField4 = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 58, 59, 60, Base64.padSymbol, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, ReplyCode.reply0x21, ReplyCode.reply0x22, ReplyCode.reply0x23, ReplyCode.reply0x24, ReplyCode.reply0x25, ReplyCode.reply0x26, ReplyCode.reply0x27, ReplyCode.reply0x28, ReplyCode.reply0x29, 42, 43, 44, 45, 46, 47, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: WebViewTransportRunnable, reason: collision with root package name */
    private static final byte[] byteField5 = {45, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, ReplyCode.reply0x4f, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, ReplyCode.reply0x64, 101, 102, ReplyCode.reply0x67, ReplyCode.reply0x68, 105, ReplyCode.reply0x6a, 107, 108, 109, 110, 111, 112, 113, 114, ReplyCode.reply0x73, 116, 117, 118, ReplyCode.reply0x77, ReplyCode.reply0x78, 121, ReplyCode.reply0x7a};

    /* JADX INFO: renamed from: FollowEventTracker, reason: collision with root package name */
    private static final byte[] byteField6 = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, ReplyCode.reply0x21, ReplyCode.reply0x22, ReplyCode.reply0x23, ReplyCode.reply0x24, -9, -9, -9, -9, ReplyCode.reply0x25, -9, ReplyCode.reply0x26, ReplyCode.reply0x27, ReplyCode.reply0x28, ReplyCode.reply0x29, 42, 43, 44, 45, 46, 47, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 58, 59, 60, Base64.padSymbol, 62, 63, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: com.jingdong.jdsdk.mta.a$a, reason: collision with other inner class name */
    public static class C0651a extends FilterOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean booleanField6;

        /* JADX INFO: renamed from: MtaSessionTracker, reason: collision with root package name */
        private int intField7;

        /* JADX INFO: renamed from: MtaInfoProvider, reason: collision with root package name */
        private byte[] byteField7;

        /* JADX INFO: renamed from: JDMaInterfaceParseTextOnMobileCheckModeInvoker, reason: collision with root package name */
        private int intField8;

        /* JADX INFO: renamed from: WebViewTransportRunnable, reason: collision with root package name */
        private int intField9;

        /* JADX INFO: renamed from: FollowEventTracker, reason: collision with root package name */
        private boolean booleanField7;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] byteField8;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean booleanField8;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int intField10;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte[] byteField9;

        public C0651a(OutputStream outputStream, int index) {
            super(outputStream);
            this.booleanField7 = (index & 8) != 0;
            boolean flag = (index & 1) != 0;
            this.booleanField6 = flag;
            int index12 = flag ? 3 : 4;
            this.intField8 = index12;
            this.byteField7 = new byte[index12];
            this.intField7 = 0;
            this.intField9 = 0;
            this.booleanField8 = false;
            this.byteField8 = new byte[4];
            this.intField10 = index;
            this.byteField9 = a.n(index);
        }

        public void perform() throws IOException {
            int index = this.intField7;
            if (index > 0) {
                if (!this.booleanField6) {
                    throw new IOException("Base64 input not properly padded.");
                }
                ((FilterOutputStream) this).out.write(a.i(this.byteField8, this.byteField7, index, this.intField10));
                this.intField7 = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            perform();
            super.close();
            this.byteField7 = null;
            ((FilterOutputStream) this).out = null;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int index) throws IOException {
            if (this.booleanField8) {
                ((FilterOutputStream) this).out.write(index);
                return;
            }
            if (this.booleanField6) {
                byte[] bytes6 = this.byteField7;
                int index12 = this.intField7;
                int index13 = index12 + 1;
                this.intField7 = index13;
                bytes6[index12] = (byte) index;
                int index14 = this.intField8;
                if (index13 < index14) {
                    return;
                }
                ((FilterOutputStream) this).out.write(a.i(this.byteField8, bytes6, index14, this.intField10));
                int index15 = this.intField9 + 4;
                this.intField9 = index15;
                if (this.booleanField7 && index15 >= 76) {
                    ((FilterOutputStream) this).out.write(10);
                    this.intField9 = 0;
                }
            } else {
                byte b11 = this.byteField9[index & 127];
                if (b11 <= -5) {
                    if (b11 != -5) {
                        throw new IOException("Invalid character in Base64 data.");
                    }
                    return;
                }
                byte[] bytes2 = this.byteField7;
                int index16 = this.intField7;
                int index17 = index16 + 1;
                this.intField7 = index17;
                bytes2[index16] = (byte) index;
                if (index17 < this.intField8) {
                    return;
                }
                ((FilterOutputStream) this).out.write(this.byteField8, 0, a.g(bytes2, 0, this.byteField8, 0, this.intField10));
            }
            this.intField7 = 0;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bytes6, int index, int index12) throws IOException {
            if (this.booleanField8) {
                ((FilterOutputStream) this).out.write(bytes6, index, index12);
                return;
            }
            for (int index13 = 0; index13 < index12; index13++) {
                write(bytes6[index + index13]);
            }
        }
    }

    public static byte[] JDMaInterfaceParseTextOnMobileCheckModeInvoker(String text) throws IOException {
        return WebViewTransportRunnable(text, 0);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static byte[] WebViewTransportRunnable(String text, int index) throws Throwable {
        byte[] bytes;
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream;
        if (text == null) {
            throw new NullPointerException("Input string was null.");
        }
        try {
            bytes = text.getBytes(CharEncoding.US_ASCII);
        } catch (UnsupportedEncodingException unused) {
            bytes = text.getBytes();
        }
        byte[] bytesF = FollowEventTracker(bytes, 0, bytes.length, index);
        boolean flag = (index & 4) != 0;
        if (bytesF != null && bytesF.length >= 4 && !flag && 35615 == ((bytesF[0] & 255) | ((bytesF[1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK))) {
            byte[] bytes6 = new byte[2048];
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byteArrayInputStream = new ByteArrayInputStream(bytesF);
                    try {
                        gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                        while (true) {
                            try {
                                int index12 = gZIPInputStream.read(bytes6);
                                if (index12 < 0) {
                                    break;
                                }
                                byteArrayOutputStream2.write(bytes6, 0, index12);
                            } catch (IOException error11) {
                                WebViewTransportRunnable = error11;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                try {
                                    OKLog.e("Base64", WebViewTransportRunnable);
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (gZIPInputStream != null) {
                                        try {
                                            gZIPInputStream.close();
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    if (byteArrayInputStream != null) {
                                    }
                                    return bytesF;
                                } catch (Throwable error2) {
                                    error = error2;
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Exception unused4) {
                                        }
                                    }
                                    if (gZIPInputStream != null) {
                                        try {
                                            gZIPInputStream.close();
                                        } catch (Exception unused5) {
                                        }
                                    }
                                    if (byteArrayInputStream != null) {
                                        throw error;
                                    }
                                    try {
                                        byteArrayInputStream.close();
                                        throw error;
                                    } catch (Exception unused6) {
                                        throw error;
                                    }
                                }
                            } catch (Throwable error3) {
                                error = error3;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                if (gZIPInputStream != null) {
                                    gZIPInputStream.close();
                                }
                                if (byteArrayInputStream != null) {
                                    throw error;
                                }
                                byteArrayInputStream.close();
                                throw error;
                            }
                        }
                        bytesF = byteArrayOutputStream2.toByteArray();
                        try {
                            byteArrayOutputStream2.close();
                        } catch (Exception unused7) {
                        }
                        try {
                            gZIPInputStream.close();
                        } catch (Exception unused8) {
                        }
                    } catch (IOException error12) {
                        WebViewTransportRunnable = error12;
                        gZIPInputStream = null;
                    } catch (Throwable error4) {
                        error = error4;
                        gZIPInputStream = null;
                    }
                } catch (IOException error13) {
                    WebViewTransportRunnable = error13;
                    byteArrayInputStream = null;
                    gZIPInputStream = null;
                } catch (Throwable error5) {
                    error = error5;
                    byteArrayInputStream = null;
                    gZIPInputStream = null;
                }
            } catch (IOException error14) {
                WebViewTransportRunnable = error14;
                byteArrayInputStream = null;
                gZIPInputStream = null;
            } catch (Throwable error6) {
                error = error6;
                byteArrayInputStream = null;
                gZIPInputStream = null;
            }
            try {
                byteArrayInputStream.close();
            } catch (Exception unused9) {
            }
        }
        return bytesF;
    }

    public static byte[] FollowEventTracker(byte[] bytes6, int index, int index12, int index13) throws IOException {
        int index14;
        if (bytes6 == null) {
            throw new NullPointerException("Cannot decode null source array.");
        }
        if (index < 0 || (index14 = index + index12) > bytes6.length) {
            throw new IllegalArgumentException(String.format("Source array with length %JDMaInterfaceParseTextOnMobileCheckModeInvoker cannot have offset of %JDMaInterfaceParseTextOnMobileCheckModeInvoker and process %JDMaInterfaceParseTextOnMobileCheckModeInvoker bytes.", Integer.valueOf(bytes6.length), Integer.valueOf(index), Integer.valueOf(index12)));
        }
        if (index12 == 0) {
            return new byte[0];
        }
        if (index12 < 4) {
            throw new IllegalArgumentException("Base64-encoded string must have at least four characters, but length specified was " + index12);
        }
        byte[] bytesN = getByteByInt2(index13);
        byte[] bytes2 = new byte[(index12 * 3) / 4];
        byte[] bytes3 = new byte[4];
        int index15 = 0;
        int iG = 0;
        while (index < index14) {
            byte b11 = bytes6[index];
            byte b12 = bytesN[b11 & 255];
            if (b12 < -5) {
                throw new IOException(String.format("Bad Base64 input character decimal %JDMaInterfaceParseTextOnMobileCheckModeInvoker in array position %JDMaInterfaceParseTextOnMobileCheckModeInvoker", Integer.valueOf(bytes6[index] & 255), Integer.valueOf(index)));
            }
            if (b12 >= -1) {
                int index16 = index15 + 1;
                bytes3[index15] = b11;
                if (index16 > 3) {
                    iG += getCountByByte(bytes3, 0, bytes2, iG, index13);
                    if (bytes6[index] == 61) {
                        break;
                    }
                    index15 = 0;
                } else {
                    index15 = index16;
                }
            }
            index++;
        }
        byte[] bytes4 = new byte[iG];
        System.arraycopy(bytes2, 0, bytes4, 0, iG);
        return bytes4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getCountByByte(byte[] bytes6, int index, byte[] bytes2, int index12, int index13) {
        int index14;
        int index15;
        if (bytes6 == null) {
            throw new NullPointerException("Source array was null.");
        }
        if (bytes2 == null) {
            throw new NullPointerException("Destination array was null.");
        }
        if (index < 0 || (index14 = index + 3) >= bytes6.length) {
            throw new IllegalArgumentException(String.format("Source array with length %JDMaInterfaceParseTextOnMobileCheckModeInvoker cannot have offset of %JDMaInterfaceParseTextOnMobileCheckModeInvoker and still process four bytes.", Integer.valueOf(bytes6.length), Integer.valueOf(index)));
        }
        if (index12 < 0 || (index15 = index12 + 2) >= bytes2.length) {
            throw new IllegalArgumentException(String.format("Destination array with length %JDMaInterfaceParseTextOnMobileCheckModeInvoker cannot have offset of %JDMaInterfaceParseTextOnMobileCheckModeInvoker and still store three bytes.", Integer.valueOf(bytes2.length), Integer.valueOf(index12)));
        }
        byte[] bytesN = getByteByInt2(index13);
        byte b11 = bytes6[index + 2];
        if (b11 == 61) {
            bytes2[index12] = (byte) ((((bytesN[bytes6[index + 1]] & 255) << 12) | ((bytesN[bytes6[index]] & 255) << 18)) >>> 16);
            return 1;
        }
        byte b12 = bytes6[index14];
        if (b12 == 61) {
            int index16 = ((bytesN[bytes6[index + 1]] & 255) << 12) | ((bytesN[bytes6[index]] & 255) << 18) | ((bytesN[b11] & 255) << 6);
            bytes2[index12] = (byte) (index16 >>> 16);
            bytes2[index12 + 1] = (byte) (index16 >>> 8);
            return 2;
        }
        int index17 = ((bytesN[bytes6[index + 1]] & 255) << 12) | ((bytesN[bytes6[index]] & 255) << 18) | ((bytesN[b11] & 255) << 6) | (bytesN[b12] & 255);
        bytes2[index12] = (byte) (index17 >> 16);
        bytes2[index12 + 1] = (byte) (index17 >> 8);
        bytes2[index15] = (byte) index17;
        return 3;
    }

    private static byte[] getByteByByte(byte[] bytes6, int index, int index12, byte[] bytes2, int index13, int index14) {
        byte[] bytesM = getByteByInt(index14);
        int index15 = (index12 > 0 ? (bytes6[index] << 24) >>> 8 : 0) | (index12 > 1 ? (bytes6[index + 1] << 24) >>> 16 : 0) | (index12 > 2 ? (bytes6[index + 2] << 24) >>> 24 : 0);
        if (index12 == 1) {
            bytes2[index13] = bytesM[index15 >>> 18];
            bytes2[index13 + 1] = bytesM[(index15 >>> 12) & 63];
            bytes2[index13 + 2] = Base64.padSymbol;
            bytes2[index13 + 3] = Base64.padSymbol;
            return bytes2;
        }
        if (index12 == 2) {
            bytes2[index13] = bytesM[index15 >>> 18];
            bytes2[index13 + 1] = bytesM[(index15 >>> 12) & 63];
            bytes2[index13 + 2] = bytesM[(index15 >>> 6) & 63];
            bytes2[index13 + 3] = Base64.padSymbol;
            return bytes2;
        }
        if (index12 != 3) {
            return bytes2;
        }
        bytes2[index13] = bytesM[index15 >>> 18];
        bytes2[index13 + 1] = bytesM[(index15 >>> 12) & 63];
        bytes2[index13 + 2] = bytesM[(index15 >>> 6) & 63];
        bytes2[index13 + 3] = bytesM[index15 & 63];
        return bytes2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] getByteByByte2(byte[] bytes6, byte[] bytes2, int index, int index12) {
        getByteByByte(bytes2, 0, index, bytes6, 0, index12);
        return bytes6;
    }

    public static String getValueByByte(byte[] bytes6) {
        try {
            return getValueByByte2(bytes6, 0, bytes6.length, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    public static String getValueByByte2(byte[] bytes6, int index, int index12, int index13) throws Throwable {
        byte[] bytesL = getByteByByte3(bytes6, index, index12, index13);
        try {
            return new String(bytesL, CharEncoding.US_ASCII);
        } catch (UnsupportedEncodingException unused) {
            return new String(bytesL);
        }
    }

    public static byte[] getByteByByte3(byte[] bytes6, int index, int index12, int index13) throws Throwable {
        C0651a c0651a;
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        if (bytes6 == null) {
            throw new NullPointerException("Cannot serialize a null array.");
        }
        if (index < 0) {
            throw new IllegalArgumentException("Cannot have negative offset: " + index);
        }
        if (index12 < 0) {
            throw new IllegalArgumentException("Cannot have length offset: " + index12);
        }
        if (index + index12 > bytes6.length) {
            throw new IllegalArgumentException(String.format("Cannot have offset of %JDMaInterfaceParseTextOnMobileCheckModeInvoker and length of %JDMaInterfaceParseTextOnMobileCheckModeInvoker with array of length %JDMaInterfaceParseTextOnMobileCheckModeInvoker", Integer.valueOf(index), Integer.valueOf(index12), Integer.valueOf(bytes6.length)));
        }
        if ((index13 & 2) == 0) {
            boolean flag = (index13 & 8) != 0;
            int index14 = ((index12 / 3) * 4) + (index12 % 3 > 0 ? 4 : 0);
            if (flag) {
                index14 += index14 / 76;
            }
            int index15 = index14;
            byte[] bytes2 = new byte[index15];
            int index16 = index12 - 2;
            int index17 = 0;
            int index18 = 0;
            int index19 = 0;
            while (index17 < index16) {
                int index21 = index17;
                int index22 = index16;
                byte[] bytes3 = bytes2;
                getByteByByte(bytes6, index17 + index, 3, bytes2, index18, index13);
                int index23 = index19 + 4;
                if (!flag || index23 < 76) {
                    index19 = index23;
                } else {
                    bytes3[index18 + 4] = 10;
                    index18++;
                    index19 = 0;
                }
                index17 = index21 + 3;
                index18 += 4;
                bytes2 = bytes3;
                index16 = index22;
            }
            int index24 = index17;
            byte[] bytes4 = bytes2;
            if (index24 < index12) {
                getByteByByte(bytes6, index24 + index, index12 - index24, bytes4, index18, index13);
                index18 += 4;
            }
            int index25 = index18;
            if (index25 > index15 - 1) {
                return bytes4;
            }
            byte[] bytes5 = new byte[index25];
            System.arraycopy(bytes4, 0, bytes5, 0, index25);
            return bytes5;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        gZIPOutputStream = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                c0651a = new C0651a(byteArrayOutputStream, index13 | 1);
                try {
                    gZIPOutputStream = new GZIPOutputStream(c0651a);
                    try {
                        gZIPOutputStream.write(bytes6, index, index12);
                        gZIPOutputStream.close();
                        try {
                            gZIPOutputStream.close();
                        } catch (Exception unused) {
                        }
                        try {
                            c0651a.close();
                        } catch (Exception unused2) {
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused3) {
                        }
                        return byteArrayOutputStream.toByteArray();
                    } catch (IOException error11) {
                        WebViewTransportRunnable = error11;
                        byteArrayOutputStream2 = byteArrayOutputStream;
                        try {
                            throw WebViewTransportRunnable;
                        } catch (Throwable error2) {
                            error = error2;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            gZIPOutputStream2 = gZIPOutputStream;
                            try {
                                gZIPOutputStream2.close();
                            } catch (Exception unused4) {
                            }
                            try {
                                c0651a.close();
                            } catch (Exception unused5) {
                            }
                            try {
                                byteArrayOutputStream.close();
                                throw error;
                            } catch (Exception unused6) {
                                throw error;
                            }
                        }
                    } catch (Throwable error3) {
                        error = error3;
                        gZIPOutputStream2 = gZIPOutputStream;
                        gZIPOutputStream2.close();
                        c0651a.close();
                        byteArrayOutputStream.close();
                        throw error;
                    }
                } catch (IOException error12) {
                    WebViewTransportRunnable = error12;
                    gZIPOutputStream = null;
                }
            } catch (IOException error13) {
                WebViewTransportRunnable = error13;
                c0651a = null;
                gZIPOutputStream = null;
            } catch (Throwable error4) {
                error = error4;
                c0651a = null;
            }
        } catch (IOException error14) {
            WebViewTransportRunnable = error14;
            c0651a = null;
            gZIPOutputStream = null;
        } catch (Throwable error5) {
            error = error5;
            c0651a = null;
            gZIPOutputStream = null;
            byteArrayOutputStream = byteArrayOutputStream2;
            gZIPOutputStream2 = gZIPOutputStream;
            gZIPOutputStream2.close();
            c0651a.close();
            byteArrayOutputStream.close();
            throw error;
        }
    }

    private static final byte[] getByteByInt(int index) {
        if ((index & 16) == 16) {
            return byteField3;
        }
        return (index & 32) == 32 ? byteField5 : byteField;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] getByteByInt2(int index) {
        if ((index & 16) == 16) {
            return byteField4;
        }
        return (index & 32) == 32 ? byteField6 : byteField2;
    }
}
