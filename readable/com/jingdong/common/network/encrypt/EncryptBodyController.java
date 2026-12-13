package com.jingdong.common.network.encrypt;

import android.text.TextUtils;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/network/encrypt/EncryptBodyController.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>encryptBody</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class EncryptBodyController {
    public static String encryptBody(String text2) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(text2)) {
            map.put("body", text2);
        }
        return EncryptTool.encrypt(map);
    }
}
