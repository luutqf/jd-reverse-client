package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jd.lib.personal.core.common.utils.PersonalSharedPreferencesUtil;
import com.jingdong.jdsdk.utils.JDSharedPreferences;
import com.jingdong.web.sdk.adapter.DongDownLoadAdapter;
import com.wangyin.payment.jdpaysdk.cardcenter.tn.CardCenterTNConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/PersonalCommonSPUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>clear</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getInt</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getLong</code></td><td>3</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getString</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>putInt</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>putLong</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>putString</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getSharedPreferences</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalCommonSPUtil {

    @NotNull
    private static final String DEFAULT_FILE_NAME = "jd_personal_common_storage_sp";

    @NotNull
    public static final PersonalCommonSPUtil INSTANCE = new PersonalCommonSPUtil();

    /* JADX INFO: renamed from: sharedPreferences$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy sharedPreferences = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.x
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PersonalCommonSPUtil.sharedPreferences_delegate$lambda$0();
        }
    });

    private PersonalCommonSPUtil() {
    }

    @JvmStatic
    public static final void clear(@Nullable String fileName) {
        getSharedPreferences(fileName).edit().clear().apply();
    }

    public static /* synthetic */ void clear$default(String text2, int index, Object obj) {
        if ((index & 1) != 0) {
            text2 = "";
        }
        clear(text2);
    }

    @JvmStatic
    public static final int getInt(@NotNull String spKey, int defValue, @Nullable String fileName) {
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        return getSharedPreferences(fileName).getInt(spKey, defValue);
    }

    public static /* synthetic */ int getInt$default(String text2, int index, String text22, int index12, Object obj) {
        if ((index12 & 2) != 0) {
            index = 0;
        }
        if ((index12 & 4) != 0) {
            text22 = "";
        }
        return getInt(text2, index, text22);
    }

    @JvmStatic
    public static final long getLong(@NotNull String spKey, long defValue, @Nullable String fileName) {
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        return getSharedPreferences(fileName).getLong(spKey, defValue);
    }

    public static /* synthetic */ long getLong$default(String text2, long value2, String text22, int index, Object obj) {
        if ((index & 2) != 0) {
            value2 = 0;
        }
        if ((index & 4) != 0) {
            text22 = "";
        }
        return getLong(text2, value2, text22);
    }

    private final JDSharedPreferences getSharedPreferences() {
        return (JDSharedPreferences) sharedPreferences.getValue();
    }

    public static /* synthetic */ JDSharedPreferences getSharedPreferences$default(String text2, int index, Object obj) {
        if ((index & 1) != 0) {
            text2 = "";
        }
        return getSharedPreferences(text2);
    }

    @JvmStatic
    @NotNull
    public static final String getString(@NotNull String spKey, @NotNull String defValue, @Nullable String fileName) {
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        String string = getSharedPreferences(fileName).getString(spKey, defValue);
        return string == null ? defValue : string;
    }

    public static /* synthetic */ String getString$default(String text2, String text22, String text3, int index, Object obj) {
        if ((index & 2) != 0) {
            text22 = "";
        }
        if ((index & 4) != 0) {
            text3 = "";
        }
        return getString(text2, text22, text3);
    }

    @JvmStatic
    public static final void putInt(@NotNull String spKey, int value, @Nullable String fileName) {
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        getSharedPreferences(fileName).edit().putInt(spKey, value).apply();
    }

    public static /* synthetic */ void putInt$default(String text2, int index, String text22, int index12, Object obj) {
        if ((index12 & 4) != 0) {
            text22 = "";
        }
        putInt(text2, index, text22);
    }

    @JvmStatic
    public static final void putLong(@NotNull String spKey, long value2, @Nullable String fileName) {
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        getSharedPreferences(fileName).edit().putLong(spKey, value2).apply();
    }

    public static /* synthetic */ void putLong$default(String text2, long value2, String text22, int index, Object obj) {
        if ((index & 4) != 0) {
            text22 = "";
        }
        putLong(text2, value2, text22);
    }

    @JvmStatic
    public static final void putString(@NotNull String spKey, @Nullable String value, @Nullable String fileName) {
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        getSharedPreferences(fileName).edit().putString(spKey, value).apply();
    }

    public static /* synthetic */ void putString$default(String text2, String text22, String text3, int index, Object obj) {
        if ((index & 2) != 0) {
            text22 = "";
        }
        if ((index & 4) != 0) {
            text3 = "";
        }
        putString(text2, text22, text3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JDSharedPreferences sharedPreferences_delegate$lambda$0() {
        return PersonalSharedPreferencesUtil.getSharedPreferences(DEFAULT_FILE_NAME);
    }

    @JvmStatic
    @NotNull
    public static final JDSharedPreferences getSharedPreferences(@Nullable String fileName) {
        return TextUtils.isEmpty(fileName) ? INSTANCE.getSharedPreferences() : PersonalSharedPreferencesUtil.getSharedPreferences(fileName);
    }
}
