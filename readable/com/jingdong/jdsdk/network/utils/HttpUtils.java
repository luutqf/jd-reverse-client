package com.jingdong.jdsdk.network.utils;

import android.text.TextUtils;
import com.android.volley.utils.UrlUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.jdsdk.network.toolbox.HttpConstant;
import java.net.InetAddress;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.conn.util.InetAddressUtils;
import r3.b;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/utils/HttpUtils.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>convert2FromFormat</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><codegetHeaderFieldIgnoreCase</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>ip2InetAddress</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>parsePFinderTrace</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>splitQuery</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>toQueryStr</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpUtils {
    public static String convert2FromFormat(String text2) {
        return String.format("&%s=", text2);
    }

    public static String getHeaderFieldIgnoreCase(Map<String, String> map, String text2) {
        String text22;
        if (map != null && !map.isEmpty() && !TextUtils.isEmpty(text2)) {
            if (map.containsKey(text2)) {
                text22 = map.get(text2);
            } else {
                for (String text3 : map.keySet()) {
                    if (TextUtils.equals(text3.toLowerCase(), text2.toLowerCase())) {
                        text22 = map.get(text3);
                    }
                }
            }
            return text22;
        }
        return null;
    }

    public static InetAddress ip2InetAddress(String text2, String text22) {
        if (TextUtils.isEmpty(text22)) {
            return null;
        }
        try {
            if (InetAddressUtils.isIPv4Address(text22)) {
                String[] strArrSplit = text22.split("\\.");
                byte[] bytes = new byte[4];
                for (int index = 0; index < 4; index++) {
                    bytes[index] = (byte) (Integer.parseInt(strArrSplit[index]) & 255);
                }
                try {
                    return InetAddress.getByAddress(text2, bytes);
                } catch (UnknownHostException error11) {
                    error = error11;
                }
            } else {
                if (text22.startsWith(TNConstants.LEFT_SQUARE_BRACKET) && text22.endsWith("]")) {
                    text22 = text22.substring(1, text22.length() - 1);
                }
                byte[] bytes2 = new byte[16];
                System.arraycopy(b.fromString(text22).toByteArray(), 0, bytes2, 0, 16);
                try {
                    return InetAddress.getByAddress(text2, bytes2);
                } catch (UnknownHostException error12) {
                    error = error12;
                }
            }
            error.printStackTrace();
            return null;
        } catch (Throwable error2) {
            error2.printStackTrace();
            return null;
        }
    }

    public static Map<String, String> parsePFinderTrace(Map<String, String> map) {
        try {
            String headerFieldIgnoreCase = getHeaderFieldIgnoreCase(map, HttpConstant.HEADER_KEY_XLAAS);
            if (!TextUtils.isEmpty(headerFieldIgnoreCase)) {
                return UrlUtil.form2Map(headerFieldIgnoreCase);
            }
        } catch (Exception unused) {
        }
        return new HashMap();
    }

    public static List<String> splitQuery(URL url) {
        ArrayList arrayList = new ArrayList();
        try {
            String query = url.getQuery();
            if (!TextUtils.isEmpty(query)) {
                arrayList.addAll(Arrays.asList(query.split(ContainerUtils.FIELD_DELIMITER)));
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
        return arrayList;
    }

    public static String toQueryStr(List<String> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(ContainerUtils.FIELD_DELIMITER);
        }
        String string = sb2.toString();
        return string.endsWith(ContainerUtils.FIELD_DELIMITER) ? string.substring(0, string.length() - 1) : string;
    }
}
