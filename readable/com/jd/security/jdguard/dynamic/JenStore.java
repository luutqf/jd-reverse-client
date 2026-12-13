package com.jd.security.jdguard.dynamic;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JEN 事件/脚本/规则数据存储（原混淆类 {@code ns.d}）。
 *
 * <p>底层：SharedPreferences **"jdg_event_control_store_configs"**；
 * 脚本文件目录：`&lt;filesDir&gt;/.jdg/scripts/`。
 *
 * <p>存储键格式（prefix ∈ event_config_event_ / script_ / invoke_）：
 * <pre>
 * &lt;prefix&gt;version_                 当前版本
 * &lt;prefix&gt;version__p_backup        备份版本
 * &lt;prefix&gt;id_&lt;version&gt;_&lt;id&gt;       某版本下某 ID 的模型 JSON（多条用 ; 分隔）
 * &lt;prefix&gt;ids_ref_event_&lt;version&gt;  该版本包含的 ID 列表（; 分隔）
 * </pre>
 *
 * <p>可读化说明：原字段 field63637…field63641、方法 a~z/A~E/i 已语义化。

 * <p><b>版本说明</b>：本文件为第 88 号早期语义化版本（原类 ns.d），
 * 最新/完整版见 {@code readable/ns/DynamicEventStore.java}（#402）。
 */
public class JenStore {

    /** App Context（原 field63637）。 */
    private Context context;

    /** 脚本目录（原 field63638）。 */
    private String scriptDir;

    /** SharedPreferences（原 field63639）。 */
    private SharedPreferences prefs;

    /** Editor（原 field63640）。 */
    private SharedPreferences.Editor editor;

    /** 配置变更监听器（原 field63641，ms.b）。 */
    private final List<ms.b> listeners = new ArrayList<>();

    /** 单例持有者（原内部类 ns.d$a）。 */
    private static final class Holder {
        static final JenStore INSTANCE = new JenStore();
    }

    public JenStore() {
        Context ctx = gs.JdGuardSdk.signer() == null ? null : gs.JdGuardSdk.signer().h();
        this.context = ctx;
        if (ctx != null) {
            SharedPreferences sp = ctx.getSharedPreferences("jdg_event_control_store_configs", 0);
            this.prefs = sp;
            this.editor = sp.edit();
            File dir = new File(ctx.getFilesDir().getAbsolutePath() + "/.jdg/scripts");
            if (!dir.exists()) {
                dir.mkdirs();
            }
            this.scriptDir = dir.getAbsolutePath() + "/";
        }
    }

    /** 单例（原方法 i）。 */
    public static JenStore getInstance() {
        return Holder.INSTANCE;
    }

    /** 保存（带 save=true）（原方法 C）。 */
    private void save(String prefix, js.JdgModelBase model) {
        update2(prefix, model, true);
    }

    /** 收集所有版本引用的脚本 SHA-256 前缀（原方法 c）。 */
    private List<String> collectScriptHashes() {
        ArrayList<String> hashes = new ArrayList<>();
        int current = getCurrentVersion("event_config_script_", 0);
        int backup = getBackupVersionNumber("event_config_script_", 0);
        collectVersionHashes(current, hashes);
        if (backup != current) {
            collectVersionHashes(backup, hashes);
        }
        return hashes;
    }

    /** 某版本引用的脚本 SHA-256 前缀（原方法 d）。 */
    private void collectVersionHashes(int version, List<String> out) {
        if (version == 0) {
            return;
        }
        Iterator<Integer> it = readVersionIDList("event_config_script_", version).iterator();
        while (it.hasNext()) {
            for (js.JdgModelBase model : readIDSpecifiedVersion(version, "event_config_script_", it.next().intValue())) {
                if (model instanceof js.ScriptConfig) {
                    String sha = ((js.ScriptConfig) model).encryptedBinSha256;
                    if (!TextUtils.isEmpty(sha) && sha.length() >= 16) {
                        String prefix = sha.substring(0, 16);
                        if (!out.contains(prefix)) {
                            out.add(prefix);
                        }
                    }
                }
            }
        }
    }

    /** 保存版本引用的 ID 列表（原方法 e）。 */
    private void saveVersionIDList(String prefix, int version, List<Integer> ids) {
        if (this.editor == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Integer> it = ids.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            sb.append(it.next().intValue());
            if (i < ids.size()) {
                sb.append(";");
            }
        }
        this.editor.putString(prefix + "ids_ref_event_" + version, sb.toString());
        this.editor.commit();
    }

