package com.jingdong.jdsdk.constant;

import android.content.Context;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.jdsdk.mta.JDMtaUtils;

/**
 * 逆向注释：`com/jingdong/jdsdk/constant/CartMtaConstant.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_FUNCTION_ID`、`KEY_TRACE_ID`、`SHOPCART_ADDFAILEXPO`、`SHOPCART_ADDSUCCESSEXPO`、`SHOPCART_FULLPOPUPCLEAN`、`SHOPCART_FULLPOPUPEXPO`、`SHOPCART_FULLPOPUPISEE`、`SHOPCART_GANGED_CARTADD`、`SHOPCART_GANGED_CARTADD_EXPO`、`SHOPCART_GANGED_CART_ABNORMAL_EXPO`、`SHOPCART_GANGED_CART_CARTRENDER_EXPO`、`SHOPCART_LABLEPRODUCTEXPO`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>sendMtaSysData</code></td><td>5</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CartMtaConstant {
    public static final String KEY_FUNCTION_ID = "functionId";
    public static final String KEY_TRACE_ID = "traceID";
    public static final String SHOPCART_ADDFAILEXPO = "Shopcart_AddFailExpo";
    public static final String SHOPCART_ADDSUCCESSEXPO = "Shopcart_AddSuccessExpo";
    public static final String SHOPCART_FULLPOPUPCLEAN = "Shopcart_FullPopupClean";
    public static final String SHOPCART_FULLPOPUPEXPO = "Shopcart_FullPopupExpo";
    public static final String SHOPCART_FULLPOPUPISEE = "Shopcart_FullPopupIsee";
    public static final String SHOPCART_GANGED_CARTADD = "Shopcart_Ganged_CartAdd";
    public static final String SHOPCART_GANGED_CARTADD_EXPO = "Shopcart_Ganged_CartAddExpo";
    public static final String SHOPCART_GANGED_CART_ABNORMAL_EXPO = "Shopcart_Ganged_AbnormalExpo";
    public static final String SHOPCART_GANGED_CART_CARTRENDER_EXPO = "Shopart_Ganged_CartRenderExpo";
    public static final String SHOPCART_LABLEPRODUCTEXPO = "Shopcart_LableProductExpo";
    public static final String SHOPCART_PLUSCARTABEXPO = "Shopcart_PlusCartABExpo";
    public static final String SHOPCART_PLUSEXPANDEXPO = "Shopcart_PlusExpandExpo";

    public static void sendMtaSysData(Context context, String text, String text2, Object obj, JDJSONObject jDJSONObject) {
        String name = "";
        String string = jDJSONObject != null ? jDJSONObject.toString() : "";
        if (obj != null) {
            name = obj instanceof String ? (String) obj : obj.getClass().getName();
        }
        JDMtaUtils.sendSysData(context, text, "", text2, name, "", string, "", "", "", null, null);
    }
}
