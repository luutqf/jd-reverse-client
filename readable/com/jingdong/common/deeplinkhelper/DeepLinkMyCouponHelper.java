package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.common.navutils.NavCenter;
import com.jingdong.common.navutils.NavUri;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkMyCouponHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isOpenNewCoupon</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startFetchListActivity</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startMyCouponActivity</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startMyCouponActivityForResult</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkMyCouponHelper {
    public static String isOpenNewCoupon() {
        return "https://rights.m.jd.com/index?tab=couponTab&rights_source=jbyhq";
    }

    public static void startFetchListActivity(Context context) {
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_MY_COUPON_FETCH_LIST_ACTIVITY, null);
    }

    public static void startMyCouponActivity(Context context, Bundle bundle) {
        if (!TextUtils.isEmpty(isOpenNewCoupon())) {
            DeepLinkMHelper.startWebActivity(context, isOpenNewCoupon());
        } else {
            NavCenter.from(context).putBundle(bundle).navTo(new NavUri().scheme("https").host("home.m.jd.com").path("/wallet/coupons.action").build());
        }
    }

    public static void startMyCouponActivityForResult(Context context, Bundle bundle, int index) {
        if (!TextUtils.isEmpty(isOpenNewCoupon())) {
            DeepLinkMHelper.startWebActivity(context, isOpenNewCoupon());
            return;
        }
        Uri uriBuild = new NavUri().scheme("https").host("home.m.jd.com").path("/wallet/coupons.action").build();
        NavCenter navCenterFrom = NavCenter.from(context);
        navCenterFrom.setRequestCode(index);
        navCenterFrom.putBundle(bundle).navTo(uriBuild);
    }
}
