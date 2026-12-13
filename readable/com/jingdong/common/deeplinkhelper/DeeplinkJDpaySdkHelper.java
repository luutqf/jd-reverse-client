package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.jingdong.aura.sdk.provided.ProvidedBundleNotFoundActivity;
import com.jingdong.common.jdpay.JDPaySourceUtil;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.common.xbridge.JDPayTraceManager;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.taro.core.react.views.textinput.ReactEditTextInputConnectionWrapper;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeeplinkJDpaySdkHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`isJDPayInit`。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>initTrace</code></td><td>2</td></tr>
 * <tr><td>2</td><td>private</td><td><code>registerActivityLifecycleCallbacks</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>handleJDPayLaunchFailed</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onActivityCreated</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onActivityDestroyed</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onActivityPaused</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onActivityResumed</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onActivitySaveInstanceState</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onActivityStarted</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onActivityStopped</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>startJDPayActivity</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>startJDPayActivityForResult</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startJDPayActivityForResult</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeeplinkJDpaySdkHelper {
    private static String HOST_JDPAY_ACTIVITY = "jdpayactivity";
    public static boolean isJDPayInit = false;

    private static void initTrace(Activity activity, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Context applicationContext = activity != null ? activity.getApplicationContext() : JdSdk.getInstance().getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        JDPayTraceManager.init(applicationContext);
        int iCreateSessionId = JDPayTraceManager.createSessionId(UserUtil.getWJLoginHelper().getA2(), JDPaySourceUtil.getSource(applicationContext));
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length > 0) {
            StringBuilder sb2 = new StringBuilder();
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (stackTraceElement != null) {
                    sb2.append(stackTraceElement.toString());
                    sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                }
            }
            JDPayTraceManager.getSession(iCreateSessionId).development().setEventContent("支付调用堆栈：" + sb2.toString()).i(JDPayTraceManager.JDPAY_CALL_STACK_TRACE + bundle.getString("JDPAY_ENTRANCE_VERIFY"));
        }
        if (activity != null) {
            JDPayTraceManager.getSession(iCreateSessionId).development().setEventContent("支付SDK调起").i(JDPayTraceManager.JDPAY_SDK_LAUNCH_ENTRANCE);
            registerActivityLifecycleCallbacks(activity, iCreateSessionId);
        }
    }

    private static void registerActivityLifecycleCallbacks(@NonNull Activity activity, final int index) {
        final Application application = activity.getApplication();
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.jingdong.common.deeplinkhelper.DeeplinkJDpaySdkHelper.1
            private void handleJDPayLaunchFailed(@NonNull Activity activity2) {
                if (activity2 instanceof ProvidedBundleNotFoundActivity) {
                    return;
                }
                JDPayTraceManager.getSession(index).development().setEventContent("支付SDK调起失败").i(JDPayTraceManager.JDPAY_SDK_LAUNCH_FAILED);
                application.unregisterActivityLifecycleCallbacks(this);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@NonNull Activity activity2, Bundle bundle) {
                if (!"com.jd.lib.jdpaysdk.JDPayActivity".equals(activity2.getClass().getName())) {
                    handleJDPayLaunchFailed(activity2);
                } else {
                    JDPayTraceManager.getSession(index).development().setEventContent("支付SDK调起成功").i(JDPayTraceManager.JDPAY_SDK_LAUNCH_SUCCESS);
                    application.unregisterActivityLifecycleCallbacks(this);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NonNull Activity activity2) {
                handleJDPayLaunchFailed(activity2);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NonNull Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NonNull Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@NonNull Activity activity2, @NonNull Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@NonNull Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NonNull Activity activity2) {
            }
        });
    }

    @Deprecated
    public static void startJDPayActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(10))) {
            initTrace(lv.a.a(context), bundle);
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_JDPAY_ACTIVITY).toString(), bundle);
        }
    }

    public static void startJDPayActivityForResult(Activity activity, Bundle bundle, int index) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(10))) {
            initTrace(activity, bundle);
            DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_JDPAY_ACTIVITY).toString(), bundle, index);
        }
    }

    @Deprecated
    public static void startJDPayActivityForResult(Fragment fragment, Bundle bundle, int index) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(10))) {
            initTrace(fragment != null ? fragment.getActivity() : null, bundle);
            DeepLinkDispatch.startActivityForResult(fragment, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_JDPAY_ACTIVITY).toString(), bundle, index);
        }
    }
}
