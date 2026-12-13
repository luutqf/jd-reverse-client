package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.content.component.gallery.product.ProductGalleryAnimCtrlHolder;
import java.io.Serializable;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDInventoryTemplateEntity.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`code`、`data`、`msg`、`direct`、`price`、`xPercent`、`yPercent`、`articlePositionSkus`、`image`、`label`、`materialType`、`title`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDInventoryTemplateEntity implements Serializable {

    @SerializedName("code")
    @Expose
    public String code;

    @SerializedName("data")
    @Expose
    public MaterialBriefInfo data;

    @SerializedName("msg")
    @Expose
    public String msg;

    public static class ArticlePositionSku implements Serializable {

        @SerializedName(TNConstants.RES_TYPE_DIRECT)
        @Expose
        public String direct;

        @SerializedName("price")
        @Expose
        public String price;

        @SerializedName("xPercent")
        @Expose
        public String xPercent;

        @SerializedName("yPercent")
        @Expose
        public String yPercent;
    }

    public static class MaterialBriefInfo implements Serializable {

        @SerializedName("articlePositionSkus")
        @Expose
        public List<ArticlePositionSku> articlePositionSkus;

        @SerializedName("image")
        @Expose
        public String image;

        @SerializedName("label")
        @Expose
        public String label;

        @SerializedName(ProductGalleryAnimCtrlHolder.KEY_MATERIAL_TYPE)
        @Expose
        public String materialType;

        @SerializedName("title")
        @Expose
        public String title;
    }
}
