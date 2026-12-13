package com.jd.stat.dlc;

/**
 * DLC（digzst 数据通道）桥接口（原混淆接口 {@code com.jd.stat.dlc.IJMADlcBridge}）。
 *
 * <p>由业务方实现并注入（{@link DlcBridgeManager#a(IJmadlcBridge)}），
 * JD Stat 通过 {@link #invoke(String, Object...)} 调用（如 js.getPkgList / js.digzstExist）。
 */
public interface JmadlcBridge {
    Object invoke(String method, Object... args);
}
