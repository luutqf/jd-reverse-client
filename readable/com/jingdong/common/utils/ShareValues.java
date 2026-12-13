package com.jingdong.common.utils;



/**
 * 逆向注释：`com/jingdong/common/utils/ShareValues.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DEFAULT_ICON_URL`、`isDev`、`isNewWeiXinShareUI`、`newAddUrlQuerySwitch`、`wxJsonParam`。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getBigScreenGapScale</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getBigScreenTitleScale</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getFullScreenModeCheckValue</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getFullScreenModeScaleValue</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isIsFullScreenPhone1700</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isLandscapeMode</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>reset</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setBigScreenGapScale</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setBigScreenTitleScale</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setFullScreenModeCheckValue</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setFullScreenModeScaleValue</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setIsFullScreenPhone1700</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>updateScreenOrientation</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ShareValues {
    public static final String DEFAULT_ICON_URL = "https://img13.360buyimg.com/imagetools/jfs/t1/189368/3/15529/5234/61027be2E1839a80b/89359166c7a0c3aa.png";
    private static float bigScreenGapScale = 1.0f;
    private static float bigScreenTitleScale = 1.0f;
    private static int fullScreenModeCheckValue = 10000;
    private static float fullScreenModeScaleValue = 1.0f;
    public static boolean isDev = false;
    private static boolean isFullScreenPhone1700 = false;
    public static boolean isNewWeiXinShareUI = false;
    private static boolean isScreenOrientationLandscape = false;
    public static boolean newAddUrlQuerySwitch = false;
    public static String wxJsonParam;

    public static float getBigScreenGapScale() {
        return bigScreenGapScale;
    }

    public static float getBigScreenTitleScale() {
        return bigScreenTitleScale;
    }

    public static int getFullScreenModeCheckValue() {
        return fullScreenModeCheckValue;
    }

    public static float getFullScreenModeScaleValue() {
        return fullScreenModeScaleValue;
    }

    public static boolean isIsFullScreenPhone1700() {
        return isFullScreenPhone1700;
    }

    public static boolean isLandscapeMode() {
        return isScreenOrientationLandscape;
    }

    public static void reset() {
        isScreenOrientationLandscape = false;
    }

    public static void setBigScreenGapScale(float floatValue11) {
        bigScreenGapScale = floatValue11;
    }

    public static void setBigScreenTitleScale(float floatValue11) {
        bigScreenTitleScale = floatValue11;
    }

    public static void setFullScreenModeCheckValue(int index) {
        fullScreenModeCheckValue = index;
    }

    public static void setFullScreenModeScaleValue(float floatValue11) {
        fullScreenModeScaleValue = floatValue11;
    }

    public static void setIsFullScreenPhone1700(boolean flag) {
        isFullScreenPhone1700 = flag;
    }

    public static void updateScreenOrientation(boolean flag) {
        isScreenOrientationLandscape = flag;
    }
}
