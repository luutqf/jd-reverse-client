package com.jingdong.common.utils;

import com.jd.framework.json.JDJSON;
import com.jingdong.common.entity.LbsAddrInfo;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.JDSharedPreferences;
import com.jingdong.sdk.oklog.OKLog;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 逆向注释：`com/jingdong/common/utils/LbsAddrManager.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getAddrInfo</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getSP</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>innerGetAddrInfo</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>updateAddrInfo</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class LbsAddrManager {
    private static final String KEY_ADDR = "global";
    private static final String SP_FILE_NAME = "jdLbsAddr";
    private static final String TAG = "LbsAddrManager";
    private static final AtomicBoolean addrChangeStatus = new AtomicBoolean(true);
    private static JDSharedPreferences jdSharedPreferences;
    private static LbsAddrInfo sLbsAddrInfoCache;

    public static LbsAddrInfo getAddrInfo() {
        AtomicBoolean atomicBoolean = addrChangeStatus;
        if (atomicBoolean.get()) {
            sLbsAddrInfoCache = innerGetAddrInfo();
            atomicBoolean.set(false);
        }
        return sLbsAddrInfoCache;
    }

    private static JDSharedPreferences getSP() {
        if (jdSharedPreferences == null) {
            synchronized (LbsAddrManager.class) {
                jdSharedPreferences = new JDSharedPreferences(JdSdk.getInstance().getApplicationContext(), SP_FILE_NAME, 0);
            }
        }
        return jdSharedPreferences;
    }

    private static LbsAddrInfo innerGetAddrInfo() {
        LbsAddrInfo lbsAddrInfo;
        try {
            lbsAddrInfo = (LbsAddrInfo) JDJSON.parseObject(getSP().getString("global", ""), LbsAddrInfo.class);
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.e(TAG, error2);
            }
            lbsAddrInfo = null;
        }
        if (lbsAddrInfo == null) {
            lbsAddrInfo = new LbsAddrInfo();
        }
        if (OKLog.D) {
            OKLog.d(TAG, "innerGetAddrInfo :" + lbsAddrInfo.toString());
        }
        return lbsAddrInfo;
    }

    public static boolean updateAddrInfo(LbsAddrInfo lbsAddrInfo) {
        if (lbsAddrInfo == null) {
            return false;
        }
        String string = lbsAddrInfo.toString(System.currentTimeMillis());
        if (OKLog.D) {
            OKLog.d(TAG, "updateLbsAddr:" + lbsAddrInfo);
        }
        getSP().edit().putString("global", string).apply();
        addrChangeStatus.set(true);
        return true;
    }
}
