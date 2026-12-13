package com.jingdong.jdsdk.network.dependency;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.jingdong.common.utils.JDGetWayQueueTools;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/ICustomUIComponent.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface ICustomUIComponent {
    Dialog createJdDialogNewStyle(Context context, JDGetWayQueueTools.JdDialogParam jdDialogParam, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener);

    Dialog createJdDialogWithStyleTimer(Context context, String text, String text2, int index, View.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener);

    Dialog createJdDialogWithStyleTimer(Context context, String text, String text2, String text3, int index, String text4, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener);

    View createProgressBar();

    void releaseResource(View view);

    void startTimeCountNew(Dialog dialog);

    void updateCountDown(Dialog dialog, int index);

    @Deprecated
    void updateTick(Dialog dialog, long value);
}
