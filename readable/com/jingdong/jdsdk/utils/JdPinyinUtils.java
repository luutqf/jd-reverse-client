package com.jingdong.jdsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/JdPinyinUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>convertToPinyin</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>convertToPinyin</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JdPinyinUtils {
    private static final String EMPTY_STR = "";

    private JdPinyinUtils() {
    }

    public static String convertToPinyin(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return "";
        }
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                return SimStateIpc.c(text2);
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
        ArrayList<HanziToPinyin.a> arrayList = HanziToPinyin.getInstance().get(text2);
        if (arrayList == null || arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (HanziToPinyin.a aVar : arrayList) {
            sb2.append(2 == aVar.intField23 ? aVar.stringField16 : aVar.stringField15);
        }
        return sb2.toString();
    }

    public String convertToPinyin(String text2, boolean flag) {
        String strConvertToPinyin = convertToPinyin(text2);
        return flag ? strConvertToPinyin.toUpperCase() : strConvertToPinyin;
    }
}
