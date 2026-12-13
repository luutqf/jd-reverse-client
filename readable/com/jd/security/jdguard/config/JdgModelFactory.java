package com.jd.security.jdguard.config;

/**
 * JDG 模型工厂（原混淆类 {@code js.b}）。
 *
 * <p>按存储前缀创建对应模型：
 * <ul>
 *   <li>`event_config_event_` → {@link EventConfig}</li>
 *   <li>`event_config_script_` → {@link ScriptConfig}</li>
 *   <li>`event_config_invoke_` → {@link InvokeRuleConfig}</li>
 * </ul>

 * <p><b>版本说明</b>：本文件为第 89 号早期语义化版本（原类 js.b），
 * 最新/完整版见 {@code readable/js/ConfigFactory.java}（#265）。
 */
public class JdgModelFactory {

    public static JdgModelBase getAByString(String prefix) {
        switch (prefix) {
            case "event_config_event_":
                return new EventConfig();
            case "event_config_script_":
                return new ScriptConfig();
            case "event_config_invoke_":
                return new InvokeRuleConfig();
            default:
                return null;
        }
    }
}
