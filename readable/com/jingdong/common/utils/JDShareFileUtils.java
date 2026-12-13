package com.jingdong.common.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.oklog.OKLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/**
 * 逆向注释：`com/jingdong/common/utils/JDShareFileUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>encodeBase64File</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>fileIsExists</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDataDiskFreeSize</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDirSize</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getMD5</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getRealFilePathOfUri</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>renameFile</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>saveToFile</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDShareFileUtils {
    private static final String TAG = "FileUtils";

    public static String encodeBase64File(String text2) throws Throwable {
        byte[] bytes = new byte[0];
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(new File(text2));
                    try {
                        bytes = new byte[fileInputStream2.available()];
                        fileInputStream2.read(bytes);
                        fileInputStream2.close();
                    } catch (IOException error11) {
                        error6 = error11;
                        fileInputStream = fileInputStream2;
                        OKLog.e(TAG, error6);
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return Base64.encodeToString(bytes, 0);
                    } catch (Throwable error2) {
                        error = error2;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException error12) {
                                OKLog.e(TAG, error12);
                            }
                        }
                        throw error;
                    }
                } catch (IOException error13) {
                    error6 = error13;
                }
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (IOException error14) {
            OKLog.e(TAG, error14);
        }
        return Base64.encodeToString(bytes, 0);
    }

    public static boolean fileIsExists(String text2) {
        if (OKLog.D) {
            OKLog.d(TAG, "apkpath -->> " + text2);
        }
        return new File(text2).exists();
    }

    public static long getDataDiskFreeSize(boolean flag) {
        long blockSize;
        long availableBlocks;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        try {
            if (flag) {
                blockSize = statFs.getBlockSizeLong();
                availableBlocks = statFs.getAvailableBlocksLong();
            } else {
                blockSize = statFs.getBlockSize();
                availableBlocks = statFs.getAvailableBlocks();
            }
            return ((((blockSize * 2) / 1024) * availableBlocks) / 2) / 1024;
        } catch (Throwable error2) {
            OKLog.e(TAG, error2);
            return -1L;
        }
    }

    public static double getDirSize(File file) {
        double dirSize = HourlyGoAddressHelper.ADDRESS_INVALID;
        if (file != null && file.exists()) {
            if (!file.isDirectory()) {
                return (file.length() / 1024.0d) / 1024.0d;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return HourlyGoAddressHelper.ADDRESS_INVALID;
            }
            for (File file2 : fileArrListFiles) {
                dirSize += getDirSize(file2);
            }
        }
        return dirSize;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public static String getMD5(String text2) throws Throwable {
        FileInputStream fileInputStream;
        Object r11 = 0;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                File file = new File(text2);
                if (!file.exists() || !file.isFile()) {
                    return null;
                }
                fileInputStream = new FileInputStream(file);
                try {
                    messageDigest.update(fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length()));
                    byte[] bytesDigest = messageDigest.digest();
                    StringBuilder sb2 = new StringBuilder(bytesDigest.length * 2);
                    for (byte b11 : bytesDigest) {
                        sb2.append("0123456789abcdef".charAt((b11 >> 4) & 15));
                        sb2.append("0123456789abcdef".charAt(b11 & 15));
                    }
                    String string = sb2.toString();
                    try {
                        fileInputStream.close();
                    } catch (Exception error11) {
                        OKLog.e(TAG, error11);
                    }
                    return string;
                } catch (FileNotFoundException error12) {
                    error6 = error12;
                } catch (IOException unused) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception error13) {
                            OKLog.e(TAG, error13);
                        }
                    }
                    return null;
                } catch (NoSuchAlgorithmException error14) {
                    error6 = error14;
                    OKLog.e(TAG, error6);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception error15) {
                            OKLog.e(TAG, error15);
                        }
                    }
                    return null;
                }
            } catch (Throwable error2) {
                error = error2;
                r11 = text2;
                if (r11 != 0) {
                    try {
                        r11.close();
                    } catch (Exception error16) {
                        OKLog.e(TAG, error16);
                    }
                }
                throw error;
            }
        } catch (FileNotFoundException error17) {
            error6 = error17;
            fileInputStream = null;
        } catch (IOException unused2) {
            fileInputStream = null;
        } catch (NoSuchAlgorithmException error18) {
            error6 = error18;
            fileInputStream = null;
        } catch (Throwable error3) {
            error = error3;
            if (r11 != 0) {
                r11.close();
            }
            throw error;
        }
        OKLog.e(TAG, error6);
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (Exception error19) {
                OKLog.e(TAG, error19);
            }
        }
        return null;
    }

    public static String getRealFilePathOfUri(Context context, Uri uri) {
        Cursor cursorQuery;
        int columnIndex;
        String string = null;
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (scheme == null || "file".equals(scheme)) {
            return uri.getPath();
        }
        if (!"content".equals(scheme) || (cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null)) == null) {
            return null;
        }
        if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_data")) > -1) {
            string = cursorQuery.getString(columnIndex);
        }
        cursorQuery.close();
        return string;
    }

    public static String renameFile(String text2, String text22) {
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            return null;
        }
        File file = new File(text2);
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        File file2 = new File(file.getParent() + File.separator + text22);
        if (file2.exists() && file2.isFile()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[SYNTHETIC] */
    public static boolean saveToFile(String text2, String text22) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        byte[] bytes = new byte[1024];
        FileInputStream fileInputStream2 = null;
        File file = null;
        try {
            try {
                File file2 = new File(text2);
                try {
                    File parentFile = file2.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    FileInputStream fileInputStream3 = new FileInputStream(new File(text22));
                    try {
                        fileOutputStream = new FileOutputStream(file2);
                        while (true) {
                            try {
                                int index = fileInputStream3.read(bytes);
                                if (index < 0) {
                                    break;
                                }
                                fileOutputStream.write(bytes, 0, index);
                            } catch (Exception error11) {
                                file = file2;
                                fileInputStream = fileInputStream3;
                                error6 = error11;
                                fileOutputStream2 = fileOutputStream;
                                try {
                                    OKLog.e(TAG, error6);
                                    if (file != null) {
                                        file.delete();
                                    }
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (Exception unused) {
                                        }
                                    }
                                    if (fileOutputStream2 == null) {
                                        return false;
                                    }
                                    try {
                                        fileOutputStream2.close();
                                        return false;
                                    } catch (Exception unused2) {
                                        return false;
                                    }
                                } catch (Throwable error2) {
                                    error = error2;
                                    fileInputStream2 = fileInputStream;
                                    fileOutputStream = fileOutputStream2;
                                    if (fileInputStream2 != null) {
                                        try {
                                            fileInputStream2.close();
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    if (fileOutputStream != null) {
                                        throw error;
                                    }
                                    try {
                                        fileOutputStream.close();
                                        throw error;
                                    } catch (Exception unused4) {
                                        throw error;
                                    }
                                }
                            } catch (Throwable error3) {
                                fileInputStream2 = fileInputStream3;
                                error = error3;
                                if (fileInputStream2 != null) {
                                    fileInputStream2.close();
                                }
                                if (fileOutputStream != null) {
                                    throw error;
                                }
                                fileOutputStream.close();
                                throw error;
                            }
                        }
                        fileOutputStream.flush();
                        try {
                            fileInputStream3.close();
                        } catch (Exception unused5) {
                        }
                        try {
                            fileOutputStream.close();
                        } catch (Exception unused6) {
                        }
                        return true;
                    } catch (Exception error12) {
                        fileOutputStream2 = null;
                        file = file2;
                        fileInputStream = fileInputStream3;
                        error6 = error12;
                    } catch (Throwable error4) {
                        fileInputStream2 = fileInputStream3;
                        error = error4;
                        fileOutputStream = null;
                    }
                } catch (Exception error13) {
                    error6 = error13;
                    fileInputStream = null;
                    fileOutputStream2 = null;
                    file = file2;
                }
            } catch (Exception error14) {
                error6 = error14;
                fileInputStream = null;
                fileOutputStream2 = null;
            }
        } catch (Throwable error5) {
            error = error5;
            fileOutputStream = null;
        }
    }
}
