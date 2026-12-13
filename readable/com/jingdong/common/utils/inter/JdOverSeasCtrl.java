package com.jingdong.common.utils.inter;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jd.sdk.language.Language;
import com.jd.sdk.language.MultiLanguageManager;
import com.jingdong.app.mall.home.utils.HomeLibUtils;
import com.jingdong.app.mall.home.utils.HomeLogPrint;
import com.jingdong.app.mall.home.utils.HomeMobileConfig;
import com.jingdong.common.area.JdAreaInfo;
import com.jingdong.common.area.JdAreaUtils;
import com.jingdong.common.area.JdCurrencyInfo;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.utils.CommonBase;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import r70.v;

/**
 * 逆向注释：`com/jingdong/common/utils/inter/JdOverSeasCtrl.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`areaCode`、`areaCodeStr`、`areaEngName`、`areaEngShortName`、`areaHkName`、`areaName`、`cityEnName`、`cityHkName`、`cityId`、`cityName`、`provinceEnName`、`provinceHkName`。
 *
 * <h3>成员方法（37 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>addDef</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getAreaName</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getCityName</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDefCurrency</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getDefLanguage</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getDefLanguageConfig</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getLanguageList</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getProvinceName</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getShortName</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>init</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isInvalid</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>matchLanguage</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>14</td><td>private</td><td><code>initCurrency</code></td><td>1</td></tr>
 * <tr><td>15</td><td>private</td><td><code>initData</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>isDebug</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>log</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>parseAreaList</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>parseCurrencyList</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>clearState</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getCurrencyInfo</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getCurrencyList</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getDataObj</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getInfo</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getmOverseasInfoList</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>isShowCurrency</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>isShowLanguage</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>onGlobalAddressChanged</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>requestOverseasList</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>setShowCurrency</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>setShowLanguage</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>showOrInLanguage</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>startCheck</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>tryRequestOverseasInfo</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JdOverSeasCtrl {
    private static final String TAG = "JdOverSeasCtrl";
    private IState iState;
    private final AtomicBoolean inRequest;
    private List<JdCurrencyInfo> mCurrencyList;
    private JDJSONObject mDataObj;
    private String mInfoPin;
    private List<OverseasInfo> mOverseasInfoList;
    private boolean showCurrency;
    private boolean showLanguage;
    private boolean unShowCurrency;
    private boolean unShowLanguage;

    public interface IState {
        void onRequestEnd();
    }

    private static class Instance {
        static JdOverSeasCtrl sInstance = new JdOverSeasCtrl();

        private Instance() {
        }
    }

    public static class OverseasInfo {
        public int areaCode;
        public String areaCodeStr;
        public String areaEngName;
        public String areaEngShortName;
        public String areaHkName;
        public String areaName;
        public String cityEnName;
        public String cityHkName;
        public int cityId;
        public String cityName;
        private String defCurrency;
        private Language defLanguage;
        private final Language[] languageArr = new Language[8];
        public String provinceEnName;
        public String provinceHkName;
        public int provinceId;
        public String provinceName;
        public boolean showCurrency;
        public boolean showDialog;
        public boolean showLanguage;
        public boolean supportEng;

        private void addDef() {
            if (JdOverSeasCtrl.isDebug() && this.languageArr[1] == null) {
                this.showLanguage = true;
                if (JdAreaUtils.sHkInfo.getAreaCode() == this.areaCode) {
                    this.languageArr[1] = Language.zh_rHK;
                } else if (JdAreaUtils.sLandInfo.getAreaCode() == this.areaCode) {
                    this.languageArr[1] = Language.en_rUS;
                }
            }
        }

        public String getAreaName(Language language) {
            String text2 = this.areaName;
            if (language == Language.zh_rHK) {
                text2 = this.areaHkName;
            } else if (language == Language.en_rUS) {
                text2 = this.areaEngName;
            }
            return TextUtils.isEmpty(text2) ? this.areaName : text2;
        }

        public String getCityName() {
            String text2 = this.cityName;
            if (MultiLanguageManager.getInstance().getCurrentLanguage() == Language.zh_rHK) {
                text2 = this.cityHkName;
            } else if (MultiLanguageManager.getInstance().getCurrentLanguage() == Language.en_rUS) {
                text2 = this.cityEnName;
            }
            return !TextUtils.isEmpty(text2) ? text2 : this.cityName;
        }

        public JdCurrencyInfo getDefCurrency() {
            return JdOverSeasCtrl.getInstance().getCurrencyInfo(this.defCurrency);
        }

        @NonNull
        public Language getDefLanguage() {
            return !JdOverSeasCtrl.getInstance().isShowLanguage() ? Language.zh_rCN : matchLanguage(MultiLanguageManager.getInstance().getCurrentLanguage());
        }

        @NonNull
        public Language getDefLanguageConfig() {
            return this.defLanguage;
        }

        public Language[] getLanguageList() {
            return this.languageArr;
        }

        public String getProvinceName() {
            String text2 = this.provinceName;
            if (MultiLanguageManager.getInstance().getCurrentLanguage() == Language.zh_rHK) {
                text2 = this.provinceHkName;
            } else if (MultiLanguageManager.getInstance().getCurrentLanguage() == Language.en_rUS) {
                text2 = this.provinceEnName;
            }
            return !TextUtils.isEmpty(text2) ? text2 : this.provinceName;
        }

        public String getShortName(Language language) {
            String text2 = this.areaName;
            if (language == Language.zh_rHK) {
                return this.areaHkName;
            }
            return language == Language.en_rUS ? this.areaEngShortName : text2;
        }

        public void init(JDJSONObject jDJSONObject) {
            if (jDJSONObject == null) {
                return;
            }
            this.areaCode = jDJSONObject.optInt("homeAreaCode");
            this.areaCodeStr = jDJSONObject.optString("areaCodeStr");
            this.supportEng = this.areaCode == 0 || TextUtils.equals("1", jDJSONObject.optString("supportEng"));
            this.areaName = jDJSONObject.optString("areaName");
            String strOptString = jDJSONObject.optString("areaHkName");
            this.areaHkName = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                this.areaHkName = this.areaName;
            }
            String strOptString2 = jDJSONObject.optString("engName");
            this.areaEngName = strOptString2;
            if (TextUtils.isEmpty(strOptString2)) {
                this.areaEngName = this.areaName;
            }
            String strOptString3 = jDJSONObject.optString("engShortName");
            this.areaEngShortName = strOptString3;
            if (TextUtils.isEmpty(strOptString3)) {
                this.areaEngShortName = this.areaName;
            }
            this.provinceId = jDJSONObject.optInt("area1Id", -1);
            this.provinceName = jDJSONObject.optString("area1Name");
            this.provinceHkName = jDJSONObject.optString("area1HkName");
            this.provinceEnName = jDJSONObject.optString("area1EnName");
            this.cityId = jDJSONObject.optInt("area2Id", -1);
            this.cityName = jDJSONObject.optString("area2Name");
            this.cityHkName = jDJSONObject.optString("area2HkName");
            this.cityEnName = jDJSONObject.optString("area2EnName");
            this.defCurrency = jDJSONObject.optString("defCurrency");
            this.showDialog = TextUtils.equals(jDJSONObject.optString("instlLangGuide"), "1");
            this.showCurrency = TextUtils.equals(jDJSONObject.optString("showCurrency"), "1");
            if (TextUtils.equals(jDJSONObject.optString("showZhLang"), "1")) {
                Language language = Language.en_rUS;
                this.defLanguage = language;
                this.languageArr[0] = language;
                return;
            }
            Language language2 = JdAreaUtils.getLanguage(jDJSONObject.optString("defLanguage"));
            if (language2 == null) {
                language2 = Language.zh_rCN;
            }
            this.defLanguage = language2;
            String strOptString4 = jDJSONObject.optString("languages");
            if (TextUtils.isEmpty(strOptString4)) {
                addDef();
                return;
            }
            String[] strArrSplit = TextUtils.split(strOptString4, ",");
            int length = strArrSplit.length;
            for (int index = 0; index < length; index++) {
                String text2 = strArrSplit[index];
                if (!TextUtils.isEmpty(text2)) {
                    this.languageArr[index] = JdAreaUtils.getLanguage(text2);
                }
            }
            this.showLanguage = this.languageArr[1] != null;
            addDef();
        }

        public boolean isInvalid() {
            return this.provinceId == -1 || TextUtils.isEmpty(this.provinceName) || this.cityId == -1 || TextUtils.isEmpty(this.cityName);
        }

        public Language matchLanguage(Language language) {
            for (Language language2 : this.languageArr) {
                if (language2 != null && language2 == language) {
                    return language;
                }
            }
            return this.defLanguage;
        }
    }

    private JdOverSeasCtrl() {
        this.inRequest = new AtomicBoolean(false);
        this.mOverseasInfoList = Collections.emptyList();
        this.mCurrencyList = Collections.emptyList();
    }

    public static JdOverSeasCtrl getInstance() {
        return Instance.sInstance;
    }

    private void initCurrency(OverseasInfo overseasInfo) {
        if (overseasInfo == null || !overseasInfo.showCurrency || CommonBase.getBooleanFromPreference("CurrencyHasInit", Boolean.FALSE).booleanValue()) {
            return;
        }
        CommonBase.putBooleanToPreference("CurrencyHasInit", Boolean.TRUE);
        MultiLanguageManager.getInstance().changeCurrency(getCurrencyInfo(overseasInfo.defCurrency).getCode(), false);
    }

    private void initData() {
        if (this.inRequest.getAndSet(true) || HomeMobileConfig.isConfigOpen("unRequestOverseasInfo1362", true, true)) {
            return;
        }
        JDOverseasUtil.updateGlobalAddress();
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setFunctionId("homeArea");
        httpSetting.setHost(HomeLibUtils.getHomeHost());
        httpSetting.setEffect(0);
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.inter.JdOverSeasCtrl.1
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                JDJSONObject fastJsonObject;
                JDJSONObject jDJSONObjectOptJSONObject;
                JdOverSeasCtrl.this.inRequest.set(false);
                if (httpResponse == null || (fastJsonObject = httpResponse.getFastJsonObject()) == null || (jDJSONObjectOptJSONObject = fastJsonObject.optJSONObject("data")) == null) {
                    return;
                }
                JdOverSeasCtrl.this.mDataObj = jDJSONObjectOptJSONObject;
                JdOverSeasCtrl.this.unShowLanguage = TextUtils.equals(jDJSONObjectOptJSONObject.optString("languageSwitch"), "0");
                JdOverSeasCtrl.this.unShowCurrency = TextUtils.equals(jDJSONObjectOptJSONObject.optString("currencySwitch"), "0");
                JDJSONArray jDJSONArrayOptJSONArray = jDJSONObjectOptJSONObject.optJSONArray("homeAreaList");
                if (jDJSONArrayOptJSONArray == null || jDJSONArrayOptJSONArray.isEmpty()) {
                    return;
                }
                JdOverSeasCtrl.this.parseCurrencyList(jDJSONObjectOptJSONObject.optJSONArray("currencyList"));
                JdOverSeasCtrl.this.parseAreaList(jDJSONArrayOptJSONArray);
                if (JdOverSeasCtrl.this.iState != null) {
                    JdOverSeasCtrl.this.iState.onRequestEnd();
                }
                JdOverSeasCtrl.log("请求站点地址列表成功");
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                JdOverSeasCtrl.this.inRequest.set(false);
                if (JdOverSeasCtrl.this.iState != null) {
                    JdOverSeasCtrl.this.iState.onRequestEnd();
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
            }
        });
        this.mInfoPin = LoginUserBase.getUserPin();
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isDebug() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void log(String text2) {
        HomeLogPrint.d(TAG, text2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseAreaList(JDJSONArray jDJSONArray) {
        this.mOverseasInfoList = new ArrayList();
        String currentSite = MultiLanguageManager.getInstance().getCurrentSite();
        OverseasInfo overseasInfo = null;
        for (int index = 0; index < jDJSONArray.size(); index++) {
            JDJSONObject jDJSONObjectOptJSONObject = jDJSONArray.optJSONObject(index);
            OverseasInfo overseasInfo2 = new OverseasInfo();
            overseasInfo2.init(jDJSONObjectOptJSONObject);
            this.mOverseasInfoList.add(overseasInfo2);
            JdAreaUtils.getInstance().addAreaInfo(new JdAreaInfo(overseasInfo2));
            setShowLanguage(overseasInfo2.showLanguage);
            setShowCurrency(overseasInfo2.showCurrency);
            if (TextUtils.equals(currentSite, overseasInfo2.areaCodeStr)) {
                initCurrency(overseasInfo2);
                overseasInfo = overseasInfo2;
            }
        }
        if (HomeMobileConfig.isConfigOpen("unResetSiteLanguage")) {
            return;
        }
        Language currentLanguage = MultiLanguageManager.getInstance().getCurrentLanguage();
        Language languageMatchLanguage = overseasInfo == null ? Language.zh_rCN : overseasInfo.matchLanguage(currentLanguage);
        if (overseasInfo == null || currentLanguage != languageMatchLanguage) {
            JdAreaInfo jdAreaInfo = overseasInfo == null ? JdAreaUtils.sOverseasInfo : new JdAreaInfo(overseasInfo);
            jdAreaInfo.setLanguage(languageMatchLanguage);
            JdAreaUtils.getInstance().changeAreaInfo(jdAreaInfo);
        }
        if (isShowCurrency()) {
            return;
        }
        MultiLanguageManager.getInstance().changeCurrency(JdCurrencyInfo.sDefCurrency.getCode(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseCurrencyList(JDJSONArray jDJSONArray) {
        this.mCurrencyList = new ArrayList();
        if (jDJSONArray == null || jDJSONArray.isEmpty()) {
            return;
        }
        for (int index = 0; index < jDJSONArray.size(); index++) {
            JDJSONObject jDJSONObjectOptJSONObject = jDJSONArray.optJSONObject(index);
            if (jDJSONObjectOptJSONObject != null) {
                JdCurrencyInfo jdCurrencyInfo = new JdCurrencyInfo(jDJSONObjectOptJSONObject);
                JdCurrencyInfo.addCurrency(jdCurrencyInfo);
                this.mCurrencyList.add(jdCurrencyInfo);
            }
        }
    }

    public void clearState() {
        this.iState = null;
    }

    public JdCurrencyInfo getCurrencyInfo(String text2) {
        return JdCurrencyInfo.getCurrency(text2);
    }

    public List<JdCurrencyInfo> getCurrencyList() {
        return this.mCurrencyList;
    }

    public JDJSONObject getDataObj() {
        if (this.mDataObj != null) {
            JDJSONObject jDJSONObject = new JDJSONObject();
            jDJSONObject.put(v.CURRENCY_EN, (Object) MultiLanguageManager.getInstance().getCurrentCurrency());
            jDJSONObject.put(v.LANGUAGE_EN, (Object) MultiLanguageManager.getInstance().getCurrentLanguage().getAlias());
            jDJSONObject.put("Site", (Object) MultiLanguageManager.getInstance().getCurrentSite());
            this.mDataObj.put("appInfo", (Object) jDJSONObject);
        }
        return this.mDataObj;
    }

    public OverseasInfo getInfo(int index) {
        for (OverseasInfo overseasInfo : this.mOverseasInfoList) {
            if (overseasInfo.areaCode == index) {
                return overseasInfo;
            }
        }
        return null;
    }

    public List<OverseasInfo> getmOverseasInfoList() {
        return this.mOverseasInfoList;
    }

    public boolean isShowCurrency() {
        return !this.unShowCurrency && this.showCurrency;
    }

    public boolean isShowLanguage() {
        return !this.unShowLanguage && (this.showLanguage || isDebug());
    }

    @Deprecated
    public void onGlobalAddressChanged() {
    }

    public void requestOverseasList(IState iState) {
        List<OverseasInfo> list;
        this.iState = iState;
        if (!TextUtils.equals(LoginUserBase.getUserPin(), this.mInfoPin) || (list = this.mOverseasInfoList) == null || list.isEmpty()) {
            initData();
            return;
        }
        IState iState2 = this.iState;
        if (iState2 != null) {
            iState2.onRequestEnd();
        }
    }

    public void setShowCurrency(boolean flag) {
        this.showCurrency = flag | this.showCurrency;
    }

    public void setShowLanguage(boolean flag) {
        this.showLanguage = flag | this.showLanguage;
    }

    public boolean showOrInLanguage() {
        return MultiLanguageManager.getInstance().getCurrentLanguage() != Language.zh_rCN || isShowLanguage();
    }

    public void startCheck() {
        tryRequestOverseasInfo(JDOverseasUtil.getCurrentOverseasArea());
    }

    public void tryRequestOverseasInfo(int index) {
        if (index <= 0) {
            return;
        }
        List<OverseasInfo> list = this.mOverseasInfoList;
        if (list == null || list.isEmpty()) {
            initData();
        }
    }
}
