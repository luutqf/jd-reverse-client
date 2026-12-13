package com.jd.security.jdguard.handler;

import com.jingdong.common.jdattract.JdAttractMPaasConfig;
import java.util.Random;
import org.json.JSONObject;

/**
 * 调用规则配置处理器（原混淆类 {@code ls.c}）。
 *
 * <p>升级响应中的 `invoke` 字段写入 `event_config_invoke_`（ID 生成器
 * {@link InvokeIdGenerator} 在 id 为 0 时随机生成非 0 值）。
 */
public class InvokeConfigHandler implements ConfigHandler {

    /** 处理升级响应（原方法 getResponse(JSONObject, boolean)）。 */
    public void getResponse(JSONObject json, boolean force) {
        JSONObject invoke;
        if (!json.has(JdAttractMPaasConfig.NAME_INVOKE)
                || (invoke = json.optJSONObject(JdAttractMPaasConfig.NAME_INVOKE)) == null) {
            return;
        }
        ns.d.i().w("event_config_invoke_", invoke, force, new InvokeIdGenerator());
    }

    /** 空实现（原方法 b）。 */
    public void getBByJdgModelBase() {
    }

    /** 调用规则 ID 生成器（原内部类 ls.c$a）。 */
    class InvokeIdGenerator implements ms.e {
        @Override
        public int getResponse(int id) {
            if (id != 0) {
                return id;
            }
            Random random = new Random();
            int value = random.nextInt(256);
            while (value <= 0) {
                value = random.nextInt();
            }
            return value;
        }

        @Override
        public js.JdgModelBase getBByJdgModelBase(js.JdgModelBase model) {
            return model;
        }
    }
}
