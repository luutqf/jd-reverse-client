package com.jingdong.jdsdk.network.utils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.text.Typography;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/utils/ParamEncodeUtil.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DEFAULT_CONTENT_TYPE`、`DEFAULT_PARAMS_ENCODING`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>encodeParameters</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ParamEncodeUtil {
    public static final String DEFAULT_CONTENT_TYPE = "application/x-www-form-urlencoded; charset=UTF-8";
    public static final String DEFAULT_PARAMS_ENCODING = "UTF-8";

    public static byte[] encodeParameters(Map<String, String> map, String text2, boolean flag) {
        StringBuilder sb2 = new StringBuilder();
        if (!flag) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb2.append(entry.getKey());
                sb2.append('=');
                sb2.append(entry.getValue());
                sb2.append(Typography.amp);
            }
            return sb2.toString().getBytes();
        }
        try {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                sb2.append(URLEncoder.encode(entry2.getKey(), text2));
                sb2.append('=');
                sb2.append(URLEncoder.encode(entry2.getValue(), text2));
                sb2.append(Typography.amp);
            }
            return sb2.toString().getBytes(text2);
        } catch (UnsupportedEncodingException error11) {
            throw new RuntimeException("Encoding not supported: " + text2, error11);
        }
    }
}
