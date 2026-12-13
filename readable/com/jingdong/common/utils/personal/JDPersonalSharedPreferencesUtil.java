package com.jingdong.common.utils.personal;

import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.JDSharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/JDPersonalSharedPreferencesUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getSharedPreferences</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JDPersonalSharedPreferencesUtil {

    @NotNull
    private static final String FILE_NAME = "jd_personal_sp";

    @NotNull
    public static final JDPersonalSharedPreferencesUtil INSTANCE = new JDPersonalSharedPreferencesUtil();

    @Nullable
    private static JDSharedPreferences sharedPreferences;

    private JDPersonalSharedPreferencesUtil() {
    }

    @JvmStatic
    @NotNull
    public static final synchronized JDSharedPreferences getSharedPreferences() {
        JDSharedPreferences jDSharedPreferences;
        try {
            if (sharedPreferences == null) {
                sharedPreferences = new JDSharedPreferences(JdSdk.getInstance().getApplicationContext(), FILE_NAME, 0);
            }
            jDSharedPreferences = sharedPreferences;
            Intrinsics.checkNotNull(jDSharedPreferences);
        } catch (Throwable error2) {
            throw error2;
        }
        return jDSharedPreferences;
    }

    @JvmStatic
    private static /* synthetic */ void getSharedPreferences$annotations() {
    }
}
