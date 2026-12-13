package com.jingdong.common.utils.text;

import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.JDSharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/text/TextSizeSharedPreferences.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getSharePreferences</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class TextSizeSharedPreferences {

    @NotNull
    public static final TextSizeSharedPreferences INSTANCE = new TextSizeSharedPreferences();

    @NotNull
    private static final String SP_NAME = "jd_text_size_sp";

    @Nullable
    private static JDSharedPreferences sharePreferences;

    private TextSizeSharedPreferences() {
    }

    @JvmStatic
    @NotNull
    public static final synchronized JDSharedPreferences getSharePreferences() {
        JDSharedPreferences jDSharedPreferences;
        try {
            if (sharePreferences == null) {
                sharePreferences = new JDSharedPreferences(JdSdk.getInstance().getApplicationContext(), SP_NAME, 0);
            }
            jDSharedPreferences = sharePreferences;
            Intrinsics.checkNotNull(jDSharedPreferences);
        } catch (Throwable error2) {
            throw error2;
        }
        return jDSharedPreferences;
    }

    @JvmStatic
    private static /* synthetic */ void getSharePreferences$annotations() {
    }
}
