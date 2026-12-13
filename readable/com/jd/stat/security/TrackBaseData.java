package com.jd.stat.security;

import com.jd.stat.IErrorReporter;
import com.jd.stat.http.JMAHttpHelper;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;

/**
 * 逆向注释：`com/jd/stat/security/TrackBaseData.java`
 *
 * <p>模块：JD Stat 安全检测。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（54 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>aid</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>closeSensitive</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>dataHelper</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>debug</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>deviceCode</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>deviceCodeGetter</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>downgradeHelper</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>enableLog</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>errorReporter</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>forbidList</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getInfoTest</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>httpHelper</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>infoCollectHelper</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>installtionid</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>oaid</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>partner</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>pin</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>pkgFlavor</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>privacyHelper</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>setWaiMaiApp</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>subunionId</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>unionId</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>useBaseInfoAndroidId</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>useBetaCcf</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>useRemoteConfig</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>wsKeyHelper</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>enableLog</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>forbidList</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getAid</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getDataHelper</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getDeviceCode</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getDeviceCodeGetter</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>getDowngradeHelper</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getForbidList</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getHttpHelper</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>getInfoCollectHelper</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>getInstalltionid</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>getOaid</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>getPartner</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 14 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TrackBaseData {
    private String aid;
    private boolean closeSensitive;
    private DataHelper dataHelper;
    private boolean debug;
    private String deviceCode;
    private Callable<String> deviceCodeGetter;
    private DowngradeHelper downgradeHelper;
    private boolean enableLog;
    private Set<String> forbidList;
    private boolean getInfoTest;
    private JMAHttpHelper httpHelper;
    private InfoCollectHelper infoCollectHelper;
    private String installtionid;
    private boolean logS;
    private String oaid;
    private String partner;
    private String pin;
    private int pkgFlavor;
    private PrivacyHelper privacyHelper;
    private String subunionId;
    private String unionId;
    private boolean useBaseInfoAndroidId;
    private int useBetaCcf;
    private boolean useRemoteConfig;
    private WSKeyHelper wsKeyHelper;

    public static class TrackBaseDataBuilder {
        private String aid;
        private boolean debug;
        private String deviceCode;
        private boolean enableLog;
        private JMAHttpHelper httpHelper;
        private InfoCollectHelper infoCollectHelper;
        private String installtionid;
        private String oaid;
        private String partner;
        private String pin;
        private int pkgFlavor;
        private PrivacyHelper privacyHelper;
        private boolean remoteConfig;
        private String subunionId;
        private String unionId;
        private WSKeyHelper wsKeyHelper;
        private boolean closeSensitive = false;
        private boolean getInfoTest = false;
        private DowngradeHelper downgradeHelper = null;
        private DataHelper dataHelper = null;
        private boolean logS = false;
        private Callable<String> deviceCodeGetter = null;
        private Set<String> forbidList = new HashSet();
        private boolean useBaseInfoAndroidId = false;
        private int useBetaCcf = 0;

        public TrackBaseDataBuilder aid(String text) {
            this.aid = text;
            return this;
        }

        public TrackBaseData build() {
            return new TrackBaseData(this);
        }

        public TrackBaseDataBuilder closeSensitive(boolean flag) {
            this.closeSensitive = flag;
            return this;
        }

        public TrackBaseDataBuilder dataHelper(DataHelper dataHelper) {
            this.dataHelper = dataHelper;
            return this;
        }

        public TrackBaseDataBuilder debug(boolean flag) {
            this.debug = flag;
            return this;
        }

        public TrackBaseDataBuilder deviceCode(String text) {
            this.deviceCode = text;
            return this;
        }

        public TrackBaseDataBuilder deviceCodeGetter(Callable<String> callable) {
            this.deviceCodeGetter = callable;
            return this;
        }

        public TrackBaseDataBuilder downgradeHelper(DowngradeHelper downgradeHelper) {
            this.downgradeHelper = downgradeHelper;
            return this;
        }

        public TrackBaseDataBuilder enableLog(boolean flag) {
            this.enableLog = flag;
            return this;
        }

        @Deprecated
        public TrackBaseDataBuilder errorReporter(IErrorReporter iErrorReporter) {
            return this;
        }

        public TrackBaseDataBuilder forbidList(String text) {
            try {
                forbidList(Arrays.asList(text.split(",")));
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TrackBaseData", error2);
            }
            return this;
        }

        public TrackBaseDataBuilder getInfoTest(boolean flag) {
            this.getInfoTest = flag;
            return this;
        }

        public TrackBaseDataBuilder httpHelper(JMAHttpHelper jMAHttpHelper) {
            this.httpHelper = jMAHttpHelper;
            return this;
        }

        public TrackBaseDataBuilder infoCollectHelper(InfoCollectHelper infoCollectHelper) {
            this.infoCollectHelper = infoCollectHelper;
            return this;
        }

        public TrackBaseDataBuilder installtionid(String text) {
            this.installtionid = text;
            return this;
        }

        public TrackBaseDataBuilder oaid(String text) {
            this.oaid = text;
            return this;
        }

        public TrackBaseDataBuilder partner(String text) {
            this.partner = text;
            return this;
        }

        @Deprecated
        public TrackBaseDataBuilder pin(String text) {
            this.pin = text;
            return this;
        }

        public TrackBaseDataBuilder pkgFlavor(int index) {
            this.pkgFlavor = index;
            return this;
        }

        public TrackBaseDataBuilder privacyHelper(PrivacyHelper privacyHelper) {
            this.privacyHelper = privacyHelper;
            return this;
        }

        @Deprecated
        public TrackBaseDataBuilder setWaiMaiApp(boolean flag) {
            return this;
        }

        public TrackBaseDataBuilder subunionId(String text) {
            this.subunionId = text;
            return this;
        }

        public TrackBaseDataBuilder unionId(String text) {
            this.unionId = text;
            return this;
        }

        public TrackBaseDataBuilder useBaseInfoAndroidId(boolean flag) {
            this.useBaseInfoAndroidId = flag;
            return this;
        }

        public TrackBaseDataBuilder useBetaCcf(int index) {
            this.useBetaCcf = index;
            return this;
        }

        public TrackBaseDataBuilder useRemoteConfig(boolean flag) {
            this.remoteConfig = flag;
            return this;
        }

        public TrackBaseDataBuilder wsKeyHelper(WSKeyHelper wSKeyHelper) {
            this.wsKeyHelper = wSKeyHelper;
            return this;
        }

        public TrackBaseDataBuilder enableLog(boolean flag, boolean flag12) {
            this.enableLog = flag;
            this.logS = flag12;
            return this;
        }

        public TrackBaseDataBuilder forbidList(Collection<String> collection) {
            this.forbidList = new HashSet(collection);
            return this;
        }
    }

    private TrackBaseData(TrackBaseDataBuilder trackBaseDataBuilder) {
        this.enableLog = false;
        this.debug = false;
        this.closeSensitive = false;
        this.getInfoTest = false;
        this.logS = false;
        this.deviceCodeGetter = null;
        this.forbidList = new HashSet();
        this.useBetaCcf = 0;
        this.useBaseInfoAndroidId = false;
        this.deviceCode = trackBaseDataBuilder.deviceCode;
        this.unionId = trackBaseDataBuilder.unionId;
        this.subunionId = trackBaseDataBuilder.subunionId;
        this.partner = trackBaseDataBuilder.partner;
        this.pin = trackBaseDataBuilder.pin;
        this.oaid = trackBaseDataBuilder.oaid;
        this.installtionid = trackBaseDataBuilder.installtionid;
        this.useRemoteConfig = trackBaseDataBuilder.remoteConfig;
        this.privacyHelper = trackBaseDataBuilder.privacyHelper;
        this.aid = trackBaseDataBuilder.aid;
        this.enableLog = trackBaseDataBuilder.enableLog;
        this.debug = trackBaseDataBuilder.debug;
        this.infoCollectHelper = trackBaseDataBuilder.infoCollectHelper;
        this.httpHelper = trackBaseDataBuilder.httpHelper;
        this.wsKeyHelper = trackBaseDataBuilder.wsKeyHelper;
        this.closeSensitive = trackBaseDataBuilder.closeSensitive;
        this.getInfoTest = trackBaseDataBuilder.getInfoTest;
        this.downgradeHelper = trackBaseDataBuilder.downgradeHelper;
        this.dataHelper = trackBaseDataBuilder.dataHelper;
        this.logS = trackBaseDataBuilder.logS;
        this.deviceCodeGetter = trackBaseDataBuilder.deviceCodeGetter;
        this.forbidList = trackBaseDataBuilder.forbidList;
        this.useBaseInfoAndroidId = trackBaseDataBuilder.useBaseInfoAndroidId;
        this.pkgFlavor = trackBaseDataBuilder.pkgFlavor;
    }

    public String getAid() {
        return this.aid;
    }

    public DataHelper getDataHelper() {
        return this.dataHelper;
    }

    public String getDeviceCode() {
        return this.deviceCode;
    }

    public Callable<String> getDeviceCodeGetter() {
        return this.deviceCodeGetter;
    }

    public DowngradeHelper getDowngradeHelper() {
        return this.downgradeHelper;
    }

    public Set<String> getForbidList() {
        return this.forbidList;
    }

    public JMAHttpHelper getHttpHelper() {
        return this.httpHelper;
    }

    public InfoCollectHelper getInfoCollectHelper() {
        return this.infoCollectHelper;
    }

    public String getInstalltionid() {
        return this.installtionid;
    }

    public String getOaid() {
        return this.oaid;
    }

    public String getPartner() {
        return this.partner;
    }

    public String getPin() {
        return this.pin;
    }

    public int getPkgFlavor() {
        return this.pkgFlavor;
    }

    public PrivacyHelper getPrivacyHelper() {
        return this.privacyHelper;
    }

    public String getSubunionId() {
        return this.subunionId;
    }

    public String getUnionId() {
        return this.unionId;
    }

    public int getUseBetaCcf() {
        return this.useBetaCcf;
    }

    public WSKeyHelper getWsKeyHelper() {
        return this.wsKeyHelper;
    }

    public boolean isCloseSensitive() {
        return this.closeSensitive;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public boolean isEnableLog() {
        return this.enableLog;
    }

    public boolean isGetInfoTest() {
        return this.getInfoTest;
    }

    public boolean isLogS() {
        return this.logS;
    }

    public boolean isUseBaseInfoAndroidId() {
        return this.useBaseInfoAndroidId;
    }

    public boolean useRemoteConfig() {
        return this.useRemoteConfig;
    }
}
