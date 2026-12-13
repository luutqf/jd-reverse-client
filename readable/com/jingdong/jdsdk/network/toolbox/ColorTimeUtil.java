package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.jingdong.common.model.datetime.JDDateTimePickerDialog;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/ColorTimeUtil.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getLastServerTime</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>updateLastServerTime</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>updateTime</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ColorTimeUtil {
    private static String lastServerTime;

    public static synchronized String getLastServerTime() {
        return lastServerTime;
    }

    public static synchronized void updateLastServerTime(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        lastServerTime = text2;
    }

    public static void updateTime(Map<String, String> map) {
        String text2 = map.get(JDDateTimePickerDialog.SELECT_DATE_MODE);
        if (TextUtils.isEmpty(text2)) {
            text2 = map.get(HttpHeaders.DATE);
        }
        updateLastServerTime(text2);
    }
}
