package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.HttpUrl;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/GatewaySignatureHelper.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>HMACSHA256</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>byte2hex</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>signature</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>signature2</code></td><td>5</td></tr>
 * <tr><td>5</td><td>public</td><td><code>signature3</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>strToByteArray</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class GatewaySignatureHelper {
    public static final String TAG = "GatewaySignatureHelper";

    private static String HMACSHA256(byte[] bytes, byte[] bytes2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes2, "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKeySpec);
            return byte2hex(mac.doFinal(bytes));
        } catch (InvalidKeyException | NoSuchAlgorithmException error11) {
            error11.printStackTrace();
            return null;
        }
    }

    public static String byte2hex(byte[] bytes) {
        StringBuilder sb2 = new StringBuilder();
        for (int index = 0; bytes != null && index < bytes.length; index++) {
            String hexString = Integer.toHexString(bytes[index] & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString().toLowerCase();
    }

    public static String signature(String text2, String text22, String text3) {
        if (TextUtils.isEmpty(text2)) {
            return text2;
        }
        HttpUrl httpUrl = HttpUrl.parse(text2);
        if (httpUrl != null) {
            Set<String> setQueryParameterNames = httpUrl.queryParameterNames();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(setQueryParameterNames);
            if (!TextUtils.isEmpty(text22) && !setQueryParameterNames.contains("body")) {
                linkedHashSet.add("body");
            }
            if (linkedHashSet.size() > 0) {
                TreeSet treeSet = new TreeSet();
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    treeSet.add((String) it.next());
                }
                StringBuffer stringBuffer = new StringBuffer();
                Iterator it2 = treeSet.iterator();
                while (it2.hasNext()) {
                    String string = it2.next().toString();
                    String strQueryParameter = httpUrl.queryParameter(string);
                    if (TextUtils.equals(string, "body") && TextUtils.isEmpty(strQueryParameter) && !TextUtils.isEmpty(text22)) {
                        strQueryParameter = text22;
                    }
                    if (OKLog.D) {
                        OKLog.d(TAG, "sorted key : " + string + ", value : " + strQueryParameter);
                    }
                    if (!TextUtils.isEmpty(strQueryParameter)) {
                        stringBuffer.append(strQueryParameter);
                        stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
                    }
                }
                String string2 = stringBuffer.toString();
                if (string2.endsWith(ContainerUtils.FIELD_DELIMITER) && string2.length() > 1) {
                    string2 = string2.substring(0, string2.length() - 1);
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "raw signature param str : " + string2);
                }
                text2 = text2 + String.format("&sign=%s", HMACSHA256(strToByteArray(string2), strToByteArray(text3)));
                if (OKLog.D) {
                    OKLog.d(TAG, "url after sign : " + text2);
                }
            }
        }
        return text2;
    }

    public static String signature2(String text2, String text22, String text3, Map<String, String> map) {
        if (TextUtils.isEmpty(text2)) {
            return text2;
        }
        HttpUrl httpUrl = HttpUrl.parse(text2);
        if (httpUrl == null) {
            return "";
        }
        Set<String> setQueryParameterNames = httpUrl.queryParameterNames();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(setQueryParameterNames);
        if (!TextUtils.isEmpty(text22) && !setQueryParameterNames.contains("body")) {
            linkedHashSet.add("body");
        }
        if (map != null && !map.isEmpty()) {
            for (String text4 : map.keySet()) {
                String text5 = map.get(text4);
                if (!TextUtils.isEmpty(text4) && !TextUtils.isEmpty(text5)) {
                    linkedHashSet.add(text4);
                }
            }
        }
        if (linkedHashSet.size() <= 0) {
            return "";
        }
        TreeSet treeSet = new TreeSet();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            treeSet.add((String) it.next());
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it2 = treeSet.iterator();
        while (it2.hasNext()) {
            String string = it2.next().toString();
            String strQueryParameter = httpUrl.queryParameter(string);
            if (TextUtils.equals(string, "body") && TextUtils.isEmpty(strQueryParameter) && !TextUtils.isEmpty(text22)) {
                strQueryParameter = text22;
            }
            if (map != null && map.containsKey(string)) {
                strQueryParameter = map.get(string);
            }
            if (OKLog.D) {
                OKLog.d(TAG, "sorted key : " + string + ", value : " + strQueryParameter);
            }
            if (!TextUtils.isEmpty(strQueryParameter)) {
                stringBuffer.append(strQueryParameter);
                stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
            }
        }
        String string2 = stringBuffer.toString();
        if (string2.endsWith(ContainerUtils.FIELD_DELIMITER) && string2.length() > 1) {
            string2 = string2.substring(0, string2.length() - 1);
        }
        if (OKLog.D) {
            OKLog.d(TAG, "raw signature param str : " + string2);
        }
        String text6 = String.format("&sign=%s", HMACSHA256(strToByteArray(string2), strToByteArray(text3)));
        if (OKLog.D) {
            OKLog.d(TAG, "sign result : " + text6);
        }
        return text6;
    }

    public static String signature3(String text2, String text22, String text3) {
        if (TextUtils.isEmpty(text2)) {
            return text2;
        }
        HttpUrl httpUrl = HttpUrl.parse(text2);
        if (httpUrl == null) {
            return "";
        }
        Set<String> setQueryParameterNames = httpUrl.queryParameterNames();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(setQueryParameterNames);
        if (!TextUtils.isEmpty(text22) && !setQueryParameterNames.contains("body")) {
            linkedHashSet.add("body");
        }
        if (linkedHashSet.size() <= 0) {
            return "";
        }
        TreeSet treeSet = new TreeSet();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            treeSet.add((String) it.next());
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it2 = treeSet.iterator();
        while (it2.hasNext()) {
            String string = it2.next().toString();
            String strQueryParameter = httpUrl.queryParameter(string);
            if (TextUtils.equals(string, "body") && TextUtils.isEmpty(strQueryParameter) && !TextUtils.isEmpty(text22)) {
                strQueryParameter = text22;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "sorted key : " + string + ", value : " + strQueryParameter);
            }
            if (!TextUtils.isEmpty(strQueryParameter)) {
                stringBuffer.append(strQueryParameter);
                stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
            }
        }
        String string2 = stringBuffer.toString();
        if (string2.endsWith(ContainerUtils.FIELD_DELIMITER) && string2.length() > 1) {
            string2 = string2.substring(0, string2.length() - 1);
        }
        if (OKLog.D) {
            OKLog.d(TAG, "raw signature param str : " + string2);
        }
        String strHMACSHA256 = HMACSHA256(strToByteArray(string2), strToByteArray(text3));
        if (OKLog.D) {
            OKLog.d(TAG, "sign result : " + strHMACSHA256);
        }
        return strHMACSHA256;
    }

    public static byte[] strToByteArray(String text2) {
        if (text2 == null) {
            return null;
        }
        return text2.getBytes();
    }
}