    /** 读取版本引用的 ID 列表（原方法 h）。 */
    private List<Integer> readVersionIDList(String prefix, int version) {
        ArrayList<Integer> ids = new ArrayList<>();
        if (this.prefs == null) {
            return ids;
        }
        String value = this.prefs.getString(prefix + "ids_ref_event_" + version, "");
        if (TextUtils.isEmpty(value)) {
            return ids;
        }
        for (String part : value.split(";")) {
            ids.add(Integer.valueOf(Integer.parseInt(part)));
        }
        return ids;
    }

    /** 读取某 ID 在当前版本的模型（原方法 k）。 */
    private List<js.JdgModelBase> readIDCurrentVersion(String prefix, int id) {
        return readIDSpecifiedVersion(getCurrentVersion(prefix, 0), prefix, id);
    }

    /** 读取某 ID 在指定版本的模型（原方法 l）。 */
    private List<js.JdgModelBase> readIDSpecifiedVersion(int version, String prefix, int id) {
        ArrayList<js.JdgModelBase> models = new ArrayList<>();
        if (this.prefs != null) {
            try {
                String value = this.prefs.getString(prefix + "id_" + version + "_" + id, "");
                if (!TextUtils.isEmpty(value)) {
                    for (String part : value.split(";")) {
                        JSONObject json = new JSONObject(part);
                        js.JdgModelBase model = js.JdgModelFactory.getAByString(prefix);
                        if (model != null) {
                            model.fromJson(json);
                            models.add(model);
                        }
                    }
                }
            } catch (JSONException error) {
                throw new RuntimeException(error);
            }
        }
        return models;
    }

    /** 读取某 ID 在备份版本的模型（原方法 m）。 */
    private List<js.JdgModelBase> readIDBackupVersion(String prefix, int id) {
        return readIDSpecifiedVersion(getBackupVersionNumber(prefix, 0), prefix, id);
    }

    /** 备份版本号（原方法 o）。 */
    private int getBackupVersionNumber(String prefix, int defaultValue) {
        if (this.prefs == null) {
            return defaultValue;
        }
        return this.prefs.getInt(prefix + "version_" + "_p_backup", defaultValue);
    }

    /** 通知监听器（原方法 r）。 */
    private void notifyListener(String prefix) {
        if (this.listeners.isEmpty()) {
            return;
        }
        Iterator<ms.b> it = this.listeners.iterator();
        while (it.hasNext()) {
            ms.b listener = it.next();
            switch (prefix) {
                case "event_config_event_":
                    listener.h();
                    break;
                case "event_config_script_":
                    listener.i();
                    break;
                case "event_config_invoke_":
                    listener.b();
                    break;
            }
        }
    }

    /** 删除某版本的全部记录（原方法 t）。 */
    private void removeVersionAll(String prefix, int version) {
        if (version == 0 || this.editor == null) {
            return;
        }
        for (Integer id : readVersionIDList(prefix, version)) {
            this.editor.remove(prefix + "id_" + version + "_" + id);
        }
        this.editor.remove(prefix + "ids_ref_event_" + version);
    }

    /** 更新（不 save）（原方法 u）。 */
    private void update(String prefix, js.JdgModelBase model) {
        update2(prefix, model, false);
    }

    /** 更新/插入模型（原方法 v）。 */
    private void update2(String prefix, js.JdgModelBase model, boolean save) {
        try {
            if (this.editor == null || model == null) {
                return;
            }
            int id = model.id;
            List<js.JdgModelBase> models = readIDCurrentVersion(prefix, id);
            if (models.isEmpty()) {
                if (save) {
                    return;
                }
            } else if (models.contains(model)) {
                Iterator<js.JdgModelBase> it = models.iterator();
                while (it.hasNext()) {
                    js.JdgModelBase existing = it.next();
                    if (Objects.equals(existing, model)) {
                        if (save) {
                            existing.mergeLocal(model);
                        }
                        it.remove();
                    }
                }
            } else if (save) {
                return;
            }
            models.add(model);
            StringBuilder sb = new StringBuilder();
            Iterator<js.JdgModelBase> it2 = models.iterator();
            int i = 0;
            while (it2.hasNext()) {
                i++;
                sb.append(it2.next().toString());
                if (i < models.size()) {
                    sb.append(";");
                }
            }
            String value = sb.toString();
            if (TextUtils.isEmpty(value)) {
                throw new RuntimeException("set event failed: emtpy event");
            }
            this.editor.putString(prefix + "id_" + getCurrentVersion(prefix, 0) + "_" + id, value);
            this.editor.commit();
        } catch (Throwable unused) {
        }
    }

