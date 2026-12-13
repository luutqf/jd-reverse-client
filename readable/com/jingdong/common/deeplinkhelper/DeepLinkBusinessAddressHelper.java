package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.os.Bundle;
import com.jingdong.common.lbs.businessAddress.JDBusinessAddressSelectedListener;
import com.jingdong.common.lbs.businessAddress.JDUserCityAddressSelectedListener;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkBusinessAddressHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startBusinessAddressSelectForResult</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startBusinessMap</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startUserCityAddressSelect</code></td><td>4</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startBusinessAddressSelectForResult</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkBusinessAddressHelper {
    public static void startBusinessAddressSelectForResult(Activity activity, Bundle bundle, int index) {
    }

    public static void startBusinessMap(Activity activity, Bundle bundle, int index) {
    }

    public static void startUserCityAddressSelect(Activity activity, Bundle bundle, int index, JDUserCityAddressSelectedListener jDUserCityAddressSelectedListener) {
    }

    public static void startBusinessAddressSelectForResult(Activity activity, Bundle bundle, int index, JDBusinessAddressSelectedListener jDBusinessAddressSelectedListener) {
    }
}
