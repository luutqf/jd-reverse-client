package com.jd.stat.common.feature.alter;

import org.json.JSONObject;

/**
 * CDN 统计（原混淆类 {@code com.jd.stat.common.feature.alter.CdnStats}，53 行）。
 *
 * <p>统计 CDN 切换/校验次数与耗时：
 * <table border="1">
 *   <tr><th>字段</th><th>JSON</th><th>含义</th></tr>
 *   <tr><td>IC</td><td>"IC"</td><td>切换次数（type 1）</td></tr>
 *   <tr><td>IS</td><td>"IS"</td><td>切换耗时（type 1）</td></tr>
 *   <tr><td>VC</td><td>"VC"</td><td>校验次数（type 2）</td></tr>
 *   <tr><td>VS</td><td>"VS"</td><td>校验耗时（type 2）</td></tr>
 * </table>
 *
 * <p>读取时清零（{@link #read()}）。type：1=IPv4 切换，2=IPv6 校验（JMA invokeCDN 使用）。
 */
public class CdnStats {

    /** 切换次数（原 field24487）。 */
    public static long switchCount;

    /** 切换耗时（原 field24488）。 */
    public static long switchDuration;

    /** 校验次数（原 field24489）。 */
    public static long verifyCount;

    /** 校验耗时（原 field24490）。 */
    public static long verifyDuration;

    /** 读取并清零（原方法 a）。 */
    public static String read() {
        JSONObject json = new JSONObject();
        try {
            json.put("IC", "" + switchCount);
            json.put("IS", "" + switchDuration);
            json.put("VC", "" + verifyCount);
            json.put("VS", "" + verifyDuration);
            switchCount = 0L;
            switchDuration = 0L;
            verifyCount = 0L;
            verifyDuration = 0L;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.CDNUtil", error2.getMessage());
        }
        return json.toString();
    }

    /** 记录（原方法 read(int,long)）：type 1 切换 / 2 校验。 */
    public static void read(int type, long duration) {
        try {
            if (type == 1) {
                switchCount++;
                switchDuration += duration;
            } else if (type == 2) {
                verifyCount++;
                verifyDuration += duration;
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.CDNUtil", error2.getMessage());
        }
    }
}
