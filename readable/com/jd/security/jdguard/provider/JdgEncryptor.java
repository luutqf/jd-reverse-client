package com.jd.security.jdguard.provider;

import com.jd.security.jdguard.core.Bridge;

/**
 * JDG 加密工具（原混淆类 {@code ps.j}，24 行）。
 *
 * <p>{@link #encrypt(String)}：调用 native `Bridge.entry(104, [bytes, 1, "2"])` 加密字符串：
 * <ul>
 *   <li>JDG 未初始化 → 抛 "JDGuard not init"；</li>
 *   <li>null 入参 → null；</li>
 *   <li>native 失败 → 抛 "JDGuard crypto internal error."。</li>
 * </ul>
 *
 * <p>与 {@code gs.JdGuardInitializer.getSignature(byte[])}（type 0/key "0" 签名）对应，此方法用 type 1/key "2"。
 *
 * <p>实测（NATIVE §10.80）：同明文两次加密结果一致（确定性、无随机 IV），
 * 输出为 Base64 字符串（如 {@code "AqWJCzUuOYFKOl+/"}），对应 native 104 通道。
 */
public class JdgEncryptor {

    /** 加密字符串（原方法 a）。 */
    public static String encrypt(String data) throws Exception {
        if (!os.EvaEngineContext.c0()) {
            throw new Exception("JDGuard not init, call JDGuard.init first.");
        }
        if (data == null) {
            return null;
        }
        Object[] result = Bridge.entry(104, new Object[]{data.getBytes(), 1, "2"});
        if (result == null) {
            throw new Exception("JDGuard crypto internal error.");
        }
        Object first = result[0];
        return first instanceof String ? (String) first : null;
    }
}
