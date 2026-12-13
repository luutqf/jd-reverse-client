package com.jd.security.jdguard.uuid;

import android.text.TextUtils;

/**
 * JID 系统属性提供者（原混淆类 {@code rs.c}，26 行，implements rs.a&lt;String&gt;）。
 *
 * <p>通过 System Property **"jid"** 读写设备标识：
 * <ul>
 *   <li>{@link #get()}：`System.getProperty("jid")`，非空且格式合法（bt.a.m）才返回；</li>
 *   <li>{@link #set(String)}：`System.setProperty("jid", value)`。</li>
 * </ul>
 *
 * <p>被 DeviceUuidProvider（ps.f）作为 UUID 来源之一（优先级最高）。
 */
public class JidPropertyProvider implements ValueProvider<String> {

    @Override
    public String get() {
        String value = System.getProperty("jid", "");
        if (TextUtils.isEmpty(value) || !bt.a.m(value)) {
            return null;
        }
        return value;
    }

    @Override
    public boolean set(String value) {
        if (TextUtils.isEmpty(value)) {
            return false;
        }
        System.setProperty("jid", value);
        return true;
    }
}
