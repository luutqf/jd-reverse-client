package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.os.Bundle;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkLocationAddressHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startLocationAddressActivity</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startLocationAddressActivity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startLocationAddressActivity</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkLocationAddressHelper {
    public static void startLocationAddressActivity(Activity activity) {
        DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host("location_address_activity").toString(), (Bundle) null, 100);
    }

    public static void startLocationAddressActivity(Activity activity, int index) {
        DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host("location_address_activity").toString(), (Bundle) null, index);
    }

    public static void startLocationAddressActivity(Activity activity, int index, Bundle bundle) {
        DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host("location_address_activity").toString(), bundle, index);
    }
}