    /** 备份当前版本（原方法 x）。 */
    private void getBackupCurrentVersion(String prefix, int version) {
        if (this.editor == null) {
            return;
        }
        this.editor.putInt(prefix + "version_" + "_p_backup", version);
        this.editor.commit();
    }

    /** 保存事件（原方法 A）。 */
    public void saveEvent(js.EventConfig event) {
        if (event != null) {
            save("event_config_event_", event);
        }
    }

    /** 保存调用规则（原方法 B）。 */
    public void save2(js.InvokeRuleConfig invoke) {
        if (invoke != null) {
            save("event_config_invoke_", invoke);
        }
    }

    /** 保存脚本（原方法 D）。 */
    public void saveScript(js.ScriptConfig script) {
        if (script != null) {
            save("event_config_script_", script);
        }
    }

    /** 回滚到指定版本（原方法 E）。 */
    public void getSpecifiedVersion(String prefix, int version) {
        int current = getCurrentVersion(prefix, 0);
        if (current == version || version == 0) {
            return;
        }
        List<Integer> ids = readVersionIDList(prefix, current);
        List<js.JdgModelBase> models = getCurrentVersionAll(prefix);
        switchVersion(prefix, version);
        saveVersionIDList(prefix, version, ids);
        Iterator<js.JdgModelBase> it = models.iterator();
        while (it.hasNext()) {
            update(prefix, it.next());
        }
    }

    /** 注册监听器（原方法 a）。 */
    public void registerListener(ms.b listener) {
        if (this.listeners.contains(listener)) {
            return;
        }
        this.listeners.add(listener);
    }

