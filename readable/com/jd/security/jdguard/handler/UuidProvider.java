package com.jd.security.jdguard.handler;

import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * JDG 设备 UUID 提供者（原混淆类 {@code ls.d}），即 101 入参 [5] 的来源。
 *
 * <p>行为：
 * <ul>
 *   <li>本地 UUID：`UUID.randomUUID().toString().toUpperCase()`；</li>
 *   <li>若服务端下发 `launchid`（EVA 配置 JSON），优先使用它；</li>
 *   <li>{@link #kind()} 返回 0（本地）或 1（launchid）。</li>
 * </ul>
 *
 * <p>101 签名链：`ts.b.e().h()` → uuidProvider.a() → 本类 {@link #uuid()}。
 *
 * <p>可读化说明：原字段 field62322→localUuid、field62323→launchId、field62324→useLaunchId。
 */
public class UuidProvider implements qs.g, ls.b {

    /** 本地随机 UUID（原字段 field62322）。 */
    public String localUuid;

    /** 服务端下发的 launchid（原字段 field62323）。 */
    public String launchId;

    /** 是否使用 launchid（原字段 field62324）。 */
    public final AtomicBoolean useLaunchId = new AtomicBoolean(false);

    public UuidProvider() {
        if (TextUtils.isEmpty(this.localUuid)) {
            this.localUuid = randomUuid();
        }
    }

    /** 生成大写随机 UUID（原方法 e()）。 */
    private String randomUuid() {
        return UUID.randomUUID().toString().toUpperCase();
    }

    /** 返回当前 UUID：优先 launchid（原方法 a()）。 */
    @Override
    public String uuid() {
        return this.useLaunchId.get() ? this.launchId : this.localUuid;
    }

    /** 0=本地 UUID，1=launchid（原方法 b()）。 */
    @Override
    public int kind() {
        return this.useLaunchId.get() ? 1 : 0;
    }

    /** 处理 EVA 配置 JSON，读取 launchid（原方法 c(JSONObject, boolean)）。 */
    public void onEvaConfig(JSONObject json, boolean force) {
        String value = json.optString("launchid");
        if (TextUtils.isEmpty(value) || TNConstants.NULL_VALUE.equals(value)) {
            return;
        }
        this.launchId = value;
        this.useLaunchId.set(true);
    }

    /** 记录 launchid 更新时间（原方法 d()）。 */
    public void markUpdated() {
        ns.d.i().y("eva_conf_lid_update_l_ts", System.currentTimeMillis());
    }
}
