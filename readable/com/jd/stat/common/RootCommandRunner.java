package com.jd.stat.common;

import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.app.mall.miaosha.MiaoShaPublicConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * 逆向注释：`com/jd/stat/common/m.java`
 *
 * <ConnectivityUtils>模块：JD Stat 设备环境/工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>a</code></td><td>0</td></tr>
 * </table>
 *
 * <ConnectivityUtils>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class RootCommandRunner {
    private static Pair<String, String> getA(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return new Pair<>("", "");
        }
        String[] strArrSplit = text2.split(ContainerUtils.KEY_VALUE_DELIMITER);
        return strArrSplit.length != 2 ? new Pair<>("", "") : new Pair<>(strArrSplit[0], strArrSplit[1]);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    public static String[] getA() throws Throwable {
        Process processExec;
        InputStream inputStream;
        Process process;
        InputStream inputStream2;
        BufferedReader bufferedReader;
        IOException error11;
        InputStreamReader inputStreamReader;
        String[] strArr = {"", "", ""};
        InputStreamReader inputStreamReader2 = null;
        try {
            processExec = Runtime.getRuntime().exec("id -LocationProvider");
            try {
                inputStream = processExec.getInputStream();
                try {
                    inputStreamReader = new InputStreamReader(inputStream);
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                        try {
                            try {
                                for (String text2 : bufferedReader.readLine().split(" ")) {
                                    Pair<String, String> pairA = getA(text2);
                                    if (TextUtils.equals("uid", (CharSequence) pairA.first)) {
                                        strArr[0] = (String) pairA.second;
                                    }
                                    if (TextUtils.equals(MiaoShaPublicConstants.KEY_GID, (CharSequence) pairA.first)) {
                                        strArr[1] = (String) pairA.second;
                                    }
                                    if (TextUtils.equals(AnnoConst.Constructor_Context, (CharSequence) pairA.first)) {
                                        strArr[2] = (String) pairA.second;
                                    }
                                }
                                com.jd.stat.common.utils.JdStatUtils.a(inputStream, inputStreamReader, bufferedReader);
                            } catch (IOException error12) {
                                error11 = error12;
                                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.LinuxID", error11.getMessage());
                                com.jd.stat.common.utils.JdStatUtils.a(inputStream, inputStreamReader, bufferedReader);
                                if (processExec != null) {
                                }
                                return strArr;
                            }
                        } catch (Throwable error2) {
                            error = error2;
                            inputStreamReader2 = inputStreamReader;
                            com.jd.stat.common.utils.JdStatUtils.a(inputStream, inputStreamReader2, bufferedReader);
                            if (processExec != null) {
                                processExec.destroy();
                            }
                            throw error;
                        }
                    } catch (IOException error13) {
                        bufferedReader = null;
                        error11 = error13;
                    } catch (Throwable error3) {
                        error = error3;
                        bufferedReader = null;
                        inputStreamReader2 = inputStreamReader;
                        com.jd.stat.common.utils.JdStatUtils.a(inputStream, inputStreamReader2, bufferedReader);
                        if (processExec != null) {
                            processExec.destroy();
                        }
                        throw error;
                    }
                } catch (IOException error14) {
                    process = processExec;
                    ActivityLifecycleCallbacksDelegate = error14;
                    inputStream2 = inputStream;
                    bufferedReader = null;
                    error11 = ActivityLifecycleCallbacksDelegate;
                    processExec = process;
                    inputStream = inputStream2;
                    inputStreamReader = null;
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.LinuxID", error11.getMessage());
                    com.jd.stat.common.utils.JdStatUtils.a(inputStream, inputStreamReader, bufferedReader);
                    if (processExec != null) {
                        processExec.destroy();
                    }
                    return strArr;
                } catch (Throwable error4) {
                    error = error4;
                    bufferedReader = null;
                    com.jd.stat.common.utils.JdStatUtils.a(inputStream, inputStreamReader2, bufferedReader);
                    if (processExec != null) {
                        processExec.destroy();
                    }
                    throw error;
                }
            } catch (IOException error15) {
                inputStream2 = null;
                process = processExec;
                ActivityLifecycleCallbacksDelegate = error15;
            } catch (Throwable error5) {
                error = error5;
                inputStream = null;
            }
        } catch (IOException error16) {
            ActivityLifecycleCallbacksDelegate = error16;
            process = null;
            inputStream2 = null;
        } catch (Throwable error6) {
            error = error6;
            processExec = null;
            inputStream = null;
        }
        processExec.destroy();
        return strArr;
    }
}
