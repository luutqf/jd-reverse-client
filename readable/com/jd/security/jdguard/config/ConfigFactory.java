package com.jd.security.jdguard.config;

/**
 * 配置类型工厂（原混淆类 {@code js.b}，18 行）。
 *
 * <p>{@link #getBy(String)} 按前缀创建配置对象：
 * <pre>
 * "event_config_event_"  → js.e（EventConfig）
 * "event_config_script_" → js.g（ScriptConfig）
 * "event_config_invoke_" → js.f（InvokeConfig）
 * 其他                   → null
 * </pre>
 */
public class ConfigFactory {

    /** 按前缀创建（原方法 a）。 */
    public static DynamicConfigBase getBy(String prefix) {
        switch (prefix) {
            case "event_config_event_":
                return new error();
            case "event_config_script_":
                return new g();
            case "event_config_invoke_":
                return new floatValue();
            default:
                return null;
        }
    }
}
