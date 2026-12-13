package com.jd.security.jdguard.module;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * 配置模块基类（原混淆类 {@code ks.a}，124 行，implements {@link ms.ConfigModule}）。
 *
 * <p>JDG 动态配置模块（CONFIG/UPGRADE）的公共基类：
 * <ul>
 *   <li>持有处理器列表 {@code ls.b}（ls.d/ls.a/ls.c/e 等，按类型检索）；</li>
 *   <li>键：{@link #getTimestampKEY()} 上次时间戳 key、{@link #getVersionKEY()} 版本 key、{@link #getKEY()} 间隔 key；</li>
 *   <li>状态存取委托 {@link ns.DynamicEventStore}（ns.d）；</li>
 *   <li>{@link #getByGet(Class)}：按类型取处理器；</li>
 *   <li>{@link #writeVersion(int)} / {@link #writeVersion2(String,int)}：写版本；{@link #write()} 写时间。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field61728…field61733、方法 a~r 已语义化。
 */
public abstract class ConfigModuleBase implements ms.ConfigModule {

    /** 处理器列表（原 field61730）。 */
    protected final List<ls.b> handlers = new CopyOnWriteArrayList<>();

    /** 是否重试（原 field61731）。 */
    protected boolean retry;

    /** 忙时长（原 field61732）。 */
    protected long busyDuration = 0;

    /** 请求中标记（原 field61733）。 */
    public final AtomicBoolean requesting = new AtomicBoolean(false);

    /** Context（原 field61728）。 */
    protected final Context context = os.EvaEngineContext.getContext();

    /** 事件存储（原 field61729）。 */
    protected final ns.DynamicEventStore store = ns.DynamicEventStore.getInstance();

    /** 上次执行时间（原私有方法 h）。 */
    private long lastTime() {
        return this.store.j(getTimestampKEY(), 0L);
    }

    /** 上次执行时间（原方法 a）。 */
    @Override
    public long getTime() {
        return lastTime();
    }

    /** 默认间隔 1 天（原方法 c）。 */
    @Override
    public long get1() {
        return 86400000L;
    }

    /** 是否可执行（默认 true）（原方法 e）。 */
    @Override
    public boolean is() {
        return true;
    }

    /** 注册处理器（原方法 f）。 */
    protected void register(ls.b handler) {
        this.handlers.add(handler);
    }

    /** 当前版本（原方法 g）。 */
    protected int getCurrentVersion() {
        return this.store.f(getVersionKEY(), 0);
    }

    /** 按类型取处理器（原方法 i）。 */
    public <T> T getByGet(Class<T> cls) {
        for (ls.b handler : this.handlers) {
            if (handler.getClass().equals(cls)) {
                return (T) handler;
            }
        }
        return null;
    }

    /** 读时间戳（原方法 j）。 */
    protected long readTimestamp(long defaultValue) {
        return this.store.j(getKEY(), defaultValue);
    }

    /** 上次时间戳 key（子类）（原方法 k）。 */
    public abstract String getTimestampKEY();

    /** 版本 key（子类）（原方法 l）。 */
    public abstract String getVersionKEY();

    /** 忙时长（原方法 m）。 */
    public long getNumber() {
        return this.busyDuration;
    }

    /** 写版本（原方法 n）。 */
    protected boolean writeVersion(int version) {
        return writeVersion2(getVersionKEY(), version);
    }

    /** 写版本（原方法 o）。 */
    protected boolean writeVersion2(String key, int version) {
        return this.store.z(key, version);
    }

    /** 写时间（原方法 p）。 */
    protected void write() {
        this.store.y(getTimestampKEY(), System.currentTimeMillis());
    }

    /** 写间隔（分钟）（原方法 q）。 */
    protected void write2(int minutes) {
        this.store.y(getKEY(), ((long) (minutes * 60)) * 1000);
    }

    /** 间隔 key（子类）（原方法 r）。 */
    public abstract String getKEY();

    @Override
    public js.c request() {
        return null;
    }

    @Override
    public boolean retry() {
        return this.retry;
    }

    @Override
    public void getBByJSONObject(JSONObject json) {
    }

    @Override
    public void getDByJSONObject(JSONObject json) {
    }

    @Override
    public void onFailed(String message) {
    }

    @Override
    public void onSuccess(JSONObject json) {
    }
}
