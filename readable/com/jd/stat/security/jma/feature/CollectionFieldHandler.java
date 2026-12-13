package com.jd.stat.security.jma.feature;

import com.jd.stat.common.JmaValueException;
import com.jd.taronative.utils.TNConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 采集字段处理器（原混淆类 {@code com.jd.stat.security.jma.feature.CollectionFieldHandler}）。
 *
 * <p>职责：按字段名采集值并写入目标 JSON，支持：
 * <ul>
 *   <li>缓存：配置采集间隔的字段会缓存到 `jma_collect_cache`（value + time）；</li>
 *   <li>两级取值：优先缓存 → 否则调用生产者 {@link FeatureProvider}；</li>
 *   <li>消费链：字段处理回调（{@link c}）与写入回调（{@link FeatureGroupAdapter}）；</li>
 *   <li>类型适配：COMMON / ARRAY / JSON；字符串模式下统一 String.valueOf。</li>
 * </ul>
 *
 * <p>异常映射：EmptyValue→""、NoPermission→"FeatureGroupAdapter"、NoValue→"FeatureGroupAdapterDelegate"、其他→"c"。
 *
 * <p>可读化说明：原字段 field24971…field24978、内部类 c、方法 FeatureGroupAdapterDelegate/FeatureGroupAdapter 已语义化。
 */
public class CollectionFieldHandler {

    /** 字段缓存（key → {value,time}）（原 field24971）。 */
    private static final Map<String, JSONObject> COLLECT_CACHE = new HashMap<>();

    /** 缓存是否需要持久化（原 field24972）。 */
    private static final AtomicBoolean CACHE_DIRTY = new AtomicBoolean(false);

    /** 目标 JSON（原 field24973）。 */
    private JSONObject target;

    /** 是否字符串化（原 field24974）。 */
    private boolean stringify;

    /** 前置处理器（原 field24975）。 */
    private c preProcessor;

    /** 后置处理器（原 field24976）。 */
    private com.jd.stat.security.jma.feature.FeatureCollector postProcessor;

    /** 写入回调（原 field24977）。 */
    private FeatureGroupAdapter writeListener;

    /** 字段监听器集合（原 field24978）。 */
    private HashSet<FeatureGroupAdapterDelegate> listeners = new HashSet<>();

    /** 字段取值类型（原枚举 FieldType）。 */
    public enum FieldType {
        COMMON,
        ARRAY,
        JSON
    }

    /** 字段监听器（原接口 FeatureGroupAdapterDelegate）。 */
    public interface FeatureGroupAdapterDelegate {
        void FeatureGroupAdapterDelegate(String key);

        void FeatureGroupAdapterDelegate(String key, Object value);
    }

    /** 写入监听器（原接口 FeatureGroupAdapter）。 */
    public interface FeatureGroupAdapter {
        void FeatureGroupAdapterDelegate(String key, Object value);
    }

    /** 从 JSON 取字段的生产者（原内部类 c）。 */
    public static class JsonFieldProvider implements FeatureProvider {
        private final com.jd.stat.common.utils.LazyLoader<JSONObject> jsonProvider;
        private final String fieldName;

        public JsonFieldProvider(com.jd.stat.common.utils.LazyLoader<JSONObject> jsonProvider,
                                 String fieldName) {
            this.jsonProvider = jsonProvider;
            this.fieldName = fieldName;
        }

        @Override
        public Object FeatureGroupAdapterDelegate() throws Exception {
            JSONObject json = this.jsonProvider.b();
            return json.has(this.fieldName) ? json.opt(this.fieldName) : "FeatureGroupAdapterDelegate";
        }
    }

    public CollectionFieldHandler(JSONObject target) {
        this.target = target == null ? new JSONObject() : target;
    }

