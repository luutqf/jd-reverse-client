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
import org.json.JSONObject;

/**
 * 传感器/运动监控（原混淆类 {@code com.jd.stat.common.ActivityLifecycleCallbacksDelegate}，661 行，
 * implements Application.ActivityLifecycleCallbacks + SensorEventListener）。
 *
 * <ConnectivityUtils>JD Stat 通过加速度/陀螺仪/光线/磁场传感器采集**设备运动特征**（用于风控/人机判定）：
 * <ul>
 *   <li>{@link #ClipboardMonitor()}：采集字段名数组 accelerometer/euler/gravity/light/orientation/magneticField/gyroscope；</li>
 *   <li>{@link #DeviceInfoChecker()}：输出键 az/ag/ro/lg（加速度/重力/旋转/光线）；</li>
 *   <li>{@link #BatteryVoltageReader()}：采集欧拉角（500ms 内 6 次采样，CountDownLatch 等待）；</li>
 *   <li>{@link #ConnectivityUtils()}：每 2000ms 聚合一次 az/ag/ro/lg 的 max/min/avg/var/cttm；</li>
 *   <li>结果写入 SP "sensorvalues"，{@link #DebugDetect()} 读取并触发 AutoReport；</li>
 *   <li>Activity 生命周期回调记录当前 Activity（用于页面级传感器特征）。</li>
 * </ul>
 *
 * <ConnectivityUtils>采样：SensorManager.registerListener(..., SENSOR_DELAY_GAME=1, handler: jma-sensor-thread)；
 * 采样数 6（无对应传感器则递减）；会话 id "jma_sid" 自增。
 *
 * <ConnectivityUtils>可读化说明：本文件为结构文档 + 关键实现；完整 661 行见原文件。
 */
