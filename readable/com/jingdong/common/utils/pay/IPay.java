package com.jingdong.common.utils.pay;

import android.app.Activity;
import android.os.Bundle;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.utils.CommonBase;

/**
 * 逆向注释：`com/jingdong/common/utils/pay/IPay.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IPay {
    void doPay(Activity activity, JDJSONObject jDJSONObject, PayCallbackListener payCallbackListener);

    void doPayFinishForward(String text, CommonBase.BrowserCashierUrlListener browserCashierUrlListener);

    void doPayFinishForward(String text, CommonBase.BrowserNewUrlListener browserNewUrlListener);

    void doPayWithWebURL(Activity activity, String text, String text2);

    void showSuccessPage(Activity activity, Bundle bundle, String text, String text2);
}
