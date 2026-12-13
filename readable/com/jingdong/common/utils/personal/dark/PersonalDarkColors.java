package com.jingdong.common.utils.personal.dark;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.jingdong.amon.router.annotation.AnnoConst;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/dark/PersonalDarkColors.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getColor</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>darkB1</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>darkB2</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>darkB3</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>darkBr</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>darkC1</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>darkC2</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>darkC3</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>lightB1</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>lightB2</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>lightB3</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>lightBr</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>lightC1</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>lightC2</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>lightC3</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalDarkColors {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u0013\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J!\u0010\u0015\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/jingdong/common/utils/personal/dark/PersonalDarkColors$Companion;", "", "<init>", "()V", "darkBr", "", AnnoConst.Constructor_Context, "Landroid/content/Context;", "darkB1", "darkB2", "darkB3", "darkC1", "darkC2", "darkC3", "lightBr", "lightB1", "lightB2", "lightB3", "lightC1", "lightC2", "lightC3", "getColor", "resId", "(Landroid/content/Context;Ljava/lang/Integer;)I", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final int getColor(Context context, Integer resId) {
            if (context == null || resId == null) {
                return 0;
            }
            try {
                return ContextCompat.getColor(context, resId.intValue());
            } catch (Exception unused) {
                return 0;
            }
        }

        @JvmStatic
        public final int darkB1(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.DARK_B1));
        }

        @JvmStatic
        public final int darkB2(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.DARK_B2));
        }

        @JvmStatic
        public final int darkB3(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.DARK_B3));
        }

        @JvmStatic
        public final int darkBr(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.DARK_BR));
        }

        @JvmStatic
        public final int darkC1(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.DARK_C1));
        }

        @JvmStatic
        public final int darkC2(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.DARK_C2));
        }

        @JvmStatic
        public final int darkC3(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.DARK_C3));
        }

        @JvmStatic
        public final int lightB1(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.LIGHT_B1));
        }

        @JvmStatic
        public final int lightB2(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.LIGHT_B2));
        }

        @JvmStatic
        public final int lightB3(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.LIGHT_B3));
        }

        @JvmStatic
        public final int lightBr(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.LIGHT_BR));
        }

        @JvmStatic
        public final int lightC1(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.LIGHT_C1));
        }

        @JvmStatic
        public final int lightC2(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.LIGHT_C2));
        }

        @JvmStatic
        public final int lightC3(@Nullable Context context) {
            return getColor(context, Integer.valueOf(PersonalDarkColorResourceIds.LIGHT_C3));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmStatic
    public static final int darkB1(@Nullable Context context) {
        return INSTANCE.darkB1(context);
    }

    @JvmStatic
    public static final int darkB2(@Nullable Context context) {
        return INSTANCE.darkB2(context);
    }

    @JvmStatic
    public static final int darkB3(@Nullable Context context) {
        return INSTANCE.darkB3(context);
    }

    @JvmStatic
    public static final int darkBr(@Nullable Context context) {
        return INSTANCE.darkBr(context);
    }

    @JvmStatic
    public static final int darkC1(@Nullable Context context) {
        return INSTANCE.darkC1(context);
    }

    @JvmStatic
    public static final int darkC2(@Nullable Context context) {
        return INSTANCE.darkC2(context);
    }

    @JvmStatic
    public static final int darkC3(@Nullable Context context) {
        return INSTANCE.darkC3(context);
    }

    @JvmStatic
    public static final int lightB1(@Nullable Context context) {
        return INSTANCE.lightB1(context);
    }

    @JvmStatic
    public static final int lightB2(@Nullable Context context) {
        return INSTANCE.lightB2(context);
    }

    @JvmStatic
    public static final int lightB3(@Nullable Context context) {
        return INSTANCE.lightB3(context);
    }

    @JvmStatic
    public static final int lightBr(@Nullable Context context) {
        return INSTANCE.lightBr(context);
    }

    @JvmStatic
    public static final int lightC1(@Nullable Context context) {
        return INSTANCE.lightC1(context);
    }

    @JvmStatic
    public static final int lightC2(@Nullable Context context) {
        return INSTANCE.lightC2(context);
    }

    @JvmStatic
    public static final int lightC3(@Nullable Context context) {
        return INSTANCE.lightC3(context);
    }
}