    /** 初始化缓存（原方法 FeatureGroupAdapterDelegate()）：读取 `jma_collect_cache`。 */
    public static void FeatureGroupAdapterDelegate() {
        HashMap<String, JSONObject> loaded = new HashMap<>();
        try {
            String cached = com.jd.stat.common.utils.JdStatPrefs.a("jma_collect_cache", "");
            if (!android.text.TextUtils.isEmpty(cached)) {
                JSONObject json = new JSONObject(cached);
                Iterator<String> keys = json.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    JSONObject item = json.optJSONObject(key);
                    if (item != null && item.has("value") && item.has("time")) {
                        loaded.put(key, item);
                    }
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.CFH", "load cache error", error2);
        }
        synchronized (COLLECT_CACHE) {
            COLLECT_CACHE.clear();
            COLLECT_CACHE.putAll(loaded);
        }
    }

    /** 持久化缓存（原方法 FeatureGroupAdapter()）：写回 `jma_collect_cache`。 */
    public static void FeatureGroupAdapter() {
        if (!CACHE_DIRTY.compareAndSet(true, false)) {
            return;
        }
        try {
            JSONObject json = new JSONObject();
            synchronized (COLLECT_CACHE) {
                for (String key : COLLECT_CACHE.keySet()) {
                    json.put(key, COLLECT_CACHE.get(key));
                }
            }
            com.jd.stat.common.utils.JdStatPrefs.c("jma_collect_cache", json.toString());
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.CFH", "save cache error", error2);
        }
    }

    /** 添加字段监听（原方法 FeatureGroupAdapterDelegate(FeatureGroupAdapterDelegate)）。 */
    public void FeatureGroupAdapterDelegate(FeatureGroupAdapterDelegate listener) {
        if (listener != null) {
            this.listeners.add(listener);
        }
    }

    /** 设置前置处理器（原方法 FeatureGroupAdapter(c)）。 */
    public void FeatureGroupAdapter(c processor) {
        this.preProcessor = processor;
    }

    /** 设置写入监听（原方法 FeatureGroupAdapterDelegate(FeatureGroupAdapter)）。 */
    public void FeatureGroupAdapterDelegate(FeatureGroupAdapter listener) {
        this.writeListener = listener;
    }

    /** 设置后置处理器（原方法 FeatureGroupAdapterDelegate(c)）。 */
    public void FeatureGroupAdapterDelegate(com.jd.stat.security.jma.feature.FeatureCollector processor) {
        this.postProcessor = processor;
    }

    /** 采集字段（默认 COMMON）（原方法 FeatureGroupAdapterDelegate(String,FeatureProvider)）。 */
    public void FeatureGroupAdapterDelegate(String key, FeatureProvider provider) {
        FeatureGroupAdapterDelegate(key, provider, FieldType.COMMON);
    }

    /**
     * 采集字段（原方法 FeatureGroupAdapterDelegate(String,FeatureProvider,FieldType)）：
     * ① 缓存检查（配置采集间隔）→ ② 前置处理器 → ③ 生产者取值 → ④ 后置处理器
     * → ⑤ 类型适配 → ⑥ 写入目标 JSON → ⑦ 更新缓存。
     */
    public void FeatureGroupAdapterDelegate(String key, FeatureProvider provider, FieldType fieldType) {
        HashMap<String, Long> intervals = com.jd.stat.security.JdStatConfigFacade.getInstance().F();
        if (intervals != null) {
            try {
                if (intervals.containsKey(key)) {
                    Long interval = intervals.get(key);
                    if (interval != null && interval.longValue() > 0) {
                        long now = System.currentTimeMillis();
                        JSONObject cached;
                        synchronized (COLLECT_CACHE) {
                            cached = COLLECT_CACHE.get(key);
                        }
                        if (cached != null
                                && now - cached.optLong("time") < interval.longValue() * 1000) {
                            Object value = cached.opt("value");
                            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.CFH",
                                    "collect key=" + key + " from cache value=" + value);
                            if (this.stringify) {
                                value = String.valueOf(value);
                            }
                            FeatureGroupAdapterDelegate(key, value);
                            return;
                        }
                    }
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.CFH",
                        "collectInterval cache check error for key:" + key, error2);
            }
        }
        Object value = null;
        boolean freshValue = false;
        boolean empty = false;
        try {
            Object produced = this.preProcessor != null
                    ? this.preProcessor.a(key, null) : null;
            if ((produced instanceof String) && fieldType == FieldType.ARRAY) {
                String text = (String) produced;
                if (!text.startsWith(TNConstants.LEFT_SQUARE_BRACKET) || !text.endsWith("]")) {
                    JSONArray array = new JSONArray();
                    array.put(produced);
                    produced = array;
                }
            }
            value = produced;
            empty = (value instanceof String) && ((String) value).isEmpty();
            if (value == null && provider != null) {
                for (FeatureGroupAdapterDelegate listener : this.listeners) {
                    listener.a(key);
                }
                long start = System.currentTimeMillis();
                try {
                    value = provider.a();
                } catch (JmaValueException.EmptyValue unused) {
                    value = "";
                    empty = true;
                } catch (JmaValueException.NoPermission unused2) {
                    value = "FeatureGroupAdapter";
                } catch (JmaValueException.NoValue unused3) {
                    value = "FeatureGroupAdapterDelegate";
                } catch (Throwable unused4) {
                    value = "c";
                }
                long cost = System.currentTimeMillis() - start;
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.CFH",
                        "collect key=" + key + " from real timecost=" + cost + "ms");
                if (cost > com.jd.stat.security.JdStatConfigFacade.getInstance().m()) {
                    com.jd.stat.security.ErrorReportBridge.a("jma_cost_collectKey", "", key, "" + value,
                            "total_cost", Long.valueOf(cost));
                }
                for (FeatureGroupAdapterDelegate listener : this.listeners) {
                    listener.a(key, value);
                }
                if (this.writeListener != null) {
                    this.writeListener.a(key, value);
                }
                freshValue = true;
            }
            if (this.postProcessor != null && !empty) {
                Object processed = this.postProcessor.a(key, value);
                if (processed != null) {
                    value = processed;
                }
            }
            if (value == null) {
                value = "c";
            }
            if (!this.stringify && fieldType == FieldType.ARRAY && !(value instanceof JSONArray)) {
                JSONArray array = new JSONArray();
                array.put(value);
                value = array;
            }
        } catch (Throwable unused5) {
            if (this.stringify || fieldType != FieldType.ARRAY) {
                value = "c";
            } else {
                JSONArray array = new JSONArray();
                array.put("c");
                value = array;
            }
        }
        if (this.stringify) {
            FeatureGroupAdapterDelegate(key, String.valueOf(value));
        } else {
            FeatureGroupAdapterDelegate(key, value);
        }
        if (!freshValue || intervals == null) {
            return;
        }
        try {
            if (intervals.containsKey(key)) {
                JSONObject item = new JSONObject();
                item.put("value", value);
                item.put("time", System.currentTimeMillis());
                synchronized (COLLECT_CACHE) {
                    COLLECT_CACHE.put(key, item);
                }
                CACHE_DIRTY.set(true);
            }
        } catch (Throwable error3) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.CFH",
                    "collectInterval cache update error for key:" + key, error3);
        }
    }

    /** 写入目标 JSON（原方法 FeatureGroupAdapterDelegate(String,Object)）。 */
    public void FeatureGroupAdapterDelegate(String key, Object value) {
        try {
            try {
                this.target.put(key, value);
            } catch (JSONException unused) {
                this.target.put(key, "c");
            }
        } catch (JSONException error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.CFH", "error to put key:" + key, error);
        }
    }

    /** 设置是否字符串化（原方法 FeatureGroupAdapterDelegate(boolean)）。 */
    public void FeatureGroupAdapterDelegate(boolean stringify) {
        this.stringify = stringify;
    }

    /** 批量采集 JSON 字段（原方法 FeatureGroupAdapterDelegate(String[],FeatureProvider)）。 */
    public void FeatureGroupAdapterDelegate(String[] keys, com.jd.stat.common.utils.LazyLoader<JSONObject> jsonProvider) {
        for (String key : keys) {
            FeatureGroupAdapterDelegate(key, new JsonFieldProvider(jsonProvider, key));
        }
    }
}
