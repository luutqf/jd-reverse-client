package com.jd.stat.security.jma.feature;

import android.text.TextUtils;
import org.json.JSONObject;

/**
 * JD Stat 特征采集门面（原混淆类 {@code com.jd.stat.security.jma.feature.FeatureManager}）。
 *
 * <p>持有 4 组特征提供者（原类 DeviceDynamicFeatureGroup/DeviceFeatureGroup/FeatureGroupO/FeatureGroupAdapterDelegate 的实现）：
 * <ul>
 *   <li>{@link #FeatureCollector()} → 组 DeviceFeatureGroup（7 个基础字段）；</li>
 *   <li>{@link #FeatureGroupAdapter()} → 组 DeviceDynamicFeatureGroup（环境字段）；</li>
 *   <li>{@link #FeatureProvider()} → 组 FeatureGroupO（额外字段）；</li>
 *   <li>{@link #FeatureGroupAdapterDelegate()} → 组 FeatureGroupAdapterDelegate（自定义字段）；</li>
 * </ul>
 * 另提供按 eventId/extra 上下文采集的重载。
 */
public class FeatureManager {

    /** 组 DeviceDynamicFeatureGroup 提供者（原 field25037）。 */
    private static final FeatureGroupBase a_provider = new DeviceDynamicFeatureGroup();

    /** 组 DeviceFeatureGroup 提供者（原 field25038）。 */
    private static final FeatureGroupBase b_provider = new DeviceFeatureGroup();

    /** 组 FeatureGroupO 提供者（原 field25039）。 */
    private static final FeatureGroupBase c_provider = new FeatureGroupO();

    /** 组 FeatureGroupAdapterDelegate 提供者（原 field25040）。 */
    private static final FeatureGroupBase d_provider = new FeatureGroupAdapterDelegate();

    /** 组 FeatureGroupAdapterDelegate 特征（原方法 FeatureGroupAdapterDelegate()）。 */
    public static JSONObject FeatureGroupAdapterDelegate() {
        return d_provider.a(com.jd.stat.security.JdStatGlobalContext.field24887);
    }

    /** 组 DeviceDynamicFeatureGroup 特征（原方法 FeatureGroupAdapter()）。 */
    public static JSONObject FeatureGroupAdapter() {
        return a_provider.a(com.jd.stat.security.JdStatGlobalContext.field24887);
    }

    /** 组 DeviceFeatureGroup 特征（原方法 FeatureCollector()）。 */
    public static JSONObject FeatureCollector() {
        return b_provider.a(com.jd.stat.security.JdStatGlobalContext.field24887);
    }

    /** 组 FeatureGroupO 特征（原方法 FeatureProvider()）。 */
    public static JSONObject FeatureProvider() {
        return c_provider.a(com.jd.stat.security.JdStatGlobalContext.field24887);
    }

    /** 组 DeviceDynamicFeatureGroup + 上下文（原方法 FeatureGroupAdapterDelegate(String,String)）。 */
    public static JSONObject FeatureGroupAdapterDelegate(String eventId, String extra) {
        if (TextUtils.isEmpty(eventId) && TextUtils.isEmpty(extra)) {
            return FeatureGroupAdapter();
        }
        DeviceDynamicFeatureGroup provider = new DeviceDynamicFeatureGroup();
        provider.a(eventId);
        provider.b(extra);
        return provider.a(com.jd.stat.security.JdStatGlobalContext.field24887);
    }

    /** 组 DeviceFeatureGroup + 上下文（原方法 FeatureGroupAdapter(String,String)）。 */
    public static JSONObject FeatureGroupAdapter(String eventId, String extra) {
        if (TextUtils.isEmpty(eventId) && TextUtils.isEmpty(extra)) {
            return FeatureCollector();
        }
        DeviceFeatureGroup provider = new DeviceFeatureGroup();
        provider.a(eventId);
        provider.b(extra);
        return provider.a(com.jd.stat.security.JdStatGlobalContext.field24887);
    }

    /** 组 FeatureGroupO + 上下文（原方法 FeatureCollector(String,String)）。 */
    public static JSONObject FeatureCollector(String eventId, String extra) {
        if (TextUtils.isEmpty(eventId) && TextUtils.isEmpty(extra)) {
            return FeatureProvider();
        }
        FeatureGroupO provider = new FeatureGroupO();
        provider.a(eventId);
        provider.b(extra);
        return provider.a(com.jd.stat.security.JdStatGlobalContext.field24887);
    }

    /** 用组 DeviceDynamicFeatureGroup 填充（原方法 FeatureGroupAdapterDelegate(JSONObject)）。 */
    public static void FeatureGroupAdapterDelegate(JSONObject json) {
        a_provider.a(json);
    }

    /** 用组 DeviceFeatureGroup 填充（原方法 FeatureGroupAdapter(JSONObject)）。 */
    public static void FeatureGroupAdapter(JSONObject json) {
        b_provider.a(json);
    }
}
