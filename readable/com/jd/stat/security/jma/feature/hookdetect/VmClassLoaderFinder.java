package com.jd.stat.security.jma.feature.hookdetect;

import android.os.Build;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * VMDebug 类加载器查找（原混淆类 {@code com.jd.stat.security.jma.feature.hookdetect.VmClassLoaderFinder}，64 行）。
 *
 * <p>Android 28-30 的 **VMDebug.getInstancesOfClasses** 反射调用：
 * <ul>
 *   <li>静态块：SDK 28-30 时反射 `dalvik.system.VMDebug#getInstancesOfClasses`；</li>
 *   <li>{@link #find(Class,boolean)}：取指定类的所有实例（如所有 ClassLoader、所有 Activity）；</li>
 *   <li>SDK 非 28-30 → 返回 null（"current sdk is not supported!"）。</li>
 * </ul>
 *
 * <p>用途：Hook 检测时枚举所有 ClassLoader，检查是否被 Xposed/Frida 替换。
 * 需 hiddenapi 绕过（com.jd.stat.security.hiddenapi.HiddenApiBridge）。
 *
 * <p>可读化说明：原字段 field25056、方法 RootDetectionConstants 已语义化。
 */
public class VmClassLoaderFinder {

    /** getInstancesOfClasses 方法（原 field25056）。 */
    private static Method getInstancesOfClasses;

    static {
        int sdk = Build.VERSION.SDK_INT;
        if (sdk < 28 || sdk > 30) {
            return;
        }
        try {
            getInstancesOfClasses = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(
                    Class.forName("dalvik.system.VMDebug"), "getInstancesOfClasses",
                    Class[].class, Boolean.TYPE);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.VLF", error2);
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.VLF",
                    "VMClassLoaderFinder static error : " + error2.getMessage());
        }
    }

    /** 查找实例（原方法 RootDetectionConstants）。 */
    public static synchronized <T> ArrayList<T> find(Class<T> clazz, boolean assignable) {
        synchronized (VmClassLoaderFinder.class) {
            int sdk = Build.VERSION.SDK_INT;
            if (sdk < 28 || sdk > 30) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.VLF",
                        "VMClassLoaderFinder : current sdk is not supported!");
                return null;
            }
            try {
                Object[][] instances = invoke(new Class<?>[]{clazz}, assignable);
                if (instances == null) {
                    return null;
                }
                ArrayList<T> result = new ArrayList<>();
                for (Object[] group : instances) {
                    result.addAll(Arrays.asList((T[]) group));
                }
                return result;
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.VLF",
                        "addHiddenApiExemptions VMClassLoaderFinder choose error ："
                                + error2.getMessage());
                return null;
            }
        }
    }

    /** 反射调用（原私有方法 RootDetectionConstants）。 */
    private static Object[][] invoke(Class<?>[] classes, boolean assignable)
            throws Exception {
        return (Object[][]) getInstancesOfClasses.invoke(null, classes,
                Boolean.valueOf(assignable));
    }
}
