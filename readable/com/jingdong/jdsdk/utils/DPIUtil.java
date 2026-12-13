package com.jingdong.jdsdk.utils;

import android.content.Context;
import android.view.Display;
import com.jd.aips.camera.config.ConfigurationProvider;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/DPIUtil.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（16 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>dip2px</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getDefaultDisplay</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDensity</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getHeight</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getPxSize</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getWidth</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getWidthByDesignValue</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getWidthByDesignValue720</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getWidthByDesignValue750</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>percentHeight</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>percentWidth</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>px2dip</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>px2sp</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setDensity</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>sp2px</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>dip2px</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DPIUtil {
    public static int dip2px(float floatValue11) {
        return com.jingdong.sdk.utils.DPIUtil.dip2px(floatValue11);
    }

    public static Display getDefaultDisplay() {
        return com.jingdong.sdk.utils.DPIUtil.getDefaultDisplay(JdSdk.getInstance().getApplicationContext());
    }

    public static float getDensity() {
        return com.jingdong.sdk.utils.DPIUtil.getDensity();
    }

    public static int getHeight() {
        return com.jingdong.sdk.utils.DPIUtil.getHeight(JdSdk.getInstance().getApplicationContext());
    }

    public static void getPxSize() {
        com.jingdong.sdk.utils.DPIUtil.getPxSize(JdSdk.getInstance().getApplicationContext());
    }

    public static int getWidth() {
        return com.jingdong.sdk.utils.DPIUtil.getWidth(JdSdk.getInstance().getApplicationContext());
    }

    public static int getWidthByDesignValue(int index, int index12) {
        return com.jingdong.sdk.utils.DPIUtil.getWidthByDesignValue(JdSdk.getInstance().getApplicationContext(), index, index12);
    }

    public static int getWidthByDesignValue720(int index) {
        return getWidthByDesignValue(index, ConfigurationProvider.DEFAULT_EXPECT_HEIGHT);
    }

    public static int getWidthByDesignValue750(int index) {
        return getWidthByDesignValue(index, 750);
    }

    public static int percentHeight(float floatValue11) {
        return com.jingdong.sdk.utils.DPIUtil.percentHeight(JdSdk.getInstance().getApplicationContext(), floatValue11);
    }

    public static int percentWidth(float floatValue11) {
        return com.jingdong.sdk.utils.DPIUtil.percentWidth(JdSdk.getInstance().getApplicationContext(), floatValue11);
    }

    public static int px2dip(float floatValue11) {
        return com.jingdong.sdk.utils.DPIUtil.px2dip(floatValue11);
    }

    public static int px2sp(Context context, float floatValue11) {
        return com.jingdong.sdk.utils.DPIUtil.px2sp(context, floatValue11);
    }

    public static void setDensity(float floatValue11) {
        com.jingdong.sdk.utils.DPIUtil.setDensity(floatValue11);
        if (OKLog.D) {
            OKLog.d("DPIUtil", " -->> density=" + floatValue11);
        }
    }

    public static int sp2px(Context context, float floatValue11) {
        return com.jingdong.sdk.utils.DPIUtil.sp2px(context, floatValue11);
    }

    public static int dip2px(Context context, float floatValue11) {
        return com.jingdong.sdk.utils.DPIUtil.dip2px(context, floatValue11);
    }
}
