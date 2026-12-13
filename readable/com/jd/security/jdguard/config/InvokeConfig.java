package com.jd.security.jdguard.config;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * invoke 配置（原混淆类 {@code js.f}，96 行，extends {@link DynamicConfigBase}）。
 *
 * <p>"event_config_invoke_" 配置项：
 * <table border="1">
 *   <tr><th>字段</th><th>JSON</th><th>含义</th></tr>
 *   <tr><td>start</td><td>"start"</td><td>生效开始时间</td></tr>
 *   <tr><td>end</td><td>"end"</td><td>生效结束时间</td></tr>
 *   <tr><td>ext</td><td>"ext"</td><td>扩展信息</td></tr>
 *   <tr><td>upload</td><td>local.upload</td><td>是否上报</td></tr>
 *   <tr><td>invoked</td><td>local.invoked</td><td>是否已调用</td></tr>
 *   <tr><td>melting</td><td>local.melting</td><td>是否熔断</td></tr>
 *   <tr><td>randomSeconds</td><td>local.randomSeconds</td><td>随机延迟秒（构造时 1~599 随机）</td></tr>
 * </table>
 *
 * <p>equals 按 id+start+end+ext 判等；toString 输出 JSON（含 local 状态）。
 */
public class InvokeConfig extends DynamicConfigBase {

    /** 扩展（原 field60979）。 */
    public String ext;

    /** 随机秒（原 field60981）。 */
    public long randomSeconds;

    /** 开始时间（原 field60977）。 */
    public long start;

    /** 结束时间（原 field60978）。 */
    public long end;

    /** 是否上报（原 field60980）。 */
    public boolean upload;

    /** 是否已调用（原 field60982）。 */
    public AtomicBoolean invoked = new AtomicBoolean(false);

    /** 是否熔断（原 field60983）。 */
    public AtomicBoolean melting = new AtomicBoolean(false);

    public InvokeConfig() {
        this.randomSeconds = 0L;
        this.randomSeconds = new Random().nextInt(599) + 1;
    }

    /** 合并本地状态（原方法 b）。 */
    @Override
    public void getState(DynamicConfigBase other) {
        if (!(other instanceof InvokeConfig) || other.local == null) {
            return;
        }
        this.invoked.set(other.local.optBoolean("invoked", false));
        this.upload = other.local.optBoolean("upload", false);
        this.randomSeconds = other.local.optLong("randomSeconds", 0L);
        this.melting.set(other.local.optBoolean("melting", false));
        this.local = other.local;
    }

    /** 解析配置（原方法 c/parseConfig(JSONObject)）。 */
    public InvokeConfig parseConfig(JSONObject json) {
        super.a(json);
        this.start = json.optLong("start");
        this.end = json.optLong("end");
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
        InvokeConfig other = (InvokeConfig) obj;
        return this.id == other.id && other.start == this.start
                && other.end == this.end && other.ext.equals(this.ext);
    }

    @NonNull
    @Override
    public String toString() {
        try {
            JSONObject json = new JSONObject();
            json.put("id", this.id);
            json.put("start", this.start);
            json.put("end", this.end);
            json.putOpt("ext", this.ext);
            JSONObject localState = new JSONObject();
            localState.putOpt("upload", Boolean.valueOf(this.upload));
            localState.putOpt("invoked", Boolean.valueOf(this.invoked.get()));
            localState.putOpt("randomSeconds", Long.valueOf(this.randomSeconds));
            localState.putOpt("melting", Boolean.valueOf(this.melting.get()));
            this.local = localState;
            json.putOpt("local", localState);
            return json.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
