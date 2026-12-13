package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.jdsdk.utils.URLParamMap;

/**
 * 逆向注释：`com/jingdong/common/utils/ICommon.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface ICommon {
    void backToHomePage(Context context);

    boolean checkSDKForPay();

    void doPay(Activity activity, String text);

    void forwardWebActivity(IMyActivity iMyActivity, String text);

    void forwardWebActivity(IMyActivity iMyActivity, String text, URLParamMap uRLParamMap);

    void forwardWebActivity(IMyActivity iMyActivity, String text, URLParamMap uRLParamMap, boolean flag);

    void forwardWebActivityForAction(Context context, String text, URLParamMap uRLParamMap);

    void goToShoppingCartPage(IMyActivity iMyActivity, boolean flag);

    void goToShoppingCartPageSingle(IMyActivity iMyActivity);

    void startActivityInFrame(Context context, Intent intent);

    void toClient(String text, String text2, String text3);
}
