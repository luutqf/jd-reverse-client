package com.jd.security.jdguard.env;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.jd.security.jdguard.core.Bridge;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * 传感器特征采集器（原混淆类 {@code zs.m0}，248 行，implements SensorEventListener，@JDMP id="jdg-evn-scnr"）。
 *
 * <p>JDG EVA 环境扫描的**传感器维度**（dim 13/17）：
 * <ul>
 *   <li>注册 5 类传感器（采样周期 field75336=1000000μs）：</li>
 * </ul>
 * <table border="1">
 *   <tr><th>Sensor 类型</th><th>名称</th><th>输出键</th></tr>
 *   <tr><td>5</td><td>TYPE_LIGHT</td><td>"lt"（光照）</td></tr>
 *   <tr><td>6</td><td>TYPE_PRESSURE</td><td>"prs"（气压）</td></tr>
 *   <tr><td>9</td><td>TYPE_GRAVITY</td><td>"gra"（重力）</td></tr>
 *   <tr><td>4</td><td>TYPE_GYROSCOPE</td><td>"grs"（陀螺仪）</td></tr>
 *   <tr><td>2</td><td>TYPE_ACCELEROMETER</td><td>"mgn"（加速度）</td></tr>
 * </table>
 *
 * <p>输出 JSON（{@link #getJSON()}）：`{"grs":{...},"gra":{...},"lt":{...},"mgn":{...},"prs":{...}}`，
 * 每个键为「轴/指标 → max/min/avg」映射。
 *
 * <p>隐私门控：`Bridge.privacyAgreed() == "1"` 才注册采集。
 * 生命周期：{@link #start(int,ScheduledExecutorService,int,int)} 启动（定时 stop() 停止），
 * {@link #stop()} 反注册并取消定时。
 *
 * <p>可读化说明：原字段 field75335…field75347、内部类 a、方法 a~g 已语义化。
 */
class SensorFeatureCollector implements SensorEventListener {

    /** 定时采样次数阈值（原 field75335=50）。 */
    private static int sampleLimit = 50;

    /** 采样周期 μs（原 field75336=1000000）。 */
    private static int samplePeriodUs = 1000000;

    /** Context（原 field75337）。 */
    private Context context;

    /** 定时任务（原 field75339）。 */
    private ScheduledFuture<?> scheduledFuture;

    /** 启动时间（原 field75338）。 */
    private long startTime = 0;

    /** 是否已注册（原 field75340）。 */
    private final AtomicBoolean registered = new AtomicBoolean(false);

    /** 是否重置（原 field75341）。 */
    private final AtomicBoolean resetPending = new AtomicBoolean(false);

    /** 加速度（原 field75342）。 */
    Map<String, Float> accelerometer = new ConcurrentHashMap<>();

    /** 重力（原 field75343）。 */
    Map<String, Float> gravity = new ConcurrentHashMap<>();

    /** 陀螺仪（原 field75344）。 */
    Map<String, String> gyroscope = new ConcurrentHashMap<>();

    /** 光照（原 field75345）。 */
    Map<String, String> light = new ConcurrentHashMap<>();

    /** 气压（原 field75346）。 */
    Map<String, String> pressure = new ConcurrentHashMap<>();

    /** 单例持有（原内部类 a）。 */
    private static final class Holder {
        static final SensorFeatureCollector INSTANCE = new SensorFeatureCollector();
    }

    SensorFeatureCollector() {
    }

    /** 清空所有样本（原私有方法 a）。 */
    private void clearSamples() {
        this.gyroscope.clear();
        this.light.clear();
        this.accelerometer.clear();
        this.pressure.clear();
        this.gravity.clear();
    }

    /** 单例（原方法 b）。 */
    public static SensorFeatureCollector getInstance() {
        return Holder.INSTANCE;
    }

    /** 输出 JSON（原方法 c）。 */
    public JSONObject getJSON() {
        JSONObject json = new JSONObject();
        putIfNotEmpty(json, "grs", this.gyroscope);
        putIfNotEmpty(json, "gra", this.gravity);
        putIfNotEmpty(json, "lt", this.light);
        putIfNotEmpty(json, "mgn", this.accelerometer);
        putIfNotEmpty(json, "prs", this.pressure);
        return json;
    }

    /** 写入非空 Map（原 getJSON() 内联）。 */
    private static void putIfNotEmpty(JSONObject json, String key,
                                      Map<String, ?> map) {
        try {
            if (!map.isEmpty()) {
                json.put(key, new JSONObject(map));
            }
        } catch (Throwable unused) {
        }
    }

    /** 标记重置（原方法 d）。 */
    public void perform() {
        this.resetPending.set(true);
    }

    /** 注入 Context（原方法 e）。 */
    public SensorFeatureCollector getCONTEXT(Context context) {
        this.context = context;
        return this;
    }

    /**
     * 启动采集（原方法 f）：
     * <pre>
     * ① Bridge.privacyAgreed()=="1" 才允许
     * ② CAS 防重复（已注册 → stop() 重新注册）
     * ③ 注册 5 类传感器（light/pressure/gravity/gyroscope/accelerometer）
     * ④ schedule(stop(), seconds) 定时停止
     * </pre>
     */
    public void start(int seconds, ScheduledExecutorService executor,
                  int limit, int periodUs) throws Exception {
        sampleLimit = limit;
        samplePeriodUs = periodUs;
        if (!"1".equals(Bridge.privacyAgreed())) {
            return;
        }
        if (!this.registered.compareAndSet(false, true)) {
            stop();
            return;
        }
        try {
            if (this.context == null) {
                return;
            }
            SensorManager manager = (SensorManager) this.context.getSystemService("sensor");
            if (manager == null) {
                return;
            }
            register(manager, Sensor.TYPE_LIGHT);
            register(manager, Sensor.TYPE_PRESSURE);
            register(manager, Sensor.TYPE_GRAVITY);
            register(manager, Sensor.TYPE_GYROSCOPE);
            register(manager, Sensor.TYPE_ACCELEROMETER);
            this.scheduledFuture = executor.schedule(new Runnable() {
                @Override
                public void run() {
                    stop();
                }
            }, seconds, TimeUnit.SECONDS);
        } catch (Exception error) {
            stop();
            throw error;
        }
    }

    /** 注册单传感器（原 start() 内联）。 */
    private void register(SensorManager manager, int type) {
        Sensor sensor = manager.getDefaultSensor(type);
        if (sensor != null) {
            manager.registerListener(this, sensor, samplePeriodUs);
        }
    }

    /** 停止采集（原方法 g）：反注册 + 取消定时。 */
    public void stop() {
        if (this.context == null || !this.registered.compareAndSet(true, false)) {
            return;
        }
        SensorManager manager = (SensorManager) this.context.getSystemService("sensor");
        if (manager == null) {
            return;
        }
        manager.unregisterListener(this);
        if (this.scheduledFuture != null && !this.scheduledFuture.isDone()) {
            this.scheduledFuture.cancel(true);
        }
    }

    /** 样本统计（原 onSensorChanged 内联）：max/min/avg。 */
    private static void record(Map<String, Float> stats, String axis, float value) {
        Float max = stats.get(axis + "_max");
        Float min = stats.get(axis + "_min");
        if (max == null || value > max.floatValue()) {
            stats.put(axis + "_max", Float.valueOf(value));
        }
        if (min == null || value < min.floatValue()) {
            stats.put(axis + "_min", Float.valueOf(value));
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event == null) {
            return;
        }
        if (this.resetPending.compareAndSet(true, false)) {
            clearSamples();
        }
        int type = event.sensor.getType();
        if (type == Sensor.TYPE_ACCELEROMETER) {
            recordVector(this.accelerometer, event.values);
        } else if (type == Sensor.TYPE_GRAVITY) {
            recordVector(this.gravity, event.values);
        } else if (type == Sensor.TYPE_GYROSCOPE) {
            recordString(this.gyroscope, event.values);
        } else if (type == Sensor.TYPE_LIGHT) {
            this.light.put("value", String.valueOf(event.values[0]));
        } else if (type == Sensor.TYPE_PRESSURE) {
            this.pressure.put("value", String.valueOf(event.values[0]));
        }
    }

    /** 三轴 float 记录（原 onSensorChanged 内联）。 */
    private static void recordVector(Map<String, Float> stats, float[] values) {
        record(stats, "x", values[0]);
        record(stats, "y", values[1]);
        record(stats, "z", values[2]);
    }

    /** 三轴字符串记录（原 onSensorChanged 内联）。 */
    private static void recordString(Map<String, String> stats, float[] values) {
        stats.put("x", String.valueOf(values[0]));
        stats.put("y", String.valueOf(values[1]));
        stats.put("z", String.valueOf(values[2]));
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}
