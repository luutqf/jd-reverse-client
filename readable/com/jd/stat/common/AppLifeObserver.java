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
 * JD Stat 应用生命周期与传感器观察者（原混淆类 {@code com.jd.stat.common.ActivityLifecycleCallbacksDelegate}，AppLifeObserver）。
 *
 * <ConnectivityUtils>职责：
 * <ul>
 *   <li>注册 ActivityLifecycleCallbacks，采集页面栈/当前 Activity/sid；</li>
 *   <li>首页启动时上报 `AutoReport` 事件；</li>
 *   <li>采集传感器数据（accelerometer/euler/gravity/light/orientation/magneticField/gyroscope）用于运动指纹；</li>
 *   <li>加速度采样（最多 50 点）计算 max/min/avg/var → 存入 `sensorvalues`；</li>
 *   <li>会话 sid 递增并持久化（`jma_sid`）。</li>
 * </ul>
 *
 * <ConnectivityUtils>可读化说明：原字段 a~F/G、内部类 a/AndroidIdFallbackReader、方法 a~PackageInfoGetter 已语义化。

 * <ConnectivityUtils><AndroidIdFallbackReader>版本说明</AndroidIdFallbackReader>：本文件为第 123 号早期语义化版本（原类 common.e），
 * 最新/完整版见 {@code readable/com/jd/stat/common/SensorMotionMonitor.java}（#327）。
 */
public class AppLifeObserver implements Application.ActivityLifecycleCallbacks, SensorEventListener {

    /** 单例（原 G）。 */
    private static AppLifeObserver INSTANCE;

    /** 页面重建监听（原 wField）。 */
    private ScreenShotListenManager rebuildObserver;

    /** 会话 ID（原 intField2）。 */
    private int sessionId;

    /** 传感器管理器（原 sensorManagerField）。 */
    private SensorManager sensorManager;

    /** 传感器就绪 latch（原 countDownLatchField）。 */
    private volatile CountDownLatch sensorLatch;

    /** 当前 Activity 类（原 activityField）。 */
    private volatile Class<? extends Activity> currentActivityClass;

    /** 当前 Activity 弱引用（原 weakReferenceField）。 */
    public volatile WeakReference<Activity> currentActivityRef;

    /** 传感器线程（原 handlerThreadField）。 */
    private HandlerThread sensorThread;

    /** 传感器 Handler（原 handlerField）。 */
    private Handler sensorHandler;

    /** 定时计算传感器统计（原 androidIdFallbackReaderField）。 */
    private SensorStatsTask statsTask;

    /** 页面栈深度（原 atomicIntegerField）。 */
    private AtomicInteger pageDepth = new AtomicInteger(0);

    /** 单次传感器采样结果（原 jSONObjectField）。 */
    private JSONObject sensorSnapshot = new JSONObject();

    /** 需要的传感器数量（原 intField3，默认 6）。 */
    private int requiredSensorCount = 6;

    /** 是否在采样（原 booleanField3）。 */
    private volatile boolean sampling = false;

    /** 传感器是否已注册（原 booleanField4）。 */
    private volatile boolean sensorRegistered = false;

    /** 加速度（原 floatField）。 */
    private final float[] accelerometer = new float[3];

    /** 磁场（原 floatField2）。 */
    private final float[] magneticField = new float[3];

    /** 旋转矩阵（原 floatField3）。 */
    private final float[] rotationMatrix = new float[9];

    /** 欧拉角（原 floatField4）。 */
    private final float[] orientation = new float[3];

    /** 前台 Activity 计数（原 atomicIntegerField2）。 */
    private AtomicInteger startedCount = new AtomicInteger();

    /** 是否已启用（原 booleanField5）。 */
    private boolean enabled = false;

    /** 加速度统计结果（原 jSONObjectField2）。 */
    private JSONObject sensorValues = new JSONObject();

    /** 加速度 X/Y/Z 当前值（原 floatField5/floatField6/floatField7）。 */
    private float ax = 0.0f, ay = 0.0f, az = 0.0f;

    /** 光照当前值（原 floatField8）。 */
    private float lightValue = 0.0f;

    /** 统计定时器（原 timerField）。 */
    private Timer statsTimer = new Timer();

    /** 统计周期（原 A，默认 2000ms）。 */
    private int statsPeriodMs = 2000;

