package com.jd.stat.security.jma.feature;

import android.content.Context;
import org.json.JSONObject;

/**
 * 特征组 O（原混淆类 {@code com.jd.stat.security.jma.feature.FeatureGroupO}，42 行）。
 *
 * <p>由 {@code FeatureManager} 的组 o 提供者调用，采集**应用/进程列表**维度：
 * <ul>
 *   <li>`appList` → 固定 "DeviceDynamicFeatureGroup"（占位，实际由其他模块填充）；</li>
 *   <li>`appCount` → 固定 "FeatureGroupAdapterDelegate"（占位）；</li>
 *   <li>`processCount` / `processList` → `com.jd.stat.common.ProcessCollector.getInfo(context)`（进程扫描结果）。</li>
 * </ul>
 *
 * <p>注意：与 `FeatureGroupN` 不同，组 o 的 appList/appCount 是占位值（"DeviceDynamicFeatureGroup"/"FeatureGroupAdapterDelegate"），
 * 说明部分字段由服务端下发或由其他采集器覆盖。
 */
public class FeatureGroupO extends FeatureGroupBase {

    /** appList 占位（原方法 FeatureCollector()）。 */
    private static Object appListPlaceholder() throws Exception {
        return "DeviceDynamicFeatureGroup";
    }

    /** appCount 占位（原方法 FeatureProvider()）。 */
    private static Object appCountPlaceholder() throws Exception {
        return "FeatureGroupAdapterDelegate";
    }

    @Override
    public JSONObject FeatureGroupAdapterDelegate(final Context context) {
        final JSONObject result = new JSONObject();
        final CollectionFieldHandler handler = CollectionFieldManager.b(result, FeatureGroupAdapter(), FeatureGroupAdapterDelegate());
        handler.a("appList", new FeatureProvider() {
            @Override
            public Object FeatureGroupAdapterDelegate() throws Exception {
                return appListPlaceholder();
            }
        });
        handler.a("appCount", new FeatureProvider() {
            @Override
            public Object FeatureGroupAdapterDelegate() throws Exception {
                return appCountPlaceholder();
            }
        });
        handler.a(new String[]{"processCount", "processList"},
                new com.jd.stat.common.utils.LazyFeatureProvider<JSONObject>(new com.jd.stat.common.utils.LazyLoader<JSONObject>() {
                    @Override
                    public JSONObject FeatureGroupAdapter() {
                        return result;
                    }

                    @Override
                    public Object FeatureGroupAdapterDelegate() throws Exception {
                        return com.jd.stat.common.ProcessCollector.getInfo(context);
                    }
                }));
        return result;
    }
}
