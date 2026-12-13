package com.jingdong.common.utils.rx.internal.schedulers;

import com.jingdong.common.utils.PersonalSwitchManager;
import com.jingdong.common.utils.rx.PersonalIOScheduler;
import com.jingdong.sdk.jdcrashreport.JdCrashReport;
import com.jingdong.sdk.oklog.OKLog;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rx.Scheduler;
import rx.schedulers.Schedulers;

/**
 * 逆向注释：`com/jingdong/common/utils/rx/internal/schedulers/IOSchedulers.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>io</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>io</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class IOSchedulers {

    @NotNull
    public static final IOSchedulers INSTANCE = new IOSchedulers();

    @NotNull
    private static final String TAG = "IOSchedulers";

    private IOSchedulers() {
    }

    @JvmStatic
    @NotNull
    public static final Scheduler io() {
        return io(0);
    }

    @JvmStatic
    @NotNull
    public static final Scheduler io(int priority) {
        Scheduler schedulerIo;
        try {
            if (PersonalSwitchManager.getSwitch(PersonalSwitchManager.RX_JAVA_IO_SCHEDULER_KEY)) {
                if (OKLog.D) {
                    OKLog.d(TAG, "get PersonalIOScheduler");
                }
                schedulerIo = PersonalIOScheduler.INSTANCE.getINSTANCE().setPriority(priority);
            } else {
                if (OKLog.D) {
                    OKLog.d(TAG, "get Schedulers");
                }
                schedulerIo = Schedulers.io();
            }
            Intrinsics.checkNotNull(schedulerIo);
            return schedulerIo;
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, "get Schedulers error", error2);
            }
            JdCrashReport.postCaughtException(new IllegalArgumentException("IOSchedulers io get error", error2));
            Scheduler schedulerIo2 = Schedulers.io();
            Intrinsics.checkNotNull(schedulerIo2);
            return schedulerIo2;
        }
    }
}
