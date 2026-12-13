package com.jingdong.common.utils;

import android.text.TextUtils;
import android.view.View;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jd.jdsdk.security.DesCbcCrypto;
import com.jd.lib.productdetail.core.protocol.PdLVBody;
import com.jingdong.common.entity.AddressBaseMode;
import com.jingdong.common.entity.AddressGlobal;
import com.jingdong.common.entity.DesCommonUtils;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.frame.JDHandler;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.ui.ILocationClickStateListener;
import com.jingdong.common.ui.JDAddressSelectView;
import com.jingdong.common.ui.OnLocationViewShowListener;
import com.jingdong.common.ui.address.entity.TabInfoBean;
import com.jingdong.common.utils.security.JDKeyStore;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.platform.lib.openapi.OpenApiHelper;
import java.util.ArrayList;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/utils/JDAddressSelectViewHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`flag`、`jsonObject`、`success`。
 *
 * <h3>成员方法（34 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>close</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>loadAddress</code></td><td>4</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onAddressSelected</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onHotCitySelected</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onTabSelected</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onThirdAddressHasNext</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onThirdAddressSelected</code></td><td>2</td></tr>
 * <tr><td>8</td><td>private</td><td><code>getDecrptedValue</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>showData</code></td><td>1</td></tr>
 * <tr><td>10</td><td>private</td><td><code>toList</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>back</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>destroy</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getView</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>queryThirdAddress</code></td><td>10</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>refresh</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>setData</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>setJMAHelper</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>setLocationFunctionSwitch</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>setLocationListener</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>setLocationViewShowListener</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>setOnAddressListener</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>setRequestCode</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>setSaveBusiness</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>setSceneId</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>setSource</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>setStyle</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>showAddress</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>showAddress</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>showAddress</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDAddressSelectViewHelper {
    private static final String TAG = "JDAddressSelectViewHelper";
    private JDAddressSelectView.OnAddressLoadCompletedListener listener;
    private JDAddressSelectView mJDAddressSelectView;
    private FragmentActivity mMyActivity;
    private OnAddressListener mOnAddressListener;
    private int mType;
    private int pluginVersion;
    private int requestCode;
    private String saveBusiness;
    private String skuId;
    private String source;
    private String tabId;
    private String sceneId = "basicShoppingProcess";
    private boolean mIsDestroy = false;
    private JDAddressSelectView.AddressHelper addressHelper = new JDAddressSelectView.AddressHelper() { // from class: com.jingdong.common.utils.JDAddressSelectViewHelper.1
        @Override // com.jingdong.common.ui.JDAddressSelectView.AddressHelper
        public void close() {
            if (JDAddressSelectViewHelper.this.mOnAddressListener != null) {
                JDAddressSelectViewHelper.this.mOnAddressListener.onClose();
            }
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0064  */
        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
        @Override // com.jingdong.common.ui.JDAddressSelectView.AddressHelper
        public void loadAddress(int index, String text2, AddressGlobal addressGlobal, JDAddressSelectView.OnAddressLoadCompletedListener onAddressLoadCompletedListener) {
            String text22;
            boolean flag2;
            if (index == 1) {
                text22 = "usualAddress";
            } else {
                if (index != 2) {
                    text22 = text2;
                    flag2 = index == 11;
                    JDAddressSelectViewHelper.this.listener = onAddressLoadCompletedListener;
                    if (index == 11 && !text22.equals("directStock")) {
                        JDAddressSelectViewHelper jDAddressSelectViewHelper = JDAddressSelectViewHelper.this;
                        jDAddressSelectViewHelper.queryThirdAddress(text22, index, jDAddressSelectViewHelper.skuId, String.valueOf(addressGlobal.getIdProvince()), String.valueOf(addressGlobal.getIdCity()), String.valueOf(addressGlobal.getIdArea()), String.valueOf(addressGlobal.getIdTown()), flag2, addressGlobal.isGangAoTai, addressGlobal.isForeignOverSea);
                        return;
                    }
                    if (onAddressLoadCompletedListener != null) {
                        onAddressLoadCompletedListener.onThirdAddressLoadCompleted(true, 11, null, null, null);
                    }
                    if (JDAddressSelectViewHelper.this.mOnAddressListener != null) {
                        JDAddressSelectViewHelper.this.mOnAddressListener.onSelectCompleted(index, addressGlobal, flag2);
                    }
                }
                text22 = "getProvinces";
            }
            JDAddressSelectViewHelper.this.listener = onAddressLoadCompletedListener;
            if (index == 11) {
            }
            if (onAddressLoadCompletedListener != null) {
                onAddressLoadCompletedListener.onThirdAddressLoadCompleted(true, 11, null, null, null);
            }
            if (JDAddressSelectViewHelper.this.mOnAddressListener != null) {
                JDAddressSelectViewHelper.this.mOnAddressListener.onSelectCompleted(index, addressGlobal, flag2);
            }
        }

        @Override // com.jingdong.common.ui.JDAddressSelectView.AddressHelper
        public void onAddressSelected(int index, AddressGlobal addressGlobal) {
            if (OKLog.D) {
                OKLog.d(JDAddressSelectViewHelper.TAG, " onAddressSelected_flag -->>  " + index);
            }
            if (JDAddressSelectViewHelper.this.mOnAddressListener != null) {
                JDAddressSelectViewHelper.this.mOnAddressListener.onAddressSelected(index, addressGlobal);
            }
        }

        @Override // com.jingdong.common.ui.JDAddressSelectView.AddressHelper
        public void onHotCitySelected(String text2, AddressGlobal addressGlobal) {
        }

        @Override // com.jingdong.common.ui.JDAddressSelectView.AddressHelper
        public void onTabSelected(String text2) {
        }

        @Override // com.jingdong.common.ui.JDAddressSelectView.AddressHelper
        public boolean onThirdAddressHasNext(int index, AddressBaseMode addressBaseMode) {
            return true;
        }

        @Override // com.jingdong.common.ui.JDAddressSelectView.AddressHelper
        public boolean onThirdAddressSelected(int index, AddressBaseMode addressBaseMode) {
            return true;
        }
    };
    private JDHandler mJDHandler = new JDHandler();

    public static class AddressEntity {
        public int flag;
        public JDJSONObject jsonObject;
        public boolean success;

        public AddressEntity(int index, boolean flag2, JDJSONObject jDJSONObject) {
            this.flag = index;
            this.success = flag2;
            this.jsonObject = jDJSONObject;
        }
    }

    public interface OnAddressListener {
        void onAddressSelected(int index, AddressGlobal addressGlobal);

        void onClose();

        void onLoadAddressed(boolean flag2, boolean flag12, AddressEntity addressEntity);

        void onSelectCompleted(int index, AddressGlobal addressGlobal, boolean flag2);
    }

    public JDAddressSelectViewHelper(FragmentActivity fragmentActivity, int index) {
        this.mType = 2;
        this.mMyActivity = fragmentActivity;
        JDAddressSelectView jDAddressSelectView = new JDAddressSelectView(this.mMyActivity);
        this.mJDAddressSelectView = jDAddressSelectView;
        jDAddressSelectView.initData(index, this.addressHelper);
        this.mType = index;
    }

    private static String getDecrptedValue(boolean flag2, boolean flag12, String text2) {
        try {
            String strGenerateKey = JDKeyStore.getInstance().generateKey(JDKeyStore.KEY_TYPE_3DES);
            if (flag2) {
                if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(strGenerateKey)) {
                    text2 = "";
                } else {
                    text2 = flag12 ? DesCbcCrypto.decrypt(text2, strGenerateKey, (byte[]) null) : DesCommonUtils.decryptThreeDESECB(text2, strGenerateKey);
                }
            }
            return text2;
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showData(AddressEntity addressEntity) {
        JDJSONObject jDJSONObject;
        if (this.mIsDestroy || addressEntity == null) {
            return;
        }
        if (OKLog.D) {
            String text2 = TAG;
            OKLog.d(text2, "onFinish flag -->> " + addressEntity.flag);
            OKLog.d(text2, "onFinish queryThirdAddressProvince isSucceed-->> " + addressEntity.success);
        }
        if (!addressEntity.success || (jDJSONObject = addressEntity.jsonObject) == null) {
            this.listener.onThirdAddressLoadCompleted(false, addressEntity.flag, null, null, null);
            OnAddressListener onAddressListener = this.mOnAddressListener;
            if (onAddressListener != null) {
                onAddressListener.onLoadAddressed(false, false, addressEntity);
                return;
            }
            return;
        }
        if (!jDJSONObject.isNull("usualAddress")) {
            this.listener.onFullAddressLoadCompleted(true, toList(addressEntity.jsonObject.optJSONArray("usualAddress"), addressEntity.jsonObject.optBoolean("isEncrypt")));
            OnAddressListener onAddressListener2 = this.mOnAddressListener;
            if (onAddressListener2 != null) {
                onAddressListener2.onLoadAddressed(true, true, addressEntity);
                return;
            }
            return;
        }
        if (addressEntity.jsonObject.isNull("addressList")) {
            if (addressEntity.jsonObject.optBoolean("toSkuDyInfo")) {
                JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
                if (jDAddressSelectView != null && !jDAddressSelectView.isClick) {
                    this.listener.onThirdAddressLoadCompleted(true, addressEntity.flag, null, null, null);
                    return;
                }
                this.listener.onThirdAddressLoadCompleted(true, 11, null, null, null);
                OnAddressListener onAddressListener3 = this.mOnAddressListener;
                if (onAddressListener3 != null) {
                    onAddressListener3.onSelectCompleted(addressEntity.flag, this.mJDAddressSelectView.getAddressGlobal(), false);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList<AddressBaseMode> list = AddressBaseMode.toList(addressEntity.jsonObject.optJSONArray("addressList"), 0);
        try {
            String string = addressEntity.jsonObject.getString("tabInfo");
            if (TextUtils.isEmpty(string)) {
                JDAddressSelectView.OnAddressLoadCompletedListener onAddressLoadCompletedListener = this.listener;
                int index = addressEntity.flag;
                onAddressLoadCompletedListener.onThirdAddressLoadCompleted(true, index == 1 ? 2 : index, list, null, null);
            } else {
                if (OKLog.D) {
                    OKLog.d(TAG, " tabInfo -->>  " + string);
                }
                List array = JDJSON.parseArray(string, TabInfoBean.class);
                if (array != null && array.size() > 1 && array.get(1) != null) {
                    this.tabId = ((TabInfoBean) array.get(1)).getTabId();
                }
                JDAddressSelectView.OnAddressLoadCompletedListener onAddressLoadCompletedListener2 = this.listener;
                int index12 = addressEntity.flag;
                onAddressLoadCompletedListener2.onThirdAddressLoadCompleted(true, index12 == 1 ? 2 : index12, list, new ArrayList<>(array), null);
            }
            OnAddressListener onAddressListener4 = this.mOnAddressListener;
            if (onAddressListener4 != null) {
                onAddressListener4.onLoadAddressed(true, false, addressEntity);
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    private ArrayList<AddressGlobal> toList(JDJSONArray jDJSONArray, boolean flag2) {
        ArrayList<AddressGlobal> arrayList = new ArrayList<>();
        if (jDJSONArray == null) {
            return arrayList;
        }
        for (int index = 0; index < jDJSONArray.size(); index++) {
            AddressGlobal addressGlobal = new AddressGlobal();
            JDJSONObject jDJSONObjectOptJSONObject = jDJSONArray.optJSONObject(index);
            if (jDJSONObjectOptJSONObject != null) {
                addressGlobal.setId(jDJSONObjectOptJSONObject.optLong("id"));
                addressGlobal.setIdProvince(jDJSONObjectOptJSONObject.optInt("provinceId"));
                addressGlobal.setIdCity(jDJSONObjectOptJSONObject.optInt("cityId"));
                addressGlobal.setIdArea(jDJSONObjectOptJSONObject.optInt("countyId"));
                addressGlobal.setIdTown(jDJSONObjectOptJSONObject.optInt("townId"));
                addressGlobal.setLatitude(jDJSONObjectOptJSONObject.optString(PdLVBody.GCLAT));
                addressGlobal.setLongitude(jDJSONObjectOptJSONObject.optString(PdLVBody.GCLNG));
                addressGlobal.setProvinceName(jDJSONObjectOptJSONObject.getString("provinceName"));
                addressGlobal.setCityName(jDJSONObjectOptJSONObject.getString("cityName"));
                addressGlobal.setAreaName(jDJSONObjectOptJSONObject.getString("areaName"));
                addressGlobal.setTownName(jDJSONObjectOptJSONObject.getString("townName"));
                boolean zOptBoolean = jDJSONObjectOptJSONObject.optBoolean("isDesCbc");
                String decrptedValue = getDecrptedValue(flag2, zOptBoolean, jDJSONObjectOptJSONObject.optString("fullAddress"));
                String decrptedValue2 = getDecrptedValue(flag2, zOptBoolean, jDJSONObjectOptJSONObject.optString("addressDetail"));
                String decrptedValue3 = getDecrptedValue(flag2, zOptBoolean, jDJSONObjectOptJSONObject.optString("shortAddressName"));
                addressGlobal.setAddressDetail(decrptedValue2);
                addressGlobal.setWhere(decrptedValue);
                addressGlobal.setShortAddressName(decrptedValue3);
                if (addressGlobal.getId() != 0) {
                    arrayList.add(addressGlobal);
                }
            }
        }
        return arrayList;
    }

    public boolean back() {
        JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
        if (jDAddressSelectView == null) {
            return false;
        }
        return jDAddressSelectView.back();
    }

    public void destroy() {
        this.mIsDestroy = true;
        JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
        if (jDAddressSelectView != null) {
            jDAddressSelectView.destroy();
        }
        this.listener = null;
        this.mOnAddressListener = null;
        this.mJDHandler = null;
    }

    public View getView() {
        return this.mJDAddressSelectView;
    }

    public void queryThirdAddress(String text2, final int index, String text22, String text3, String text4, String text5, String text6, boolean flag2, boolean flag12, boolean flag13) {
        HttpGroup httpGroupaAsynPool;
        if (OKLog.D) {
            OKLog.d(TAG, " action -->>  " + text2);
        }
        HttpSetting httpSetting = new HttpSetting();
        HttpGroup.OnAllListener onAllListener = new HttpGroup.OnAllListener() { // from class: com.jingdong.common.utils.JDAddressSelectViewHelper.2
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                final JDJSONObject fastJsonObject;
                if (JDAddressSelectViewHelper.this.mIsDestroy || (fastJsonObject = httpResponse.getFastJsonObject()) == null) {
                    return;
                }
                JDAddressSelectViewHelper.this.mJDHandler.post(new Runnable() { // from class: com.jingdong.common.utils.JDAddressSelectViewHelper.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (JDAddressSelectViewHelper.this.mIsDestroy) {
                            return;
                        }
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        JDAddressSelectViewHelper.this.showData(new AddressEntity(index, true, fastJsonObject));
                    }
                });
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                if (JDAddressSelectViewHelper.this.mIsDestroy || JDAddressSelectViewHelper.this.mOnAddressListener == null) {
                    return;
                }
                JDAddressSelectViewHelper.this.mOnAddressListener.onLoadAddressed(false, false, new AddressEntity(index, false, null));
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
            public void onProgress(int index12, int index13) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
            public void onStart() {
            }
        };
        if (this.mType == 2) {
            httpSetting.setFunctionId("thirdAddress");
        } else {
            httpSetting.setFunctionId("publicThirdAddress");
            int index12 = this.mType;
            if (index12 == 4) {
                httpSetting.putJsonParam("channel", "1");
            } else if (index12 == 1) {
                httpSetting.putJsonParam("channel", "2");
            }
        }
        if (!TextUtils.isEmpty(text22)) {
            httpSetting.putJsonParam("skuId", text22);
        }
        if ((flag13 || flag12) && text2.equals(JDAddressSelectView.OVRE_SEAS_ACTION)) {
            httpSetting.putJsonParam("tabId", this.tabId);
        }
        httpSetting.setUseFastJsonParser(true);
        httpSetting.putJsonParam("isReturnStock", Boolean.TRUE);
        httpSetting.putJsonParam("pluginVersion", Integer.valueOf(this.pluginVersion));
        httpSetting.putJsonParam("action", text2);
        httpSetting.putJsonParam("provinceId", text3);
        httpSetting.putJsonParam("cityId", text4);
        httpSetting.putJsonParam("countyId", text5);
        httpSetting.putJsonParam("townId", text6);
        if (flag2) {
            httpSetting.putJsonParam("changeUsual", "1");
        }
        httpSetting.setListener(onAllListener);
        httpSetting.setHost(Configuration.getUnionAddressHost());
        httpSetting.setNotifyUser(true);
        KeyEventDispatcher.Component component = this.mMyActivity;
        if (component instanceof IMyActivity) {
            httpGroupaAsynPool = ((IMyActivity) component).getHttpGroupaAsynPool();
            if (httpGroupaAsynPool == null) {
                return;
            }
        } else {
            httpGroupaAsynPool = HttpGroupUtils.getHttpGroupaAsynPool();
        }
        httpGroupaAsynPool.add(httpSetting);
    }

    public void refresh() {
        JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
        if (jDAddressSelectView != null) {
            jDAddressSelectView.refresh();
        }
    }

    public void setData(String text2, int index) {
        this.skuId = text2;
        this.pluginVersion = index;
    }

    public void setJMAHelper(JDAddressSelectView.JMAHelper jMAHelper) {
        JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
        if (jDAddressSelectView == null || jMAHelper == null) {
            return;
        }
        jDAddressSelectView.addJMAHelper(jMAHelper);
    }

    public void setLocationFunctionSwitch(boolean flag2, int index) {
        this.mJDAddressSelectView.setLocationFunction(flag2, index);
    }

    public void setLocationListener(ILocationClickStateListener iLocationClickStateListener) {
        JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
        if (jDAddressSelectView == null || iLocationClickStateListener == null) {
            return;
        }
        jDAddressSelectView.setLocationListener(iLocationClickStateListener);
    }

    public void setLocationViewShowListener(OnLocationViewShowListener onLocationViewShowListener) {
        JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
        if (jDAddressSelectView == null || onLocationViewShowListener == null) {
            return;
        }
        jDAddressSelectView.setLocationViewShowListener(onLocationViewShowListener);
    }

    public void setOnAddressListener(OnAddressListener onAddressListener) {
        this.mOnAddressListener = onAddressListener;
    }

    public JDAddressSelectViewHelper setRequestCode(int index) {
        this.requestCode = index;
        JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
        if (jDAddressSelectView != null) {
            jDAddressSelectView.setRequestCode(index);
        }
        return this;
    }

    public JDAddressSelectViewHelper setSaveBusiness(String text2) {
        this.saveBusiness = text2;
        JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
        if (jDAddressSelectView != null) {
            jDAddressSelectView.setSaveBusiness(text2);
        }
        return this;
    }

    public JDAddressSelectViewHelper setSceneId(String text2) {
        this.sceneId = text2;
        JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
        if (jDAddressSelectView != null) {
            jDAddressSelectView.setSceneId(text2);
        }
        return this;
    }

    public JDAddressSelectViewHelper setSource(String text2) {
        this.source = text2;
        JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
        if (jDAddressSelectView != null) {
            jDAddressSelectView.setSource(text2);
        }
        return this;
    }

    public void setStyle() {
        JDAddressSelectView jDAddressSelectView = this.mJDAddressSelectView;
        if (jDAddressSelectView != null) {
            jDAddressSelectView.setStyle();
        }
    }

    public void showAddress() {
        showAddress(false, false);
    }

    public JDAddressSelectViewHelper(FragmentActivity fragmentActivity, int index, boolean flag2) {
        this.mType = 2;
        this.mMyActivity = fragmentActivity;
        JDAddressSelectView jDAddressSelectView = new JDAddressSelectView(this.mMyActivity, flag2);
        this.mJDAddressSelectView = jDAddressSelectView;
        jDAddressSelectView.initData(index, this.addressHelper);
        this.mType = index;
    }

    public void showAddress(boolean flag2) {
        showAddress(false, flag2);
    }

    public void showAddress(boolean flag2, boolean flag12) {
        if (this.mJDAddressSelectView != null) {
            AddressGlobal addressGlobal = OpenApiHelper.getIAddressUtil().getAddressGlobal();
            this.mJDAddressSelectView.setTitleText(flag12);
            this.mJDAddressSelectView.setResource(flag2);
            this.mJDAddressSelectView.showAddress(addressGlobal);
        }
    }
}
