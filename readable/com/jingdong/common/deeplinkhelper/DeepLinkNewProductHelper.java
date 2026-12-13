package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.common.jump.JumpUtil;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkNewProductHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>jumpH5Np</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startNewProductActivity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startNewProductCoreActivity</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startNewProductDropActivity</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startNewProductHomeTabActivity</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startNewProductInfoActivity</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startNewProductPageActivity</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startNewProductRNActivity</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startNewProductTendencyActivity</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startReportDetailActivity</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>startReportListActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkNewProductHelper {
    private static final String SWITCH_KEY_CLOSE_NEW_PRODUCT_PAGE_PRELOAD = "npCloseNewProductPagePreload";
    private static final String h5NpUrl = "https://pro.m.jd.com/mall/active/3ejBfFZtaQMQ4RYpBxHekmm9vyrs/index.html?hybrid_err_view=1&jwebprog=0&babelChannel=ttt36";

    private static void jumpH5Np(Context context, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("url", h5NpUrl);
        JumpUtil.execJumpByDes("m", context, bundle);
    }

    public static void startNewProductActivity(Context context, Bundle bundle) {
        jumpH5Np(context, bundle);
    }

    public static void startNewProductCoreActivity(Context context, Bundle bundle) {
        jumpH5Np(context, bundle);
    }

    public static void startNewProductDropActivity(Context context, Bundle bundle) {
        jumpH5Np(context, bundle);
    }

    public static void startNewProductHomeTabActivity(Context context, Bundle bundle) {
        jumpH5Np(context, bundle);
    }

    public static void startNewProductInfoActivity(Context context, Bundle bundle) {
        jumpH5Np(context, bundle);
    }

    public static void startNewProductPageActivity(Context context, Bundle bundle) {
        jumpH5Np(context, bundle);
    }

    public static void startNewProductRNActivity(Context context, Bundle bundle) {
        jumpH5Np(context, bundle);
    }

    public static void startNewProductTendencyActivity(Context context, Bundle bundle) {
        jumpH5Np(context, bundle);
    }

    public static void startReportDetailActivity(Context context, Bundle bundle) {
        jumpH5Np(context, bundle);
    }

    public static void startReportListActivity(Context context, Bundle bundle) {
        jumpH5Np(context, bundle);
    }
}
