package com.jingdong.jdsdk.auraSetting;

import android.app.Activity;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;

/**
 * 逆向注释：`com/jingdong/jdsdk/auraSetting/AuraBundleConfig.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（20 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>notifyObserver</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>addObserver</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>cleanAuraCache</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getBundleNameForComponet</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getBundleVersionCode</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getInstalledBundlesVersion</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getIsAutoDownloadBundleInWifi</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getNotPreparedProvidedBundles</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getOriBundleVersionCode</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getProvidedBundleInfos</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getProvidedBundleNotFoundFragment</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>installBundleNative</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isBundleLoaded</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isBundlePrepared</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isBundlePreparedV2</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>loadBundle</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setConfigListener</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>setIsAutoDownloadBundleInWifi</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AuraBundleConfig {
    private static AuraBundleConfig mInstance;
    private dWrapper3 configListener;
    private Vector<dWrapper> obs = new Vector<>();

    public interface dWrapper3 {
        ArrayList<String> dWrapper3(String text);

        void dWrapper(Activity activity);

        Fragment dWrapper2(ArrayList<String> arrayList, String text);

        String BundleSettingProvider(String text);

        void error(String text, File file);

        void floatValue();

        boolean g(String text);

        SharedPreferences getAuraSharedPreferences();

        long getBundleVersionCode(String text);

        long h(String text);

        boolean i(String text);

        boolean isBundlePrepared(String text);

        String j();

        List<Map<String, String>> k();

        boolean loadBundle(String text);
    }

    public interface dWrapper {
        void onChanged();
    }

    private AuraBundleConfig() {
    }

    public static AuraBundleConfig getInstance() {
        if (mInstance == null) {
            mInstance = new AuraBundleConfig();
        }
        return mInstance;
    }

    private void notifyObserver() {
        Iterator<dWrapper> it = this.obs.iterator();
        while (it.hasNext()) {
            it.next().onChanged();
        }
    }

    public void addObserver(dWrapper bVar) {
        bVar.getClass();
        if (this.obs.contains(bVar)) {
            return;
        }
        this.obs.addElement(bVar);
    }

    public void cleanAuraCache() {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return;
        }
        aVar.f();
    }

    void ensureActivityResources(Activity activity) {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return;
        }
        aVar.b(activity);
    }

    public String getBundleNameForComponet(String text) {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return null;
        }
        return aVar.d(text);
    }

    public long getBundleVersionCode(String text) {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return -1L;
        }
        return aVar.getBundleVersionCode(text);
    }

    public String getInstalledBundlesVersion() {
        dWrapper3 aVar = this.configListener;
        return aVar == null ? "" : aVar.j();
    }

    public boolean getIsAutoDownloadBundleInWifi() {
        SharedPreferences auraSharedPreferences;
        dWrapper3 aVar = this.configListener;
        if (aVar == null || (auraSharedPreferences = aVar.getAuraSharedPreferences()) == null) {
            return false;
        }
        return auraSharedPreferences.getBoolean("bundle_provided_tip_button", false);
    }

    public ArrayList<String> getNotPreparedProvidedBundles(String text) {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return null;
        }
        return aVar.a(text);
    }

    public long getOriBundleVersionCode(String text) {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return -1L;
        }
        return aVar.h(text);
    }

    public List<Map<String, String>> getProvidedBundleInfos() {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return null;
        }
        return aVar.k();
    }

    public Fragment getProvidedBundleNotFoundFragment(ArrayList<String> arrayList, String text) {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return null;
        }
        return aVar.c(arrayList, text);
    }

    public SharedPreferences getSharedPreferences() {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return null;
        }
        return aVar.getAuraSharedPreferences();
    }

    public void installBundleNative(String text, File file) throws Exception {
        this.configListener.e(text, file);
    }

    public boolean isBundleLoaded(String text) {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return false;
        }
        return aVar.g(text);
    }

    @Deprecated
    public boolean isBundlePrepared(String text) {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return false;
        }
        return aVar.isBundlePrepared(text);
    }

    public boolean isBundlePreparedV2(String text) {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return false;
        }
        return aVar.i(text);
    }

    public void loadBundle(String text) {
        dWrapper3 aVar = this.configListener;
        if (aVar == null) {
            return;
        }
        aVar.loadBundle(text);
    }

    public void setConfigListener(dWrapper3 aVar) {
        this.configListener = aVar;
        notifyObserver();
    }

    public void setIsAutoDownloadBundleInWifi(boolean flag) {
        SharedPreferences auraSharedPreferences;
        dWrapper3 aVar = this.configListener;
        if (aVar == null || (auraSharedPreferences = aVar.getAuraSharedPreferences()) == null) {
            return;
        }
        auraSharedPreferences.edit().putBoolean("bundle_provided_tip_button", flag).apply();
    }
}