    /** 加速度采样缓冲（X/Y/Z/光照）（原 B/C/D/E）。 */
    private ArrayList<Float> bufferX = new ArrayList<>();
    private ArrayList<Float> bufferY = new ArrayList<>();
    private ArrayList<Float> bufferZ = new ArrayList<>();
    private ArrayList<Float> bufferLight = new ArrayList<>();

    /** 是否正在统计采样（原 F）。 */
    private boolean collecting = false;

    /** 页面重建回调（原内部类 a）。 */
    class PageRebuildCallback implements ScreenShotListenManager.d {
        @Override
        public void register(String pageName) {
            // 页面重建事件回调
        }
    }

    /** 传感器统计任务（原内部类 AndroidIdFallbackReader）。 */
    class SensorStatsTask extends TimerTask {
        @Override
        public void run() {
            if (!collecting) {
                return;
            }
            sensorHandler.post(new Runnable() {
                @Override
                public void run() {
                    computeSensorStats();
                }
            });
        }
    }

    private AppLifeObserver() {
    }

    /** 保留两位小数（原方法 register(double)）。 */
    private double round2(double value) {
        return Math.round(value * 100.0d) / 100.0d;
    }

    /** 最大值（原方法 AndroidIdFallbackReader(ArrayList)）。 */
    private float max(ArrayList<Float> list) {
        if (list == null || list.size() == 0) {
            return -1.0f;
        }
        float value = list.get(0).floatValue();
        for (int i = 0; i < list.size(); i++) {
            if (value < list.get(i).floatValue()) {
                value = list.get(i).floatValue();
            }
        }
        return value;
    }

    /** 传感器名称表（原方法 ClipboardMonitor）。 */
    public static String[] ClipboardMonitor() {
        return new String[]{"accelerometer", "euler", "gravity", "light", "orientation",
                "magneticField", "gyroscope"};
    }

    /** 加速度统计键（原方法 i）。 */
    public static String[] getValue() {
        return new String[]{"az", "ag", "ro", "lg"};
    }

