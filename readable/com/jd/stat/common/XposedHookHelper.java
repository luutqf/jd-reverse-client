package com.jd.stat.common;

import android.os.Build;
import android.text.TextUtils;
import dalvik.system.BaseDexClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;

/**
 * Xposed Hook 检测助手（原混淆类 {@code com.jd.stat.common.XposedHookHelper}，XposedHookHelper）。
 *
 * <ConnectivityUtils>通过反射读取 Xposed 内部注册表，枚举「被 hook 的类#方法」：
 * <ul>
 *   <li>`XposedBridge.sHookedMethodCallbacks`（Map<Member, ...>）→ 类名#方法名；</li>
 *   <li>`XposedHelpers.methodCache`（Map）→ 同上（通过 BaseDexClassLoader 实例定位类）；</li>
 *   <li>过滤：内置关键字（{@code com.jd.stat.common.AppInfoUtils.b()}）+ 配置 `BatteryVoltageReader.Q().M()`；</li>
 *   <li>截断：最多 `BatteryVoltageReader.Q().N()` 条。</li>
 * </ul>
 *
 * <ConnectivityUtils>可读化说明：原字段 field24484/field24485/field24486、方法 a~d 已语义化。
 */
public class XposedHookHelper {

    /** XposedBridge 类名（原 field24484）。 */
    public static String XPOSED_BRIDGE_CLASS = "de.robv.android.xposed.XposedBridge";

    /** sHookedMethodCallbacks 字段名（原 field24485）。 */
    public static String HOOKED_METHOD_CALLBACKS_FIELD = "sHookedMethodCallbacks";

    /** 反射读取的 hooks Map 缓存（原 field24486）。 */
    private static Map hookedMethodCallbacks;

    /** 读 Xposed 静态字段（原方法 a(String,String)）。 */
    private static Object readStaticField(String className, String fieldName) {
        try {
            if (!"de.robv.android.xposed.XposedBridge".equals(className)
                    && !"de.robv.android.xposed.XposedHelpers".equals(className)) {
                return null;
            }
            Field field = ClassLoader.getSystemClassLoader().loadClass(className)
                    .getDeclaredField(fieldName);
            field.setAccessible(true);
            return field.get(null);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.XposedHookHelper", error2.getMessage());
            return null;
        }
    }

    /** 从 XposedHelpers.methodCache 枚举 hook 方法（原方法 AndroidIdFallbackReader）。 */
    private static JSONArray hookedMethodsFromHelpers() {
        JSONArray result = new JSONArray();
        try {
            Map methodCache = getMethodCache();
            if (methodCache == null) {
                return new JSONArray();
            }
            Set keys = methodCache.keySet();
            if (!keys.isEmpty()) {
                for (Object key : keys) {
                    String method = ((String) key).toLowerCase();
                    if (isInterestingHook(method)) {
                        result.put(method);
                    }
                }
                return limit(result);
            }
            return result;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.XposedHookHelper", error.getMessage());
            return result;
        }
    }

    /** 从 XposedBridge.sHookedMethodCallbacks 枚举（原方法 CheatAppDetector）。 */
    public static JSONArray hookedMethodsFromBridge() {
        JSONArray result = new JSONArray();
        try {
            if (hookedMethodCallbacks == null) {
                hookedMethodCallbacks = (Map) readStaticField(XPOSED_BRIDGE_CLASS,
                        HOOKED_METHOD_CALLBACKS_FIELD);
                if (hookedMethodCallbacks == null) {
                    return result;
                }
            }
            for (Object key : hookedMethodCallbacks.keySet()) {
                if (!(key instanceof Member)) {
                    continue;
                }
                Member member = (Member) key;
                Class<?> declaring = member.getDeclaringClass();
                if (declaring == null) {
                    continue;
                }
                String className = declaring.getName().toLowerCase();
                String methodName = member.getName().toLowerCase();
                result.put(className + "#" + methodName);
            }
            return result;
        } catch (Throwable unused) {
            return result;
        }
    }

