package com.jingdong.common.utils.text;

import com.jingdong.common.cart.clean.CartCleanConstants;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/text/TextSizeObserver.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getMOnTextScaleModeChangeListeners</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>addOnTextSizeChangeListener</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>dispatchOnTextSizeChange</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>removeOnTextSizeChangeListener</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class TextSizeObserver {

    /* JADX INFO: renamed from: mOnTextScaleModeChangeListeners$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mOnTextScaleModeChangeListeners = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.text.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TextSizeObserver.mOnTextScaleModeChangeListeners_delegate$lambda$0();
        }
    });

    private final CopyOnWriteArrayList<OnTextScaleModeChangeListener> getMOnTextScaleModeChangeListeners() {
        return (CopyOnWriteArrayList) this.mOnTextScaleModeChangeListeners.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CopyOnWriteArrayList mOnTextScaleModeChangeListeners_delegate$lambda$0() {
        return new CopyOnWriteArrayList();
    }

    public final void addOnTextSizeChangeListener(@NotNull OnTextScaleModeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (getMOnTextScaleModeChangeListeners().contains(listener)) {
            return;
        }
        getMOnTextScaleModeChangeListeners().add(listener);
    }

    public final void dispatchOnTextSizeChange() {
        if (getMOnTextScaleModeChangeListeners().isEmpty()) {
            return;
        }
        Iterator<OnTextScaleModeChangeListener> it = getMOnTextScaleModeChangeListeners().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onTextScaleModeChanged();
        }
    }

    public final void removeOnTextSizeChangeListener(@NotNull OnTextScaleModeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getMOnTextScaleModeChangeListeners().remove(listener);
    }
}
