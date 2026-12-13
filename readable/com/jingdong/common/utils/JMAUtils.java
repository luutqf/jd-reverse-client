package com.jingdong.common.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.UserHandle;
import android.text.TextUtils;
import com.jd.mall.kmp.unifiedstorage.JDBusinessDomain;
import com.jd.mall.kmp.unifiedstorage.JDUnifiedStorage;
import com.jd.stat.bot.BlogUtil;
import com.jd.stat.security.jma.JMA;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleOption;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.lbs.jdlocation.JDLocationCache;
import com.jingdong.common.lbs.jdlocation.JDLocationCacheOption;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import com.jingdong.union.common.config.UnionConstants;
import com.wangyin.payment.jdpaysdk.util.JDPayDeviceUtil;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JMAUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（25 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>JMAReportForLocationUpdate</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>JMAReportForScene</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>JMAReportReferrerForInterfaceActivity</code></td><td>4</td></tr>
 * <tr><td>5</td><td>public</td><td><code>JMAReportReferrerForMainActivity</code></td><td>2</td></tr>
 * <tr><td>6</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>c</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>d</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>execute</code></td><td>1</td></tr>
 * <tr><td>10</td><td>private</td><td><code>e</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getBlog</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getCustomCtrl</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getRecentTasksReflect</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getRefererByRecentTask4</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getReferrers</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>initJMATrack</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>privacyOn</code></td><td>0</td></tr>
 * <tr><td>18</td><td>private</td><td><code>b</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>c</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getBlog</code></td><td>1</td></tr>
 * <tr><td>21</td><td>private</td><td><code>a</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>b</code></td><td>2</td></tr>
 * <tr><td>23</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>24</td><td>private</td><td><code>b</code></td><td>0</td></tr>
 * <tr><td>25</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JMAUtils {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static JDBusinessDomain jDBusinessDomainField;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Executor executorField = getD();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String stringField9 = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String stringField10 = "100";

    class getAByString implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String field37775;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String field37776;

        getAByString(String text2, String text22) {
            this.field37775 = text2;
            this.field37776 = text22;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OKLog.D) {
                    OKLog.d("JMAUtils", "reportforscene sid:" + this.field37775 + " bid:" + this.field37776);
                }
                JMA.triggerEvent(JdSdk.getInstance().getApplicationContext(), "ReportLoginScene", "{\"sceneId\":\"" + this.field37775 + "\",\"businessId\":\"" + this.field37776 + "\"}");
            } catch (Throwable error2) {
                if (OKLog.D) {
                    OKLog.d("JMAUtils", error2);
                }
            }
        }
    }

    class getB implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JDLocation field37777;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Boolean field37778;

        getB(JDLocation jDLocation, Boolean bool) {
            this.field37777 = jDLocation;
            this.field37778 = bool;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OKLog.D) {
                    OKLog.d("JMAUtils", "report location update.");
                }
                JMA.triggerLocationUpdate(JdSdk.getInstance().getApplicationContext(), String.valueOf(this.field37777.getLat()), String.valueOf(this.field37777.getLng()), this.field37778);
            } catch (Throwable error2) {
                if (OKLog.D) {
                    OKLog.d("JMAUtils", error2);
                }
            }
        }
    }

    class getC implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String field37779;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity field37780;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String field37781;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String field37782;

        getC(String text2, Activity activity, String text22, String text3) {
            this.field37779 = text2;
            this.field37780 = activity;
            this.field37781 = text22;
            this.field37782 = text3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jsonObjectB = JMAUtils.b(this.field37779, this.field37780);
                if (jsonObjectB != null) {
                    try {
                        jsonObjectB.put("openapp_param", this.field37781);
                        jsonObjectB.put("openapp_action", this.field37782);
                        jsonObjectB.put("addScreenTime", true);
                    } catch (Exception error11) {
                        if (OKLog.D) {
                            OKLog.d("JMAUtils", error11);
                        }
                    }
                }
                JMA.report(JdSdk.getInstance().getApplication(), jsonObjectB);
                if (OKLog.D) {
                    OKLog.d("JMAUtils", "JMAReportReferrerForMainActivity InterfaceActivityStartTime setStringKV");
                }
                JMAUtils.c().setStringKV(String.valueOf(System.currentTimeMillis()), "InterfaceActivityStartTime");
                if (OKLog.D) {
                    OKLog.d("JMAUtils", "JMAReportReferrerForInterfaceActivity InterfaceActivityStartTime getStringKV=" + JMAUtils.c().getStringKV("InterfaceActivityStartTime"));
                }
            } catch (Throwable error2) {
                if (OKLog.D) {
                    OKLog.d("JMAUtils", error2);
                }
            }
        }
    }

    class getD implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String field37783;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity field37784;

        getD(String text2, Activity activity) {
            this.field37783 = text2;
            this.field37784 = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JMA.report(JdSdk.getInstance().getApplication(), JMAUtils.b(this.field37783, this.field37784));
                if (OKLog.D) {
                    OKLog.d("JMAUtils", "JMAReportReferrerForMainActivity MainActivityStartTime setStringKV");
                }
                JMAUtils.c().setStringKV(String.valueOf(System.currentTimeMillis()), "MainActivityStartTime");
                if (OKLog.D) {
                    OKLog.d("JMAUtils", "JMAReportReferrerForMainActivity MainActivityStartTime getStringKV=" + JMAUtils.c().getStringKV("MainActivityStartTime"));
                }
            } catch (Throwable error2) {
                if (OKLog.D) {
                    OKLog.d("JMAUtils", error2);
                }
            }
        }
    }

    class JMAReportCustomCtrlRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List field37785;

        JMAReportCustomCtrlRunnable(List list) {
            this.field37785 = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OKLog.D) {
                OKLog.d("JMAUtils", "getCustomCtrl request");
            }
            JMA.getCustomCtrl((String[]) this.field37785.toArray(new String[0]));
        }
    }

    public static void JMAReportForLocationUpdate(JDLocation jDLocation, Boolean bool) {
        Executor executor = executorField;
        if (executor != null) {
            executor.execute(new getB(jDLocation, bool));
        }
    }

    public static void JMAReportForScene(String text2, String text22) {
        Executor executor = executorField;
        if (executor != null) {
            executor.execute(new getAByString(text2, text22));
        }
    }

    public static void JMAReportReferrerForInterfaceActivity(String text2, Activity activity, String text22, String text3) {
        try {
            if (OKLog.D) {
                OKLog.d("JMAUtils", "JMAReportReferrerForInterfaceActivity eventid=" + text2);
            }
            JMA.updateRefer(JMA.getReferrers(activity));
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d("JMAUtils", error2);
            }
        }
        Executor executor = executorField;
        if (executor != null) {
            executor.execute(new getC(text2, activity, text22, text3));
        }
    }

    public static void JMAReportReferrerForMainActivity(String text2, Activity activity) {
        try {
            if (OKLog.D) {
                OKLog.d("JMAUtils", "JMAReportReferrerForMainActivity eventid=" + text2);
            }
            JMA.updateRefer(JMA.getReferrers(activity));
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d("JMAUtils", error2);
            }
        }
        Executor executor = executorField;
        if (executor != null) {
            executor.execute(new getD(text2, activity));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int getAByString(Context context) {
        boolean zIsInteractive;
        try {
            zIsInteractive = ((PowerManager) context.getSystemService("power")).isInteractive();
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d("JMAUtils", error11);
            }
            zIsInteractive = 0;
        }
        return !zIsInteractive;
    }

    private static int getC(Context context) {
        try {
            int state = ((DisplayManager) context.getSystemService("display")).getDisplays()[0].getState();
            if (state == 0) {
                return 3;
            }
            if (state == 1) {
                return 0;
            }
            if (state == 2) {
                return 1;
            }
            if (state == 3 || state == 4) {
                return 2;
            }
            return state;
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d("JMAUtils", error11);
            }
            return 3;
        }
    }

    private static Executor getD() {
        return new Executor() { // from class: com.jingdong.common.utils.t
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                JMAUtils.a(runnable);
            }
        };
    }

    private static void getE() {
        try {
            String text2 = JDMobileConfig.getInstance().getConfig("ClientRiskModelConfig", "RiskClientScopeConfig", "clientRiskConfigversion", "") + "_" + BaseInfo.getAppVersionName();
            JMA.setEndAIVersionCache(text2);
            if (OKLog.D) {
                OKLog.d("JMAUtils", "setEndAIVersionCache endAIVersion=" + text2);
            }
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e("JMAUtils", "setEndAIVersionCache Exception=" + error11.getMessage());
            }
        }
    }

    @Deprecated
    public static String getBlog() {
        return getBlog(false);
    }

    public static void getCustomCtrl() {
        try {
            ArrayList arrayList = new ArrayList();
            if (OKLog.D) {
                OKLog.d("JMAUtils", "getCustomCtrl endAI isEndAIOpen=" + JMA.isEndAIOpen() + " checkEndAIVersion=" + getB() + " oldVersion=" + JMA.getEndAIVersion());
            }
            if (JMA.isEndAIOpen() && getB()) {
                if (OKLog.D) {
                    OKLog.d("JMAUtils", "getCustomCtrl addScene endAI");
                }
                arrayList.add(JDRiskHandleOption.SOURCE_ENDAI);
                getE();
            }
            if (arrayList.isEmpty()) {
                return;
            }
            if (OKLog.D) {
                OKLog.d("JMAUtils", "getCustomCtrl sceneSize=" + arrayList.size());
            }
            int iNextInt = new Random().nextInt(3) + 1;
            if (OKLog.D) {
                OKLog.d("JMAUtils", "getCustomCtrl randomDelaySecond=" + iNextInt + "s");
            }
            ThreadManager.light().postDelay(new JMAReportCustomCtrlRunnable(arrayList), iNextInt * 1000);
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d("JMAUtils", "getCustomCtrl Exception=" + error11.getMessage());
            }
        }
    }

    public static String getRecentTasksReflect(Context context, int index, int index12) {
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
            if (OKLog.D) {
                OKLog.d("JMAUtils", error11);
            }
        }
        return stringBuffer.toString();
    }

    public static String getRefererByRecentTask4(Activity activity) {
        if (OKLog.D) {
            OKLog.d("JMAUtils", "getRefererByRecentTask() called with: openingActivity = [" + activity + "]");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("recentTaskStartTime = ");
            sb2.append(System.currentTimeMillis());
            OKLog.d("JMAUtils", sb2.toString());
        }
        List<ActivityManager.RecentTaskInfo> recentTasks = ((ActivityManager) activity.getSystemService("activity")).getRecentTasks(4, 0);
        StringBuilder sb3 = new StringBuilder();
        Iterator<ActivityManager.RecentTaskInfo> it = recentTasks.iterator();
        while (it.hasNext()) {
            ComponentName component = it.next().baseIntent.getComponent();
            if (component != null) {
                sb3.append(component.getPackageName());
            }
            sb3.append(",");
        }
        if (OKLog.D) {
            OKLog.d("JMAUtils", "recentTaskEndTime = " + System.currentTimeMillis());
        }
        return sb3.toString();
    }

    public static String getReferrers(Activity activity) {
        return JMA.getReferrers(activity);
    }

    @Deprecated
    public static void initJMATrack() {
    }

    public static void privacyOn() {
        try {
            String deviceUUID = StatisticsReportUtil.readDeviceUUID();
            JSONObject json2 = new JSONObject();
            json2.put("devicecode", deviceUUID);
            json2.put("eventid", "PrivacyOn");
            JMA.forceRefresh(JdSdk.getInstance().getApplication(), json2);
        } catch (Exception unused) {
        }
    }

    private static int getB(Context context) {
        try {
            return ((KeyguardManager) context.getSystemService("keyguard")).isKeyguardLocked() ? 1 : 0;
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d("JMAUtils", error11);
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JDBusinessDomain getC() {
        if (jDBusinessDomainField == null) {
            jDBusinessDomainField = JDUnifiedStorage.INSTANCE.getStorageBusinessDomain("JMAKV", false, "");
        }
        return jDBusinessDomainField;
    }

    @Deprecated
    public static String getBlog(boolean flag) {
        try {
            return BlogUtil.getBlog(LoginUserBase.getUserPin(), stringField9, flag);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String getAByString(Context context, String text2) {
        String[] strArrSplit;
        Signature signature;
        if (TextUtils.isEmpty(text2) || context == null || (strArrSplit = text2.split(",")) == null || strArrSplit.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (String text22 : strArrSplit) {
            try {
                if (!TextUtils.isEmpty(text22) && !getAByString(text22)) {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(text22, 64);
                    String text3 = packageInfo.versionName;
                    long value = packageInfo.lastUpdateTime;
                    Signature[] signatureArr = packageInfo.signatures;
                    String strA = (signatureArr == null || signatureArr.length <= 0 || (signature = signatureArr[0]) == null) ? "" : getAByString(signature.toByteArray());
                    sb2.append(text22);
                    sb2.append("###");
                    sb2.append(text3);
                    sb2.append("###");
                    sb2.append(value);
                    sb2.append("###");
                    sb2.append(strA);
                    sb2.append("###");
                    sb2.append("0");
                    sb2.append("$$$");
                }
            } catch (Exception error11) {
                if (OKLog.D) {
                    OKLog.d("JMAUtils", error11);
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject getB(String text2, Activity activity) {
        String userPin = LoginUserBase.getUserPin();
        String deviceUUID = StatisticsReportUtil.readDeviceUUID();
        JSONObject json2 = new JSONObject();
        JDLocationCacheOption jDLocationCacheOption = new JDLocationCacheOption();
        jDLocationCacheOption.setBusinessId("03b05847ea061aff507a5eedda9b5e29");
        JDLocation location = JDLocationCache.getInstance().getLocation(jDLocationCacheOption);
        try {
            String referrers = getReferrers(activity);
            stringField9 = referrers;
            json2.put("devicecode", deviceUUID);
            json2.put("eventid", text2);
            json2.put("uid", userPin);
            json2.put(JDMtaUtils.LON, location.getLng() + "");
            json2.put("lat", location.getLat() + "");
            json2.put(UnionConstants.BUNDLE_REFER, referrers);
            json2.put("referDetail", getAByString(activity, referrers));
            json2.put("screenStatus", getC(activity));
            json2.put("isKeyguardLocked", getB(activity));
            json2.put("isInteractive", getAByString(activity));
            json2.put("api_level", Build.VERSION.SDK_INT);
            json2.put("MainActivityStartTime", getC().getStringKV("MainActivityStartTime"));
            json2.put("InterfaceActivityStartTime", getC().getStringKV("InterfaceActivityStartTime"));
            json2.put("rt", getRecentTasksReflect(activity, 4, 0));
            if (OKLog.D) {
                OKLog.d("JMAUtils", "refer == " + getReferrers(activity) + " MainActivityStartTime=" + json2.optString("MainActivityStartTime") + " InterfaceActivityStartTime=" + json2.optString("InterfaceActivityStartTime"));
            }
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d("JMAUtils", error11);
            }
        }
        return json2;
    }

    private static String getAByString(byte[] bytes) {
        if (bytes.length == 0) {
            return "";
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(bytes);
            byte[] bytesDigest = messageDigest.digest();
            char[] cArr2 = new char[bytesDigest.length * 2];
            int index = 0;
            for (byte b11 : bytesDigest) {
                int index12 = index + 1;
                cArr2[index] = cArr[(b11 >>> 4) & 15];
                index += 2;
                cArr2[index12] = cArr[b11 & 15];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean getB() {
        try {
            String endAIVersion = JMA.getEndAIVersion();
            String text2 = JDMobileConfig.getInstance().getConfig("ClientRiskModelConfig", "RiskClientScopeConfig", "clientRiskConfigversion", "") + "_" + BaseInfo.getAppVersionName();
            if (OKLog.D) {
                OKLog.d("JMAUtils", "checkEndAIVersion oldVersion=" + endAIVersion + " newVersion=" + text2);
            }
            return (TextUtils.isEmpty(text2) || text2.equalsIgnoreCase(endAIVersion)) ? false : true;
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e("JMAUtils", "checkEndAIVersion Exception=" + error11.getMessage());
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void getAByString(Runnable runnable) {
        ThreadManager.light().post(runnable);
    }

    private static boolean getAByString(String text2) {
        String[] strArr = {"com.jingdong.app.mall", JDPayDeviceUtil.PACKAGE_NAME_JR, "com.jingdong.pdj", "com.jd.app.reader", "com.jingdong.app.reader", JDPayDeviceUtil.PACKAGE_NAME_YHD, "com.jd.waimai"};
        for (int index = 0; index < 7; index++) {
            if (TextUtils.equals(text2, strArr[index])) {
                return true;
            }
        }
        return false;
    }
}
