package com.jingdong.common.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.cleanmvp.common.BaseEvent;
import com.jingdong.common.R;
import com.jingdong.common.entity.personal.PersonalConstants;
import com.jingdong.common.login.LoginEvent;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.unification.i18n.UnI18NUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.config.HostConstants;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.JsonEncryptUtil;
import com.jingdong.sdk.oklog.OKLog;
import de.greenrobot.event.EventBus;

/**
 * 逆向注释：`com/jingdong/common/utils/PersonalInfoManager.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DES_KEY`、`FROM_SOURCE_MY_JD`、`FROM_SOURCE_NO_MY_JD`、`plusImagAbtest`、`plusImagUrl`、`birthday`、`familyNum`、`imgUrl`、`petName`、`petNameTips`、`sex`、`uclass`。
 *
 * <h3>成员方法（36 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onReceive</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>mainAppParse</code></td><td>2</td></tr>
 * <tr><td>4</td><td>private</td><td><code>parseArrayProxy</code></td><td>2</td></tr>
 * <tr><td>5</td><td>private</td><td><code>parsePersonaJson</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>parseProxy</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>requestPersonalInfo</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getAvatarUrl</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getEmployFlag</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getEnc</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getGender</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getHeadPicEditText</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getNickName</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getNicknameEditText</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getUclass</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getUserData</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getUserInfoSns</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getUts</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>isAvailable</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>isFamilyNum</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>isUserPlusStatus</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>onEventMainThread</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>parsePersonalInfo</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>registerLoginAndExitReceiver</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>reset</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>resetData</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>setNickName</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>unregisterLoginAndExitReceiver</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>requestPersonalInfo</code></td><td>2</td></tr>
 * <tr><td>30</td><td>public</td><td><code>requestPersonalInfo</code></td><td>3</td></tr>
 * <tr><td>31</td><td>public</td><td><code>requestPersonalInfo</code></td><td>4</td></tr>
 * <tr><td>32</td><td>public</td><td><code>requestPersonalInfo</code></td><td>5</td></tr>
 * <tr><td>33</td><td>public</td><td><code>requestPersonalInfo</code></td><td>6</td></tr>
 * <tr><td>34</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PersonalInfoManager {
    public static final String DES_KEY = "%#Z&P!)9";
    public static final int FROM_SOURCE_MY_JD = 1;
    public static final int FROM_SOURCE_NO_MY_JD = 0;
    private static String TAG = "userInfoSnsManager";
    private static PersonalInfoManager instance;
    private int enc;
    private String headPicEditText;
    private String nicknameEditText;
    public String plusImagAbtest;
    public String plusImagUrl;
    private String userData;
    private UserInfoSns userInfoSns;
    private boolean userPlusStatus;
    private final BroadcastReceiver loginAndExitReceiver = new BroadcastReceiver() { // from class: com.jingdong.common.utils.PersonalInfoManager.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("com.jingdong.action.user.login.in".equals(action)) {
                if (LoginUserBase.hasLogin()) {
                    PersonalInfoManager.requestPersonalInfo(HttpGroupUtils.getHttpGroupaAsynPool(), null, 1, 1, false);
                }
            } else if ("com.jingdong.action.user.login.out".equals(action)) {
                PersonalInfoManager.this.resetData();
            }
        }
    };
    private boolean available = false;

    public interface PersonalInfoRequestListener {
        void onEnd();

        void onError();
    }

    public static class UserInfoSns {
        public String birthday;
        public boolean familyNum;
        public String imgUrl;
        public String petName;
        public String petNameTips;
        public int sex = 2;
        public String uclass;
        public String unickName;
        public String userName;
    }

    private PersonalInfoManager() {
    }

    public static synchronized PersonalInfoManager getInstance() {
        try {
            if (instance == null) {
                instance = new PersonalInfoManager();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return instance;
    }

    private void mainAppParse(JDJSONObject jDJSONObject, int index) {
        this.userPlusStatus = jDJSONObject.optBoolean("userPlusStatus", false);
        PersonalUtsManager.getInstance().setUts(jDJSONObject.optString("uts"));
        this.plusImagAbtest = jDJSONObject.optString("plusImagAbtest");
        this.plusImagUrl = jDJSONObject.optString("plusImagUrl");
        parsePersonaJson(jDJSONObject);
        this.userData = jDJSONObject.optString("userData");
        PersonalEmployFlagManager.setEmployFlag(jDJSONObject.optString("employFlag"));
    }

    private JDJSONArray parseArrayProxy(String text2, JDJSONObject jDJSONObject) {
        try {
            return JDJSON.parseArray(PersonalDesCommonUtils.commonDecrypt(jDJSONObject.optString(text2), this.enc));
        } catch (Exception unused) {
            return null;
        }
    }

    private void parsePersonaJson(JDJSONObject jDJSONObject) {
        if (jDJSONObject == null) {
            return;
        }
        this.headPicEditText = jDJSONObject.optString("headPicEditText");
        this.nicknameEditText = jDJSONObject.optString("nicknameEditText");
    }

    private JDJSONObject parseProxy(String text2, JDJSONObject jDJSONObject) {
        try {
            Object obj = JDJSON.parse(PersonalDesCommonUtils.commonDecrypt(jDJSONObject.optString(text2), this.enc));
            if (obj instanceof JDJSONObject) {
                return (JDJSONObject) obj;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void requestPersonalInfo(HttpGroup httpGroup, int index, int index12) {
        requestPersonalInfo(httpGroup, null, index, index12);
    }

    public String getAvatarUrl() {
        UserInfoSns userInfoSns = this.userInfoSns;
        return userInfoSns == null ? "" : userInfoSns.imgUrl;
    }

    public String getEmployFlag() {
        return PersonalEmployFlagManager.getEmployFlag();
    }

    public int getEnc() {
        return this.enc;
    }

    public int getGender() {
        UserInfoSns userInfoSns = this.userInfoSns;
        if (userInfoSns == null) {
            return 2;
        }
        return userInfoSns.sex;
    }

    public String getHeadPicEditText() {
        return this.headPicEditText;
    }

    public String getNickName() {
        UserInfoSns userInfoSns = this.userInfoSns;
        if (userInfoSns == null) {
            return "";
        }
        if (TextUtils.isEmpty(userInfoSns.petName)) {
            return !TextUtils.isEmpty(this.userInfoSns.userName) ? this.userInfoSns.userName : "";
        }
        return this.userInfoSns.petName;
    }

    public String getNicknameEditText() {
        return this.nicknameEditText;
    }

    public String getUclass() {
        String string = JdSdk.getInstance().getApplication().getString(R.string.personal_visitor);
        UserInfoSns userInfoSns = this.userInfoSns;
        return (userInfoSns == null || TextUtils.isEmpty(userInfoSns.uclass)) ? string : this.userInfoSns.uclass;
    }

    public String getUserData() {
        return this.userData;
    }

    public UserInfoSns getUserInfoSns() {
        UserInfoSns userInfoSns = this.userInfoSns;
        return userInfoSns == null ? new UserInfoSns() : userInfoSns;
    }

    public String getUts() {
        return PersonalUtsManager.getInstance().getUts();
    }

    public boolean isAvailable() {
        return this.available;
    }

    public boolean isFamilyNum() {
        UserInfoSns userInfoSns = this.userInfoSns;
        return userInfoSns != null && userInfoSns.familyNum;
    }

    public boolean isUserPlusStatus() {
        return this.userPlusStatus;
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        if (baseEvent == null) {
            return;
        }
        String type = baseEvent.getType();
        type.hashCode();
        if (type.equals(LoginEvent.TYPE_READY_SWITCH_LOGIN)) {
            resetData();
        }
    }

    public void parsePersonalInfo(JDJSONObject jDJSONObject, int index) {
        int iOptInt = jDJSONObject.optInt(JsonEncryptUtil.ENC_KEY, -1);
        this.enc = iOptInt;
        JDJSONObject proxy = iOptInt != 0 ? parseProxy("userInfoSns", jDJSONObject) : jDJSONObject.getJSONObject("userInfoSns");
        if (proxy != null) {
            UserInfoSns userInfoSns = new UserInfoSns();
            this.userInfoSns = userInfoSns;
            userInfoSns.unickName = proxy.optString("unickName");
            this.userInfoSns.petName = proxy.optString("petName");
            this.userInfoSns.petNameTips = proxy.optString("petNameTips");
            this.userInfoSns.userName = proxy.optString("userName");
            this.userInfoSns.uclass = proxy.optString("uclass");
            this.userInfoSns.sex = proxy.optInt("sex", 2);
            this.userInfoSns.birthday = proxy.optString("birthday");
            this.userInfoSns.imgUrl = proxy.optString("imgUrl");
            this.userInfoSns.familyNum = proxy.optBoolean("familyNum");
        }
        if (UnI18NUtils.isMainApp()) {
            mainAppParse(jDJSONObject, index);
        }
        this.available = true;
        if (LoginUserBase.hasLogin()) {
            return;
        }
        resetData();
    }

    public void registerLoginAndExitReceiver(Context context) {
        if (context == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.jingdong.action.user.login.in");
        intentFilter.addAction("com.jingdong.action.user.login.out");
        try {
            ContextCompat.registerReceiver(context, this.loginAndExitReceiver, intentFilter, 4);
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, "registerLoginAndExitReceiver: " + error2);
            }
        }
        try {
            EventBus.getDefault().register(this);
        } catch (Throwable error3) {
            if (OKLog.D) {
                OKLog.d(TAG, "registerLoginAndExitReceiver event bus: ", error3);
            }
        }
    }

    public void reset() {
        this.available = false;
    }

    public void resetData() {
        this.userInfoSns = null;
        this.userData = null;
        PersonalUtsManager.getInstance().removeUts();
        PersonalEmployFlagManager.reset();
        reset();
    }

    public void setNickName(String text2) {
        UserInfoSns userInfoSns = this.userInfoSns;
        if (userInfoSns != null) {
            userInfoSns.petName = text2;
        }
    }

    public void unregisterLoginAndExitReceiver(Context context) {
        if (context == null) {
            return;
        }
        try {
            context.unregisterReceiver(this.loginAndExitReceiver);
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, "unregisterLoginAndExitReceiver: " + error2);
            }
        }
        try {
            EventBus.getDefault().unregister(this);
        } catch (Throwable error3) {
            if (OKLog.D) {
                OKLog.d(TAG, "unregisterLoginAndExitReceiver event bus: ", error3);
            }
        }
    }

    public static void requestPersonalInfo(HttpGroup httpGroup, PersonalInfoRequestListener personalInfoRequestListener) {
        requestPersonalInfo(httpGroup, personalInfoRequestListener, 2);
    }

    public static void requestPersonalInfo(HttpGroup httpGroup, PersonalInfoRequestListener personalInfoRequestListener, int index) {
        requestPersonalInfo(httpGroup, personalInfoRequestListener, index, 0);
    }

    public static void requestPersonalInfo(HttpGroup httpGroup, PersonalInfoRequestListener personalInfoRequestListener, int index, int index12) {
        requestPersonalInfo(httpGroup, personalInfoRequestListener, index, index12, false);
    }

    public static void requestPersonalInfo(HttpGroup httpGroup, PersonalInfoRequestListener personalInfoRequestListener, int index, int index12, boolean flag) {
        requestPersonalInfo(httpGroup, personalInfoRequestListener, index, index12, flag, false);
    }

    public static void requestPersonalInfo(HttpGroup httpGroup, final PersonalInfoRequestListener personalInfoRequestListener, final int index, final int index12, boolean flag, boolean flag12) {
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setHost(HostConfig.getInstance().getHost(HostConstants.PERSONAL_HOST));
        httpSetting.setFunctionId(PersonalConstants.MYJD_SERVER_NERUSERINFO);
        if (flag12) {
            httpSetting.setFirstMainRequest(true);
        }
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.PersonalInfoManager.2
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                if (httpResponse == null || httpResponse.getCode() != 0) {
                    return;
                }
                JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                if (OKLog.D) {
                    OKLog.d(PersonalInfoManager.TAG, " queryNewUserInfo -->> onEnd");
                }
                try {
                    PersonalInfoManager.getInstance().parsePersonalInfo(fastJsonObject, index);
                    PersonalInfoRequestListener personalInfoRequestListener2 = personalInfoRequestListener;
                    if (personalInfoRequestListener2 != null) {
                        personalInfoRequestListener2.onEnd();
                    }
                } catch (Exception unused) {
                    PersonalInfoRequestListener personalInfoRequestListener3 = personalInfoRequestListener;
                    if (personalInfoRequestListener3 != null) {
                        personalInfoRequestListener3.onError();
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                if (OKLog.D) {
                    OKLog.d(PersonalInfoManager.TAG, " queryCouponAndGift -->> onError");
                }
                PersonalInfoRequestListener personalInfoRequestListener2 = personalInfoRequestListener;
                if (personalInfoRequestListener2 != null) {
                    personalInfoRequestListener2.onError();
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                if (UnI18NUtils.isMainApp()) {
                    httpSettingParams.putJsonParam("flag", "nickname");
                    httpSettingParams.putJsonParam("sourceLevel", Integer.valueOf(index));
                    httpSettingParams.putJsonParam("fromSource", Integer.valueOf(index12));
                }
            }
        });
        httpSetting.setEffect(flag ? 1 : 0);
        httpSetting.setEnableGatewayQueue(false);
        httpGroup.add(httpSetting);
    }
}
