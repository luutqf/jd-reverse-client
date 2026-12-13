package com.jingdong.common.utils.personal.extensions;

import android.util.Log;
import com.jingdong.common.corepage.core.log.JDCLogUtils;
import com.jingdong.common.utils.PersonalSwitchManager;
import com.jingdong.common.utils.monitor.core.CoreMonitorHelper;
import com.jingdong.jdsdk.utils.ResolveException;
import com.jingdong.sdk.oklog.OKLog;
import com.taro.core.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.wangyin.payment.jdpaysdk.tn.TNConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/extensions/LogExtensionsKt.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>handleJDCLog</code></td><td>4</td></tr>
 * <tr><td>2</td><td>public</td><td><code>logD</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>logE</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>logI</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>logV</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>logW</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>logD</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>logE</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>logI</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>logV</code></td><td>3</td></tr>
 * <tr><td>11</td><td>public</td><td><code>logW</code></td><td>3</td></tr>
 * <tr><td>12</td><td>public</td><td><code>logD</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class LogExtensionsKt {
    public static final void handleJDCLog(int index, @Nullable String text, @NotNull Function0<String> msg, @Nullable Function0<? extends Throwable> function0) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        if (function0 != null) {
            try {
                String strInvoke2 = msg.invoke();
                strInvoke = ((Object) strInvoke2) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + Log.getStackTraceString(function0.invoke());
                if (strInvoke == null) {
                    strInvoke = msg.invoke();
                }
            } catch (Throwable error2) {
                CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                return;
            }
        } else {
            strInvoke = msg.invoke();
        }
        JDCLogUtils.log(index, text, strInvoke);
    }

    public static /* synthetic */ void handleJDCLog$default(int index, String text, Function0 msg, Function0 function0, int index12, Object obj) {
        String text2;
        if ((index12 & 1) != 0) {
            index = 4;
        }
        if ((index12 & 8) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        if (function0 != null) {
            try {
                text2 = msg.invoke() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + Log.getStackTraceString((Throwable) function0.invoke());
                if (text2 == null) {
                    text2 = (String) msg.invoke();
                }
            } catch (Throwable error2) {
                CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                return;
            }
        } else {
            text2 = (String) msg.invoke();
        }
        JDCLogUtils.log(index, text, text2);
    }

    public static final void logD(@Nullable String text, @NotNull Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag = OKLog.D;
        Boolean boolValueOf = Boolean.valueOf(flag);
        if (!flag) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            OKLog.d(text, msg.invoke());
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        try {
            JDCLogUtils.log(1, text, msg.invoke());
        } catch (Throwable error2) {
            CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logD$lambda$1$0(Function0 function0) {
        return (String) function0.invoke();
    }

    private static final String logD$lambda$1$1(Lazy<String> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logD$lambda$1$2(Function0 function0) {
        return (String) function0.invoke();
    }

    private static final String logD$lambda$1$3(Lazy<String> lazy) {
        return lazy.getValue();
    }

    public static final void logE(@Nullable String text, @NotNull Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag = OKLog.E;
        Boolean boolValueOf = Boolean.valueOf(flag);
        if (!flag) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            OKLog.e(text, msg.invoke());
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        try {
            JDCLogUtils.log(4, text, msg.invoke());
        } catch (Throwable error2) {
            CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
        }
    }

    public static final void logI(@Nullable String text, @NotNull Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag = OKLog.I;
        Boolean boolValueOf = Boolean.valueOf(flag);
        if (!flag) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            OKLog.i(text, msg.invoke());
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        try {
            JDCLogUtils.log(2, text, msg.invoke());
        } catch (Throwable error2) {
            CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
        }
    }

    public static final void logV(@Nullable String text, @NotNull Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag = OKLog.V;
        Boolean boolValueOf = Boolean.valueOf(flag);
        if (!flag) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            OKLog.v(text, msg.invoke());
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        try {
            JDCLogUtils.log(0, text, msg.invoke());
        } catch (Throwable error2) {
            CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
        }
    }

    public static final void logW(@Nullable String text, @NotNull Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag = OKLog.W;
        Boolean boolValueOf = Boolean.valueOf(flag);
        if (!flag) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            OKLog.w(text, msg.invoke());
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        try {
            JDCLogUtils.log(3, text, msg.invoke());
        } catch (Throwable error2) {
            CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
        }
    }

    public static final void logD(@Nullable String text, @NotNull Function0<String> msg, @Nullable Function0<? extends Throwable> function0) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag = OKLog.D;
        Boolean boolValueOf = Boolean.valueOf(flag);
        if (!flag) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            OKLog.d(text, msg.invoke(), function0 != null ? function0.invoke() : null);
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        if (function0 != null) {
            try {
                String strInvoke2 = msg.invoke();
                strInvoke = ((Object) strInvoke2) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + Log.getStackTraceString(function0.invoke());
                if (strInvoke == null) {
                    strInvoke = msg.invoke();
                }
            } catch (Throwable error2) {
                CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                return;
            }
        } else {
            strInvoke = msg.invoke();
        }
        JDCLogUtils.log(1, text, strInvoke);
    }

    public static final void logE(@Nullable String text, @NotNull Function0<String> msg, @Nullable Function0<? extends Throwable> function0) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag = OKLog.E;
        Boolean boolValueOf = Boolean.valueOf(flag);
        if (!flag) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            OKLog.e(text, msg.invoke(), function0 != null ? function0.invoke() : null);
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        if (function0 != null) {
            try {
                String strInvoke2 = msg.invoke();
                strInvoke = ((Object) strInvoke2) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + Log.getStackTraceString(function0.invoke());
                if (strInvoke == null) {
                    strInvoke = msg.invoke();
                }
            } catch (Throwable error2) {
                CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                return;
            }
        } else {
            strInvoke = msg.invoke();
        }
        JDCLogUtils.log(4, text, strInvoke);
    }

    public static final void logI(@Nullable String text, @NotNull Function0<String> msg, @Nullable Function0<? extends Throwable> function0) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag = OKLog.I;
        Boolean boolValueOf = Boolean.valueOf(flag);
        if (!flag) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            OKLog.i(text, msg.invoke(), function0 != null ? function0.invoke() : null);
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        if (function0 != null) {
            try {
                String strInvoke2 = msg.invoke();
                strInvoke = ((Object) strInvoke2) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + Log.getStackTraceString(function0.invoke());
                if (strInvoke == null) {
                    strInvoke = msg.invoke();
                }
            } catch (Throwable error2) {
                CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                return;
            }
        } else {
            strInvoke = msg.invoke();
        }
        JDCLogUtils.log(2, text, strInvoke);
    }

    public static final void logV(@Nullable String text, @NotNull Function0<String> msg, @Nullable Function0<? extends Throwable> function0) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag = OKLog.V;
        Boolean boolValueOf = Boolean.valueOf(flag);
        if (!flag) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            OKLog.v(text, msg.invoke(), function0 != null ? function0.invoke() : null);
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        if (function0 != null) {
            try {
                String strInvoke2 = msg.invoke();
                strInvoke = ((Object) strInvoke2) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + Log.getStackTraceString(function0.invoke());
                if (strInvoke == null) {
                    strInvoke = msg.invoke();
                }
            } catch (Throwable error2) {
                CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                return;
            }
        } else {
            strInvoke = msg.invoke();
        }
        JDCLogUtils.log(0, text, strInvoke);
    }

    public static final void logW(@Nullable String text, @NotNull Function0<String> msg, @Nullable Function0<? extends Throwable> function0) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag = OKLog.W;
        Boolean boolValueOf = Boolean.valueOf(flag);
        if (!flag) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            OKLog.w(text, msg.invoke(), function0 != null ? function0.invoke() : null);
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        if (function0 != null) {
            try {
                String strInvoke2 = msg.invoke();
                strInvoke = ((Object) strInvoke2) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + Log.getStackTraceString(function0.invoke());
                if (strInvoke == null) {
                    strInvoke = msg.invoke();
                }
            } catch (Throwable error2) {
                CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                return;
            }
        } else {
            strInvoke = msg.invoke();
        }
        JDCLogUtils.log(3, text, strInvoke);
    }

    public static final void logD(@NotNull final Function0<String> var0, @NotNull final Function0<String> var1) {
        Intrinsics.checkNotNullParameter(var0, "var0");
        Intrinsics.checkNotNullParameter(var1, "var1");
        boolean flag = OKLog.D;
        Boolean boolValueOf = Boolean.valueOf(flag);
        if (!flag) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            OKLog.d(logD$lambda$1$1(LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.personal.extensions.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LogExtensionsKt.logD$lambda$1$0(var0);
                }
            })), logD$lambda$1$3(LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.personal.extensions.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LogExtensionsKt.logD$lambda$1$2(var1);
                }
            })));
        }
    }
}
