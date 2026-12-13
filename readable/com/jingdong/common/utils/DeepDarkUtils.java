package com.jingdong.common.utils;

import android.graphics.Color;
import android.text.TextUtils;
import com.jd.lib.cashier.sdk.core.utils.JDDarkUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/utils/DeepDarkUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getDarkColor</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getDarkColor_262626</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDarkColor_8C8C8C</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDarkColor_BFBFBF</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getDarkColor_F2270C</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getDarkColor_F2F2F2_bg1</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getDarkColor_F2F2F2_bg3</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getDarkColor_FFFFFF</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getDarkColorFromJson</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepDarkUtils {
    private static final String TAG = "DeepDarkUtils";
    private Map<String, Object> listKeyMaps;

    private static class SingletonHolder {
        private static final DeepDarkUtils INSTANCE = new DeepDarkUtils();

        private SingletonHolder() {
        }
    }

    private DeepDarkUtils() {
        this.listKeyMaps = ReadAssetsJsonUtil.listKeyMaps(ReadAssetsJsonUtil.getJson("dark_common_color.json", JdSdk.getInstance().getApplicationContext()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static int getDarkColor(String text2) {
        String text22;
        if (TextUtils.isEmpty(text2)) {
            return -1;
        }
        String lowerCase = text2.toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase) {
            case "#262626":
                text22 = "#ececec";
                break;
            case "#8c8c8c":
                text22 = JDDarkUtil.COLOR_848383;
                break;
            case "#bfbfbf":
                text22 = JDDarkUtil.COLOR_555353;
                break;
            case "#f2270c":
                text22 = "#ff3826";
                break;
            case "#ffffff":
                text22 = "#1d1b1b";
                break;
            case "#f2f2f2_bg1":
                text22 = JDDarkUtil.COLOR_141212;
                break;
            case "#f2f2f2_bg3":
                text22 = "#302e2e";
                break;
            default:
                return -1;
        }
        return Color.parseColor(text22);
    }

    public static int getDarkColor_262626() {
        return Color.parseColor("#ececec");
    }

    public static int getDarkColor_8C8C8C() {
        return Color.parseColor(JDDarkUtil.COLOR_848383);
    }

    public static int getDarkColor_BFBFBF() {
        return Color.parseColor(JDDarkUtil.COLOR_555353);
    }

    public static int getDarkColor_F2270C() {
        return Color.parseColor("#ff3826");
    }

    public static int getDarkColor_F2F2F2_bg1() {
        return Color.parseColor(JDDarkUtil.COLOR_141212);
    }

    public static int getDarkColor_F2F2F2_bg3() {
        return Color.parseColor("#302e2e");
    }

    public static int getDarkColor_FFFFFF() {
        return Color.parseColor("#1d1b1b");
    }

    public static DeepDarkUtils getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public int getDarkColorFromJson(String text2) {
        Map<String, Object> map;
        if (!TextUtils.isEmpty(text2) && (map = this.listKeyMaps) != null && !map.isEmpty()) {
            try {
                Object obj = this.listKeyMaps.get(text2.toLowerCase());
                String text22 = obj instanceof String ? (String) obj : "";
                if (OKLog.D) {
                    OKLog.d(TAG, "uiMode=" + DeepDarkChangeManager.getInstance().getUIMode() + "key=" + text2 + " darkColor=" + text22);
                }
                if (DeepDarkChangeManager.getInstance().getUIMode() == 1) {
                    if (TextUtils.isEmpty(text22)) {
                        return -1;
                    }
                    return Color.parseColor(text22);
                }
                if (text2.length() > 7) {
                    text2 = text2.substring(0, 7);
                }
                return Color.parseColor(text2);
            } catch (Exception error11) {
                if (OKLog.E) {
                    OKLog.e(TAG, error11);
                }
            }
        }
        return -1;
    }
}
