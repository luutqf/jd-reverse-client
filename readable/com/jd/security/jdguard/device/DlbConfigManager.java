package com.jd.security.jdguard.device;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jd.libs.xwin.xrender.h;
import com.jd.security.jdguard.core.Bridge;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import com.jd.security.jdguard.provider.PeriodicTask;

/**
 * DLB 账号配置同步管理器（原混淆类 {@code ts.a}）。
 *
 * <p>DLB = 设备-账号绑定配置（pin / a2 / dlb / appId）。本类负责：
 * <ol>
 *   <li>内存缓存每个 pin 的 DLB 配置（{@link #accounts}）；</li>
 *   <li>通过 native 功能码 **107** 持久化/读取：
 *       <ul>
 *         <li>{@code entry(107, [0])} → 读取已存账号 JSON 数组；</li>
 *         <li>{@code entry(107, [1, jsonArray])} → 保存并返回 0 表示成功；</li>
 *       </ul>
 *   </li>
 *   <li>构建上报 payload（每账号带一个 **jdgs 签名**，由 {@code os.a.Z} → 101 生成）；</li>
 *   <li>通过 {@code vs.a.f(payload, 3L, callback)} 上报，并处理返回的 jdst/sessionTicket。</li>
 * </ol>
 *
 * <p>可读化说明：原字段/方法 field69563、field69564、field69568…field69571、B/C/D/E/F/G/H/I/J 已语义化。
 */
public class DlbConfigManager extends ps.i implements qs.b {

    /** 账号配置缓存：pin → 配置（原字段 field69563）。 */
    private ConcurrentHashMap<String, AccountDlb> accounts;

    /** 当前登录 pin（原字段 field69564）。 */
    private String currentPin;

    /** 单个账号的 DLB 配置（原内部类 ts.a$b）。 */
    public static class AccountDlb {
        /** pin（原字段 field69568）。 */
        String pin;
        /** a2（原字段 field69569）。 */
        String a2;
        /** dlb（原字段 field69570）。 */
        String dlb;
        /** appId（原字段 field69571）。 */
        String appId;

        @NonNull
        @Override
        public String toString() {
            return String.format("pin=%s, a2=%s, dlb=%s", this.pin, this.a2, this.dlb);
        }
    }

    /** 单例持有者（原内部类 ts.a$c）。 */
    private static final class Holder {
        static final DlbConfigManager INSTANCE = new DlbConfigManager();
    }

    public DlbConfigManager() {
        super(1200000L, os.a.M());
        this.accounts = new ConcurrentHashMap<>();
        String pinFromCache = at.c.b();
        this.currentPin = TextUtils.isEmpty(pinFromCache) ? null : pinFromCache;
        loadPersisted();
        registerSync(os.a.W());
    }

    /** 调用 native 功能码 107（原方法 B(Object...)）。 */
    @SuppressWarnings("unchecked")
    private <T> T callBridge107(Object... args) {
        Object[] result = Bridge.entry(107, args);
        if (result == null) {
            return null;
        }
        return (T) result[0];
    }

    public static DlbConfigManager instance() {
        return Holder.INSTANCE;
    }

    /**
     * 构建上报 JSON（原方法 D()）：
     * {appId, eid, eid2, jdstParams:[{jdst, jdgs, sessionTicket}]}。
     */
    private JSONObject buildUploadPayload() {
        Object eid2 = "";
        try {
            JSONObject payload = new JSONObject();
            String eid = os.a.y();
            JSONArray jdstParams = new JSONArray();
            Collection<AccountDlb> values = this.accounts.values();
            if (values.isEmpty()) {
                return null;
            }
            String appId = null;
            for (AccountDlb account : values) {
                if (!TextUtils.isEmpty(account.pin) && !TextUtils.isEmpty(account.dlb)
                        && !TextUtils.isEmpty(account.a2) && !TextUtils.isEmpty(account.appId)) {
                    String jdgs = signAccount(account);
                    if (!TextUtils.isEmpty(jdgs)) {
                        JSONObject param = new JSONObject();
                        param.put("jdst", account.dlb);
                        param.put("jdgs", jdgs);
                        param.put("sessionTicket", account.a2);
                        jdstParams.put(param);
                        appId = account.appId;
                    }
                }
            }
            if (TextUtils.isEmpty(appId) || jdstParams.length() == 0) {
                return null;
            }
            payload.put("appId", appId);
            payload.put("eid", "");
            if (!TextUtils.isEmpty(eid)) {
                eid2 = eid;
            }
            payload.put("eid2", eid2);
            payload.put("jdstParams", jdstParams);
            return payload;
        } catch (JSONException unused) {
            return null;
        }
    }

