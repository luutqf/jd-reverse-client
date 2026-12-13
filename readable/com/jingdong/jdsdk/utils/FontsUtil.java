package com.jingdong.jdsdk.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/FontsUtil.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_LANG_ZHENG_TI_2_LITE_BOLD`、`KEY_MULTI_BOLD`、`KEY_MULTI_BOLD_V2`、`KEY_MULTI_BOLD_V2_3`、`KEY_MULTI_HEAVY_V2`、`KEY_MULTI_HEAVY_V2_3`、`KEY_MULTI_LIGHT`、`KEY_MULTI_LIGHT_V2`、`KEY_MULTI_LIGHT_V2_3`、`KEY_MULTI_REGULAR`、`KEY_MULTI_REGULAR_V2`、`KEY_MULTI_REGULAR_V2_3`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>changeTextFont</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>changeTextFontV2</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>changeTextLangZhengFont</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getTypeFace</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getTypeFaceV2</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isJdFont</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>changeTextFont</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>changeTextFontV2</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getTypeFace</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getTypeFaceV2</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FontsUtil {
    public static final String KEY_LANG_ZHENG_TI_2_LITE_BOLD = "jingdonglangzhengti2lite_Bold";
    public static final String KEY_MULTI_BOLD = "bold";
    public static final String KEY_MULTI_BOLD_V2 = "boldV2";
    public static final String KEY_MULTI_BOLD_V2_3 = "boldV2.3";
    public static final String KEY_MULTI_HEAVY_V2 = "heavyV2";
    public static final String KEY_MULTI_HEAVY_V2_3 = "heavyV2.3";
    public static final String KEY_MULTI_LIGHT = "light";
    public static final String KEY_MULTI_LIGHT_V2 = "lightV2";
    public static final String KEY_MULTI_LIGHT_V2_3 = "lightV2.3";
    public static final String KEY_MULTI_REGULAR = "regular";
    public static final String KEY_MULTI_REGULAR_V2 = "regularV2";
    public static final String KEY_MULTI_REGULAR_V2_3 = "regularV2.3";
    public static final int LANG_ZHENG_TI_2_LITE_BOLD = 131138;
    public static final int MULTI_BOLD = 4097;
    public static final int MULTI_BOLD_V2 = 65554;
    public static final int MULTI_BOLD_V2_3 = 65618;
    public static final int MULTI_HEAVY_V2 = 65602;
    public static final int MULTI_HEAVY_V2_3 = 65666;
    public static final int MULTI_LIGHT = 4098;
    public static final int MULTI_LIGHT_V2 = 65570;
    public static final int MULTI_LIGHT_V2_3 = 65634;
    public static final int MULTI_REGULAR = 4099;
    public static final int MULTI_REGULAR_V2 = 65586;
    public static final int MULTI_REGULAR_V2_3 = 65650;
    private static final String TAG = "FontsUtil";
    private static final HashMap<String, Typeface> sTypefaceContainer = new HashMap<>();

    @Deprecated
    public static void changeTextFont(@NonNull TextView textView) {
        changeTextFont(textView, 4099);
    }

    public static void changeTextFontV2(@NonNull TextView textView) {
        changeTextFontV2(textView, 65586);
    }

    public static void changeTextLangZhengFont(@NonNull TextView textView, int index) {
        Typeface typeFaceV2;
        if (textView == null || textView.getContext() == null || (typeFaceV2 = getTypeFaceV2(textView.getContext(), index)) == null) {
            return;
        }
        textView.setTypeface(typeFaceV2);
    }

    @Deprecated
    public static Typeface getTypeFace(@NonNull Context context) {
        return getTypeFace(context, 4099);
    }

    public static Typeface getTypeFaceV2(@NonNull Context context) {
        return getTypeFaceV2(context, 65586);
    }

    public static boolean isJdFont(Typeface typeface) {
        return typeface != null && sTypefaceContainer.values().contains(typeface);
    }

    @Deprecated
    public static void changeTextFont(@NonNull TextView textView, int index) {
        Typeface typeFace;
        if (textView == null || textView.getContext() == null || (typeFace = getTypeFace(textView.getContext(), index)) == null) {
            return;
        }
        textView.setTypeface(typeFace);
    }

    public static void changeTextFontV2(@NonNull TextView textView, int index) {
        Typeface typeFaceV2;
        if (textView == null || textView.getContext() == null || (typeFaceV2 = getTypeFaceV2(textView.getContext(), index)) == null) {
            return;
        }
        textView.setTypeface(typeFaceV2);
    }

    @Deprecated
    public static Typeface getTypeFace(@NonNull Context context, int index) {
        HashMap<String, Typeface> map;
        String text;
        AssetManager assets;
        String text2;
        if (context == null) {
            return null;
        }
        switch (index) {
            case 4097:
                map = sTypefaceContainer;
                text = "bold";
                Typeface typeface = map.get("bold");
                if (typeface != null) {
                    return typeface;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHT-Bold.ttf";
                break;
                break;
            case 4098:
                map = sTypefaceContainer;
                text = "light";
                Typeface typeface2 = map.get("light");
                if (typeface2 != null) {
                    return typeface2;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHT-Light.ttf";
                break;
                break;
            case 65554:
                map = sTypefaceContainer;
                text = KEY_MULTI_BOLD_V2;
                Typeface typeface3 = map.get(KEY_MULTI_BOLD_V2);
                if (typeface3 != null) {
                    return typeface3;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-Bold.otf";
                break;
                break;
            case 65570:
                map = sTypefaceContainer;
                text = KEY_MULTI_LIGHT_V2;
                Typeface typeface4 = map.get(KEY_MULTI_LIGHT_V2);
                if (typeface4 != null) {
                    return typeface4;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-Light.otf";
                break;
                break;
            case 65586:
                map = sTypefaceContainer;
                text = KEY_MULTI_REGULAR_V2;
                Typeface typeface5 = map.get(KEY_MULTI_REGULAR_V2);
                if (typeface5 != null) {
                    return typeface5;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-Regular.otf";
                break;
                break;
            case MULTI_HEAVY_V2 /* 65602 */:
                map = sTypefaceContainer;
                text = KEY_MULTI_HEAVY_V2;
                Typeface typeface6 = map.get(KEY_MULTI_HEAVY_V2);
                if (typeface6 != null) {
                    return typeface6;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-Heavy.otf";
                break;
                break;
            case 65618:
                map = sTypefaceContainer;
                text = KEY_MULTI_BOLD_V2_3;
                Typeface typeface7 = map.get(KEY_MULTI_BOLD_V2_3);
                if (typeface7 != null) {
                    return typeface7;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-3-Bold.otf";
                break;
                break;
            case MULTI_LIGHT_V2_3 /* 65634 */:
                map = sTypefaceContainer;
                text = KEY_MULTI_LIGHT_V2_3;
                Typeface typeface8 = map.get(KEY_MULTI_LIGHT_V2_3);
                if (typeface8 != null) {
                    return typeface8;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-3-Light.otf";
                break;
                break;
            case 65650:
                map = sTypefaceContainer;
                text = KEY_MULTI_REGULAR_V2_3;
                Typeface typeface9 = map.get(KEY_MULTI_REGULAR_V2_3);
                if (typeface9 != null) {
                    return typeface9;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-3-Regular.otf";
                break;
                break;
            case MULTI_HEAVY_V2_3 /* 65666 */:
                map = sTypefaceContainer;
                text = KEY_MULTI_HEAVY_V2_3;
                Typeface typeface10 = map.get(KEY_MULTI_HEAVY_V2_3);
                if (typeface10 != null) {
                    return typeface10;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-3-Heavy.otf";
                break;
                break;
            default:
                HashMap<String, Typeface> map2 = sTypefaceContainer;
                Typeface typeface11 = map2.get("regular");
                if (typeface11 != null) {
                    return typeface11;
                }
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "fonts/JDZhengHT-Regular.ttf");
                map2.put("regular", typefaceCreateFromAsset);
                return typefaceCreateFromAsset;
        }
        Typeface typefaceCreateFromAsset2 = Typeface.createFromAsset(assets, text2);
        map.put(text, typefaceCreateFromAsset2);
        return typefaceCreateFromAsset2;
    }

    public static Typeface getTypeFaceV2(@NonNull Context context, int index) {
        HashMap<String, Typeface> map;
        String text;
        AssetManager assets;
        String text2;
        if (context == null) {
            return null;
        }
        switch (index) {
            case 65554:
                map = sTypefaceContainer;
                text = KEY_MULTI_BOLD_V2;
                Typeface typeface = map.get(KEY_MULTI_BOLD_V2);
                if (typeface != null) {
                    return typeface;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-Bold.otf";
                break;
                break;
            case 65570:
                map = sTypefaceContainer;
                text = KEY_MULTI_LIGHT_V2;
                Typeface typeface2 = map.get(KEY_MULTI_LIGHT_V2);
                if (typeface2 != null) {
                    return typeface2;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-Light.otf";
                break;
                break;
            case MULTI_HEAVY_V2 /* 65602 */:
                map = sTypefaceContainer;
                text = KEY_MULTI_HEAVY_V2;
                Typeface typeface3 = map.get(KEY_MULTI_HEAVY_V2);
                if (typeface3 != null) {
                    return typeface3;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-Heavy.otf";
                break;
                break;
            case 65618:
                map = sTypefaceContainer;
                text = KEY_MULTI_BOLD_V2_3;
                Typeface typeface4 = map.get(KEY_MULTI_BOLD_V2_3);
                if (typeface4 != null) {
                    return typeface4;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-3-Bold.otf";
                break;
                break;
            case MULTI_LIGHT_V2_3 /* 65634 */:
                map = sTypefaceContainer;
                text = KEY_MULTI_LIGHT_V2_3;
                Typeface typeface5 = map.get(KEY_MULTI_LIGHT_V2_3);
                if (typeface5 != null) {
                    return typeface5;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-3-Light.otf";
                break;
                break;
            case 65650:
                map = sTypefaceContainer;
                text = KEY_MULTI_REGULAR_V2_3;
                Typeface typeface6 = map.get(KEY_MULTI_REGULAR_V2_3);
                if (typeface6 != null) {
                    return typeface6;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-3-Regular.otf";
                break;
                break;
            case MULTI_HEAVY_V2_3 /* 65666 */:
                map = sTypefaceContainer;
                text = KEY_MULTI_HEAVY_V2_3;
                Typeface typeface7 = map.get(KEY_MULTI_HEAVY_V2_3);
                if (typeface7 != null) {
                    return typeface7;
                }
                assets = context.getAssets();
                text2 = "fonts/JDZhengHeiV2-3-Heavy.otf";
                break;
                break;
            case 131138:
                map = sTypefaceContainer;
                text = KEY_LANG_ZHENG_TI_2_LITE_BOLD;
                Typeface typeface8 = map.get(KEY_LANG_ZHENG_TI_2_LITE_BOLD);
                if (typeface8 != null) {
                    return typeface8;
                }
                assets = context.getAssets();
                text2 = "fonts/jingdonglangzhengti2lite_Bold.ttf";
                break;
                break;
            default:
                HashMap<String, Typeface> map2 = sTypefaceContainer;
                Typeface typeface9 = map2.get(KEY_MULTI_REGULAR_V2);
                if (typeface9 != null) {
                    return typeface9;
                }
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "fonts/JDZhengHeiV2-Regular.otf");
                map2.put(KEY_MULTI_REGULAR_V2, typefaceCreateFromAsset);
                return typefaceCreateFromAsset;
        }
        Typeface typefaceCreateFromAsset2 = Typeface.createFromAsset(assets, text2);
        map.put(text, typefaceCreateFromAsset2);
        return typefaceCreateFromAsset2;
    }
}
