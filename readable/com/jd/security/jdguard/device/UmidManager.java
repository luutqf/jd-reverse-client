package com.jd.security.jdguard.device;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jd.security.jdguard.core.Bridge;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import qs.l;

/**
 * JDG UMID 管理器（原混淆类 {@code ts.c}）。
 *
 * <p>运行时方法名（反射实测）：单例 {@code f()}、取 UMID {@code e()}；
 * 实测返回样例 {@code "@A0YhCJDJ/sJQ1+KJHuTzH7WwU2qdFmysO7fhtpKyOQ6CQ="}
 * （与 jdgs e5 的 "@A0…base64" 同源格式）。
 *
 * <p>UMID = JD 统一设备 ID，作为 101 签名的 **sessionKey** 入参：
 * <pre>
 * 101 args[4] = ts.c.f().e()
 * </pre>
 *
 * <p>数据来源（逆向结论）：
 * <ul>
 *   <li>native 侧通过 {@link Bridge#entry(int, Object[])} **功能码 105** 读取：</li>
 * </ul>
 * <pre>
 * entry(105, ["1"])                  -> "umid,时间戳,是否local"
 * entry(105, ["2", umid, 时间戳串])   -> 0 表示校验通过
 * </pre>
 *
 * <p>UMID 带本地缓存与过期时间（默认 60 天，可由配置 umidTimeOut 覆盖，单位天），
 * 并根据网络返回（code=200, data.umt）更新为 REMOTE 值。
 *
 * <p>可读化说明：原字段 field69588/field69589/field69591…field69594 已按语义重命名。
 */
public class UmidManager implements qs.l {

    /** 当前 UMID 状态（原字段 field69588）。 */
    private final AtomicReference<UmidState> umidRef;

    /** 是否需要刷新（原字段 field69589）。 */
    private final AtomicBoolean needRefresh;

    /** UMID 状态快照（原内部类 ts.c$c）。 */
    private static final class UmidState {
        /** 生成时间戳（原字段 field69591）。 */
        long timestamp = -1L;
        /** 来源 LOCAL/REMOTE（原字段 field69592）。 */
        Source source;
        /** UMID 字符串（原字段 field69593）。 */
        String umid;
        /** 是否本地生成（原字段 field69594）。 */
        boolean local = false;

        UmidState() {
            this.timestamp = -1L;
            this.local = false;
        }
    }

    /** UMID 来源（原枚举 d）。 */
    enum Source {
        LOCAL,
        REMOTE
    }

    /** 单例持有者（原内部类 b）。 */
    private static final class Holder {
        static final UmidManager INSTANCE = new UmidManager();
    }

    private UmidManager() {
        this.umidRef = new AtomicReference<>();
        this.needRefresh = new AtomicBoolean(false);
        if (isEnabled()) {
            loadOrRefresh();
        }
    }

    /** 调用 native 功能码 105（原方法 c(Object...)）。 */
    @SuppressWarnings("unchecked")
    private <T> T callBridge105(Object... args) {
        try {
            return (T) Bridge.entry(105, args)[0];
        } catch (Throwable unused) {
            return null;
        }
    }

    /** UMID 开关：配置 umidEnable（默认开）（原方法 d()）。 */
    public static boolean isEnabled() {
        if (os.a.floatValue0()) {
            return false;
        }
        String value = os.a.J("umidEnable");
        return TextUtils.isEmpty(value) || !bt.a.l(value) || Integer.parseInt(value) == 1;
    }

    public static UmidManager getF() {
        return Holder.INSTANCE;
    }

    /** UMID 超时（毫秒），默认 60 天；配置 umidTimeOut 单位天（原方法 g(long)）。 */
    private long timeoutMs(long defaultMs) {
        String value = os.a.J("umidTimeOut");
        return (!TextUtils.isEmpty(value) && bt.a.l(value))
                ? ((long) (Integer.parseInt(value) * 86400)) * 1000 : defaultMs;
    }

