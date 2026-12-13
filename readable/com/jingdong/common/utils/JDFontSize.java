package com.jingdong.common.utils;

import android.app.Activity;
import android.graphics.Point;
import android.util.SparseArray;
import android.view.WindowManager;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.utils.DPIUtil;

/**
 * 逆向注释：`com/jingdong/common/utils/JDFontSize.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`sWidth`。
 *
 * <h3>成员方法（21 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>initCache</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getConvertValue</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getValue</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getValueFloat</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>convert</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>convertValue</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>convertValue750</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getFloat750</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getInt750</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getScreenPoint</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getValue</code></td><td>3</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getValue750</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getValueFloat</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getValueFloat750</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isWidthChanged</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onCreateViews</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>screenWidthChanged</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getFloat750</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getInt750</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getValueFloat750</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getValueFloat750</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDFontSize {
    private static final int MAX_WIDTH = 360;
    private static final SparseArray<PxInfo> sCache = new SparseArray<>();
    public static volatile int sWidth;

    public static class PxInfo {
        private static final int BASE_750 = 750;
        private final int baseWidth;
        private final float[] cache;
        private final int screenWidth;

        public PxInfo(int index) {
            this(index, BASE_750);
        }

        private void initCache() {
            for (int index = 0; index < JDFontSize.MAX_WIDTH; index++) {
                this.cache[index] = JDFontSize.getValueFloat(index, this.screenWidth, this.baseWidth);
            }
        }

        public int getConvertValue(int index) {
            return JDFontSize.convertValue(index, this.screenWidth, this.baseWidth);
        }

        public int getValue(int index) {
            int index12;
            if (index > 0 || (index12 = -index) >= JDFontSize.MAX_WIDTH) {
                return (index <= 0 || index >= JDFontSize.MAX_WIDTH) ? JDFontSize.getValue(index, this.screenWidth, this.baseWidth) : (int) (this.cache[index] + 0.5f);
            }
            return index > -2 ? index : -((int) (this.cache[index12] + 0.5f));
        }

        public float getValueFloat(int index) {
            int index12;
            if (index > 0 || (index12 = -index) >= JDFontSize.MAX_WIDTH) {
                return (index <= 0 || index >= JDFontSize.MAX_WIDTH) ? JDFontSize.getValueFloat(index, this.screenWidth, this.baseWidth) : this.cache[index];
            }
            if (index <= -2) {
                index = -((int) (this.cache[index12] + 0.5f));
            }
            return index;
        }

        public PxInfo(int index, int index12) {
            this.cache = new float[JDFontSize.MAX_WIDTH];
            this.screenWidth = index;
            this.baseWidth = index12;
            initCache();
        }
    }

    static {
        screenWidthChanged(getScreenPoint().x);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T convert(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int convertValue(int index, int index12, int index13) {
        return index12 <= 0 ? index : (int) (((index * index13) / index12) + 0.5f);
    }

    public static int convertValue750(int index) {
        return sWidth <= 0 ? index : convertValue(index, sWidth, 750);
    }

    public static float getFloat750(int index) {
        return getFloat750(sWidth, index);
    }

    public static int getInt750(int index) {
        return getInt750(sWidth, index);
    }

    public static Point getScreenPoint() {
        try {
            WindowManager windowManager = (WindowManager) convert(JdSdk.getInstance().getApplication().getSystemService("window"));
            if (windowManager != null) {
                Point point2 = new Point();
                windowManager.getDefaultDisplay().getSize(point2);
                return point2;
            }
        } catch (Exception unused) {
        }
        return new Point(DPIUtil.getWidth(JdSdk.getInstance().getApplicationContext()), DPIUtil.getHeight(JdSdk.getInstance().getApplicationContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getValue(int index, int index12, int index13) {
        return (int) (((index12 * index) / index13) + 0.5f);
    }

    public static int getValue750(int index, int index12) {
        return getValue(index, index12, 750);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float getValueFloat(int index, float floatValue11, int index12) {
        return (floatValue11 * index) / index12;
    }

    public static float getValueFloat750(float floatValue11) {
        return sWidth <= 0 ? floatValue11 : getValueFloat750(sWidth, floatValue11);
    }

    public static boolean isWidthChanged(int index) {
        return index > 0 && Math.abs(index - sWidth) > 1;
    }

    public static void onCreateViews(Activity activity) {
        if (activity == null) {
            return;
        }
        screenWidthChanged(DPIUtil.getAppWidth(activity));
    }

    public static boolean screenWidthChanged(int index) {
        boolean zIsWidthChanged = false;
        if (index > 0 && index != sWidth) {
            try {
                zIsWidthChanged = isWidthChanged(index);
                sWidth = index;
                SparseArray<PxInfo> sparseArray = sCache;
                if (sparseArray.get(index) == null) {
                    sparseArray.put(index, new PxInfo(index));
                }
            } catch (Exception unused) {
            }
        }
        return zIsWidthChanged;
    }

    public static float getFloat750(int index, int index12) {
        try {
            PxInfo pxInfo = sCache.get(index);
            return pxInfo != null ? pxInfo.getValueFloat(index12) : getValueFloat750(index, index12);
        } catch (Exception unused) {
            return getValueFloat750(index, index12);
        }
    }

    public static int getInt750(int index, int index12) {
        try {
            PxInfo pxInfo = sCache.get(index);
            return pxInfo != null ? pxInfo.getValue(index12) : getValue750(index12, index);
        } catch (Exception unused) {
            return getValue750(index12, index);
        }
    }

    public static float getValueFloat750(int index, float floatValue11) {
        return getValueFloat(index, floatValue11, 750);
    }

    public static float getValueFloat750(int index, int index12) {
        return getValueFloat(index, index12, 750);
    }
}
