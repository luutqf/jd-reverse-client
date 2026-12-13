package com.jingdong.jdsdk.mta.param;

import android.view.View;
import androidx.annotation.Keep;
import java.lang.ref.WeakReference;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/param/TrafficMapParam.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`weakFlowMapView`、`flowMapPageId`、`viewHolderPos`、`flowMapSearchSource`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TrafficMapParam {
    public WeakReference<View> weakFlowMapView;
    public String flowMapPageId = "";
    public int viewHolderPos = -1;
    public String flowMapSearchSource = "";
}
