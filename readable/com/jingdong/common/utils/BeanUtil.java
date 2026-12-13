package com.jingdong.common.utils;

import com.jingdong.manto.sdk.api.IMantoServerRequester;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * 逆向注释：`com/jingdong/common/utils/BeanUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getValue</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class BeanUtil {
    public static Object getValue(Object obj, String text) {
        Class<?> cls = obj.getClass();
        boolean flag = cls.getClassLoader() != null;
        for (Method method : flag ? cls.getMethods() : cls.getDeclaredMethods()) {
            String name = method.getName();
            if ((IMantoServerRequester.GET + text).equalsIgnoreCase(name) || text.equalsIgnoreCase(name)) {
                try {
                    return method.invoke(obj, null);
                } catch (Exception error11) {
                    throw new RuntimeException(error11);
                }
            }
        }
        for (Field field : flag ? cls.getFields() : cls.getDeclaredFields()) {
            if (field.getName().equalsIgnoreCase(text)) {
                try {
                    return field.get(obj);
                } catch (Exception error12) {
                    throw new RuntimeException(error12);
                }
            }
        }
        return null;
    }
}
