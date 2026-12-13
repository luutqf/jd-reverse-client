package com.jingdong.common.utils;

import android.app.Activity;
import android.content.SharedPreferences;
import com.jd.lib.productdetail.core.entitys.NoStockRecommendHead;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.runTimeConfig.ConfigUtil;
import com.jingdong.common.unification.navigationbar.db.NavigationDbConstants;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.config.HostConstants;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpGroupSetting;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/GlobalInitialization.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TASK_TOKEN_SERVER_CONFIG`、`alreadyDevice`、`alreadyConfig`。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>canDoABTest</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>canDoDevice</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getGlobalInitializationInstance</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isDeviceFirstCalled</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>networkInitializationEnd</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>regDevice</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>requestConfig</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getHttpGroup</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>registerDevice</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setTaskBeginFlag</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class GlobalInitialization {
    private static final String TAG = "JDGlobalInit";
    static final int TASK_TOKEN_REGISTER_DEVICE = 2;
    public static final int TASK_TOKEN_SERVER_CONFIG = 1;
    private static GlobalInitialization globalInitialization;
    private HttpGroup httpGroup;
    public boolean alreadyDevice = false;
    public boolean alreadyConfig = true;
    int runningTaskFlags = 0;

    public static boolean canDoABTest() {
        return FunctionAccessUtil.checkFunctionReady(Configuration.KEY_LAST_ACCESS_ABTEST, "keyAbTestBackFunctionIdAccessThresholdMS");
    }

    public static boolean canDoDevice() {
        return FunctionAccessUtil.checkFunctionReady(Configuration.KEY_LAST_ACCESS_DEVICE, Configuration.KEY_DEVICE_THRESHOLD);
    }

    static boolean canDoServerConfig() {
        return FunctionAccessUtil.checkFunctionReady(Configuration.KEY_LAST_ACCESS_SERVERCONFIG, Configuration.KEY_SERVERCONFIG_THRESHOLD);
    }

    public static synchronized GlobalInitialization getGlobalInitializationInstance() {
        try {
            if (globalInitialization == null) {
                globalInitialization = new GlobalInitialization();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return globalInitialization;
    }

    public static boolean isDeviceFirstCalled() {
        return CommonBase.getJdSharedPreferences().getLong(Configuration.KEY_LAST_ACCESS_DEVICE, -1L) == -1;
    }

    private synchronized void networkInitializationEnd() {
        try {
            if (OKLog.D) {
                OKLog.d(TAG, "GlobalInitialization networkInitializationEnd() -->> ");
            }
            if (this.alreadyDevice) {
                BaseFrameUtil.getInstance().networkInitializationState = 2;
            } else {
                BaseFrameUtil.getInstance().networkInitializationState = 0;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "GlobalInitialization networkInitializationEnd() with " + BaseFrameUtil.getInstance().networkInitializationState);
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    public static void regDevice() {
        if (!canDoDevice() || BaseFrameUtil.getInstance().getCurrentMyActivity() == null) {
            return;
        }
        getGlobalInitializationInstance().registerDevice(false);
    }

    public static void requestConfig() {
        if (OKLog.D) {
            OKLog.d(TAG, "------request--Config--");
        }
        final int intFromPreference = ConfigUtil.getIntFromPreference(ConfigUtil.SHARED_DATA_VERSION, 0);
        long longFromPreference = ConfigUtil.getLongFromPreference(ConfigUtil.SHARED_CACHE_TIME, 0L);
        if (longFromPreference == 0 || longFromPreference <= System.currentTimeMillis()) {
            HttpSetting httpSetting = new HttpSetting();
            httpSetting.setFunctionId("clientConfig");
            httpSetting.setCacheMode(2);
            httpSetting.setAttempts(2);
            httpSetting.setHost(HostConfig.getInstance().getHost(HostConstants.PERSONAL_HOME_HOST));
            httpSetting.putJsonParam(NavigationDbConstants.TB_COLUMN_FREQUENCY_RULE_DATAVERSION, Integer.valueOf(intFromPreference));
            httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.GlobalInitialization.1
                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
                public void onEnd(HttpResponse httpResponse) {
                    int iOptInt;
                    String strOptString;
                    String strOptString2;
                    String strOptString3;
                    JSONObjectProxy json2 = httpResponse.getJSONObject();
                    if (OKLog.D) {
                        OKLog.d(GlobalInitialization.TAG, json2.toString());
                    }
                    if (json2 == null || !"0".equals(json2.optString("code")) || (iOptInt = json2.optInt(NavigationDbConstants.TB_COLUMN_FREQUENCY_RULE_DATAVERSION)) == intFromPreference) {
                        return;
                    }
                    int iOptInt2 = json2.optInt("cacheTime");
                    JSONObjectProxy jsonObjectOrNull = json2.getJSONObjectOrNull("clientConfig");
                    if (jsonObjectOrNull != null) {
                        strOptString = jsonObjectOrNull.optString(ABTestUtils.KEY_PARAM_NOT_CONTROL_LIST);
                        strOptString3 = jsonObjectOrNull.optString(ABTestUtils.KEY_PARAM_CONTROL_LIST);
                        strOptString2 = jsonObjectOrNull.optString(ABTestUtils.KEY_PARAM_MAX_NUM);
                    } else {
                        strOptString = "";
                        strOptString2 = "";
                        strOptString3 = strOptString2;
                    }
                    SharedPreferences.Editor editorEdit = CommonBase.getJdSharedPreferences().edit();
                    editorEdit.putInt(ConfigUtil.SHARED_DATA_VERSION, iOptInt);
                    editorEdit.putString(ConfigUtil.SHARED_NOT_STACK_ACTIVITY, strOptString);
                    editorEdit.putLong(ConfigUtil.SHARED_CACHE_TIME, System.currentTimeMillis() + ((long) (iOptInt2 * 1000)));
                    editorEdit.putString(ConfigUtil.SHARED_CONTROL_ACTIVITY, strOptString3);
                    editorEdit.putString(ConfigUtil.SHARED_MAX_STACK_NUM, strOptString2);
                    editorEdit.commit();
                }

                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
                public void onError(HttpError httpError) {
                }

                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
                public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                }
            });
            HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
        }
    }

    public HttpGroup getHttpGroup() {
        Object currentMyActivity;
        if (this.httpGroup == null && (currentMyActivity = BaseFrameUtil.getInstance().getCurrentMyActivity()) != null) {
            HttpGroupSetting httpGroupSettingCreateNewSettings = HttpGroupUtils.createNewSettings();
            httpGroupSettingCreateNewSettings.setType(1000);
            httpGroupSettingCreateNewSettings.setMyActivity((Activity) currentMyActivity);
            this.httpGroup = HttpGroup.getHttpGroup(httpGroupSettingCreateNewSettings);
        }
        return this.httpGroup;
    }

    public void registerDevice(boolean flag) {
        JSONObject json2;
        if (BaseFrameUtil.getInstance().getCurrentMyActivity() == null) {
            return;
        }
        if (flag) {
            OKLog.d(TAG, "GlobalInitialization registerDevice() skip for CPA ");
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "GlobalInitialization registerDevice() BEING with isFirst= " + flag);
        }
        setTaskBeginFlag(2);
        try {
            json2 = new JSONObject(StatisticsReportUtil.getDeviceInfoStr());
        } catch (JSONException error11) {
            OKLog.e(TAG, error11);
            json2 = null;
        }
        HttpGroup.CustomOnAllListener customOnAllListener = new HttpGroup.CustomOnAllListener() { // from class: com.jingdong.common.utils.GlobalInitialization.2
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                try {
                    CommonBase.getJdSharedPreferences().edit().putBoolean("registerDevice", true).commit();
                } catch (Exception error12) {
                    if (OKLog.D) {
                        OKLog.e(GlobalInitialization.TAG, error12);
                    }
                }
                GlobalInitialization.this.alreadyDevice = true;
                FunctionAccessUtil.updateLastAccess(Configuration.KEY_LAST_ACCESS_DEVICE);
                GlobalInitialization.this.setTaskEndFlag(2);
                if (OKLog.D) {
                    OKLog.d(GlobalInitialization.TAG, "GlobalInitialization registerDevice() END-->> ");
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                GlobalInitialization.this.setTaskEndFlag(2);
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
            public void onProgress(int index, int index12) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
            public void onStart() {
            }
        };
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setJsonParams(json2);
        httpSetting.setFunctionId(NoStockRecommendHead.DEVICE);
        httpSetting.setHost(Configuration.getNgwHost());
        httpSetting.setListener(customOnAllListener);
        httpSetting.setNeedGlobalInitialization(false);
        httpSetting.setTopPriority(true);
        getHttpGroup().add(httpSetting);
    }

    public void setTaskBeginFlag(int index) {
        this.runningTaskFlags = index | this.runningTaskFlags;
    }

    void setTaskEndFlag(int index) {
        int index12 = (~index) & this.runningTaskFlags;
        this.runningTaskFlags = index12;
        if (index12 == 0) {
            networkInitializationEnd();
        }
    }
}