public class SensorMotionMonitor implements Application.ActivityLifecycleCallbacks,
        SensorEventListener {

    /** 单例（原 G）。 */
    private static SensorMotionMonitor instance;

    /** 页面监听器（原 wField）。 */
    private ScreenShotListenManager pageObserver;

    /** 会话 ID（原 intField2）。 */
    private int sessionId;

    /** 传感器管理器（原 sensorManagerField）。 */
    private SensorManager sensorManager;

    /** 采样等待（原 countDownLatchField）。 */
    private volatile CountDownLatch sampleLatch;

    /** 当前 Activity 类（原 activityField）。 */
    private volatile Class<? extends Activity> currentActivity;

    /** 当前 Activity 引用（原 weakReferenceField）。 */
    public volatile WeakReference<Activity> activityRef;

    /** 传感器线程（原 handlerThreadField）。 */
    private HandlerThread sensorThread;

    /** 传感器 Handler（原 handlerField）。 */
    private Handler sensorHandler;

    /** 定时聚合任务（原 androidIdFallbackReaderField）。 */
    private TimerTask aggregateTask;

    /** Activity 创建计数（原 atomicIntegerField）。 */
    private final AtomicInteger activityCount = new AtomicInteger(0);

    /** 输出 JSON（原 jSONObjectField）。 */
    private JSONObject output = new JSONObject();

    /** 需要采样数（原 intField3，默认 6）。 */
    private int sampleTarget = 6;

    /** 是否采样中（原 booleanField3）。 */
    private volatile boolean sampling = false;

    /** 是否已停止（原 booleanField4）。 */
    private volatile boolean stopped = false;

    /** 重力（原 floatField）。 */
    private final float[] gravity = new float[3];

    /** 磁力（原 floatField2）。 */
    private final float[] magnetic = new float[3];

    /** 旋转矩阵（原 floatField3）。 */
    private final float[] rotationMatrix = new float[9];

    /** 欧拉角（原 floatField4）。 */
    private final float[] euler = new float[3];

    /** 采样计数（原 atomicIntegerField2）。 */
    private final AtomicInteger sampleCount = new AtomicInteger();

    /** 线程是否就绪（原 booleanField5）。 */
    private boolean threadReady = false;

    /** 最新聚合结果（原 jSONObjectField2）。 */
    private JSONObject sensorValues = new JSONObject();

    /** 加速度最大值缓存（原 floatField5）。 */
    private float maxAccel = 0.0f;

    /** 加速度最小值缓存（原 floatField6）。 */
    private float minAccel = 0.0f;

    /** 角速度缓存（原 floatField7）。 */
    private float rotationValue = 0.0f;

    /** 光线缓存（原 floatField8）。 */
    private float lightValue = 0.0f;

    /** 聚合定时器（原 timerField）。 */
    private final Timer timer = new Timer();

    /** 聚合间隔 ms（原 A=2000）。 */
    private final int intervalMs = 2000;

    /** 加速度样本（原 B）。 */
    private final ArrayList<Float> accelSamples = new ArrayList<>();

    /** 重力样本（原 C）。 */
    private final ArrayList<Float> gravitySamples = new ArrayList<>();

    /** 旋转样本（原 D）。 */
    private final ArrayList<Float> rotationSamples = new ArrayList<>();

    /** 光线样本（原 E）。 */
    private final ArrayList<Float> lightSamples = new ArrayList<>();

    /** 聚合中标记（原 F）。 */
    private boolean aggregating = false;

    /** 采集字段名（原方法 ClipboardMonitor）。 */
    public static String[] ClipboardMonitor() {
        return new String[]{"accelerometer", "euler", "gravity", "light",
                "orientation", "magneticField", "gyroscope"};
    }

    /** 输出键（原方法 DeviceInfoChecker）。 */
    public static String[] DeviceInfoChecker() {
        return new String[]{"az", "ag", "ro", "lg"};
    }

    /** 时间戳（原方法 FileCheckUtil，GMT+8）。 */
    private static String FileCheckUtil() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH)
                .format(Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime());
    }

    /** 聚合输出（原方法 ConnectivityUtils）。 */
    private void ConnectivityUtils() {
        try {
            float azAvg = average(accelSamples);
            float azVar = variance(accelSamples);
            float azMax = max(accelSamples);
            float azMin = min(accelSamples);
            accelSamples.clear();
            float agAvg = average(gravitySamples);
            float agVar = variance(gravitySamples);
            float agMax = max(gravitySamples);
            float agMin = min(gravitySamples);
            gravitySamples.clear();
            float roAvg = average(rotationSamples);
            float roVar = variance(rotationSamples);
            float roMax = max(rotationSamples);
            float roMin = min(rotationSamples);
            rotationSamples.clear();
            float lgAvg = average(lightSamples);
            float lgVar = variance(lightSamples);
            float lgMax = max(lightSamples);
            float lgMin = min(lightSamples);
            lightSamples.clear();
            String time = com.jd.stat.common.utils.JdStatUtils.a();
            JSONObject json = new JSONObject();
            json.put("az", new JSONObject().put("max", round(azMax)).put("min", round(azMin))
                    .put("avg", round(azAvg)).put("var", round(azVar)).put("cttm", time));
            json.put("ag", new JSONObject().put("max", round(agMax)).put("min", round(agMin))
                    .put("avg", round(agAvg)).put("var", round(agVar)).put("cttm", time));
            json.put("ro", new JSONObject().put("max", round(roMax)).put("min", round(roMin))
                    .put("avg", round(roAvg)).put("var", round(roVar)).put("cttm", time));
            json.put("lg", new JSONObject().put("max", round(lgMax)).put("min", round(lgMin))
                    .put("avg", round(lgAvg)).put("var", round(lgVar)).put("cttm", time));
            synchronized (this) {
                this.sensorValues = json;
                com.jd.stat.common.utils.JdStatPrefs.c("sensorvalues", json.toString());
            }
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver",
                    error.getMessage());
        } finally {
            this.aggregating = false;
        }
    }

    /** 注册传感器（原方法 DeviceEnvProbe）。 */
    private void startSensors() {
        try {
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().Z() && com.jd.stat.security.JdStatGlobalContext.is2()) {
                if (this.sensorManager == null && com.jd.stat.security.JdStatGlobalContext.field24887 != null) {
                    this.sensorManager = (SensorManager) com.jd.stat.security.JdStatGlobalContext.field24887
                            .getSystemService("sensor");
                }
                if (this.sensorManager == null || this.stopped) {
                    return;
                }
                registerSensors(4, 3, 1, 2, 9);
            }
        } catch (Throwable unused) {
        }
    }

    /** 当前 Activity 简单名（原方法 e）。 */
    public String getCurrentACTIVITY() {
        Class<? extends Activity> cls = this.currentActivity;
        return cls == null ? "" : cls.getSimpleName();
    }

    /** 采集欧拉角（原方法 BatteryVoltageReader）。 */
    public JSONObject BatteryVoltageReader() {
        this.output = new JSONObject();
        try {
            this.sampleLatch = new CountDownLatch(this.sampleTarget);
            this.sampling = true;
            long start = System.currentTimeMillis();
            this.sampleLatch.await(500L, TimeUnit.MILLISECONDS);
            com.jd.stat.common.utils.JdStatLogger.b("jma",
                    "wait time is " + (System.currentTimeMillis() - start));
            this.output.put("euler", orientation());
            this.sampling = false;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver",
                    error.getMessage());
        }
        return this.output;
    }

    /** 读取传感器值并触发 AutoReport（原方法 DebugDetect）。 */
    public JSONObject DebugDetect() {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().Z()) {
            return new JSONObject();
        }
        String cached = com.jd.stat.common.utils.JdStatPrefs.a("sensorvalues",
                this.sensorValues.toString());
        scheduleAggregate();
        try {
            return new JSONObject(cached);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver",
                    error.getMessage());
            return new JSONObject();
        }
    }

    /** Activity 创建计数（原方法 KernelEnvChecker）。 */
    public int KernelEnvChecker() {
        return this.activityCount.incrementAndGet();
    }

    /** 会话 ID（原方法 FirstBootChecker）。 */
    public int FirstBootChecker() {
        return this.sessionId;
    }

    /** 启动监控（原方法 RootCommandRunner）：sid + handler thread。 */
    public void RootCommandRunner() {
        int sid = com.jd.stat.common.utils.JdStatPrefs.a("jma_sid", 0) + 1;
        this.sessionId = sid;
        com.jd.stat.common.utils.JdStatPrefs.b("jma_sid", sid);
        HandlerThread thread = new HandlerThread("jma-sensor-thread");
        this.sensorThread = thread;
        thread.start();
        this.sensorHandler = new Handler(thread.getLooper());
        this.threadReady = true;
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    /** 页面回调（原方法 PackageInfoGetter）：ScreenShotListenManager.b(时间, Activity 全名)。 */
    public void PackageInfoGetter() {
        ScreenShotListenManager.b(FileCheckUtil(), AppInfoUtils());
    }

    /** 停止传感器（原方法 LocationProvider）。 */
    public void LocationProvider() {
        this.stopped = false;
        if (this.sensorManager != null) {
            try {
                this.sensorManager.unregisterListener(this);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AppLifeObserver",
                        error2.getMessage());
            }
        }
    }

    /** 平均值（原方法 a）。 */
    private float average(ArrayList<Float> list) {
        if (list == null || list.size() == 0) {
            return -1.0f;
        }
        float sum = 0.0f;
        for (Float value : list) {
            sum += value.floatValue();
        }
        return sum / list.size();
    }

    /** 单例（原方法 AndroidIdFallbackReader(Context)）。 */
    public static SensorMotionMonitor AndroidIdFallbackReader(Context context) {
        if (instance == null) {
            synchronized (SensorMotionMonitor.class) {
                if (instance == null) {
                    instance = new SensorMotionMonitor();
                }
            }
        }
        return instance;
    }

    /** 最小值（原方法 CheatAppDetector）。 */
    private float min(ArrayList<Float> list) {
        if (list == null || list.size() == 0) {
            return -1.0f;
        }
        float value = list.get(0).floatValue();
        for (Float item : list) {
            if (value > item.floatValue()) {
                value = item.floatValue();
            }
        }
        return value;
    }

    /** 方差（原方法 AppInfoUtils）。 */
    private float variance(ArrayList<Float> list) {
        if (list == null || list.size() == 0) {
            return -1.0f;
        }
        float avg = average(list);
        float sum = 0.0f;
        for (Float item : list) {
            float delta = item.floatValue() - avg;
            sum += delta * delta;
        }
        return sum / list.size();
    }

    /** 调度聚合（原方法 AndroidIdFallbackReader）。 */
    public void scheduleAggregate() {
        this.aggregating = true;
        if (this.timer != null) {
            if (this.aggregateTask != null) {
                this.aggregateTask.cancel();
            }
            AggregateTask task = new AggregateTask();
            this.aggregateTask = task;
            this.timer.schedule(task, this.intervalMs);
        }
    }

    /** 当前 Activity 类（原方法 CheatAppDetector）。 */
    public Class<? extends Activity> CheatAppDetector() {
        return this.currentActivity;
    }

    /** 当前 Activity 全名（原方法 AppInfoUtils）。 */
    public String AppInfoUtils() {
        Class<? extends Activity> cls = this.currentActivity;
        return cls == null ? "" : cls.getName();
    }

    /** 欧拉角（原私有方法 a）。 */
    private String orientation() {
        SensorManager.getRotationMatrix(this.rotationMatrix, null, this.gravity, this.magnetic);
        SensorManager.getOrientation(this.rotationMatrix, this.euler);
        return Math.toDegrees(this.euler[0]) + "," + Math.toDegrees(this.euler[1])
                + "," + Math.toDegrees(this.euler[2]);
    }

    /** 注册 Activity 生命周期（原方法 report(Application)）。 */
    public void report(Application application) {
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    /** 自动上报（原方法 report(Context)）。 */
    private void report(Context context) {
        if (context == null) {
            return;
        }
        try {
            JSONObject json = new JSONObject();
            json.put("eventid", "AutoReport");
            com.jd.stat.security.jma.JMA.report(context, json);
        } catch (Exception unused) {
        }
    }

    /** 注册指定传感器（原方法 report(int...)）。 */
    private void registerSensors(int... types) {
        if (com.jd.stat.security.JdStatGlobalContext.is2()) {
            this.sampleTarget = 6;
            for (int type : types) {
                Sensor sensor = this.sensorManager.getDefaultSensor(type);
                if (sensor == null) {
                    this.sampleTarget--;
                } else {
                    this.sensorManager.registerListener(this, sensor, 1, this.sensorHandler);
                }
            }
        }
    }

    /** 四舍五入（原方法 report(double)）。 */
    private double round(double value) {
        return Math.round(value * 100.0d) / 100.0d;
    }

    /** 最大值（原方法 AndroidIdFallbackReader(ArrayList)）。 */
    private float max(ArrayList<Float> list) {
        if (list == null || list.size() == 0) {
            return -1.0f;
        }
        float value = list.get(0).floatValue();
        for (Float item : list) {
            if (value < item.floatValue()) {
                value = item.floatValue();
            }
        }
        return value;
    }

    /** 聚合任务（原内部类 AndroidIdFallbackReader）：投递到传感器 Handler 后执行 ConnectivityUtils()。 */
    class AggregateTask extends TimerTask {
        @Override
        public void run() {
            if (SensorMotionMonitor.this.sensorHandler == null) {
                return;
            }
            SensorMotionMonitor.this.sensorHandler.post(new Runnable() {
                @Override
                public void run() {
                    SensorMotionMonitor.this.p();
                }
            });
        }
    }

    /** 页面监听（原内部类 a，implements ScreenShotListenManager.d）：页面变化 → PackageInfoGetter() 记录页面时间。 */
    class PageListener implements ScreenShotListenManager.d {
        @Override
        public void report(String page) {
            SensorMotionMonitor.this.q();
        }
    }

    // ==================== 生命周期回调 ====================

    @Override
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        this.activityCount.incrementAndGet();
    }

    @Override
    public void onActivityStarted(Activity activity) {
    }

    @Override
    public void onActivityResumed(Activity activity) {
        this.activityRef = new WeakReference<>(activity);
        this.currentActivity = activity.getClass();
        startSensors();
    }

    @Override
    public void onActivityPaused(Activity activity) {
    }

    @Override
    public void onActivityStopped(Activity activity) {
    }

    @Override
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
    }

    @Override
    public void onActivityDestroyed(Activity activity) {
    }

    // ==================== 传感器回调 ====================

    @Override
    public void onSensorChanged(SensorEvent event) {
        try {
            switch (event.sensor.getType()) {
                case Sensor.TYPE_ACCELEROMETER:
                    System.arraycopy(event.values, 0, this.gravity, 0, 3);
                    this.accelSamples.add(Float.valueOf(event.values[0]));
                    break;
                case Sensor.TYPE_GYROSCOPE:
                    this.rotationSamples.add(Float.valueOf(event.values[0]));
                    break;
                case Sensor.TYPE_LIGHT:
                    this.lightSamples.add(Float.valueOf(event.values[0]));
                    break;
                case Sensor.TYPE_GRAVITY:
                    this.gravitySamples.add(Float.valueOf(event.values[0]));
                    break;
                case Sensor.TYPE_MAGNETIC_FIELD:
                    System.arraycopy(event.values, 0, this.magnetic, 0, 3);
                    break;
                default:
            }
            if (this.sampling && this.sampleLatch != null) {
                this.sampleLatch.countDown();
            }
        } catch (Throwable ignored) {
        }
    }
}
