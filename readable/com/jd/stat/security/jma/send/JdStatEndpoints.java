package com.jd.stat.security.jma.send;

/**
 * JD Stat 上报端点表（原混淆类 {@code com.jd.stat.security.jma.send.JdStatEndpoints}）。
 *
 * <p>正式/测试（beta）域名切换由 {@code SendController.A()}、{@code SendController.field24908} 控制：
 *
 * <pre>
 * blackhole 域名：https://blackhole.m.jd.com（beta: https://beta-bh.m.jd.com）
 *   /bypass              业务事件
 *   /bypassinfo          alter/fix 信息
 *   /dataReport          dataReport
 *   /disposalReport      处置上报
 *   /getinfo             getinfo（测试: http://test-bh.m.jd.com/getinfo）
 *
 * crisk 域名：https://crisk.jd.com（beta: https://beta-crisk.jd.com）
 *   /getConfigMerged     配置合并
 *   /securityTrack/getConfig  安全配置
 * </pre>
 */
public class JdStatEndpoints {

    /** 业务事件端点（原方法 BusinessEventSender）。 */
    public static String BusinessEventSender() {
        return blackhole() + "/bypass";
    }

    /** alter/fix 信息端点（原方法 EventSenderBase）。 */
    public static String EventSenderBase() {
        return blackhole() + "/bypassinfo";
    }

    /** blackhole 域名（原方法 AiReportSender）。 */
    private static String blackhole() {
        return com.jd.stat.security.JdStatGlobalContext.isInit() ? "https://beta-bh.m.jd.com" : "https://blackhole.m.jd.com";
    }

    /** 配置合并端点（原方法 DeviceDynamicInfoSender）。 */
    public static String DeviceDynamicInfoSender() {
        return crisk() + "/getConfigMerged";
    }

    /** crisk 域名（原方法 DeviceFixInfoSender）。 */
    private static String crisk() {
        return com.jd.stat.security.JdStatGlobalContext.isInit() ? "https://beta-crisk.jd.com" : "https://crisk.jd.com";
    }

    /** dataReport 端点（原方法 JdStatEventSender）。 */
    public static String JdStatEventSender() {
        return blackhole() + "/dataReport";
    }

    /** 处置上报端点（原方法 SendController）。 */
    public static String SendController() {
        return blackhole() + "/disposalReport";
    }

    /** getinfo 端点（原方法 SendManager）：测试环境走 test-bh。 */
    public static String SendManager() {
        if (com.jd.stat.security.JdStatGlobalContext.field24908) {
            return "http://test-bh.m.jd.com/getinfo";
        }
        return blackhole() + "/getinfo";
    }

    /** 安全配置端点（原方法 i）。 */
    public static String getConfig() {
        return crisk() + "/securityTrack/getConfig";
    }
}
