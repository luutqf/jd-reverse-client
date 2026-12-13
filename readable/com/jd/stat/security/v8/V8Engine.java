package com.jd.stat.security.v8;

import com.eclipsesource.v8.JavaCallback;
import com.eclipsesource.v8.V8;
import com.jd.stat.common.utils.JdStatLogger;
import com.jd.taronative.utils.TNConstants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * V8 引擎封装（原混淆类 {@code com.jd.stat.security.v8.V8Engine}，J2V8）。
 *
 * <p>通过反射使用 `com.eclipsesource.v8.V8`：
 * <ul>
 *   <li>{@link #registerJAVA()}：创建 V8 Runtime（`createV8Runtime`）；</li>
 *   <li>{@link #V8ArrayWrapper()}：V8 是否可用（创建成功即支持）；</li>
 *   <li>{@link #registerJAVA(String,Object)}：执行脚本（`executeStringScript`）；</li>
 *   <li>{@link #registerJAVA(Object)}：关闭 Runtime（配置 `f.Q().e()` 允许时）；</li>
 *   <li>{@link #registerJAVA(Object,V8Callback,String)}：注册 Java 回调（`registerJavaMethod`）。</li>
 * </ul>
 *
 * <p>Java 回调通过 {@link Proxy} 实现 {@link JavaCallback}，
 * 拦截 invoke/toString/equals/hashCode。
 *
 * <p>可读化说明：原字段 field25215…field25217、方法 a~V8ArrayWrapper 已语义化。
 */
public class V8Engine {

    /** registerJavaMethod 方法缓存（原 field25215）。 */
    private static Method registerJavaMethod;

    /** V8 类缓存（原 field25216）。 */
    private static Class v8Class;

    /** V8 是否支持（原 field25217）。 */
    private static volatile boolean v8Supported = false;

    /** 创建 V8 Runtime（原方法 registerJAVA()）。 */
    public static Object registerJAVA() throws Exception {
        return V8Callback().getDeclaredMethod("createV8Runtime", null).invoke(null, null);
    }

    /** V8 是否可用（原方法 V8ArrayWrapper()）：尝试创建 Runtime。 */
    public static boolean V8ArrayWrapper() throws Throwable {
        try {
            boolean supported = true;
            if (v8Supported) {
                return true;
            }
            Object runtime = registerJAVA();
            if (runtime == null) {
                supported = false;
            }
            v8Supported = supported;
            registerJAVA(runtime);
            return v8Supported;
        } catch (ClassNotFoundException | InvocationTargetException unused) {
            return false;
        }
    }

    /** JavaCallback 代理处理（原静态方法 registerJAVA(V8Callback,Object,Method,Object[])）。 */
    private static Object invokeCallback(V8Callback callback, Object proxy, Method method,
                                         Object[] args) throws Throwable {
        String name = method.getName();
        switch (name) {
            case "toString":
                return "";
            case "equals":
                return Boolean.valueOf(proxy == args[0]);
            case "invoke":
                return callback.a(V8ObjectWrapper.b(args[0]), V8ArrayWrapper.b(args[1]));
            case "hashCode":
                return Integer.valueOf(System.identityHashCode(proxy));
            default:
                return null;
        }
    }

    /** V8 类（原方法 V8Callback()）。 */
    private static Class V8Callback() throws Exception {
        Class cls = v8Class;
        if (cls != null) {
            return cls;
        }
        v8Class = V8.class;
        return V8.class;
    }

    /** 执行脚本（原方法 registerJAVA(String,Object)）。 */
    public static String registerJAVA(String script, Object runtime) throws Exception {
        boolean createdHere = false;
        if (runtime == null) {
            try {
                runtime = registerJAVA();
                createdHere = true;
            } catch (Throwable error2) {
                if (createdHere) {
                    registerJAVA(runtime);
                }
                throw error2;
            }
        }
        try {
            Object result = runtime.getClass()
                    .getDeclaredMethod("executeStringScript", String.class)
                    .invoke(runtime, script);
            if (result instanceof String) {
                String text = (String) result;
                if (createdHere) {
                    registerJAVA(runtime);
                }
                return text;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("cannot parse rawResult to String. Type is ");
            sb.append(result == null ? TNConstants.NULL_VALUE
                    : result.getClass().getCanonicalName());
            throw new Exception(sb.toString());
        } catch (Throwable error3) {
            if (createdHere) {
                registerJAVA(runtime);
            }
            throw error3;
        }
    }

    /** 关闭 Runtime（原方法 registerJAVA(Object)）。 */
    public static void registerJAVA(Object runtime) {
        if (runtime == null) {
            return;
        }
        try {
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().e()) {
                V8Callback().getDeclaredMethod("close", null).invoke(runtime, null);
            }
        } catch (Throwable error2) {
            h.b("JDMob.Security.J2V8", error2);
        }
    }

    /** 注册 Java 回调（原方法 registerJAVA(Object,V8Callback,String)）。 */
    public static void registerJAVA(Object runtime, final V8Callback callback, String name) throws Exception {
        Object proxy = Proxy.newProxyInstance(
                JavaCallback.class.getClassLoader(),
                new Class[]{JavaCallback.class},
                new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxyObj, Method method, Object[] args)
                            throws Throwable {
                        return invokeCallback(callback, proxyObj, method, args);
                    }
                });
        if (registerJavaMethod == null) {
            registerJavaMethod = runtime.getClass()
                    .getMethod("registerJavaMethod", JavaCallback.class, String.class);
        }
        registerJavaMethod.invoke(runtime, proxy, name);
    }
}
