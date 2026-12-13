package com.jingdong.common.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jingdong.manto.sdk.api.IMantoServerRequester;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/UIHandler.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TOKEN_BASE_FEED_PAGE`、`TOKEN_BASE_FEED_PRESENTER`、`INSTANCE`。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getUiHandler</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>post</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>postAtFrontOfQueue</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>postDelay</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>removeAllMsg</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>removeCallback</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>removeMsgByToken</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class UIHandler {

    @NotNull
    public static final String TOKEN_BASE_FEED_PAGE = "JDBaseFeedPageActivity";

    @NotNull
    public static final String TOKEN_BASE_FEED_PRESENTER = "JDFeedPresenter";

    @NotNull
    public static final UIHandler INSTANCE = new UIHandler();

    /* JADX INFO: renamed from: uiHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy uiHandler = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.r0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UIHandler.uiHandler_delegate$lambda$0();
        }
    });

    private UIHandler() {
    }

    private final Handler getUiHandler() {
        return (Handler) uiHandler.getValue();
    }

    public static /* synthetic */ void postDelay$default(UIHandler uIHandler, Runnable runnable, long value, String text, int index, Object obj) {
        if ((index & 2) != 0) {
            value = 0;
        }
        uIHandler.postDelay(runnable, value, text);
    }

    public static /* synthetic */ void removeAllMsg$default(UIHandler uIHandler, String text, int index, Object obj) {
        if ((index & 1) != 0) {
            text = null;
        }
        uIHandler.removeAllMsg(text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler uiHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    public final void post(@NotNull Runnable runnable, @NotNull String token) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(token, "token");
        postDelay(runnable, 0L, token);
    }

    public final void postAtFrontOfQueue(@NotNull Runnable runnable, @NonNull @NotNull String token) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(token, "token");
        Message messageObtain = Message.obtain(getUiHandler(), runnable);
        messageObtain.obj = token;
        getUiHandler().sendMessageAtFrontOfQueue(messageObtain);
    }

    public final void postDelay(@NotNull Runnable runnable, long delayMillis, @NonNull @NotNull String token) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(token, "token");
        Message messageObtain = Message.obtain(getUiHandler(), runnable);
        messageObtain.obj = token;
        getUiHandler().sendMessageDelayed(messageObtain, delayMillis);
    }

    public final void removeAllMsg(@Nullable @org.jetbrains.annotations.Nullable String token) {
        getUiHandler().removeCallbacksAndMessages(token);
    }

    public final void removeCallback(@NonNull @NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        getUiHandler().removeCallbacks(runnable);
    }

    public final void removeMsgByToken(@Nullable @NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        getUiHandler().removeCallbacksAndMessages(token);
    }
}
