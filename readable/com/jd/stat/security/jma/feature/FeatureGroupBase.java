package com.jd.stat.security.jma.feature;

import android.content.Context;
import org.json.JSONObject;

/**
 * 特征组接口（原混淆接口 {@code com.jd.stat.security.jma.feature.FeatureGroupBase}，11 行）。
 *
 * <p>{@link #FeatureGroupAdapterDelegate(Context)}：采集本组特征并返回 JSON；
 * {@link #FeatureGroupAdapterDelegate(JSONObject)}：把本组特征合并进已有 JSON。
 *
 * <p>实现者：{@code com.jd.stat.security.jma.feature.FeatureGroupAdapter}（抽象基类）→ 各组特征
 * （DeviceDynamicFeatureGroup/DeviceFeatureGroup/FeatureGroupO/FeatureGroupAdapterDelegate 等，即 FeatureManager 持有的 4 组）。
 */
public interface FeatureGroupBase {

    /** 采集本组特征（原方法 FeatureGroupAdapterDelegate(Context)）。 */
    JSONObject FeatureGroupAdapterDelegate(Context context);

    /** 合并进已有 JSON（原方法 FeatureGroupAdapterDelegate(JSONObject)）。 */
    void FeatureGroupAdapterDelegate(JSONObject json);
}
