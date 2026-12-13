package com.jd.stat.security.hiddenapi;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * 逆向注释：`com/jd/stat/security/hiddenapi/NativeByPassBridge.java`
 *
 * <p>模块：JD Stat 安全检测。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><codegetDeclaredField</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getDeclaredMethod</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getMethod</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class NativeByPassBridge {
    public static native Field getDeclaredField(Object obj, String text);

    public static native Method getDeclaredMethod(Object obj, String text, Class<?>[] clsArr);

    public static native Method getMethod(Object obj, String text, Class<?>[] clsArr);
}