    /** 读取本地 UMID 并决定是否需要刷新（原方法 h()，synchronized）。 */
    private synchronized void loadOrRefresh() {
        try {
            UmidState state = readFromNative();
            boolean valid = false;
            if (state == null || state.local) {
                if (state != null) {
                    this.umidRef.set(state);
                }
                this.needRefresh.set(true);
            } else {
                this.umidRef.set(state);
                this.needRefresh.set(false);
                valid = true;
            }
            if (isExpired(state) || !valid) {
                this.needRefresh.set(true);
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    /** 更新 UMID 缓存（原方法 j(UmidState)）。 */
    private void update(UmidState state) {
        this.umidRef.set(state);
        validate(state);
        this.needRefresh.set(false);
    }

    /** 从 native 读取 UMID："umid,时间戳,是否local"（原方法 n()）。 */
    private UmidState readFromNative() {
        UmidState state = new UmidState();
        String raw = callBridge105("1");
        if (TextUtils.isEmpty(raw)) {
            return null;
        }
        String[] parts = raw.split(",", 3);
        if (parts.length != 3) {
            return null;
        }
        state.umid = parts[0];
        state.timestamp = Long.parseLong(parts[1]);
        boolean local = parts[2].equals("1");
        state.local = local;
        state.source = local ? Source.LOCAL : Source.REMOTE;
        return state;
    }

    /** 让 native 校验 UMID（原方法 o(UmidState)）。 */
    private boolean validate(@NonNull UmidState state) {
        Object result = callBridge105("2", state.umid, state.timestamp + "");
        return result != null && ((Integer) result).intValue() == 0;
    }

    /** 是否过期（原方法 p(UmidState)）。 */
    private boolean isExpired(UmidState state) {
        return state == null
                || System.currentTimeMillis() - state.timestamp > timeoutMs(5184000000L);
    }

    /** 网络回调：code=200 时用 data.umt 作为新 UMID；code=700 清除（原方法 getCODE200DATAUMTUMIDCODE700(JSONObject)）。 */
    @Override
    public void getCODE200DATAUMTUMIDCODE700(JSONObject json) {
        if (isEnabled() && json != null) {
            int code = json.optInt("code", 0);
            JSONObject data = json.optJSONObject("data");
            String msg = json.optString("msg", "");
            if (code == 700) {
                clear();
                return;
            }
            if (code != 200) {
                onError(msg);
            } else if (data != null) {
                String umt = data.optString("umt", "");
                if (TextUtils.isEmpty(umt)) {
                    return;
                }
                updateFromRemote(umt);
            }
        }
    }

    @Override
    public boolean getB() {
        return isEnabled() && this.needRefresh.get();
    }

    /**
     * 获取 UMID（原方法 getUMID()）——即 101 的 sessionKey。
     * 默认占位：00000000-0000-0000-0000-000000000000。
     */
    public String getUMID() {
        if (!isEnabled()) {
            return "00000000-0000-0000-0000-000000000000";
        }
        UmidState state = this.umidRef.get();
        if (state == null || TextUtils.isEmpty(state.umid)) {
            synchronized (UmidManager.class) {
                state = this.umidRef.get();
                if (state == null || TextUtils.isEmpty(state.umid)) {
                    loadOrRefresh();
                    state = this.umidRef.get();
                }
            }
        }
        if (state == null || TextUtils.isEmpty(state.umid)) {
            return "00000000-0000-0000-0000-000000000000";
        }
        if (isExpired(state)) {
            this.needRefresh.set(true);
        }
        return state.umid;
    }

    public void onError(String msg) {
        if (isEnabled()) {
            logError(new Throwable(msg));
        }
    }

    /** 网络返回的新 UMID（REMOTE 来源）（原方法 m(String)）。 */
    public void updateFromRemote(@NonNull String umid) {
        UmidState state = new UmidState();
        state.timestamp = System.currentTimeMillis();
        state.umid = umid;
        state.source = Source.REMOTE;
        update(state);
    }

    public void clear() {
    }

    private void logError(Throwable error2) {
    }
}
