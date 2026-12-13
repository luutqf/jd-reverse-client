package com.jd.stat.security.v8;

import com.eclipsesource.v8.V8Array;
import com.jd.stat.common.utils.JdStatUtils;
import com.jingdong.jdsdk.constant.CartConstant;
import com.jingdong.manto.sdk.api.IMantoServerRequester;
import java.lang.reflect.Method;

/**
 * V8 数组包装（原混淆类 {@code com.jd.stat.security.v8.V8ArrayWrapper}）。
 *
 * <p>通过反射包装 `com.eclipsesource.v8.V8Array`：
 * <ul>
 *   <li>{@link #V8Callback()}：长度；</li>
 *   <li>{@link #V8Engine(int)} / {@link #V8Callback(int)}：取元素；</li>
 *   <li>{@link #get(int)}：取对象元素并包装为 {@link V8ObjectWrapper}。</li>
 * </ul>
 */
public class V8ArrayWrapper {

    /** V8Array 类缓存（原 field25218）。 */
    private static Class arrayClass;

    /** length 方法缓存（原 field25219）。 */
    private static Method lengthMethod;

    /** get 方法缓存（原 field25220）。 */
    private static Method getMethod;

    /** 被包装对象（原 field25221）。 */
    private final Object array;

    public V8ArrayWrapper(Object array) throws Exception {
        if (!V8Engine(array)) {
            throw new Exception("not V8Engine v8 array");
        }
        this.array = array;
    }

    /** V8Array 类（原方法 V8Engine()）。 */
    public static Class V8Engine() throws ClassNotFoundException {
        if (arrayClass == null) {
            arrayClass = V8Array.class;
        }
        return arrayClass;
    }

    /** 数组长度（原方法 V8Callback()）。 */
    public int V8Callback() throws Exception {
        if (lengthMethod == null) {
            lengthMethod = this.array.getClass().getMethod(CartConstant.KEY_LENGTH, null);
        }
        return o.a(lengthMethod.invoke(this.array, null));
    }

    /** 取对象元素并包装（原方法 get(int)）。 */
    public V8ObjectWrapper get(int index) throws Exception {
        return new V8ObjectWrapper(V8Engine(index));
    }

    /** 包装任意对象（原静态方法 V8Callback(Object)）。 */
    public static V8ArrayWrapper V8Callback(Object obj) throws Exception {
        if (obj == null) {
            return null;
        }
        return new V8ArrayWrapper(obj);
    }

    /** 取元素（原方法 V8Engine(int)）。 */
    public Object V8Engine(int index) throws Exception {
        if (getMethod == null) {
            getMethod = this.array.getClass().getMethod(IMantoServerRequester.GET, Integer.TYPE);
        }
        return getMethod.invoke(this.array, Integer.valueOf(index));
    }

    /** 是否为 V8Array（原静态方法 V8Engine(Object)）。 */
    public static boolean V8Engine(Object obj) {
        try {
            return V8Engine().isInstance(obj);
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 取元素转字符串（原方法 V8Callback(int)）。 */
    public String V8Callback(int index) throws Exception {
        return String.valueOf(V8Engine(index));
    }
}