    /** 当前时间（GMT+8）（原方法 FileCheckUtil）。 */
    @NonNull
    private static String nowString() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH)
                .format(Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime());
    }

    /** 计算传感器统计（原方法 ConnectivityUtils）。 */
    private void computeSensorStats() {
        try {
            try {
                float avgX = avg(bufferX);
                float varX = variance(bufferX);
                float maxX = max(bufferX);
                float minX = min(bufferX);
                bufferX.clear();
                float avgY = avg(bufferY);
                float varY = variance(bufferY);
                float maxY = max(bufferY);
                float minY = min(bufferY);
                bufferY.clear();
                float avgZ = avg(bufferZ);
                float varZ = variance(bufferZ);
                float maxZ = max(bufferZ);
                float minZ = min(bufferZ);
                bufferZ.clear();
                float avgL = avg(bufferLight);
                float varL = variance(bufferLight);
                float maxL = max(bufferLight);
                float minL = min(bufferLight);
                bufferLight.clear();
                JSONObject json = new JSONObject();
                String time = com.jd.stat.common.utils.JdStatUtils.a();
                json.put("az", new JSONObject().put("max", round2(maxX)).put("min", round2(minX))
                        .put("avg", round2(avgX)).put(UnNewIconTable.FIELD_IS_VAR, round2(varX))
                        .put("cttm", time));
                json.put("ag", new JSONObject().put("max", round2(maxY)).put("min", round2(minY))
                        .put("avg", round2(avgY)).put(UnNewIconTable.FIELD_IS_VAR, round2(varY))
                        .put("cttm", time));
                json.put("ro", new JSONObject().put("max", round2(maxZ)).put("min", round2(minZ))
                        .put("avg", round2(avgZ)).put(UnNewIconTable.FIELD_IS_VAR, round2(varZ))
                        .put("cttm", time));
                json.put("lg", new JSONObject().put("max", round2(maxL)).put("min", round2(minL))
                        .put("avg", round2(avgL)).put(UnNewIconTable.FIELD_IS_VAR, round2(varL))
                        .put("cttm", time));
                synchronized (this) {
                    this.sensorValues = json;
                    com.jd.stat.common.utils.JdStatPrefs.c("sensorvalues", json.toString());
                }
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error.getMessage());
            }
            this.collecting = false;
        } catch (Throwable error2) {
            this.collecting = false;
            throw error2;
        }
    }

    /** 注册传感器（原方法 DeviceEnvProbe）。 */
    private void registerSensors() {
        Context context;
        try {
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().Z() && com.jd.stat.security.JdStatGlobalContext.is2()) {
                if (this.sensorManager == null
                        && (context = com.jd.stat.security.JdStatGlobalContext.field24887) != null) {
                    this.sensorManager = (SensorManager) context.getSystemService("sensor");
                }
                if (this.sensorManager == null || this.sensorRegistered) {
                    return;
                }
                registerSensorList(4, 3, 1, 2, 9);
                Sensor light = this.sensorManager.getDefaultSensor(5);
                if (light != null) {
                    this.sensorManager.registerListener(this, light, 3, this.sensorHandler);
                }
                this.sensorRegistered = true;
            }
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error.getMessage());
        }
    }

    /** 当前页面简名（原方法 e）。 */
    @NonNull
    public String getCurrent() {
        Class<? extends Activity> cls = this.currentActivityClass;
        return cls == null ? "" : cls.getSimpleName();
    }

    /** 采集一次传感器快照（原方法 BatteryVoltageReader）：等待 500ms、取欧拉角。 */
    public JSONObject collectSnapshot() {
        this.sensorSnapshot = new JSONObject();
        try {
            this.sensorLatch = new CountDownLatch(this.requiredSensorCount);
            this.sampling = true;
            long start = System.currentTimeMillis();
            this.sensorLatch.await(500L, TimeUnit.MILLISECONDS);
            com.jd.stat.common.utils.JdStatLogger.b("jma",
                    "wait time is " + (System.currentTimeMillis() - start));
            this.sensorSnapshot.put("euler", computeEuler());
            this.sampling = false;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error.getMessage());
        }
        return this.sensorSnapshot;
    }

    /** 读取传感器统计（原方法 DebugDetect）：触发新采样后返回缓存。 */
    public JSONObject DebugDetect() {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().Z()) {
            return new JSONObject();
        }
        String cached = com.jd.stat.common.utils.JdStatPrefs.a("sensorvalues", this.sensorValues.toString());
        AndroidIdFallbackReader();
        try {
            return new JSONObject(cached);
        } catch (JSONException error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error.getMessage());
            return new JSONObject();
        }
    }

    /** 会话序号自增（原方法 KernelEnvChecker）。 */
    public int KernelEnvChecker() {
        return this.pageDepth.incrementAndGet();
    }

    /** 会话 ID（原方法 FirstBootChecker）。 */
    public int FirstBootChecker() {
        return this.sessionId;
    }

    /** 初始化会话与传感器线程（原方法 RootCommandRunner）。 */
    public void RootCommandRunner() {
        int sid = com.jd.stat.common.utils.JdStatPrefs.a("jma_sid", 0) + 1;
        this.sessionId = sid;
        com.jd.stat.common.utils.JdStatPrefs.b("jma_sid", sid);
        HandlerThread thread = new HandlerThread("jma-sensor-thread");
        this.sensorThread = thread;
        thread.start();
        this.sensorHandler = new Handler(this.sensorThread.getLooper());
        this.enabled = true;
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        if (this.enabled) {
            try {
                com.jd.stat.security.AtMon.parseConfig().a(activity);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.AppLifeObserver", error2);
            }
        }
    }

    @Override
    public void onActivityDestroyed(Activity activity) {
    }

    @Override
    public void onActivityPaused(Activity activity) {
        JMA.onActivityPaused(activity);
        if (this.enabled) {
            try {
                Handler handler = this.sensorHandler;
                if (handler != null) {
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            unregisterSensors();
                        }
                    });
                }
                ScreenShotListenManager observer = this.rebuildObserver;
                if (observer != null) {
                    observer.Z();
                    this.rebuildObserver.a(activity);
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.AppLifeObserver", error2);
            }
        }
    }

    @Override
    public void onActivityResumed(Activity activity) {
        JMA.onActivityResumed(activity);
        if (this.enabled) {
            try {
                this.currentActivityRef = new WeakReference<>(activity);
                com.jd.stat.security.SecuritySoftKeyGetter.b(com.jd.stat.security.JdStatGlobalContext.field24887).b();
                Handler handler = this.sensorHandler;
                if (handler != null) {
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            registerSensors();
                        }
                    });
                }
                if (activity == null) {
                    return;
                }
                this.currentActivityClass = activity.getClass();
                if (com.jd.stat.security.JdStatGlobalContext.is2() && ScreenShotListenManager.D()) {
                    if (this.rebuildObserver == null) {
                        ScreenShotListenManager observer = ScreenShotListenManager.getByJSON(activity.getApplicationContext());
                        this.rebuildObserver = observer;
                        observer.a(new PageRebuildCallback());
                    }
                    this.rebuildObserver.Y();
                    this.rebuildObserver.b(activity);
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.AppLifeObserver", error2);
            }
        }
    }

    @Override
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
    }

    @Override
    public void onActivityStarted(Activity activity) {
        if (this.enabled) {
            try {
                if (this.startedCount.get() == 0) {
                    reportAutoReport(com.jd.stat.security.JdStatGlobalContext.field24887);
                }
                this.startedCount.incrementAndGet();
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.AppLifeObserver", error2);
            }
        }
    }

    @Override
    public void onActivityStopped(Activity activity) {
        if (this.enabled) {
            try {
                if (this.startedCount.get() > 0) {
                    this.startedCount.decrementAndGet();
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.AppLifeObserver", error2);
            }
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        CountDownLatch latch;
        try {
            int type = event.sensor.getType();
            if (type != 5) {
                if (type == 3 && this.collecting) {
                    if (this.bufferX.size() <= 50) {
                        float value = Math.round(event.values[0] * 100.0f) / 100.0f;
                        this.bufferX.add(Float.valueOf(value));
                        this.ax = value;
                    }
                    if (this.bufferY.size() <= 50) {
                        float value = Math.round(event.values[1] * 100.0f) / 100.0f;
                        this.bufferY.add(Float.valueOf(value));
                        this.ay = value;
                    }
                    if (this.bufferZ.size() <= 50) {
                        float value = Math.round(event.values[2] * 100.0f) / 100.0f;
                        this.bufferZ.add(Float.valueOf(value));
                        this.az = value;
                    }
                }
            } else if (this.collecting && this.bufferLight.size() <= 50) {
                float value = event.values[0];
                this.bufferLight.add(Float.valueOf(value));
                this.lightValue = value;
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error2.getMessage());
        }
        if (this.sampling) {
            try {
                int type = event.sensor.getType();
                if (type == 9) {
                    if (this.sensorSnapshot.has("gravity")) {
                        return;
                    }
                    float[] values = event.values;
                    if (values.length >= 3) {
                        this.sensorSnapshot.put("gravity",
                                values[0] + "," + values[1] + "," + values[2]);
                    } else {
                        this.sensorSnapshot.put("gravity", values[0]);
                    }
                    latch = this.sensorLatch;
                } else if (type == 1) {
                    if (this.sensorSnapshot.has("accelerometer")) {
                        return;
                    }
                    System.arraycopy(event.values, 0, this.accelerometer, 0, this.accelerometer.length);
                    this.sensorSnapshot.put("accelerometer",
                            event.values[0] + "," + event.values[1] + "," + event.values[2]);
                    latch = this.sensorLatch;
                } else if (type == 2) {
                    if (this.sensorSnapshot.has("magneticField")) {
                        return;
                    }
                    System.arraycopy(event.values, 0, this.magneticField, 0, this.magneticField.length);
                    this.sensorSnapshot.put("magneticField",
                            event.values[0] + "," + event.values[1] + "," + event.values[2]);
                    latch = this.sensorLatch;
                } else if (type == 3) {
                    if (this.sensorSnapshot.has("orientation")) {
                        return;
                    }
                    this.sensorSnapshot.put("orientation",
                            event.values[0] + "," + event.values[1] + "," + event.values[2]);
                    latch = this.sensorLatch;
                } else if (type == 4) {
                    if (this.sensorSnapshot.has("gyroscope")) {
                        return;
                    }
                    this.sensorSnapshot.put("gyroscope",
                            event.values[0] + "," + event.values[1] + "," + event.values[2]);
                    latch = this.sensorLatch;
                } else {
                    if (type != 5 || this.sensorSnapshot.has("light")) {
                        return;
                    }
                    this.sensorSnapshot.put("light", event.values[0]);
                    latch = this.sensorLatch;
                }
                latch.countDown();
            } catch (Throwable unused) {
                if (this.sensorLatch != null) {
                    this.sensorLatch.countDown();
                }
            }
        }
    }

    /** 上报页面恢复事件（原方法 PackageInfoGetter）。 */
    public void PackageInfoGetter() {
        ScreenShotListenManager.b(nowString(), AppInfoUtils());
    }

    /** 注销传感器（原方法 LocationProvider）。 */
    public void LocationProvider() {
        this.sensorRegistered = false;
        SensorManager manager = this.sensorManager;
        if (manager != null) {
            try {
                manager.unregisterListener(this);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error2.getMessage());
            }
        }
    }

    /** 平均值（原方法 register(ArrayList)）。 */
    private float avg(ArrayList<Float> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    float sum = 0.0f;
                    for (int i = 0; i < list.size(); i++) {
                        sum += list.get(i).floatValue();
                    }
                    return sum / list.size();
                }
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error.getMessage());
            }
        }
        return -1.0f;
    }

    /** 单例（原方法 AndroidIdFallbackReader(Context)）。 */
    public static AppLifeObserver AndroidIdFallbackReader(Context context) {
        if (INSTANCE == null) {
            synchronized (AppLifeObserver.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new AppLifeObserver();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return INSTANCE;
    }

    /** 最小值（原方法 CheatAppDetector(ArrayList)）。 */
    private float min(ArrayList<Float> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    float value = list.get(0).floatValue();
                    for (int i = 0; i < list.size(); i++) {
                        if (value > list.get(i).floatValue()) {
                            value = list.get(i).floatValue();
                        }
                    }
                    return value;
                }
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error.getMessage());
            }
        }
        return -1.0f;
    }

    /** 方差（原方法 AppInfoUtils(ArrayList)）。 */
    private float variance(ArrayList<Float> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    float mean = avg(list);
                    float sum = 0.0f;
                    for (int i = 0; i < list.size(); i++) {
                        float diff = list.get(i).floatValue() - mean;
                        sum += diff * diff;
                    }
                    return sum / list.size();
                }
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver", error.getMessage());
            }
        }
        return -1.0f;
    }

    /** 启动统计采样（原方法 AndroidIdFallbackReader()）。 */
    public void AndroidIdFallbackReader() {
        this.collecting = true;
        if (this.statsTimer != null) {
            SensorStatsTask task = this.statsTask;
            if (task != null) {
                task.cancel();
            }
            SensorStatsTask newTask = new SensorStatsTask();
            this.statsTask = newTask;
            this.statsTimer.schedule(newTask, this.statsPeriodMs);
        }
    }

    /** 当前 Activity 类（原方法 CheatAppDetector）。 */
    public Class<? extends Activity> CheatAppDetector() {
        return this.currentActivityClass;
    }

    /** 当前 Activity 全名（原方法 AppInfoUtils）。 */
    @NonNull
    public String AppInfoUtils() {
        Class<? extends Activity> cls = this.currentActivityClass;
        return cls == null ? "" : cls.getName();
    }

    /** 计算欧拉角（原方法 register()）。 */
    private String computeEuler() {
        SensorManager.getRotationMatrix(this.rotationMatrix, null, this.accelerometer, this.magneticField);
        SensorManager.getOrientation(this.rotationMatrix, this.orientation);
        return Math.toDegrees(this.orientation[0]) + ","
                + Math.toDegrees(this.orientation[1]) + ","
                + Math.toDegrees(this.orientation[2]);
    }

    /** 注册生命周期回调（原方法 register(Application)）。 */
    public void register(Application application) {
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    /** 上报 AutoReport（原私有方法 register(Context)）。 */
    private void reportAutoReport(Context context) {
        if (context == null) {
            return;
        }
        try {
            JSONObject json = new JSONObject();
            json.put("eventid", "AutoReport");
            JMA.report(context, json);
        } catch (Exception unused) {
        }
    }

    /** 批量注册传感器（原方法 register(int...)）。 */
    private void registerSensorList(int... sensorTypes) {
        if (com.jd.stat.security.JdStatGlobalContext.is2()) {
            this.requiredSensorCount = 6;
            for (int type : sensorTypes) {
                Sensor sensor = this.sensorManager.getDefaultSensor(type);
                if (sensor == null) {
                    this.requiredSensorCount--;
                } else {
                    this.sensorManager.registerListener(this, sensor, 3, this.sensorHandler);
                }
            }
        }
    }
}