    /** 判断账号配置是否有变化（原方法 E(Map, String)）。 */
    private boolean isChanged(Map<String, String[]> snapshot, String pin) {
        if (snapshot == null || !snapshot.containsKey(pin)) {
            return false;
        }
        AccountDlb account = this.accounts.get(pin);
        String[] latest = snapshot.get(pin);
        if (TextUtils.equals(latest[0], account == null ? null : account.a2)) {
            if (TextUtils.equals(latest[1], account != null ? account.dlb : null)) {
                return false;
            }
        }
        return true;
    }

    /** 从 native(107) 加载已保存账号（原方法 F()，synchronized）。 */
    private synchronized boolean loadPersisted() {
        try {
            String raw = callBridge107(0);
            if (raw == null || TextUtils.isEmpty(raw)) {
                return false;
            }
            try {
                JSONArray array = new JSONArray(raw);
                int length = array.length();
                if (length <= 0) {
                    return false;
                }
                for (int i = 0; i < length; i++) {
                    JSONObject node = array.getJSONObject(i);
                    if (node == null) {
                        return false;
                    }
                    AccountDlb account = new AccountDlb();
                    String pin = node.optString("pin", "");
                    account.pin = pin;
                    if (!TextUtils.isEmpty(pin)) {
                        account.a2 = node.optString("a2", "");
                        account.dlb = node.optString("dlb", "");
                        account.appId = node.optString("appId", "");
                        if (this.accounts != null) {
                            if (this.accounts.containsKey(account.pin)) {
                                this.accounts.replace(account.pin, account);
                            } else {
                                this.accounts.put(account.pin, account);
                            }
                        }
                    }
                }
                return true;
            } catch (JSONException error) {
                error.printStackTrace();
                return false;
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    /** 查找账号配置（原方法 G(String)）。 */
    private AccountDlb findAccount(@NonNull String pin) {
        if (this.accounts == null || this.accounts.isEmpty()) {
            return null;
        }
        return this.accounts.get(pin);
    }

    /** 持久化到 native(107)（原方法 H()）。 */
    private boolean persist() {
        JSONArray array = new JSONArray();
        if (this.accounts != null && !this.accounts.isEmpty()) {
            try {
                Collection<AccountDlb> values = this.accounts.values();
                if (values.isEmpty()) {
                    return false;
                }
                for (AccountDlb account : values) {
                    if (!TextUtils.isEmpty(account.pin)) {
                        JSONObject node = new JSONObject();
                        node.put("pin", TextUtils.isEmpty(account.pin) ? "" : account.pin);
                        node.put("a2", TextUtils.isEmpty(account.a2) ? "" : account.a2);
                        node.put("dlb", TextUtils.isEmpty(account.dlb) ? "" : account.dlb);
                        node.put("appId", TextUtils.isEmpty(account.appId) ? "" : account.appId);
                        array.put(node);
                    }
                }
                Object result = callBridge107(1, array.toString());
                return result != null && ((Integer) result).intValue() == 0;
            } catch (Throwable error2) {
                error2.printStackTrace();
            }
        }
        return false;
    }

    /**
     * 为单账号生成 jdgs（原方法 I(AccountDlb)）：
     * 对 `pin + " " + dlb + " " + a2` 走 JDG 101 签名（os.a.Z）。
     */
    private String signAccount(AccountDlb account) {
        if (!os.a.c0()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(TextUtils.isEmpty(account.pin) ? "" : account.pin);
        sb.append(" ");
        sb.append(TextUtils.isEmpty(account.dlb) ? "" : account.dlb);
        sb.append(" ");
        sb.append(TextUtils.isEmpty(account.a2) ? "" : account.a2);
        return os.a.Z(sb.toString().getBytes());
    }

    /** 快照 pin → [a2, dlb]（原方法 J()）。 */
    private Map<String, String[]> snapshotA2Dlb() {
        HashMap<String, String[]> map = new HashMap<>();
        for (Map.Entry<String, AccountDlb> entry : this.accounts.entrySet()) {
            AccountDlb account = entry.getValue();
            String pin = entry.getKey();
            String a2 = account == null ? null : account.a2;
            String dlb = account == null ? null : account.dlb;
            map.put(pin, new String[]{a2, dlb});
        }
        return map;
    }

    /** 清除指定账号（原方法 clear(String)）。 */
    @Override
    public boolean clear(String pin) {
        if (isDisabled() || TextUtils.isEmpty(pin)) {
            return false;
        }
        if (!TextUtils.isEmpty(this.currentPin) && this.currentPin.equals(pin)) {
            this.currentPin = null;
        }
        this.accounts.remove(pin);
        return persist();
    }

    /** 当前 pin 的 dlb（原方法 get()）。 */
    @Override
    public String get() {
        AccountDlb account;
        return (isDisabled() || TextUtils.isEmpty(this.currentPin)
                || (account = findAccount(this.currentPin)) == null) ? "" : account.dlb;
    }

    /**
     * 更新/新增账号配置（原方法 updateConfig(pin, a2, dlb, makeCurrent, appId)）。
     */
    @Override
    public boolean updateConfig(String pin, String a2, String dlb, boolean makeCurrent, String appId) {
        if (isDisabled()) {
            return false;
        }
        if (makeCurrent && !TextUtils.isEmpty(pin)) {
            this.currentPin = pin;
        }
        if (this.accounts.containsKey(pin)) {
            AccountDlb account = this.accounts.get(pin);
            if (account != null) {
                account.a2 = a2;
                account.appId = appId;
                if (!TextUtils.isEmpty(dlb)) {
                    account.dlb = dlb;
                }
            }
        } else {
            AccountDlb account = new AccountDlb();
            account.pin = pin;
            account.a2 = a2;
            account.dlb = dlb;
            account.appId = appId;
            this.accounts.put(pin, account);
        }
        return persist();
    }

    /** 是否被配置关闭（原方法 isConfigClose()）：os.a.f0() 或 dlbEnable==0。 */
    @Override
    protected boolean isConfigClose() {
        if (os.a.floatValue0()) {
            return true;
        }
        String value = os.a.J("dlbEnable");
        return !TextUtils.isEmpty(value) && bt.a.l(value) && Integer.parseInt(value) == 0;
    }

    /** 执行一次上报（原方法 report()）。 */
    @Override
    protected void report() {
        if (this.field66359.compareAndSet(false, true)) {
            try {
                Map<String, String[]> snapshot = snapshotA2Dlb();
                JSONObject payload = buildUploadPayload();
                if (payload == null) {
                    this.field66359.set(false);
                } else {
                    vs.a.f(payload, 3L, new UploadCallback(snapshot, payload));
                }
            } catch (Throwable unused) {
                this.field66359.set(false);
            }
        }
    }

    /** 上报结果回调（原内部类 ts.a$a）。 */
    class UploadCallback implements vs.a.d {
        final Map<String, String[]> snapshot;
        final JSONObject requestPayload;

        UploadCallback(Map<String, String[]> snapshot, JSONObject requestPayload) {
            this.snapshot = snapshot;
            this.requestPayload = requestPayload;
        }

        @Override
        public void getAByInt(int code, JSONObject result) {
            ((ps.i) DlbConfigManager.this).field66359.set(false);
        }

        @Override
        public void onFailed(String msg) {
            ((ps.i) DlbConfigManager.this).field66359.set(false);
        }

        @Override
        public void onSuccess(JSONObject response) {
            try {
                if (response.optInt("code", -1) == 1
                        && h.LOG_STATE_SUCCESS.equals(response.optString("message", ""))) {
                    JSONArray results = response.optJSONArray("result");
                    if (results != null && results.length() > 0) {
                        for (int i = 0; i < results.length(); i++) {
                            JSONObject node = results.getJSONObject(i);
                            AccountDlb account = new AccountDlb();
                            account.pin = node.optString("pin", "");
                            account.dlb = node.optString("jdst", "");
                            account.a2 = node.optString("sessionTicket", "");
                            if (!TextUtils.isEmpty(account.pin)
                                    && !isChanged(this.snapshot, account.pin)) {
                                DlbConfigManager.this.j(account.pin, account.a2, account.dlb,
                                        false, this.requestPayload.optString("appId"));
                            }
                        }
                    }
                    DlbConfigManager.this.s(System.currentTimeMillis());
                }
                ((ps.i) DlbConfigManager.this).field66359.set(false);
            } catch (Throwable unused) {
                ((ps.i) DlbConfigManager.this).field66359.set(false);
            }
        }
    }

    /** 同步时间戳的存储 key（原方法 getTimestampPutKEY()）。 */
    @Override
    protected String getTimestampPutKEY() {
        return "dlb_cf_update_l_ts";
    }

    @Override
    protected boolean getQ() {
        return this.accounts.isEmpty();
    }

    /** 同步间隔（原方法 getInterval(long)）：配置 dlbui（分钟），默认 j11。 */
    @Override
    protected long getInterval(long defaultMs) {
        String value = os.a.J("dlbui");
        return (!TextUtils.isEmpty(value) && bt.a.l(value))
                ? ((long) (Integer.parseInt(value) * 60)) * 1000 : defaultMs;
    }
}
