package com.jingdong.common.utils.text;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.common.cart.clean.CartCleanConstants;
import com.jingdong.common.utils.CommonBase;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/text/TextScaleModeHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getHolder</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getScaleMode</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getScaleModeByStatus</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>getTextSizeObserver</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>addOnTextSizeChangeListener</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getScaleSize</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getTextSizeScaleMode</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>removeOnTextSizeChangeListener</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TextScaleModeHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final TextScaleModeHelper instance = SingletonHolder.INSTANCE.getHolder();

    @Nullable
    private static volatile Handler mainThreadHandler;

    @Nullable
    private String lastTextScaleMode;

    /* JADX INFO: renamed from: textSizeObserver$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy textSizeObserver;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/jingdong/common/utils/text/TextScaleModeHelper$Companion;", "", "<init>", "()V", "instance", "Lcom/jingdong/common/utils/text/TextScaleModeHelper;", "getInstance", "()Lcom/jingdong/common/utils/text/TextScaleModeHelper;", "mainThreadHandler", "Landroid/os/Handler;", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final TextScaleModeHelper getInstance() {
            return TextScaleModeHelper.instance;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/jingdong/common/utils/text/TextScaleModeHelper$SingletonHolder;", "", "<init>", "()V", "holder", "Lcom/jingdong/common/utils/text/TextScaleModeHelper;", "getHolder", "()Lcom/jingdong/common/utils/text/TextScaleModeHelper;", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SingletonHolder {

        @NotNull
        public static final SingletonHolder INSTANCE = new SingletonHolder();

        @NotNull
        private static final TextScaleModeHelper holder = new TextScaleModeHelper(null);

        private SingletonHolder() {
        }

        @NotNull
        public final TextScaleModeHelper getHolder() {
            return holder;
        }
    }

    private TextScaleModeHelper() {
        this.textSizeObserver = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.text.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextScaleModeHelper.textSizeObserver_delegate$lambda$0();
            }
        });
        mainThreadHandler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchOnTextSizeChange$lambda$0(TextScaleModeHelper textScaleModeHelper) {
        textScaleModeHelper.getTextSizeObserver().dispatchOnTextSizeChange();
    }

    private final String getScaleMode() {
        String scaleModeByStatus;
        if (TextSizeSharedPreferences.getSharePreferences().contains(ScaleModeConstants.TEXT_SCALE_MODE_KEY)) {
            scaleModeByStatus = getScaleModeByStatus(false);
        } else {
            scaleModeByStatus = getScaleModeByStatus(true);
            TextSizeSharedPreferences.getSharePreferences().edit().putString(ScaleModeConstants.TEXT_SCALE_MODE_KEY, scaleModeByStatus).apply();
        }
        return (scaleModeByStatus == null || scaleModeByStatus.length() == 0) ? "standard" : scaleModeByStatus;
    }

    private final String getScaleModeByStatus(boolean isOld) {
        if (isOld) {
            return CommonBase.getJdSharedPreferences().getString(ScaleModeConstants.TEXT_SCALE_MODE_KEY, "standard");
        }
        if (isOld) {
            throw new NoWhenBranchMatchedException();
        }
        return TextSizeSharedPreferences.getSharePreferences().getString(ScaleModeConstants.TEXT_SCALE_MODE_KEY, "standard");
    }

    private final TextSizeObserver getTextSizeObserver() {
        return (TextSizeObserver) this.textSizeObserver.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextSizeObserver textSizeObserver_delegate$lambda$0() {
        return new TextSizeObserver();
    }

    public final void addOnTextSizeChangeListener(@NotNull OnTextScaleModeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getTextSizeObserver().addOnTextSizeChangeListener(listener);
    }

    public final void dispatchOnTextSizeChange$personallib() {
        Handler handler = mainThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.jingdong.common.utils.text.b
                @Override // java.lang.Runnable
                public final void run() {
                    TextScaleModeHelper.dispatchOnTextSizeChange$lambda$0(this.field37911);
                }
            });
        }
    }

    public final float getScaleSize(@NotNull Context context, float originalSP) {
        Intrinsics.checkNotNullParameter(context, "context");
        float floatValue11 = 2;
        return TextScaleSizeHelper.dynamicFontSize(context, originalSP * floatValue11) / floatValue11;
    }

    @NotNull
    public final String getTextSizeScaleMode() {
        String text2 = this.lastTextScaleMode;
        if (text2 == null || text2.length() == 0) {
            this.lastTextScaleMode = getScaleMode();
        }
        String text22 = this.lastTextScaleMode;
        Intrinsics.checkNotNull(text22);
        return text22;
    }

    public final void removeOnTextSizeChangeListener(@NotNull OnTextScaleModeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getTextSizeObserver().removeOnTextSizeChangeListener(listener);
    }

    public final void setLastTextScaleMode$personallib(@NotNull String currentTextScaleMode) {
        Intrinsics.checkNotNullParameter(currentTextScaleMode, "currentTextScaleMode");
        this.lastTextScaleMode = currentTextScaleMode;
    }

    public /* synthetic */ TextScaleModeHelper(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
