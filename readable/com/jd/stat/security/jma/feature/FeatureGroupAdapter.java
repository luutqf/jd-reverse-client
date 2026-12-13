package com.jd.stat.security.jma.feature;

import org.json.JSONObject;

/**
 * 特征组抽象适配器（原混淆抽象类 {@code com.jd.stat.security.jma.feature.FeatureGroupAdapter}，33 行）。
 *
 * <p>持有组标识两字段（`groupName` / `eventId` 或业务标识），
 * 实现 {@link FeatureGroupBase#FeatureGroupAdapterDelegate(JSONObject)} 为空实现（由子类覆盖采集逻辑）。
 *
 * <p>子类示例：
 * <ul>
 *   <li>{@code feature.o} → FeatureGroupO（appList/appCount/processList）；</li>
 *   <li>{@code feature.f/DeviceFeatureGroup/FeatureGroupAdapterDelegate} → FeatureManager 持有的其他组。</li>
 * </ul>
 */
public abstract class FeatureGroupAdapter implements FeatureGroupBase {

    /** 组标识 1（原 field25003）。 */
    private String groupName;

    /** 组标识 2（原 field25004）。 */
    private String groupId;

    /** 组标识 1（原方法 FeatureGroupAdapterDelegate()）。 */
    public String FeatureGroupAdapterDelegate() {
        return this.groupName;
    }

    /** 组标识 2（原方法 get22()）。 */
    public String get22() {
        return this.groupId;
    }

    /** 设置组标识 1（原方法 FeatureGroupAdapterDelegate(String)）。 */
    public void FeatureGroupAdapterDelegate(String groupName) {
        this.groupName = groupName;
    }

    /** 设置组标识 2（原方法 get22(String)）。 */
    public void get22(String groupId) {
        this.groupId = groupId;
    }

    /** 默认空实现（原方法 FeatureGroupAdapterDelegate(JSONObject)）。 */
    @Override
    public void FeatureGroupAdapterDelegate(JSONObject json) {
    }
}
