package com.jingdong.common.utils.pre;

import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.cart.clean.CartCleanConstants;
import com.jingdong.common.utils.pre.utils.PersonalPreUtils;
import com.jingdong.common.widget.custom.livetab.weight.LiveTabWebView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/pre/PersonalPreLoader.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>addListener</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>destroy</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getPreUtils</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>preLoad</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>taskSuccess</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalPreLoader {

    @NotNull
    public static final PersonalPreLoader INSTANCE = new PersonalPreLoader();

    /* JADX INFO: renamed from: preUtils$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy preUtils = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.pre.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PersonalPreLoader.preUtils_delegate$lambda$0();
        }
    });

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/jingdong/common/utils/pre/PersonalPreLoader$DataCallBack;", "T", "", "onSuccess", "", "httpResponse", "(Ljava/lang/Object;)V", "onError", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DataCallBack<T> {
        void onError();

        void onSuccess(@Nullable T httpResponse);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\b\u0010\u0005\u001a\u0004\u0018\u0001H\u0004H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/jingdong/common/utils/pre/PersonalPreLoader$DataChangeListener;", "", "change", "", "T", "response", "(Ljava/lang/Object;)V", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DataChangeListener {
        <T> void change(@Nullable T response);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/jingdong/common/utils/pre/PersonalPreLoader$LoadDataObservable;", "T", "", "load", "", "callback", "Lcom/jingdong/common/utils/pre/PersonalPreLoader$DataCallBack;", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface LoadDataObservable<T> {
        void load(@NotNull DataCallBack<T> callback);
    }

    private PersonalPreLoader() {
    }

    @JvmStatic
    public static final void addListener(@NotNull String functionId, @NotNull DataChangeListener listener) {
        Intrinsics.checkNotNullParameter(functionId, "functionId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        INSTANCE.getPreUtils().addListener(functionId, listener);
    }

    @JvmStatic
    public static final void destroy(@NotNull String functionId) {
        Intrinsics.checkNotNullParameter(functionId, "functionId");
        INSTANCE.getPreUtils().destroy(functionId);
    }

    private final PersonalPreUtils getPreUtils() {
        return (PersonalPreUtils) preUtils.getValue();
    }

    @JvmStatic
    public static final <T> void preLoad(@NotNull String functionId, @NotNull LoadDataObservable<T> observable) {
        Intrinsics.checkNotNullParameter(functionId, "functionId");
        Intrinsics.checkNotNullParameter(observable, "observable");
        INSTANCE.getPreUtils().preLoad(functionId, observable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonalPreUtils preUtils_delegate$lambda$0() {
        return new PersonalPreUtils();
    }

    @JvmStatic
    public static final boolean taskSuccess(@NotNull String functionId) {
        Intrinsics.checkNotNullParameter(functionId, "functionId");
        return INSTANCE.getPreUtils().taskSuccess(functionId);
    }
}
