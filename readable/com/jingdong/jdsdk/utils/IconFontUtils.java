package com.jingdong.jdsdk.utils;

import android.content.Context;
import com.jingdong.wireless.iconfont.IconDrawable;
import com.jingdong.wireless.iconfont.IconGradientDrawable;
import com.jingdong.wireless.iconfont.JDIconFontUtil;
import com.jingdong.wireless.iconfont.widget.IconImpl;
import java.io.File;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/IconFontUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`AIGC_PATH`、`AI_COMMON`、`PROMOTION_PATH`、`SEARCH_HOUR_PATH`、`SEARCH_PATH`、`ICON_FONT_AIGC`、`ICON_FONT_AI_COMMON`、`ICON_FONT_COMMON`、`ICON_FONT_PROMOTION`、`ICON_FONT_SEARCH`、`ICON_FONT_SEARCH_HOUR`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getIconDrawable</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getIconDrawableHasBg</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class IconFontUtils {
    public static final String AIGC_PATH;
    public static final String AI_COMMON;
    public static final String PROMOTION_PATH;
    public static final String SEARCH_HOUR_PATH;
    public static final String SEARCH_PATH;

    @Target({ElementType.PARAMETER})
    @Retention(RetentionPolicy.SOURCE)
    public @interface IconFontType {
        public static final String ICON_FONT_AIGC = "icon_font_aigc";
        public static final String ICON_FONT_AI_COMMON = "icon_font_ai_common";
        public static final String ICON_FONT_COMMON = "icon_font_common";
        public static final String ICON_FONT_PROMOTION = "icon_font_promotion";
        public static final String ICON_FONT_SEARCH = "icon_font_search";
        public static final String ICON_FONT_SEARCH_HOUR = "icon_font_search_hour";
    }

    static {
        String text = File.separator;
        SEARCH_PATH = "fonts".concat(text).concat("search.ttf");
        SEARCH_HOUR_PATH = "fonts".concat(text).concat("searchHour.ttf");
        PROMOTION_PATH = "fonts".concat(text).concat("promotion.ttf");
        AIGC_PATH = "fonts".concat(text).concat("jd_aigc_native_font.ttf");
        AI_COMMON = "fonts".concat(text).concat("ai_buy_common_font.ttf");
    }

    /* JADX WARN: switch over string: strings are not added: [[icon_font_common]] */
    public static IconDrawable getIconDrawable(Context context, String text, int index) {
        String text2 = JDIconFontUtil.COMMON_PATH;
        text.hashCode();
        switch (text) {
            case "icon_font_ai_common":
                text2 = AI_COMMON;
                break;
            case "icon_font_search":
                text2 = SEARCH_PATH;
                break;
            case "icon_font_search_hour":
                text2 = SEARCH_HOUR_PATH;
                break;
            case "icon_font_promotion":
                text2 = PROMOTION_PATH;
                break;
            case "icon_font_aigc":
                text2 = AIGC_PATH;
                break;
        }
        return new IconDrawable(context, new IconImpl("", context.getString(index)), text2);
    }

    /* JADX WARN: switch over string: strings are not added: [[icon_font_common]] */
    public static IconGradientDrawable getIconDrawableHasBg(Context context, String text, int index) {
        String text2 = JDIconFontUtil.COMMON_PATH;
        text.hashCode();
        switch (text) {
            case "icon_font_ai_common":
                text2 = AI_COMMON;
                break;
            case "icon_font_search":
                text2 = SEARCH_PATH;
                break;
            case "icon_font_search_hour":
                text2 = SEARCH_HOUR_PATH;
                break;
            case "icon_font_promotion":
                text2 = PROMOTION_PATH;
                break;
            case "icon_font_aigc":
                text2 = AIGC_PATH;
                break;
        }
        return new IconGradientDrawable(context, new IconImpl("", context.getString(index)), text2);
    }
}
