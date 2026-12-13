package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkArVrPublicInterfaceHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`BUNDLE_KEY_CLASS_NAME`、`BUNDLE_KEY_METHOD_NAME`、`BUNDLE_KEY_METHOD_PARAMS`、`BUNDLE_KEY_MODULE`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>callBundleMethod</code></td><td>4</td></tr>
 * <tr><td>2</td><td>public</td><td><code>execMethod</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkArVrPublicInterfaceHelper {
    public static final String BUNDLE_KEY_CLASS_NAME = "className";
    public static final String BUNDLE_KEY_METHOD_NAME = "methodName";
    public static final String BUNDLE_KEY_METHOD_PARAMS = "methodParams";
    public static final String BUNDLE_KEY_MODULE = "module";
    private static final String TAG = "DeepLinkArVrPublicInterfaceHelper";

    public static void callBundleMethod(String text2, String text22, Class[] clsArr, Object[] objArr) {
        try {
            Class<?> clsLoadClass = JdSdk.getInstance().getApplication().getClassLoader().loadClass(text2);
            if (OKLog.D) {
                OKLog.d(TAG, "clz=====" + clsLoadClass);
            }
            if (clsLoadClass == null) {
                return;
            }
            try {
                Method declaredMethod = clsArr != null ? clsLoadClass.getDeclaredMethod(text22, clsArr) : clsLoadClass.getDeclaredMethod(text22, null);
                if (OKLog.D) {
                    OKLog.d(TAG, "method=====" + declaredMethod);
                }
                if (declaredMethod == null) {
                    return;
                }
                declaredMethod.invoke(null, objArr);
            } catch (NoSuchMethodException error11) {
                error = error11;
                if (!OKLog.D) {
                    return;
                }
                OKLog.e(TAG, error);
            } catch (InvocationTargetException error12) {
                error = error12;
                if (!OKLog.D) {
                    return;
                }
                OKLog.e(TAG, error);
            }
        } catch (ClassNotFoundException error13) {
            error = error13;
            if (!OKLog.D) {
                return;
            }
            OKLog.e(TAG, error);
        } catch (IllegalAccessException error14) {
            error = error14;
            if (!OKLog.D) {
                return;
            }
            OKLog.e(TAG, error);
        } catch (Exception error15) {
            error = error15;
            if (!OKLog.D) {
                return;
            }
            OKLog.e(TAG, error);
        }
    }

    public static void execMethod(Context context, Bundle bundle, boolean flag) {
        String string = bundle.getString("className");
        String string2 = bundle.getString("methodName");
        String string3 = bundle.getString(BUNDLE_KEY_METHOD_PARAMS);
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            if (OKLog.D) {
                OKLog.e(TAG, "arvr bundle class name or method name is null or empty");
                return;
            }
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "arvr className：" + string + ", method:" + string2);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (context != null && flag) {
            arrayList.add(Context.class);
            arrayList2.add(context);
        }
        if (!TextUtils.isEmpty(string3)) {
            if (OKLog.D) {
                OKLog.d(TAG, "arvr methodParams：" + string3);
            }
            try {
                JSONArray jsonArray = new JSONArray(string3);
                if (jsonArray.length() > 0) {
                    for (int index = 0; index < jsonArray.length(); index++) {
                        String strOptString = jsonArray.optString(index);
                        arrayList.add(String.class);
                        arrayList2.add(strOptString);
                    }
                }
            } catch (JSONException error11) {
                if (OKLog.D) {
                    OKLog.e(TAG, error11);
                }
            }
        }
        if (arrayList.size() > 0) {
            callBundleMethod(string, string2, (Class[]) arrayList.toArray(new Class[arrayList.size()]), arrayList2.toArray());
        } else {
            callBundleMethod(string, string2, null, new Object[0]);
        }
    }
}
