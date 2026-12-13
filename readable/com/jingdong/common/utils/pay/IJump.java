package com.jingdong.common.utils.pay;

import android.app.Activity;
import android.os.Bundle;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.utils.CommonBase;

/**
 * 逆向注释：`com/jingdong/common/utils/pay/IJump.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IJump {
    void doPayFinishForward(String text, CommonBase.BrowserCashierUrlListener browserCashierUrlListener);

    void doPayFinishForward(String text, CommonBase.BrowserNewUrlListener browserNewUrlListener);

    @Deprecated
    void getJumpToken(Activity activity, Bundle bundle, CommonBase.BrowserNewUrlListener browserNewUrlListener);

    @Deprecated
    void jumpToHomeActivity(Activity activity, Bundle bundle);

    void jumpToInterfaceActivity(Activity activity, Bundle bundle);

    void jumpToOrderListActivity(Activity activity, Bundle bundle);

    void jumpToWebActivity(BaseActivity baseActivity, Bundle bundle);

    void reDoJDPay(Activity activity);

    void reDoUnionPay(Activity activity);

    void unionAndWeiXinPay(Activity activity, Bundle bundle, CommonBase.ProgresslListener progresslListener);
}
