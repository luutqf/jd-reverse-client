package com.jd.stat.security.hiddenapi;

import android.os.Build;
import com.jd.stat.common.EncryptUtil;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * 隐藏 API 反射桥（原混淆类 {@code com.jd.stat.security.hiddenapi.HiddenApiBridge}）。
 *
 * <p>Android 9（SDK 28）起隐藏 API 被限制，本类按版本选择：
 * <ul>
 *   <li>SDK ≥ 29：走 native {@link NativeByPassBridge}（JNI 绕过限制）；</li>
 *   <li>SDK &lt; 29：普通反射 `Class.getMethod(...).invoke(...)`。</li>
 * </ul>
 *
 * <p>静态初始化时加载 `libjdJmaEncryptUtil.so`（{@link EncryptUtil#tryLoadLibrary()}）。
 */
public class HiddenApiBridge {

    static {
        EncryptUtil.tryLoadLibrary();
    }

    /** 获取字段（原方法 get2(Class,String)）。 */
    public static Field get2(Class cls, String name)
            throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return Build.VERSION.SDK_INT >= 29
                ? NativeByPassBridge.getDeclaredField(cls, name)
                : (Field) Class.class.getMethod("getDeclaredField", String.class)
                        .invoke(cls, name);
    }

    /** 获取方法（原方法 get2(Object,String,Class...)）。 */
    public static Method get2(Object target, String name, Class<?>... params)
            throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return Build.VERSION.SDK_INT >= 29
                ? NativeByPassBridge.getDeclaredMethod(target, name, params)
                : (Method) Class.class.getMethod("getDeclaredMethod", String.class, Class[].class)
                        .invoke(target, name, params);
    }
}
