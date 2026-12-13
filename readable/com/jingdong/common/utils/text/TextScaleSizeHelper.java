package com.jingdong.common.utils.text;

import android.content.Context;
import com.jingdong.amon.router.annotation.AnnoConst;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/text/TextScaleSizeHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`、`PX16`、`PX18`、`PX20`、`PX22`、`PX24`、`PX26`、`PX28`、`PX30`、`PX32`、`PX34`、`PX36`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>dynamicFontSize</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getSizeMap</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class TextScaleSizeHelper {

    @NotNull
    public static final TextScaleSizeHelper INSTANCE = new TextScaleSizeHelper();

    /* JADX INFO: renamed from: sizeMap$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy sizeMap = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.text.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TextScaleSizeHelper.sizeMap_delegate$lambda$0();
        }
    });

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/jingdong/common/utils/text/TextScaleSizeHelper$OriginalSize;", "", "<init>", "()V", "PX16", "", "PX18", "PX20", "PX22", "PX24", "PX26", "PX28", "PX30", "PX32", "PX34", "PX36", "PX40", "PX60", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OriginalSize {

        @NotNull
        public static final OriginalSize INSTANCE = new OriginalSize();
        public static final float PX16 = 16.0f;
        public static final float PX18 = 18.0f;
        public static final float PX20 = 20.0f;
        public static final float PX22 = 22.0f;
        public static final float PX24 = 24.0f;
        public static final float PX26 = 26.0f;
        public static final float PX28 = 28.0f;
        public static final float PX30 = 30.0f;
        public static final float PX32 = 32.0f;
        public static final float PX34 = 34.0f;
        public static final float PX36 = 36.0f;
        public static final float PX40 = 40.0f;
        public static final float PX60 = 60.0f;

        private OriginalSize() {
        }
    }

    private TextScaleSizeHelper() {
    }

    @JvmStatic
    public static final float dynamicFontSize(@NotNull Context context, float originalSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        String textSizeScaleMode = TextScaleModeHelper.INSTANCE.getInstance().getTextSizeScaleMode();
        if (Intrinsics.areEqual(textSizeScaleMode, "standard") || !Intrinsics.areEqual(textSizeScaleMode, "large")) {
            return originalSize;
        }
        Float fValueOf = INSTANCE.getSizeMap().get(Float.valueOf(originalSize));
        if (fValueOf == null) {
            fValueOf = Float.valueOf(originalSize);
        }
        return fValueOf.floatValue();
    }

    private final Map<Float, Float> getSizeMap() {
        return (Map) sizeMap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map sizeMap_delegate$lambda$0() {
        Float fValueOf = Float.valueOf(16.0f);
        Float fValueOf2 = Float.valueOf(20.0f);
        Pair pair = TuplesKt.to(fValueOf, fValueOf2);
        Float fValueOf3 = Float.valueOf(18.0f);
        Float fValueOf4 = Float.valueOf(22.0f);
        Pair pair2 = TuplesKt.to(fValueOf3, fValueOf4);
        Float fValueOf5 = Float.valueOf(24.0f);
        Pair pair3 = TuplesKt.to(fValueOf2, fValueOf5);
        Float fValueOf6 = Float.valueOf(26.0f);
        Pair pair4 = TuplesKt.to(fValueOf4, fValueOf6);
        Float fValueOf7 = Float.valueOf(28.0f);
        Pair pair5 = TuplesKt.to(fValueOf5, fValueOf7);
        Float fValueOf8 = Float.valueOf(32.0f);
        Pair pair6 = TuplesKt.to(fValueOf6, fValueOf8);
        Float fValueOf9 = Float.valueOf(34.0f);
        Pair pair7 = TuplesKt.to(fValueOf7, fValueOf9);
        Float fValueOf10 = Float.valueOf(30.0f);
        Float fValueOf11 = Float.valueOf(36.0f);
        Pair pair8 = TuplesKt.to(fValueOf10, fValueOf11);
        Pair pair9 = TuplesKt.to(fValueOf8, Float.valueOf(38.0f));
        Float fValueOf12 = Float.valueOf(40.0f);
        return MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, TuplesKt.to(fValueOf9, fValueOf12), TuplesKt.to(fValueOf11, Float.valueOf(44.0f)), TuplesKt.to(fValueOf12, Float.valueOf(48.0f)), TuplesKt.to(Float.valueOf(60.0f), Float.valueOf(72.0f)));
    }
}
