package com.jd.stat.common;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import com.jd.stat.security.jma.JMA;
import com.jingdong.common.unification.uniconfig.UnNewIconTable;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jd/stat/common/e.java`
 *
 * <ConnectivityUtils>模块：JD Stat 设备环境/工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <ConnectivityUtils>公开字段（前 12）：`weakReferenceField`。
 *
 * <h3>成员方法（37 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>AndroidIdFallbackReader</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>ClipboardMonitor</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>DeviceInfoChecker</code></td><td>0</td></tr>
 * <tr><td>7</td><td>private</td><td><code>FileCheckUtil</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>ConnectivityUtils</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>DeviceEnvProbe</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>e</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>BatteryVoltageReader</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>DebugDetect</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>KernelEnvChecker</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>FirstBootChecker</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>RootCommandRunner</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onAccuracyChanged</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onActivityCreated</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onActivityDestroyed</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>onActivityPaused</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onActivityResumed</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>onActivitySaveInstanceState</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>onActivityStarted</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>onActivityStopped</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>onSensorChanged</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>PackageInfoGetter</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>LocationProvider</code></td><td>0</td></tr>
 * <tr><td>27</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>AndroidIdFallbackReader</code></td><td>1</td></tr>
 * <tr><td>29</td><td>private</td><td><code>CheatAppDetector</code></td><td>1</td></tr>
 * <tr><td>30</td><td>private</td><td><code>AppInfoUtils</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>AndroidIdFallbackReader</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>CheatAppDetector</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>AppInfoUtils</code></td><td>0</td></tr>
 * <tr><td>34</td><td>private</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>36</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>37</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * </table>
 *
 * <ConnectivityUtils>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ActivityLifecycleCallbacksDelegate implements Application.ActivityLifecycleCallbacks, SensorEventListener {
    private static error G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w wField;

    /* JADX INFO: renamed from: AndroidIdFallbackReader, reason: collision with root package name */
    private int intField;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SensorManager sensorManagerField;

    /* JADX INFO: renamed from: ClipboardMonitor, reason: collision with root package name */
    private volatile CountDownLatch countDownLatchField;

    /* JADX INFO: renamed from: LocationProvider, reason: collision with root package name */
    private volatile Class<? extends Activity> activityField;

    /* JADX INFO: renamed from: DeviceEnvProbe, reason: collision with root package name */
    public volatile WeakReference<Activity> weakReferenceField;

    /* JADX INFO: renamed from: ConnectivityUtils, reason: collision with root package name */
    private HandlerThread handlerThreadField;

    /* JADX INFO: renamed from: PackageInfoGetter, reason: collision with root package name */
    private Handler handlerField;

    /* JADX INFO: renamed from: JdgThreadFactory, reason: collision with root package name */
    private AndroidIdFallbackReader androidIdFallbackReaderField;

    /* JADX INFO: renamed from: CheatAppDetector, reason: collision with root package name */
    private AtomicInteger atomicIntegerField = new AtomicInteger(0);

    /* JADX INFO: renamed from: AppInfoUtils, reason: collision with root package name */
    private JSONObject jsonObjectField = new JSONObject();

    /* JADX INFO: renamed from: BatteryVoltageReader, reason: collision with root package name */
    private int intField2 = 6;

    /* JADX INFO: renamed from: DebugDetect, reason: collision with root package name */
    private volatile boolean booleanField = false;

    /* JADX INFO: renamed from: DeviceInfoChecker, reason: collision with root package name */
    private volatile boolean booleanField2 = false;

    /* JADX INFO: renamed from: KernelEnvChecker, reason: collision with root package name */
    private final float[] floatField = new float[3];

    /* JADX INFO: renamed from: FileCheckUtil, reason: collision with root package name */
    private final float[] floatField2 = new float[3];

    /* JADX INFO: renamed from: FirstBootChecker, reason: collision with root package name */
    private final float[] floatField3 = new float[9];

    /* JADX INFO: renamed from: RootCommandRunner, reason: collision with root package name */
    private final float[] floatField4 = new float[3];

    /* JADX INFO: renamed from: PermissionChecker, reason: collision with root package name */
    private AtomicInteger atomicIntegerField2 = new AtomicInteger();

    /* JADX INFO: renamed from: LocaleFeatureUtil, reason: collision with root package name */
    private boolean booleanField3 = false;

    /* JADX INFO: renamed from: DeviceEnvironmentInfo, reason: collision with root package name */
    private JSONObject jsonObjectField2 = new JSONObject();

    /* JADX INFO: renamed from: ProcessCollector, reason: collision with root package name */
    private float floatField5 = 0.0f;

    /* JADX INFO: renamed from: ScreenshotFileObserver, reason: collision with root package name */
    private float floatField6 = 0.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float floatField7 = 0.0f;

    /* JADX INFO: renamed from: SequenceIdGenerator, reason: collision with root package name */
    private float floatField8 = 0.0f;

    /* JADX INFO: renamed from: AbiInfoProvider, reason: collision with root package name */
    private Timer timerField = new Timer();
    private int A = 2000;
    private ArrayList<Float> B = new ArrayList<>();
    private ArrayList<Float> C = new ArrayList<>();
    private ArrayList<Float> D = new ArrayList<>();
    private ArrayList<Float> E = new ArrayList<>();
    private boolean F = false;

    class getAByArg implements w.d {
        getAByArg() {
        }

        @Override // com.jd.stat.common.ScreenShotListenManager.d
        public void getAByArg(String text2) {
            error.this.q();
        }
    }

    class AndroidIdFallbackReader extends TimerTask {
        AndroidIdFallbackReader() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (error.this.handlerField != null) {
                error.this.handlerField.post(new Runnable() { // from class: com.jd.stat.common.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.field24523.a();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void getAByArg() {
            error.this.p();
        }
    }

    private ActivityLifecycleCallbacksDelegate() {
    }

    private double getAByArg(double d11) {
        return Math.round(d11 * 100.0d) / 100.0d;
    }

    private float AndroidIdFallbackReader(ArrayList<Float> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return -1.0f;
        }
        float fFloatValue = arrayList.get(0).floatValue();
        for (int index = 0; index < arrayList.size(); index++) {
            if (fFloatValue < arrayList.get(index).floatValue()) {
                fFloatValue = arrayList.get(index).floatValue();
            }
        }
        return fFloatValue;
    }

    public static String[] ClipboardMonitor() {
        return new String[]{"accelerometer", "euler", "gravity", "light", "orientation", "magneticField", "gyroscope"};
    }

    public static String[] DeviceInfoChecker() {
        return new String[]{"az", "ag", "ro", "lg"};
    }

    @NonNull
    private static String FileCheckUtil() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH).format(Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ConnectivityUtils() {
        try {
            try {
                float fA = getAByArg(this.B);
                float fD = AppInfoUtils(this.B);
                float fB = AndroidIdFallbackReader(this.B);
                float fC = CheatAppDetector(this.B);
                this.B.clear();
                float fA2 = getAByArg(this.C);
                float fD2 = AppInfoUtils(this.C);
                float fB2 = AndroidIdFallbackReader(this.C);
                float fC2 = CheatAppDetector(this.C);
                this.C.clear();
                float fA3 = getAByArg(this.D);
                float fD3 = AppInfoUtils(this.D);
                float fB3 = AndroidIdFallbackReader(this.D);
                float fC3 = CheatAppDetector(this.D);
                this.D.clear();
                float fA4 = getAByArg(this.E);
                float fD4 = AppInfoUtils(this.E);
                float fB4 = AndroidIdFallbackReader(this.E);
                float fC4 = CheatAppDetector(this.E);
                this.E.clear();
                JSONObject json2 = new JSONObject();
                String strA = com.jd.stat.common.utils.JdStatUtils.a();
                json2.put("az", new JSONObject().put("max", getAByArg(fB)).put("min", getAByArg(fC)).put("avg", getAByArg(fA)).put(UnNewIconTable.FIELD_IS_VAR, getAByArg(fD)).put("cttm", strA));
                json2.put("ag", new JSONObject().put("max", getAByArg(fB2)).put("min", getAByArg(fC2)).put("avg", getAByArg(fA2)).put(UnNewIconTable.FIELD_IS_VAR, getAByArg(fD2)).put("cttm", strA));
                json2.put("ro", new JSONObject().put("max", getAByArg(fB3)).put("min", getAByArg(fC3)).put("avg", getAByArg(fA3)).put(UnNewIconTable.FIELD_IS_VAR, getAByArg(fD3)).put("cttm", strA));
                json2.put("lg", new JSONObject().put("max", getAByArg(fB4)).put("min", getAByArg(fC4)).put("avg", getAByArg(fA4)).put(UnNewIconTable.FIELD_IS_VAR, getAByArg(fD4)).put("cttm", strA));
                synchronized (this) {
                    this.jsonObjectField2 = json2;
                    com.jd.stat.common.utils.JdStatPrefs.c("sensorvalues", json2.toString());
                }
            } catch (Exception error11) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error11.getMessage());
            }
            this.F = false;
        } catch (Throwable error2) {
            this.F = false;
            throw error2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: PermissionChecker, reason: merged with bridge method [inline-methods] */
    public void DeviceEnvProbe() {
        Context context;
        try {
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().Z() && com.jd.stat.security.JdStatGlobalContext.is2()) {
                if (this.sensorManagerField == null && (context = com.jd.stat.security.JdStatGlobalContext.field24887) != null) {
                    this.sensorManagerField = (SensorManager) context.getSystemService("sensor");
                }
                if (this.sensorManagerField == null || this.booleanField2) {
                    return;
                }
                getAByArg(4, 3, 1, 2, 9);
                Sensor defaultSensor = this.sensorManagerField.getDefaultSensor(5);
                if (defaultSensor != null) {
                    this.sensorManagerField.registerListener(this, defaultSensor, 3, this.handlerField);
                }
                this.booleanField2 = true;
            }
        } catch (Exception error11) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error11.getMessage());
        }
    }

    @NonNull
    public String getE() {
        Class<? extends Activity> cls = this.activityField;
        return cls == null ? "" : cls.getSimpleName();
    }

    public JSONObject BatteryVoltageReader() {
        this.jsonObjectField = new JSONObject();
        try {
            this.countDownLatchField = new CountDownLatch(this.intField2);
            this.booleanField = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.countDownLatchField.await(500L, TimeUnit.MILLISECONDS);
            com.jd.stat.common.utils.JdStatLogger.b("jma", "wait time is " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.jsonObjectField.put("euler", getAByArg());
            this.booleanField = false;
        } catch (Exception error11) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error11.getMessage());
        }
        return this.jsonObjectField;
    }

    public JSONObject DebugDetect() {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().Z()) {
            return new JSONObject();
        }
        String strA = com.jd.stat.common.utils.JdStatPrefs.a("sensorvalues", this.jsonObjectField2.toString());
        AndroidIdFallbackReader();
        try {
            return new JSONObject(strA);
        } catch (JSONException error11) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error11.getMessage());
            return new JSONObject();
        }
    }

    public int KernelEnvChecker() {
        return this.atomicIntegerField.incrementAndGet();
    }

    public int FirstBootChecker() {
        return this.intField;
    }

    public void RootCommandRunner() {
        int iA = com.jd.stat.common.utils.JdStatPrefs.a("jma_sid", 0) + 1;
        this.intField = iA;
        com.jd.stat.common.utils.JdStatPrefs.b("jma_sid", iA);
        HandlerThread handlerThread = new HandlerThread("jma-sensor-thread");
        this.handlerThreadField = handlerThread;
        handlerThread.start();
        this.handlerField = new Handler(this.handlerThreadField.getLooper());
        this.booleanField3 = true;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int index) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.booleanField3) {
            try {
                com.jd.stat.security.AtMon.parseConfig().a(activity);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.AppLifeObserver", error2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        JMA.onActivityPaused(activity);
        if (this.booleanField3) {
            try {
                Handler handler = this.handlerField;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.jd.stat.common.n0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.field24516.n();
                        }
                    });
                }
                w wVar = this.wField;
                if (wVar != null) {
                    wVar.Z();
                    this.wField.a(activity);
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.AppLifeObserver", error2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        JMA.onActivityResumed(activity);
        if (this.booleanField3) {
            try {
                this.weakReferenceField = new WeakReference<>(activity);
                com.jd.stat.security.SecuritySoftKeyGetter.b(com.jd.stat.security.JdStatGlobalContext.field24887).b();
                Handler handler = this.handlerField;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.jd.stat.common.m0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.field24514.o();
                        }
                    });
                }
                if (activity == null) {
                    return;
                }
                this.activityField = activity.getClass();
                if (com.jd.stat.security.JdStatGlobalContext.is2() && w.D()) {
                    if (this.wField == null) {
                        w wVarA = w.a(activity.getApplicationContext());
                        this.wField = wVarA;
                        wVarA.a(new getAByArg());
                    }
                    this.wField.Y();
                    this.wField.b(activity);
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.AppLifeObserver", error2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.booleanField3) {
            try {
                if (this.atomicIntegerField2.get() == 0) {
                    getAByArg(com.jd.stat.security.JdStatGlobalContext.field24887);
                }
                this.atomicIntegerField2.incrementAndGet();
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.AppLifeObserver", error2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.booleanField3) {
            try {
                if (this.atomicIntegerField2.get() > 0) {
                    this.atomicIntegerField2.decrementAndGet();
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.AppLifeObserver", error2);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        CountDownLatch countDownLatch;
        try {
            int type = sensorEvent.sensor.getType();
            if (type != 3) {
                if (type == 5 && this.F && this.E.size() <= 50) {
                    float floatValue11 = sensorEvent.values[0];
                    this.E.add(Float.valueOf(floatValue11));
                    this.floatField8 = floatValue11;
                }
            } else if (this.F) {
                if (this.B.size() <= 50) {
                    float fRound = Math.round(sensorEvent.values[0] * 100.0f) / 100.0f;
                    this.B.add(Float.valueOf(fRound));
                    this.floatField5 = fRound;
                }
                if (this.C.size() <= 50) {
                    float fRound2 = Math.round(sensorEvent.values[1] * 100.0f) / 100.0f;
                    this.C.add(Float.valueOf(fRound2));
                    this.floatField6 = fRound2;
                }
                if (this.D.size() <= 50) {
                    float fRound3 = Math.round(sensorEvent.values[2] * 100.0f) / 100.0f;
                    this.D.add(Float.valueOf(fRound3));
                    this.floatField7 = fRound3;
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error2.getMessage());
        }
        if (this.booleanField) {
            try {
                int type2 = sensorEvent.sensor.getType();
                if (type2 != 9) {
                    if (type2 != 1) {
                        if (type2 != 2) {
                            if (type2 != 3) {
                                if (type2 != 4) {
                                    if (type2 != 5 || this.jsonObjectField.has("light")) {
                                        return;
                                    }
                                    this.jsonObjectField.put("light", sensorEvent.values[0]);
                                    countDownLatch = this.countDownLatchField;
                                } else {
                                    if (this.jsonObjectField.has("gyroscope")) {
                                        return;
                                    }
                                    this.jsonObjectField.put("gyroscope", sensorEvent.values[0] + "," + sensorEvent.values[1] + "," + sensorEvent.values[2]);
                                    countDownLatch = this.countDownLatchField;
                                }
                            } else {
                                if (this.jsonObjectField.has("orientation")) {
                                    return;
                                }
                                this.jsonObjectField.put("orientation", sensorEvent.values[0] + "," + sensorEvent.values[1] + "," + sensorEvent.values[2]);
                                countDownLatch = this.countDownLatchField;
                            }
                        } else {
                            if (this.jsonObjectField.has("magneticField")) {
                                return;
                            }
                            float[] fArr = sensorEvent.values;
                            float[] fArr2 = this.floatField2;
                            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                            this.jsonObjectField.put("magneticField", sensorEvent.values[0] + "," + sensorEvent.values[1] + "," + sensorEvent.values[2]);
                            countDownLatch = this.countDownLatchField;
                        }
                    } else {
                        if (this.jsonObjectField.has("accelerometer")) {
                            return;
                        }
                        float[] fArr3 = sensorEvent.values;
                        float[] fArr4 = this.floatField;
                        System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
                        this.jsonObjectField.put("accelerometer", sensorEvent.values[0] + "," + sensorEvent.values[1] + "," + sensorEvent.values[2]);
                        countDownLatch = this.countDownLatchField;
                    }
                } else {
                    if (this.jsonObjectField.has("gravity")) {
                        return;
                    }
                    float[] fArr5 = sensorEvent.values;
                    if (fArr5.length >= 3) {
                        this.jsonObjectField.put("gravity", sensorEvent.values[0] + "," + sensorEvent.values[1] + "," + sensorEvent.values[2]);
                    } else {
                        this.jsonObjectField.put("gravity", fArr5[0]);
                    }
                    countDownLatch = this.countDownLatchField;
                }
                countDownLatch.countDown();
            } catch (Throwable unused) {
                if (this.countDownLatchField != null) {
                    this.countDownLatchField.countDown();
                }
            }
        }
    }

    public void PackageInfoGetter() {
        w.b(FileCheckUtil(), AppInfoUtils());
    }

    /* JADX INFO: renamed from: LocaleFeatureUtil, reason: merged with bridge method [inline-methods] */
    public void LocationProvider() {
        this.booleanField2 = false;
        SensorManager sensorManager = this.sensorManagerField;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(this);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error2.getMessage());
            }
        }
    }

    private float getAByArg(ArrayList<Float> arrayList) {
        if (arrayList != null) {
            try {
                if (arrayList.size() != 0) {
                    float fFloatValue = 0.0f;
                    for (int index = 0; index < arrayList.size(); index++) {
                        fFloatValue += arrayList.get(index).floatValue();
                    }
                    return fFloatValue / arrayList.size();
                }
            } catch (Exception error11) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error11.getMessage());
            }
        }
        return -1.0f;
    }

    public static error AndroidIdFallbackReader(Context context) {
        if (G == null) {
            synchronized (error.class) {
                try {
                    if (G == null) {
                        G = new getE();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return G;
    }

    private float CheatAppDetector(ArrayList<Float> arrayList) {
        if (arrayList != null) {
            try {
                if (arrayList.size() != 0) {
                    float fFloatValue = arrayList.get(0).floatValue();
                    for (int index = 0; index < arrayList.size(); index++) {
                        if (fFloatValue > arrayList.get(index).floatValue()) {
                            fFloatValue = arrayList.get(index).floatValue();
                        }
                    }
                    return fFloatValue;
                }
            } catch (Exception error11) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error11.getMessage());
            }
        }
        return -1.0f;
    }

    private float AppInfoUtils(ArrayList<Float> arrayList) {
        if (arrayList != null) {
            try {
                if (arrayList.size() != 0) {
                    float fA = getAByArg(arrayList);
                    float fFloatValue = 0.0f;
                    for (int index = 0; index < arrayList.size(); index++) {
                        fFloatValue += (arrayList.get(index).floatValue() - fA) * (arrayList.get(index).floatValue() - fA);
                    }
                    return fFloatValue / arrayList.size();
                }
            } catch (Exception error11) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error11.getMessage());
            }
        }
        return -1.0f;
    }

    public void AndroidIdFallbackReader() {
        this.F = true;
        if (this.timerField != null) {
            AndroidIdFallbackReader bVar = this.androidIdFallbackReaderField;
            if (bVar != null) {
                bVar.cancel();
            }
            AndroidIdFallbackReader bVar2 = new AndroidIdFallbackReader();
            this.androidIdFallbackReaderField = bVar2;
            this.timerField.schedule(bVar2, this.A);
        }
    }

    public Class<? extends Activity> CheatAppDetector() {
        return this.activityField;
    }

    @NonNull
    public String AppInfoUtils() {
        Class<? extends Activity> cls = this.activityField;
        return cls == null ? "" : cls.getName();
    }

    private String getAByArg() {
        SensorManager.getRotationMatrix(this.floatField3, null, this.floatField, this.floatField2);
        SensorManager.getOrientation(this.floatField3, this.floatField4);
        return Math.toDegrees(this.floatField4[0]) + "," + Math.toDegrees(this.floatField4[1]) + "," + Math.toDegrees(this.floatField4[2]);
    }

    public void getAByArg(Application application) {
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    private void getAByArg(Context context) {
        if (context == null) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject();
            json2.put("eventid", "AutoReport");
            JMA.report(context, json2);
        } catch (Exception unused) {
        }
    }

    private void getAByArg(int... iArr) {
        if (com.jd.stat.security.JdStatGlobalContext.is2()) {
            this.intField2 = 6;
            for (int index : iArr) {
                Sensor defaultSensor = this.sensorManagerField.getDefaultSensor(index);
                if (defaultSensor == null) {
                    this.intField2--;
                } else {
                    this.sensorManagerField.registerListener(this, defaultSensor, 3, this.handlerField);
                }
            }
        }
    }
}
