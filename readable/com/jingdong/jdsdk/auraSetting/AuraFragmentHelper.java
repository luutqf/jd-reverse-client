package com.jingdong.jdsdk.auraSetting;

import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/**
 * 逆向注释：`com/jingdong/jdsdk/auraSetting/AuraFragmentHelper.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（12 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>dWrapper</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>dWrapper3</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>dWrapper2</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>BundleSettingProvider</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>e</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isSwitchOpen</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>8</td><td>private</td><td><code>getNotPreparedBundles</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isFragmentAvailable</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>newFragment</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>registIAuraFragmentSetting</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setContext</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AuraFragmentHelper {
    private static final String TAG = "AuraFragmentHelper";
    private static AuraFragmentHelper mInstance;
    private Application mApplication;
    private dWrapper2 mAuraFragmentSetting = new dWrapper3();

    class dWrapper3 extends dWrapper {
        dWrapper3() {
        }

        @Override // com.jingdong.jdsdk.auraSetting.AuraFragmentHelper.c
        public void dWrapper(Activity activity) {
        }
    }

    public static abstract class dWrapper implements dWrapper2 {
        @Override // com.jingdong.jdsdk.auraSetting.AuraFragmentHelper.c
        public ArrayList<String> dWrapper3(String text2) {
            return null;
        }

        @Override // com.jingdong.jdsdk.auraSetting.AuraFragmentHelper.c
        public Fragment dWrapper2(ArrayList<String> arrayList, String text2) {
            return null;
        }

        @Override // com.jingdong.jdsdk.auraSetting.AuraFragmentHelper.c
        public String BundleSettingProvider(String text2) {
            return null;
        }

        @Override // com.jingdong.jdsdk.auraSetting.AuraFragmentHelper.c
        public void getEByString(String text2, String text22, String text3, Throwable error2) {
        }

        @Override // com.jingdong.jdsdk.auraSetting.AuraFragmentHelper.c
        public boolean isSwitchOpen(String text2) {
            return true;
        }
    }

    public interface dWrapper2 {
        ArrayList<String> dWrapper3(String text2);

        void dWrapper(Activity activity);

        Fragment dWrapper2(ArrayList<String> arrayList, String text2);

        String BundleSettingProvider(String text2);

        void getEByString(String text2, String text22, String text3, Throwable error2);

        boolean isSwitchOpen(String text2);
    }

    private AuraFragmentHelper() {
    }

    public static AuraFragmentHelper getInstance() {
        if (mInstance == null) {
            mInstance = new AuraFragmentHelper();
        }
        return mInstance;
    }

    private ArrayList<String> getNotPreparedBundles(String text2) {
        String strD = this.mAuraFragmentSetting.d(text2);
        if (TextUtils.isEmpty(strD)) {
            return null;
        }
        return this.mAuraFragmentSetting.a(strD);
    }

    public boolean isFragmentAvailable(String text2, String text22) {
        Fragment fragment;
        if (!this.mAuraFragmentSetting.isSwitchOpen(text2)) {
            return false;
        }
        ArrayList<String> notPreparedBundles = getNotPreparedBundles(text22);
        if (notPreparedBundles == null || notPreparedBundles.size() <= 0) {
            try {
                fragment = (Fragment) this.mApplication.getClassLoader().loadClass(text22).newInstance();
            } catch (Exception error11) {
                this.mAuraFragmentSetting.e(text22, "", "isFragmentAvailable", error11);
                if (of0.a.field64310) {
                    error11.toString();
                }
                fragment = null;
            }
        } else {
            boolean flag = of0.a.field64310;
            fragment = new Fragment();
        }
        return fragment != null;
    }

    public Fragment newFragment(Activity activity, String text2) {
        Fragment fragment = null;
        if (activity == null || TextUtils.isEmpty(text2)) {
            return null;
        }
        ArrayList<String> notPreparedBundles = getNotPreparedBundles(text2);
        if (notPreparedBundles != null && notPreparedBundles.size() > 0) {
            boolean flag = of0.a.field64310;
            return this.mAuraFragmentSetting.c(notPreparedBundles, text2);
        }
        try {
            Fragment fragment2 = (Fragment) activity.getApplication().getClassLoader().loadClass(text2).newInstance();
            try {
                this.mAuraFragmentSetting.b(activity);
                return fragment2;
            } catch (Exception error11) {
                error = error11;
                fragment = fragment2;
                this.mAuraFragmentSetting.e(text2, "", "newFragment", error);
                if (of0.a.field64310) {
                    error.toString();
                }
                return fragment;
            }
        } catch (Exception error12) {
            error = error12;
        }
    }

    public void registIAuraFragmentSetting(dWrapper2 cVar) {
        if (cVar != null) {
            this.mAuraFragmentSetting = cVar;
        }
    }

    public void setContext(Application application) {
        if (application != null) {
            this.mApplication = application;
        }
    }
}
