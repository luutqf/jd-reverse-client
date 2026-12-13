package com.jd.security.ccc;

import android.content.Context;
import android.location.Location;
import android.os.Parcel;
import android.text.TextUtils;
import com.jd.lib.un.utils.CommonConstants;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 逆向注释：`com/jd/security/ccc/CcManager.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <LifecycleDispatcher>公开字段（前 12）：`GLOBAL_SEPARATOR`、`SUCCESS_RETURN`、`USER_NUM`、`mDualAppEnable`、`mExpectLen`、`mInstanceOppoSw`、`mUseSoftwareSandbox`。
 *
 * <h3>成员方法（21 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onError</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onReady</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onFinished</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>consumeMissedInit</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getTEEMeta</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getVendorIndexFromCommand</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getVersion</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>initAsync</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>initWithConfigAsync</code></td><td>4</td></tr>
 * <tr><td>10</td><td>public</td><td><code>invoke</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>invokeAsync</code></td><td>3</td></tr>
 * <tr><td>12</td><td>public</td><td><code>isHonor</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>isInitSuccess</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isInitSuccessInternal</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isOppo</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isSupported</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isVivo</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>isXiaomi</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>locationToBytes</code></td><td>1</td></tr>
 * <tr><td>20</td><td>private</td><td><code>wrapCcCallback</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CcManager {
    static final String EMPTY_CALLBACK_MESSAGE = "empty callback, return without doing anything";
    public static final String GLOBAL_SEPARATOR = "|";
    static final String HTTP = "http";
    public static final String SUCCESS_RETURN = "0x0";
    public static final int USER_NUM = 7;
    static volatile CcInterfaceHandler mCc = null;
    static volatile Context mContext = null;
    public static volatile boolean mDualAppEnable = false;
    static int mErrorCode = 0;
    static String mErrorMessage = "";
    public static volatile String mExpectLen = null;
    public static volatile boolean mInstanceOppoSw = false;
    static volatile boolean mOppoPvmInitEnable = false;
    static final AtomicReference<c> mInitState = new AtomicReference<>(c.PENDING);
    public static volatile boolean mUseSoftwareSandbox = false;

    public class CcInvokeFailureTask implements com.jd.security.ccc.CcErrorCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduledFuture field23320;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ScheduledExecutorService field23321;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.jd.security.ccc.CcErrorCallback field23322;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int field23323;

        public CcInvokeFailureTask(ScheduledFuture scheduledFuture, ScheduledExecutorService scheduledExecutorService, com.jd.security.ccc.CcErrorCallback aVar, int index) {
            this.field23320 = scheduledFuture;
            this.field23321 = scheduledExecutorService;
            this.field23322 = aVar;
            this.field23323 = index;
        }

        @Override // com.jd.security.ccc.CcErrorCallback
        public void onError(int index, String text2) {
            this.field23320.cancel(true);
            androidx.lifecycle.i.a(CcManager.mInitState, c.PENDING, c.DONE);
            this.field23321.shutdown();
            CcManager.mErrorCode = index;
            CcManager.mErrorMessage = text2;
            this.field23322.onError(index, text2);
            if (index == -16777215) {
                return;
            }
            HashMap map = new HashMap(this.field23323);
            map.put("code", "0x" + Integer.toHexString(index));
            map.put("message", "Failed to init TEE: " + text2);
            if (ds.a.f() || CcManager.mUseSoftwareSandbox || !TextUtils.equals(text2, "cc is not supported")) {
                JDReportInterfaceReportCustomDataInvoker.a(map);
            }
        }

        @Override // com.jd.security.ccc.CcErrorCallback
        public void onReady() {
            this.field23320.cancel(true);
            c andSet = CcManager.mInitState.getAndSet(c.DONE);
            this.field23321.shutdown();
            this.field23322.onReady();
            LifecycleDispatcher.k();
            if (andSet == c.MISSED) {
                JdgBackfillReporter.getCByContext(CcManager.mContext);
            }
            HashMap map = new HashMap(this.field23323);
            map.put("code", "0");
            map.put("message", "TEE is ready");
            JDReportInterfaceReportCustomDataInvoker.getBByHashMap(map);
        }
    }

    public class CcInvokeCallbackTask implements CcInvokeCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CcInvokeCallback field23324;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int field23325;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ byte[] field23326;

        public CcInvokeCallbackTask(CcInvokeCallback ccInvokeCallback, int index, byte[] bytes) {
            this.field23324 = ccInvokeCallback;
            this.field23325 = index;
            this.field23326 = bytes;
        }

        @Override // com.jd.security.ccc.CcInvokeCallback
        public void onError(int index, String text2) {
            if (this.field23325 == 65536) {
                StringBuilder sb2 = new StringBuilder("invoke failure, error code: 0x");
                sb2.append(Integer.toHexString(index));
                sb2.append(", message: ");
                sb2.append(text2);
                this.field23324.onFinished(this.field23326);
            } else {
                this.field23324.onError(index, text2);
            }
            HashMap map = new HashMap(3);
            map.put("type", "0x" + Integer.toHexString(this.field23325));
            map.put("code", "0x" + Integer.toHexString(index));
            map.put("message", "Failed to invoke TEE: " + text2);
            JDReportInterfaceReportCustomDataInvoker.a(map);
        }

        @Override // com.jd.security.ccc.CcInvokeCallback
        public void onFinished(byte[] bytes) {
            this.field23324.onFinished(bytes);
            HashMap map = new HashMap(3);
            map.put("type", "0x" + Integer.toHexString(this.field23325));
            map.put("code", "0");
            map.put("message", "Successful invoke");
            JDReportInterfaceReportCustomDataInvoker.getBByHashMap(map);
        }
    }

    public enum c {
        PENDING,
        MISSED,
        DONE
    }

    static {
        CcInterfaceHandler eVar;
        try {
            if (isHonor()) {
                eVar = new cs.e();
            } else if (isOppo()) {
                eVar = new ds.a();
            } else if (isXiaomi()) {
                eVar = new fs.b();
            } else if (!isVivo()) {
                return;
            } else {
                eVar = new es.e();
            }
            mCc = eVar;
        } catch (Throwable unused) {
        }
    }

    public static boolean consumeMissedInit() {
        return isInitSuccessInternal() && androidx.lifecycle.i.a(mInitState, c.MISSED, c.DONE);
    }

    public static String getTEEMeta(Context context) {
        if (!isSupported(context)) {
            mErrorCode = -65526;
            mErrorMessage = "cc is not supported";
        }
        return "0x" + Integer.toHexString(mErrorCode) + "|" + mErrorMessage;
    }

    public static int getVendorIndexFromCommand(int index) {
        int index12 = index >> 16;
        new StringBuilder("used vendor is ").append(index12);
        if (index12 < 7) {
            return index12;
        }
        return 0;
    }

    public static String getVersion(Context context) {
        return mCc == null ? "0.0.0" : mCc.c(context);
    }

    public static void initAsync(com.jd.security.ccc.CcErrorCallback aVar, String text2, Context context) {
        ConfigFlagChecker.t();
        mContext = context;
        if (aVar == null) {
            return;
        }
        if (text2 == null) {
            aVar.onError(-65530, "file path is null");
            return;
        }
        com.jd.security.ccc.CcErrorCallback aVarWrapCcCallback = wrapCcCallback(aVar);
        if (!isSupported(context)) {
            aVarWrapCcCallback.onError(-65526, "cc is not supported");
            return;
        }
        if (isInitSuccessInternal()) {
            aVarWrapCcCallback.onReady();
            return;
        }
        if (mCc == null) {
            aVarWrapCcCallback.onError(-65526, "empty mCc in init");
            return;
        }
        if (text2.startsWith("http")) {
            File file = new File(context.getFilesDir(), Sha1PrngGenerator.getEByString(text2));
            if (!file.exists() || file.length() == 0) {
                String strG = Sha1PrngGenerator.getGByString(text2, file);
                StringBuilder sb2 = new StringBuilder("download ");
                sb2.append(file);
                sb2.append(" from ");
                sb2.append(text2);
                sb2.append(": ");
                sb2.append(strG);
                if (!strG.equals(Sha1PrngGenerator.stringField)) {
                    aVarWrapCcCallback.onError(-65522, "download failure: ".concat(strG));
                    return;
                }
            }
            text2 = file.getAbsolutePath();
        }
        new StringBuilder("use ta file: ").append(text2);
        File file2 = new File(text2);
        if (file2.exists()) {
            new StringBuilder("hash: ").append(Sha1PrngGenerator.getCByFile(file2));
        }
        mCc.a(aVarWrapCcCallback, text2, context);
    }

    public static void initWithConfigAsync(com.jd.security.ccc.CcErrorCallback aVar, Map<String, String> map, Context context) {
        String text2;
        ConfigFlagChecker.t();
        mUseSoftwareSandbox = isOppo() && mInstanceOppoSw && !ds.a.f() && (mDualAppEnable || !ds.a.g());
        if (mUseSoftwareSandbox) {
            synchronized (CcManager.class) {
                ct.c.field52965 = map.get("authCode");
                mExpectLen = map.get("activeAppExpectLen");
            }
            text2 = "oppoSwPaUrl";
        } else {
            if (isOppo()) {
                if (!mOppoPvmInitEnable) {
                    return;
                } else {
                    mCc = new ds.h();
                }
            }
            text2 = "url";
        }
        initAsync(aVar, map.get(text2), context);
    }

    public static String invoke(int index, byte[] bytes) {
        if (mCc == null) {
            return "0x" + Integer.toHexString(-65529);
        }
        String strE = mCc.e(index, bytes);
        if (strE == null) {
            strE = "0x" + Integer.toHexString(-65530);
        }
        String text2 = strE.split("\\|")[0];
        HashMap map = new HashMap(3);
        String text22 = "0x" + Integer.toHexString(-16777215);
        if (Objects.equals(text2, SUCCESS_RETURN)) {
            map.put("type", "0x" + Integer.toHexString(index));
            map.put("code", "0");
            map.put("message", "Successful synchronous invoke");
            JDReportInterfaceReportCustomDataInvoker.getBByHashMap(map);
        } else if (!Objects.equals(text2, text22)) {
            map.put("type", "0x" + Integer.toHexString(index));
            map.put("code", text2);
            map.put("message", "Failed to invoke TEE synchronously");
            JDReportInterfaceReportCustomDataInvoker.a(map);
        }
        return strE;
    }

    public static void invokeAsync(CcInvokeCallback ccInvokeCallback, int index, byte[] bytes) {
        new StringBuilder("Processing command: 0x").append(Integer.toHexString(index));
        if (ccInvokeCallback == null) {
            return;
        }
        if (!isInitSuccessInternal()) {
            ccInvokeCallback.onError(-65529, "cc is not initialized before invoke");
            return;
        }
        int index12 = index == 393216 ? 131072 : index;
        if (index12 != index) {
            StringBuilder sb2 = new StringBuilder("Routing command: 0x");
            sb2.append(Integer.toHexString(index));
            sb2.append(" -> 0x");
            sb2.append(Integer.toHexString(index12));
        }
        b bVar = new b(ccInvokeCallback, index, bytes);
        if (mCc != null) {
            mCc.b(bVar, index12, bytes);
        } else if (index == 65536) {
            ccInvokeCallback.onFinished(bytes);
        } else {
            ccInvokeCallback.onError(-65526, "empty mCc in invoke");
        }
    }

    public static boolean isHonor() {
        return "HONOR".equalsIgnoreCase(BaseInfoForThird.getDeviceManufacture("com/jd/security/ccc/CcManager.isHonor"));
    }

    public static boolean isInitSuccess() {
        boolean zIsInitSuccessInternal = isInitSuccessInternal();
        if (!zIsInitSuccessInternal) {
            androidx.lifecycle.i.a(mInitState, c.PENDING, c.MISSED);
        }
        return zIsInitSuccessInternal;
    }

    public static boolean isInitSuccessInternal() {
        return mCc != null && mCc.isInitSuccess();
    }

    public static boolean isOppo() {
        String deviceManufacture = BaseInfoForThird.getDeviceManufacture("com/jd/security/ccc/CcManager.isOppo");
        return "OPPO".equalsIgnoreCase(deviceManufacture) || "OnePlus".equalsIgnoreCase(deviceManufacture) || "realme".equalsIgnoreCase(deviceManufacture);
    }

    public static boolean isSupported(Context context) {
        return mCc != null && mCc.d(context);
    }

    public static boolean isVivo() {
        String deviceManufacture = BaseInfoForThird.getDeviceManufacture("com/jd/security/ccc/CcManager.isVivo");
        return "vivo".equalsIgnoreCase(deviceManufacture) || "iqoo".equalsIgnoreCase(deviceManufacture);
    }

    public static boolean isXiaomi() {
        return CommonConstants.BRAND_XIAOMI.equalsIgnoreCase(BaseInfoForThird.getDeviceManufacture("com/jd/security/ccc/CcManager.isXiaomi"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$wrapCcCallback$0(com.jd.security.ccc.CcErrorCallback aVar, int index) {
        if (mInitState.get() != c.DONE) {
            mErrorCode = -16777216;
            mErrorMessage = "failed to init in 60 seconds";
            aVar.onError(-16777216, "failed to init in 60 seconds");
            HashMap map = new HashMap(index);
            map.put("code", "0x" + Integer.toHexString(-16777216));
            map.put("message", "Failed to init TEE: init time out");
            JDReportInterfaceReportCustomDataInvoker.a(map);
        }
    }

    public static byte[] locationToBytes(Location location) {
        if (location == null) {
            return new byte[0];
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            location.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } catch (Exception unused) {
            return new byte[0];
        } finally {
            parcelObtain.recycle();
        }
    }

    private static com.jd.security.ccc.CcErrorCallback wrapCcCallback(final com.jd.security.ccc.CcErrorCallback aVar) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
        final int index = 2;
        return new a(scheduledExecutorServiceNewScheduledThreadPool.schedule(new Runnable() { // from class: com.jd.security.ccc.r
            @Override // java.lang.Runnable
            public final void run() {
                CcManager.lambda$wrapCcCallback$0(aVar, index);
            }
        }, 60L, TimeUnit.SECONDS), scheduledExecutorServiceNewScheduledThreadPool, aVar, 2);
    }
}
