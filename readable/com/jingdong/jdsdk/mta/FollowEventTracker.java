package com.jingdong.jdsdk.mta;

import android.content.Context;
import android.text.TextUtils;
import com.jd.lib.productdetail.core.engine.ProductDetailEngine;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.jdsdk.JdSdk;
import com.wangyin.payment.jdpaysdk.util.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/f.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`arrayListField2`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>Base64Codec</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FollowEventTracker {

    /* JADX INFO: renamed from: Base64Codec, reason: collision with root package name */
    public static final ArrayList<String> arrayListField2 = new ArrayList<>(Arrays.asList("followShop", "userFollow", "jx_app", "followAuthorV908", "discoveryFollow", "addFavorite", "getContentStoreInfo", "cartAdd", Constants.QUICK_PAY_PLACE_ORDER_METHOD_NAME, ProductDetailEngine.FUNCTION_ID, "currentOrder"));

    /* JADX WARN: Code duplicated, block: B:47:0x00ab  */
    /* JADX WARN: Failed to restore switch over string. Please report as Base64Codec decompilation issue */
    public static void Base64Codec(String text2, String text22, String text3) {
        byte b11;
        Context applicationContext;
        String text4;
        String text5;
        String text6;
        String text7;
        String text8;
        String text9;
        String text10;
        if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "netListenEnable", "enable")) && !TextUtils.isEmpty(text2)) {
            try {
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(text22)) {
                    map.put("ma_request", text22);
                }
                if (!TextUtils.isEmpty(text3)) {
                    map.put("ma_reponse", text3);
                }
                switch (text2.hashCode()) {
                    case -2027075001:
                        if (!text2.equals("followShop")) {
                            b11 = -1;
                        } else {
                            b11 = 0;
                        }
                        break;
                    case -1963408340:
                        if (!text2.equals("getContentStoreInfo")) {
                            b11 = -1;
                        } else {
                            b11 = 5;
                        }
                        break;
                    case 38708758:
                        if (!text2.equals(Constants.QUICK_PAY_PLACE_ORDER_METHOD_NAME)) {
                            b11 = -1;
                        } else {
                            b11 = 7;
                        }
                        break;
                    case 76510557:
                        if (!text2.equals("addFavorite")) {
                            b11 = -1;
                        } else {
                            b11 = 4;
                        }
                        break;
                    case 91154781:
                        if (!text2.equals(ProductDetailEngine.FUNCTION_ID)) {
                            b11 = -1;
                        } else {
                            b11 = 8;
                        }
                        break;
                    case 554381665:
                        if (!text2.equals("cartAdd")) {
                            b11 = -1;
                        } else {
                            b11 = 6;
                        }
                        break;
                    case 1159309697:
                        if (!text2.equals("discoveryFollow")) {
                            b11 = -1;
                        } else {
                            b11 = 3;
                        }
                        break;
                    case 1215156060:
                        if (!text2.equals("userFollow")) {
                            b11 = -1;
                        } else {
                            b11 = 1;
                        }
                        break;
                    case 1454071125:
                        if (!text2.equals("currentOrder")) {
                            b11 = -1;
                        } else {
                            b11 = 9;
                        }
                        break;
                    case 1757693575:
                        if (!text2.equals("followAuthorV908")) {
                            b11 = -1;
                        } else {
                            b11 = 2;
                        }
                        break;
                    default:
                        b11 = -1;
                        break;
                }
                switch (b11) {
                    case 0:
                        applicationContext = JdSdk.getInstance().getApplicationContext();
                        text4 = "sys_followShop";
                        text5 = "";
                        text6 = "";
                        text7 = "";
                        text8 = "";
                        text9 = "";
                        text10 = "";
                        break;
                    case 1:
                        applicationContext = JdSdk.getInstance().getApplicationContext();
                        text4 = "sys_userFollow";
                        text5 = "";
                        text6 = "";
                        text7 = "";
                        text8 = "";
                        text9 = "";
                        text10 = "";
                        break;
                    case 2:
                        applicationContext = JdSdk.getInstance().getApplicationContext();
                        text4 = "sys_followAuthorV908";
                        text5 = "";
                        text6 = "";
                        text7 = "";
                        text8 = "";
                        text9 = "";
                        text10 = "";
                        break;
                    case 3:
                        applicationContext = JdSdk.getInstance().getApplicationContext();
                        text4 = "sys_discoveryFollow";
                        text5 = "";
                        text6 = "";
                        text7 = "";
                        text8 = "";
                        text9 = "";
                        text10 = "";
                        break;
                    case 4:
                        applicationContext = JdSdk.getInstance().getApplicationContext();
                        text4 = "sys_addFavorite";
                        text5 = "";
                        text6 = "";
                        text7 = "";
                        text8 = "";
                        text9 = "";
                        text10 = "";
                        break;
                    case 5:
                        applicationContext = JdSdk.getInstance().getApplicationContext();
                        text4 = "sys_getContentStoreInfo";
                        text5 = "";
                        text6 = "";
                        text7 = "";
                        text8 = "";
                        text9 = "";
                        text10 = "";
                        break;
                    case 6:
                        applicationContext = JdSdk.getInstance().getApplicationContext();
                        text4 = "sys_cartAdd";
                        text5 = "";
                        text6 = "";
                        text7 = "";
                        text8 = "";
                        text9 = "";
                        text10 = "";
                        break;
                    case 7:
                        applicationContext = JdSdk.getInstance().getApplicationContext();
                        text4 = "sys_submitOrder";
                        text5 = "";
                        text6 = "";
                        text7 = "";
                        text8 = "";
                        text9 = "";
                        text10 = "";
                        break;
                    case 8:
                    default:
                        return;
                    case 9:
                        applicationContext = JdSdk.getInstance().getApplicationContext();
                        text4 = "sys_currentOrder";
                        text5 = "";
                        text6 = "";
                        text7 = "";
                        text8 = "";
                        text9 = "";
                        text10 = "";
                        break;
                }
                JDMtaUtils.sendExposureDataWithExt(applicationContext, text4, text5, text6, text7, text8, text9, text10, "", map);
            } catch (Throwable unused) {
            }
        }
    }
}
