package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.jingdong.common.ui.JdAreaCodeSelectActivity;

/**
 * 逆向注释：`com/jingdong/common/utils/JDAreaCodeSelectUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`AREA_CODE`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>showAreaCodeSelectView</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>showAreaCodeSelectViewWithBundle</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startAreaCodeActivityForCallback</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startAreaCodeActivityForCallbackWithBundle</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDAreaCodeSelectUtil {
    public static final int AREA_CODE = 1315;

    public interface AreaCodeSelectListener {
        void onSelect(String text);
    }

    public static void showAreaCodeSelectView(Activity activity, AreaCodeSelectListener areaCodeSelectListener) {
        if (activity == null || areaCodeSelectListener == null) {
            return;
        }
        startAreaCodeActivityForCallback(activity, areaCodeSelectListener);
    }

    public static void showAreaCodeSelectViewWithBundle(Activity activity, AreaCodeSelectListener areaCodeSelectListener, Bundle bundle) {
        if (activity == null || areaCodeSelectListener == null) {
            return;
        }
        startAreaCodeActivityForCallbackWithBundle(activity, areaCodeSelectListener, bundle);
    }

    public static void startAreaCodeActivityForCallback(Activity activity, AreaCodeSelectListener areaCodeSelectListener) {
        AreaCodeSelectListenerParcel areaCodeSelectListenerParcel = new AreaCodeSelectListenerParcel(new AreaCodeSelectListenerBinder(areaCodeSelectListener));
        Intent intent = new Intent(activity, (Class<?>) JdAreaCodeSelectActivity.class);
        intent.putExtra("parcel", areaCodeSelectListenerParcel);
        activity.startActivityForResult(intent, 1315);
    }

    public static void startAreaCodeActivityForCallbackWithBundle(Activity activity, AreaCodeSelectListener areaCodeSelectListener, Bundle bundle) {
        AreaCodeSelectListenerParcel areaCodeSelectListenerParcel = new AreaCodeSelectListenerParcel(new AreaCodeSelectListenerBinder(areaCodeSelectListener));
        Intent intent = new Intent(activity, (Class<?>) JdAreaCodeSelectActivity.class);
        intent.putExtra("parcel", areaCodeSelectListenerParcel);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        activity.startActivityForResult(intent, 1315);
    }
}
