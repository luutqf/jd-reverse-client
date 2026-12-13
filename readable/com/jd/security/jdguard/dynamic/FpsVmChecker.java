package com.jd.security.jdguard.dynamic;

import android.text.TextUtils;
import com.jd.security.jdguard.core.Bridge;
import org.json.JSONObject;

/**
 * FPS/VM 版本校验器（原混淆类 {@code ns.e}，75 行）。
 *
 * <p>校验动态脚本的 FPS（feature?）与 VM（虚拟机）版本兼容性：
 * <ol>
 *   <li>{@link #getScriptVersion(byte[],JSONObject)}：解密脚本 → 解析 {fpsVersion, vmVersion}；</li>
 *   <li>比较本地版本：
 *     <ul>
 *       <li>脚本 fpsVersion > 本地 fpsVersion → 错误 -1803 "fps:cX,lY"；</li>
 *       <li>脚本 vmVersion 缺失或本地 vmVersion < 脚本 → 错误 -1803 "vm:cX,lY"；</li>
 *       <li>通过 → `Bridge.entry(102, ["36", "0", script, params])`。</li>
 *     </ul>
 *   </li>
 *   <li>{@link #getFPSVERSION()}：本地 fpsVersion（Bridge 102 cmd "36"/"1"）；</li>
 *   <li>{@link #getVMVERSION()}：本地 vmVersion（Bridge 102 cmd "36"/"2"）。</li>
 * </ol>
 *
 * <p>解密：`gs.a.c().v(bytes, 1, "1")`（Bridge 104 type1 key"1"）。
 *
 * <p>可读化说明：原方法 a/b/c/d/e/f 已语义化。
 */
public class FpsVmChecker {

    /** 单例持有。 */
    private static final class Holder {
        static final FpsVmChecker INSTANCE = new FpsVmChecker();
    }

    /** 解密脚本（原方法 a）。 */
    private byte[] decryptScript(byte[] data) {
        try {
            os.EvaCallbackBridge bridge = gs.JdGuardInitializer.get();
            if (bridge == null) {
                return null;
            }
            return bridge.v(data, 1, "1");
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 单例（原方法 d）。 */
    public static FpsVmChecker getInstance() {
        return Holder.INSTANCE;
    }

    /** 通用命令（原方法 e）：Bridge.entry(102, ["36", arg])。 */
    private <T> T getValueByString(String arg) {
        Object[] result = Bridge.entry(102, new Object[]{"36", arg});
        if (result == null) {
            return null;
        }
        return (T) result[0];
    }

    /** 校验脚本版本（原方法 b）。 */
    public Object[] getScriptVersion(byte[] data, JSONObject params) {
        String text = new String(decryptScript(data));
        Object[] result = new Object[2];
        try {
            JSONObject meta = new JSONObject(text);
            int scriptFps = meta.optInt("fpsVersion", 0);
            int localFps = getFPSVERSION().intValue();
            if (scriptFps > localFps) {
                result[0] = -1803;
                result[1] = "fps:c" + scriptFps + ",l" + localFps;
                return result;
            }
            String scriptVm = meta.optString("vmVersion", "");
            String localVm = getVMVERSION();
            if (!TextUtils.isEmpty(scriptVm) && !TextUtils.isEmpty(localVm)
                    && bt.a.e(localVm, scriptVm) >= 0) {
                return Bridge.entry(102, new Object[]{"36", "0", text,
                        params == null ? null : params.toString()});
            }
            result[0] = -1803;
            result[1] = "vm:c" + scriptVm + ",l" + localVm;
            return result;
        } catch (Exception error) {
            result[0] = -1803;
            result[1] = error.getMessage();
            return result;
        }
    }

    /** 本地 fpsVersion（原方法 c）。 */
    public Integer getFPSVERSION() {
        return (Integer) getValueByString("1");
    }

    /** 本地 vmVersion（原方法 f）。 */
    public String getVMVERSION() {
        return (String) getValueByString("2");
    }
}
