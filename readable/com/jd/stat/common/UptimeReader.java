package com.jd.stat.common;

import android.os.Build;
import android.os.SystemClock;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileReader;

/**
 * 逆向注释：`com/jd/stat/common/a0.java`
 *
 * <ConnectivityUtils>模块：JD Stat 设备环境/工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>AndroidIdFallbackReader</code></td><td>0</td></tr>
 * </table>
 *
 * <ConnectivityUtils>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UptimeReader {
    public static String getA() throws Throwable {
        Throwable error2;
        FileReader fileReader;
        Exception error11;
        BufferedReader bufferedReader;
        String text = "";
        if (Build.VERSION.SDK_INT >= 26) {
            return "";
        }
        BufferedReader bufferedReader2 = null;
        try {
            fileReader = new FileReader("/proc/uptime");
            try {
                try {
                    bufferedReader = new BufferedReader(fileReader);
                    try {
                        text = (Float.parseFloat(bufferedReader.readLine().split(" ")[1]) / Runtime.getRuntime().availableProcessors()) + "";
                    } catch (Exception error12) {
                        error11 = error12;
                        bufferedReader2 = bufferedReader;
                        com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TimeInfo", error11.getMessage());
                        bufferedReader = bufferedReader2;
                    } catch (Throwable error3) {
                        error2 = error3;
                        bufferedReader2 = bufferedReader;
                        com.jd.stat.common.utils.JdStatUtils.a((Closeable) fileReader);
                        com.jd.stat.common.utils.JdStatUtils.a((Closeable) bufferedReader2);
                        throw error2;
                    }
                } catch (Exception error13) {
                    error11 = error13;
                }
            } catch (Throwable error4) {
                error2 = error4;
            }
        } catch (Exception error14) {
            error11 = error14;
            fileReader = null;
        } catch (Throwable error5) {
            error2 = error5;
            fileReader = null;
        }
        com.jd.stat.common.utils.JdStatUtils.a((Closeable) fileReader);
        com.jd.stat.common.utils.JdStatUtils.a((Closeable) bufferedReader);
        return text;
    }

    public static String AndroidIdFallbackReader() {
        return (SystemClock.elapsedRealtime() / 1000) + "";
    }
}
