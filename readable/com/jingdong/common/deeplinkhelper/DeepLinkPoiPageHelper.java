package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jd.framework.json.JDJSONObject;
import com.jd.poi.microapp.obf.flag1;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.cart.taro.CartTaroUtils;
import com.jingdong.common.jump.OpenAppJumpController;
import com.jingdong.jdsdk.constant.PDConstant;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkPoiPageHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startPoiPage</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkPoiPageHelper implements PDConstant {
    private static final String DEFAULT_TARO_ID = "poi_p_index";
    private static final String DEFAULT_TARO_MODULE_NAME = "poi_poi";
    private static final String DEFAULT_TARO_PAGE_CODE = "poi_poi";

    public static void startPoiPage(Context context, Bundle bundle) {
        String string;
        if (bundle == null) {
            string = null;
        } else {
            try {
                string = bundle.getString("params");
            } catch (Exception error11) {
                new BUNDLEREFERProvider().n(error11.getMessage() == null ? "" : error11.getMessage());
                return;
            }
        }
        if (string == null) {
            string = TNConstants.EMPTY_JSON_STR;
        }
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("category", (Object) "jump");
        jDJSONObject.put("des", (Object) "taro");
        jDJSONObject.put("taroId", (Object) DEFAULT_TARO_ID);
        jDJSONObject.put("taroPageCode", (Object) "poi_poi");
        jDJSONObject.put("taroModuleName", (Object) "poi_poi");
        jDJSONObject.put("params", (Object) string);
        jDJSONObject.put(CartTaroUtils.TARO_INIT_PROPS, (Object) string);
        OpenAppJumpController.dispatchJumpRequestInAppByJson(context, jDJSONObject.toJSONString());
    }
}
