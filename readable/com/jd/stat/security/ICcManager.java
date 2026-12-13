package com.jd.stat.security;

import android.util.Pair;
import com.jd.stat.common.callback.DataCallback;

/**
 * CC 安全 SDK 管理器（原混淆接口 {@code com.jd.stat.security.ICcManager}，13 行）。
 *
 * <p>TEE（可信执行环境）能力封装，由 CC SDK 实现：
 * <ul>
 *   <li>{@link #getTeeMeta()}：TEE 元信息（`code|message` 格式）；</li>
 *   <li>{@link #invokeAsync(DataCallback, int, byte[])}：异步执行命令
 *       （如 131072 = TEE 指纹、196608 = TEE 环境）；</li>
 *   <li>{@link #isInitSuccess()}：是否初始化成功。</li>
 * </ul>
 *
 * <p>被 TeeFingerprintCollector（feature.n）使用。
 */
public interface ICcManager {

    /** TEE 元信息。 */
    String getTeeMeta();

    /** 异步执行命令。 */
    void invokeAsync(DataCallback<byte[], Pair<Integer, String>> callback, int command,
                     byte[] args);

    /** 是否初始化成功。 */
    boolean isInitSuccess();
}
