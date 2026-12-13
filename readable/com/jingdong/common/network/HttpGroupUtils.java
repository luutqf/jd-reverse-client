package com.jingdong.common.network;

import android.app.Activity;

/**
 * 网络组（HttpGroup）工厂工具（原混淆类
 * {@code com.jingdong.common.network.HttpGroupUtils}，56 行）。
 *
 * <p>京东网络层入口：按需创建 HttpGroup（异步池）：
 * <ul>
 *   <li>{@link #createNewSettings()}：新建 HttpGroupSetting（UI 帮助器 + 错误弹窗工厂）；</li>
 *   <li>{@link #getHttpGroupaAsynPool()}：默认 type=1000 异步池；</li>
 *   <li>{@link #getHttpGroupaAsynPool(int)} / {@link #getHttpGroupaAsynPool(int, Activity)}：
 *       指定 type / 绑定 Activity；</li>
 *   <li>{@link #getHttpGroupaAsynPool(HttpGroupSetting)}：按 Setting 取 HttpGroup。</li>
 * </ul>
 *
 * <p>type 语义（历史约定）：1000=默认异步池。
 */
public class HttpGroupUtils {

    /** 默认异步池类型。 */
    private static final int DEFAULT_TYPE = 1000;

    /** 新建网络组配置（原方法 createNewSettings）。 */
    public static HttpGroupSetting createNewSettings() {
        HttpGroupSetting setting = new HttpGroupSetting(new HttpUiHelper());
        setting.setHttpErrorAlertControllerFactory(new HttpErrorAlertController.Factory());
        return setting;
    }

    /** 默认异步池（原方法 getHttpGroupaAsynPool）。 */
    public static HttpGroup getHttpGroupaAsynPool() {
        return getHttpGroupaAsynPool(DEFAULT_TYPE);
    }

    /** 指定 type 的异步池（原方法 getHttpGroupaAsynPool(int)）。 */
    public static HttpGroup getHttpGroupaAsynPool(int type) {
        HttpGroupSetting setting = createNewSettings();
        setting.setType(type);
        return getHttpGroupaAsynPool(setting);
    }

    /** 指定 type 并绑定 Activity 的异步池（原方法 getHttpGroupaAsynPool(int,Activity)）。 */
    public static HttpGroup getHttpGroupaAsynPool(int type, Activity activity) {
        HttpGroupSetting setting = createNewSettings();
        setting.setType(type);
        setting.setMyActivity(activity);
        return getHttpGroupaAsynPool(setting);
    }

    /** 绑定 Activity 的默认异步池（原方法 getHttpGroupaAsynPool(Activity)）。 */
    public static HttpGroup getHttpGroupaAsynPool(Activity activity) {
        return getHttpGroupaAsynPool(DEFAULT_TYPE, activity);
    }

    /** 按配置取网络组（原方法 getHttpGroupaAsynPool(HttpGroupSetting)）。 */
    public static HttpGroup getHttpGroupaAsynPool(HttpGroupSetting setting) {
        return HttpGroup.getHttpGroup(setting);
    }
}
