package com.jd.security.jdguard.config;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * 脚本配置（原混淆类 {@code js.g}，107 行，extends {@link DynamicConfigBase}）。
 *
 * <p>"event_config_script_" 配置项：
 * <table border="1">
 *   <tr><th>字段</th><th>JSON</th><th>含义</th></tr>
 *   <tr><td>version</td><td>"version"</td><td>脚本版本</td></tr>
 *   <tr><td>ruleName</td><td>"ruleName"</td><td>规则名</td></tr>
 *   <tr><td>platform</td><td>"platform"</td><td>平台</td></tr>
 *   <tr><td>encryptedBinOss</td><td>"encryptedBinOss"</td><td>加密脚本 OSS 地址</td></tr>
 *   <tr><td>encryptedBinSha256</td><td>"encryptedBinSha256"</td><td>脚本 SHA-256（作为本地文件名）</td></tr>
 *   <tr><td>localBin</td><td>"localBin"</td><td>是否本地已有脚本</td></tr>
 *   <tr><td>isSave</td><td>local.isSave</td><td>是否持久化（默认 true）</td></tr>
 * </table>
 *
 * <p>equals/hashCode 仅按 id；toString 输出 JSON。
 */
public class ScriptConfig extends DynamicConfigBase {

    /** 版本（原 field60984）。 */
    public int version;

    /** 规则名（原 field60985）。 */
    public String ruleName;

    /** 平台（原 field60986）。 */
    int platform;

    /** OSS 地址（原 field60987）。 */
    public String encryptedBinOss;

    /** SHA-256（原 field60988）。 */
    public String encryptedBinSha256;

    /** 是否本地已有（原 field60989）。 */
    public AtomicBoolean localBin = new AtomicBoolean(false);

    /** 是否持久化（原 field60990）。 */
    public boolean isSave = true;

    /** 合并本地状态（原方法 b）。 */
    @Override
    public void getState(DynamicConfigBase other) {
        if (!(other instanceof ScriptConfig)) {
            return;
        }
        ScriptConfig script = (ScriptConfig) other;
        if (this.encryptedBinSha256 != null && script.encryptedBinSha256 != null
                && this.encryptedBinSha256.equalsIgnoreCase(script.encryptedBinSha256)) {
            this.localBin.set(script.localBin.get());
        }
        if (other.local != null) {
            this.isSave = other.local.optBoolean("isSave", true);
            this.local = other.local;
        }
    }

    /** 解析配置（原方法 c/parseConfig(JSONObject)）。 */
    public ScriptConfig parseConfig(JSONObject json) {
        super.a(json);
        if (json.has("version")) {
            this.version = json.optInt("version");
        }
        if (json.has("ruleName")) {
            this.ruleName = json.optString("ruleName");
        }
        if (json.has("platform")) {
            this.platform = json.optInt("platform");
        }
        if (json.has("encryptedBinOss")) {
            this.encryptedBinOss = json.optString("encryptedBinOss");
        }
        if (json.has("encryptedBinSha256")) {
            this.encryptedBinSha256 = json.optString("encryptedBinSha256");
        }
        if (json.has("localBin")) {
            this.localBin.set(json.optBoolean("localBin"));
        }
        if (this.local != null) {
            this.isSave = this.local.optBoolean("isSave", true);
        }
        return this;
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        return obj != null && this.id == ((ScriptConfig) obj).id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.id));
    }

    @NonNull
    @Override
    public String toString() {
        try {
            JSONObject json = new JSONObject();
            json.putOpt("id", Integer.valueOf(this.id));
            json.putOpt("version", Integer.valueOf(this.version));
            json.putOpt("ruleName", this.ruleName);
            json.putOpt("platform", Integer.valueOf(this.platform));
            json.putOpt("encryptedBinOss", this.encryptedBinOss);
            json.putOpt("encryptedBinSha256", this.encryptedBinSha256);
            json.putOpt("localBin", Boolean.valueOf(this.localBin.get()));
            JSONObject localState = new JSONObject();
            localState.putOpt("isSave", Boolean.valueOf(this.isSave));
            this.local = localState;
            json.putOpt("local", localState);
            return json.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
