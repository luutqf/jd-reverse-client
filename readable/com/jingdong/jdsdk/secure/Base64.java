package com.jingdong.jdsdk.secure;

import androidx.core.view.MotionEventCompat;
import com.jingdong.sdk.oklog.OKLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import jd.wjlogin_sdk.util.ReplyCode;

/**
 * 逆向注释：`com/jingdong/jdsdk/secure/Base64.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DECODE`、`DONT_GUNZIP`、`DO_BREAK_LINES`、`ENCODE`、`GZIP`、`NO_OPTIONS`、`ORDERED`、`URL_SAFE`。
 *
 * <h3>成员方法（34 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>resolveClass</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>read</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>read</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>close</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>write</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>write</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>decode</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>decode4to3</code></td><td>5</td></tr>
 * <tr><td>10</td><td>public</td><td><code>decodeFileToFile</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>decodeFromFile</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>decodeToFile</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>decodeToObject</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>encode</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>encode3to4</code></td><td>6</td></tr>
 * <tr><td>16</td><td>public</td><td><code>encodeBytes</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>encodeBytesToBytes</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>encodeFileToFile</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>encodeFromFile</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>encodeObject</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>encodeToFile</code></td><td>2</td></tr>
 * <tr><td>22</td><td>private</td><td><code>getAlphabet</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getDecodabet</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>decode</code></td><td>2</td></tr>
 * <tr><td>25</td><td>public</td><td><code>decodeToObject</code></td><td>3</td></tr>
 * <tr><td>26</td><td>public</td><td><code>encode</code></td><td>2</td></tr>
 * <tr><td>27</td><td>public</td><td><code>encode3to4</code></td><td>4</td></tr>
 * <tr><td>28</td><td>public</td><td><code>encodeBytes</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>encodeBytesToBytes</code></td><td>4</td></tr>
 * <tr><td>30</td><td>public</td><td><code>encodeObject</code></td><td>2</td></tr>
 * <tr><td>31</td><td>public</td><td><code>decode</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>encodeBytes</code></td><td>3</td></tr>
 * <tr><td>33</td><td>public</td><td><code>decode</code></td><td>4</td></tr>
 * <tr><td>34</td><td>public</td><td><code>encodeBytes</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class Base64 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int DECODE = 0;
    public static final int DONT_GUNZIP = 4;
    public static final int DO_BREAK_LINES = 8;
    public static final int ENCODE = 1;
    private static final byte EQUALS_SIGN = 61;
    private static final byte EQUALS_SIGN_ENC = -1;
    public static final int GZIP = 2;
    private static final int MAX_LINE_LENGTH = 76;
    private static final byte NEW_LINE = 10;
    public static final int NO_OPTIONS = 0;
    public static final int ORDERED = 32;
    private static final String PREFERRED_ENCODING = "US-ASCII";
    private static final String TAG = "Base64";
    public static final int URL_SAFE = 16;
    private static final byte[] _STANDARD_ALPHABET = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, ReplyCode.reply0x4f, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, ReplyCode.reply0x64, 101, 102, ReplyCode.reply0x67, ReplyCode.reply0x68, 105, ReplyCode.reply0x6a, 107, 108, 109, 110, 111, 112, 113, 114, ReplyCode.reply0x73, 116, 117, 118, ReplyCode.reply0x77, ReplyCode.reply0x78, 121, ReplyCode.reply0x7a, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 43, 47};
    private static final byte WHITE_SPACE_ENC = -5;
    private static final byte[] _STANDARD_DECODABET = {-9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, WHITE_SPACE_ENC, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, ReplyCode.reply0x21, ReplyCode.reply0x22, ReplyCode.reply0x23, ReplyCode.reply0x24, ReplyCode.reply0x25, ReplyCode.reply0x26, ReplyCode.reply0x27, ReplyCode.reply0x28, ReplyCode.reply0x29, 42, 43, 44, 45, 46, 47, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};
    private static final byte[] _URL_SAFE_ALPHABET = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, ReplyCode.reply0x4f, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, ReplyCode.reply0x64, 101, 102, ReplyCode.reply0x67, ReplyCode.reply0x68, 105, ReplyCode.reply0x6a, 107, 108, 109, 110, 111, 112, 113, 114, ReplyCode.reply0x73, 116, 117, 118, ReplyCode.reply0x77, ReplyCode.reply0x78, 121, ReplyCode.reply0x7a, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 45, 95};
    private static final byte[] _URL_SAFE_DECODABET = {-9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, WHITE_SPACE_ENC, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, ReplyCode.reply0x21, ReplyCode.reply0x22, ReplyCode.reply0x23, ReplyCode.reply0x24, ReplyCode.reply0x25, ReplyCode.reply0x26, ReplyCode.reply0x27, ReplyCode.reply0x28, ReplyCode.reply0x29, 42, 43, 44, 45, 46, 47, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};
    private static final byte[] _ORDERED_ALPHABET = {45, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, ReplyCode.reply0x4f, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, ReplyCode.reply0x64, 101, 102, ReplyCode.reply0x67, ReplyCode.reply0x68, 105, ReplyCode.reply0x6a, 107, 108, 109, 110, 111, 112, 113, 114, ReplyCode.reply0x73, 116, 117, 118, ReplyCode.reply0x77, ReplyCode.reply0x78, 121, ReplyCode.reply0x7a};
    private static final byte[] _ORDERED_DECODABET = {-9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, WHITE_SPACE_ENC, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, WHITE_SPACE_ENC, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, ReplyCode.reply0x21, ReplyCode.reply0x22, ReplyCode.reply0x23, ReplyCode.reply0x24, -9, -9, -9, -9, ReplyCode.reply0x25, -9, ReplyCode.reply0x26, ReplyCode.reply0x27, ReplyCode.reply0x28, ReplyCode.reply0x29, 42, 43, 44, 45, 46, 47, 48, ReplyCode.reply0x31, ReplyCode.reply0x32, 51, ReplyCode.reply0x34, ReplyCode.reply0x35, ReplyCode.reply0x36, ReplyCode.reply0x37, ReplyCode.reply0x38, ReplyCode.reply0x39, 58, 59, 60, 61, 62, 63, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    class Base64ObjectInputStream extends ObjectInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClassLoader field40418;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        Base64ObjectInputStream(InputStream inputStream, ClassLoader classLoader) throws IOException {
            super(inputStream);
            this.field40418 = classLoader;
        }

        @Override // java.io.ObjectInputStream
        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
            Class<?> cls = Class.forName(objectStreamClass.getName(), false, this.field40418);
            return cls == null ? super.resolveClass(objectStreamClass) : cls;
        }
    }

    public static class Base64FilterInputStream extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean booleanField11;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int intField14;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] byteField10;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int intField15;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int intField16;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int intField17;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean booleanField12;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int intField18;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] byteField11;

        public Base64FilterInputStream(InputStream inputStream, int index) {
            super(inputStream);
            this.intField18 = index;
            this.booleanField12 = (index & 8) > 0;
            boolean flag = (index & 1) > 0;
            this.booleanField11 = flag;
            int index12 = flag ? 4 : 3;
            this.intField15 = index12;
            this.byteField10 = new byte[index12];
            this.intField14 = -1;
            this.intField17 = 0;
            this.byteField11 = Base64.getDecodabet(index);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int index;
            if (this.intField14 < 0) {
                if (this.booleanField11) {
                    byte[] bytes6 = new byte[3];
                    int index12 = 0;
                    for (int index13 = 0; index13 < 3; index13++) {
                        int index14 = ((FilterInputStream) this).in.read();
                        if (index14 < 0) {
                            break;
                        }
                        bytes6[index13] = (byte) index14;
                        index12++;
                    }
                    if (index12 <= 0) {
                        return -1;
                    }
                    Base64.encode3to4(bytes6, 0, index12, this.byteField10, 0, this.intField18);
                    this.intField14 = 0;
                    this.intField16 = 4;
                } else {
                    byte[] bytes2 = new byte[4];
                    int index15 = 0;
                    while (index15 < 4) {
                        do {
                            index = ((FilterInputStream) this).in.read();
                            if (index < 0) {
                                break;
                            }
                        } while (this.byteField11[index & 127] <= -5);
                        if (index < 0) {
                            break;
                        }
                        bytes2[index15] = (byte) index;
                        index15++;
                    }
                    if (index15 != 4) {
                        if (index15 == 0) {
                            return -1;
                        }
                        throw new IOException("Improperly padded Base64 input.");
                    }
                    this.intField16 = Base64.decode4to3(bytes2, 0, this.byteField10, 0, this.intField18);
                    this.intField14 = 0;
                }
            }
            int index16 = this.intField14;
            if (index16 < 0) {
                throw new IOException("Error in Base64 code reading stream.");
            }
            if (index16 >= this.intField16) {
                return -1;
            }
            if (this.booleanField11 && this.booleanField12 && this.intField17 >= 76) {
                this.intField17 = 0;
                return 10;
            }
            this.intField17++;
            byte[] bytes3 = this.byteField10;
            int index17 = index16 + 1;
            this.intField14 = index17;
            byte b11 = bytes3[index16];
            if (index17 >= this.intField15) {
                this.intField14 = -1;
            }
            return b11 & 255;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bytes6, int index, int index12) throws IOException {
            int index13 = 0;
            while (index13 < index12) {
                int index14 = read();
                if (index14 >= 0) {
                    bytes6[index + index13] = (byte) index14;
                    index13++;
                } else if (index13 == 0) {
                    return -1;
                }
            }
            return index13;
        }
    }

    public static class Base64FilterOutputStream extends FilterOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean booleanField13;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int intField19;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] byteField12;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int intField20;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int intField21;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean booleanField14;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] byteField13;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean booleanField15;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int intField22;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte[] byteField14;

        public Base64FilterOutputStream(OutputStream outputStream, int index) {
            super(outputStream);
            this.booleanField14 = (index & 8) != 0;
            boolean flag = (index & 1) != 0;
            this.booleanField13 = flag;
            int index12 = flag ? 3 : 4;
            this.intField20 = index12;
            this.byteField12 = new byte[index12];
            this.intField19 = 0;
            this.intField21 = 0;
            this.booleanField15 = false;
            this.byteField13 = new byte[4];
            this.intField22 = index;
            this.byteField14 = Base64.getDecodabet(index);
        }

        public void getA() throws IOException {
            int index = this.intField19;
            if (index > 0) {
                if (!this.booleanField13) {
                    throw new IOException("Base64 input not properly padded.");
                }
                ((FilterOutputStream) this).out.write(Base64.encode3to4(this.byteField13, this.byteField12, index, this.intField22));
                this.intField19 = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            getA();
            super.close();
            this.byteField12 = null;
            ((FilterOutputStream) this).out = null;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int index) throws IOException {
            if (this.booleanField15) {
                ((FilterOutputStream) this).out.write(index);
                return;
            }
            if (this.booleanField13) {
                byte[] bytes6 = this.byteField12;
                int index12 = this.intField19;
                int index13 = index12 + 1;
                this.intField19 = index13;
                bytes6[index12] = (byte) index;
                int index14 = this.intField20;
                if (index13 < index14) {
                    return;
                }
                ((FilterOutputStream) this).out.write(Base64.encode3to4(this.byteField13, bytes6, index14, this.intField22));
                int index15 = this.intField21 + 4;
                this.intField21 = index15;
                if (this.booleanField14 && index15 >= 76) {
                    ((FilterOutputStream) this).out.write(10);
                    this.intField21 = 0;
                }
            } else {
                byte b11 = this.byteField14[index & 127];
                if (b11 <= -5) {
                    if (b11 != -5) {
                        throw new IOException("Invalid character in Base64 data.");
                    }
                    return;
                }
                byte[] bytes2 = this.byteField12;
                int index16 = this.intField19;
                int index17 = index16 + 1;
                this.intField19 = index17;
                bytes2[index16] = (byte) index;
                if (index17 < this.intField20) {
                    return;
                }
                ((FilterOutputStream) this).out.write(this.byteField13, 0, Base64.decode4to3(bytes2, 0, this.byteField13, 0, this.intField22));
            }
            this.intField19 = 0;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bytes6, int index, int index12) throws IOException {
            if (this.booleanField15) {
                ((FilterOutputStream) this).out.write(bytes6, index, index12);
                return;
            }
            for (int index13 = 0; index13 < index12; index13++) {
                write(bytes6[index + index13]);
            }
        }
    }

    private Base64() {
    }

    public static byte[] decode(String text) throws IOException {
        return decode(text, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int decode4to3(byte[] bytes6, int index, byte[] bytes2, int index12, int index13) {
        int index14;
        int index15;
        if (bytes6 == null) {
            throw new NullPointerException("Source array was null.");
        }
        if (bytes2 == null) {
            throw new NullPointerException("Destination array was null.");
        }
        if (index < 0 || (index14 = index + 3) >= bytes6.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and still process four bytes.", Integer.valueOf(bytes6.length), Integer.valueOf(index)));
        }
        if (index12 < 0 || (index15 = index12 + 2) >= bytes2.length) {
            throw new IllegalArgumentException(String.format("Destination array with length %d cannot have offset of %d and still store three bytes.", Integer.valueOf(bytes2.length), Integer.valueOf(index12)));
        }
        byte[] decodabet = getDecodabet(index13);
        byte b11 = bytes6[index + 2];
        if (b11 == 61) {
            bytes2[index12] = (byte) ((((decodabet[bytes6[index + 1]] & 255) << 12) | ((decodabet[bytes6[index]] & 255) << 18)) >>> 16);
            return 1;
        }
        byte b12 = bytes6[index14];
        if (b12 == 61) {
            int index16 = ((decodabet[bytes6[index + 1]] & 255) << 12) | ((decodabet[bytes6[index]] & 255) << 18) | ((decodabet[b11] & 255) << 6);
            bytes2[index12] = (byte) (index16 >>> 16);
            bytes2[index12 + 1] = (byte) (index16 >>> 8);
            return 2;
        }
        int index17 = ((decodabet[bytes6[index + 1]] & 255) << 12) | ((decodabet[bytes6[index]] & 255) << 18) | ((decodabet[b11] & 255) << 6) | (decodabet[b12] & 255);
        bytes2[index12] = (byte) (index17 >> 16);
        bytes2[index12 + 1] = (byte) (index17 >> 8);
        bytes2[index15] = (byte) index17;
        return 3;
    }

    public static void decodeFileToFile(String text, String text2) throws Throwable {
        byte[] bytesDecodeFromFile = decodeFromFile(text);
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(text2));
                try {
                    bufferedOutputStream2.write(bytesDecodeFromFile);
                    try {
                        bufferedOutputStream2.close();
                    } catch (Exception unused) {
                    }
                } catch (IOException error11) {
                } catch (Throwable error2) {
                    error = error2;
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw error;
                }
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (IOException error12) {
            throw error12;
        }
    }

    public static byte[] decodeFromFile(String text) throws Throwable {
        b bVar = null;
        try {
            try {
                File file = new File(text);
                if (file.length() > 2147483647L) {
                    throw new IOException("File is too big for this convenience method (" + file.length() + " bytes).");
                }
                byte[] bytes6 = new byte[(int) file.length()];
                b bVar2 = new b(new BufferedInputStream(new FileInputStream(file)), 0);
                int index = 0;
                while (true) {
                    try {
                        int index12 = bVar2.read(bytes6, index, 4096);
                        if (index12 < 0) {
                            break;
                        }
                        index += index12;
                    } catch (IOException error11) {
                        throw error11;
                    } catch (Throwable error2) {
                        error = error2;
                        bVar = bVar2;
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw error;
                    }
                }
                byte[] bytes2 = new byte[index];
                System.arraycopy(bytes6, 0, bytes2, 0, index);
                try {
                    bVar2.close();
                } catch (Exception unused2) {
                }
                return bytes2;
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (IOException error12) {
            throw error12;
        }
    }

    public static void decodeToFile(String text, String text2) throws Throwable {
        c cVar = null;
        try {
            try {
                c cVar2 = new Base64FilterOutputStream(new FileOutputStream(text2), 0);
                try {
                    cVar2.write(text.getBytes("US-ASCII"));
                    try {
                        cVar2.close();
                    } catch (Exception unused) {
                    }
                } catch (IOException error11) {
                } catch (Throwable error2) {
                    error = error2;
                    cVar = cVar2;
                    if (cVar != null) {
                        try {
                            cVar.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw error;
                }
            } catch (IOException error12) {
                throw error12;
            }
        } catch (Throwable error3) {
            error = error3;
        }
    }

    public static Object decodeToObject(String text) throws IOException, ClassNotFoundException {
        return decodeToObject(text, 0, null);
    }

    public static void encode(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        byte[] bytes6 = new byte[3];
        byte[] bytes2 = new byte[4];
        while (byteBuffer.hasRemaining()) {
            int iMin = Math.min(3, byteBuffer.remaining());
            byteBuffer.get(bytes6, 0, iMin);
            encode3to4(bytes2, bytes6, iMin, 0);
            byteBuffer2.put(bytes2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] encode3to4(byte[] bytes6, int index, int index12, byte[] bytes2, int index13, int index14) {
        byte[] alphabet = getAlphabet(index14);
        int index15 = (index12 > 0 ? (bytes6[index] << 24) >>> 8 : 0) | (index12 > 1 ? (bytes6[index + 1] << 24) >>> 16 : 0) | (index12 > 2 ? (bytes6[index + 2] << 24) >>> 24 : 0);
        if (index12 == 1) {
            bytes2[index13] = alphabet[index15 >>> 18];
            bytes2[index13 + 1] = alphabet[(index15 >>> 12) & 63];
            bytes2[index13 + 2] = 61;
            bytes2[index13 + 3] = 61;
            return bytes2;
        }
        if (index12 == 2) {
            bytes2[index13] = alphabet[index15 >>> 18];
            bytes2[index13 + 1] = alphabet[(index15 >>> 12) & 63];
            bytes2[index13 + 2] = alphabet[(index15 >>> 6) & 63];
            bytes2[index13 + 3] = 61;
            return bytes2;
        }
        if (index12 != 3) {
            return bytes2;
        }
        bytes2[index13] = alphabet[index15 >>> 18];
        bytes2[index13 + 1] = alphabet[(index15 >>> 12) & 63];
        bytes2[index13 + 2] = alphabet[(index15 >>> 6) & 63];
        bytes2[index13 + 3] = alphabet[index15 & 63];
        return bytes2;
    }

    public static String encodeBytes(byte[] bytes6) {
        try {
            return encodeBytes(bytes6, 0, bytes6.length, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    public static byte[] encodeBytesToBytes(byte[] bytes6) {
        try {
            return encodeBytesToBytes(bytes6, 0, bytes6.length, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    public static void encodeFileToFile(String text, String text2) throws Throwable {
        String strEncodeFromFile = encodeFromFile(text);
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(text2));
                try {
                    bufferedOutputStream2.write(strEncodeFromFile.getBytes("US-ASCII"));
                    try {
                        bufferedOutputStream2.close();
                    } catch (Exception unused) {
                    }
                } catch (IOException error11) {
                } catch (Throwable error2) {
                    error = error2;
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw error;
                }
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (IOException error12) {
            throw error12;
        }
    }

    public static String encodeFromFile(String text) throws Throwable {
        b bVar = null;
        try {
            try {
                File file = new File(text);
                byte[] bytes6 = new byte[Math.max((int) ((file.length() * 1.4d) + 1.0d), 40)];
                b bVar2 = new b(new BufferedInputStream(new FileInputStream(file)), 1);
                int index = 0;
                while (true) {
                    try {
                        int index12 = bVar2.read(bytes6, index, 4096);
                        if (index12 < 0) {
                            break;
                        }
                        index += index12;
                    } catch (IOException error11) {
                        bVar = bVar2;
                        throw error11;
                    } catch (Throwable error2) {
                        error = error2;
                        bVar = bVar2;
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw error;
                    }
                }
                String text2 = new String(bytes6, 0, index, "US-ASCII");
                try {
                    bVar2.close();
                } catch (Exception unused2) {
                }
                return text2;
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (IOException error12) {
            throw error12;
        }
    }

    public static String encodeObject(Serializable serializable) throws IOException {
        return encodeObject(serializable, 0);
    }

    public static void encodeToFile(byte[] bytes6, String text) throws Throwable {
        if (bytes6 == null) {
            throw new NullPointerException("Data to encode was null.");
        }
        c cVar = null;
        try {
            try {
                c cVar2 = new Base64FilterOutputStream(new FileOutputStream(text), 1);
                try {
                    cVar2.write(bytes6);
                    try {
                        cVar2.close();
                    } catch (Exception unused) {
                    }
                } catch (IOException error11) {
                } catch (Throwable error2) {
                    error = error2;
                    cVar = cVar2;
                    if (cVar != null) {
                        try {
                            cVar.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw error;
                }
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (IOException error12) {
            throw error12;
        }
    }

    private static final byte[] getAlphabet(int index) {
        if ((index & 16) == 16) {
            return _URL_SAFE_ALPHABET;
        }
        return (index & 32) == 32 ? _ORDERED_ALPHABET : _STANDARD_ALPHABET;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] getDecodabet(int index) {
        if ((index & 16) == 16) {
            return _URL_SAFE_DECODABET;
        }
        return (index & 32) == 32 ? _ORDERED_DECODABET : _STANDARD_DECODABET;
    }

    /* JADX WARN: Code duplicated, block: B:103:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static byte[] decode(String text, int index) throws Throwable {
        byte[] bytes;
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream;
        if (text == null) {
            throw new NullPointerException("Input string was null.");
        }
        try {
            bytes = text.getBytes("US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            bytes = text.getBytes();
        }
        byte[] bytesDecode = decode(bytes, 0, bytes.length, index);
        boolean flag = (index & 4) != 0;
        if (bytesDecode != null && bytesDecode.length >= 4 && !flag && 35615 == ((bytesDecode[0] & 255) | ((bytesDecode[1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK))) {
            byte[] bytes6 = new byte[2048];
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byteArrayInputStream = new ByteArrayInputStream(bytesDecode);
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
                                error7 = error11;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                try {
                                    OKLog.e(TAG, error7);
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
                                    return bytesDecode;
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
                        bytesDecode = byteArrayOutputStream2.toByteArray();
                        try {
                            byteArrayOutputStream2.close();
                        } catch (Exception unused7) {
                        }
                        try {
                            gZIPInputStream.close();
                        } catch (Exception unused8) {
                        }
                    } catch (IOException error12) {
                        error7 = error12;
                        gZIPInputStream = null;
                    } catch (Throwable error4) {
                        error = error4;
                        gZIPInputStream = null;
                    }
                } catch (IOException error13) {
                    error7 = error13;
                    byteArrayInputStream = null;
                    gZIPInputStream = null;
                } catch (Throwable error5) {
                    error = error5;
                    byteArrayInputStream = null;
                    gZIPInputStream = null;
                }
            } catch (IOException error14) {
                error7 = error14;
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
        return bytesDecode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static Object decodeToObject(String text, int index, ClassLoader classLoader) throws Throwable {
        Object r11;
        byte[] bytesDecode = decode(text, index);
        ByteArrayInputStream byteArrayInputStream = null;
        objectInputStream = null;
        objectInputStream = null;
        ObjectInputStream objectInputStream = null;
        byteArrayInputStream = null;
        try {
            try {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bytesDecode);
                try {
                    objectInputStream = classLoader == null ? new ObjectInputStream(byteArrayInputStream2) : new Base64FilterInputStream(byteArrayInputStream2, classLoader);
                    Object object = objectInputStream.readObject();
                    try {
                        byteArrayInputStream2.close();
                    } catch (Exception unused) {
                    }
                    try {
                        objectInputStream.close();
                    } catch (Exception unused2) {
                    }
                    return object;
                } catch (IOException error11) {
                    throw error11;
                } catch (ClassNotFoundException error12) {
                    throw error12;
                } catch (Throwable error2) {
                    error = error2;
                    r11 = objectInputStream;
                    byteArrayInputStream = byteArrayInputStream2;
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (r11 == 0) {
                        throw error;
                    }
                    try {
                        r11.close();
                        throw error;
                    } catch (Exception unused4) {
                        throw error;
                    }
                }
            } catch (Throwable error3) {
                error = error3;
                r11 = classLoader;
            }
        } catch (IOException error13) {
            throw error13;
        } catch (ClassNotFoundException error14) {
            throw error14;
        } catch (Throwable error4) {
            error = error4;
            r11 = 0;
        }
    }

    public static void encode(ByteBuffer byteBuffer, CharBuffer charBuffer) {
        byte[] bytes6 = new byte[3];
        byte[] bytes2 = new byte[4];
        while (byteBuffer.hasRemaining()) {
            int iMin = Math.min(3, byteBuffer.remaining());
            byteBuffer.get(bytes6, 0, iMin);
            encode3to4(bytes2, bytes6, iMin, 0);
            for (int index = 0; index < 4; index++) {
                charBuffer.put((char) (bytes2[index] & 255));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] encode3to4(byte[] bytes6, byte[] bytes2, int index, int index12) {
        encode3to4(bytes2, 0, index, bytes6, 0, index12);
        return bytes6;
    }

    public static String encodeBytes(byte[] bytes6, int index) throws IOException {
        return encodeBytes(bytes6, 0, bytes6.length, index);
    }

    public static byte[] encodeBytesToBytes(byte[] bytes6, int index, int index12, int index13) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        c cVar;
        GZIPOutputStream gZIPOutputStream;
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
            throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", Integer.valueOf(index), Integer.valueOf(index12), Integer.valueOf(bytes6.length)));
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
                encode3to4(bytes6, index17 + index, 3, bytes2, index18, index13);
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
                encode3to4(bytes6, index24 + index, index12 - index24, bytes4, index18, index13);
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
        GZIPOutputStream gZIPOutputStream2 = null;
        gZIPOutputStream2 = null;
        gZIPOutputStream2 = null;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                cVar = new Base64FilterOutputStream(byteArrayOutputStream, index13 | 1);
                try {
                    gZIPOutputStream = new GZIPOutputStream(cVar);
                    try {
                        gZIPOutputStream.write(bytes6, index, index12);
                        gZIPOutputStream.close();
                        try {
                            gZIPOutputStream.close();
                        } catch (Exception unused) {
                        }
                        try {
                            cVar.close();
                        } catch (Exception unused2) {
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused3) {
                        }
                        return byteArrayOutputStream.toByteArray();
                    } catch (IOException error11) {
                        error7 = error11;
                        byteArrayOutputStream2 = byteArrayOutputStream;
                        try {
                            throw error7;
                        } catch (Throwable error2) {
                            error = error2;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            gZIPOutputStream2 = gZIPOutputStream;
                            try {
                                gZIPOutputStream2.close();
                            } catch (Exception unused4) {
                            }
                            try {
                                cVar.close();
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
                        cVar.close();
                        byteArrayOutputStream.close();
                        throw error;
                    }
                } catch (IOException error12) {
                    error7 = error12;
                    gZIPOutputStream = null;
                }
            } catch (IOException error13) {
                error7 = error13;
                cVar = null;
                gZIPOutputStream = null;
            } catch (Throwable error4) {
                error = error4;
                cVar = null;
            }
        } catch (IOException error14) {
            error7 = error14;
            cVar = null;
            gZIPOutputStream = null;
        } catch (Throwable error5) {
            error = error5;
            byteArrayOutputStream = null;
            cVar = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[SYNTHETIC] */
    public static String encodeObject(Serializable serializable, int index) throws Throwable {
        OutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        c cVar;
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        ObjectOutputStream objectOutputStream2;
        if (serializable == null) {
            throw new NullPointerException("Cannot serialize a null object.");
        }
        ObjectOutputStream objectOutputStream3 = null;
        objectOutputStream3 = null;
        objectOutputStream3 = null;
        objectOutputStream3 = null;
        objectOutputStream3 = null;
        cVar = null;
        objectOutputStream3 = null;
        c cVar2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                cVar = new Base64FilterOutputStream(byteArrayOutputStream, index | 1);
                try {
                    if ((index & 2) != 0) {
                        gZIPOutputStream = new GZIPOutputStream(cVar);
                        try {
                            objectOutputStream3 = new ObjectOutputStream(gZIPOutputStream);
                            gZIPOutputStream = gZIPOutputStream;
                        } catch (IOException error11) {
                            error7 = error11;
                            objectOutputStream = objectOutputStream3;
                            cVar2 = cVar;
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            gZIPOutputStream = gZIPOutputStream;
                            try {
                                throw error7;
                            } catch (Throwable error2) {
                                error = error2;
                                ByteArrayOutputStream byteArrayOutputStream3 = byteArrayOutputStream2;
                                cVar = cVar2;
                                objectOutputStream3 = objectOutputStream;
                                byteArrayOutputStream = byteArrayOutputStream3;
                                if (objectOutputStream3 != null) {
                                    try {
                                        objectOutputStream3.close();
                                    } catch (Exception unused) {
                                    }
                                }
                                if (gZIPOutputStream != null) {
                                    try {
                                        gZIPOutputStream.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                if (cVar != null) {
                                    try {
                                        cVar.close();
                                    } catch (Exception unused3) {
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    throw error;
                                }
                                try {
                                    byteArrayOutputStream.close();
                                    throw error;
                                } catch (Exception unused4) {
                                    throw error;
                                }
                            }
                        } catch (Throwable error3) {
                            error = error3;
                            if (objectOutputStream3 != null) {
                                objectOutputStream3.close();
                            }
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                            if (cVar != null) {
                                cVar.close();
                            }
                            if (byteArrayOutputStream != null) {
                                throw error;
                            }
                            byteArrayOutputStream.close();
                            throw error;
                        }
                    } else {
                        objectOutputStream3 = new ObjectOutputStream(cVar);
                        gZIPOutputStream = null;
                    }
                    objectOutputStream3.writeObject(serializable);
                    try {
                        objectOutputStream3.close();
                    } catch (Exception unused5) {
                    }
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Exception unused6) {
                        }
                    }
                    try {
                        cVar.close();
                    } catch (Exception unused7) {
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused8) {
                    }
                    try {
                        return new String(byteArrayOutputStream.toByteArray(), "US-ASCII");
                    } catch (UnsupportedEncodingException unused9) {
                        return new String(byteArrayOutputStream.toByteArray());
                    }
                } catch (IOException error12) {
                    error7 = error12;
                    objectOutputStream2 = objectOutputStream3;
                    cVar2 = cVar;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    objectOutputStream = objectOutputStream2;
                    gZIPOutputStream = objectOutputStream2;
                    throw error7;
                } catch (Throwable error4) {
                    error = error4;
                    gZIPOutputStream = objectOutputStream3;
                }
            } catch (IOException error13) {
                error7 = error13;
                objectOutputStream2 = null;
            } catch (Throwable error5) {
                error = error5;
                gZIPOutputStream = null;
                cVar = null;
            }
        } catch (IOException error14) {
            error7 = error14;
            gZIPOutputStream = null;
            objectOutputStream = null;
            byteArrayOutputStream2 = null;
        } catch (Throwable error6) {
            error = error6;
            gZIPOutputStream = null;
            byteArrayOutputStream = null;
            cVar = null;
        }
    }

    public static byte[] decode(byte[] bytes6) throws IOException {
        return decode(bytes6, 0, bytes6.length, 0);
    }

    public static String encodeBytes(byte[] bytes6, int index, int index12) {
        try {
            return encodeBytes(bytes6, index, index12, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    public static byte[] decode(byte[] bytes6, int index, int index12, int index13) throws IOException {
        int index14;
        if (bytes6 == null) {
            throw new NullPointerException("Cannot decode null source array.");
        }
        if (index < 0 || (index14 = index + index12) > bytes6.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and process %d bytes.", Integer.valueOf(bytes6.length), Integer.valueOf(index), Integer.valueOf(index12)));
        }
        if (index12 == 0) {
            return new byte[0];
        }
        if (index12 < 4) {
            throw new IllegalArgumentException("Base64-encoded string must have at least four characters, but length specified was " + index12);
        }
        byte[] decodabet = getDecodabet(index13);
        byte[] bytes2 = new byte[(index12 * 3) / 4];
        byte[] bytes3 = new byte[4];
        int index15 = 0;
        int iDecode4to3 = 0;
        while (index < index14) {
            byte b11 = bytes6[index];
            byte b12 = decodabet[b11 & 255];
            if (b12 < -5) {
                throw new IOException(String.format("Bad Base64 input character decimal %d in array position %d", Integer.valueOf(bytes6[index] & 255), Integer.valueOf(index)));
            }
            if (b12 >= -1) {
                int index16 = index15 + 1;
                bytes3[index15] = b11;
                if (index16 > 3) {
                    iDecode4to3 += decode4to3(bytes3, 0, bytes2, iDecode4to3, index13);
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
        byte[] bytes4 = new byte[iDecode4to3];
        System.arraycopy(bytes2, 0, bytes4, 0, iDecode4to3);
        return bytes4;
    }

    public static String encodeBytes(byte[] bytes6, int index, int index12, int index13) throws Throwable {
        byte[] bytesEncodeBytesToBytes = encodeBytesToBytes(bytes6, index, index12, index13);
        try {
            return new String(bytesEncodeBytesToBytes, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(bytesEncodeBytesToBytes);
        }
    }
}
