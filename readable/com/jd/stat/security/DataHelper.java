package com.jd.stat.security;

import org.json.JSONObject;

/**
 * 额外数据提供者（原混淆接口 {@code com.jd.stat.security.DataHelper}，8 行）。
 *
 * <p>宿主 App 实现后注入，JD Stat 上报时把 {@link #getExtraInfoObj()} 合并进 payload。
 */
public interface DataHelper {

    /** 额外信息 JSON。 */
    JSONObject getExtraInfoObj();
}
