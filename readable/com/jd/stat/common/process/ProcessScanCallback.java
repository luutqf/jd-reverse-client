package com.jd.stat.common.process;

/**
 * 进程/maps 扫描回调（原混淆接口 {@code com.jd.stat.common.process.a$a}，
 * InterfaceC0391a）。
 *
 * <p>{@link MapsScanner} 逐行读取 `/proc/pid/maps`，把每行拆成字段数组交给
 * {@link #MapsScanner(String[])}；探针命中后返回 true，该探针即从后续扫描中移除。
 */
public interface ProcessScanCallback {

    /** 扫描结束（未命中探针回调）。 */
    void MapsScanner();

    /** 扫描异常。 */
    void MapsScanner(Throwable error2);

    /** 逐行匹配（返回 true 表示已命中，可停止该探针）。 */
    boolean MapsScanner(String[] fields);

    /** 探针结果（"MapsScanner" 初始 / "0" 正常 / "1" 命中 / "DevSocketLister" 异常）。 */
    String ProcessAppEnumerator();
}
