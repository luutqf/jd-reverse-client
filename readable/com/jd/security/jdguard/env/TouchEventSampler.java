package com.jd.security.jdguard.env;

import android.app.Activity;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * 触摸事件采样器（原混淆类 {@code zs.f0}，149 行，TRIT）。
 *
 * <p>按概率采样 MotionEvent 存入环形缓冲（供环境扫描维度 23 "trit" 上报）：
 * <ul>
 *   <li>采样率：{@link #setConfig} 配置的 double（默认 0.01，即约 1% 事件）；</li>
 *   <li>缓冲：最多 {@link #maxSamples} 条（默认 3），满后覆盖最旧；</li>
 *   <li>每条采样 15 个字段（见 {@link #sample}）；</li>
 *   <li>读取：{@link #read()} 返回按时间顺序旋转后的不可变列表。</li>
 * </ul>
 *
 * <p>入口：{@link #getEvent(Activity,MotionEvent)} → 开关 `os.a.b0()` 开启时采样。
 *
 * <p>可读化说明：原字段 field75294…field75299、内部类 b、方法 a~e 已语义化。
 */
public class TouchEventSampler {

    /** 随机数（原 field75294）。 */
    private final Random random;

    /** 采样缓冲（List<15 字段>）（原 field75295）。 */
    private final List<List<String>> samples;

    /** 环形写指针（原 field75296）。 */
    private volatile int writeIndex;

    /** 是否启用（原 field75297）。 */
    private volatile boolean enabled;

    /** 采样率（原 field75298）。 */
    private volatile double sampleRate;

    /** 最大采样条数（原 field75299）。 */
    private volatile int maxSamples;

    /** 单例持有（原内部类 b）。 */
    private static final class Holder {
        static final TouchEventSampler INSTANCE = new TouchEventSampler();
    }

    private TouchEventSampler() {
        this.random = new Random();
        this.samples = Collections.synchronizedList(new ArrayList());
        this.sampleRate = 0.01d;
        this.maxSamples = 3;
    }

    /** 单例（原方法 getInstance()）。 */
    public static TouchEventSampler getInstance() {
        return Holder.INSTANCE;
    }

    /** 事件分发入口（原静态方法 c）：开关 `os.a.b0()` 开启时采样。 */
    public static void getEvent(Activity activity, MotionEvent event) {
        if (os.a.b0()) {
            getInstance().sample(event);
        }
    }

    /** 采样单个事件（原方法 e）：15 字段，环形覆盖。 */
    private void sample(MotionEvent event) {
        if (!this.enabled || this.random.nextDouble() >= this.sampleRate) {
            return;
        }
        try {
            ArrayList<String> fields = new ArrayList<>(15);
            fields.add(String.valueOf(event.getAction()));
            fields.add(String.valueOf(event.getRawX()));
            fields.add(String.valueOf(event.getRawY()));
            fields.add(String.valueOf(event.getDeviceId()));
            fields.add(String.valueOf(event.getToolType(0)));
            fields.add(String.valueOf(event.getSize()));
            fields.add(String.valueOf(event.getTouchMinor()));
            fields.add(String.valueOf(event.getTouchMajor()));
            fields.add(String.valueOf(event.getPressure()));
            fields.add(String.valueOf(event.getXPrecision()));
            fields.add(String.valueOf(event.getYPrecision()));
            fields.add(String.valueOf(event.getSource()));
            fields.add(String.valueOf(event.getFlags()));
            fields.add(String.valueOf(event.getEventTime()));
            fields.add(String.valueOf(event.getDownTime()));
            synchronized (this.samples) {
                if (this.samples.size() < this.maxSamples) {
                    this.samples.add(fields);
                } else {
                    this.samples.set(this.writeIndex % this.samples.size(), fields);
                }
                this.writeIndex = (this.writeIndex + 1) % this.maxSamples;
            }
        } catch (Throwable unused) {
        }
    }

    /** 读取采样（按写入顺序旋转）（原方法 read()）。 */
    public List<List<String>> read() {
        synchronized (this.samples) {
            if (this.samples.isEmpty()) {
                return Collections.emptyList();
            }
            ArrayList<List<String>> copy = new ArrayList<>(this.samples);
            if (copy.size() == this.maxSamples) {
                Collections.rotate(copy, -this.writeIndex);
            }
            return Collections.unmodifiableList(copy);
        }
    }

    /** 配置采样（原方法 d）：enable/rate/maxSamples；参数非法时禁用并清空。 */
    public void setConfig(boolean enabled, double rate, int maxSamples) {
        if (Double.isNaN(rate) || Double.isInfinite(rate) || rate < 0.0d || rate > 1.0d) {
            this.enabled = false;
            this.sampleRate = 0.0d;
            synchronized (this.samples) {
                this.samples.clear();
                this.writeIndex = 0;
            }
            return;
        }
        this.enabled = enabled;
        this.sampleRate = rate;
        if (!enabled) {
            this.maxSamples = maxSamples;
            synchronized (this.samples) {
                this.samples.clear();
                this.writeIndex = 0;
            }
            return;
        }
        if (maxSamples != this.maxSamples) {
            synchronized (this.samples) {
                int oldMax = this.maxSamples;
                this.maxSamples = maxSamples;
                if (maxSamples < oldMax && this.samples.size() > maxSamples) {
                    ArrayList<List<String>> copy = new ArrayList<>(this.samples);
                    if (copy.size() == oldMax) {
                        Collections.rotate(copy, -this.writeIndex);
                    }
                    List<List<String>> tail = copy.subList(
                            Math.max(0, copy.size() - maxSamples), copy.size());
                    this.samples.clear();
                    this.samples.addAll(tail);
                }
                this.writeIndex = this.samples.size() % this.maxSamples;
            }
        }
    }
}
