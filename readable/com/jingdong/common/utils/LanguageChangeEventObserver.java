package com.jingdong.common.utils;

import com.jd.framework.json.JDJSONObject;
import com.jd.sdk.language.protocal.ChangeLocaleEvent;
import com.jingdong.common.UnLog;
import com.jingdong.common.entity.AddressGlobal;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.sdk.threadpool.ThreadManager;
import de.greenrobot.event.EventBus;

/**
 * 逆向注释：`com/jingdong/common/utils/LanguageChangeEventObserver.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addrChangeLanguage</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onEvent</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class LanguageChangeEventObserver {
    private static final String TAG = "LanguageChangeEventObserver";

    public LanguageChangeEventObserver() {
        if (UnLog.D) {
            UnLog.d(TAG, "addrChangeLanguage() register ");
        }
        EventBus.getDefault().register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addrChangeLanguage() {
        AddressGlobal addressGlobal = AddressUtil.getAddressGlobal();
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setFunctionId("address_cmpnt_getAreaNameById");
        httpSetting.setUseFastJsonParser(true);
        httpSetting.putJsonParam("token", "XE9OfgBh+kRHChS9aCn7CeKbo6V6o8BABoS7wdnFW/OncWEwgr0FNb1C6FFfmUjJ");
        httpSetting.putJsonParam("provinceId", Integer.valueOf(addressGlobal.getIdProvince()));
        httpSetting.putJsonParam("cityId", Integer.valueOf(addressGlobal.getIdCity()));
        httpSetting.putJsonParam("countyId", Integer.valueOf(addressGlobal.getIdArea()));
        httpSetting.putJsonParam("townId", Integer.valueOf(addressGlobal.getIdTown()));
        httpSetting.setHost(Configuration.getUnionAddressHost());
        httpSetting.setListener(new HttpGroup.OnAllListener() { // from class: com.jingdong.common.utils.LanguageChangeEventObserver.2
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                if (UnLog.D) {
                    UnLog.d(LanguageChangeEventObserver.TAG, "addrChangeLanguage() onEnd " + httpResponse);
                }
                if (httpResponse == null) {
                    return;
                }
                try {
                    AddressGlobal addressGlobal2 = AddressUtil.getAddressGlobal();
                    JDJSONObject jDJSONObjectOptJSONObject = httpResponse.getFastJsonObject().optJSONObject("body");
                    String strOptString = jDJSONObjectOptJSONObject.optString("provinceId");
                    String strOptString2 = jDJSONObjectOptJSONObject.optString("cityId");
                    String strOptString3 = jDJSONObjectOptJSONObject.optString("countyId");
                    String strOptString4 = jDJSONObjectOptJSONObject.optString("townId");
                    if (strOptString.equals(String.valueOf(addressGlobal2.getIdProvince())) && strOptString2.equals(String.valueOf(addressGlobal2.getIdCity())) && strOptString3.equals(String.valueOf(addressGlobal2.getIdArea())) && strOptString4.equals(String.valueOf(addressGlobal2.getIdTown()))) {
                        String strOptString5 = jDJSONObjectOptJSONObject.optString("provinceName");
                        String strOptString6 = jDJSONObjectOptJSONObject.optString("cityName");
                        String strOptString7 = jDJSONObjectOptJSONObject.optString("countyName");
                        String strOptString8 = jDJSONObjectOptJSONObject.optString("townName");
                        addressGlobal2.setProvinceName(strOptString5);
                        addressGlobal2.setCityName(strOptString6);
                        addressGlobal2.setAreaName(strOptString7);
                        addressGlobal2.setTownName(strOptString8);
                        AddressUtil.updateAddressGlobal(addressGlobal2);
                        if (UnLog.D) {
                            UnLog.d(LanguageChangeEventObserver.TAG, "addrChangeLanguage() onEnd " + httpResponse);
                        }
                    }
                } catch (Throwable unused) {
                    if (UnLog.D) {
                        UnLog.d(LanguageChangeEventObserver.TAG, "addrSelected() parse error");
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                if (UnLog.D) {
                    UnLog.d(LanguageChangeEventObserver.TAG, "addrSelected() onError " + httpError);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
            public void onProgress(int index, int index12) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
            public void onStart() {
            }
        });
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }

    public void onEvent(ChangeLocaleEvent changeLocaleEvent) {
        if (UnLog.D) {
            UnLog.d(TAG, "addrChangeLanguage() onEvent ");
        }
        ThreadManager.light().postDelay(new Runnable() { // from class: com.jingdong.common.utils.LanguageChangeEventObserver.1
            @Override // java.lang.Runnable
            public void run() {
                LanguageChangeEventObserver.this.addrChangeLanguage();
            }
        }, 200L);
    }
}
