package com.jingdong.common.utils;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.cashierprepay.entity.PrePayUserActionInfo;
import com.jingdong.common.UnLog;
import com.jingdong.common.entity.AddressGlobal;
import com.jingdong.common.lbs.aoi.JDAoiListener;
import com.jingdong.common.lbs.jdlocation.JDLocationSDK;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.ui.UnAddressSelectUtils;
import com.jingdong.common.ui.address.entity.UnWebAddrInfo;
import com.jingdong.common.utils.inter.JDOverseasUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.constant.CartConstant;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.threadpool.ThreadManager;
import java.util.ArrayList;

/**
 * 逆向注释：`com/jingdong/common/utils/AddressNetUpdateUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCompleteAddrInfo</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getDefAddrUpdateType</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>8</td><td>private</td><td><code>updateAddrInfo</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>updateAddress</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onFail</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AddressNetUpdateUtil {
    private static final String FUNCTION_ID_REQUEST_COMPLETE_INFO = "address_cmpnt_completionAddressInfo";
    private static final String FUNCTION_ID_REQUEST_USER_DEF_ADDR = "address_cmpnt_getCacheAddress";
    private static final String PARAM_AOI = "aoiId";
    private static final String PARAM_POI = "poiId";
    static final String SOURCE_REMOTE_UPDATE_1 = "CompleteInfo";
    static final String SOURCE_REMOTE_UPDATE_2 = "CompleteInfouser";
    static final String SOURCE_REMOTE_UPDATE_3 = "CompleteInfoFLA";
    static final String SOURCE_REMOTE_UPDATE_4 = "addrCacheWidget";
    static final String SOURCE_REMOTE_UPDATE_HOME = "indexApp2";
    static final String SOURCE_UNI_WIDGET_UPDATE_ADDR = "address";
    private static final String TAG = "AddressNetUpdateUtil";
    static ArrayList<String> validUpdateSources;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        validUpdateSources = arrayList;
        arrayList.add("address");
        validUpdateSources.add(SOURCE_REMOTE_UPDATE_1);
        validUpdateSources.add(SOURCE_REMOTE_UPDATE_2);
        validUpdateSources.add(SOURCE_REMOTE_UPDATE_3);
        validUpdateSources.add(SOURCE_REMOTE_UPDATE_4);
        validUpdateSources.add(SOURCE_REMOTE_UPDATE_HOME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static UnWebAddrInfo getCompleteAddrInfo(JDJSONObject jDJSONObject, boolean flag, String text2) {
        String dESDecryptedValue;
        String dESDecryptedValue2;
        String dESDecryptedValue3;
        if (jDJSONObject == null) {
            return null;
        }
        UnWebAddrInfo unWebAddrInfo = (UnWebAddrInfo) jDJSONObject.toJavaObject(UnWebAddrInfo.class);
        if (unWebAddrInfo != null) {
            unWebAddrInfo.shortAddressName = jDJSONObject.optString("shortAddress");
            if (flag) {
                dESDecryptedValue = AddressEncryptUtil.getDESDecryptedValue(jDJSONObject.optString("latitudeString"), text2);
                dESDecryptedValue3 = AddressEncryptUtil.getDESDecryptedValue(jDJSONObject.optString("longitudeString"), text2);
                dESDecryptedValue2 = AddressEncryptUtil.getDESDecryptedValue(jDJSONObject.optString("name"), text2);
            } else {
                dESDecryptedValue = "";
                dESDecryptedValue2 = "";
                dESDecryptedValue3 = dESDecryptedValue2;
            }
            unWebAddrInfo.latitude = CommonUtils.parseDouble(dESDecryptedValue, unWebAddrInfo.latitude);
            unWebAddrInfo.longitude = CommonUtils.parseDouble(dESDecryptedValue3, unWebAddrInfo.longitude);
            unWebAddrInfo.addressDefault = unWebAddrInfo.isDefault;
            unWebAddrInfo.isDefault = false;
            unWebAddrInfo.name = dESDecryptedValue2;
        }
        return unWebAddrInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getDefAddrUpdateType(int index) {
        return 5 == index ? 5 : 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$requestDefUserAddr$0(String text2, final int index) {
        Pair<String, String> addrReqKeys = AddressEncryptUtil.getAddrReqKeys();
        final String text22 = (String) addrReqKeys.first;
        String text3 = (String) addrReqKeys.second;
        if (UnLog.D) {
            UnLog.d(TAG, "requestDefUserAddr()  rawKey:" + text22 + "  encryptKey:" + text3);
        }
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setFunctionId(FUNCTION_ID_REQUEST_USER_DEF_ADDR);
        httpSetting.setUseFastJsonParser(true);
        httpSetting.putJsonParam("tenantCode", "indexStartup");
        httpSetting.putJsonParam("scval", "indexStartup");
        httpSetting.putJsonParam("pin", text2);
        httpSetting.putJsonParam("token", AddressEncryptUtil.ADDR_REQ_TOKEN);
        httpSetting.putJsonParam("serialNumber", text3);
        httpSetting.putJsonParam("keyId", "1");
        if (5 == index) {
            httpSetting.putJsonParam("areaCode", jd.wjlogin_sdk.q.f.field59318);
        }
        httpSetting.setHost(Configuration.getUnionAddressHost());
        httpSetting.setListener(new HttpGroup.OnAllListener() { // from class: com.jingdong.common.utils.AddressNetUpdateUtil.2
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                JDJSONObject fastJsonObject;
                UnWebAddrInfo unWebAddrInfo;
                if (httpResponse == null || (fastJsonObject = httpResponse.getFastJsonObject()) == null) {
                    return;
                }
                try {
                    String strOptString = fastJsonObject.optString("code");
                    String strOptString2 = fastJsonObject.optString("message");
                    if (UnLog.D) {
                        UnLog.d(AddressNetUpdateUtil.TAG, "requestDefUserAddr  onEnd code:");
                    }
                    if (!"0".equals(strOptString)) {
                        if (UnLog.D) {
                            UnLog.d(AddressNetUpdateUtil.TAG, "requestDefUserAddr() code not equals 0,return!!!  message::" + strOptString2 + "  code::" + strOptString);
                            return;
                        }
                        return;
                    }
                    JDJSONObject jDJSONObjectOptJSONObject = fastJsonObject.optJSONObject("body");
                    if (jDJSONObjectOptJSONObject != null && (unWebAddrInfo = AddressUtil.getUnWebAddrInfo(jDJSONObjectOptJSONObject, true, text22)) != null && !PrePayUserActionInfo.ACTION_UNKNOWN.equals(jDJSONObjectOptJSONObject.optString(CartConstant.KEY_ADDRESS_ID, PrePayUserActionInfo.ACTION_UNKNOWN))) {
                        AddressGlobal addressGlobalUnWebAddrInfoToAddressGlobal = UnAddressSelectUtils.unWebAddrInfoToAddressGlobal(unWebAddrInfo);
                        Boolean bool = Boolean.TRUE;
                        addressGlobalUnWebAddrInfoToAddressGlobal.setIsUserAddress(bool);
                        addressGlobalUnWebAddrInfoToAddressGlobal.setAddressNotUserChecked(Boolean.FALSE);
                        addressGlobalUnWebAddrInfoToAddressGlobal.setHasVerified(bool);
                        addressGlobalUnWebAddrInfoToAddressGlobal.setSource(AddressNetUpdateUtil.SOURCE_REMOTE_UPDATE_4);
                        AddressUtil.updateAddressGlobal(addressGlobalUnWebAddrInfoToAddressGlobal, System.currentTimeMillis(), null, false, AddressNetUpdateUtil.getDefAddrUpdateType(index));
                    }
                } catch (Throwable unused) {
                    if (UnLog.D) {
                        UnLog.d(AddressNetUpdateUtil.TAG, "requestDefUserAddr() parse error");
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                if (UnLog.D) {
                    UnLog.d(AddressNetUpdateUtil.TAG, "requestDefUserAddr() onError ");
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
            public void onProgress(int index12, int index13) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
            public void onStart() {
            }
        });
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }

    static void requestDefUserAddr(final int index) {
        if (2 != index || (AddrSwitcher.useReqDefAddr() && JDOverseasUtil.getCurrentOverseasArea() <= 0)) {
            if (5 != index || AddrSwitcher.useAreaChangeRequest()) {
                final String userPin = LoginUserBase.getUserPin();
                if (!TextUtils.isEmpty(userPin)) {
                    ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            AddressNetUpdateUtil.lambda$requestDefUserAddr$0(userPin, index);
                        }
                    }, "addr_request");
                } else if (UnLog.D) {
                    UnLog.d(TAG, "requestDefUserAddr() return,has not login!!!");
                }
            }
        }
    }

    private static void updateAddrInfo(AddressGlobal addressGlobal, UnWebAddrInfo unWebAddrInfo) {
        if (unWebAddrInfo == null) {
            return;
        }
        if (addressGlobal.isForeignOverSea || addressGlobal.isGangAoTai) {
            addressGlobal.areaCode = unWebAddrInfo.areaCode;
            addressGlobal.nameCode = unWebAddrInfo.nameCode;
            if (UnLog.D) {
                UnLog.d(TAG, "updateAddrInfo() foreign/gangAoTai update nameCode&areaCode, nameCode:" + unWebAddrInfo.nameCode + "  areaCode:" + unWebAddrInfo.areaCode);
                return;
            }
            return;
        }
        addressGlobal.setId(unWebAddrInfo.addressId);
        addressGlobal.setIdProvince(unWebAddrInfo.provinceId);
        addressGlobal.setIdCity(unWebAddrInfo.cityId);
        addressGlobal.setIdArea(unWebAddrInfo.countyId);
        addressGlobal.setIdTown(unWebAddrInfo.townId);
        addressGlobal.setProvinceName(unWebAddrInfo.provinceName);
        addressGlobal.setCityName(unWebAddrInfo.cityName);
        addressGlobal.setAreaName(unWebAddrInfo.countyName);
        addressGlobal.setTownName(unWebAddrInfo.townName);
        addressGlobal.setShortAddressName(unWebAddrInfo.shortAddressName);
        addressGlobal.setLatitude(String.valueOf(unWebAddrInfo.latitude));
        addressGlobal.setLongitude(String.valueOf(unWebAddrInfo.longitude));
        addressGlobal.setSource(unWebAddrInfo.source);
        addressGlobal.setName(unWebAddrInfo.name);
        addressGlobal.setMobile(unWebAddrInfo.mobile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateAddress(UnWebAddrInfo unWebAddrInfo, String text2) {
        AddressGlobal addressGlobal = AddressUtil.getAddressGlobal();
        if (UnLog.D) {
            UnLog.d(TAG, "updateAddress timeStamp=" + text2 + " addressGlobal.getTimeStamp=" + addressGlobal.getTimeStamp());
        }
        if (TextUtils.equals(text2, addressGlobal.getTimeStamp() + "")) {
            updateAddrInfo(addressGlobal, unWebAddrInfo);
            addressGlobal.setHasVerified(Boolean.TRUE);
            AddressUtil.updateAddressGlobalFromValidate(addressGlobal, 6);
        }
    }

    static void updateAddressWithNet(AddressGlobal addressGlobal, int index, boolean flag) {
        boolean zCanReqCompleteAddr = AddrSwitcher.canReqCompleteAddr(addressGlobal, index, flag);
        if (UnLog.D) {
            UnLog.d(TAG, "updateAddressWithNet can:" + zCanReqCompleteAddr);
        }
        if (zCanReqCompleteAddr) {
            Pair<String, String> addrReqKeys = AddressEncryptUtil.getAddrReqKeys();
            final String text2 = (String) addrReqKeys.first;
            String text22 = (String) addrReqKeys.second;
            if (UnLog.D) {
                UnLog.d(TAG, "updateAddressWithNet()  rawKey:" + text2 + "  encryptKey:" + text22);
            }
            HttpSetting httpSetting = new HttpSetting();
            httpSetting.setPost(true);
            httpSetting.setFunctionId(FUNCTION_ID_REQUEST_COMPLETE_INFO);
            httpSetting.putJsonParam("scval", "indexStartup");
            httpSetting.putJsonParam("token", "1ZzWzgPUn750RsqO+rl/M1wjKFpmxCq4");
            httpSetting.putJsonParam("serialNumber", text22);
            httpSetting.putJsonParam("keyId", "1");
            httpSetting.putJsonParam("clientRequestId", Long.valueOf(addressGlobal.getTimeStamp()));
            httpSetting.putJsonParam(CartConstant.KEY_ADDRESS_ID, Long.valueOf(addressGlobal.getId()));
            httpSetting.putJsonParam("longitude", Double.valueOf(CommonUtils.parseDouble(addressGlobal.getLongitude(), HourlyGoAddressHelper.ADDRESS_INVALID)));
            httpSetting.putJsonParam("latitude", Double.valueOf(CommonUtils.parseDouble(addressGlobal.getLatitude(), HourlyGoAddressHelper.ADDRESS_INVALID)));
            httpSetting.putJsonParam("longitudeString", AddressEncryptUtil.encryptDESCBC(addressGlobal.getLongitude(), text2));
            httpSetting.putJsonParam("latitudeString", AddressEncryptUtil.encryptDESCBC(addressGlobal.getLatitude(), text2));
            httpSetting.putJsonParam("provinceId", Integer.valueOf(addressGlobal.getIdProvince()));
            httpSetting.putJsonParam("provinceName", addressGlobal.getProvinceName());
            httpSetting.putJsonParam("cityId", Integer.valueOf(addressGlobal.getIdCity()));
            httpSetting.putJsonParam("cityName", addressGlobal.getCityName());
            httpSetting.putJsonParam("countyId", Integer.valueOf(addressGlobal.getIdArea()));
            httpSetting.putJsonParam("countyName", addressGlobal.getAreaName());
            httpSetting.putJsonParam("townId", Integer.valueOf(addressGlobal.getIdTown()));
            httpSetting.putJsonParam("townName", addressGlobal.getTownName());
            httpSetting.putJsonParam("shortAddress", addressGlobal.getShortAddressName());
            httpSetting.putJsonParam("source", addressGlobal.getSource());
            httpSetting.putJsonParam("name", addressGlobal.getName());
            httpSetting.putJsonParam("mobile", addressGlobal.getMobile());
            httpSetting.setHost(Configuration.getUnionAddressHost());
            httpSetting.setUseFastJsonParser(true);
            httpSetting.setListener(new HttpGroup.OnAllListener() { // from class: com.jingdong.common.utils.AddressNetUpdateUtil.1
                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
                public void onEnd(HttpResponse httpResponse) {
                    JDJSONObject fastJsonObject;
                    UnWebAddrInfo completeAddrInfo;
                    Object obj;
                    if (UnLog.D) {
                        UnLog.d(AddressNetUpdateUtil.TAG, "updateAddressWithNet() onEnd ");
                    }
                    if (httpResponse == null || (fastJsonObject = httpResponse.getFastJsonObject()) == null) {
                        return;
                    }
                    try {
                        String strOptString = fastJsonObject.optString("code");
                        String strOptString2 = fastJsonObject.optString("message");
                        if (UnLog.D) {
                            UnLog.d(AddressNetUpdateUtil.TAG, "updateAddressWithNet  onEnd code:");
                        }
                        if ("0".equals(strOptString)) {
                            JDJSONObject jDJSONObjectOptJSONObject = fastJsonObject.optJSONObject("body");
                            if (jDJSONObjectOptJSONObject == null || (completeAddrInfo = AddressNetUpdateUtil.getCompleteAddrInfo(jDJSONObjectOptJSONObject, true, text2)) == null || (obj = jDJSONObjectOptJSONObject.get("clientRequestId")) == null) {
                                return;
                            }
                            AddressNetUpdateUtil.updateAddress(completeAddrInfo, String.valueOf(obj));
                            return;
                        }
                        if (UnLog.D) {
                            UnLog.d(AddressNetUpdateUtil.TAG, "updateAddressWithNet() code not equals 0,return!!!  message::" + strOptString2 + "  code::" + strOptString);
                        }
                    } catch (Throwable unused) {
                        if (UnLog.D) {
                            UnLog.d(AddressNetUpdateUtil.TAG, "updateAddressWithNet() parse error");
                        }
                    }
                }

                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
                public void onError(HttpError httpError) {
                    if (UnLog.D) {
                        UnLog.d(AddressNetUpdateUtil.TAG, "updateAddressWithNet() onError ");
                    }
                }

                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
                public void onProgress(int index12, int index13) {
                }

                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
                public void onStart() {
                }
            });
            HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
        }
    }

    static void updateAoi(AddressGlobal addressGlobal) {
        if (AddrSwitcher.useUpdateAoi()) {
            final String longitude = addressGlobal.getLongitude();
            final String latitude = addressGlobal.getLatitude();
            double d11 = CommonUtils.parseDouble(longitude, HourlyGoAddressHelper.ADDRESS_INVALID);
            double d12 = CommonUtils.parseDouble(latitude, HourlyGoAddressHelper.ADDRESS_INVALID);
            if (UnAddressSelectUtils.isValidLngLat(d11, d12)) {
                try {
                    JDLocationSDK.getInstance().latLngToAoi(JdSdk.getInstance().getApplicationContext(), d12, d11, new JDAoiListener() { // from class: com.jingdong.common.utils.AddressNetUpdateUtil.3
                        @Override // com.jingdong.common.lbs.aoi.JDAoiListener
                        public void onFail(String text2) {
                            if (UnLog.D) {
                                UnLog.d(AddressNetUpdateUtil.TAG, "updateApiPoi onFail " + text2);
                            }
                        }

                        @Override // com.jingdong.common.lbs.aoi.JDAoiListener
                        public void onSuccess(String text2) {
                            AddressGlobal addressGlobal2 = AddressUtil.getAddressGlobal();
                            String latitude2 = addressGlobal2.getLatitude();
                            String longitude2 = addressGlobal2.getLongitude();
                            if (!TextUtils.equals(latitude, latitude2) || !TextUtils.equals(longitude, longitude2)) {
                                if (UnLog.D) {
                                    UnLog.d(AddressNetUpdateUtil.TAG, "updateApiPoi success not equals " + addressGlobal2);
                                    return;
                                }
                                return;
                            }
                            addressGlobal2.setAoiInfo(text2);
                            if (UnLog.D) {
                                UnLog.d(AddressNetUpdateUtil.TAG, "updateApiPoi onSuccess lat&lng equals  " + addressGlobal2);
                            }
                            AddressUtil.updateAddressGlobalFromValidate(addressGlobal2, 7);
                        }
                    });
                } catch (Throwable error2) {
                    if (UnLog.D) {
                        UnLog.d(TAG, "updateApiPoi error " + error2);
                    }
                }
            }
        }
    }
}
