package com.jingdong.common.utils;

import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/TimerUntil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CHANGED_TIME`、`USER_TIME`、`endTime`、`startTime`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getUserTime</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TimerUntil {
    public static final String CHANGED_TIME = "changed_time";
    public static final String USER_TIME = "user_time";
    public static long endTime;
    public static long startTime;

    public static long getUserTime() {
        if (OKLog.D) {
            System.out.println("TimerUntil startTime=" + startTime + "\tendTime=" + endTime);
        }
        long value = endTime;
        long value12 = startTime;
        if ((value - value12) / 1000 > 0) {
            return (value - value12) / 1000;
        }
        return 0L;
    }
}
