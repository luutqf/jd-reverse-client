package com.jd.security.jdguard.scanner;

import com.jd.security.jdguard.core.Bridge;
import org.json.JSONObject;
import qs.SvrtkConfigListener;

/**
 * SVRTK 服务端 token 管理器（原混淆类 {@code ys.c}，66 行，单例，实现 {@code qs.k}）。
 *
 * <p>语义（smali 实证，NATIVE.md §10.72.4）：
 * 环境扫描响应 JSON 的 {@code "svrtk"} 字段 → {@link #applySvrtkConfig(JSONObject)}
 * 读取内层 {@code "svrtk"} 字符串：
 * <ul>
 *   <li>为空 → {@link #clearToken()}（native 109 子命令 1，参数空）；</li>
 *   <li>非空 → {@link #storeToken(String)}（native 109 子命令 1，参数 token）；</li>
 *   <li>{@link #isTokenValid()}：native 109 子命令 3 → boolean；</li>
 *   <li>{@link #verifyToken(String)}：native 109 子命令 2 → int/boolean。</li>
 * </ul>
 *
 * <p>native 桥统一为 {@code Bridge.entry(109, args)}（原方法 {@code c}，varargs），
 * 返回值取 {@code result[0]}。
 *
 * <p>调用方：{@link zs.EnvironmentScanTask}（{@code svrtkReporter}）、
 * {@link os.JdGuardSigner}（初始化时 {@code init()}）。
 */
public class SvrtkManager implements SvrtkConfigListener {

    /** 单例持有。 */
    private static final class Holder {
        static final SvrtkManager INSTANCE = new SvrtkManager();
    }

    private SvrtkManager() {
    }

    /** 单例（原方法 d）。 */
    public static SvrtkManager getInstance() {
        return Holder.INSTANCE;
    }

    /** 初始化（原方法 e）。 */
    public void init() {
        // 原实现按需触发一次 native 109 状态同步
    }

    @Override
    public void applySvrtkConfig(JSONObject svrtkConfig) {
        if (svrtkConfig == null) {
            return;
        }
        String token = svrtkConfig.optString("svrtk", null);
        if (token == null || token.isEmpty()) {
            clearToken();
        } else {
            storeToken(token);
        }
    }

    /** 存储服务端 token（原方法 f）。 */
    public void storeToken(String token) {
        invokeNative(1, token);
    }

    /** 清除服务端 token（原方法 g）。 */
    public void clearToken() {
        invokeNative(1, null);
    }

    /** 查询 token 状态（原方法 b，native 109 子命令 3）。 */
    public boolean isTokenValid() {
        Object result = invokeNative(3);
        return Boolean.TRUE.equals(result);
    }

    /** 校验指定 token（原方法 h，native 109 子命令 2）。 */
    public boolean verifyToken(String token) {
        Object result = invokeNative(2, token);
        return result != null;
    }

    /** native 桥（原方法 c，varargs）：等价于 {@code Bridge.entry(109, args)[0]}。 */
    private Object invokeNative(Object... args) {
        try {
            Object[] result = Bridge.entry(109, args);
            return result == null ? null : result[0];
        } catch (Throwable unused) {
            return null;
        }
    }
}
