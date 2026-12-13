package com.jd.security.jdmp;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.sdk.baseinfo.BaseInfo;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/**
 * 逆向注释：`com/jd/security/jdmp/f.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>JdmpMessageCallback</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>c</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>e</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>f</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>JdmpStringPair</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>XxTeaCipher</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>j</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JdmpEncryptor {

    /* JADX INFO: renamed from: JdmpMessageCallback, reason: collision with root package name */
    static ZipFile field23363;

    public static byte[] JdmpMessageCallback(byte[] bytes, String text) throws Exception {
        byte[] bytesF = getFByString(text);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(getFByString(text + ".iv"));
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytesF, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bytes);
    }

    static Object JdmpAlertReporter(Class<?> cls, DexFile dexFile, File file) throws Exception {
        try {
            try {
                try {
                    return cls.getConstructor(DexFile.class, File.class).newInstance(dexFile, null);
                } catch (Exception unused) {
                    Constructor<?> constructor = cls.getConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
                    return Build.VERSION.SDK_INT <= 21 ? constructor.newInstance(file, Boolean.FALSE, null, dexFile) : constructor.newInstance(null, Boolean.FALSE, null, dexFile);
                }
            } catch (Exception unused2) {
                throw new Exception("unable find constructor");
            }
        } catch (Exception unused3) {
            return cls.getConstructor(DexFile.class).newInstance(dexFile);
        }
    }

    public static byte[] getCByContext(Context context, String text) throws Exception {
        if (text.startsWith("res://")) {
            return XxTeaCipher(context, text.substring(6));
        }
        if (text.startsWith("base64://")) {
            return Base64.getDecoder().decode(text.substring(9));
        }
        if (text.startsWith(TNConstants.FILE_SCHEME)) {
            return JdmpStringPair(new File(text.substring(7)));
        }
        throw new Exception("unknown url scheme");
    }

    static InputStream d(Context context, String text) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(text);
            if (inputStreamOpen != null) {
                return inputStreamOpen;
            }
        } catch (IOException unused) {
        }
        ClassLoader classLoader = floatValue.class.getClassLoader();
        if (classLoader != null) {
            InputStream resourceAsStream = classLoader.getResourceAsStream("assets/" + text);
            if (resourceAsStream != null) {
                return resourceAsStream;
            }
        }
        try {
            if (field23363 == null) {
                field23363 = new ZipFile(context.getPackageResourcePath());
            }
            return field23363.getInputStream(new ZipEntry("assets/" + text));
        } catch (Exception unused2) {
            return null;
        }
    }

    @TargetApi(19)
    private static String getEByContext(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            return (String) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null).invoke(null, null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : BaseInfo.getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "unknown_process";
        }
    }

    public static byte[] getFByString(String text) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(text.getBytes());
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException error11) {
            error11.printStackTrace();
            return null;
        }
    }

    static String JdmpByteMessage(File file, File file2) {
        return new File(file2, file.getName() + ".odex").getPath();
    }

    private static byte[] JdmpStringPair(File file) throws IOException {
        int length = (int) file.length();
        byte[] bytes = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(file);
        int index = 0;
        while (index < length) {
            try {
                int index12 = fileInputStream.read(bytes, index, length - index);
                if (index12 < 0) {
                    break;
                }
                index += index12;
            } catch (Throwable error2) {
                try {
                    fileInputStream.close();
                } catch (Throwable error3) {
                    error2.addSuppressed(error3);
                }
                throw error2;
            }
        }
        if (index >= length) {
            fileInputStream.close();
            return bytes;
        }
        throw new IOException("read fail: " + file.getName());
    }

    public static byte[] XxTeaCipher(Context context, String text) throws Exception {
        int index = 0;
        InputStream inputStreamD = d(context, text);
        if (inputStreamD == null) {
            throw new Exception(String.format("%s file not found", text));
        }
        int iAvailable = inputStreamD.available();
        byte[] bytes = new byte[iAvailable];
        while (index != iAvailable) {
            int index12 = inputStreamD.read(bytes, index, iAvailable - index);
            if (index12 < 0) {
                break;
            }
            index += index12;
        }
        inputStreamD.close();
        if (index == iAvailable) {
            return bytes;
        }
        throw new Exception("file read fail" + index + "!=" + iAvailable);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00d5 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0006, B:5:0x0025, B:7:0x0031, B:10:0x0039, B:12:0x004b, B:14:0x0071, B:15:0x0074, B:17:0x0090, B:19:0x009f, B:22:0x00a8, B:24:0x00ac, B:30:0x00e0, B:32:0x00fc, B:33:0x00fe, B:27:0x00b6, B:28:0x00d4, B:29:0x00d5, B:34:0x0110, B:36:0x011c, B:37:0x011e), top: B:42:0x0006 }] */
    public static synchronized void getJByContext(Context context, String text, byte[] bytes) throws Exception {
        try {
            ClassLoader classLoader = context.getClassLoader();
            classLoader.getClass().toString();
            Class<?> cls = Class.forName("dalvik.system.DexPathList");
            Class<?> cls2 = Class.forName("dalvik.system.DexPathList$Element");
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            while (!classLoader.getClass().equals(PathClassLoader.class)) {
                classLoader = classLoader.getParent();
            }
            declaredField.setAccessible(true);
            Field declaredField2 = cls.getDeclaredField("dexElements");
            declaredField2.setAccessible(true);
            if (Build.VERSION.SDK_INT < 26) {
                File file = new File(new File(context.getCacheDir(), "jdmp_cache"), String.valueOf(Math.abs(getEByContext(context).hashCode())));
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, text + ".dex");
                if (file2.exists()) {
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    int length = (int) file2.length();
                    byte[] bytes2 = new byte[length];
                    int index = 0;
                    while (index != length) {
                        int index12 = fileInputStream.read(bytes2, index, length - index);
                        if (index12 < 0) {
                            break;
                        } else {
                            index += index12;
                        }
                    }
                    if (index != length) {
                        throw new Exception("file read fail" + index + "!=" + length);
                    }
                    fileInputStream.close();
                    if (!Arrays.equals(bytes2, bytes)) {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        fileOutputStream.write(bytes);
                        fileOutputStream.close();
                    }
                } else {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                    fileOutputStream2.write(bytes);
                    fileOutputStream2.close();
                }
                Object objB = JdmpAlertReporter(cls2, DexFile.loadDex(file2.getAbsolutePath(), JdmpByteMessage(file2, file), 0), file2);
                Object obj = declaredField.get(classLoader);
                Object[] objArr = (Object[]) declaredField2.get(obj);
                if (objArr == null) {
                    objArr = new Object[0];
                }
                Object[] objArr2 = (Object[]) Array.newInstance(cls2, objArr.length + 1);
                System.arraycopy(objArr, 0, objArr2, 1, objArr.length);
                objArr2[0] = objB;
                declaredField2.set(obj, objArr2);
            } else {
                Object obj2 = declaredField.get(classLoader);
                Object[] objArr3 = (Object[]) declaredField2.get(obj2);
                if (objArr3 == null) {
                    objArr3 = new Object[0];
                }
                Method declaredMethod = cls.getDeclaredMethod("makeInMemoryDexElements", ByteBuffer[].class, List.class);
                declaredMethod.setAccessible(true);
                Object[] objArr4 = (Object[]) declaredMethod.invoke(null, new ByteBuffer[]{ByteBuffer.wrap(bytes)}, new ArrayList());
                Object[] objArr5 = (Object[]) Array.newInstance(cls2, objArr3.length + 1);
                System.arraycopy(objArr3, 0, objArr5, 1, objArr3.length);
                objArr5[0] = objArr4[0];
                declaredField2.set(obj2, objArr5);
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }
}
