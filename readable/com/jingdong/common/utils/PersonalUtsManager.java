package com.jingdong.common.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.JDSharedPreferences;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.sdk.oklog.OKLog;
import java.net.URLEncoder;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 逆向注释：`com/jingdong/common/utils/PersonalUtsManager.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getUtsKey</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>readFromSp</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>writeToSp</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
class PersonalUtsManager {
    private static final int MAX_TIME_WAIT_LOCK = 2;
    private static final String SP_FILE_NAME = "jd_personal_sp";
    private static final String SP_KEY_PREFIX_PERSONAL_UTS = "personal_uts_";
    private static final String TAG = "PersonalUtsManager";
    private static volatile PersonalUtsManager instance;
    private volatile boolean hasReadFromSp;
    private final ReentrantReadWriteLock lock;
    private final Lock readLock;
    private volatile JDSharedPreferences sharedPreferences;
    private volatile String uts;
    private final Lock writeLock;

    private PersonalUtsManager() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.lock = reentrantReadWriteLock;
        this.readLock = reentrantReadWriteLock.readLock();
        this.writeLock = reentrantReadWriteLock.writeLock();
    }

    static PersonalUtsManager getInstance() {
        if (instance == null) {
            synchronized (PersonalUtsManager.class) {
                try {
                    if (instance == null) {
                        instance = new PersonalUtsManager();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    private JDSharedPreferences getSharedPreferences() {
        if (this.sharedPreferences == null) {
            synchronized (this) {
                try {
                    if (this.sharedPreferences == null) {
                        this.sharedPreferences = new JDSharedPreferences(JdSdk.getInstance().getApplicationContext(), SP_FILE_NAME, 0);
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return this.sharedPreferences;
    }

    private String getUtsKey(String text) {
        return SP_KEY_PREFIX_PERSONAL_UTS + Md5Encrypt.md5(text);
    }

    @NonNull
    private String readFromSp() {
        String string;
        String text = "";
        if (this.hasReadFromSp) {
            return this.uts == null ? "" : this.uts;
        }
        if (!LoginUserBase.hasLogin()) {
            return "";
        }
        String userPin = LoginUserBase.getUserPin();
        if (userPin != null && userPin.length() != 0) {
            try {
                string = getSharedPreferences().getString(getUtsKey(userPin), "");
            } catch (Exception error11) {
                if (OKLog.D) {
                    OKLog.d(TAG, error11);
                }
                string = null;
            }
            text = string != null ? string : "";
            this.hasReadFromSp = true;
        }
        return text;
    }

    private void writeToSp(@NonNull String text) {
        String userPin;
        if (!LoginUserBase.hasLogin() || (userPin = LoginUserBase.getUserPin()) == null || userPin.length() == 0) {
            return;
        }
        try {
            getSharedPreferences().edit().putString(getUtsKey(userPin), text).apply();
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d(TAG, error11);
            }
        }
    }

    String getUts() {
        try {
            if (!this.readLock.tryLock(2L, TimeUnit.SECONDS)) {
                return "";
            }
            try {
                if (this.uts == null || this.uts.length() == 0) {
                    this.uts = readFromSp();
                }
                return URLEncoder.encode(this.uts, "UTF-8");
            } finally {
                this.readLock.unlock();
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, error2);
            }
            return "";
        }
    }

    void removeUts() {
        try {
            if (this.writeLock.tryLock(2L, TimeUnit.SECONDS)) {
                try {
                    this.uts = "";
                    this.hasReadFromSp = false;
                } finally {
                    this.writeLock.unlock();
                }
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, error2);
            }
        }
    }

    void setUts(@Nullable String text) {
        try {
            if (this.writeLock.tryLock(2L, TimeUnit.SECONDS)) {
                if (text == null) {
                    text = "";
                }
                try {
                    this.uts = text;
                    writeToSp(text);
                } finally {
                    this.writeLock.unlock();
                }
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, error2);
            }
        }
    }
}
