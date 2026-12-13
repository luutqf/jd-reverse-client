package com.jingdong.common.utils.personal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.common.deeplinkhelper.DeepLinkCommuneHelper;
import com.jingdong.common.permission.PermissionHelper;
import com.jingdong.common.promotelogin.PromoteChannelInfo;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import com.taro.api.module.api.TaroClipboardModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/PersonalPermissionHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>generateBundle</code></td><td>3</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getContext</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getTipMsg</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getTipMsgList</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getTitleMsg</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getTitleMsgList</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>hasPermission</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>hasPermissions</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>requestCommonPermission</code></td><td>4</td></tr>
 * <tr><td>11</td><td>public</td><td><code>requestCommonPermissions</code></td><td>4</td></tr>
 * <tr><td>12</td><td>public</td><td><code>requestPermission</code></td><td>6</td></tr>
 * <tr><td>13</td><td>public</td><td><code>requestPermissions</code></td><td>6</td></tr>
 * <tr><td>14</td><td>public</td><td><code>requestRecordAudio</code></td><td>3</td></tr>
 * <tr><td>15</td><td>public</td><td><code>generateBundle</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalPermissionHelper {

    @NotNull
    private static final String TAG = "PersonalPermissionHelper";

    @NotNull
    public static final PersonalPermissionHelper INSTANCE = new PersonalPermissionHelper();

    /* JADX INFO: renamed from: context$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy context = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.personal.u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PersonalPermissionHelper.context_delegate$lambda$0();
        }
    });

    private PersonalPermissionHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context context_delegate$lambda$0() {
        return JdSdk.getInstance().getApplicationContext();
    }

    @JvmStatic
    @Nullable
    public static final Bundle generateBundle(@Nullable String moduleName, @Nullable String className, @Nullable String methodName) {
        return PermissionHelper.generateBundle(moduleName, className, methodName, true);
    }

    private final Context getContext() {
        Object value = context.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    @JvmStatic
    @Nullable
    public static final String getTipMsg(@Nullable String permission) {
        Context context2;
        int index;
        String string;
        if (permission == null) {
            return null;
        }
        int iHashCode = permission.hashCode();
        if (iHashCode != -1561629405) {
            if (iHashCode != 604372044) {
                if (iHashCode == 1831139720 && permission.equals("android.permission.RECORD_AUDIO")) {
                    context2 = INSTANCE.getContext();
                    index = vg0.d.field71568;
                    string = context2.getString(index);
                }
            } else if (permission.equals("android.settings.action.MANAGE_OVERLAY_PERMISSION")) {
                context2 = INSTANCE.getContext();
                index = vg0.d.field71566;
                string = context2.getString(index);
            }
            string = null;
        } else if (permission.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
            context2 = INSTANCE.getContext();
            index = vg0.d.field71566;
            string = context2.getString(index);
        } else {
            string = null;
        }
        if (string == null) {
            return null;
        }
        return string;
    }

    @JvmStatic
    @Nullable
    public static final List<String> getTipMsgList(@Nullable String[] permissions) {
        ArrayList arrayList = null;
        if (permissions != null) {
            if (permissions.length == 0) {
                permissions = null;
            }
            if (permissions != null) {
                arrayList = new ArrayList();
                for (String text : permissions) {
                    String tipMsg = getTipMsg(text);
                    if (tipMsg == null) {
                        tipMsg = "";
                    }
                    arrayList.add(tipMsg);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    @JvmStatic
    @Nullable
    public static final String getTitleMsg(@Nullable String permission) {
        Context context2;
        int index;
        String string;
        if (permission == null) {
            return null;
        }
        int iHashCode = permission.hashCode();
        if (iHashCode != -1561629405) {
            if (iHashCode != 604372044) {
                if (iHashCode == 1831139720 && permission.equals("android.permission.RECORD_AUDIO")) {
                    context2 = INSTANCE.getContext();
                    index = vg0.d.field71569;
                    string = context2.getString(index);
                }
            } else if (permission.equals("android.settings.action.MANAGE_OVERLAY_PERMISSION")) {
                context2 = INSTANCE.getContext();
                index = vg0.d.field71567;
                string = context2.getString(index);
            }
            string = null;
        } else if (permission.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
            context2 = INSTANCE.getContext();
            index = vg0.d.field71567;
            string = context2.getString(index);
        } else {
            string = null;
        }
        if (string == null) {
            return null;
        }
        return string;
    }

    @JvmStatic
    @Nullable
    public static final List<String> getTitleMsgList(@Nullable String[] permissions) {
        ArrayList arrayList = null;
        if (permissions != null) {
            if (permissions.length == 0) {
                permissions = null;
            }
            if (permissions != null) {
                arrayList = new ArrayList();
                for (String text : permissions) {
                    String titleMsg = getTitleMsg(text);
                    if (titleMsg == null) {
                        titleMsg = "";
                    }
                    arrayList.add(titleMsg);
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean hasPermission(@Nullable Activity activity, @Nullable String permission) {
        return PermissionHelper.hasPermission(activity, permission);
    }

    @JvmStatic
    public static final boolean hasPermissions(@Nullable Activity activity, @Nullable List<String> permissions) {
        return PermissionHelper.hasPermission(activity, permissions);
    }

    @JvmStatic
    public static final void requestCommonPermission(@Nullable Activity activity, @Nullable String permission, @Nullable Bundle bundle, @Nullable PermissionHelper.PermissionResultCallBack callBack) {
        requestPermission(activity, bundle, permission, callBack, getTitleMsg(permission), getTipMsg(permission));
    }

    @JvmStatic
    public static final void requestCommonPermissions(@Nullable Activity activity, @Nullable List<String> permissions, @Nullable Bundle bundle, @Nullable PermissionHelper.PermissionResultCallBack callBack) {
        requestPermissions(activity, bundle, permissions, callBack, getTitleMsgList(permissions != null ? (String[]) permissions.toArray(new String[0]) : null), getTipMsgList(permissions != null ? (String[]) permissions.toArray(new String[0]) : null));
    }

    @JvmStatic
    public static final void requestPermission(@Nullable Activity activity, @Nullable Bundle bundle, @Nullable String permission, @Nullable PermissionHelper.PermissionResultCallBack callBack, @Nullable String titleMsg, @Nullable String tipMsg) {
        try {
            if (!hasPermission(activity, permission)) {
                PermissionHelper.requestPermission(activity, bundle, permission, callBack, titleMsg, tipMsg);
            } else if (callBack != null) {
                callBack.onGranted();
            }
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d(TAG, "PersonalPermissionHelper requestPermission error" + error11);
            }
        }
    }

    @JvmStatic
    public static final void requestPermissions(@Nullable Activity activity, @Nullable Bundle bundle, @Nullable List<String> permissions, @Nullable PermissionHelper.PermissionResultCallBack callBack, @Nullable List<String> titleMsg, @Nullable List<String> tipMsg) {
        try {
            if (!hasPermissions(activity, permissions)) {
                PermissionHelper.requestPermission(activity, bundle, permissions, callBack, titleMsg, tipMsg);
            } else if (callBack != null) {
                callBack.onGranted();
            }
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d(TAG, "PersonalPermissionHelper requestPermissions error" + error11);
            }
        }
    }

    @JvmStatic
    public static final void requestRecordAudio(@Nullable Activity activity, @Nullable Bundle bundle, @Nullable PermissionHelper.PermissionResultCallBack callBack) {
        requestPermission(activity, bundle, "android.permission.RECORD_AUDIO", callBack, getTitleMsg("android.permission.RECORD_AUDIO"), getTipMsg("android.permission.RECORD_AUDIO"));
    }

    @JvmStatic
    @Nullable
    public static final Bundle generateBundle(@Nullable String moduleName, @Nullable String className, @Nullable String methodName, boolean isInitiative) {
        return PermissionHelper.generateBundle(moduleName, className, methodName, isInitiative);
    }
}
