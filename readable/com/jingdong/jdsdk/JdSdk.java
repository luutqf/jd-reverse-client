package com.jingdong.jdsdk;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 逆向注释：`com/jingdong/jdsdk/JdSdk.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`PKG_FLAVOR_ANDROID`、`PKG_FLAVOR_CYT`、`PKG_FLAVOR_GOOGLE`、`PKG_FLAVOR_HYBRID_HARMONY`、`PKG_FLAVOR_LITE`、`PKG_FLAVOR_OEM`、`PKG_TYPE_DEV`、`PKG_TYPE_FORMAL`、`PKG_TYPE_REGRESS`、`PKG_TYPE_TECH_GRAY`、`PKG_TYPE_VERSION_GRAY`。
 *
 * <h3>成员方法（27 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addCustomBuildConfig</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getBuildConfig</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isHarmonyOS</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setCustomBuildConfigs</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>appInitialized</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getApplication</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getApplicationContext</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getAuraBundleAbi</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getBuildConfigDebug</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getOriginResource</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getPkgFlavor</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getPkgType</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getPlatformEnv</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getPrivacyOffLineStatus</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>init</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isArm64Only</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>isDefaultTestEnv</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>isGoogleChannel</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>isHarmonyHybridPkg</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>setAppInitialized</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>setApplication</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>setOriginResource</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>setUseGoogleSplit</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>useGoogleSplit</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>useReleaseHost</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getBuildConfig</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JdSdk {
    private static final String HARMONY_OS = "harmony";
    public static final int PKG_FLAVOR_ANDROID = 0;
    public static final int PKG_FLAVOR_CYT = 4;
    public static final int PKG_FLAVOR_GOOGLE = 2;
    public static final int PKG_FLAVOR_HYBRID_HARMONY = 1;
    public static final int PKG_FLAVOR_LITE = 3;
    public static final int PKG_FLAVOR_OEM = 5;
    public static final int PKG_TYPE_DEV = 0;
    public static final int PKG_TYPE_FORMAL = 3;
    public static final int PKG_TYPE_REGRESS = 1;
    public static final int PKG_TYPE_TECH_GRAY = 4;
    public static final int PKG_TYPE_VERSION_GRAY = 2;
    private static HashMap<String, Object> customBuildConfigs = new HashMap<>();
    private static boolean hasLoadHMOsType = false;
    private static boolean isHarmonyOs = false;
    private static volatile JdSdk mInstance;
    private boolean appInitState;
    private GlobalEnvConfig globalEnvConfig;
    private Application mApplication;
    private Resources originRes;
    private final AtomicBoolean sdkInitStatus = new AtomicBoolean(false);
    boolean useGoogleSplit = false;
    private AtomicBoolean mUseGoogleSplitStatus = new AtomicBoolean(false);
    private AtomicBoolean mOriginResSetStatus = new AtomicBoolean(false);

    private JdSdk() {
    }

    public static void addCustomBuildConfig(String text, Object obj) {
        customBuildConfigs.put(text, obj);
    }

    public static Object getBuildConfig(String text) {
        return customBuildConfigs.get(text);
    }

    public static synchronized JdSdk getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new JdSdk();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return mInstance;
    }

    public static boolean isHarmonyOS() {
        if (!hasLoadHMOsType) {
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                isHarmonyOs = HARMONY_OS.equals(cls.getMethod("getOsBrand", null).invoke(cls, null));
            } catch (Throwable unused) {
            }
            hasLoadHMOsType = true;
        }
        return isHarmonyOs;
    }

    public static void setCustomBuildConfigs(HashMap<String, Object> map) {
        if (map != null) {
            customBuildConfigs = map;
        }
    }

    static void typeWarning(String text, Object obj, String text2, Object obj2, RuntimeException runtimeException) {
        String name;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Key ");
        sb2.append(text);
        sb2.append(" expected ");
        sb2.append(text2);
        if (obj != null) {
            sb2.append(" but value was a ");
            name = obj.getClass().getName();
        } else {
            name = " but value was of a different type";
        }
        sb2.append(name);
        sb2.append(".  The default value ");
        sb2.append(obj2);
        sb2.append(" was returned.");
    }

    public boolean appInitialized() {
        return this.appInitState;
    }

    public Application getApplication() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        return globalEnvConfig != null ? globalEnvConfig.field40287 : this.mApplication;
    }

    public Context getApplicationContext() {
        return getApplication();
    }

    public String getAuraBundleAbi() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        return globalEnvConfig != null ? globalEnvConfig.field40294 : "";
    }

    public boolean getBuildConfigDebug() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        if (globalEnvConfig != null) {
            return globalEnvConfig.field40288;
        }
        return false;
    }

    public Resources getOriginResource() {
        return this.originRes;
    }

    public int getPkgFlavor() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        if (globalEnvConfig != null) {
            return globalEnvConfig.field40293;
        }
        return 0;
    }

    public int getPkgType() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        if (globalEnvConfig != null) {
            return globalEnvConfig.field40292;
        }
        return 0;
    }

    public IPlatformEnv getPlatformEnv() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        if (globalEnvConfig != null) {
            return globalEnvConfig.field40298;
        }
        return null;
    }

    public boolean getPrivacyOffLineStatus() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        if (globalEnvConfig != null) {
            return globalEnvConfig.field40296;
        }
        return false;
    }

    public void init(GlobalEnvConfig globalEnvConfig) {
        if (this.sdkInitStatus.compareAndSet(false, true)) {
            this.globalEnvConfig = globalEnvConfig;
        }
    }

    public boolean isArm64Only() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        if (globalEnvConfig != null) {
            return globalEnvConfig.field40291;
        }
        return false;
    }

    public boolean isDefaultTestEnv() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        if (globalEnvConfig != null) {
            return globalEnvConfig.field40297;
        }
        return false;
    }

    public boolean isGoogleChannel() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        if (globalEnvConfig != null) {
            return globalEnvConfig.field40289;
        }
        return false;
    }

    public boolean isHarmonyHybridPkg() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        if (globalEnvConfig != null) {
            return globalEnvConfig.field40290;
        }
        return false;
    }

    public void setAppInitialized() {
        this.appInitState = true;
    }

    @Deprecated
    public synchronized void setApplication(Application application) {
        if (this.mApplication == null) {
            this.mApplication = application;
        }
    }

    public void setOriginResource(Resources resources) {
        if (this.mOriginResSetStatus.compareAndSet(false, true)) {
            this.originRes = resources;
        }
    }

    public void setUseGoogleSplit(boolean flag) {
        if (this.mUseGoogleSplitStatus.compareAndSet(false, true)) {
            this.useGoogleSplit = flag;
        }
    }

    public boolean useGoogleSplit() {
        return this.useGoogleSplit;
    }

    public boolean useReleaseHost() {
        GlobalEnvConfig globalEnvConfig = this.globalEnvConfig;
        if (globalEnvConfig != null) {
            return globalEnvConfig.field40295;
        }
        return false;
    }

    public static <T> T getBuildConfig(String text, T t11) {
        T t12 = (T) customBuildConfigs.get(text);
        return t12 == null ? t11 : t12;
    }
}
