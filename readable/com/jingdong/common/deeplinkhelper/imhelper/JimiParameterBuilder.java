package com.jingdong.common.deeplinkhelper.imhelper;

import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.common.login.LoginUserBase;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/JimiParameterBuilder.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ACTION_BROADCAST_START_PLUGIN_JIMI`、`SOURCE_MOBILE`、`SOURCE_MOBILE_IM`、`SOURCE_MOBILE_IM_ABSENT`、`SOURCE_MOBILE_KANJIA`、`SOURCE_MOBILE_PRODUCT`。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>convertFromWebParameter</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>generateWithPin</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>addAction</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>addSkuID</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>addSource</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>addVenderID</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getAllParameters</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JimiParameterBuilder {
    public static final String ACTION_BROADCAST_START_PLUGIN_JIMI = "com.jd.start.jd.plugin.jimi";
    public static final String SOURCE_MOBILE = "app";
    public static final String SOURCE_MOBILE_IM = "app_im";
    public static final String SOURCE_MOBILE_IM_ABSENT = "app_im_absent";
    public static final String SOURCE_MOBILE_KANJIA = "jdapp_product_kanjia";
    public static final String SOURCE_MOBILE_PRODUCT = "app_product";
    private String mAction;
    private String mPin;
    private String mSkuID;
    private String mSource;
    private String mVenderID;

    private JimiParameterBuilder(String text2) {
        this.mPin = text2;
    }

    public static JimiParameterBuilder convertFromWebParameter(Bundle bundle) {
        JimiParameterBuilder jimiParameterBuilderGenerateWithPin = generateWithPin();
        if (jimiParameterBuilderGenerateWithPin == null) {
            return null;
        }
        if (bundle == null) {
            return jimiParameterBuilderGenerateWithPin;
        }
        jimiParameterBuilderGenerateWithPin.addAction(bundle.getString("action"));
        jimiParameterBuilderGenerateWithPin.addSource(bundle.getString("source"));
        jimiParameterBuilderGenerateWithPin.addSkuID(bundle.getString("sku"));
        jimiParameterBuilderGenerateWithPin.addVenderID(bundle.getString("venderID"));
        return jimiParameterBuilderGenerateWithPin;
    }

    public static JimiParameterBuilder generateWithPin() {
        String loginUserName = LoginUserBase.getLoginUserName();
        if (TextUtils.isEmpty(loginUserName)) {
            return null;
        }
        return new JimiParameterBuilder(loginUserName);
    }

    public JimiParameterBuilder addAction(String text2) {
        this.mAction = text2;
        return this;
    }

    public JimiParameterBuilder addSkuID(String text2) {
        this.mSkuID = text2;
        return this;
    }

    public JimiParameterBuilder addSource(String text2) {
        this.mSource = text2;
        return this;
    }

    public JimiParameterBuilder addVenderID(String text2) {
        this.mVenderID = text2;
        return this;
    }

    public Bundle getAllParameters() {
        Bundle bundle = new Bundle();
        String text2 = this.mAction;
        if (text2 != null) {
            bundle.putString("action", text2);
        }
        String text22 = this.mSource;
        if (text22 != null) {
            bundle.putString("source", text22);
        }
        String text3 = this.mPin;
        if (text3 != null) {
            bundle.putString("pin", text3);
        }
        String text4 = this.mSkuID;
        if (text4 != null) {
            bundle.putString("sku", text4);
        }
        String text5 = this.mVenderID;
        if (text5 != null) {
            bundle.putString("venderID", text5);
        }
        return bundle;
    }

    public String toString() {
        return "action=" + this.mAction + ", source=" + this.mSource + ", pin=" + this.mPin + ", skuID=" + this.mSkuID + ", venderID=" + this.mVenderID;
    }
}
