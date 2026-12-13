package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.oklog.OKLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLink3DProductHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`EXTRA_AR`、`EXTRA_CAN_ADD_CART`、`EXTRA_CID`、`EXTRA_FROM`、`EXTRA_ISCANUSEDONG`、`EXTRA_ISCANUSEJING`、`EXTRA_IS_GLOBAL`、`EXTRA_MODELURL`、`EXTRA_PASSWORD`、`EXTRA_PRICE`、`EXTRA_SKU_ID`、`EXTRA_TITLE`。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>callBundleMethod</code></td><td>4</td></tr>
 * <tr><td>2</td><td>public</td><td><code>cancel_preload</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>cleanCache</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getPreloadingWidget</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>is3DProductSwitchOpen</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>preload</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>preloading</code></td><td>6</td></tr>
 * <tr><td>8</td><td>public</td><td><code>preloading_action</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>preloading_get_status</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>start3DProductDetail</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>preloading</code></td><td>5</td></tr>
 * <tr><td>12</td><td>public</td><td><code>start3DProductDetail</code></td><td>9</td></tr>
 * <tr><td>13</td><td>public</td><td><code>start3DProductDetail</code></td><td>14</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLink3DProductHelper {
    public static final String EXTRA_AR = "ar";
    public static final String EXTRA_CAN_ADD_CART = "canAddCart";
    public static final String EXTRA_CID = "cid";
    public static final String EXTRA_FROM = "from";
    public static final String EXTRA_ISCANUSEDONG = "isCanUseDong";
    public static final String EXTRA_ISCANUSEJING = "isCanUseJing";
    public static final String EXTRA_IS_GLOBAL = "isGlobal";
    public static final String EXTRA_MODELURL = "modelUrl";
    public static final String EXTRA_PASSWORD = "password";
    public static final String EXTRA_PRICE = "price";
    public static final String EXTRA_SKU_ID = "skuId";
    public static final String EXTRA_TITLE = "title";
    public static final String EXTRA_VENDOR_ID = "vendorId";
    private static final String TAG = "DeepLink3DProductHelper";

    public interface PreloadingListener {
        void onProgress(long value);
    }

    public static Object callBundleMethod(String text2, String text22, Class[] clsArr, Object[] objArr) {
        try {
            Class<?> clsLoadClass = JdSdk.getInstance().getApplication().getClassLoader().loadClass(text2);
            if (OKLog.D) {
                OKLog.d(TAG, "clz=====" + clsLoadClass);
            }
            if (clsLoadClass == null) {
                return null;
            }
            try {
                Method declaredMethod = clsArr != null ? clsLoadClass.getDeclaredMethod(text22, clsArr) : clsLoadClass.getDeclaredMethod(text22, null);
                if (OKLog.D) {
                    OKLog.d(TAG, "method=====" + declaredMethod);
                }
                if (declaredMethod == null) {
                    return null;
                }
                return declaredMethod.invoke(null, objArr);
            } catch (NoSuchMethodException error11) {
                error = error11;
                if (!OKLog.D) {
                    return null;
                }
                OKLog.e(TAG, error);
                return null;
            } catch (InvocationTargetException error12) {
                error = error12;
                if (!OKLog.D) {
                    return null;
                }
                OKLog.e(TAG, error);
                return null;
            }
        } catch (ClassNotFoundException error13) {
            error = error13;
            if (!OKLog.D) {
                return null;
            }
            OKLog.e(TAG, error);
            return null;
        } catch (IllegalAccessException error14) {
            error = error14;
            if (!OKLog.D) {
                return null;
            }
            OKLog.e(TAG, error);
            return null;
        }
    }

    public static void cancel_preload(FrameLayout frameLayout) {
        callBundleMethod("com.jd.lib.threedproduct.CacheManager", "cancel_preload", new Class[]{FrameLayout.class}, new Object[]{frameLayout});
    }

    public static void cleanCache() {
        DeepLinkArVrPublicInterfaceHelper.callBundleMethod("com.jd.lib.threedproduct.CacheManager", "cleanCache", null, null);
        DeepLinkArVrPublicInterfaceHelper.callBundleMethod("com.jd.lib.armakeup.PublicInterface", "cleanCache", null, null);
        if (OKLog.D) {
            OKLog.d(TAG, "settingcleanCache");
        }
    }

    public static FrameLayout getPreloadingWidget(Context context) {
        Object objCallBundleMethod = callBundleMethod("com.jd.lib.threedproduct.CacheManager", "getPreloadingWidget", new Class[]{Context.class}, new Object[]{context});
        if (objCallBundleMethod instanceof FrameLayout) {
            return (FrameLayout) objCallBundleMethod;
        }
        return null;
    }

    private static boolean is3DProductSwitchOpen() {
        return DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(48));
    }

    public static void preload(Context context, String text2, String text22) {
        DeepLinkArVrPublicInterfaceHelper.callBundleMethod("com.jd.lib.threedproduct.CacheManager", "preload", new Class[]{Context.class, String.class, String.class}, new Object[]{context, text2, text22});
    }

    public static void preloading(FrameLayout frameLayout, ViewGroup viewGroup, String text2, String text22, boolean flag, PreloadingListener preloadingListener) {
        callBundleMethod("com.jd.lib.threedproduct.CacheManager", "preloading", new Class[]{FrameLayout.class, ViewGroup.class, String.class, String.class, Boolean.class, PreloadingListener.class}, new Object[]{frameLayout, viewGroup, text2, text22, Boolean.valueOf(flag), preloadingListener});
    }

    public static void preloading_action(FrameLayout frameLayout, int index) {
        callBundleMethod("com.jd.lib.threedproduct.CacheManager", "preloading_action", new Class[]{FrameLayout.class, Integer.class}, new Object[]{frameLayout, Integer.valueOf(index)});
    }

    public static int preloading_get_status(FrameLayout frameLayout) {
        Object objCallBundleMethod = callBundleMethod("com.jd.lib.threedproduct.CacheManager", "preloading_get_status", new Class[]{FrameLayout.class}, new Object[]{frameLayout});
        if (objCallBundleMethod instanceof Integer) {
            return ((Integer) objCallBundleMethod).intValue();
        }
        return -1;
    }

    public static void start3DProductDetail(Context context, Bundle bundle) {
        if (OKLog.D) {
            OKLog.d(TAG, "start bundle-threedproduct");
        }
        DeepLinkCommonHelper.startActivityDirect(context, "threedproductactivity", bundle);
    }

    public static void preloading(FrameLayout frameLayout, ViewGroup viewGroup, String text2, boolean flag, PreloadingListener preloadingListener) {
        preloading(frameLayout, viewGroup, text2, "", flag, preloadingListener);
    }

    public static void start3DProductDetail(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8) {
        start3DProductDetail(context, text2, text22, text3, text4, text5, text6, text7, text8, "0", false, false, false, false);
    }

    public static void start3DProductDetail(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, boolean flag, boolean flag12, boolean flag13, boolean flag14) {
        if (!is3DProductSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-threedproduct switch is close ");
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        if (TextUtils.isEmpty(text22)) {
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "skuId=" + text22 + ",cid" + text3 + ",vendorId=" + text9 + ",isCanUseDong=" + flag + ", isCanUseJing=" + flag12 + ",isGlobal=" + flag13);
        }
        try {
            bundle.putLong("skuId", Long.parseLong(text22));
            String[] strArrSplit = text3.split(";");
            if (strArrSplit != null && strArrSplit.length == 3) {
                bundle.putInt("cid", Integer.parseInt(strArrSplit[2]));
                if (!TextUtils.isEmpty(text9)) {
                    bundle.putInt("vendorId", Integer.parseInt(text9));
                }
                bundle.putInt(EXTRA_ISCANUSEDONG, flag ? 1 : 0);
                bundle.putInt(EXTRA_ISCANUSEJING, flag12 ? 1 : 0);
                bundle.putBoolean(EXTRA_IS_GLOBAL, flag13);
            } else if (OKLog.D) {
                OKLog.d(TAG, "bundle-threedproduct cid is ".concat(text3));
            }
            bundle.putString("from", text2);
            if (!TextUtils.isEmpty(text4)) {
                bundle.putString(EXTRA_MODELURL, text4);
            }
            if (!TextUtils.isEmpty(text5)) {
                bundle.putString("password", text5);
            }
            if (!TextUtils.isEmpty(text6)) {
                bundle.putString("ar", text6);
            }
            if (!TextUtils.isEmpty(text7)) {
                bundle.putString("title", text7);
            }
            bundle.putString("price", TextUtils.isEmpty(text8) ? "" : text8);
            bundle.putBoolean(EXTRA_CAN_ADD_CART, flag14);
            start3DProductDetail(context, bundle);
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
        }
    }
}
