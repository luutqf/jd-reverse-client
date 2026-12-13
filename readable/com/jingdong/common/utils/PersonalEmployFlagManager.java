package com.jingdong.common.utils;

import com.jingdong.cleanmvp.common.BaseListConstans;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.utils.monitor.core.CoreMonitorHelper;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.JDSharedPreferences;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.jdsdk.utils.ResolveException;
import java.net.URLEncoder;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/PersonalEmployFlagManager.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getEmployFlag</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getEmployFlagKey</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>reset</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setEmployFlag</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalEmployFlagManager {

    @NotNull
    private static final String DEFAULT_SUFFIX = "unknow";
    private static final long MAX_TIME_WAIT_LOCK = 2;

    @NotNull
    private static final String SP_FILE_NAME = "jd_personal_sp";

    @NotNull
    private static final String SP_KEY_PREFIX_PERSONAL_EMPLOY_FLAG = "personal_employ_flag_";

    @Nullable
    private static String employFlag;

    @NotNull
    private static final ReentrantReadWriteLock lock;

    @NotNull
    private static final Lock readLock;

    @NotNull
    private static final Lock writeLock;

    @NotNull
    public static final PersonalEmployFlagManager INSTANCE = new PersonalEmployFlagManager();

    /* JADX INFO: renamed from: sharedPreferences$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy sharedPreferences = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.jingdong.common.utils.y
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PersonalEmployFlagManager.sharedPreferences_delegate$lambda$0();
        }
    });

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        lock = reentrantReadWriteLock;
        ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(lock2, "readLock(...)");
        readLock = lock2;
        ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock2, "writeLock(...)");
        writeLock = writeLock2;
    }

    private PersonalEmployFlagManager() {
    }

    @JvmStatic
    @Nullable
    public static final String getEmployFlag() {
        try {
            if (readLock.tryLock(2L, TimeUnit.SECONDS)) {
                try {
                    if (employFlag == null) {
                        PersonalEmployFlagManager personalEmployFlagManager = INSTANCE;
                        employFlag = personalEmployFlagManager.getSharedPreferences().getString(personalEmployFlagManager.getEmployFlagKey(), "");
                    }
                    return URLEncoder.encode(employFlag, "UTF-8");
                } finally {
                    readLock.unlock();
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    private final String getEmployFlagKey() {
        try {
            return SP_KEY_PREFIX_PERSONAL_EMPLOY_FLAG + Md5Encrypt.md5(LoginUserBase.getUserPin());
        } catch (Throwable error2) {
            CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "personal_employ_flag_md5_error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
            return "personal_employ_flag_unknow";
        }
    }

    private final JDSharedPreferences getSharedPreferences() {
        return (JDSharedPreferences) sharedPreferences.getValue();
    }

    @JvmStatic
    public static final void reset() {
        employFlag = null;
        PersonalEmployFlagManager personalEmployFlagManager = INSTANCE;
        personalEmployFlagManager.getSharedPreferences().edit().remove(personalEmployFlagManager.getEmployFlagKey()).apply();
    }

    @JvmStatic
    public static final void setEmployFlag(@Nullable String value) {
        try {
            if (writeLock.tryLock(2L, TimeUnit.SECONDS)) {
                if (value != null) {
                    try {
                        if (value.length() <= 0) {
                            value = null;
                        }
                        if (value != null) {
                            employFlag = value;
                            PersonalEmployFlagManager personalEmployFlagManager = INSTANCE;
                            personalEmployFlagManager.getSharedPreferences().edit().putString(personalEmployFlagManager.getEmployFlagKey(), value).apply();
                            Unit unit = Unit.INSTANCE;
                        }
                    } finally {
                        writeLock.unlock();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JDSharedPreferences sharedPreferences_delegate$lambda$0() {
        return new JDSharedPreferences(JdSdk.getInstance().getApplicationContext(), SP_FILE_NAME, 0);
    }
}
