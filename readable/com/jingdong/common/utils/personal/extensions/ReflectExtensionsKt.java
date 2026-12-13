package com.jingdong.common.utils.personal.extensions;

import com.jingdong.common.search.FilterConstant;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/extensions/ReflectExtensionsKt.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>field</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><codegetFieldValue</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>invokeMethod</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>method</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><codesetFieldValue</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class ReflectExtensionsKt {
    @Nullable
    public static final Field field(@NotNull Object obj, @NotNull String name) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Field declaredField = (obj instanceof Class ? (Class) obj : obj.getClass()).getDeclaredField(name);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public static final <T> T getFieldValue(@NotNull Object obj, @NotNull String name) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Field field = field(obj, name);
        if (field == null) {
            return null;
        }
        if (obj instanceof Class) {
            obj = null;
        }
        try {
            return (T) field.get(obj);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public static final <T> T invokeMethod(@NotNull Object obj, @NotNull String name, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        Method method = method(obj, name);
        if (method == null) {
            return null;
        }
        if (obj instanceof Class) {
            obj = null;
        }
        try {
            return (T) method.invoke(obj, Arrays.copyOf(args, args.length));
        } catch (Exception error11) {
            error11.printStackTrace();
            return null;
        }
    }

    @Nullable
    public static final Method method(@NotNull Object obj, @NotNull String name) {
        Method method;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Method[] declaredMethods = (obj instanceof Class ? (Class) obj : obj.getClass()).getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        int length = declaredMethods.length;
        int index = 0;
        while (true) {
            if (index >= length) {
                method = null;
                break;
            }
            method = declaredMethods[index];
            if (Intrinsics.areEqual(method.getName(), name)) {
                break;
            }
            index++;
        }
        if (method == null) {
            return null;
        }
        method.setAccessible(true);
        return method;
    }

    public static final void setFieldValue(@NotNull Object obj, @NotNull String name, @Nullable Object obj2) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Field field = field(obj, name);
        if (field == null) {
            return;
        }
        if (obj instanceof Class) {
            obj = null;
        }
        field.set(obj, obj2);
    }
}
