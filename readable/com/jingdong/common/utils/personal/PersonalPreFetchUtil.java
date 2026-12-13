package com.jingdong.common.utils.personal;

import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.utils.PersonalInfoManager;
import com.jingdong.common.utils.personal.platform.impl.JDPersonalPlatformHttpProxy;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/PersonalPreFetchUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>preFetch</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PersonalPreFetchUtil {
    private static final String TAG = "PersonalPreFetchUtil";

    public static void preFetch() {
        if (PersonalXTimeUtil.isXTime()) {
            if (OKLog.D) {
                OKLog.d(TAG, "xTime 活动期间 APP 启动流程-我京接口请求冻结成功");
                return;
            }
            return;
        }
        try {
            JDPersonalPlatformConfigUtils.getPersonInfoBusinessInfo(new JDPersonalPlatformHttpProxy("1"), (PersonInfoBusinessCallback) null);
            if (OKLog.D) {
                OKLog.d(TAG, "APP 启动流程-我京 personInfoBusiness 接口请求");
            }
        } catch (Throwable unused) {
        }
        try {
            if (LoginUserBase.hasLogin()) {
                PersonalInfoManager.requestPersonalInfo(HttpGroupUtils.getHttpGroupaAsynPool(), null, 1, 1, false, true);
                if (OKLog.D) {
                    OKLog.d(TAG, "APP 启动流程-我京 newUserInfo 接口请求");
                }
            }
        } catch (Throwable unused2) {
        }
    }
}
