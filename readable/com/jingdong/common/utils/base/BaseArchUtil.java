package com.jingdong.common.utils.base;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jd.framework.json.JDJSON;
import com.jd.lib.un.utils.UnAndroidUtils;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.cleanmvp.ui.BaseFragment;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.utils.ABTestUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.auraSetting.AuraBundleConfig;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/base/BaseArchUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MTA_KEY_PAGE_ROLLBACK`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>appendIntentMsg</code></td><td>3</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getBundleStr</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getFloatingView</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getReferer</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getRollbackPVTag</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>needAddConfigChangeObserverView</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>sendStartUpMta</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>sendStartUpMtaAsync</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>useFloatingView</code></td><td>0</td></tr>
 * <tr><td>11</td><td>private</td><td><code>useStartUpMta</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class BaseArchUtil {
    static final String EVENT_ID_STARTUP = "Startup_Source";
    public static final String MTA_KEY_PAGE_ROLLBACK = "ma_is_rollback";
    private static final String TAG = "BaseArchUtil";
    private static boolean loadStatus = false;
    private static Method methodGetArchFroingView;
    private static AtomicBoolean startUpMtaObtainStatus = new AtomicBoolean(false);
    private static boolean useStartUpMta = false;
    private static AtomicBoolean obtainConfigChangeHandleStatus = new AtomicBoolean(false);
    private static boolean useConfigChangeHandle = false;

    private static void appendIntentMsg(JSONObject json2, Intent intent, boolean flag) {
        String bundleStr = "";
        try {
            if (intent == null) {
                if (!flag) {
                    json2.put("intentStr", "");
                }
                json2.put(flag ? "selectorIntentData" : "intentData", "");
                json2.put(flag ? "selectorBundleExtra" : "bundleExtra", "");
                return;
            }
            if (!flag) {
                json2.put("intentStr", intent.toString());
            }
            Uri data = intent.getData();
            json2.put(flag ? "selectorIntentData" : "intentData", data == null ? "" : Uri.decode(data.toString()));
            Bundle extras = intent.getExtras();
            String text2 = flag ? "selectorBundleExtra" : "bundleExtra";
            if (extras != null) {
                bundleStr = getBundleStr(intent.getExtras());
            }
            json2.put(text2, bundleStr);
        } catch (Throwable unused) {
        }
    }

    private static String getBundleStr(Bundle bundle) {
        int index;
        StringBuilder sb2 = new StringBuilder();
        if (bundle != null) {
            sb2.append("{");
            for (String text2 : bundle.keySet()) {
                sb2.append(TNConstants.Q_MARK);
                sb2.append(text2);
                sb2.append("\":");
                Object obj = bundle.get(text2);
                if (obj == null || !(obj instanceof Bundle)) {
                    sb2.append(TNConstants.Q_MARK);
                    sb2.append(obj.toString());
                    sb2.append(TNConstants.Q_MARK);
                } else {
                    sb2.append(getBundleStr((Bundle) obj));
                }
                sb2.append(",");
            }
            int length = sb2.length();
            if (length > 1 && sb2.lastIndexOf(",") == (index = length - 1)) {
                sb2.setLength(index);
            }
            sb2.append("}");
        }
        return sb2.toString();
    }

    @NonNull
    public static ArchFloatingView getFloatingView(Activity activity) {
        if (!JdSdk.getInstance().getBuildConfigDebug()) {
            return null;
        }
        if (!loadStatus) {
            try {
                String bundleNameFromBundleId = AuraBundleInfos.getBundleNameFromBundleId(2);
                if (!TextUtils.isEmpty(bundleNameFromBundleId) && !AuraBundleConfig.getInstance().isBundleLoaded(bundleNameFromBundleId)) {
                    AuraBundleConfig.getInstance().loadBundle(bundleNameFromBundleId);
                }
                methodGetArchFroingView = JdSdk.getInstance().getApplicationContext().getClassLoader().loadClass("com.jd.lib.fairy.custom.BaseArchFloatingViewHelper").getMethod("getArchFloatingView", Activity.class);
            } catch (Throwable unused) {
            }
            loadStatus = true;
        }
        Method method = methodGetArchFroingView;
        if (method == null) {
            return null;
        }
        try {
            return (ArchFloatingView) method.invoke(null, activity);
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String getReferer(Activity activity) {
        if (activity == null) {
            return "";
        }
        ComponentName callingActivity = activity.getCallingActivity();
        String packageName = callingActivity != null ? callingActivity.getPackageName() : "";
        if (TextUtils.isEmpty(packageName)) {
            try {
                Field declaredField = Activity.class.getDeclaredField("mReferrer");
                declaredField.setAccessible(true);
                packageName = (String) declaredField.get(activity);
            } catch (Throwable unused) {
            }
        }
        if (OKLog.D) {
            OKLog.d(TAG, "getReferer()::" + packageName);
        }
        return packageName;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public static String getRollbackPVTag(Object obj) {
        String text2 = "";
        if (obj == null) {
            return "";
        }
        if (obj instanceof BaseActivity) {
            if (((BaseActivity) obj).getManualResume()) {
                text2 = "0";
            } else {
                text2 = "1";
            }
        } else if (obj instanceof BaseFragment) {
            if (((BaseFragment) obj).getManualResume()) {
                text2 = "0";
            } else {
                text2 = "1";
            }
        }
        OKLog.d(TAG, obj.toString() + " getRollbackPVTag::" + text2);
        return text2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendStartUpMtaAsync$0(WeakReference weakReference) {
        sendStartUpMta((Activity) weakReference.get());
    }

    public static boolean needAddConfigChangeObserverView() {
        boolean flag = false;
        if (obtainConfigChangeHandleStatus.compareAndSet(false, true)) {
            boolean zEquals = "1".equals(JDMobileConfig.getInstance().getConfig(ABTestUtils.KEY_BASE_ARCH_CONFIG_NAMESPACE, "configChangeObserve", "enable", "1"));
            useConfigChangeHandle = zEquals;
            if (zEquals) {
                boolean zContains = JDJSON.parseArray(JDMobileConfig.getInstance().getConfig(ABTestUtils.KEY_BASE_ARCH_CONFIG_NAMESPACE, "configChangeObserve", "brandList", "[\"huawei\",\"xiaomi\"]")).contains(BaseInfo.getDeviceManufacture().toLowerCase());
                boolean flag12 = UnAndroidUtils.getDeviceType() > 1;
                if (zContains && flag12) {
                    flag = true;
                }
                useConfigChangeHandle = flag;
            }
        }
        return useConfigChangeHandle;
    }

    public static void sendStartUpMta(Activity activity) {
        if (activity != null) {
            try {
                if (useStartUpMta()) {
                    String referer = getReferer(activity);
                    if (TextUtils.equals(activity.getPackageName(), referer)) {
                        if (OKLog.D) {
                            OKLog.d(TAG, "sendStartUpMta referer equals jd packagename,then return!");
                            return;
                        }
                        return;
                    }
                    String canonicalName = activity.getClass().getCanonicalName();
                    JSONObject json2 = new JSONObject();
                    json2.put("packagename", referer);
                    json2.put("page_name", canonicalName);
                    Intent intent = activity.getIntent();
                    appendIntentMsg(json2, intent, false);
                    appendIntentMsg(json2, intent == null ? null : intent.getSelector(), true);
                    JDMtaUtils.sendExposureDataWithExt(JdSdk.getInstance().getApplicationContext(), EVENT_ID_STARTUP, "", "", canonicalName, "", json2.toString(), null);
                    if (OKLog.D) {
                        OKLog.d(TAG, "sendStartUpMta successfully send Startup_Source mta!");
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void sendStartUpMtaAsync(final WeakReference<Activity> weakReference) {
        if (weakReference == null || !useStartUpMta()) {
            return;
        }
        ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.base.a
            @Override // java.lang.Runnable
            public final void run() {
                BaseArchUtil.lambda$sendStartUpMtaAsync$0(weakReference);
            }
        });
    }

    public static boolean useFloatingView() {
        return JdSdk.getInstance().getBuildConfigDebug() && SharedPreferencesUtil.getSharedPreferences().getBoolean("show_floating_view", false);
    }

    private static boolean useStartUpMta() {
        if (startUpMtaObtainStatus.compareAndSet(false, true)) {
            useStartUpMta = TextUtils.equals("1", JDMobileConfig.getInstance().getConfig(ABTestUtils.KEY_BASE_ARCH_CONFIG_NAMESPACE, ABTestUtils.KEY_PARAM_THIRD_START_UP, "enable", "1"));
        }
        return useStartUpMta;
    }
}
