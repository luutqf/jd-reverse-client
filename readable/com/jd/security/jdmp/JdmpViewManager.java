package com.jd.security.jdmp;

import android.content.Context;
import android.os.Build;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import com.taro.core.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jd/security/jdmp/VM.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>Init</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>ReadResource</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>computeMD5</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>logReady</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>register</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>reportException</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>saveException</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>Init</code></td><td>4</td></tr>
 * <tr><td>10</td><td>public</td><td><code>Init</code></td><td>6</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JdmpViewManager {

    /* JADX INFO: renamed from: JdmpMessageCallback, reason: collision with root package name */
    public static final /* synthetic */ int intField = 0;
    static boolean library_init = false;
    static HashMap<String, JdmpByteMessage> maps = new HashMap<>(0);
    static ArrayList<JdmpStringPair> exceptionList = new ArrayList<>();

    public static void Init(final Context context, String text, String text2) throws Exception {
        try {
            Init(context, text, text2, String.format("res://jdmp/%s.json", text));
        } catch (Exception error11) {
            saveException(error11);
            new Thread(new Runnable() { // from class: com.jd.security.jdmp.c
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    VM.reportException(error11, context);
                }
            }).start();
            throw error11;
        }
    }

    public static byte[] ReadResource(String text) throws Exception {
        JdmpByteMessage gVar = maps.get(text);
        if (gVar != null) {
            return gVar.field23365;
        }
        throw new Exception(String.format("VM(%s) not init", text));
    }

    public static String computeMD5(byte[] bytes) throws Exception {
        byte[] bytesDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(bytes);
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bytesDigest) {
            sb2.append(String.format("%02X", Byte.valueOf(b11)));
        }
        return sb2.toString();
    }

    public static void logReady(JdmpMessageCallback aVar) {
        for (JdmpStringPair hVar : exceptionList) {
            aVar.a(hVar.field23366, hVar.field23367);
        }
    }

    public static native void register(String text, int index);

    public static void reportException(Exception exc, Context context) throws Throwable {
        String text = "";
        for (StackTraceElement stackTraceElement : exc.getStackTrace()) {
            text = text + stackTraceElement.toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE;
        }
        String deviceManufacture = BaseInfoForThird.getDeviceManufacture("com/jd/security/jdmp/VM.reportException");
        String text2 = Build.VERSION.RELEASE;
        int index = Build.VERSION.SDK_INT;
        JSONObject json2 = new JSONObject();
        try {
            json2.put("manufacturer", deviceManufacture);
            json2.put("systemVersion", text2);
            json2.put("sdkVersion", "" + index);
            json2.put("name", exc.getClass().getSimpleName());
            json2.put("message", exc.getMessage());
            json2.put("StackTrace", text);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
        JdmpAlertReporter.a(json2.toString(), context);
    }

    public static void saveException(Exception exc) {
        String text = (("Exception name: " + exc.getClass().getSimpleName() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE) + "Exception message: " + exc.getMessage() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE) + "Exception StackTrace: \n";
        for (StackTraceElement stackTraceElement : exc.getStackTrace()) {
            text = text + stackTraceElement.toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE;
        }
        exceptionList.add(new JdmpStringPair("0", text));
    }

    public static synchronized void Init(Context context, String text, String text2, String text3) throws Exception {
        byte[] bytes;
        try {
            if (maps.containsKey(text)) {
                return;
            }
            JSONObject json2 = new JSONObject(new String(JdmpEncryptor.getCByContext(context, text3)));
            if (text2 == null || text2.length() == 0) {
                String string = json2.getString("bdex");
                String string2 = json2.getString("jdex");
                String string3 = json2.getString("bdex_md5");
                String string4 = json2.getString("jdex_md5");
                byte[] bytesC = JdmpEncryptor.getCByContext(context, string);
                if (!computeMD5(bytesC).equals(string3)) {
                    throw new Exception(String.format("%s bdex file has been modified, new file length is %d", text, Integer.valueOf(bytesC.length)));
                }
                byte[] bytesC2 = JdmpEncryptor.getCByContext(context, string2);
                if (!computeMD5(bytesC2).equals(string4)) {
                    throw new Exception(String.format("%s jdex file has been modified, new file length is %d", text, Integer.valueOf(bytesC2.length)));
                }
                if (!library_init) {
                    System.loadLibrary("jdmp");
                    library_init = true;
                }
                JdmpEncryptor.getJByContext(context, text + ".b", JdmpEncryptor.a(bytesC, "0fa4bfec900bc478891f837696c029eb"));
                bytes = bytesC2;
            } else {
                String string5 = json2.getString("edex");
                String string6 = json2.getString("edex_md5");
                byte[] bytesC3 = JdmpEncryptor.getCByContext(context, string5);
                if (!computeMD5(bytesC3).equals(string6)) {
                    throw new Exception(String.format("%s edex file has been modified, new file length is %d", text, Integer.valueOf(bytesC3.length)));
                }
                JdmpEncryptor.getJByContext(context, text + ".e", JdmpEncryptor.a(bytesC3, text2));
                bytes = null;
            }
            maps.put(text, new JdmpByteMessage(text, bytes));
        } catch (Throwable error2) {
            throw error2;
        }
    }

    public static synchronized void Init(Context context, String text, String text2, String text3, byte[] bytes, byte[] bytes2) throws Exception {
        try {
            if (bytes == null) {
                throw new Exception(String.format("%s bdex bytes is null", text));
            }
            if (bytes2 == null) {
                throw new Exception(String.format("%s jdex bytes is null", text));
            }
            if (maps.containsKey(text)) {
                return;
            }
            if (!computeMD5(bytes).equals(text2)) {
                throw new Exception(String.format("%s bdex file has been modified, new file length is %d", text, Integer.valueOf(bytes.length)));
            }
            if (!computeMD5(bytes2).equals(text3)) {
                throw new Exception(String.format("%s jdex file has been modified, new file length is %d", text, Integer.valueOf(bytes2.length)));
            }
            if (!library_init) {
                System.loadLibrary("jdmp");
                library_init = true;
            }
            JdmpEncryptor.getJByContext(context, text + ".b", JdmpEncryptor.a(bytes, "0fa4bfec900bc478891f837696c029eb"));
            maps.put(text, new JdmpByteMessage(text, bytes2));
        } catch (Throwable error2) {
            throw error2;
        }
    }
}
