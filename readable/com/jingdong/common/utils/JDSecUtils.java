package com.jingdong.common.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.UserHandle;
import android.text.TextUtils;
import com.jingdong.common.database.table.FxContentIdTable;
import com.jingdong.common.permission.PermissionHelper;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JDSecUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getRecentTasksReflect</code></td><td>3</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getRefererByAM</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><codegetRefererByActivityField</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getRefererByRecentTask4</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getReferrers</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>init</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getUserAgent</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isOpen</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>hasPermission</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>reRealPackage</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>report</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>report</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDSecUtils {
    private static String TAG = "JDSec.Security.JDSecUtils";
    private static boolean isInit = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static String getRecentTasksReflect(Context context, int index, int index12) {
        if (context == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            Object objInvoke = Class.forName("android.app.ActivityManagerNative").getMethod("getDefault", null).invoke(null, null);
            if (Build.VERSION.SDK_INT >= 28) {
                return "";
            }
            Method declaredMethod = UserHandle.class.getDeclaredMethod("myUserId", null);
            declaredMethod.setAccessible(true);
            Object objInvoke2 = declaredMethod.invoke(null, null);
            Class<?> cls = objInvoke.getClass();
            Class<?> cls2 = Integer.TYPE;
            Method declaredMethod2 = cls.getDeclaredMethod("getRecentTasks", cls2, cls2, cls2);
            declaredMethod2.setAccessible(true);
            List list = (List) declaredMethod2.invoke(objInvoke, Integer.valueOf(index), Integer.valueOf(index12), objInvoke2);
            if (list != null && list.size() != 0) {
                for (int index13 = 0; index13 < list.size(); index13++) {
                    stringBuffer.append(((ActivityManager.RecentTaskInfo) list.get(index13)).baseIntent.getComponent().getPackageName());
                    stringBuffer.append(",");
                }
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
        return stringBuffer.toString();
    }

    private static String getRefererByAM(Activity activity) throws Exception {
        Class<?> cls = Class.forName("android.app.ActivityManagerNative");
        Field declaredField = Activity.class.getDeclaredField("mToken");
        declaredField.setAccessible(true);
        IBinder iBinder = (IBinder) declaredField.get(activity);
        Method method = cls.getMethod("getLaunchedFromUid ", IBinder.class);
        Method method2 = cls.getMethod("getDefault", null);
        method2.setAccessible(true);
        Object objInvoke = method.invoke(method2.invoke(null, null), iBinder);
        String nameForUid = activity.getPackageManager().getNameForUid(((Integer) objInvoke).intValue());
        if (!TextUtils.isEmpty(nameForUid)) {
            return nameForUid == null ? "" : nameForUid;
        }
        return "" + objInvoke;
    }

    private static String getRefererByActivityField(Activity activity) throws Exception {
        Field declaredField = Activity.class.getDeclaredField("mReferrer");
        declaredField.setAccessible(true);
        String text2 = (String) declaredField.get(activity);
        return text2 == null ? "" : text2;
    }

    private static String getRefererByRecentTask4(Activity activity) {
        List<ActivityManager.RecentTaskInfo> recentTasks = ((ActivityManager) activity.getSystemService("activity")).getRecentTasks(4, 0);
        StringBuilder sb2 = new StringBuilder();
        Iterator<ActivityManager.RecentTaskInfo> it = recentTasks.iterator();
        while (it.hasNext()) {
            ComponentName component = it.next().baseIntent.getComponent();
            if (component != null) {
                sb2.append(component.getPackageName());
            }
            sb2.append(",");
        }
        return sb2.toString();
    }

    public static String getReferrers(Activity activity) {
        if (activity == null) {
            return "";
        }
        try {
            int index = Build.VERSION.SDK_INT;
            String refererByRecentTask4 = (index <= 25 && index <= 21) ? getRefererByRecentTask4(activity) : getRefererByActivityField(activity);
            return (!TextUtils.isEmpty(refererByRecentTask4) || index >= 26) ? refererByRecentTask4 : getRefererByAM(activity);
        } catch (Exception error11) {
            error11.printStackTrace();
            return "";
        }
    }

    public static void init() {
        if (isInit) {
            return;
        }
        isInit = true;
        y8.f fVarG = new y8.f.b().h(StatisticsReportUtil.readDeviceUUID()).k(Configuration.getProperty(Configuration.SUB_UNION_ID)).m(Configuration.getProperty(Configuration.UNION_ID)).l(new y8.g() { // from class: com.jingdong.common.utils.JDSecUtils.3
            @Override // y8.g
            public String getUserAgent() {
                return BaseInfo.getUserAgent(y8.c.field73722.getApplicationContext());
            }
        }).j(new y8.b() { // from class: com.jingdong.common.utils.JDSecUtils.2
            @Override // y8.b
            public boolean isOpen() {
                return JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplication());
            }
        }).i(new y8.a() { // from class: com.jingdong.common.utils.JDSecUtils.1
            @Override // y8.a
            public boolean hasPermission() {
                return PermissionHelper.hasLocationPermissionWithScene("basicShoppingProcess", "");
            }
        }).g();
        JSONObject json2 = new JSONObject();
        try {
            json2.put("openall", 1);
            json2.put("fixedinfo", FxContentIdTable.MAX_STORE_COUNT);
            json2.put("cprs", 1);
            json2.put("phoneStatusReadCmd", 1);
            json2.put("ev", "");
            OKLog.i(TAG, String.format("init with config : \n%s\nin jdLib", json2));
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
        Application application = JdSdk.getInstance().getApplication();
        boolean flag = OKLog.I;
        y8.e.a(application, json2, fVarG, flag, flag);
        OKLog.i(TAG, "init finished");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String reRealPackage(Activity activity) {
        try {
            Object objInvoke = ActivityManager.class.getMethod("getService", null).invoke(null, null);
            return activity.getPackageManager().getPackagesForUid(((Integer) objInvoke.getClass().getMethod("getLaunchedFromUid", IBinder.class).invoke(objInvoke, (IBinder) Activity.class.getMethod("getActivityToken", null).invoke(activity, null))).intValue())[0];
        } catch (Exception error11) {
            error11.printStackTrace();
            return "";
        }
    }

    public static void report(final String text2, final Activity activity) {
        ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.JDSecUtils.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JDSecUtils.init();
                    flag8.a.f(text2, JDSecUtils.getReferrers(activity), JDSecUtils.getRecentTasksReflect(activity, 4, 0), JDSecUtils.reRealPackage(activity));
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void report(final String text2, final Activity activity, final Application application) {
        ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.JDSecUtils.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JDSecUtils.init();
                    flag8.a.g(text2, JDSecUtils.getReferrers(activity), JDSecUtils.getRecentTasksReflect(activity, 4, 0), JDSecUtils.reRealPackage(activity), application);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
