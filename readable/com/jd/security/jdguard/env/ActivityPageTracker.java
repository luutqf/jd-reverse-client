package com.jd.security.jdguard.env;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Activity 页面轨迹追踪（原混淆类 {@code zs.a}，178 行，
 * implements Application.ActivityLifecycleCallbacks）。
 *
 * <p>JDG EVA 环境扫描的**页面停留/切换维度**：
 * <ul>
 *   <li>注册 ActivityLifecycleCallbacks（{@link #register()}）；</li>
 *   <li>onActivityStarted：首个 Activity → ENTER(3)，后续 → START(0)；</li>
 *   <li>onActivityStopped：还有前台 Activity → STOP(1)；最后一个 → LEAVE(2) 并清空队列；</li>
 *   <li>事件队列 ≤200，元素 {时间, Activity 类名, 事件码}；</li>
 *   <li>{@link #getJSONARRAY()}：输出 JSONArray `[{"1":类名,"2":时间,"3":码}]`。</li>
 * </ul>
 *
 * <p>单例：{@link #getInstance()}。
 *
 * <p>可读化说明：原字段 field75243…field75246、内部类 C1490a/b、枚举 c、方法 a~h 已语义化。
 */
public class ActivityPageTracker implements Application.ActivityLifecycleCallbacks {

    /** 当前前台 Activity 计数（原 field75243）。 */
    private int foregroundCount = 0;

    /** 事件队列（原 field75244，≤200）。 */
    private List<PageEvent> events = new ArrayList<>(200);

    /** 是否已注册（原 field75245）。 */
    private AtomicBoolean registered = new AtomicBoolean(false);

    /** Context（原 field75246）。 */
    private Context context = os.EvaEngineContext.getContext();

    /** 页面事件（原内部类 C1490a）。 */
    private static class PageEvent {
        /** 时间（原 field75247）。 */
        public long timestamp;

        /** Activity 类名（原 field75248）。 */
        public String activityName;

        /** 事件类型（原 field75249）。 */
        public EventType type;

        PageEvent(long timestamp, Activity activity, EventType type) {
            this.timestamp = timestamp;
            this.type = type;
            this.activityName = activity.getClass().getName();
        }
    }

    /** 单例持有（原内部类 b）。 */
    private static final class Holder {
        static final ActivityPageTracker INSTANCE = new ActivityPageTracker();
    }

    /** 事件类型（原枚举 c）。 */
    enum EventType {
        START(0),
        STOP(1),
        LEAVE(2),
        ENTER(3);

        private final int code;

        EventType(int code) {
            this.code = code;
        }
    }

    /** 添加事件（原私有方法 a）。 */
    private boolean addEvent(Activity activity, EventType type) {
        if (this.events != null && this.events.size() < 200) {
            return this.events.add(new PageEvent(System.currentTimeMillis(), activity, type));
        }
        return false;
    }

    /** 清空队列（原私有方法 c）。 */
    private void clearEvents() {
        try {
            if (this.events != null) {
                this.events.clear();
            }
        } catch (Throwable unused) {
        }
    }

    /** 单例（原方法 e）。 */
    public static ActivityPageTracker getInstance() {
        return Holder.INSTANCE;
    }

    /** 清空（原方法 b）。 */
    public void perform() {
        try {
            clearEvents();
        } catch (Throwable unused) {
        }
    }

    /** 事件数量（原方法 d）。 */
    public int getEventCount() {
        return this.events == null ? 0 : this.events.size();
    }

    /** 输出 JSONArray（原方法 f）。 */
    public JSONArray getJSONARRAY() {
        if (this.events == null || this.events.isEmpty()) {
            return null;
        }
        try {
            JSONArray array = new JSONArray();
            for (PageEvent event : this.events) {
                JSONObject json = new JSONObject();
                json.put("1", event.activityName);
                json.put("2", event.timestamp);
                json.put("3", event.type.code);
                array.put(json);
            }
            return array;
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 注册（原方法 g）。 */
    public void register() {
        if (!(this.context instanceof Application) || this.registered.getAndSet(true)) {
            return;
        }
        ((Application) this.context).registerActivityLifecycleCallbacks(this);
    }

    /** 反注册（原方法 h）。 */
    public void register2() {
        try {
            if (this.context instanceof Application && this.registered.getAndSet(false)) {
                ((Application) this.context).unregisterActivityLifecycleCallbacks(this);
            }
        } catch (Throwable unused) {
        }
    }

    @Override
    public void onActivityStarted(@NonNull Activity activity) {
        addEvent(activity, this.foregroundCount == 0 ? EventType.ENTER : EventType.START);
        this.foregroundCount++;
    }

    @Override
    public void onActivityStopped(@NonNull Activity activity) {
        int count = this.foregroundCount - 1;
        this.foregroundCount = count;
        if (count != 0) {
            addEvent(activity, EventType.STOP);
        } else {
            addEvent(activity, EventType.LEAVE);
            clearEvents();
        }
    }

    @Override
    public void onActivityCreated(@NonNull Activity activity,
                                  @Nullable Bundle savedInstanceState) {
    }

    @Override
    public void onActivityResumed(@NonNull Activity activity) {
    }

    @Override
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override
    public void onActivitySaveInstanceState(@NonNull Activity activity,
                                            @NonNull Bundle outState) {
    }
}
