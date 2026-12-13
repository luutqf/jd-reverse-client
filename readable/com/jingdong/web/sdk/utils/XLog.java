package com.jingdong.web.sdk.utils;

import android.util.Log;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.web.sdk.adapter.DongCoreXLogAdapter;
import java.io.InputStream;

/**
 * 逆向注释：`com/jingdong/web/sdk/utils/XLog.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG_PREFIX`、`TAG_PREFIX_XLOG`、`dongCoreXLogAdapterField`。
 *
 * <h3>成员方法（22 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>d</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>e</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>i</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>init</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>uploadLogManually</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>v</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>w</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>d</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>e</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>i</code></td><td>3</td></tr>
 * <tr><td>11</td><td>public</td><td><code>v</code></td><td>3</td></tr>
 * <tr><td>12</td><td>public</td><td><code>w</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>d</code></td><td>4</td></tr>
 * <tr><td>14</td><td>public</td><td><code>e</code></td><td>4</td></tr>
 * <tr><td>15</td><td>public</td><td><code>i</code></td><td>4</td></tr>
 * <tr><td>16</td><td>public</td><td><code>v</code></td><td>4</td></tr>
 * <tr><td>17</td><td>public</td><td><code>w</code></td><td>4</td></tr>
 * <tr><td>18</td><td>public</td><td><code>d</code></td><td>3</td></tr>
 * <tr><td>19</td><td>public</td><td><code>e</code></td><td>3</td></tr>
 * <tr><td>20</td><td>public</td><td><code>i</code></td><td>3</td></tr>
 * <tr><td>21</td><td>public</td><td><code>v</code></td><td>3</td></tr>
 * <tr><td>22</td><td>public</td><td><code>w</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class XLog {
    public static final String TAG_PREFIX = "DongCore_";
    public static final String TAG_PREFIX_XLOG = "DongCoreXLog_";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static DongCoreXLogAdapter dongCoreXLogAdapterField;

    public static void getDByString2(String text, String text2) {
        getDByString2(text, text2, true);
    }

    public static void getEByString2(String text, String text2) {
        getEByString2(text, text2, true);
    }

    public static void getIByString2(String text, String text2) {
        getIByString2(text, text2, true);
    }

    public static void init(DongCoreXLogAdapter dongCoreXLogAdapter) {
        if (dongCoreXLogAdapterField != null || dongCoreXLogAdapter == null) {
            return;
        }
        dongCoreXLogAdapterField = dongCoreXLogAdapter;
    }

    public static String uploadLogManually(InputStream inputStream) {
        DongCoreXLogAdapter dongCoreXLogAdapter = dongCoreXLogAdapterField;
        return dongCoreXLogAdapter != null ? dongCoreXLogAdapter.uploadLogManually(inputStream) : "";
    }

    public static void getVByString2(String text, String text2) {
        getVByString2(text, text2, true);
    }

    public static void getWByString2(String text, String text2) {
        getWByString2(text, text2, true);
    }

    public static void getDByString2(String text, String text2, Throwable error2) {
        getDByString2(text, text2, error2, true);
    }

    public static void getEByString2(String text, String text2, Throwable error2) {
        getEByString2(text, text2, error2, true);
    }

    public static void getIByString2(String text, String text2, Throwable error2) {
        getIByString2(text, text2, error2, true);
    }

    public static void getVByString2(String text, String text2, Throwable error2) {
        getVByString2(text, text2, error2, true);
    }

    public static void getWByString2(String text, String text2, Throwable error2) {
        getDByString2(text, text2, error2, true);
    }

    public static void getDByString2(String text, String text2, Throwable error2, boolean flag) {
        if (text2 == null) {
            text2 = TNConstants.NULL_VALUE;
        }
        DongCoreXLogAdapter dongCoreXLogAdapter = dongCoreXLogAdapterField;
        if (dongCoreXLogAdapter != null) {
            dongCoreXLogAdapter.d(TAG_PREFIX_XLOG + text, text2, error2);
        }
        if (flag) {
            Log.println(3, TAG_PREFIX + text, text2 + ": " + Log.getStackTraceString(error2));
        }
    }

    public static void getEByString2(String text, String text2, Throwable error2, boolean flag) {
        if (text2 == null) {
            text2 = TNConstants.NULL_VALUE;
        }
        DongCoreXLogAdapter dongCoreXLogAdapter = dongCoreXLogAdapterField;
        if (dongCoreXLogAdapter != null) {
            dongCoreXLogAdapter.e(TAG_PREFIX_XLOG + text, text2, error2);
        }
        if (flag) {
            Log.println(6, TAG_PREFIX + text, text2 + ": " + Log.getStackTraceString(error2));
        }
    }

    public static void getIByString2(String text, String text2, Throwable error2, boolean flag) {
        if (text2 == null) {
            text2 = TNConstants.NULL_VALUE;
        }
        DongCoreXLogAdapter dongCoreXLogAdapter = dongCoreXLogAdapterField;
        if (dongCoreXLogAdapter != null) {
            dongCoreXLogAdapter.i(TAG_PREFIX_XLOG + text, text2, error2);
        }
        if (flag) {
            Log.println(4, TAG_PREFIX + text, text2 + ": " + Log.getStackTraceString(error2));
        }
    }

    public static void getVByString2(String text, String text2, Throwable error2, boolean flag) {
        if (text2 == null) {
            text2 = TNConstants.NULL_VALUE;
        }
        DongCoreXLogAdapter dongCoreXLogAdapter = dongCoreXLogAdapterField;
        if (dongCoreXLogAdapter != null) {
            dongCoreXLogAdapter.v(TAG_PREFIX_XLOG + text, text2, error2);
        }
        if (flag) {
            Log.println(2, TAG_PREFIX + text, text2 + ": " + Log.getStackTraceString(error2));
        }
    }

    public static void getWByString2(String text, String text2, Throwable error2, boolean flag) {
        if (text2 == null) {
            text2 = TNConstants.NULL_VALUE;
        }
        DongCoreXLogAdapter dongCoreXLogAdapter = dongCoreXLogAdapterField;
        if (dongCoreXLogAdapter != null) {
            dongCoreXLogAdapter.w(TAG_PREFIX_XLOG + text, text2, error2);
        }
        if (flag) {
            Log.println(5, TAG_PREFIX + text, text2 + ": " + Log.getStackTraceString(error2));
        }
    }

    public static void getDByString2(String text, String text2, boolean flag) {
        if (text2 == null) {
            text2 = TNConstants.NULL_VALUE;
        }
        DongCoreXLogAdapter dongCoreXLogAdapter = dongCoreXLogAdapterField;
        if (dongCoreXLogAdapter != null) {
            dongCoreXLogAdapter.d(TAG_PREFIX_XLOG + text, text2);
        }
        if (flag) {
            Log.println(3, TAG_PREFIX + text, text2);
        }
    }

    public static void getEByString2(String text, String text2, boolean flag) {
        if (text2 == null) {
            text2 = TNConstants.NULL_VALUE;
        }
        DongCoreXLogAdapter dongCoreXLogAdapter = dongCoreXLogAdapterField;
        if (dongCoreXLogAdapter != null) {
            dongCoreXLogAdapter.e(TAG_PREFIX_XLOG + text, text2);
        }
        if (flag) {
            Log.println(6, TAG_PREFIX + text, text2);
        }
    }

    public static void getIByString2(String text, String text2, boolean flag) {
        if (text2 == null) {
            text2 = TNConstants.NULL_VALUE;
        }
        DongCoreXLogAdapter dongCoreXLogAdapter = dongCoreXLogAdapterField;
        if (dongCoreXLogAdapter != null) {
            dongCoreXLogAdapter.i(TAG_PREFIX_XLOG + text, text2);
        }
        if (flag) {
            Log.println(4, TAG_PREFIX + text, text2);
        }
    }

    public static void getVByString2(String text, String text2, boolean flag) {
        if (text2 == null) {
            text2 = TNConstants.NULL_VALUE;
        }
        DongCoreXLogAdapter dongCoreXLogAdapter = dongCoreXLogAdapterField;
        if (dongCoreXLogAdapter != null) {
            dongCoreXLogAdapter.v(TAG_PREFIX_XLOG + text, text2);
        }
        if (flag) {
            Log.println(2, TAG_PREFIX + text, text2);
        }
    }

    public static void getWByString2(String text, String text2, boolean flag) {
        if (text2 == null) {
            text2 = TNConstants.NULL_VALUE;
        }
        DongCoreXLogAdapter dongCoreXLogAdapter = dongCoreXLogAdapterField;
        if (dongCoreXLogAdapter != null) {
            dongCoreXLogAdapter.w(TAG_PREFIX_XLOG + text, text2);
        }
        if (flag) {
            Log.println(5, TAG_PREFIX + text, text2);
        }
    }
}