    /** 通过 DexClassLoader 实例找 XposedHelpers.methodCache（原方法 d）。 */
    private static Map getMethodCache() {
        ArrayList<BaseDexClassLoader> loaders;
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().o0() || !com.jd.stat.security.JdStatConfigFacade.getInstance().g0()) {
            return null;
        }
        int sdk = Build.VERSION.SDK_INT;
        if (sdk < 28 || sdk > 30) {
            return null;
        }
        loaders = com.jd.stat.security.jma.feature.hookdetect.VmClassLoaderFinder
                .find(BaseDexClassLoader.class, true);
        if (loaders == null) {
            return null;
        }
        for (BaseDexClassLoader loader : loaders) {
            try {
                if (com.jd.stat.security.jma.feature.hookdetect.HookCheckUtils
                        .isLoaderAbnormal(loader)) {
                    Class<?> helpers = loader.loadClass(
                            "de.robv.android.xposed.XposedHelpers");
                    if (helpers != null) {
                        Field field = helpers.getDeclaredField("methodCache");
                        field.setAccessible(true);
                        return (Map) field.get(null);
                    }
                }
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.XposedHookHelper", error.getMessage());
            }
        }
        return null;
    }

    /** 读取对象某 Map 字段的 key 列表（原方法 a(Object,String)）。 */
    private static JSONArray mapKeys(Object target, String fieldName) {
        JSONArray result = new JSONArray();
        try {
            Field field = target.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            Set keys = ((HashMap) field.get(target)).keySet();
            if (!keys.isEmpty()) {
                for (Object key : keys) {
                    String name = ((String) key).toLowerCase();
                    if (isInterestingHook(name)) {
                        result.put(name);
                    }
                }
                return limit(result);
            }
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.XposedHookHelper", error.getMessage());
        }
        return result;
    }

    /** 是否值得上报（内置关键字 + 配置正则）（原方法 AndroidIdFallbackReader(String)）。 */
    private static boolean isInterestingHook(String method) {
        if (matchesBuiltin(method)) {
            return true;
        }
        Set<String> patterns = com.jd.stat.security.JdStatConfigFacade.getInstance().M();
        if (patterns == null || patterns.isEmpty()) {
            return false;
        }
        for (String pattern : patterns) {
            if (!TextUtils.isEmpty(pattern) && method.matches(".*(" + pattern + ").*")) {
                return true;
            }
        }
        return false;
    }

    /** 命中内置关键字（原方法 a(String)）。 */
    private static boolean matchesBuiltin(String method) {
        for (String keyword : com.jd.stat.common.AppInfoUtils.b()) {
            if (method.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    /** 截断到配置上限（原方法 a(JSONArray)）。 */
    private static JSONArray limit(JSONArray array) {
        int max = Math.min(com.jd.stat.security.JdStatConfigFacade.getInstance().N(), array.length());
        JSONArray result = new JSONArray();
        for (int i = 0; i < max; i++) {
            result.put(array.optString(i));
        }
        return result;
    }

    /** 合并去重（原方法 a(JSONArray,JSONArray)）。 */
    private static JSONArray merge(JSONArray first, JSONArray second) {
        JSONArray result = new JSONArray();
        try {
            for (int i = 0; i < first.length(); i++) {
                result.put(first.optString(i));
            }
            for (int i = 0; i < second.length(); i++) {
                String value = second.optString(i);
                boolean exists = false;
                for (int j = 0; j < result.length(); j++) {
                    if (value.equals(result.optString(j))) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) {
                    result.put(value);
                }
            }
        } catch (Throwable unused) {
        }
        return result;
    }

    /** 对外入口：读取 Xposed hook 信息（原方法 e()）。 */
    public static JSONArray hookedMethods() {
        try {
            JSONArray fromHelpers = hookedMethodsFromHelpers();
            if (fromHelpers.length() > 0) {
                return fromHelpers;
            }
            return hookedMethodsFromBridge();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.XposedHookHelper", error2);
            return new JSONArray();
        }
    }
}
