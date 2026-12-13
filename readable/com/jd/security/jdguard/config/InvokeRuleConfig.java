package com.jd.security.jdguard.config;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * JDG 调用规则配置（原混淆类 {@code js.f}，继承 {@link JdgModelBase}）。
 *
 * <p>描述「在某个时间窗内、匹配到指定请求时」触发脚本的规则：
 * <ul>
 *   <li>`start` / `end`：时间窗（毫秒）；</li>
 *   <li>`ext`：规则扩展（脚本/参数）；</li>
 *   <li>`randomSeconds`：随机延迟秒数（1–599）；</li>
 *   <li>`upload`：是否上报；`invoked`：是否已触发；`melting`：是否处于熔断。</li>
 * </ul>

 * <p><b>版本说明</b>：本文件为第 76 号早期语义化版本（原类 js.f），
 * 最新/完整版见 {@code readable/js/InvokeConfig.java}（#268）。
 */
public class InvokeRuleConfig extends JdgModelBase {

    /** 规则扩展（原 field60979）。 */
    public String ext;

    /** 随机秒数（原 field60981）。 */
    public long randomSeconds;

    /** 时间窗开始（原 field60977）。 */
    public long startTime = 0;

    /** 时间窗结束（原 field60978）。 */
    public long endTime = 0;

    /** 是否上报（原 field60980）。 */
    public boolean upload = false;

    /** 是否已触发（原 field60982）。 */
    public AtomicBoolean invoked = new AtomicBoolean(false);

    /** 是否熔断（原 field60983）。 */
    public AtomicBoolean melting = new AtomicBoolean(false);

    public InvokeRuleConfig() {
        this.randomSeconds = new Random().nextInt(599) + 1;
    }

    /** 合并本地状态（原方法 b(js.a)）。 */
    @Override
    public void mergeLocal(JdgModelBase other) {
        if (!(other instanceof InvokeRuleConfig) || other.local == null) {
            return;
        }
        this.invoked.set(other.local.optBoolean("invoked", false));
        this.upload = other.local.optBoolean("upload", false);
        this.randomSeconds = other.local.optLong("randomSeconds", 0L);
        this.melting.set(other.local.optBoolean("melting", false));
        this.local = other.local;
    }

    /** 解析规则 JSON（原方法 a(JSONObject)）。 */
    @Override
    public InvokeRuleConfig fromJson(JSONObject json) {
        super.fromJson(json);
        this.startTime = json.optLong("start");
        this.endTime = json.optLong("end");
        this.ext = json.optString("ext");
        if (this.local != null) {
            this.invoked.set(this.local.optBoolean("invoked", false));
            this.upload = this.local.optBoolean("upload", false);
            this.melting.set(this.local.optBoolean("melting", false));
            this.randomSeconds = this.local.optLong("randomSeconds", 0L);
        }
        return this;
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        InvokeRuleConfig other = (InvokeRuleConfig) obj;
        return this.id == other.id && other.startTime == this.startTime
                && other.endTime == this.endTime
                && (other.ext != null && other.ext.equals(this.ext));
    }

    @NonNull
    @Override
    public String toString() {
        try {
            JSONObject json = new JSONObject();
            json.put("id", this.id);
            json.put("start", this.startTime);
            json.put("end", this.endTime);
            json.putOpt("ext", this.ext);
            JSONObject localJson = new JSONObject();
            localJson.putOpt("upload", Boolean.valueOf(this.upload));
            localJson.putOpt("invoked", Boolean.valueOf(this.invoked.get()));
            localJson.putOpt("randomSeconds", Long.valueOf(this.randomSeconds));
            localJson.putOpt("melting", Boolean.valueOf(this.melting.get()));
            this.local = localJson;
            json.putOpt("local", localJson);
            return json.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
