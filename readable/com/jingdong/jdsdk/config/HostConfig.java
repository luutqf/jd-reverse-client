package com.jingdong.jdsdk.config;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.alibaba.fastjson.parser.Feature;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.TypeToken;
import com.jingdong.common.login.WebLoginUtil;
import com.jingdong.common.unification.i18n.UnI18NUtils;
import com.jingdong.common.utils.ABTestUtils;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.JdSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/jdsdk/config/HostConfig.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`BETA_HOST`、`HTTPS_BETA_HOST`、`INDEX_2`、`INDEX_3`、`RELEASE_HOST`、`autoChangeHost`、`autoChangeMainTestHost`、`mainTestHostIndex`、`needAppendUnionTestHost`、`displayName`、`needSpecialConfig`、`autoChangeHostConfig`。
 *
 * <h3>成员方法（41 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setDisplayName</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setNeedSpecialConfig</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getInstance</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getInstance</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getInstance</code></td><td>3</td></tr>
 * <tr><td>7</td><td>private</td><td><code>hasUnionHostConfig</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getAutoChangeHost</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getAutoChangeMainTestHost</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getBetaHost</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getDisplayName</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getMainTestHostIndex</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getReleaseHost</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isUseBeta</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>needAppendUnionTestHost</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>needSpecialConfig</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setAutoChangeHostConfig</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setUseBetaHost</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>checkUseGoldenHostByKey</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getJDPayDevelopType</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getJdPayVerifyDevelopType</code></td><td>0</td></tr>
 * <tr><td>23</td><td>private</td><td><code>restoreAutoChangeConfig</code></td><td>2</td></tr>
 * <tr><td>24</td><td>private</td><td><code>restoreStatusLocale</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>setJDPayDevelopType</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>setJdPayVerifyDevelopType</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getDevelopType</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getHost</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getHostModel</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getHostModelArrayMap</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getRvcDevelopType</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getServiceTestModel</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getSp</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>invokeSpecialHostConfig</code></td><td>2</td></tr>
 * <tr><td>35</td><td>public</td><td><code>isUseBeta</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>putHost</code></td><td>2</td></tr>
 * <tr><td>37</td><td>public</td><td><code>restoreConfigFromSp</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>saveHostConfigToSP</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>setDevelopType</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>setRvcDevelopType</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 1 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HostConfig {
    public static final int BETA_HOST = 0;
    public static final int HTTPS_BETA_HOST = 2;
    public static final int INDEX_2 = 2;
    public static final int INDEX_3 = 3;
    public static final int RELEASE_HOST = 1;
    private static HostConfig hostConfig;
    private static int jdPayDevelopType;
    private static int jdPayVerifyDevelopType;
    private HostModel serviceTestModel;
    private static Set<String> goldenHostSet = new HashSet();
    private static HashMap<String, String> workAroundMainTestMap = new HashMap<>();
    private int developType = 0;
    private int rvcDevelopType = 0;
    private boolean hasRestore = false;
    private ArrayMap<String, HostModel> hostModelArrayMap = new ArrayMap<>();

    public static class AutoChangeHostConfig {
        public boolean autoChangeHost;
        public boolean autoChangeMainTestHost;
        public int mainTestHostIndex;
        public boolean needAppendUnionTestHost;
        public String displayName = "";
        public boolean needSpecialConfig = false;

        private AutoChangeHostConfig(boolean flag, boolean flag12, int index, boolean flag13) {
            this.autoChangeHost = flag;
            this.autoChangeMainTestHost = flag12;
            this.mainTestHostIndex = index;
            this.needAppendUnionTestHost = flag13;
        }

        public static AutoChangeHostConfig getInstance(String text2) {
            return getInstance(false).setDisplayName(text2);
        }

        public AutoChangeHostConfig setDisplayName(String text2) {
            this.displayName = text2;
            return this;
        }

        public AutoChangeHostConfig setNeedSpecialConfig(boolean flag) {
            this.needSpecialConfig = flag;
            return this;
        }

        public static AutoChangeHostConfig getInstance(boolean flag) {
            return new AutoChangeHostConfig(true, flag, 2, flag);
        }

        public static AutoChangeHostConfig getInstance(boolean flag, boolean flag12, int index, boolean flag13) {
            return new AutoChangeHostConfig(flag, flag12, index, flag13);
        }

        public static AutoChangeHostConfig getInstance(boolean flag, boolean flag12, String text2) {
            return new AutoChangeHostConfig(flag, flag12, 2, flag12).setDisplayName(text2);
        }
    }

    public static class HostModel {
        public transient AutoChangeHostConfig autoChangeHostConfig;
        public String betaHost;
        public boolean isUseBeta;
        public List<String> list;
        public String name;
        public String releaseHost;
        public int selectIndex;
        public int srcollX;

        public HostModel() {
            this.selectIndex = 0;
            this.isUseBeta = false;
            this.autoChangeHostConfig = AutoChangeHostConfig.getInstance(false);
        }

        private boolean hasUnionHostConfig() {
            return this.list.size() > 2 && this.list.get(2).equals("api.jdtest.net");
        }

        public boolean getAutoChangeHost() {
            return this.autoChangeHostConfig.autoChangeHost;
        }

        public boolean getAutoChangeMainTestHost() {
            return this.autoChangeHostConfig.autoChangeMainTestHost;
        }

        public String getBetaHost() {
            return this.betaHost;
        }

        public String getDisplayName() {
            return this.autoChangeHostConfig.displayName;
        }

        public int getMainTestHostIndex() {
            return this.autoChangeHostConfig.mainTestHostIndex;
        }

        public String getReleaseHost() {
            return this.releaseHost;
        }

        public boolean isUseBeta() {
            return this.isUseBeta;
        }

        public boolean needAppendUnionTestHost() {
            return this.autoChangeHostConfig.needAppendUnionTestHost;
        }

        public boolean needSpecialConfig() {
            return this.autoChangeHostConfig.needSpecialConfig;
        }

        public HostModel setAutoChangeHostConfig(AutoChangeHostConfig autoChangeHostConfig) {
            this.autoChangeHostConfig = autoChangeHostConfig;
            if (autoChangeHostConfig.autoChangeMainTestHost) {
                if (autoChangeHostConfig.needAppendUnionTestHost && this.list.size() >= 2 && !hasUnionHostConfig()) {
                    this.list.add(2, "api.jdtest.net");
                }
                HostConfig.goldenHostSet.add(this.name);
            }
            return this;
        }

        public void setUseBetaHost(boolean flag) {
            this.isUseBeta = flag;
        }

        public HostModel(String text2) {
            this.selectIndex = 0;
            this.isUseBeta = false;
            this.autoChangeHostConfig = AutoChangeHostConfig.getInstance(false);
            this.name = text2;
            this.list = new ArrayList();
        }

        public HostModel(String text2, String text22) {
            this.selectIndex = 0;
            this.isUseBeta = false;
            this.autoChangeHostConfig = AutoChangeHostConfig.getInstance(false);
            this.betaHost = text2;
            this.releaseHost = text22;
            if (Configuration.isBeta() && !Configuration.getBooleanProperty(Configuration.TEST_RELEASE_HOST_MODE, Boolean.FALSE).booleanValue()) {
                this.isUseBeta = true;
            }
            ArrayList arrayList = new ArrayList();
            this.list = arrayList;
            arrayList.add(text2);
            this.list.add(text22);
        }

        public HostModel(String text2, String text22, String... strArr) {
            this(text2, text22);
            this.list.addAll(Arrays.asList(strArr));
        }
    }

    static {
        goldenHostSet.addAll(Arrays.asList(HostConstants.WARE_HOST, HostConstants.CART_HOST, HostConstants.ORDER_CENTER_HOST, HostConstants.ORDER_HTTPSETTING_HOST, Configuration.UNION_CASHIER_HOST, Configuration.JDPAY_SDK_HOST, Configuration.JDPAY_SDK_HOST_MGATE, Configuration.JDPAY_SDK_HOST_CERT, Configuration.JDPAY_SDK_HOST_VERIFY, Configuration.UNION_LOGIN_HOST));
        workAroundMainTestMap.put(Configuration.UNION_CASHIER_HOST, "收银台platpay");
    }

    private HostConfig() {
    }

    public static boolean checkUseGoldenHostByKey(String text2) {
        return goldenHostSet.contains(text2);
    }

    public static synchronized HostConfig getInstance() {
        try {
            if (hostConfig == null) {
                hostConfig = new HostConfig();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return hostConfig;
    }

    public static int getJDPayDevelopType() {
        return jdPayDevelopType;
    }

    public static int getJdPayVerifyDevelopType() {
        return jdPayVerifyDevelopType;
    }

    private HashMap<String, HostModel> restoreAutoChangeConfig(HashMap<String, HostModel> map) {
        if (!JdSdk.getInstance().getBuildConfigDebug() || map == null || map.size() == 0) {
            return null;
        }
        HashMap<String, HostModel> map2 = new HashMap<>();
        for (Map.Entry<String, HostModel> entry : map.entrySet()) {
            String key = entry.getKey();
            HostModel value = entry.getValue();
            HostModel hostModel = this.hostModelArrayMap.get(key);
            if (value != null && hostModel != null) {
                value.setAutoChangeHostConfig(hostModel.autoChangeHostConfig);
                map2.put(key, value);
                invokeSpecialHostConfig(value, false);
            }
        }
        Set<String> setKeySet = this.hostModelArrayMap.keySet();
        setKeySet.removeAll(map.keySet());
        if (setKeySet.size() > 0) {
            for (String text2 : setKeySet) {
                HostModel hostModel2 = this.hostModelArrayMap.get(text2);
                map2.put(text2, hostModel2);
                invokeSpecialHostConfig(hostModel2, false);
            }
        }
        return map2;
    }

    private void restoreStatusLocale() {
        boolean zIsDefaultTestEnv = JdSdk.getInstance().isDefaultTestEnv();
        if (zIsDefaultTestEnv) {
            ABTestUtils.setUseMainTest(true);
        }
        ArrayMap<String, HostModel> arrayMap = this.hostModelArrayMap;
        if (arrayMap != null) {
            for (HostModel hostModel : arrayMap.values()) {
                if (zIsDefaultTestEnv && hostModel.getAutoChangeMainTestHost()) {
                    hostModel.selectIndex = hostModel.getMainTestHostIndex();
                }
                invokeSpecialHostConfig(hostModel, false);
            }
        }
    }

    public static void setJDPayDevelopType(int index) {
        jdPayDevelopType = index;
    }

    public static void setJdPayVerifyDevelopType(int index) {
        jdPayVerifyDevelopType = index;
    }

    public int getDevelopType() {
        return this.developType;
    }

    public String getHost(String text2) {
        HostModel hostModel;
        if (!this.hostModelArrayMap.keySet().contains(text2) || (hostModel = this.hostModelArrayMap.get(text2)) == null) {
            return null;
        }
        if (!Configuration.isBeta()) {
            return hostModel.getReleaseHost();
        }
        if (Log.D) {
            setServiceTestModel(hostModel);
        }
        if (Configuration.getBooleanProperty(Configuration.TEST_RELEASE_HOST_MODE, Boolean.FALSE).booleanValue()) {
            return hostModel.getReleaseHost();
        }
        List<String> list = hostModel.list;
        if (list == null) {
            return null;
        }
        return list.get(hostModel.selectIndex);
    }

    public HostModel getHostModel(String text2) {
        ArrayMap<String, HostModel> arrayMap;
        if (TextUtils.isEmpty(text2) || (arrayMap = this.hostModelArrayMap) == null || !arrayMap.containsKey(text2)) {
            return null;
        }
        return this.hostModelArrayMap.get(text2);
    }

    public ArrayMap<String, HostModel> getHostModelArrayMap() {
        return this.hostModelArrayMap;
    }

    public int getRvcDevelopType() {
        return this.rvcDevelopType;
    }

    public HostModel getServiceTestModel() {
        return this.serviceTestModel;
    }

    public SharedPreferences getSp() {
        return JdSdk.getInstance().getApplicationContext().getSharedPreferences("host_config", 0);
    }

    public void invokeSpecialHostConfig(HostModel hostModel, boolean flag) {
        if (hostModel != null && hostModel.needSpecialConfig() && JdSdk.getInstance().getBuildConfigDebug()) {
            String text2 = hostModel.name;
            text2.hashCode();
            switch (text2) {
                case "jdpay_sdk_host_verify":
                    if (hostModel.selectIndex == 0) {
                        setJdPayVerifyDevelopType(1);
                        break;
                    } else {
                        setJdPayVerifyDevelopType(0);
                        break;
                    }
                    break;
                case "jdpay_sdk_host":
                    int index = hostModel.selectIndex;
                    if (index == 0) {
                        setJDPayDevelopType(0);
                        break;
                    } else {
                        if (index == 4) {
                            setJDPayDevelopType(2);
                        } else if (index == 1) {
                            setJDPayDevelopType(3);
                        } else if (index == 2) {
                            setJDPayDevelopType(4);
                        } else if (index == 3) {
                            setJDPayDevelopType(5);
                        }
                        break;
                    }
                    break;
                case "登录服务器选择":
                    if (flag) {
                        int index12 = hostModel.selectIndex;
                        if (index12 == 0) {
                            WebLoginUtil.getWJLoginHelper().setDevelop(0);
                            UserUtil.getWJLoginHelper().setDevelop(0);
                            getInstance().setDevelopType(0);
                        } else if (index12 == 1) {
                            WebLoginUtil.getWJLoginHelper().setDevelop(2);
                            UserUtil.getWJLoginHelper().setDevelop(2);
                            getInstance().setDevelopType(1);
                        } else if (index12 == 2) {
                            WebLoginUtil.getWJLoginHelper().setDevelop(1);
                            UserUtil.getWJLoginHelper().setDevelop(1);
                            getInstance().setDevelopType(2);
                        }
                        break;
                    }
                    break;
                case "RVC服务器选择":
                    int index13 = hostModel.selectIndex;
                    if (index13 == 0) {
                        getInstance().setRvcDevelopType(0);
                        break;
                    } else {
                        if (index13 == 1) {
                            getInstance().setRvcDevelopType(1);
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public boolean isUseBeta(String text2) {
        HostModel hostModel;
        if (this.hostModelArrayMap.keySet().contains(text2) && (hostModel = this.hostModelArrayMap.get(text2)) != null && Configuration.isBeta()) {
            return hostModel.isUseBeta();
        }
        return false;
    }

    public void putHost(String text2, HostModel hostModel) {
        if (TextUtils.isEmpty(text2) || hostModel == null) {
            return;
        }
        if (!UnI18NUtils.isMainApp()) {
            hostModel.list.add(2, Configuration.UNIFORM_GLOBAL_HOST_INTRA_BETA);
            hostModel.list.add(3, Configuration.UNIFORM_GLOBAL_HOST_BETA);
        }
        if (JdSdk.getInstance().getBuildConfigDebug()) {
            if (workAroundMainTestMap.containsKey(text2)) {
                hostModel.setAutoChangeHostConfig(AutoChangeHostConfig.getInstance(true).setDisplayName(workAroundMainTestMap.get(text2)));
            }
            if (hostModel.list.contains("api.m.jd.com") && !hostModel.getAutoChangeMainTestHost() && hostModel.list.size() >= 2 && (hostModel.list.size() == 2 || !TextUtils.equals("api.jdtest.net", hostModel.list.get(2)))) {
                hostModel.list.add(2, "api.jdtest.net");
                hostModel.autoChangeHostConfig.autoChangeMainTestHost = true;
                goldenHostSet.add(text2);
            }
        }
        this.hostModelArrayMap.put(text2, hostModel);
        hostModel.name = text2;
    }

    public void restoreConfigFromSp() {
        if (this.hasRestore || !JdSdk.getInstance().getBuildConfigDebug()) {
            return;
        }
        String string = getSp().getString("host_config_saved", null);
        if (TextUtils.isEmpty(string)) {
            restoreStatusLocale();
            return;
        }
        HashMap<String, HostModel> map = (HashMap) JDJSON.parseObject(string, new TypeToken<HashMap<String, HostModel>>() { // from class: com.jingdong.jdsdk.config.HostConfig.1
        }.getType(), new Feature[0]);
        if (map == null) {
            restoreStatusLocale();
            return;
        }
        HashMap<String, HostModel> mapRestoreAutoChangeConfig = restoreAutoChangeConfig(map);
        if (mapRestoreAutoChangeConfig != null && mapRestoreAutoChangeConfig.size() > 0) {
            this.hostModelArrayMap.clear();
            this.hostModelArrayMap.putAll(map);
        }
        this.hasRestore = true;
    }

    public void saveHostConfigToSP() {
        String jsonString = JDJSON.toJSONString(this.hostModelArrayMap);
        if (jsonString != null) {
            getSp().edit().putString("host_config_saved", jsonString).commit();
        }
    }

    public void setDevelopType(int index) {
        this.developType = index;
    }

    public void setRvcDevelopType(int index) {
        this.rvcDevelopType = index;
    }

    public void setServiceTestModel(HostModel hostModel) {
        this.serviceTestModel = hostModel;
    }
}
