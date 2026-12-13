package com.jingdong.common.utils;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/PersonalCommonStorage.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCommStorage</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setCommStorage</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalCommonStorage {

    @NotNull
    public static final PersonalCommonStorage INSTANCE = new PersonalCommonStorage();

    private PersonalCommonStorage() {
    }

    @JvmStatic
    @Nullable
    public static final String getCommStorage(@Nullable String functionId) {
        return functionId == null ? "" : PersonalCommonSPUtil.getString$default(functionId, null, null, 6, null);
    }

    @JvmStatic
    @Nullable
    public static final String setCommStorage(@Nullable String functionId, @Nullable String value) {
        if (functionId == null) {
            return "";
        }
        PersonalCommonSPUtil.putString$default(functionId, value, null, 4, null);
        return value == null ? "" : value;
    }
}
