package com.jingdong.common.utils.personal.dark;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.facebook.drawee.view.SimpleDraweeView;
import com.jd.lib.cashier.sdk.core.utils.JDDarkUtil;
import com.jdcn.biz.client.BankCardConstants;
import com.jingdong.common.cart.clean.CartCleanConstants;
import com.jingdong.common.utils.DeepDarkChangeManager;
import com.jingdong.hybrid.bridge.JDHybridNotificationPlugin;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/dark/PersonalDarkHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isDarkMode</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isLightMode</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>register</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setBackgroundResource</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setImageViewDark</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setImageViewResource</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setMaskVisibility</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setSimpleDraweeViewDark</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setTextColor</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>unregister</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>register</code></td><td>3</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onChanged</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>unregister</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>register</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>register</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setBackgroundResource</code></td><td>3</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setImageViewDark</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setImageViewResource</code></td><td>3</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setSimpleDraweeViewDark</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>setTextColor</code></td><td>3</td></tr>
 * <tr><td>21</td><td>public</td><td><code>register</code></td><td>3</td></tr>
 * <tr><td>22</td><td>public</td><td><code>unregister</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>register</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalDarkHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0007J\u001e\u0010\u0007\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007J3\u0010\u0007\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\n0\u0010H\u0007J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0007J\u0016\u0010\u0014\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007J\"\u0010\u0015\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0007J\"\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0007J\"\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0007J\u0012\u0010\u001e\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u0012\u0010\u001f\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010 H\u0007J\u0012\u0010!\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\"H\u0007¨\u0006#"}, d2 = {"Lcom/jingdong/common/utils/personal/dark/PersonalDarkHelper$Companion;", "", "<init>", "()V", "isDarkMode", "", "isLightMode", "register", CartCleanConstants.CART_CLEAN_DIALOG_LISTENER, "Lcom/jingdong/common/utils/DeepDarkChangeManager$OnUIModeChangeListener;", "", BankCardConstants.KEY_OWNER, "Landroidx/lifecycle/LifecycleOwner;", "observer", "Landroidx/lifecycle/Observer;", "", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "uiMode", JDHybridNotificationPlugin.UN_REGISTER, "setBackgroundResource", "view", "Landroid/view/View;", "lightRes", "darkRes", "setTextColor", "textView", "setImageViewResource", "imageView", "setMaskVisibility", "setImageViewDark", "Landroid/widget/ImageView;", "setSimpleDraweeViewDark", "Lcom/facebook/drawee/view/SimpleDraweeView;", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPersonalDarkHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonalDarkHelper.kt\ncom/jingdong/common/utils/personal/dark/PersonalDarkHelper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void register$lambda$0(Function1 function1, Integer num) {
            if (num != null) {
                function1.invoke(Integer.valueOf(num.intValue()));
            }
        }

        @JvmStatic
        public final boolean isDarkMode() {
            return DeepDarkChangeManager.getInstance().getUIMode() == 1;
        }

        @JvmStatic
        public final boolean isLightMode() {
            return !isDarkMode();
        }

        @JvmStatic
        public final void register(@NotNull LifecycleOwner owner, @NotNull Observer<Integer> observer) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(observer, "observer");
            DeepDarkChangeManager.getInstance().addDeepDarkChangeListener(owner, observer);
        }

        @JvmStatic
        public final void setBackgroundResource(@Nullable View view, int lightRes, int darkRes) {
            if (view != null) {
                if (!isLightMode()) {
                    lightRes = darkRes;
                }
                view.setBackgroundResource(lightRes);
            }
        }

        @JvmStatic
        public final void setImageViewDark(@Nullable ImageView view) {
            if (view != null) {
                view.setColorFilter(Color.parseColor(isLightMode() ? "#00000000" : JDDarkUtil.COLOR_33000000));
            }
        }

        @JvmStatic
        public final void setImageViewResource(@Nullable View imageView, int lightRes, int darkRes) {
            if (imageView instanceof ImageView) {
                ImageView imageView2 = (ImageView) imageView;
                if (!isLightMode()) {
                    lightRes = darkRes;
                }
                imageView2.setImageResource(lightRes);
            }
        }

        @JvmStatic
        public final void setMaskVisibility(@Nullable View view) {
            if (view != null) {
                view.setVisibility(isLightMode() ? 8 : 0);
            }
        }

        @JvmStatic
        public final void setSimpleDraweeViewDark(@Nullable SimpleDraweeView view) {
            if (view != null) {
                view.setColorFilter(Color.parseColor(isLightMode() ? "#00000000" : JDDarkUtil.COLOR_33000000));
            }
        }

        @JvmStatic
        public final void setTextColor(@Nullable View textView, int lightRes, int darkRes) {
            if (textView instanceof TextView) {
                TextView textView2 = (TextView) textView;
                Context context = textView2.getContext();
                if (!isLightMode()) {
                    lightRes = darkRes;
                }
                textView2.setTextColor(ContextCompat.getColor(context, lightRes));
            }
        }

        @JvmStatic
        public final void unregister(@NotNull Observer<Integer> observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            DeepDarkChangeManager.getInstance().removeDeepDarkChangeListener(observer);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void register(@NotNull LifecycleOwner owner, @NotNull final Function1<? super Integer, Unit> observer) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(observer, "observer");
            DeepDarkChangeManager.getInstance().addDeepDarkChangeListener(owner, new Observer() { // from class: com.jingdong.common.utils.personal.dark.a
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PersonalDarkHelper.Companion.register$lambda$0(observer, (Integer) obj);
                }
            });
        }

        @JvmStatic
        public final boolean unregister(@NotNull DeepDarkChangeManager.OnUIModeChangeListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            return DeepDarkChangeManager.getInstance().removeDeepDarkChangeListener(listener);
        }

        @JvmStatic
        public final boolean register(@NotNull DeepDarkChangeManager.OnUIModeChangeListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            return DeepDarkChangeManager.getInstance().addDeepDarkChangeListener(listener);
        }
    }

    @JvmStatic
    public static final boolean isDarkMode() {
        return INSTANCE.isDarkMode();
    }

    @JvmStatic
    public static final boolean isLightMode() {
        return INSTANCE.isLightMode();
    }

    @JvmStatic
    public static final void register(@NotNull LifecycleOwner lifecycleOwner, @NotNull Observer<Integer> observer) {
        INSTANCE.register(lifecycleOwner, observer);
    }

    @JvmStatic
    public static final void setBackgroundResource(@Nullable View view, int index, int index12) {
        INSTANCE.setBackgroundResource(view, index, index12);
    }

    @JvmStatic
    public static final void setImageViewDark(@Nullable ImageView imageView) {
        INSTANCE.setImageViewDark(imageView);
    }

    @JvmStatic
    public static final void setImageViewResource(@Nullable View view, int index, int index12) {
        INSTANCE.setImageViewResource(view, index, index12);
    }

    @JvmStatic
    public static final void setMaskVisibility(@Nullable View view) {
        INSTANCE.setMaskVisibility(view);
    }

    @JvmStatic
    public static final void setSimpleDraweeViewDark(@Nullable SimpleDraweeView simpleDraweeView) {
        INSTANCE.setSimpleDraweeViewDark(simpleDraweeView);
    }

    @JvmStatic
    public static final void setTextColor(@Nullable View view, int index, int index12) {
        INSTANCE.setTextColor(view, index, index12);
    }

    @JvmStatic
    public static final void unregister(@NotNull Observer<Integer> observer) {
        INSTANCE.unregister(observer);
    }

    @JvmStatic
    public static final void register(@NotNull LifecycleOwner lifecycleOwner, @NotNull Function1<? super Integer, Unit> function1) {
        INSTANCE.register(lifecycleOwner, function1);
    }

    @JvmStatic
    public static final boolean unregister(@NotNull DeepDarkChangeManager.OnUIModeChangeListener onUIModeChangeListener) {
        return INSTANCE.unregister(onUIModeChangeListener);
    }

    @JvmStatic
    public static final boolean register(@NotNull DeepDarkChangeManager.OnUIModeChangeListener onUIModeChangeListener) {
        return INSTANCE.register(onUIModeChangeListener);
    }
}