    /** 清理无引用的脚本文件（原方法 b）。 */
    public void cleanScriptFile() {
        try {
            File dir = getScriptDirectory();
            if (dir != null && dir.isDirectory()) {
                List<String> referenced = collectScriptHashes();
                if (referenced.isEmpty()) {
                    return;
                }
                File[] files = dir.listFiles();
                if (files == null) {
                    return;
                }
                for (File file : files) {
                    if (file != null && file.isFile()) {
                        String name = file.getName();
                        if (!name.endsWith("_tmp") && !referenced.contains(name)) {
                            file.delete();
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /** 当前版本号（原方法 f）。 */
    public int getCurrentVersion(String prefix, int defaultValue) {
        if (this.prefs == null) {
            return defaultValue;
        }
        return this.prefs.getInt(prefix + "version_", defaultValue);
    }

    /** 某版本的事件列表（原方法 g）。 */
    public List<js.EventConfig> getVersionEvents(int version) {
        ArrayList<js.EventConfig> events = new ArrayList<>();
        List<js.JdgModelBase> models = readIDCurrentVersion("event_config_event_", version);
        if (!models.isEmpty()) {
            Iterator<js.JdgModelBase> it = models.iterator();
            while (it.hasNext()) {
                events.add((js.EventConfig) it.next());
            }
        }
        return events;
    }

    /** 读取 long 配置（原方法 j）。 */
    public long readLONGConfig(String key, long defaultValue) {
        SharedPreferences sp = this.prefs;
        if (sp != null) {
            return sp.getLong(key, defaultValue);
        }
        return 0L;
    }

    /** 当前版本全部模型（原方法 n）。 */
    public List<js.JdgModelBase> getCurrentVersionAll(String prefix) {
        ArrayList<js.JdgModelBase> models = new ArrayList<>();
        int version = getCurrentVersion(prefix, 0);
        if (version != 0) {
            Iterator<Integer> it = readVersionIDList(prefix, version).iterator();
            while (it.hasNext()) {
                List<js.JdgModelBase> list = readIDCurrentVersion(prefix, it.next().intValue());
                if (!list.isEmpty()) {
                    for (js.JdgModelBase model : list) {
                        if (!models.contains(model)) {
                            models.add(model);
                        }
                    }
                }
            }
        }
        return models;
    }

    /** 脚本文件（原方法 p）。 */
    public File getScriptFile(@NonNull js.ScriptConfig script) {
        File dir;
        if (!TextUtils.isEmpty(script.encryptedBinSha256) && script.encryptedBinSha256.length() >= 16
                && (dir = getScriptDirectory()) != null) {
            File file = new File(dir + "/" + script.encryptedBinSha256.substring(0, 16));
            if (file.exists() && file.canRead()) {
                return file;
            }
        }
        return null;
    }

    /** 脚本目录（原方法 q）。 */
    public File getScriptDirectory() {
        if (TextUtils.isEmpty(this.scriptDir)) {
            return null;
        }
        return new File(this.scriptDir);
    }

    /** 删除某版本下某 ID（原方法 s）。 */
    public void removeVersionID(String prefix, int id) {
        int current = getCurrentVersion(prefix, 0);
        if (current == 0) {
            return;
        }
        SharedPreferences.Editor ed = this.editor;
        if (ed == null) {
            return;
        }
        ed.remove(prefix + "id_" + current + "_" + id);
    }

    /**
     * 从升级响应导入配置（原方法 w）：
     * ver/list → 平台过滤（2 或 -1）→ 模型化 → 写入 → 通知监听器。
     */
    public void getConfig(String prefix, JSONObject json, boolean force, ms.d... decorators) {
        if (this.prefs == null || json == null) {
            return;
        }
        int version = json.optInt("ver");
        if (decorators != null && decorators.length > 0) {
            for (ms.d decorator : decorators) {
                if (decorator instanceof ms.e) {
                    version = ((ms.e) decorator).a(version);
                }
            }
        }
        int backup = getBackupVersionNumber(prefix, 0);
        boolean changed = switchVersion(prefix, version);
        if (changed || force) {
            JSONObject list = json.optJSONObject("list");
            ArrayList<Integer> ids = new ArrayList<>();
            ArrayList<js.JdgModelBase> models = new ArrayList<>();
            if (list != null) {
                Iterator<String> keys = list.keys();
                while (keys.hasNext()) {
                    JSONObject node = list.optJSONObject(keys.next());
                    if (node != null) {
                        int platform = node.optInt("platform", -1);
                        if (platform == 2 || platform == -1) {
                            ids.add(Integer.valueOf(node.optInt("id")));
                            js.JdgModelBase model = js.JdgModelFactory.getAByString(prefix);
                            if (model != null) {
                                model.fromJson(node);
                                if (decorators != null && decorators.length > 0) {
                                    for (ms.d decorator : decorators) {
                                        js.JdgModelBase decorated = decorator.b(model);
                                        if (decorated != null) {
                                            model = decorated;
                                        }
                                    }
                                }
                                models.add(model);
                            }
                        }
                    }
                }
                saveVersionIDList(prefix, version, ids);
                for (js.JdgModelBase model : models) {
                    List<js.JdgModelBase> backupModels = readIDBackupVersion(prefix, model.id);
                    if (!backupModels.isEmpty() && backupModels.contains(model)) {
                        model.mergeLocal(backupModels.get(backupModels.indexOf(model)));
                    }
                    update(prefix, model);
                }
            }
            if (changed) {
                int current = getCurrentVersion(prefix, 0);
                int backupVersion = getBackupVersionNumber(prefix, 0);
                if (backup != current && backup != backupVersion) {
                    removeVersionAll(prefix, backup);
                }
            }
            notifyListener(prefix);
        }
    }

    /** 写入 long 配置（原方法 y）。 */
    public void writeLONGConfig(String key, long value) {
        SharedPreferences.Editor ed = this.editor;
        if (ed != null) {
            ed.putLong(key, value);
            this.editor.commit();
        }
    }

    /** 切换版本（原方法 z）：返回是否发生变化。 */
    public boolean switchVersion(String prefix, int version) {
        if (this.editor == null) {
            return false;
        }
        int current = getCurrentVersion(prefix, 0);
        if (current == version) {
            return false;
        }
        if (current != 0) {
            getBackupCurrentVersion(prefix, current);
        }
        this.editor.putInt(prefix + "version_", version);
        this.editor.commit();
        return true;
    }
}
