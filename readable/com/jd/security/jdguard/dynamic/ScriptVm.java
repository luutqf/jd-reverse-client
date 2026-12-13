package com.jd.security.jdguard.dynamic;

import android.text.TextUtils;
import com.jd.security.jdguard.core.Bridge;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JDG 脚本 VM 封装（原混淆类 {@code ns.e}）。
 *
 * <p>职责：
 * <ol>
 *   <li>脚本字节经 **104 解密**（`os.c.v(bytes, 1, "1")`）得到 JSON；</li>
 *   <li>校验 `fpsVersion` 与 `vmVersion` 是否满足本地版本；</li>
 *   <li>执行：`Bridge.entry(102, ["36", "0", 脚本, 参数])`；</li>
 *   <li>版本查询：`["36","1"]` → fpsVersion，`["36","2"]` → vmVersion。</li>
 * </ol>
 *
 * <p>返回码：0 成功；-1803 版本不匹配/脚本异常。

 * <p><b>版本说明</b>：本文件为第 87 号早期语义化版本（原类 ns.e），
 * 最新/完整版见 {@code readable/ns/FpsVmChecker.java}（#272）。
 */
public class ScriptVm {

    /** 单例持有者（原内部类 ns.e$a）。 */
    private static final class Holder {
        static final ScriptVm INSTANCE = new ScriptVm();
    }

    /** 104 解密脚本（原方法 a）。 */
    private byte[] decrypt(byte[] script) {
        try {
            os.c signer = gs.JdGuardSdk.signer();
            if (signer == null) {
                return null;
            }
            return signer.v(script, 1, "1");
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 单例（原方法 d）。 */
    public static ScriptVm getInstance() {
        return Holder.INSTANCE;
    }

    /** 调用 native 102 命令 36（原方法 e）。 */
    @SuppressWarnings("unchecked")
    private <T> T call102_36(String arg) {
        Object[] result = Bridge.entry(102, new Object[]{"36", arg});
        if (result == null) {
            return null;
        }
        return (T) result[0];
    }

    /**
     * 执行脚本（原方法 b）：
     * 解密 → 版本校验 → Bridge.entry(102, ["36","0",script,params])。
     *
     * @return Object[]{code, detail}
     */
    public Object[] getScript(byte[] script, JSONObject params) {
        String plain = new String(decrypt(script));
        Object[] result = new Object[2];
        try {
            JSONObject meta = new JSONObject(plain);
            int fpsVersion = meta.optInt("fpsVersion", 0);
            int localFps = getFPSVersion().intValue();
            if (fpsVersion > localFps) {
                result[0] = -1803;
                result[1] = "fps:c" + fpsVersion + ",l" + localFps;
                return result;
            }
            String vmVersion = meta.optString("vmVersion", "");
            String localVm = getVMVersion();
            if (!TextUtils.isEmpty(vmVersion) && !TextUtils.isEmpty(localVm)
                    && bt.CodecUtils.compareVersion(localVm, vmVersion) >= 0) {
                return Bridge.entry(102, new Object[]{"36", "0", plain,
                        params == null ? null : params.toString()});
            }
            result[0] = -1803;
            result[1] = "vm:c" + vmVersion + ",l" + localVm;
            return result;
        } catch (JSONException error) {
            result[0] = -1803;
            result[1] = error.getMessage();
            return result;
        }
    }

    /** 本地 FPS 版本（原方法 c）。 */
    public Integer getFPSVersion() {
        return (Integer) call102_36("1");
    }

    /** 本地 VM 版本（原方法 f）。 */
    public String getVMVersion() {
        return (String) call102_36("2");
    }
}
