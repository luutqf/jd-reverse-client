package com.jingdong.common.utils.pre.utils;

import com.jingdong.sdk.jdcrashreport.JdCrashReport;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/pre/utils/PreReadWriteLockUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`LOCK_TIME_OUT`、`TAG`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getReentrantReadWriteLock</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>doRead</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>doWrite</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PreReadWriteLockUtil {
    public static final long LOCK_TIME_OUT = 2;

    @NotNull
    public static final String TAG = "ReadWriteLockUtil";

    /* JADX INFO: renamed from: reentrantReadWriteLock$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reentrantReadWriteLock = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.pre.utils.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PreReadWriteLockUtil.reentrantReadWriteLock_delegate$lambda$0();
        }
    });

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/jingdong/common/utils/pre/utils/PreReadWriteLockUtil$CallbackReadLock;", "", "doRead", "", "onException", "e", "", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CallbackReadLock {
        void doRead();

        void onException(@NotNull Throwable error11);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/jingdong/common/utils/pre/utils/PreReadWriteLockUtil$CallbackWriteLock;", "", "doWrite", "", "onException", "e", "", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CallbackWriteLock {
        void doWrite();

        void onException(@NotNull Throwable error11);
    }

    private final ReentrantReadWriteLock getReentrantReadWriteLock() {
        return (ReentrantReadWriteLock) this.reentrantReadWriteLock.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReentrantReadWriteLock reentrantReadWriteLock_delegate$lambda$0() {
        return new ReentrantReadWriteLock();
    }

    public final void doRead(@Nullable CallbackReadLock callbackRead) {
        ReentrantReadWriteLock.ReadLock lock;
        try {
            if (getReentrantReadWriteLock().readLock().tryLock(2L, TimeUnit.SECONDS)) {
                if (callbackRead != null) {
                    try {
                        callbackRead.doRead();
                    } catch (Throwable error2) {
                        try {
                            if (OKLog.D) {
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                String text = String.format("ReadWriteLockUtil doRead get error1: %s", Arrays.copyOf(new Object[]{error2}, 1));
                                Intrinsics.checkNotNullExpressionValue(text, "format(...)");
                                OKLog.d(TAG, text);
                            }
                            callbackRead.onException(error2);
                            JdCrashReport.postCaughtException(new IllegalArgumentException("ReadWriteLockUtil doRead error1:", error2));
                            lock = getReentrantReadWriteLock().readLock();
                        } catch (Throwable error3) {
                            getReentrantReadWriteLock().readLock().unlock();
                            throw error3;
                        }
                    }
                }
                lock = getReentrantReadWriteLock().readLock();
                lock.unlock();
            }
        } catch (Throwable error4) {
            if (OKLog.D) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String text2 = String.format("ReadWriteLockUtil doRead get error2: %s", Arrays.copyOf(new Object[]{error4}, 1));
                Intrinsics.checkNotNullExpressionValue(text2, "format(...)");
                OKLog.d(TAG, text2);
            }
            if (callbackRead != null) {
                callbackRead.onException(error4);
            }
            JdCrashReport.postCaughtException(new IllegalArgumentException("ReadWriteLockUtil doRead error2:", error4));
        }
    }

    public final void doWrite(@Nullable CallbackWriteLock callbackWrite) {
        ReentrantReadWriteLock.WriteLock writeLock;
        try {
            if (getReentrantReadWriteLock().writeLock().tryLock(2L, TimeUnit.SECONDS)) {
                if (callbackWrite != null) {
                    try {
                        callbackWrite.doWrite();
                    } catch (Throwable error2) {
                        try {
                            if (OKLog.D) {
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                String text = String.format("ReadWriteLockUtil doWrite get error: %s1", Arrays.copyOf(new Object[]{error2}, 1));
                                Intrinsics.checkNotNullExpressionValue(text, "format(...)");
                                OKLog.d(TAG, text);
                            }
                            callbackWrite.onException(error2);
                            JdCrashReport.postCaughtException(new IllegalArgumentException("ReadWriteLockUtil doWrite error1:", error2));
                            writeLock = getReentrantReadWriteLock().writeLock();
                        } catch (Throwable error3) {
                            getReentrantReadWriteLock().writeLock().unlock();
                            throw error3;
                        }
                    }
                }
                writeLock = getReentrantReadWriteLock().writeLock();
                writeLock.unlock();
            }
        } catch (Throwable error4) {
            if (OKLog.D) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String text2 = String.format("ReadWriteLockUtil doWrite get error: %s2", Arrays.copyOf(new Object[]{error4}, 1));
                Intrinsics.checkNotNullExpressionValue(text2, "format(...)");
                OKLog.d(TAG, text2);
            }
            if (callbackWrite != null) {
                callbackWrite.onException(error4);
            }
            JdCrashReport.postCaughtException(new IllegalArgumentException("ReadWriteLockUtil doWrite error2:", error4));
        }
    }
}
