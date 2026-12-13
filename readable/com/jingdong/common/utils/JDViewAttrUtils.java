package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.ActivityManagerUtil;
import com.jingdong.common.UnLog;
import com.jingdong.common.exception.UnErrorType;
import com.jingdong.common.exception.UnExceptionManager;
import com.jingdong.common.exception.UnWidgetException;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.utils.DPIUtil;
import java.util.regex.Pattern;

/**
 * 逆向注释：`com/jingdong/common/utils/JDViewAttrUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TEXT_SIZE_SCALE`。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>containsChinese</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>convertColorResToDrawable</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getActivity</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getAdaptiveDarkKey</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getColorValue</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getDrawableFromRes</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getScaleSize</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getTokenValue</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getWidgetScaledFontSize</code></td><td>5</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getWidgetScaledUISize</code></td><td>4</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isValidColor</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>isValidHexColor</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>parseFloatSafely</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setJDDialogBackgroundColor</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDViewAttrUtils {
    private static final Pattern CHINESE_CHAR_PATTERN = Pattern.compile("[一-龥]");
    private static final String TAG = "JDViewAttrUtils";
    public static final float TEXT_SIZE_SCALE = 1.2f;

    private JDViewAttrUtils() {
    }

    public static boolean containsChinese(String text2) {
        if (text2 == null) {
            return false;
        }
        return CHINESE_CHAR_PATTERN.matcher(text2).find();
    }

    public static Drawable convertColorResToDrawable(Context context, int index) {
        if (context != null && index > 0) {
            try {
                int color = context.getResources().getColor(index);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(color);
                return gradientDrawable;
            } catch (Exception error11) {
                if (UnLog.E) {
                    UnLog.e(TAG, "convertColorResToDrawable: ", error11);
                }
            }
        }
        return null;
    }

    public static Activity getActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
        }
        return ActivityManagerUtil.getScreenManager().currentActivity();
    }

    private static String getAdaptiveDarkKey(String text2) {
        if (text2 == null) {
            return null;
        }
        if (text2.endsWith("_dark")) {
            return text2;
        }
        return text2 + "_dark";
    }

    public static int getColorValue(String text2, boolean flag) {
        int colorResId;
        if (TextUtils.isEmpty(text2)) {
            return -1;
        }
        if (flag) {
            try {
                String adaptiveDarkKey = getAdaptiveDarkKey(text2);
                if (YyhValueMap.containsColor(text2) && (colorResId = YyhValueMap.getColorResId(adaptiveDarkKey)) != -1) {
                    return colorResId;
                }
            } catch (Exception error11) {
                if (UnLog.E) {
                    UnLog.e(TAG, "getColorValue: ", error11);
                }
            }
        }
        return YyhValueMap.getColorResId(text2);
    }

    public static Drawable getDrawableFromRes(Context context, int index) {
        if (context == null) {
            return null;
        }
        try {
            return ContextCompat.getDrawable(context, index);
        } catch (Exception error11) {
            if (UnLog.E) {
                UnLog.e(TAG, "getDrawableFromRes: ", error11);
            }
            return null;
        }
    }

    public static float getScaleSize(float floatValue11, boolean flag) {
        return flag ? floatValue11 * 1.2f : floatValue11;
    }

    public static float getTokenValue(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return -1.0f;
        }
        text2.hashCode();
        switch (text2) {
            case "radius_xs":
                return 2.0f;
            case "font_size_xl":
                return 18.0f;
            case "font_size_base":
                return 14.0f;
            case "radius_l":
                return 8.0f;
            case "radius_s":
                return 4.0f;
            case "radius_xxs":
                return 0.0f;
            case "font_size_xxl":
                return 24.0f;
            case "font_size_xxs":
                return 10.0f;
            case "radius_base":
                return 6.0f;
            case "font_size_l":
                return 15.0f;
            case "font_size_s":
                return 12.0f;
            default:
                return -1.0f;
        }
    }

    public static float getWidgetScaledFontSize(Context context, boolean flag, boolean flag12, boolean flag13, float floatValue11) {
        Activity activity = getActivity(context);
        boolean zEquals = TextUtils.equals(JDMobileConfig.getInstance().getConfig("unification", "newScaleAdapter", "isOpen", "1"), "1");
        if (UnLog.D) {
            UnLog.d(TAG, "getScaledFontSize: scaleAdapter=" + flag + ", configTextSize=" + floatValue11 + ", open=" + zEquals);
        }
        if (!zEquals) {
            if (UnLog.D) {
                UnLog.d(TAG, "getScaledFontSize: newScaleAdapter not open, return original configTextSize=" + floatValue11);
            }
            return floatValue11;
        }
        if (!flag) {
            if (UnLog.D) {
                UnLog.d(TAG, "getScaledFontSize: return original configTextSize=" + floatValue11);
            }
            return floatValue11;
        }
        if (flag12) {
            return DPIUtil.elderlyFontPointSizeWithSize(activity, floatValue11);
        }
        if (flag13 && JdSdk.getInstance().getPlatformEnv().isLargeFontMode()) {
            return DPIUtil.largeFontPointSizeWithSize(activity, floatValue11);
        }
        float scaledFontSize = DPIUtil.getScaledFontSize(activity, floatValue11);
        if (UnLog.D) {
            UnLog.d(TAG, "getScaledFontSize: scaledSize=" + scaledFontSize);
        }
        return scaledFontSize;
    }

    public static float getWidgetScaledUISize(Context context, boolean flag, boolean flag12, float floatValue11) {
        Activity activity = getActivity(context);
        boolean zEquals = TextUtils.equals(JDMobileConfig.getInstance().getConfig("unification", "newScaleAdapter", "isOpen", "1"), "1");
        if (UnLog.D) {
            UnLog.d(TAG, "getScaledUISize: scaleAdapter=" + flag + ", elder=" + flag12 + ", uiSize=" + floatValue11 + ", open=" + zEquals);
        }
        if (!zEquals) {
            if (UnLog.D) {
                UnLog.d(TAG, "getScaledUISize: newScaleAdapter not open, return original uiSize=" + floatValue11);
            }
            return floatValue11;
        }
        if (!flag) {
            if (UnLog.D) {
                UnLog.d(TAG, "getScaledUISize: return original uiSize=" + floatValue11);
            }
            return floatValue11;
        }
        if (flag12) {
            float fIconScaledValue = DPIUtil.iconScaledValue(activity, floatValue11);
            if (UnLog.D) {
                UnLog.d(TAG, "getScaledUISize: elder mode, scaledSize=" + fIconScaledValue);
            }
            return fIconScaledValue;
        }
        float scaledUISize = DPIUtil.getScaledUISize(activity, floatValue11);
        if (UnLog.D) {
            UnLog.d(TAG, "getScaledUISize: normal mode, scaledSize=" + scaledUISize);
        }
        return scaledUISize;
    }

    public static boolean isValidColor(String text2) {
        try {
            if (!TextUtils.isEmpty(text2) && text2.startsWith("#")) {
                return isValidHexColor(text2);
            }
        } catch (Exception error11) {
            if (UnLog.E) {
                UnLog.e(TAG, "isValidColor: ", error11);
            }
        }
        return false;
    }

    private static boolean isValidHexColor(String text2) {
        return text2.matches("^#([0-9A-Fa-f]{3}|[0-9A-Fa-f]{4}|[0-9A-Fa-f]{6}|[0-9A-Fa-f]{8})$");
    }

    public static float parseFloatSafely(String text2, float floatValue11, UnErrorType unErrorType) {
        if (TextUtils.isEmpty(text2)) {
            return floatValue11;
        }
        try {
            return Float.parseFloat(text2.trim());
        } catch (Exception error11) {
            UnExceptionManager.getInstance().handle(new UnWidgetException(unErrorType, error11.getMessage(), error11.getCause()));
            return floatValue11;
        }
    }

    public static void setJDDialogBackgroundColor(View view, String text2, int index, boolean flag) {
        if (view == null) {
            return;
        }
        try {
            String value = ConfigValueManager.getInstance().getValue("color", text2, flag);
            int colorValue = getColorValue(text2, flag);
            if (isValidColor(value)) {
                view.setBackgroundColor(Color.parseColor(value));
            } else if (colorValue != -1) {
                view.setBackgroundResource(colorValue);
            } else {
                view.setBackgroundResource(index);
            }
        } catch (Exception error11) {
            if (UnLog.E) {
                UnLog.e(TAG, "setJDDialogBackgroundColor: ", error11);
            }
        }
    }
}
