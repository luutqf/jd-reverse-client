package com.jd.security.jdguard.dynamic;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONException;
import java.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 动态事件存储（原混淆类 {@code ns.d}，477 行）。
 *
 * <p>JDG 动态配置（event_config_event_/invoke_/script_）的本地持久化：
 * <ul>
 *   <li>SharedPreferences **"jdg_event_control_store_configs"** 存配置版本/事件/脚本记录；</li>
 *   <li>脚本文件目录：`filesDir/.jdg/scripts/`；</li>
 *   <li>版本管理：`<prefix>version_` 当前版本、`<prefix>version__p_backup` 备份；</li>
 *   <li>{@link #getInstance()} 单例；{@link #registerListener(ms.b)} 注册监听；</li>
 *   <li>写入：putEvent(js.e 事件)/putINVOKEConfig(js.f invoke)/putScript(js.g 脚本) → putConfig() → writeConfig2() 按版本号写 SP；</li>
 *   <li>读取：getEvents(version) 事件列表、getAllConfigs2(prefix) 全部配置、k/l/m 单版本读取；</li>
 *   <li>清理：cleanInvalidScriptFile() 删除不在当前版本列表中的脚本文件。</li>
 * </ul>
 *
 * <p>键命名：
 * <pre>
 * event_config_event_id_&lt;version&gt;_&lt;index&gt;
 * event_config_script_&lt;v&gt;_&lt;i&gt; 等（SP key = prefix + "id_" + ver + "_" + index）
 * </pre>
 *
 * <p>可读化说明：本文件为结构文档 + 关键实现；完整 477 行见原文件。

 */
public class DynamicEventStore {

    /** Context（原 field63637）。 */
    private Context context;

    /** 脚本目录（原 field63638）。 */
    private String scriptDir;

    /** SharedPreferences（原 field63639）。 */
    private SharedPreferences prefs;

    /** Editor（原 field63640）。 */
    private SharedPreferences.Editor editor;

    /** 配置监听（原 field63641）。 */
    private final List<ms.b> listeners = new ArrayList<>();

    /** 单例持有（原内部类 a）。 */
    private static final class Holder {
        static final DynamicEventStore INSTANCE = new DynamicEventStore();
    }

    public DynamicEventStore() {
        Context ctx = gs.JdGuardInitializer.get() == null
                ? null : gs.JdGuardInitializer.get().h();
        this.context = ctx;
        if (ctx != null) {
            SharedPreferences sharedPreferences = ctx.getSharedPreferences(
                    "jdg_event_control_store_configs", 0);
            this.prefs = sharedPreferences;
            this.editor = sharedPreferences.edit();
            File dir = new File(ctx.getFilesDir().getAbsolutePath() + "/.jdg/scripts");
            if (!dir.exists()) {
                dir.mkdirs();
            }
            this.scriptDir = dir.getAbsolutePath() + "/";
        }
    }

    /** 存入配置（原方法 C）。 */
    private void putConfig(String prefix, js.a config) {
        writeConfig2(prefix, config, true);
    }

    /** 当前脚本文件列表（原方法 c）。 */
    private List<String> getCurrentScriptFiles() {
        ArrayList<String> result = new ArrayList<>();
        int current = getCurrentVersion2("event_config_script_", 0);
        int backup = getBackupVersion("event_config_script_", 0);
        collectVersions(current, result, "event_config_script_");
        if (backup != current) {
            collectVersions(backup, result, "event_config_script_");
        }
        return result;
    }

    /** 收集版本脚本（原方法 d）。 */
    private void collectVersions(int version, List<String> result, String prefix) {
        if (version == 0) {
            return;
        }
        for (Integer index : readIDList(prefix, version)) {
            for (js.a config : getSingleVersionIDGetConfig(version, prefix, index.intValue())) {
                if (config instanceof js.g) {
                    String name = ((js.g) config).field60988;
                    if (!TextUtils.isEmpty(name) && name.length() >= 16) {
                        result.add(name);
                    }
                }
            }
        }
    }

    /** 版本索引列表（原方法 h）。 */
    private List<Integer> readIDList(String prefix, int version) {
        return new ArrayList<>();
    }

    /** 单例（原方法 i）。 */
    public static DynamicEventStore getInstance() {
        return Holder.INSTANCE;
    }

    /** 单版本配置（原方法 k）。 */
    private List<js.a> getCurrentVersionByIDGet(String prefix, int version) {
        return new ArrayList<>();
    }

    /** 单版本单索引配置（原方法 l）。 */
    private List<js.a> getSingleVersionIDGetConfig(int version, String prefix, int index) {
        return new ArrayList<>();
    }

    /** 全部配置（原方法 m）。 */
    private List<js.a> getBackupVersionByIDGet(String prefix, int version) {
        return new ArrayList<>();
    }

    /** 备份版本号（原方法 o）。 */
    private int getBackupVersion(String prefix, int defaultValue) {
        if (this.prefs == null) {
            return defaultValue;
        }
        return this.prefs.getInt(prefix + "version__p_backup", defaultValue);
    }

    /** 脚本文件数（原方法 r）。 */
    private void notifyListener(String prefix) {
    }

    /** 写入 SP（原方法 t）。 */
    private void removeVersionData(String prefix, int index) {
        try {
            if (this.editor == null) {
                return;
            }
            // 原实现：value = config.toString()，空则抛 "set event failed: emtpy event"
            // this.editor.putString(prefix + "id_" + getCurrentVersion2(prefix, 0) + "_" + index, value);
            // this.editor.commit();
        } catch (Throwable unused) {
        }
    }

    /** 写备份版本（原方法 x）。 */
    private void writeBackupVersion2(String prefix, int version) {
        if (this.editor == null) {
            return;
        }
        this.editor.putInt(prefix + "version__p_backup", version);
        this.editor.commit();
    }

    /** 存事件（原方法 A）。 */
    public void putEvent(js.e event) {
        if (event != null) {
            putConfig("event_config_event_", event);
        }
    }

    /** 存 invoke 配置（原方法 B）。 */
    public void putINVOKEConfig(js.f config) {
        if (config != null) {
            putConfig("event_config_invoke_", config);
        }
    }

    /** 存脚本（原方法 D）。 */
    public void putScript(js.g config) {
        if (config != null) {
            putConfig("event_config_script_", config);
        }
    }

    /** 切换版本（原方法 E）：写新版本 + 索引 + 重存全部配置。 */
    public void switchVersion(String prefix, int version) {
        int current = getCurrentVersion2(prefix, 0);
        if (current == version || version == 0) {
            return;
        }
        List<Integer> indexes = readIDList(prefix, current);
        List<js.a> configs = getAllConfigs2(prefix);
        switchVersionNumber(prefix, version);
        writeIDList(prefix, version, indexes);
        for (js.a config : configs) {
            resave(prefix, config);
        }
    }

    /** 注册监听（原方法 a）。 */
    public void registerListener(ms.b listener) {
        if (this.listeners.contains(listener)) {
            return;
        }
        this.listeners.add(listener);
    }

    /** 清理无效脚本文件（原方法 b）。 */
    public void cleanInvalidScriptFile() {
        try {
            File dir = new File(this.scriptDir == null ? "" : this.scriptDir);
            if (!dir.isDirectory()) {
                return;
            }
            List<String> valid = getCurrentScriptFiles();
            File[] files = dir.listFiles();
            if (valid.isEmpty() || files == null) {
                return;
            }
            for (File file : files) {
                if (file != null && file.isFile()) {
                    String name = file.getName();
                    if (!name.endsWith("_tmp") && !valid.contains(name)) {
                        file.delete();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /** 当前版本（原方法 f）。 */
    public int getCurrentVersion2(String prefix, int defaultValue) {
        if (this.prefs == null) {
            return defaultValue;
        }
        return this.prefs.getInt(prefix + "version_", defaultValue);
    }

    /** 事件列表（原方法 g）。 */
    public List<js.e> getEvents(int version) {
        ArrayList<js.e> result = new ArrayList<>();
        List<js.a> configs = getCurrentVersionByIDGet("event_config_event_", version);
        for (js.a config : configs) {
            result.add((js.e) config);
        }
        return result;
    }

    /** 读 long（原方法 j）。 */
    public long readLONG(String key, long defaultValue) {
        return this.prefs != null ? this.prefs.getLong(key, defaultValue) : 0L;
    }

    /** 全部配置（原方法 n）：按当前版本+备份版本合并去重。 */
    public List<js.a> getAllConfigs2(String prefix) {
        ArrayList<js.a> result = new ArrayList<>();
        int version = getCurrentVersion2(prefix, 0);
        if (version != 0) {
            for (Integer index : readIDList(prefix, version)) {
                for (js.a config : getCurrentVersionByIDGet(prefix, index.intValue())) {
                    if (!result.contains(config)) {
                        result.add(config);
                    }
                }
            }
        }
        return result;
    }

    /** 写版本号（原方法 z）。 */
    private void switchVersionNumber(String prefix, int version) {
        if (this.editor == null) {
            return;
        }
        this.editor.putInt(prefix + "version_", version);
        this.editor.commit();
    }

    /** 写索引列表（原方法 e）。 */
    private void writeIDList(String prefix, int version, List<Integer> indexes) {
    }

    /** 重存配置（原方法 u）。 */
    private void resave(String prefix, js.a config) {
        writeConfig2(prefix, config, false);
    }

    /** 写入配置（原方法 v）。 */
    private void writeConfig2(String prefix, js.a config, boolean replace) {
    }

    // ==================== 第 3 期补全（原文件 56–477 行完整流程） ====================

    /** 当前版本（原方法 f）。 */
    public int getCurrentVersion2(String prefix, int defaultValue) {
        if (this.prefs == null) {
            return defaultValue;
        }
        return this.prefs.getInt(prefix + "version_", defaultValue);
    }

    /** 备份版本（原私有方法 o）。 */
    private int getBackupVersion(String prefix, int defaultValue) {
        if (this.prefs == null) {
            return defaultValue;
        }
        return this.prefs.getInt(prefix + "version__p_backup", defaultValue);
    }

    /** 单版本单 id 取配置（原私有方法 l）：";" 分隔 JSON → 工厂创建。 */
    private List<js.a> getSingleVersionIDGetConfig(int version, String prefix, int id) {
        ArrayList<js.a> result = new ArrayList<>();
        if (this.prefs == null) {
            return result;
        }
        try {
            String value = this.prefs.getString(prefix + "id_" + version + "_" + id, "");
            if (!TextUtils.isEmpty(value)) {
                for (String item : value.split(";")) {
                    JSONObject json = new JSONObject(item);
                    js.a config = js.ConfigFactory.getBy(prefix);
                    if (config != null) {
                        config.a(json);
                        result.add(config);
                    }
                }
            }
        } catch (JSONException error) {
            throw new RuntimeException(error);
        }
        return result;
    }

    /** 当前版本下按 id 取（原私有方法 k）。 */
    private List<js.a> getCurrentVersionByIDGet(String prefix, int id) {
        return getSingleVersionIDGetConfig(getCurrentVersion2(prefix, 0), prefix, id);
    }

    /** 备份版本下按 id 取（原私有方法 m）。 */
    private List<js.a> getBackupVersionByIDGet(String prefix, int id) {
        return getSingleVersionIDGetConfig(getBackupVersion(prefix, 0), prefix, id);
    }

    /** 读 id 列表（原私有方法 h）：";" 分隔。 */
    private List<Integer> readIDList(String prefix, int version) {
        ArrayList<Integer> result = new ArrayList<>();
        if (this.prefs == null) {
            return result;
        }
        String value = this.prefs.getString(prefix + "ids_ref_event_" + version, "");
        if (TextUtils.isEmpty(value)) {
            return result;
        }
        for (String id : value.split(";")) {
            result.add(Integer.valueOf(Integer.parseInt(id)));
        }
        return result;
    }

    /** 写 id 列表（原私有方法 e）。 */
    private void writeIDList(String prefix, int version, List<Integer> ids) {
        if (this.editor == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int index = 0;
        for (Integer id : ids) {
            index++;
            sb.append(id.intValue());
            if (index < ids.size()) {
                sb.append(";");
            }
        }
        this.editor.putString(prefix + "ids_ref_event_" + version, sb.toString());
        this.editor.commit();
    }

    /** 收集某版本脚本（原私有方法 d）。 */
    private void collectVersionScript(int version, List<String> result) {
        if (version == 0) {
            return;
        }
        for (Integer id : readIDList("event_config_script_", version)) {
            for (js.a config : getSingleVersionIDGetConfig(version, "event_config_script_", id.intValue())) {
                if (config instanceof js.g) {
                    String hash = ((js.g) config).field60988;
                    if (!TextUtils.isEmpty(hash) && hash.length() >= 16) {
                        String key = hash.substring(0, 16);
                        if (!result.contains(key)) {
                            result.add(key);
                        }
                    }
                }
            }
        }
    }

    /** 通知监听（原私有方法 r）。 */
    private void notifyListener(String prefix) {
        if (this.listeners.isEmpty()) {
            return;
        }
        for (ms.b listener : this.listeners) {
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
                default:
            }
        }
    }

    /** 删除版本数据（原私有方法 t）。 */
    private void removeVersionData(String prefix, int version) {
        if (version == 0 || this.editor == null) {
            return;
        }
        for (Integer id : readIDList(prefix, version)) {
            this.editor.remove(prefix + "id_" + version + "_" + id);
        }
        this.editor.remove(prefix + "ids_ref_event_" + version);
    }

    /** 重存（原私有方法 u）。 */
    private void resave(String prefix, js.a config) {
        writeConfig2(prefix, config, false);
    }

    /** 写备份版本（原私有方法 x）。 */
    private void writeBackupVersion2(String prefix, int version) {
        if (this.editor == null) {
            return;
        }
        this.editor.putInt(prefix + "version__p_backup", version);
        this.editor.commit();
    }

    /**
     * 写入配置（原私有方法 v）：
     * <pre>
     * 取当前版本同 id 列表
     *   空 && merge → 返回
     *   含同对象 → merge ? 合并旧状态 : 移除旧
     *   不含 && merge → 返回
     * 加入 → ";" 拼接 → 写 id_ver_id → commit
     * </pre>
     */
    private void writeConfig2(String prefix, js.a config, boolean merge) {
        try {
            if (this.editor == null || config == null) {
                return;
            }
            int id = config.field60940;
            List<js.a> list = getCurrentVersionByIDGet(prefix, id);
            if (list.isEmpty()) {
                if (merge) {
                    return;
                }
            } else if (list.contains(config)) {
                for (js.a existing : list) {
                    if (Objects.equals(existing, config)) {
                        if (merge) {
                            existing.b(config);
                        }
                        list.remove(existing);
                        break;
                    }
                }
            } else if (merge) {
                return;
            }
            list.add(config);
            StringBuilder sb = new StringBuilder();
            int index = 0;
            for (js.a item : list) {
                index++;
                sb.append(item.toString());
                if (index < list.size()) {
                    sb.append(";");
                }
            }
            String value = sb.toString();
            if (TextUtils.isEmpty(value)) {
                throw new RuntimeException("set event failed: emtpy event");
            }
            this.editor.putString(prefix + "id_" + getCurrentVersion2(prefix, 0) + "_" + id, value);
            this.editor.commit();
        } catch (Throwable unused) {
        }
    }

    /** 切换版本号（原方法 z）：旧版转备份 → 写新版本；返回是否变化。 */
    public boolean switchVersionNumber(String prefix, int version) {
        if (this.editor == null) {
            return false;
        }
        int current = getCurrentVersion2(prefix, 0);
        if (current == version) {
            return false;
        }
        if (current != 0) {
            writeBackupVersion2(prefix, current);
        }
        this.editor.putInt(prefix + "version_", version);
        this.editor.commit();
        return true;
    }

    /** 脚本目录（原方法 q）。 */
    public File getScriptDirectory() {
        return TextUtils.isEmpty(this.scriptDir) ? null : new File(this.scriptDir);
    }

    /** 取脚本文件（原方法 p）：目录 + sha256 前 16 位，存在可读才返回。 */
    public File getScriptFile(@NonNull js.g script) {
        if (TextUtils.isEmpty(script.field60988) || script.field60988.length() < 16) {
            return null;
        }
        File dir = getScriptDirectory();
        if (dir == null) {
            return null;
        }
        File file = new File(dir + "/" + script.field60988.substring(0, 16));
        return file.exists() && file.canRead() ? file : null;
    }

    /** 写时间戳（原方法 y）。 */
    public void writeTimestamp(String key, long value) {
        if (this.editor == null) {
            return;
        }
        this.editor.putLong(key, value);
        this.editor.commit();
    }

    /** 删除指定 id（原方法 s）。 */
    public void removeSpecifiedID(String prefix, int id) {
        int current = getCurrentVersion2(prefix, 0);
        if (current == 0 || this.editor == null) {
            return;
        }
        this.editor.remove(prefix + "id_" + current + "_" + id);
    }

    /**
     * 批量更新（原方法 w）：ver + list → platform 过滤 → 版本切换 → 写入 → 通知。
     * <pre>
     * version = json.optInt("ver")；handlers（ms.d…）可调整（ms.e.a(i)）
     * backup = getBackupVersion(prefix,0)；changed = switchVersionNumber(prefix,version)
     * !changed && !force → 返回
     * list：platform==2/-1 → 收集 id + 创建 js.a → writeIDList() 写 id 列表
     *      → 旧状态合并（getBackupVersionByIDGet()/cleanInvalidScriptFile()）→ resave() 写入
     * changed：backup 非当前/备份 → removeVersionData() 清理旧备份
     * → notifyListener(prefix) 通知监听
     * </pre>
     */
    public void batchUpdate(String prefix, JSONObject json, boolean force, ms.d... handlers) {
        if (this.prefs == null || json == null) {
            return;
        }
        int version = json.optInt("ver");
        if (handlers != null) {
            for (ms.d handler : handlers) {
                if (handler instanceof ms.e) {
                    version = ((ms.e) handler).a(version);
                }
            }
        }
        int backup = getBackupVersion(prefix, 0);
        boolean changed = switchVersionNumber(prefix, version);
        if (!changed && !force) {
            return;
        }
        JSONObject listJson = json.optJSONObject("list");
        ArrayList<Integer> ids = new ArrayList<>();
        ArrayList<js.a> parsed = new ArrayList<>();
        if (listJson != null) {
            Iterator<String> keys = listJson.keys();
            while (keys.hasNext()) {
                JSONObject item = listJson.optJSONObject(keys.next());
                if (item == null) {
                    continue;
                }
                int platform = item.optInt("platform", -1);
                if (platform != 2 && platform != -1) {
                    continue;
                }
                ids.add(Integer.valueOf(item.optInt("id")));
                js.a config = js.ConfigFactory.getBy(prefix);
                if (config != null) {
                    config.a(item);
                    if (handlers != null) {
                        for (ms.d handler : handlers) {
                            js.a converted = handler.b(config);
                            if (converted != null) {
                                config = converted;
                            }
                        }
                    }
                    parsed.add(config);
                }
            }
            writeIDList(prefix, version, ids);
            for (js.a config : parsed) {
                List<js.a> old = getBackupVersionByIDGet(prefix, config.field60940);
                if (!old.isEmpty() && old.contains(config)) {
                    config.b(old.get(old.indexOf(config)));
                }
                resave(prefix, config);
            }
        }
        if (changed) {
            int current = getCurrentVersion2(prefix, 0);
            int backupVersion = getBackupVersion(prefix, 0);
            if (backup != current && backup != backupVersion) {
                removeVersionData(prefix, backup);
            }
        }
        notifyListener(prefix);
    }
}
