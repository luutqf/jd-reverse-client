package com.jingdong.common.utils;

import android.app.Activity;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.jd.lib.jdlivelist.router.xuanji.JDBVPXJModule;
import com.jd.silk.api.ITNCardContainer;
import com.jd.silk.api.ITNExecuteJSResult;
import com.jd.silk.api.ITNPageContainer;
import com.jdcn.biz.client.BankCardConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/TNUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addPageLifecycleObserver</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onStateChanged</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>executeCardJSMethod</code></td><td>4</td></tr>
 * <tr><td>4</td><td>private</td><td><code>executePageJSMethod</code></td><td>4</td></tr>
 * <tr><td>5</td><td>public</td><td><code>executeTnJSMethod</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>observePageLifecycle</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>8</td><td>private</td><td><code>wrapCallback</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onError</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onSuccess</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>executeTnJSMethod</code></td><td>3</td></tr>
 * <tr><td>12</td><td>public</td><td><code>executeTnJSMethod</code></td><td>4</td></tr>
 * <tr><td>13</td><td>public</td><td><code>executeTnJSMethod</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class TNUtils {

    @NotNull
    private static final String TAG = "taro-native-bridge";
    private static final int TIMEOUT = 200;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addPageLifecycleObserver(LifecycleOwner lifecycleOwner, final ITNPageContainer iTNPageContainer) {
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.jingdong.common.utils.o0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                TNUtils.addPageLifecycleObserver$lambda$0(iTNPageContainer, lifecycleOwner2, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addPageLifecycleObserver$lambda$0(ITNPageContainer iTNPageContainer, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        ITNPageContainer.LifecycleEvent lifecycleEvent;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int index = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (index == 1) {
            lifecycleEvent = ITNPageContainer.LifecycleEvent.PAGE_ON_SHOW;
        } else if (index != 2) {
            return;
        } else {
            lifecycleEvent = ITNPageContainer.LifecycleEvent.PAGE_ON_HIDE;
        }
        iTNPageContainer.triggerLifecycle(lifecycleEvent);
    }

    private static final void executeCardJSMethod(ITNCardContainer iTNCardContainer, String text, ITNExecuteJSResult iTNExecuteJSResult, Object... objArr) {
        if (iTNCardContainer == null || text == null || text.length() == 0) {
            return;
        }
        iTNCardContainer.executeJSMethod(text, wrapCallback(text, iTNExecuteJSResult), 200, 200, Arrays.copyOf(objArr, objArr.length));
    }

    private static final void executePageJSMethod(ITNPageContainer iTNPageContainer, String text, ITNExecuteJSResult iTNExecuteJSResult, Object... objArr) {
        if (iTNPageContainer == null || text == null || text.length() == 0) {
            return;
        }
        iTNPageContainer.executeJSMethod(text, wrapCallback(text, iTNExecuteJSResult), 200, 200, Arrays.copyOf(objArr, objArr.length));
    }

    public static final void executeTnJSMethod(@Nullable ITNCardContainer iTNCardContainer, @Nullable String text, @Nullable ITNExecuteJSResult iTNExecuteJSResult, @NotNull Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        executeCardJSMethod(iTNCardContainer, text, iTNExecuteJSResult, Arrays.copyOf(params, params.length));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void observePageLifecycle(@Nullable Activity activity, @Nullable final ITNPageContainer iTNPageContainer) {
        final LifecycleOwner lifecycleOwner = activity instanceof LifecycleOwner ? (LifecycleOwner) activity : null;
        if (lifecycleOwner == null || iTNPageContainer == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.jingdong.common.utils.p0
            @Override // java.lang.Runnable
            public final void run() {
                TNUtils.addPageLifecycleObserver(lifecycleOwner, iTNPageContainer);
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            runnable.run();
        } else {
            activity.runOnUiThread(runnable);
        }
    }

    private static final ITNExecuteJSResult wrapCallback(final String text, final ITNExecuteJSResult iTNExecuteJSResult) {
        return new ITNExecuteJSResult() { // from class: com.jingdong.common.utils.TNUtils.wrapCallback.1
            @Override // com.jd.silk.api.ITNExecuteJSResult
            public void onError(int code, String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("executeJSMethod error, method=");
                sb2.append(text);
                sb2.append(", code=");
                sb2.append(code);
                sb2.append(", message=");
                sb2.append(message);
                ITNExecuteJSResult iTNExecuteJSResult2 = iTNExecuteJSResult;
                if (iTNExecuteJSResult2 != null) {
                    iTNExecuteJSResult2.onError(code, message);
                }
            }

            @Override // com.jd.silk.api.ITNExecuteJSResult
            public void onSuccess() {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("executeJSMethod success, method=");
                sb2.append(text);
                ITNExecuteJSResult iTNExecuteJSResult2 = iTNExecuteJSResult;
                if (iTNExecuteJSResult2 != null) {
                    iTNExecuteJSResult2.onSuccess();
                }
            }
        };
    }

    public static final void executeTnJSMethod(@Nullable ITNCardContainer iTNCardContainer, @Nullable String text, @NotNull Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        executeCardJSMethod(iTNCardContainer, text, null, Arrays.copyOf(params, params.length));
    }

    public static final void executeTnJSMethod(@Nullable ITNPageContainer iTNPageContainer, @Nullable String text, @Nullable ITNExecuteJSResult iTNExecuteJSResult, @NotNull Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        executePageJSMethod(iTNPageContainer, text, iTNExecuteJSResult, Arrays.copyOf(params, params.length));
    }

    public static final void executeTnJSMethod(@Nullable ITNPageContainer iTNPageContainer, @Nullable String text, @NotNull Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        executePageJSMethod(iTNPageContainer, text, null, Arrays.copyOf(params, params.length));
    }
}
