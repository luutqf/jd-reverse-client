package com.jingdong.common.utils;

import com.jingdong.common.login.LoginUserBase;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.sdk.oklog.OKLog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * 逆向注释：`com/jingdong/common/utils/NpsTimeUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`FUNCTION_FLOAT_CJH`、`FUNCTION_FLOAT_NPS`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCurrentLongTime</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getNpsCloseTime</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>judgeShowNps</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>putJdNpsCloseTime</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>updatedNpsCloseTime</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class NpsTimeUtil {
    public static final String FUNCTION_FLOAT_CJH = "floatCJH";
    public static final String FUNCTION_FLOAT_NPS = "floatNPS";
    private static final String JD_NPS_CLOSE_TIME_FLAG = "personal_nps_close_time_flag";
    private static final String TAG = "NpsTimeUtil";

    public static long getCurrentLongTime() {
        try {
            return Long.parseLong(new SimpleDateFormat("yyyyMMdd", Locale.CHINA).format(new Date(System.currentTimeMillis())));
        } catch (Exception error11) {
            if (!OKLog.D) {
                return 0L;
            }
            OKLog.d(TAG, "getCurrentLongTime Exception" + error11);
            return 0L;
        }
    }

    public static long getNpsCloseTime(String text2) {
        updatedNpsCloseTime(text2);
        return CommonBase.getJdSharedPreferences().getLong(JD_NPS_CLOSE_TIME_FLAG + text2 + Md5Encrypt.md5(LoginUserBase.getUserPin()), 0L);
    }

    public static boolean judgeShowNps(String text2) {
        try {
            return getCurrentLongTime() > getNpsCloseTime(text2);
        } catch (Exception error11) {
            if (!OKLog.D) {
                return false;
            }
            OKLog.d(TAG, "JudgeShowNps Exception" + error11);
            return false;
        }
    }

    public static void putJdNpsCloseTime(String text2) {
        updatedNpsCloseTime(text2);
        CommonBase.getJdSharedPreferences().edit().putLong(JD_NPS_CLOSE_TIME_FLAG + text2 + Md5Encrypt.md5(LoginUserBase.getUserPin()), getCurrentLongTime()).apply();
    }

    public static void updatedNpsCloseTime(String text2) {
        try {
            String text22 = JD_NPS_CLOSE_TIME_FLAG + text2 + Md5Encrypt.md5(LoginUserBase.getUserPin());
            String text3 = JD_NPS_CLOSE_TIME_FLAG + Md5Encrypt.md5(LoginUserBase.getUserPin());
            if (!CommonBase.getJdSharedPreferences().contains(text22) && CommonBase.getJdSharedPreferences().contains(text3)) {
                CommonBase.getJdSharedPreferences().edit().putLong(text22, CommonBase.getJdSharedPreferences().getLong(text3, 0L)).apply();
                CommonBase.getJdSharedPreferences().edit().remove(text3).apply();
            }
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.d(TAG, String.format("updatedNpsCloseTime error:%s", error11));
            }
        }
    }
}
