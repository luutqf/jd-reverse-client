package com.jingdong.common.utils;

import android.content.Context;
import android.content.Intent;
import com.jd.lib.un.utils.UnAndroidUtils;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.frame.IMainActivity;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/MainFrameUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>goToMainFrameActivity</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MainFrameUtil {
    private static final String TAG = "CommonBase";

    public static IMainActivity goToMainFrameActivity(Context context) {
        Intent mainFrameActivityIntent = DexAsyncUtil.getMainFrameActivityIntent(context);
        IMainActivity mainFrameActivity = BaseFrameUtil.getInstance().getMainFrameActivity();
        boolean flag = OKLog.D;
        if (mainFrameActivity != null) {
            if (flag) {
                OKLog.d(TAG, "Commutils goToMainFrameActivity() -->> run");
            }
            if (mainFrameActivity.isMainStop() || UnAndroidUtils.mateXEasyClient(context)) {
            }
            return mainFrameActivity;
        }
        if (flag) {
            OKLog.d(TAG, "Commutils goToMainFrameActivity() -->> not run");
        }
        mainFrameActivityIntent.addFlags(268435456);
        context.startActivity(mainFrameActivityIntent);
        return mainFrameActivity;
    }
}
