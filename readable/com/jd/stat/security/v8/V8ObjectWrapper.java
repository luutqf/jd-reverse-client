package com.jd.stat.security.v8;

import com.eclipsesource.v8.V8Object;
import com.jd.stat.common.utils.JdStatUtils;
import com.jingdong.manto.sdk.api.IMantoServerRequester;
import java.lang.reflect.Method;

/**
 * V8 对象包装（原混淆类 {@code com.jd.stat.security.v8.V8ObjectWrapper}）。
 *
 * <p>通过反射包装 `com.eclipsesource.v8.V8Object`：
 * <ul>
 *   <li>{@link #V8Engine(String)} / {@link #get(String)}：取属性；</li>
 *   <li>{@link #V8Callback(String)}：取数组属性；{@link #V8ArrayWrapper(String)}：取对象属性；</li>
 *   <li>{@link #getCountByString(String)}：属性类型（getType）；</li>
 *   <li>{@link #V8Engine()}：全部 key（getKeys）；</li>
 *   <li>{@link #V8Engine(String,String)}：取属性带默认值。</li>
 * </ul>
 */
public class V8ObjectWrapper {

    /** V8Object 类缓存（原 field25222）。 */
    private static Class objectClass;

    /** get 方法缓存（原 field25223）。 */
    private static Method getMethod;

    /** getKeys 方法缓存（原 field25224）。 */
    private static Method getKeysMethod;

    /** getType 方法缓存（原 field25225）。 */
    private static Method getTypeMethod;

    /** 被包装对象（原 field25226）。 */
    private final Object object;

    public V8ObjectWrapper(Object object) throws Exception {
        if (!V8Engine(object)) {
            throw new Exception("not v8 object.");
        }
        this.object = object;
    }

    /** 取属性（原方法 V8Engine(String)）。 */
    public Object V8Engine(String key) throws Exception {
        if (getMethod == null) {
            getMethod = this.object.getClass().getMethod(IMantoServerRequester.GET, String.class);
        }
        return getMethod.invoke(this.object, key);
    }

    /** 取数组属性（原方法 V8Callback(String)）。 */
    public V8ArrayWrapper V8Callback(String key) throws Exception {
        return new V8ArrayWrapper(V8Engine(key));
    }

    /** 取对象属性（原方法 V8ArrayWrapper(String)）。 */
    public V8ObjectWrapper V8ArrayWrapper(String key) throws Exception {
        return new V8ObjectWrapper(V8Engine(key));
    }

    /** 取属性转字符串（原方法 get(String)）。 */
    public String get(String key) throws Exception {
        return String.valueOf(V8Engine(key));
    }

    /** 属性类型（原方法 getCountByString(String)）。 */
    public int getCountByString(String key) throws Exception {
        if (getTypeMethod == null) {
            getTypeMethod = this.object.getClass().getMethod("getType", String.class);
        }
        return o.a(getTypeMethod.invoke(this.object, key));
    }

    /** 包装任意对象（原静态方法 V8Callback(Object)）。 */
    public static V8ObjectWrapper V8Callback(Object obj) throws Exception {
        if (obj == null) {
            return null;
        }
        return new V8ObjectWrapper(obj);
    }

    /** 取属性带默认值（原方法 V8Engine(String,String)）。 */
    public String V8Engine(String key, String defaultValue) {
        try {
            return get(key);
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** 是否为 V8Object（原静态方法 V8Engine(Object)）。 */
    public static boolean V8Engine(Object obj) {
        try {
            return V8Callback().isInstance(obj);
        } catch (Throwable unused) {
            return false;
        }
    }

    /** V8Object 类（原静态方法 V8Callback()）。 */
    public static Class V8Callback() throws ClassNotFoundException {
        if (objectClass == null) {
            objectClass = V8Object.class;
        }
        return objectClass;
    }

    /** 全部 key（原方法 V8Engine()）。 */
    public String[] V8Engine() throws Exception {
        if (getKeysMethod == null) {
            getKeysMethod = this.object.getClass().getMethod("getKeys", null);
        }
        return (String[]) getKeysMethod.invoke(this.object, null);
    }
}
