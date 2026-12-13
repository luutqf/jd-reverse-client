package com.jd.security.jdguard.handler;

import android.text.TextUtils;
import com.jingdong.common.promotelogin.PromoteChannelInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 脚本策略处理器（原混淆类 {@code ls.g}）。
 *
 * <p>处理升级响应中的 `policies`/`events`：
 * <ul>
 *   <li>过滤 platform 为 2 或 -1 的 ONCE 事件（已执行则移除关联规则）；</li>
 *   <li>脚本落地：按 SHA-256 前 16 位命名，校验 SHA-256 后重命名（ns.b 下载）；</li>
 *   <li>读取/更新脚本版本（event_config_script_）。</li>
 * </ul>
 */
public class ScriptPolicyHandler implements ConfigHandler {

    /** JEN 数据存储（原字段 field62329）。 */
    private final ns.d store = ns.d.i();

    /** 过滤 ONCE 事件的已执行规则（原方法 b）。 */
    private JSONObject filterPolicies(JSONObject json) {
        JSONObject policies = json.optJSONObject("policies").optJSONObject("list");
        JSONObject events = json.optJSONObject("events").optJSONObject("list");
        new ArrayList();
        if (events != null && policies != null) {
            Iterator<String> keys = events.keys();
            while (keys.hasNext()) {
                JSONObject event = events.optJSONObject(keys.next());
                if (event != null) {
                    int platform = event.optInt("platform", -1);
                    if (platform == 2 || platform == -1) {
                        if (event.optInt(PromoteChannelInfo.TRIGGER_TYPE, -1) == js.JdgModelBase.TriggerType.ONCE.getVal()) {
                            int id = event.optInt("id", -1);
                            int version = event.optInt("version", -1);
                            for (js.EventConfig existing : this.store.g(id)) {
                                if (existing != null && existing.version == version && existing.invoked.get()) {
                                    JSONArray rules = event.optJSONArray("associatedRuleList");
                                    if (rules != null) {
                                        for (int i = 0; i < rules.length(); i++) {
                                            try {
                                                policies.remove("" + rules.getInt(i));
                                            } catch (JSONException unused) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return json.optJSONObject("policies");
    }

    /** 同步全部脚本（原方法 c）。 */
    private void syncAll(boolean force) {
        List<js.JdgModelBase> scripts = this.store.n("event_config_script_");
        if (scripts == null || scripts.isEmpty()) {
            return;
        }
        Iterator<js.JdgModelBase> it = scripts.iterator();
        while (it.hasNext()) {
            downloadScript((js.ScriptConfig) it.next(), force);
        }
    }

    /** 下载/校验单个脚本（原方法 d）。 */
    public void downloadScript(js.ScriptConfig script, boolean force) {
        File dir;
        String sha;
        if (script == null || !script.save || TextUtils.isEmpty(script.encryptedBinSha256)
                || script.encryptedBinSha256.length() < 16 || (dir = this.store.q()) == null) {
            return;
        }
        File file = new File(dir + "/" + script.encryptedBinSha256.substring(0, 16));
        if (!force && file.exists() && file.canRead()
                && (sha = bt.CodecUtils.sha256FileHex(file.getAbsolutePath())) != null
                && sha.compareToIgnoreCase(script.encryptedBinSha256) == 0) {
            if (script.localBin.get()) {
                return;
            }
            script.localBin.set(true);
            this.store.D(script);
            return;
        }
        if ((!script.localBin.get() || force) && script.save) {
            this.store.D(script);
            File tmp = new File(dir + "/" + script.id + "_tmp");
            ns.b.c().b(script.encryptedBinOss, tmp, os.JdGuardManager.getScheduledExecutorService(),
                    new DownloadCallback(tmp, script, dir));
        }
    }

    /** 下载回调（原内部类 ls.g$a）。 */
    class DownloadCallback implements ns.b.a {
        final File tmpFile;
        final js.ScriptConfig script;
        final File dir;

        DownloadCallback(File tmpFile, js.ScriptConfig script, File dir) {
            this.tmpFile = tmpFile;
            this.script = script;
            this.dir = dir;
        }

        @Override
        public void onSuccess(JSONObject json) {
            String sha = bt.CodecUtils.sha256FileHex(this.tmpFile.getAbsolutePath());
            if (sha == null || sha.compareToIgnoreCase(this.script.encryptedBinSha256) != 0) {
                return;
            }
            this.script.localBin.set(this.tmpFile.renameTo(new File(this.dir + "/" + sha.substring(0, 16))));
            ScriptPolicyHandler.this.store.D(this.script);
        }

        @Override
        public void onFailed(String message) {
        }

        @Override
        public void getAByInt(int code, JSONObject json) {
        }
    }

    /** 脚本版本（原方法 e）。 */
    public int getScriptVersion() {
        return this.store.f("event_config_script_", 0);
    }

    /** 处理升级响应（原方法 f）。 */
    public void getResponse(JSONObject json, boolean force) {
        if (!json.has("policies") || json.optJSONObject("policies") == null) {
            return;
        }
        this.store.w("event_config_script_", filterPolicies(json), true, new ms.d[0]);
        syncAll(force);
        this.store.b();
    }

    /** 空实现（原方法 g）。 */
    public void perform() {
    }
}
