package com.jingdong.jdsdk.mta;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.jd.lib.corecomponent.cartcheckout.utis.CartConst;
import com.jd.lib.flux.monitor.constant.ConstKey;
import com.jd.lib.un.utils.UnAndroidUtils;
import com.jd.libs.xwin.interfaces.IGetXWinPage;
import com.jd.libs.xwin.interfaces.IXWinView;
import com.jd.mall.kmp.openapp.OpenAppMonitorKeys;
import com.jd.sdk.language.MultiLanguageManager;
import com.jd.taronative.basic.processors.TNReplayTrackProcessor;
import com.jd.taronative.utils.TNConstants;
import com.jdjr.risk.biometric.core.BiometricManager;
import com.jingdong.app.mall.bundle.JDPicUploader.JDPicUploader;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.utils.SPMMtaEventListener;
import com.jingdong.app.mall.utils.u;
import com.jingdong.common.AppProperties;
import com.jingdong.common.accessibility.AccessibilityUtil;
import com.jingdong.common.cart.clean.CartCleanConstants;
import com.jingdong.common.entity.AddressGlobal;
import com.jingdong.common.jdreactFramework.utils.JDReactEvent;
import com.jingdong.common.resourceallocation.ResourceAllocationSDKHolder;
import com.jingdong.common.utils.AddressUtil;
import com.jingdong.common.utils.ProcessUtil;
import com.jingdong.common.utils.ScreenshotUtil;
import com.jingdong.common.web.IRouterParams;
import com.jingdong.content.component.gallery.product.ProductGalleryViewModel;
import com.jingdong.hybrid.ui.JDWebView;
import com.jingdong.jdma.JDMAConfig;
import com.jingdong.jdma.JDMaInterface;
import com.jingdong.jdma.bean.playback.PlaybackViewBean;
import com.jingdong.jdma.common.utils.Constant;
import com.jingdong.jdma.iml.JDMAImpl;
import com.jingdong.jdma.minterface.AppMode;
import com.jingdong.jdma.minterface.BaseEvent;
import com.jingdong.jdma.minterface.ClickInterfaceParam;
import com.jingdong.jdma.minterface.DomainInterface;
import com.jingdong.jdma.minterface.DragonBean;
import com.jingdong.jdma.minterface.ExposureInterfaceBean;
import com.jingdong.jdma.minterface.ExposureInterfaceParam;
import com.jingdong.jdma.minterface.HttpDns;
import com.jingdong.jdma.minterface.ISwitchQuery;
import com.jingdong.jdma.minterface.JDMABaseInfo;
import com.jingdong.jdma.minterface.MaInitCommonInfo;
import com.jingdong.jdma.minterface.MtaViewParam;
import com.jingdong.jdma.minterface.OnJDMAListener;
import com.jingdong.jdma.minterface.OnPermissionCheckListener;
import com.jingdong.jdma.minterface.OrderInterfaceBean;
import com.jingdong.jdma.minterface.OrderInterfaceParam;
import com.jingdong.jdma.minterface.PersonalizeInterfaceParam;
import com.jingdong.jdma.minterface.PropertyInterfaceParam;
import com.jingdong.jdma.minterface.PvInterfaceParam;
import com.jingdong.jdma.minterface.PvUpdateBean;
import com.jingdong.jdma.minterface.SysInterfaceParam;
import com.jingdong.jdma.widget.MtaPopUtil;
import com.jingdong.jdma.widget.PopDataManager;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.constant.CartConstant;
import com.jingdong.jdsdk.constant.JshopConst;
import com.jingdong.jdsdk.cronet.NetworkQualityHelper;
import com.jingdong.jdsdk.mta.param.MtaClickParam;
import com.jingdong.jdsdk.mta.param.MtaExposureParam;
import com.jingdong.jdsdk.mta.param.MtaPvParam;
import com.jingdong.jdsdk.network.toolbox.NetLogTracer;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.bmode.util.JDBModeUtils;
import com.jingdong.sdk.eldermode.util.JDElderModeUtils;
import com.jingdong.sdk.hometag.HomeTagUtil;
import com.jingdong.sdk.jdhttpdns.JDHttpDnsToolkit;
import com.jingdong.sdk.jdhttpdns.pojo.IpModel;
import com.jingdong.sdk.perfmonitor.monitor.screenshot.LocalScreenshotUtil;
import com.jingdong.sdk.threadpool.ThreadManager;
import com.jingdong.union.common.config.UnionConstants;
import de.greenrobot.event.EventBus;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/JDMtaUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ABTKEY`、`BIZID`、`CLICK_DURING`、`JDMA_FLOW_MAP_ENABLE`、`JDMA_FLOW_MAP_SEND_DATA_H5`、`JDMA_FLOW_RN_CLICK_DISABLE`、`JDMA_FLOW_RN_CLICK_ENABLE`、`JDMA_FLOW_WEBVIEW_TOUCH_DISABLE`、`JDMA_FLOW_WEBVIEW_TOUCH_ENABLE`、`LAT`、`LON`、`TRAFFIC_MAP_EXT_FLOOR_ID`。
 *
 * <h3>成员方法（269 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>acceptPrivacyProtocol</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>acceptProtocal</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>addJDMADeliver</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>addTag</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>clearMtaContent</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>completeCommonParams</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>deliver</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>destroy</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>doH5SpmPvByJs</code></td><td>5</td></tr>
 * <tr><td>11</td><td>private</td><td><code>generateCurrentSourceObject</code></td><td>0</td></tr>
 * <tr><td>12</td><td>private</td><td><code>getAddressDetail</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getAddressLat</code></td><td>1</td></tr>
 * <tr><td>14</td><td>private</td><td><code>getAddressLon</code></td><td>1</td></tr>
 * <tr><td>15</td><td>private</td><td><code>getAoiPoi</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getBaseInfoDarkId</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getCurrentClickSpm</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getCurrentMicrosecond</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getCurrentModeTag</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getCurrentPageId</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getCurrentPageName</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getCurrentPageSpm</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getDateString</code></td><td>1</td></tr>
 * <tr><td>24</td><td>private</td><td><code>getDateStringStandard</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getEncryptLoginUserName</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getFlowMapDataForH5</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getFlowMapJsonForJdSmallProgram</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getH5Config</code></td><td>1</td></tr>
 * <tr><td>29</td><td>private</td><td><code>getH5Map</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getIPAddressInternal</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getJda</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getJdv</code></td><td>0</td></tr>
 * <tr><td>33</td><td>private</td><td><code>getLBSLocationAddress</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>getLastEventId</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getLatestEpSpmList</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getLatestJDTagString</code></td><td>0</td></tr>
 * <tr><td>37</td><td>private</td><td><code>getLatitude</code></td><td>1</td></tr>
 * <tr><td>38</td><td>private</td><td><code>getLongitude</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>getMaInitCommonInfo</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>getA2</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 229 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDMtaUtils {
    public static final String ABTKEY = "abt";
    public static final String BIZID = "STREAM-CL";
    public static final String CLICK_DURING = "ma_pv_during";
    public static final String JDMA_FLOW_MAP_ENABLE = "jdma_flow_map_enable";
    public static final String JDMA_FLOW_MAP_SEND_DATA_H5 = "jdma_flow_map_data_h5";
    public static final String JDMA_FLOW_RN_CLICK_DISABLE = "rn_click_disable";
    public static final String JDMA_FLOW_RN_CLICK_ENABLE = "rn_click_enable";
    public static final String JDMA_FLOW_WEBVIEW_TOUCH_DISABLE = "webview_touch_up_disable";
    public static final String JDMA_FLOW_WEBVIEW_TOUCH_ENABLE = "webview_touch_up_enable";
    public static final String LAT = "lat";
    private static final String LIB_TAG = "Lib_JDMA";
    public static final String LON = "lon";
    public static final String TRAFFIC_MAP_EXT_FLOOR_ID = "trafficmap_extfloor_id";
    public static final String TRAFFIC_MAP_FLOOR_ID = "trafficmap_floor_id";
    public static final String TRAFFIC_MAP_MATERIAL_ID = "trafficmap_material_id";
    public static final String TRAFFIC_MAP_MATERIAL_NAME = "trafficmap_material_name";
    public static final String TRAFFIC_MAP_POSITION_ID = "trafficmap_position_id";
    public static final String TRAFFIC_MAP_SEARCH_SOURCE = "trafficmap_search_source";
    public static final String TRAFFIC_MAP_SPM_FILTER = "spm_filter";
    public static final String TRAFFIC_MAP_SPM_MATERIAL_NAME = "spm_matname";
    private static volatile MtaInfoProvider mIJDMABridgeInit;
    public static volatile MaInitCommonInfo maInitCommonInfo;
    private static String[] page1str = new String[4];
    private static String[] page2str = new String[4];
    private static String[] page3str = new String[4];
    private static String[] page4str = new String[4];
    private static String[] page5str = new String[4];
    private static List<String> page1lists = new CopyOnWriteArrayList();
    private static List<String> page2lists = new CopyOnWriteArrayList();
    private static List<String> page3lists = new CopyOnWriteArrayList();
    private static List<String> page4lists = new CopyOnWriteArrayList();
    private static List<String> page5lists = new CopyOnWriteArrayList();
    private static String lastExtensionId = "";
    private static String lastEvent_id = "";
    private static String lastEvent_param = "";
    private static String lastPage_Param = "";
    private static MutableLiveData<String> currentPageId = new MutableLiveData<>();
    private static String currentPageSpm = "";
    private static String currentPageName = "";
    private static String currentClickSpm = "";
    private static String lastEventId = "";
    private static DomainInterface domainInterface = new DomainInterface(Constant.STATISTIC_GET_STRATEGY_DEFAULT_DOMAIN, "mars.jd.com");
    private static int uid = -1;
    private static String ipAddress = "";
    private static String mba_sid = "";
    private static boolean isMaInit = false;
    private static boolean isTestFloatInit = false;
    public static String oldClassName = "";
    public static String oldPageParam = "";
    private static final Map<String, String> mRequestIdMap = new ConcurrentHashMap();
    private static long mCurrentPvTime = 0;
    private static final CopyOnWriteArrayList<IJDMADeliver> mJDMADeliverList = new CopyOnWriteArrayList<>();
    private static final AtomicLong firstPostInfoTime = new AtomicLong(0);
    private static final AtomicBoolean initInfoPosting = new AtomicBoolean(false);
    private static String channel = "";
    private static String lbsSource = "stream_LBS";
    private static boolean isFlowMapEnable = false;
    private static String sFlowMapParam = "";

    public static void acceptPrivacyProtocol(boolean flag) {
    }

    public static void acceptProtocal(boolean flag) {
    }

    public static int addJDMADeliver(IJDMADeliver iJDMADeliver) {
        if (iJDMADeliver == null) {
            return 1;
        }
        CopyOnWriteArrayList<IJDMADeliver> copyOnWriteArrayList = mJDMADeliverList;
        if (copyOnWriteArrayList.size() >= 5) {
            return 2;
        }
        if (copyOnWriteArrayList.contains(iJDMADeliver)) {
            return 3;
        }
        try {
            copyOnWriteArrayList.add(iJDMADeliver);
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void addTag(JSONObject json2) {
        JDMaInterface.addTag(json2);
    }

    public static void clearMtaContent() {
        JDMaInterface.clearMtaSource();
    }

    private static void completeCommonParams(BaseEvent baseEvent) {
        if (baseEvent != null) {
            baseEvent.lon = getLongitude("");
            baseEvent.lat = getLatitude("");
            baseEvent.pin = getUserPin();
        }
    }

    private static void deliver(final BaseEvent baseEvent) {
        if (mJDMADeliverList.size() == 0 || baseEvent == null || !"1".equals(JDMobileConfig.getInstance().getConfig("jdma", "deliverEnable", "deliver"))) {
            return;
        }
        ThreadManager.light().post(new Runnable() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.1
            @Override // java.lang.Runnable
            public void run() {
                ConcurrentHashMap<String, String> concurrentHashMap;
                try {
                    HashMap<String, String> map = new HashMap<>();
                    BaseEvent baseEvent2 = baseEvent;
                    if (baseEvent2 instanceof ClickInterfaceParam) {
                        concurrentHashMap = ((ClickInterfaceParam) baseEvent2).map;
                    } else if (baseEvent2 instanceof PvInterfaceParam) {
                        concurrentHashMap = ((PvInterfaceParam) baseEvent2).map;
                    } else if (baseEvent2 instanceof PropertyInterfaceParam) {
                        concurrentHashMap = ((PropertyInterfaceParam) baseEvent2).map;
                    } else if (baseEvent2 instanceof OrderInterfaceParam) {
                        concurrentHashMap = ((OrderInterfaceParam) baseEvent2).map;
                    } else {
                        concurrentHashMap = baseEvent2 instanceof ExposureInterfaceParam ? ((ExposureInterfaceParam) baseEvent2).map : null;
                    }
                    JDMtaUtils.mergeMap(map, baseEvent2.toMap());
                    JDMtaUtils.mergeMap(map, concurrentHashMap);
                    for (IJDMADeliver iJDMADeliver : JDMtaUtils.mJDMADeliverList) {
                        if (iJDMADeliver != null) {
                            iJDMADeliver.deliverData(map);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void destroy() {
        JDMaInterface.destroy();
    }

    public static void doH5SpmPvByJs(String text2, String text22, String text3, String text4, String text5) {
        PvInterfaceParam placeholderPvParam;
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "placeHolderPvEnable", "enable")) || TextUtils.isEmpty(text2) || (placeholderPvParam = JDMaInterface.getPlaceholderPvParam()) == null) {
            return;
        }
        try {
            if (text2.equals(placeholderPvParam.associate_id)) {
                SysInterfaceParam sysInterfaceParam = new SysInterfaceParam();
                sysInterfaceParam.eventId = "placeholder_page_event";
                sysInterfaceParam.is_auto = "1";
                if (TextUtils.isEmpty(text22)) {
                    text22 = placeholderPvParam.spm;
                }
                sysInterfaceParam.spm = text22;
                if (TextUtils.isEmpty(text4)) {
                    sysInterfaceParam.page_id = placeholderPvParam.page_id;
                } else {
                    sysInterfaceParam.page_id = text4;
                }
                if (TextUtils.isEmpty(text3)) {
                    sysInterfaceParam.url_full = placeholderPvParam.url_full;
                } else {
                    sysInterfaceParam.url_full = text3;
                }
                if (TextUtils.isEmpty(text5)) {
                    sysInterfaceParam.page_param = placeholderPvParam.page_param;
                } else {
                    sysInterfaceParam.page_param = text5;
                }
                sysInterfaceParam.protocol_version = "2";
                sysInterfaceParam.track_type = "placeholder";
                HashMap map = new HashMap();
                if (placeholderPvParam.map != null) {
                    map.putAll(getNoNullHashMap(map));
                }
                sendSysDataSPM(JdSdk.getInstance().getApplicationContext(), sysInterfaceParam, map);
                JDMaInterface.setPlaceholderPvParam(null);
                JDMaInterface.setPlaceholderPvObject(null);
            }
        } catch (Throwable unused) {
        }
    }

    private static JSONObject generateCurrentSourceObject() {
        JSONObject json2 = new JSONObject();
        try {
            String[] strArr = page1str;
            if (strArr != null) {
                json2.put("lv1_page_name", strArr[0]);
                json2.put("lv1_page_param", page1str[1]);
                json2.put("lv1_event_id", page1str[2]);
                json2.put("lv1_event_param", page1str[3]);
            }
            String[] strArr2 = page2str;
            if (strArr2 != null) {
                json2.put("lv2_page_name", strArr2[0]);
                json2.put("lv2_page_param", page2str[1]);
                json2.put("lv2_event_id", page2str[2]);
                json2.put("lv2_event_param", page2str[3]);
            }
            String[] strArr3 = page3str;
            if (strArr3 != null) {
                json2.put("lv3_page_name", strArr3[0]);
                json2.put("lv3_page_param", page3str[1]);
                json2.put("lv3_event_id", page3str[2]);
                json2.put("lv3_event_param", page3str[3]);
            }
            String[] strArr4 = page4str;
            if (strArr4 != null) {
                json2.put("lv4_page_name", strArr4[0]);
                json2.put("lv4_page_param", page4str[1]);
                json2.put("lv4_event_id", page4str[2]);
                json2.put("lv4_event_param", page4str[3]);
            }
            String[] strArr5 = page5str;
            if (strArr5 != null) {
                json2.put("lv5_page_name", strArr5[0]);
                json2.put("lv5_page_param", page5str[1]);
                json2.put("lv5_event_id", page5str[2]);
                json2.put("lv5_event_param", page5str[3]);
            }
            json2.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
            json2.put("pv_seq", "" + JDMaInterface.getSeq());
            json2.put("sourceType", "" + JDMaInterface.getSourceType());
            json2.put("sourceValue", "" + JDMaInterface.getSourceValue());
            json2.put("cart_ts", "" + System.currentTimeMillis());
            json2.put("cart_sid", "" + JDMaInterface.getOpen_count());
            json2.put("cart_seq", "" + JDMaInterface.getSeq());
            json2.put("cart_jdv", JDMaInterface.getJdv());
        } catch (Throwable unused) {
        }
        return json2;
    }

    private static String getAddressDetail(String text2) {
        try {
            AddressGlobal addressGlobal = AddressUtil.getAddressGlobal(text2);
            if (addressGlobal != null) {
                return addressGlobal.getFourLevelAddress();
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    private static String getAddressLat(String text2) {
        try {
            AddressGlobal addressGlobal = AddressUtil.getAddressGlobal(text2);
            if (addressGlobal != null) {
                return addressGlobal.getLatitude();
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    private static String getAddressLon(String text2) {
        String longitude = "";
        try {
            AddressGlobal addressGlobal = AddressUtil.getAddressGlobal(text2);
            longitude = addressGlobal != null ? addressGlobal.getLongitude() : "";
            getAoiPoi(addressGlobal);
        } catch (Throwable unused) {
        }
        return longitude;
    }

    private static void getAoiPoi(AddressGlobal addressGlobal) {
        String strOptString;
        if (addressGlobal == null || TextUtils.isEmpty(addressGlobal.getAoiInfo())) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject(addressGlobal.getAoiInfo());
            strOptString = !TNConstants.EMPTY_JSON_ARRAY_STR.equals(json2.optString("aoi_data")) ? json2.optString("aoi_data") : "";
        } catch (Throwable unused) {
        }
        setAoiPoi(strOptString, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getBaseInfoDarkId() {
        try {
            return BaseInfo.getWaterMarkDeviceId();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String getCurrentClickSpm() {
        return currentClickSpm;
    }

    public static String getCurrentMicrosecond() {
        return "" + System.currentTimeMillis();
    }

    public static String getCurrentModeTag() {
        if ("2".equals(String.valueOf(JDBModeUtils.getCurrentMode()))) {
            return "7";
        }
        if ("3".equals(String.valueOf(JDBModeUtils.getCurrentMode()))) {
            return "3";
        }
        if (JDElderModeUtils.isElderMode()) {
            return "1";
        }
        return (mIJDMABridgeInit == null || mIJDMABridgeInit.isAcceptPrivacy()) ? "" : "2";
    }

    public static MutableLiveData<String> getCurrentPageId() {
        return currentPageId;
    }

    public static String getCurrentPageName() {
        return currentPageName;
    }

    public static String getCurrentPageSpm() {
        return currentPageSpm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getDateString(String text2) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.CHINA).format(new Date(Long.parseLong(text2)));
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String getDateStringStandard(String text2) {
        try {
            return new SimpleDateFormat("yyyyMMdd HH:mm:ss", Locale.CHINA).format(new Date(Long.parseLong(text2)));
        } catch (Throwable unused) {
            return "";
        }
    }

    @Deprecated
    public static String getEncryptLoginUserName(String text2) {
        return text2;
    }

    @JavascriptInterface
    public static void getFlowMapDataForH5(IRouterParams iRouterParams) {
        JSONObject baseRequestJSONObject;
        if (iRouterParams == null) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject(MtaPopUtil.getSettingJsonString());
            baseRequestJSONObject = PopDataManager.getBaseRequestJSONObject();
            try {
                baseRequestJSONObject.put("cur_date", json2.optString("cur_date"));
                baseRequestJSONObject.put("index_list", json2.optString("index_list"));
                baseRequestJSONObject.put("category_key", json2.optString("category_key"));
                baseRequestJSONObject.put("category_type", json2.optString("category_type"));
                baseRequestJSONObject.put("isFlowMapEnable", String.valueOf(JDMaInterface.isFlowMapEnable()));
                baseRequestJSONObject.put("isPlaybackScreenshotModeEnable", String.valueOf(JDMaInterface.isPlaybackScreenshotXY()));
                baseRequestJSONObject.put("is_beta", JDMaInterface.getFlowMapBeta());
                baseRequestJSONObject.put("is_debug", (MtaPopUtil.isTestData ? 1 : 0) + "");
                baseRequestJSONObject.put("meParams", sFlowMapParam);
                baseRequestJSONObject.put("isSettingShowing", JDMaInterface.getSettingShowSwitch());
                baseRequestJSONObject.put("flowMiddleIconEnable", JDMobileConfig.getInstance().getConfig("jdma", "flowMiddleIconEnable", "enable"));
                baseRequestJSONObject.put("flowPageIconEnable", JDMobileConfig.getInstance().getConfig("jdma", "flowPageIconEnable", "enable"));
                baseRequestJSONObject.put("switchStatus", MtaPopUtil.isDataOn ? "1" : "0");
                if (mIJDMABridgeInit != null) {
                    baseRequestJSONObject.put("area_code", mIJDMABridgeInit.getCurrentOverseasArea());
                }
                baseRequestJSONObject.put("isSpmMode", JDMaInterface.getFlowMapSpmMode());
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            baseRequestJSONObject = null;
        }
        iRouterParams.onCallBack(baseRequestJSONObject);
    }

    public static JSONObject getFlowMapJsonForJdSmallProgram() {
        try {
            JSONObject baseRequestJSONObject = PopDataManager.getBaseRequestJSONObject();
            try {
                baseRequestJSONObject.put("isFlowMapEnable", String.valueOf(JDMaInterface.isFlowMapEnable()));
                baseRequestJSONObject.put("playbackScreenshotXYEnable", String.valueOf(JDMaInterface.isPlaybackScreenshotXY()));
                baseRequestJSONObject.put("is_beta", JDMaInterface.getFlowMapBeta());
                baseRequestJSONObject.put("is_debug", (MtaPopUtil.isTestData ? 1 : 0) + "");
                baseRequestJSONObject.put("meParams", sFlowMapParam);
                return baseRequestJSONObject;
            } catch (Throwable unused) {
                return baseRequestJSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    @JavascriptInterface
    public static void getH5Config(IRouterParams iRouterParams) {
        String config;
        if (iRouterParams == null || TextUtils.isEmpty(iRouterParams.getRouterParam())) {
            return;
        }
        try {
            JSONObject jsonObjectOptJSONObject = new JSONObject(iRouterParams.getRouterParam()).optJSONObject("data");
            if (jsonObjectOptJSONObject != null) {
                config = JDMobileConfig.getInstance().getConfig(jsonObjectOptJSONObject.optString("nameSpace"), jsonObjectOptJSONObject.optString("configName"), jsonObjectOptJSONObject.optString("key"));
            } else {
                config = "";
            }
        } catch (Throwable unused) {
        }
        iRouterParams.onCallBack(config);
    }

    private static HashMap<String, String> getH5Map(JSONObject json2) {
        ArrayList arrayList = new ArrayList(Arrays.asList("pin", "scr", "token", "apv", "uid", TNReplayTrackProcessor.FIELD_PV_SID, "pv_seq", "vts", OpenAppMonitorKeys.STAGE_SEQ, "pid", "clt", "typ", "usc", "umd", "utr", "ucp", "osp", "ma_log_id", "ma_pv_log_id", BaseEvent.MA_TAG, TNReplayTrackProcessor.FIELD_REF, "rpr", "ma_app_id"));
        HashMap<String, String> map = new HashMap<>();
        try {
            if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "h5CliMapEnable", "enable"))) {
                arrayList.add("cli");
                String strOptString = json2.optString("cli");
                map.put("h5_cli", strOptString);
                map.put("osp", strOptString);
            }
            map.put("ma_is_h5", "1");
            Iterator<String> itKeys = json2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString2 = json2.optString(next);
                if (!arrayList.contains(next)) {
                    if ("std".equals(next)) {
                        next = "h5_std";
                    } else if ("jvr".equals(next)) {
                        next = "reserved4";
                    }
                    map.put(next, strOptString2);
                }
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    public static String getIPAddressInternal() {
        if (TextUtils.isEmpty(ipAddress)) {
            loop0: for (String[] strArr : BaseInfo.getNetAddresses()) {
                if (strArr != null) {
                    for (String text2 : strArr) {
                        if (!TextUtils.isEmpty(text2)) {
                            ipAddress = text2.toUpperCase();
                            break loop0;
                        }
                    }
                }
            }
        }
        return ipAddress;
    }

    public static String getJda() {
        return JDMaInterface.getJda();
    }

    public static String getJdv() {
        return JDMaInterface.getJdv();
    }

    private static String getLBSLocationAddress(String text2) {
        try {
            if (mIJDMABridgeInit != null) {
                return mIJDMABridgeInit.getLBSLocationAddress(text2);
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static String getLastEventId() {
        return lastEventId;
    }

    public static String getLatestEpSpmList() {
        return JDMaInterface.getLatestEpSpmList();
    }

    public static String getLatestJDTagString() {
        return JDMaInterface.getLatestJDTagString();
    }

    private static String getLatitude(String text2) {
        return mIJDMABridgeInit != null ? mIJDMABridgeInit.getLatitude(text2) : "";
    }

    private static String getLongitude(String text2) {
        return mIJDMABridgeInit != null ? mIJDMABridgeInit.getLongitude(text2) : "";
    }

    public static MaInitCommonInfo getMaInitCommonInfo(final Context context) {
        MaInitCommonInfo maInitCommonInfo2;
        String text2;
        MaInitCommonInfo maInitCommonInfo3 = maInitCommonInfo;
        if (maInitCommonInfo3 != null) {
            postInitInfoDataIfNeeded();
            return maInitCommonInfo3;
        }
        synchronized (JDMtaUtils.class) {
            try {
                if (maInitCommonInfo == null) {
                    MaInitCommonInfo maInitCommonInfo4 = new MaInitCommonInfo();
                    maInitCommonInfo4.appv = MtaSessionTracker.d();
                    maInitCommonInfo4.build = MtaSessionTracker.c();
                    maInitCommonInfo4.streamId = wg0.a.b();
                    maInitCommonInfo4.darkId = getBaseInfoDarkId();
                    maInitCommonInfo4.appKey = AppProperties.getAppKey();
                    maInitCommonInfo4.setCheckListener(new OnPermissionCheckListener() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.2
                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public String getA2() {
                            return JDMtaUtils.mIJDMABridgeInit != null ? JDMtaUtils.mIJDMABridgeInit.getA2() : "";
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public String getDarkMode() {
                            try {
                                return JDMtaUtils.mIJDMABridgeInit != null ? JDMtaUtils.mIJDMABridgeInit.isDark() : false ? "1" : "0";
                            } catch (Throwable unused) {
                                return "";
                            }
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public void getH5Login(String text22) {
                            if (JDMtaUtils.mIJDMABridgeInit != null) {
                                JDMtaUtils.mIJDMABridgeInit.getH5Login(text22);
                            }
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public String getLang() {
                            try {
                                return MultiLanguageManager.getInstance().getCurrentLanguage().getAlias();
                            } catch (Throwable unused) {
                                return "";
                            }
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public String getMaLang() {
                            try {
                                return MultiLanguageManager.getInstance().getAppInitLocale().toString();
                            } catch (Throwable unused) {
                                return "";
                            }
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public String getPin() {
                            return JDMtaUtils.getUserPin();
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public boolean isTNView(View view) {
                            return false;
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public void refreshHomeApi() {
                            if (JDMtaUtils.mIJDMABridgeInit != null) {
                                JDMtaUtils.mIJDMABridgeInit.BaseEventPost(JDMtaUtils.JDMA_FLOW_MAP_ENABLE, CartCleanConstants.CART_CLEAN_DIALOG_AB, "", "");
                            }
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public void sendAutoTestMessage(String text22) {
                            if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "autoTestToolEnable", "enable"))) {
                                return;
                            }
                            JDMtaUtils.startFloatService(context, text22);
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public void sendChannelException(String text22, String text3, String text4) {
                            try {
                                if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "channelMonitorEnable", "enable"))) {
                                    BizMonitorParam bizMonitorParam = new BizMonitorParam();
                                    bizMonitorParam.bizId = "437";
                                    bizMonitorParam.eventName = "jdmta_channel_exception";
                                    HashMap map = new HashMap();
                                    map.put("exception_type", text22);
                                    map.put(ConstKey.ERROR_MESSAGE, text3);
                                    map.put("no_time_to_write_num", text4);
                                    JDReportInterface.reportCustomData(JdSdk.getInstance().getApplication(), bizMonitorParam, map);
                                }
                            } catch (Throwable unused) {
                            }
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public void sendClickData(ClickInterfaceParam clickInterfaceParam) {
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public void sendDragonData(DragonBean dragonBean) {
                            try {
                                if (!"1".equals(JDMobileConfig.getInstance().getConfig("jdma", "flowMapMonitorEnable", "enable")) || dragonBean == null) {
                                    return;
                                }
                                BizMonitorParam bizMonitorParam = new BizMonitorParam();
                                bizMonitorParam.bizId = dragonBean.draBizId;
                                bizMonitorParam.eventName = dragonBean.draEventName;
                                HashMap map = new HashMap();
                                map.put("event_id", dragonBean.event_id);
                                map.put(JshopConst.KEY_PAGE_ID, dragonBean.page_id);
                                map.put("page_spm", dragonBean.page_spm);
                                map.put("request_id", dragonBean.request_id);
                                map.put(TNReplayTrackProcessor.FIELD_CUR_TIME, dragonBean.cur_time);
                                map.put("last_time", JDMtaUtils.getDateString(dragonBean.last_time));
                                if (!TextUtils.isEmpty(dragonBean.cur_time) && !TextUtils.isEmpty(dragonBean.last_time)) {
                                    map.put("duration_time", String.valueOf(Long.parseLong(dragonBean.cur_time) - Long.parseLong(dragonBean.last_time)));
                                }
                                map.put("h5_page_type", dragonBean.h5_page_type);
                                map.put("url", dragonBean.url);
                                map.put("page_path", dragonBean.page_path);
                                map.put("start_time", dragonBean.auto_scroll_start_time);
                                map.put("start_x", dragonBean.auto_scroll_start_x);
                                map.put("start_y", dragonBean.auto_scroll_start_y);
                                map.put("end_time", dragonBean.auto_scroll_end_time);
                                map.put("end_x", dragonBean.auto_scroll_end_x);
                                map.put("end_y", dragonBean.auto_scroll_end_y);
                                map.put(JshopConst.JSHOP_PROMOTIO_X, dragonBean.field39174);
                                map.put(JshopConst.JSHOP_PROMOTIO_Y, dragonBean.field39175);
                                map.put("text", dragonBean.text);
                                map.put(TNReplayTrackProcessor.FIELD_PV_SID, String.valueOf(JDMaInterface.getOpen_count()));
                                map.put("data_size", dragonBean.data_size);
                                map.put("typ", dragonBean.typ);
                                map.put("ma_sid", dragonBean.maSid);
                                map.put("is_resume_background", dragonBean.coldHotStart);
                                map.put("source", dragonBean.source);
                                map.put(HianalyticsBaseData.SDK_TYPE, dragonBean.sdk_type);
                                map.put("total_count", dragonBean.total_count);
                                map.put("fail_count", dragonBean.fail_count);
                                map.put("ma_sid_source", dragonBean.ma_sid_source);
                                map.put("fail_code", dragonBean.net_fail_code);
                                map.put("fail_msg", dragonBean.net_fail_msg);
                                JDReportInterface.reportCustomData(JdSdk.getInstance().getApplication(), bizMonitorParam, map);
                            } catch (Throwable unused) {
                            }
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public void sendEpData(ExposureInterfaceParam exposureInterfaceParam, MtaViewParam mtaViewParam) {
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public void sendFlowH5Message(String text22, String text3) {
                            if (MtaPopUtil.CAPTURE_PLAYBACK_SCREEN_TRACE_H5.equals(text22) || "capture_playback_screen_trace_manto".equals(text22)) {
                                JDMtaUtils.postCaptureEvent(text3, text22, text22);
                            } else {
                                JDMtaUtils.sendFlowDataToH5(text22);
                            }
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public void sendWebViewTouchMsg(boolean flag) {
                            if (JDMtaUtils.isPlaybackScreenshotModeEnable()) {
                                return;
                            }
                            JDMtaUtils.sendWebViewTouchSwitch(flag);
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public void trackTnView(boolean flag) {
                            JDMtaUtils.isPlaybackScreenshotModeEnable();
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public String updateGuid() {
                            return JDMtaUtils.mIJDMABridgeInit != null ? JDMtaUtils.mIJDMABridgeInit.getUUID() : "";
                        }

                        @Override // com.jingdong.jdma.minterface.OnPermissionCheckListener
                        public String updateStreamId() {
                            return wg0.a.b();
                        }
                    });
                    maInitCommonInfo4.setRequestIdListener(new MaInitCommonInfo.OnRequestIdListener() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.3
                        @Override // com.jingdong.jdma.minterface.MaInitCommonInfo.OnRequestIdListener
                        public String getRequestId(String text22) {
                            return JDMtaUtils.mRequestIdMap.containsKey(text22) ? (String) JDMtaUtils.mRequestIdMap.get(text22) : "";
                        }
                    });
                    maInitCommonInfo4.setTakeScreenListener(new MaInitCommonInfo.OnTakeScreenListener() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.4
                        @Override // com.jingdong.jdma.minterface.MaInitCommonInfo.OnTakeScreenListener
                        public void takeScreen(String text22) {
                            ScreenshotUtil.takeScreenshotAndUpload(LocalScreenshotUtil.DEFAULT_APP_KEY, JDPicUploader.LOGIN_TYPE.LOGIN_TYPE_NONE, text22, 10000L, new ScreenshotUtil.TraceUploadCallback() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.4.1
                                @Override // com.jingdong.common.utils.ScreenshotUtil.TraceUploadCallback
                                public void onFail(Throwable error2, String text3) {
                                    JDMaInterface.takeScreenResult(text3, ProductGalleryViewModel.ON_FAIL, "", "");
                                }

                                @Override // com.jingdong.common.utils.ScreenshotUtil.TraceUploadCallback
                                public void onSuccess(String text3, String text4) {
                                    JDMaInterface.takeScreenResult(text4, "onSuccess", "", text3);
                                }
                            });
                        }
                    });
                    maInitCommonInfo4.app_device = JDMAConfig.ANDROID;
                    if (context != null) {
                        try {
                            String packageName = context.getPackageName();
                            if ("com.jingdong.app.mall".equals(packageName)) {
                                maInitCommonInfo4.proj_id = "1";
                                maInitCommonInfo4.site_id = "JA2015_311210";
                                maInitCommonInfo4.app_id = "app_000001";
                                maInitCommonInfo4.domainInterface = domainInterface;
                            } else {
                                if ("com.jd.jdlite".equals(packageName)) {
                                    maInitCommonInfo4.site_id = "JA2020_3112531";
                                    text2 = "app_000043";
                                } else if ("com.jingdong.joyai.app".equals(packageName)) {
                                    maInitCommonInfo4.site_id = "JA2025_335459";
                                    text2 = "app_000012";
                                } else if ("com.jd.waimai".equals(packageName)) {
                                    maInitCommonInfo4.site_id = "JA2025_335571";
                                    text2 = "app_000015";
                                } else if ("com.jingdong.app.jkcmall".equals(packageName)) {
                                    maInitCommonInfo4.site_id = "JA2025_335548";
                                } else if ("com.jingdong.pdj".equals(packageName)) {
                                    maInitCommonInfo4.site_id = "JA2025_335708";
                                    text2 = "app_000040";
                                }
                                maInitCommonInfo4.app_id = text2;
                            }
                            String metaConfig = AppProperties.getMetaConfig("jdma@site_id");
                            String metaConfig2 = AppProperties.getMetaConfig("jdma@ma_app_id");
                            if (!TextUtils.isEmpty(metaConfig) && !TNConstants.NULL_VALUE.equalsIgnoreCase(metaConfig)) {
                                maInitCommonInfo4.site_id = metaConfig;
                            }
                            if (!TextUtils.isEmpty(metaConfig2) && !TNConstants.NULL_VALUE.equalsIgnoreCase(metaConfig2)) {
                                maInitCommonInfo4.app_id = metaConfig2;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    maInitCommonInfo4.zipFlag = 1;
                    maInitCommonInfo4.setHttpDns(new HttpDns() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.5
                        @Override // com.jingdong.jdma.minterface.HttpDns
                        public String getIpByHost(String text22) {
                            IpModel ipModelByHost = JDHttpDnsToolkit.getInstance().getIpModelByHost(text22);
                            return ipModelByHost != null ? ipModelByHost.getIp() : "";
                        }

                        @Override // com.jingdong.jdma.minterface.HttpDns
                        public boolean isHttpDnsEnabled() {
                            return false;
                        }
                    });
                    maInitCommonInfo4.setJDMABaseInfo(new JDMABaseInfo() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.6
                        @Override // com.jingdong.jdma.minterface.JDMABaseInfo
                        public String getAndroidId() {
                            return BaseInfo.getAndroidId();
                        }

                        @Override // com.jingdong.jdma.minterface.JDMABaseInfo
                        public String getDeviceBrand() {
                            return BaseInfo.getDeviceBrand();
                        }

                        @Override // com.jingdong.jdma.minterface.JDMABaseInfo
                        public String getDeviceModel() {
                            return BaseInfo.getDeviceModel();
                        }

                        @Override // com.jingdong.jdma.minterface.JDMABaseInfo
                        public int getOsVersionInt() {
                            return BaseInfo.getAndroidSDKVersion();
                        }

                        @Override // com.jingdong.jdma.minterface.JDMABaseInfo
                        public String getOsVersionName() {
                            return BaseInfo.getAndroidVersion();
                        }

                        @Override // com.jingdong.jdma.minterface.JDMABaseInfo
                        public String getScreenSize() {
                            return BaseInfo.getScreenWidth() + "*" + BaseInfo.getScreenHeight();
                        }

                        @Override // com.jingdong.jdma.minterface.JDMABaseInfo
                        public String getSimOperator() {
                            return "";
                        }
                    });
                    maInitCommonInfo4.setISwitchQuery(new ISwitchQuery() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.7
                        @Override // com.jingdong.jdma.minterface.ISwitchQuery
                        public String getValueByKey(String text22, String text3, String text4) {
                            return ("newXTime".equals(text22) && "newXTime".equals(text3) && "newXTime".equals(text4)) ? JDMobileConfig.getInstance().getConfig("jdma", "reduceEnable", "enable") : JDMobileConfig.getInstance().getConfig(text22, text3, text4);
                        }

                        @Override // com.jingdong.jdma.minterface.ISwitchQuery
                        public boolean isXTime() {
                            return "1".equals(JDMobileConfig.getInstance().getConfig("jdma", "isMaXTime", "xtime"));
                        }
                    });
                    maInitCommonInfo4.setJDMAListener(new OnJDMAListener() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.8
                        @Override // com.jingdong.jdma.minterface.OnJDMAListener
                        public String getDarkId() {
                            return JDMtaUtils.getBaseInfoDarkId();
                        }

                        @Override // com.jingdong.jdma.minterface.OnJDMAListener
                        public void threadPost(Runnable runnable) {
                        }
                    });
                    if (mIJDMABridgeInit != null) {
                        if (TextUtils.isEmpty(channel)) {
                            channel = mIJDMABridgeInit.getChannel();
                        }
                        maInitCommonInfo4.channel = channel;
                        maInitCommonInfo4.guid = mIJDMABridgeInit.getUUID();
                        maInitCommonInfo4.installationId = mIJDMABridgeInit.getInstallationId();
                    }
                    maInitCommonInfo4.ma_dvc = String.valueOf(BaseInfo.getDeviceType());
                    maInitCommonInfo = maInitCommonInfo4;
                    ThreadManager.light().post(new Runnable() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.9
                        @Override // java.lang.Runnable
                        public void run() {
                            JDMtaUtils.setPackageType();
                            JDMtaUtils.setIsFold();
                        }
                    });
                }
                postInitInfoDataIfNeeded();
                maInitCommonInfo2 = maInitCommonInfo;
            } catch (Throwable error2) {
                throw error2;
            }
        }
        return maInitCommonInfo2;
    }

    public static String getMaRefPage() {
        return JDMaInterface.getMaRefPage();
    }

    @JavascriptInterface
    public static void getMaRefPageForH5(IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        JSONObject json2 = new JSONObject();
        try {
            json2.put("ma_pg_refer", JDMaInterface.getMaRefPage());
        } catch (Throwable unused) {
        }
        iRouterParams.onCallBack(json2);
    }

    public static String getMaReferString() {
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "maReferInterfaceEnable", "enable"))) {
            return "";
        }
        try {
            JSONObject json2 = new JSONObject();
            json2.put("ma_pg_refer", JDMaInterface.getMaRefPage());
            json2.put("ma_pg_spm", JDMaInterface.getMaPgSpm());
            json2.put("ma_et_spm", JDMaInterface.getMaEtSpm());
            json2.put("ma_et_refer", JDMaInterface.getMaRefEvent());
            return json2.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String getMbaSid() {
        return mba_sid;
    }

    public static long getNativeSeq() {
        return JDMaInterface.getNativeSeq();
    }

    public static long getNativeSid() {
        return JDMaInterface.getNativeSid();
    }

    private static HashMap<String, String> getNoNullHashMap(HashMap<String, String> map) {
        if (map == null || "0".equals(JDMobileConfig.getInstance().getConfig("jdma", "removeNullEnable", "enable"))) {
            return new HashMap<>();
        }
        HashMap<String, String> map2 = new HashMap<>();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable unused) {
        }
        return map2;
    }

    private static String getPosMaterialEventId(String text2, String text22, String text3, String text4, String text5) {
        StringBuilder sb2;
        if (TextUtils.isEmpty(text2)) {
            text2 = TNConstants.NULL_VALUE;
        }
        if (TextUtils.isEmpty(text22)) {
            text22 = TNConstants.NULL_VALUE;
        }
        String text6 = !TextUtils.isEmpty(text3) ? text3 : TNConstants.NULL_VALUE;
        if (TextUtils.isEmpty(text4)) {
            text4 = TNConstants.NULL_VALUE;
        }
        if (TextUtils.isEmpty(text3) || text3.length() <= 0 || !NetLogTracer.DEFAULT_VALUE.equals(text3.substring(0, 1))) {
            sb2 = new StringBuilder();
            sb2.append(text2);
            sb2.append(CartConst.CART_STRING_SPLIT_DOT);
            sb2.append(text22);
            sb2.append(CartConst.CART_STRING_SPLIT_DOT);
            sb2.append(text6);
            sb2.append(CartConst.CART_STRING_SPLIT_DOT);
        } else {
            sb2 = new StringBuilder();
            sb2.append(text2);
            sb2.append(CartConst.CART_STRING_SPLIT_DOT);
            sb2.append(text22);
            sb2.append(".null.");
        }
        sb2.append(text4);
        sb2.append(CartConst.CART_STRING_SPLIT_DOT);
        sb2.append(text5);
        return sb2.toString();
    }

    @JavascriptInterface
    public static void getPvSidPvSeq(IRouterParams iRouterParams) {
        JSONObject json2;
        if (iRouterParams == null) {
            return;
        }
        try {
            json2 = new JSONObject();
            try {
                json2.put(TNReplayTrackProcessor.FIELD_PV_SID, JDMaInterface.getOpen_count());
                json2.put("pv_seq", JDMaInterface.getSeq());
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            json2 = null;
        }
        iRouterParams.onCallBack(json2);
    }

    public static String getSessionInfo() {
        return JDMaInterface.getSessionInfo(JdSdk.getInstance().getApplicationContext());
    }

    public static String getSessionInfoUnion() {
        return JDMaInterface.getSessionInfo(JdSdk.getInstance().getApplicationContext());
    }

    public static String getSessionRef() {
        return JDMaInterface.getSessionRef(JdSdk.getInstance().getApplicationContext());
    }

    @JavascriptInterface
    public static void getSessionToH5(IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        JSONObject json2 = new JSONObject();
        try {
            json2.put(TNReplayTrackProcessor.FIELD_PV_SID, JDMaInterface.getOpen_count());
            json2.put("pv_seq", JDMaInterface.getSeq());
            if (mIJDMABridgeInit != null) {
                json2.put("extension_id", mIJDMABridgeInit.Base64EncodeBytes(lastExtensionId.getBytes()));
            }
            json2.put("h5_time", JDMaInterface.getH5Time());
            json2.put("h5_size", JDMaInterface.getH5Size());
            json2.put("ma_is_sparse", String.valueOf(JDBModeUtils.getAdviseVersion()));
            json2.put("ma_b_group", String.valueOf(JDBModeUtils.getPopulationType()));
            json2.put("ma_ab_test", JDBModeUtils.getBuriedExpLabel());
            json2.put("lat", getLatitude(""));
            json2.put(LON, getLongitude(""));
            json2.put("jdv", JDMaInterface.getJdv());
            json2.put(TNReplayTrackProcessor.FIELD_REF, JDMaInterface.getRef());
            json2.put("log-debug", JDMaInterface.getLogDebug());
            if (maInitCommonInfo != null) {
                json2.put("ma_app_id", maInitCommonInfo.app_id);
            }
            json2.put("ma_pg_refer", JDMaInterface.getMaRefPage());
            json2.put("ma_et_refer", JDMaInterface.getMaRefEvent());
            json2.put("h5_black_list", JDMaInterface.getH5BlackList());
            if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "tagEnable", "tag"))) {
                json2.put(BaseEvent.MA_TAG, new JSONArray(JDMaInterface.getMaTag()));
            }
            if (JdSdk.getInstance().getApplicationContext() != null && "com.jingdong.pdj".equals(JdSdk.getInstance().getApplicationContext().getPackageName())) {
                json2.put("ma_product_ver", JDMaInterface.getProductVer());
            }
            json2.put("ma_dark_id", getBaseInfoDarkId());
        } catch (Throwable unused) {
        }
        iRouterParams.onCallBack(json2);
    }

    public static String getShopCartJDTag() {
        return JDMaInterface.getShopCartJDTag();
    }

    public static String getSiteId() {
        return "0".equals(JDMobileConfig.getInstance().getConfig("jdma", "getSiteIdEnable", "enable")) ? "" : maInitCommonInfo.site_id;
    }

    @JavascriptInterface
    public static String getSyncSessionToH5(IRouterParams iRouterParams) {
        JSONObject json2 = new JSONObject();
        try {
            json2.put(TNReplayTrackProcessor.FIELD_PV_SID, JDMaInterface.getOpen_count());
            json2.put("pv_seq", JDMaInterface.getSeq());
        } catch (Throwable unused) {
        }
        return json2.toString();
    }

    public static String getUnpl() {
        return JDMaInterface.getUnpl();
    }

    public static String getUserPathData() {
        try {
            return JDMaInterface.getUserPathData();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getUserPin() {
        return (mIJDMABridgeInit == null || !mIJDMABridgeInit.isAcceptPrivacy() || mIJDMABridgeInit == null) ? "" : mIJDMABridgeInit.getPin();
    }

    private static boolean handle1Page(Context context, String text2, String text22, String text3, String text4, String text5) {
        if (!page1lists.contains(text2)) {
            return false;
        }
        if (text4 == null) {
            text4 = "";
        }
        set1Page(text4, text5, text2, text22);
        return true;
    }

    private static boolean handle2Page(Context context, String text2, String text22, String text3, String text4, String text5) {
        if (!page2lists.contains(text2)) {
            return false;
        }
        if (text4 == null) {
            text4 = "";
        }
        set2Page(text4, text5, text2, text22);
        return true;
    }

    private static boolean handle3Page(Context context, String text2, String text22, String text3, String text4, String text5) {
        if (!page3lists.contains(text2)) {
            return false;
        }
        if (text4 == null) {
            text4 = "";
        }
        set3Page(text4, text5, text2, text22);
        return true;
    }

    private static boolean handle4Page(Context context, String text2, String text22, String text3, String text4, String text5) {
        if (!page4lists.contains(text2)) {
            return false;
        }
        if (text4 == null) {
            text4 = "";
        }
        set4Page(text4, text5, text2, text22);
        return true;
    }

    private static boolean handle5Page(Context context, String text2, String text22, String text3, String text4, String text5) {
        if (!page5lists.contains(text2)) {
            return false;
        }
        if (text4 == null) {
            text4 = "";
        }
        set5Page(text4, text5, text2, text22);
        return true;
    }

    private static boolean handlePage(Context context, String text2, String text22, String text3, String text4, String text5) {
        return handle1Page(context, text2, text22, text3, text4, text5) || handle2Page(context, text2, text22, text3, text4, text5) || handle3Page(context, text2, text22, text3, text4, text5) || handle4Page(context, text2, text22, text3, text4, text5) || handle5Page(context, text2, text22, text3, text4, text5);
    }

    @Deprecated
    public static boolean hasPhonePermission(String text2) {
        return false;
    }

    @JavascriptInterface
    public static void hideFlowMapSetting(IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        JdSdk.getInstance().getApplicationContext().sendBroadcast(new Intent(MtaPopUtil.JDMA_ACTION_FLOW_SETTING_HIDE));
        iRouterParams.onCallBack("1");
    }

    public static void init(Context context) {
        init(context, null);
    }

    public static void initPageEventIds(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5) {
        try {
            page1lists.addAll(Arrays.asList(strArr));
            page2lists.addAll(Arrays.asList(strArr2));
            page3lists.addAll(Arrays.asList(strArr3));
            page4lists.addAll(Arrays.asList(strArr4));
            page5lists.addAll(Arrays.asList(strArr5));
        } catch (Throwable unused) {
        }
    }

    private static boolean isBlackId(String text2, String text22) {
        try {
            String config = JDMobileConfig.getInstance().getConfig("jdma", "blackList", text2);
            if (TextUtils.isEmpty(config)) {
                return false;
            }
            return Arrays.asList(config.split(",")).contains(text22);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isFlowMapEnable() {
        return JDMaInterface.isFlowMapEnable();
    }

    public static boolean isPlaybackScreenshotModeEnable() {
        return JDMaInterface.isPlaybackScreenshotXY();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void mergeMap(HashMap<String, String> map, Map<String, String> map2) {
        if (map == null || map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            try {
                map.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
            } catch (Throwable unused) {
            }
        }
    }

    public static void onClick(Context context, String text2, String text22) {
        try {
            sendCommonData(context, text2, "", "onClick", text22, "", "", "");
        } catch (Throwable unused) {
        }
    }

    public static void onClickWithPageId(Context context, String text2, String text22, String text3) {
        try {
            sendCommonData(context, text2, "", "onClick", text22, "", "", "", text3, "");
        } catch (Throwable unused) {
        }
    }

    public static void onPause() {
        JDMaInterface.onPause();
    }

    public static void onResume(Context context) {
        JDMaInterface.onResume(context);
    }

    public static void onSavePackOrderPage(String text2) {
        try {
            JDMtaCacheTable.insertOrUpdate("p_" + text2, generateCurrentSourceObject().toString());
        } catch (Throwable unused) {
        }
    }

    public static void onSavePackOrderPageWithSkuTag(String text2, String text22) {
        try {
            JSONObject jsonObjectGenerateCurrentSourceObject = generateCurrentSourceObject();
            jsonObjectGenerateCurrentSourceObject.put("sku_tag", text22);
            JDMtaCacheTable.insertOrUpdate("p_" + text2, jsonObjectGenerateCurrentSourceObject.toString());
        } catch (Throwable unused) {
        }
    }

    public static void onSaveProductOrderPage(String text2) {
        try {
            JDMtaCacheTable.insertOrUpdate("s_" + text2, generateCurrentSourceObject().toString());
        } catch (Throwable unused) {
        }
    }

    public static void onSaveProductOrderPageWithSkuTag(String text2, String text22) {
        try {
            JSONObject jsonObjectGenerateCurrentSourceObject = generateCurrentSourceObject();
            jsonObjectGenerateCurrentSourceObject.put("sku_tag", text22);
            JDMtaCacheTable.insertOrUpdate("s_" + text2, jsonObjectGenerateCurrentSourceObject.toString());
        } catch (Throwable unused) {
        }
    }

    public static void parseJdv(String text2) {
        if (!TextUtils.isEmpty(text2) && "1".equals(JDMobileConfig.getInstance().getConfig("jdma", "jdvSmsEnable", "enable"))) {
            String jdv = JDMaInterface.getJdv();
            if (TextUtils.isEmpty(jdv)) {
                return;
            }
            try {
                if ("-1".equals(jdv.split("\\|", -1)[0])) {
                    String strSubstringAfter = substringAfter(text2, "?");
                    int iIndexOf = strSubstringAfter.indexOf(ContainerUtils.FIELD_DELIMITER);
                    StringBuffer stringBuffer = new StringBuffer();
                    if (-1 != iIndexOf) {
                        HashMap map = new HashMap();
                        for (String text22 : strSubstringAfter.split(ContainerUtils.FIELD_DELIMITER, -1)) {
                            if (text22.contains(ContainerUtils.KEY_VALUE_DELIMITER)) {
                                map.put(substringBefore(text22, ContainerUtils.KEY_VALUE_DELIMITER), substringAfter(text22, ContainerUtils.KEY_VALUE_DELIMITER));
                            }
                        }
                        if (map.containsKey("utm_source") && !TextUtils.isEmpty((CharSequence) map.get("utm_source"))) {
                            String text3 = (String) map.get("utm_source");
                            String strValueOf = String.valueOf(System.currentTimeMillis());
                            String text4 = "-";
                            String text5 = (!map.containsKey("utm_campaign") || TextUtils.isEmpty((CharSequence) map.get("utm_campaign"))) ? "-" : (String) map.get("utm_campaign");
                            String text6 = (!map.containsKey("utm_medium") || TextUtils.isEmpty((CharSequence) map.get("utm_medium"))) ? "-" : (String) map.get("utm_medium");
                            if (map.containsKey("utm_term") && !TextUtils.isEmpty((CharSequence) map.get("utm_term"))) {
                                text4 = (String) map.get("utm_term");
                            }
                            stringBuffer.append(TNConstants.NULL_VALUE);
                            stringBuffer.append("|");
                            stringBuffer.append(text3);
                            stringBuffer.append("|");
                            stringBuffer.append(text5);
                            stringBuffer.append("|");
                            stringBuffer.append(text6);
                            stringBuffer.append("|");
                            stringBuffer.append(text4);
                            stringBuffer.append("|");
                            stringBuffer.append(strValueOf);
                        }
                        if (TextUtils.isEmpty(stringBuffer)) {
                            return;
                        }
                        JDMaInterface.setJdv(stringBuffer.toString());
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static List<PlaybackViewBean> parsePlaybackViewBeanList(JSONObject json2) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        try {
            JSONArray jsonArrayOptJSONArray = json2.optJSONArray("list");
            if (jsonArrayOptJSONArray != null && jsonArrayOptJSONArray.length() != 0) {
                for (int index = 0; index < jsonArrayOptJSONArray.length(); index++) {
                    JSONObject jsonObjectOptJSONObject = jsonArrayOptJSONArray.optJSONObject(index);
                    PlaybackViewBean playbackViewBean = new PlaybackViewBean();
                    playbackViewBean.spm = jsonObjectOptJSONObject.optString("spm");
                    playbackViewBean.bizType = jsonObjectOptJSONObject.optString("bizType");
                    playbackViewBean.field38871 = jsonObjectOptJSONObject.optString(JshopConst.JSHOP_PROMOTIO_X);
                    playbackViewBean.field38872 = jsonObjectOptJSONObject.optString(JshopConst.JSHOP_PROMOTIO_Y);
                    playbackViewBean.width = jsonObjectOptJSONObject.optString("width");
                    playbackViewBean.height = jsonObjectOptJSONObject.optString("height");
                    playbackViewBean.source = jsonObjectOptJSONObject.optString("source");
                    copyOnWriteArrayList.add(playbackViewBean);
                }
            }
        } catch (Throwable unused) {
        }
        return copyOnWriteArrayList;
    }

    private static void performH5ReportException(String text2, String text22, String text3, String text4, String text5, String text6) {
        try {
            if ("".equals(text22)) {
                return;
            }
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "349";
            bizMonitorParam.eventName = "jdmta_exception";
            HashMap map = new HashMap();
            map.put("exception_type", text2);
            map.put("spm", text22);
            map.put("biz_type", text3);
            map.put(JshopConst.KEY_PAGE_ID, text4);
            map.put("event_id", text5);
            map.put("type", text6);
            JDReportInterface.reportCustomData(JdSdk.getInstance().getApplication(), bizMonitorParam, map);
        } catch (Throwable unused) {
        }
    }

    public static void performReport(String text2, String text22) {
        try {
            if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "streamMapEnable", "enable"))) {
                BizMonitorParam bizMonitorParam = new BizMonitorParam();
                bizMonitorParam.bizId = "84";
                bizMonitorParam.eventName = text2;
                HashMap map = new HashMap();
                map.put("a2", text22 + "");
                map.put("time", System.currentTimeMillis() + "");
                JDReportInterface.reportCustomData(JdSdk.getInstance().getApplication(), bizMonitorParam, map);
            }
        } catch (Throwable unused) {
        }
    }

    public static void postCaptureEvent(String text2, String text22, String text3) {
        com.jingdong.cleanmvp.common.BaseEvent baseEvent = new com.jingdong.cleanmvp.common.BaseEvent(text22, text3);
        Bundle bundle = new Bundle();
        bundle.putString("traceId", text2);
        baseEvent.setBundle(bundle);
        EventBus.getDefault().post(baseEvent);
    }

    private static void postInitInfoDataIfNeeded() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicLong atomicLong = firstPostInfoTime;
        atomicLong.compareAndSet(0L, jCurrentTimeMillis);
        if ((jCurrentTimeMillis - atomicLong.get() < 1000 || !MtaSessionTracker.e()) && initInfoPosting.compareAndSet(false, true)) {
            try {
                ThreadManager.light().post(new Runnable() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.11
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            JDMtaUtils.setInitInfoData();
                        } finally {
                            JDMtaUtils.initInfoPosting.set(false);
                        }
                    }
                });
            } catch (Throwable unused) {
                initInfoPosting.set(false);
            }
        }
    }

    public static void putRequestId(String text2, String text22) {
    }

    @JavascriptInterface
    public static void registerCapture(IRouterParams iRouterParams) {
        JDMaInterface.registerCapture();
        iRouterParams.onCallBack(null);
    }

    public static void removeJDMADeliver(IJDMADeliver iJDMADeliver) {
        try {
            mJDMADeliverList.remove(iJDMADeliver);
        } catch (Throwable unused) {
        }
    }

    public static void removeUserProperty(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        JDMaInterface.removeUserProperty(text2);
    }

    public static void scrollEnd(Activity activity, String text2, String text22) {
    }

    @Deprecated
    public static void sendCDNImageData(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7) {
        getMaInitCommonInfo(context);
        if (context == null || text2 == null) {
            return;
        }
        PropertyInterfaceParam propertyInterfaceParam = new PropertyInterfaceParam();
        propertyInterfaceParam.pin = getUserPin();
        propertyInterfaceParam.lon = getLongitude("");
        propertyInterfaceParam.lat = getLatitude("");
        propertyInterfaceParam.ma_full_cache = getAddressDetail("");
        propertyInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        propertyInterfaceParam.ma_lat_cache = getAddressLat("");
        propertyInterfaceParam.ma_lon_cache = getAddressLon("");
        propertyInterfaceParam.page_name = text2;
        propertyInterfaceParam.page_param = text22;
        propertyInterfaceParam.pic_ts = text3;
        propertyInterfaceParam.pic_url = text4;
        propertyInterfaceParam.pic_endts = text5;
        propertyInterfaceParam.pic_size = text6;
        propertyInterfaceParam.cdn_ip = text7;
        propertyInterfaceParam.ldns_ip = getIPAddressInternal();
        JDMaInterface.sendPropertyData(context, maInitCommonInfo, propertyInterfaceParam);
        deliver(propertyInterfaceParam);
    }

    public static void sendClickData(MtaClickParam mtaClickParam) {
        if (mtaClickParam == null) {
            return;
        }
        getMaInitCommonInfo(JdSdk.getInstance().getApplicationContext());
        completeCommonParams(mtaClickParam);
        JDMaInterface.sendData(JdSdk.getInstance().getApplicationContext(), maInitCommonInfo, mtaClickParam);
        deliver(mtaClickParam);
    }

    public static void sendClickDataWithExt(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, String text10, String text11, String text12, HashMap<String, String> map) {
        String text13 = text7;
        HashMap<String, String> map2 = map;
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("cl", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        String text14 = "";
        if (map2 == null) {
            map2 = new HashMap<>();
        } else if (map2.containsKey(BaseEvent.LBS_SCENE_ID)) {
            text14 = map2.get(BaseEvent.LBS_SCENE_ID);
        }
        map2.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        map2.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        clickInterfaceParam.ma_full_cache = getAddressDetail(text14);
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        clickInterfaceParam.lat = getLatitude(text14);
        clickInterfaceParam.lon = getLongitude(text14);
        clickInterfaceParam.ma_lat_cache = getAddressLat(text14);
        clickInterfaceParam.ma_lon_cache = getAddressLon(text14);
        clickInterfaceParam.event_id = text2;
        clickInterfaceParam.event_param = text22;
        clickInterfaceParam.event_func = text3;
        clickInterfaceParam.page_id = text4;
        clickInterfaceParam.page_name = text5;
        clickInterfaceParam.page_param = text6;
        if (text13 != null) {
            if (text13.equals("ProductDetailNewActivity")) {
                text13 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
            }
            clickInterfaceParam.next_page_name = text13;
        }
        clickInterfaceParam.jsonParam = text8;
        clickInterfaceParam.shop = text9;
        clickInterfaceParam.ord = text10;
        clickInterfaceParam.sku = text11;
        clickInterfaceParam.sku_tag = text12;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            clickInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map2));
        } catch (Throwable unused) {
        }
        updateLastExtensionID(clickInterfaceParam.map);
        updateLastClickParam(text2, text22, text6);
        clickInterfaceParam.pin = getUserPin();
        lastEventId = text2;
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        handlePage(context, text2, text22, text3, text5, text6);
    }

    public static void sendCommonData(Context context, String text2, String text22, String text3, Object obj, String text4, Class cls, String text5) {
        sendCommonData(context, text2, text22, text3, obj, text4, cls, text5, "");
    }

    public static void sendCommonData4ProductDetail(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, String text10, HashMap<String, String> map) {
        HashMap<String, String> map2 = map;
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("cl", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        String text11 = "";
        if (map2 == null) {
            map2 = new HashMap<>();
        } else if (map2.containsKey(BaseEvent.LBS_SCENE_ID)) {
            text11 = map2.get(BaseEvent.LBS_SCENE_ID);
        }
        map2.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        map2.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        clickInterfaceParam.ma_full_cache = getAddressDetail(text11);
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        clickInterfaceParam.lat = getLatitude(text11);
        clickInterfaceParam.lon = getLongitude(text11);
        clickInterfaceParam.ma_lat_cache = getAddressLat(text11);
        clickInterfaceParam.ma_lon_cache = getAddressLon(text11);
        clickInterfaceParam.event_id = text2;
        clickInterfaceParam.event_param = text22;
        clickInterfaceParam.next_page_name = text9;
        clickInterfaceParam.page_name = text5;
        clickInterfaceParam.page_param = text6;
        clickInterfaceParam.pin = getUserPin();
        clickInterfaceParam.page_id = text4;
        clickInterfaceParam.shop = text8;
        clickInterfaceParam.sku_tag = text7;
        lastEventId = text2;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            clickInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map2));
        } catch (Throwable unused) {
        }
        updateLastExtensionID(clickInterfaceParam.map);
        updateLastClickParam(text2, text22, text6);
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        handlePage(context, text2, text22, text3, text5, text6);
    }

    public static void sendCommonDataForPromotionListPage(Context context, String text2, String text22, String text3, Object obj, String text4, Class cls, String text5, String text6) {
        sendCommonDataForPromotionListPage(context, text2, text22, text3, obj, text4, cls != null ? cls.getName() : "", text5, text6);
    }

    public static void sendCommonDataWithExt(Context context, String text2, String text22, String text3, Object obj, String text4, Class cls, String text5, String text6, HashMap<String, String> map) {
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("cl", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        String text7 = "";
        String name = obj != null ? obj.getClass().getName() : "";
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        if (map == null) {
            map = new HashMap<>();
        } else if (map.containsKey(BaseEvent.LBS_SCENE_ID)) {
            text7 = map.get(BaseEvent.LBS_SCENE_ID);
        }
        map.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        map.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        clickInterfaceParam.ma_full_cache = getAddressDetail(text7);
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        clickInterfaceParam.lat = getLatitude(text7);
        clickInterfaceParam.lon = getLongitude(text7);
        clickInterfaceParam.ma_lat_cache = getAddressLat(text7);
        clickInterfaceParam.ma_lon_cache = getAddressLon(text7);
        clickInterfaceParam.event_id = text2;
        clickInterfaceParam.event_param = text22;
        clickInterfaceParam.page_id = text6;
        if (cls != null) {
            clickInterfaceParam.next_page_name = cls.getSimpleName().equals("ProductDetailNewActivity") ? "com.jingdong.app.mall.product.ProductDetailNewLastActivity" : cls.getName();
        }
        clickInterfaceParam.page_name = name;
        clickInterfaceParam.page_param = text4;
        clickInterfaceParam.event_func = text3;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            clickInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused) {
        }
        updateLastExtensionID(clickInterfaceParam.map);
        updateLastClickParam(text2, text22, text4);
        clickInterfaceParam.pin = getUserPin();
        lastEventId = text2;
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        handlePage(context, text2, text22, text3, name, text4);
    }

    public static void sendCommonDataWithExtParam(Context context, String text2, String text22, String text3, Object obj, String text4, String text5, String text6, String text7, String... strArr) {
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("cl", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        String name = obj != null ? obj instanceof String ? (String) obj : obj.getClass().getName() : "";
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        clickInterfaceParam.ma_full_cache = getAddressDetail("");
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        clickInterfaceParam.lat = getLatitude("");
        clickInterfaceParam.lon = getLongitude("");
        clickInterfaceParam.ma_lat_cache = getAddressLat("");
        clickInterfaceParam.ma_lon_cache = getAddressLon("");
        clickInterfaceParam.event_id = text2;
        clickInterfaceParam.event_param = text22;
        clickInterfaceParam.page_name = name;
        clickInterfaceParam.page_param = text4;
        clickInterfaceParam.page_id = text7;
        clickInterfaceParam.event_func = text3;
        clickInterfaceParam.pin = getUserPin();
        if (text5 != null) {
            if (text5.endsWith("ProductDetailNewActivity")) {
                text5 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
            }
            clickInterfaceParam.next_page_name = text5;
        }
        if (strArr != null && strArr.length > 1) {
            if (clickInterfaceParam.map == null) {
                clickInterfaceParam.map = new ConcurrentHashMap<>();
            }
            for (int index = 0; index < strArr.length; index += 2) {
                String text8 = strArr[index];
                int index12 = index + 1;
                if (index12 >= strArr.length) {
                    break;
                }
                String text9 = strArr[index12];
                if (text8 != null && !text8.isEmpty() && text9 != null && !text9.isEmpty()) {
                    clickInterfaceParam.map.put(text8, text9);
                }
            }
        }
        updateLastExtensionID(clickInterfaceParam.map);
        updateLastClickParam(text2, text22, text4);
        ConcurrentHashMap<String, String> concurrentHashMap = clickInterfaceParam.map;
        if (concurrentHashMap == null) {
            ConcurrentHashMap<String, String> concurrentHashMap2 = new ConcurrentHashMap<>();
            concurrentHashMap2.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
            clickInterfaceParam.map = concurrentHashMap2;
        } else {
            concurrentHashMap.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        }
        clickInterfaceParam.map.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        lastEventId = text2;
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        handlePage(context, text2, text22, text3, name, text4);
    }

    @Deprecated
    private static void sendData(Context context, HashMap<String, String> map, int index) {
    }

    @JavascriptInterface
    public static void sendDataFromH5(IRouterParams iRouterParams) {
        if (iRouterParams == null || TextUtils.isEmpty(iRouterParams.getRouterParam())) {
            return;
        }
        JDMaInterface.recordLogFromH5(iRouterParams.getRouterParam());
    }

    @Deprecated
    public static void sendEpData(Context context, Object obj, String text2, String text22, String text3, String text4, String text5, String text6, String text7) {
        String string;
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text3)) || isBlackId("ep", text3)) {
            return;
        }
        getMaInitCommonInfo(context);
        if (context == null) {
            return;
        }
        if (obj != null) {
            string = obj instanceof String ? obj.toString() : obj.getClass().getName();
        } else {
            string = "";
        }
        ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
        exposureInterfaceParam.lat = getLatitude("");
        exposureInterfaceParam.lon = getLongitude("");
        exposureInterfaceParam.ma_full_cache = getAddressDetail("");
        exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        exposureInterfaceParam.ma_lat_cache = getAddressLat("");
        exposureInterfaceParam.ma_lon_cache = getAddressLon("");
        exposureInterfaceParam.page_name = string;
        exposureInterfaceParam.page_id = text2;
        exposureInterfaceParam.page_param = text22;
        exposureInterfaceParam.pin = getUserPin();
        exposureInterfaceParam.orderId = text6;
        exposureInterfaceParam.shopId = text5;
        exposureInterfaceParam.eventId = text3;
        exposureInterfaceParam.eventParam = text4;
        exposureInterfaceParam.ep_flag = "1";
        HashMap map = new HashMap();
        map.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
        map.put("pv_seq", "" + JDMaInterface.getSeq());
        if (!TextUtils.isEmpty(text7)) {
            map.put("sku_tag", "" + text7);
        }
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            exposureInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused) {
        }
        JDMaInterface.sendExposureData(context, maInitCommonInfo, exposureInterfaceParam);
        deliver(exposureInterfaceParam);
    }

    public static void sendExposureData(Context context, ExposureInterfaceParam exposureInterfaceParam, MtaViewParam mtaViewParam) {
        if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "streamMapMixEnable", "enable")) && context != null) {
            if (exposureInterfaceParam == null) {
                exposureInterfaceParam = new ExposureInterfaceParam();
            }
            if (isBlackId("ep", exposureInterfaceParam.eventId)) {
                return;
            }
            getMaInitCommonInfo(context);
            String text2 = exposureInterfaceParam.sceneId;
            exposureInterfaceParam.lat = getLatitude(text2);
            exposureInterfaceParam.lon = getLongitude(text2);
            exposureInterfaceParam.ma_full_cache = getAddressDetail(text2);
            exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
            exposureInterfaceParam.ma_lat_cache = getAddressLat(text2);
            exposureInterfaceParam.ma_lon_cache = getAddressLon(text2);
            exposureInterfaceParam.pin = getUserPin();
            if (exposureInterfaceParam.map == null) {
                exposureInterfaceParam.map = new ConcurrentHashMap<>();
            }
            exposureInterfaceParam.map.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
            exposureInterfaceParam.map.put("pv_seq", "" + JDMaInterface.getSeq());
            exposureInterfaceParam.map.put("ma_trafficmap_fusion", "1");
            if (mtaViewParam != null) {
                exposureInterfaceParam.map.put(TRAFFIC_MAP_FLOOR_ID, "" + mtaViewParam.flowMapFloorId);
                exposureInterfaceParam.map.put(TRAFFIC_MAP_EXT_FLOOR_ID, "" + mtaViewParam.flowMapExtFloorId);
                exposureInterfaceParam.map.put(TRAFFIC_MAP_POSITION_ID, "" + mtaViewParam.flowMapPositionId);
                exposureInterfaceParam.map.put(TRAFFIC_MAP_MATERIAL_ID, "" + mtaViewParam.flowMapMaterialId);
                exposureInterfaceParam.map.put(TRAFFIC_MAP_MATERIAL_NAME, "" + mtaViewParam.flowMapMaterialName);
                exposureInterfaceParam.map.put(TRAFFIC_MAP_SEARCH_SOURCE, "" + mtaViewParam.flowMapSearchSource);
            }
            JDMaInterface.sendExposureData(context, exposureInterfaceParam, mtaViewParam);
            deliver(exposureInterfaceParam);
        }
    }

    @Deprecated
    public static void sendExposureDataExtend(Context context, Object obj, String text2, String text22, String text3, String text4, String text5, String text6, String text7, HashMap<String, String> map) {
        String string;
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text3)) || isBlackId("ep", text3)) {
            return;
        }
        getMaInitCommonInfo(context);
        if (context == null) {
            return;
        }
        if (obj != null) {
            string = obj instanceof String ? obj.toString() : obj.getClass().getName();
        } else {
            string = "";
        }
        ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
        exposureInterfaceParam.lat = getLatitude("");
        exposureInterfaceParam.lon = getLongitude("");
        exposureInterfaceParam.ma_full_cache = getAddressDetail("");
        exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        exposureInterfaceParam.ma_lat_cache = getAddressLat("");
        exposureInterfaceParam.ma_lon_cache = getAddressLon("");
        exposureInterfaceParam.page_name = string;
        exposureInterfaceParam.page_id = text2;
        exposureInterfaceParam.page_param = text22;
        exposureInterfaceParam.pin = getUserPin();
        exposureInterfaceParam.orderId = text6;
        exposureInterfaceParam.shopId = text5;
        exposureInterfaceParam.eventId = text3;
        exposureInterfaceParam.eventParam = text4;
        HashMap map2 = new HashMap();
        map2.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
        map2.put("pv_seq", "" + JDMaInterface.getSeq());
        if (!TextUtils.isEmpty(text7)) {
            map2.put("sku_tag", "" + text7);
        }
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            exposureInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map2));
        } catch (Throwable unused) {
        }
        if (map != null) {
            if (map.containsKey("scene")) {
                exposureInterfaceParam.scene = map.get("scene");
            }
            if (map.containsKey("lat")) {
                exposureInterfaceParam.lat = map.get("lat");
            }
            if (map.containsKey(LON)) {
                exposureInterfaceParam.lon = map.get(LON);
            }
        }
        JDMaInterface.sendExposureData(context, maInitCommonInfo, exposureInterfaceParam);
        deliver(exposureInterfaceParam);
    }

    @Deprecated
    public static void sendExposureDataOverLoad(Context context, String text2, String text22, String text3, String text4, String text5) {
        sendExposureData(context, text5, text4, text3, text2, text22, "", "", "");
    }

    @Deprecated
    public static void sendExposureDataWithExt(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, String text10, HashMap<String, String> map) {
        try {
            if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text22)) || isBlackId("ep", text22)) {
                return;
            }
            getMaInitCommonInfo(context);
            if (context == null) {
                return;
            }
            ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
            String text11 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
            exposureInterfaceParam.lat = getLatitude(text11);
            exposureInterfaceParam.lon = getLongitude(text11);
            exposureInterfaceParam.ma_full_cache = getAddressDetail(text11);
            exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
            exposureInterfaceParam.ma_lat_cache = getAddressLat(text11);
            exposureInterfaceParam.ma_lon_cache = getAddressLon(text11);
            exposureInterfaceParam.page_name = text5;
            exposureInterfaceParam.page_id = text4;
            exposureInterfaceParam.page_param = text6;
            exposureInterfaceParam.pin = text2;
            exposureInterfaceParam.orderId = text9;
            exposureInterfaceParam.shopId = text8;
            exposureInterfaceParam.eventId = text22;
            exposureInterfaceParam.eventParam = text3;
            exposureInterfaceParam.jsonParam = text7;
            HashMap<String, String> map2 = map == null ? new HashMap<>() : map;
            map2.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
            map2.put("pv_seq", "" + JDMaInterface.getSeq());
            if (!TextUtils.isEmpty(text10)) {
                map2.put("sku_tag", "" + text10);
            }
            try {
                ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
                exposureInterfaceParam.map = concurrentHashMap;
                concurrentHashMap.putAll(getNoNullHashMap(map2));
            } catch (Throwable unused) {
            }
            JDMaInterface.sendExposureData(context, maInitCommonInfo, exposureInterfaceParam);
            deliver(exposureInterfaceParam);
        } catch (Throwable unused2) {
        }
    }

    @Deprecated
    public static void sendExposureExtend(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, HashMap<String, String> map, HashMap<String, String> map2) {
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("ep", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        if (context == null) {
            return;
        }
        ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
        String text10 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
        exposureInterfaceParam.lat = getLatitude(text10);
        exposureInterfaceParam.lon = getLongitude(text10);
        exposureInterfaceParam.ma_full_cache = getAddressDetail(text10);
        exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        exposureInterfaceParam.ma_lat_cache = getAddressLat(text10);
        exposureInterfaceParam.ma_lon_cache = getAddressLon(text10);
        exposureInterfaceParam.page_name = text4;
        exposureInterfaceParam.page_id = text3;
        exposureInterfaceParam.page_param = text5;
        exposureInterfaceParam.pin = getUserPin();
        exposureInterfaceParam.orderId = text8;
        exposureInterfaceParam.shopId = text7;
        exposureInterfaceParam.eventId = text2;
        exposureInterfaceParam.eventParam = text22;
        exposureInterfaceParam.jsonParam = text6;
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
        map.put("pv_seq", "" + JDMaInterface.getSeq());
        if (!TextUtils.isEmpty(text9)) {
            map.put("sku_tag", "" + text9);
        }
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            exposureInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused) {
        }
        if (map2 != null) {
            if (map2.containsKey("scene")) {
                exposureInterfaceParam.scene = map2.get("scene");
            }
            if (map2.containsKey("lat")) {
                exposureInterfaceParam.lat = map2.get("lat");
            }
            if (map2.containsKey(LON)) {
                exposureInterfaceParam.lon = map2.get(LON);
            }
        }
        JDMaInterface.sendExposureData(context, maInitCommonInfo, exposureInterfaceParam);
        deliver(exposureInterfaceParam);
    }

    public static void sendFlowDataToH5(String text2) {
        try {
            if (mIJDMABridgeInit != null) {
                mIJDMABridgeInit.BaseEventPost(JDMA_FLOW_MAP_SEND_DATA_H5, "", JDMA_FLOW_MAP_SEND_DATA_H5, text2);
            }
        } catch (Throwable unused) {
        }
    }

    private static void sendH5ClickDataV1(Context context, String text2, String text22, String text3, String text4, String text5, String text6, HashMap<String, String> map) {
        if (map == null || context == null) {
            return;
        }
        sendClickDataWithExt(context, text2, text22, "", text3, text4, text5, "", text6, map);
    }

    private static void sendH5CustomDataV1(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, HashMap<String, String> map) {
        PersonalizeInterfaceParam.SubType subType;
        if (map == null || context == null) {
            return;
        }
        try {
            PersonalizeInterfaceParam personalizeInterfaceParam = new PersonalizeInterfaceParam();
            if (!"duration".equals(text2)) {
                if ("scroll".equals(text2)) {
                    subType = PersonalizeInterfaceParam.SubType.scroll;
                }
                personalizeInterfaceParam.eventId = text22;
                personalizeInterfaceParam.eventParam = text3;
                personalizeInterfaceParam.page_id = text4;
                personalizeInterfaceParam.page_name = text5;
                personalizeInterfaceParam.page_param = text6;
                personalizeInterfaceParam.jsonParam = text7;
                sendSPMPersonalizeData(context, personalizeInterfaceParam, map);
            }
            subType = PersonalizeInterfaceParam.SubType.duration;
            personalizeInterfaceParam.ma_subtype = subType;
            personalizeInterfaceParam.eventId = text22;
            personalizeInterfaceParam.eventParam = text3;
            personalizeInterfaceParam.page_id = text4;
            personalizeInterfaceParam.page_name = text5;
            personalizeInterfaceParam.page_param = text6;
            personalizeInterfaceParam.jsonParam = text7;
            sendSPMPersonalizeData(context, personalizeInterfaceParam, map);
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public static void sendH5DataV1(IRouterParams iRouterParams) {
        Object obj;
        Object obj2;
        if (!"1".equals(JDMobileConfig.getInstance().getConfig("jdma", "h5ReportV1", "enable")) || iRouterParams == null || TextUtils.isEmpty(iRouterParams.getRouterParam())) {
            return;
        }
        try {
            JSONObject jsonObjectOptJSONObject = new JSONObject(iRouterParams.getRouterParam()).optJSONObject("data");
            if (jsonObjectOptJSONObject != null) {
                String strOptString = jsonObjectOptJSONObject.optString("mba_sid");
                if (!TextUtils.isEmpty(strOptString)) {
                    mba_sid = strOptString;
                }
                try {
                    if (jsonObjectOptJSONObject.has("typ")) {
                        String strOptString2 = jsonObjectOptJSONObject.optString("typ");
                        String strOptString3 = jsonObjectOptJSONObject.optString("lts");
                        obj = "1";
                        if ("pv".equals(strOptString2)) {
                            String strOptString4 = jsonObjectOptJSONObject.optString(JshopConst.KEY_PAGE_ID);
                            jsonObjectOptJSONObject.remove(JshopConst.KEY_PAGE_ID);
                            String strOptString5 = jsonObjectOptJSONObject.optString("ctp");
                            jsonObjectOptJSONObject.remove("ctp");
                            String strOptString6 = jsonObjectOptJSONObject.optString("par");
                            jsonObjectOptJSONObject.remove("par");
                            jsonObjectOptJSONObject.put("page_time", getDateStringStandard(jsonObjectOptJSONObject.optString("ctm")));
                            jsonObjectOptJSONObject.put("report_time", getDateStringStandard(jsonObjectOptJSONObject.optString("report_ts")));
                            sendH5PvDataV1(JdSdk.getInstance().getApplicationContext(), strOptString4, strOptString5, strOptString6, getH5Map(jsonObjectOptJSONObject));
                        } else if ("ep".equals(strOptString2)) {
                            String strOptString7 = jsonObjectOptJSONObject.optString("event_id");
                            jsonObjectOptJSONObject.remove("event_id");
                            String strOptString8 = jsonObjectOptJSONObject.optString("event_param");
                            jsonObjectOptJSONObject.remove("event_param");
                            String strOptString9 = jsonObjectOptJSONObject.optString(JshopConst.KEY_PAGE_ID);
                            jsonObjectOptJSONObject.remove(JshopConst.KEY_PAGE_ID);
                            String strOptString10 = jsonObjectOptJSONObject.optString("ctp");
                            jsonObjectOptJSONObject.remove("ctp");
                            String strOptString11 = jsonObjectOptJSONObject.optString("par");
                            jsonObjectOptJSONObject.remove("par");
                            String strOptString12 = jsonObjectOptJSONObject.optString("json_param");
                            jsonObjectOptJSONObject.remove("json_param");
                            sendH5EpDataV1(JdSdk.getInstance().getApplicationContext(), strOptString7, strOptString8, strOptString9, strOptString10, strOptString11, strOptString12, getH5Map(jsonObjectOptJSONObject));
                        } else if ("cl".equals(strOptString2)) {
                            String strOptString13 = jsonObjectOptJSONObject.optString("event_id");
                            jsonObjectOptJSONObject.remove("event_id");
                            String strOptString14 = jsonObjectOptJSONObject.optString("event_param");
                            jsonObjectOptJSONObject.remove("event_param");
                            String strOptString15 = jsonObjectOptJSONObject.optString(JshopConst.KEY_PAGE_ID);
                            jsonObjectOptJSONObject.remove(JshopConst.KEY_PAGE_ID);
                            String strOptString16 = jsonObjectOptJSONObject.optString("ctp");
                            jsonObjectOptJSONObject.remove("ctp");
                            String strOptString17 = jsonObjectOptJSONObject.optString("par");
                            jsonObjectOptJSONObject.remove("par");
                            String strOptString18 = jsonObjectOptJSONObject.optString("json_param");
                            jsonObjectOptJSONObject.remove("json_param");
                            jsonObjectOptJSONObject.put("click_time", getDateStringStandard(jsonObjectOptJSONObject.optString("ctm")));
                            jsonObjectOptJSONObject.put("report_time", getDateStringStandard(jsonObjectOptJSONObject.optString("report_ts")));
                            sendH5ClickDataV1(JdSdk.getInstance().getApplicationContext(), strOptString13, strOptString14, strOptString15, strOptString16, strOptString17, strOptString18, getH5Map(jsonObjectOptJSONObject));
                        } else if ("sys".equals(strOptString2)) {
                            String strOptString19 = jsonObjectOptJSONObject.optString("event_id");
                            jsonObjectOptJSONObject.remove("event_id");
                            String strOptString20 = jsonObjectOptJSONObject.optString("event_param");
                            jsonObjectOptJSONObject.remove("event_param");
                            String strOptString21 = jsonObjectOptJSONObject.optString(JshopConst.KEY_PAGE_ID);
                            jsonObjectOptJSONObject.remove(JshopConst.KEY_PAGE_ID);
                            String strOptString22 = jsonObjectOptJSONObject.optString("ctp");
                            jsonObjectOptJSONObject.remove("ctp");
                            String strOptString23 = jsonObjectOptJSONObject.optString("par");
                            jsonObjectOptJSONObject.remove("par");
                            String strOptString24 = jsonObjectOptJSONObject.optString("json_param");
                            jsonObjectOptJSONObject.remove("json_param");
                            sendH5SysDataV1(JdSdk.getInstance().getApplicationContext(), strOptString19, strOptString20, strOptString21, strOptString22, strOptString23, strOptString24, getH5Map(jsonObjectOptJSONObject));
                        } else if (JDMAImpl.UNION_TYPE_SERVER.equals(strOptString2) && "od".equals(strOptString3)) {
                            String strOptString25 = jsonObjectOptJSONObject.optString("ord");
                            jsonObjectOptJSONObject.remove("ord");
                            String strOptString26 = jsonObjectOptJSONObject.optString("prod_id");
                            jsonObjectOptJSONObject.remove("prod_id");
                            String strOptString27 = jsonObjectOptJSONObject.optString("ord_type");
                            jsonObjectOptJSONObject.remove("ord_type");
                            String strOptString28 = jsonObjectOptJSONObject.optString("order_total_fee");
                            jsonObjectOptJSONObject.remove("order_total_fee");
                            String strOptString29 = jsonObjectOptJSONObject.optString("quantity");
                            jsonObjectOptJSONObject.remove("quantity");
                            jsonObjectOptJSONObject.put("order_time", getDateStringStandard(jsonObjectOptJSONObject.optString("ctm")));
                            jsonObjectOptJSONObject.put("report_time", getDateStringStandard(jsonObjectOptJSONObject.optString("report_ts")));
                            jsonObjectOptJSONObject.put("order_ts", jsonObjectOptJSONObject.optString("ctm"));
                            sendH5OrderDataV1(JdSdk.getInstance().getApplicationContext(), strOptString25, strOptString28, strOptString26, strOptString29, getH5Map(jsonObjectOptJSONObject), strOptString27);
                        } else if ("custom".equals(strOptString2)) {
                            String strOptString30 = jsonObjectOptJSONObject.optString("event_id");
                            jsonObjectOptJSONObject.remove("event_id");
                            String strOptString31 = jsonObjectOptJSONObject.optString("event_param");
                            jsonObjectOptJSONObject.remove("event_param");
                            String strOptString32 = jsonObjectOptJSONObject.optString(JshopConst.KEY_PAGE_ID);
                            jsonObjectOptJSONObject.remove(JshopConst.KEY_PAGE_ID);
                            String strOptString33 = jsonObjectOptJSONObject.optString("ctp");
                            jsonObjectOptJSONObject.remove("ctp");
                            String strOptString34 = jsonObjectOptJSONObject.optString("par");
                            jsonObjectOptJSONObject.remove("par");
                            String strOptString35 = jsonObjectOptJSONObject.optString("json_param");
                            jsonObjectOptJSONObject.remove("json_param");
                            String strOptString36 = jsonObjectOptJSONObject.optString("ma_subtyp");
                            jsonObjectOptJSONObject.remove("ma_subtyp");
                            sendH5CustomDataV1(JdSdk.getInstance().getApplicationContext(), strOptString36, strOptString30, strOptString31, strOptString32, strOptString33, strOptString34, strOptString35, getH5Map(jsonObjectOptJSONObject));
                        }
                    } else {
                        obj = "1";
                        performH5ReportException("h5_exception_type", "", "", "", "", "");
                    }
                } catch (Throwable unused) {
                    performH5ReportException("h5_exception_json", "", "", "", "", "");
                }
                obj2 = obj;
            } else {
                obj2 = "1";
            }
        } catch (Throwable unused2) {
            obj = "1";
        }
        iRouterParams.onCallBack(obj2);
    }

    private static void sendH5EpDataV1(Context context, String text2, String text22, String text3, String text4, String text5, String text6, HashMap<String, String> map) {
        if (map == null || context == null) {
            return;
        }
        sendExposureDataWithExt(context, text2, text22, text3, text4, text5, text6, map);
    }

    private static void sendH5OrderDataV1(Context context, String text2, String text22, String text3, String text4, HashMap<String, String> map, String text5) {
        if (map == null || context == null) {
            return;
        }
        sendOrderExtend(context, text2, text22, text3, text4, "", map, text5, null);
    }

    private static void sendH5PvDataV1(Context context, String text2, String text22, String text3, HashMap<String, String> map) {
        if (map == null || context == null) {
            return;
        }
        sendPagePv(context, text22, text3, text2, "", "", "", "", map);
    }

    private static void sendH5SysDataV1(Context context, String text2, String text22, String text3, String text4, String text5, String text6, HashMap<String, String> map) {
        if (map == null || context == null) {
            return;
        }
        sendSysData(context, text2, text22, text3, text4, text5, text6, "", "", "", map, null);
    }

    public static void sendHeatPoint(String text2, String text22, String text3, String text4, String text5, String text6, String text7) {
    }

    public static void sendJdvInfo(String text2) {
        JDMaInterface.setJdv(text2);
    }

    public static void sendOrderDatas(Context context, String text2, String text22, String text3, String text4, boolean flag, String text5) {
        sendOrderDatasWithExt(context, text2, text22, text3, text4, flag, text5, null, "");
    }

    public static void sendOrderDatasOnlyForPack(Context context, String text2, String text22, String text3, String text4, String text5, boolean flag, String text6) {
        sendOrderDatasWithExtOnlyForPack(context, text2, text22, text3, text4, text5, flag, text6, null);
    }

    public static void sendOrderDatasWithExt(Context context, String text2, String text22, String text3, String text4, boolean flag, String text5, HashMap<String, String> map, String text6) {
        if (isBlackId(OrderInterfaceBean.event_type, text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        OrderInterfaceParam orderInterfaceParam = new OrderInterfaceParam();
        String strFindSource = JDMtaCacheTable.findSource(text3);
        try {
            if (TextUtils.isEmpty(strFindSource)) {
                strFindSource = generateCurrentSourceObject().toString();
            }
            if (!TextUtils.isEmpty(strFindSource)) {
                JSONObject json2 = new JSONObject(strFindSource);
                String text7 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
                orderInterfaceParam.lat = getLatitude(text7);
                orderInterfaceParam.lon = getLongitude(text7);
                orderInterfaceParam.ma_full_cache = getAddressDetail(text7);
                orderInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
                orderInterfaceParam.ma_lat_cache = getAddressLat(text7);
                orderInterfaceParam.ma_lon_cache = getAddressLon(text7);
                orderInterfaceParam.pv_sid = "" + JDMaInterface.getOpen_count();
                orderInterfaceParam.pv_seq = "" + JDMaInterface.getSeq();
                orderInterfaceParam.sku_tag = json2.optString("sku_tag");
                orderInterfaceParam.cart_jdv = json2.optString("cart_jdv");
                orderInterfaceParam.cart_sid = json2.optString("cart_sid");
                orderInterfaceParam.cart_seq = json2.optString("cart_seq");
                orderInterfaceParam.cart_ts = json2.optString("cart_ts");
                orderInterfaceParam.lv1_page_name = json2.optString("lv1_page_name");
                orderInterfaceParam.lv1_page_param = json2.optString("lv1_page_param");
                orderInterfaceParam.lv1_event_id = json2.optString("lv1_event_id");
                orderInterfaceParam.lv1_event_param = json2.optString("lv1_event_param");
                orderInterfaceParam.lv2_page_name = json2.optString("lv2_page_name");
                orderInterfaceParam.lv2_page_param = json2.optString("lv2_page_param");
                orderInterfaceParam.lv2_event_id = json2.optString("lv2_event_id");
                orderInterfaceParam.lv2_event_param = json2.optString("lv2_event_param");
                orderInterfaceParam.lv3_page_name = json2.optString("lv3_page_name");
                orderInterfaceParam.lv3_page_param = json2.optString("lv3_page_param");
                orderInterfaceParam.lv3_event_id = json2.optString("lv3_event_id");
                orderInterfaceParam.lv3_event_param = json2.optString("lv3_event_param");
                orderInterfaceParam.lv4_page_name = json2.optString("lv4_page_name");
                orderInterfaceParam.lv4_page_param = json2.optString("lv4_page_param");
                orderInterfaceParam.lv4_event_id = json2.optString("lv4_event_id");
                orderInterfaceParam.lv4_event_param = json2.optString("lv4_event_param");
                orderInterfaceParam.lv5_page_name = json2.optString("lv5_page_name");
                orderInterfaceParam.lv5_page_param = json2.optString("lv5_page_param");
                orderInterfaceParam.lv5_event_id = json2.optString("lv5_event_id");
                orderInterfaceParam.lv5_event_param = json2.optString("lv5_event_param");
            }
        } catch (Throwable unused) {
        }
        orderInterfaceParam.order_total_fee = text22;
        orderInterfaceParam.order_ts = getCurrentMicrosecond();
        orderInterfaceParam.prod_id = text3;
        orderInterfaceParam.quantity = text4;
        orderInterfaceParam.sale_ord_id = text2;
        orderInterfaceParam.pin = getUserPin();
        orderInterfaceParam.ord_ext = text5;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            orderInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused2) {
        }
        orderInterfaceParam.ord_type = text6;
        JDMaInterface.sendOrderData(context, maInitCommonInfo, orderInterfaceParam);
        deliver(orderInterfaceParam);
    }

    public static void sendOrderDatasWithExtOnlyForPack(Context context, String text2, String text22, String text3, String text4, String text5, boolean flag, String text6, HashMap<String, String> map) {
        if (isBlackId(OrderInterfaceBean.event_type, text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        OrderInterfaceParam orderInterfaceParam = new OrderInterfaceParam();
        String strFindSource = JDMtaCacheTable.findSource(text3);
        try {
            if (TextUtils.isEmpty(strFindSource)) {
                strFindSource = generateCurrentSourceObject().toString();
            }
            if (!TextUtils.isEmpty(strFindSource)) {
                JSONObject json2 = new JSONObject(strFindSource);
                String text7 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
                orderInterfaceParam.lat = getLatitude(text7);
                orderInterfaceParam.lon = getLongitude(text7);
                orderInterfaceParam.ma_full_cache = getAddressDetail(text7);
                orderInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
                orderInterfaceParam.ma_lat_cache = getAddressLat(text7);
                orderInterfaceParam.ma_lon_cache = getAddressLon(text7);
                orderInterfaceParam.pv_sid = "" + JDMaInterface.getOpen_count();
                orderInterfaceParam.pv_seq = "" + JDMaInterface.getSeq();
                orderInterfaceParam.sku_tag = json2.optString("sku_tag");
                orderInterfaceParam.cart_jdv = json2.optString("cart_jdv");
                orderInterfaceParam.cart_sid = json2.optString("cart_sid");
                orderInterfaceParam.cart_seq = json2.optString("cart_seq");
                orderInterfaceParam.cart_ts = json2.optString("cart_ts");
                orderInterfaceParam.lv1_page_name = json2.optString("lv1_page_name");
                orderInterfaceParam.lv1_page_param = json2.optString("lv1_page_param");
                orderInterfaceParam.lv1_event_id = json2.optString("lv1_event_id");
                orderInterfaceParam.lv1_event_param = json2.optString("lv1_event_param");
                orderInterfaceParam.lv2_page_name = json2.optString("lv2_page_name");
                orderInterfaceParam.lv2_page_param = json2.optString("lv2_page_param");
                orderInterfaceParam.lv2_event_id = json2.optString("lv2_event_id");
                orderInterfaceParam.lv2_event_param = json2.optString("lv2_event_param");
                orderInterfaceParam.lv3_page_name = json2.optString("lv3_page_name");
                orderInterfaceParam.lv3_page_param = json2.optString("lv3_page_param");
                orderInterfaceParam.lv3_event_id = json2.optString("lv3_event_id");
                orderInterfaceParam.lv3_event_param = json2.optString("lv3_event_param");
                orderInterfaceParam.lv4_page_name = json2.optString("lv4_page_name");
                orderInterfaceParam.lv4_page_param = json2.optString("lv4_page_param");
                orderInterfaceParam.lv4_event_id = json2.optString("lv4_event_id");
                orderInterfaceParam.lv4_event_param = json2.optString("lv4_event_param");
                orderInterfaceParam.lv5_page_name = json2.optString("lv5_page_name");
                orderInterfaceParam.lv5_page_param = json2.optString("lv5_page_param");
                orderInterfaceParam.lv5_event_id = json2.optString("lv5_event_id");
                orderInterfaceParam.lv5_event_param = json2.optString("lv5_event_param");
            }
        } catch (Throwable unused) {
        }
        orderInterfaceParam.order_total_fee = text22;
        orderInterfaceParam.order_ts = getCurrentMicrosecond();
        orderInterfaceParam.prod_id = text4;
        orderInterfaceParam.quantity = text5;
        orderInterfaceParam.sale_ord_id = text2;
        orderInterfaceParam.pin = getUserPin();
        orderInterfaceParam.ord_ext = text6;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            orderInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused2) {
        }
        JDMaInterface.sendOrderData(context, maInitCommonInfo, orderInterfaceParam);
        deliver(orderInterfaceParam);
    }

    public static void sendOrderExtend(Context context, String text2, String text22, String text3, String text4, String text5, HashMap<String, String> map, String text6, HashMap<String, String> map2) {
        if (isBlackId(OrderInterfaceBean.event_type, text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        OrderInterfaceParam orderInterfaceParam = new OrderInterfaceParam();
        String strFindSource = JDMtaCacheTable.findSource(text3);
        try {
            if (TextUtils.isEmpty(strFindSource)) {
                strFindSource = generateCurrentSourceObject().toString();
            }
            if (!TextUtils.isEmpty(strFindSource)) {
                JSONObject json2 = new JSONObject(strFindSource);
                String text7 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
                orderInterfaceParam.lat = getLatitude(text7);
                orderInterfaceParam.lon = getLongitude(text7);
                orderInterfaceParam.ma_full_cache = getAddressDetail(text7);
                orderInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
                orderInterfaceParam.ma_lat_cache = getAddressLat(text7);
                orderInterfaceParam.ma_lon_cache = getAddressLon(text7);
                orderInterfaceParam.pv_sid = "" + JDMaInterface.getOpen_count();
                orderInterfaceParam.pv_seq = "" + JDMaInterface.getSeq();
                orderInterfaceParam.sku_tag = json2.optString("sku_tag");
                orderInterfaceParam.cart_jdv = json2.optString("cart_jdv");
                orderInterfaceParam.cart_sid = json2.optString("cart_sid");
                orderInterfaceParam.cart_seq = json2.optString("cart_seq");
                orderInterfaceParam.cart_ts = json2.optString("cart_ts");
                orderInterfaceParam.lv1_page_name = json2.optString("lv1_page_name");
                orderInterfaceParam.lv1_page_param = json2.optString("lv1_page_param");
                orderInterfaceParam.lv1_event_id = json2.optString("lv1_event_id");
                orderInterfaceParam.lv1_event_param = json2.optString("lv1_event_param");
                orderInterfaceParam.lv2_page_name = json2.optString("lv2_page_name");
                orderInterfaceParam.lv2_page_param = json2.optString("lv2_page_param");
                orderInterfaceParam.lv2_event_id = json2.optString("lv2_event_id");
                orderInterfaceParam.lv2_event_param = json2.optString("lv2_event_param");
                orderInterfaceParam.lv3_page_name = json2.optString("lv3_page_name");
                orderInterfaceParam.lv3_page_param = json2.optString("lv3_page_param");
                orderInterfaceParam.lv3_event_id = json2.optString("lv3_event_id");
                orderInterfaceParam.lv3_event_param = json2.optString("lv3_event_param");
                orderInterfaceParam.lv4_page_name = json2.optString("lv4_page_name");
                orderInterfaceParam.lv4_page_param = json2.optString("lv4_page_param");
                orderInterfaceParam.lv4_event_id = json2.optString("lv4_event_id");
                orderInterfaceParam.lv4_event_param = json2.optString("lv4_event_param");
                orderInterfaceParam.lv5_page_name = json2.optString("lv5_page_name");
                orderInterfaceParam.lv5_page_param = json2.optString("lv5_page_param");
                orderInterfaceParam.lv5_event_id = json2.optString("lv5_event_id");
                orderInterfaceParam.lv5_event_param = json2.optString("lv5_event_param");
            }
        } catch (Throwable unused) {
        }
        orderInterfaceParam.order_total_fee = text22;
        orderInterfaceParam.order_ts = getCurrentMicrosecond();
        orderInterfaceParam.prod_id = text3;
        orderInterfaceParam.quantity = text4;
        orderInterfaceParam.sale_ord_id = text2;
        orderInterfaceParam.pin = getUserPin();
        orderInterfaceParam.ord_ext = text5;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            orderInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused2) {
        }
        orderInterfaceParam.ord_type = text6;
        if (map2 != null) {
            if (map2.containsKey("scene")) {
                orderInterfaceParam.scene = map2.get("scene");
            }
            if (map2.containsKey("lat")) {
                orderInterfaceParam.lat = map2.get("lat");
            }
            if (map2.containsKey(LON)) {
                orderInterfaceParam.lon = map2.get(LON);
            }
        }
        JDMaInterface.sendOrderData(context, maInitCommonInfo, orderInterfaceParam);
        deliver(orderInterfaceParam);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x013a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0155  */
    /* JADX WARN: Code duplicated, block: B:65:0x015e A[Catch: all -> 0x0178, TryCatch #2 {all -> 0x0178, blocks: (B:63:0x0159, B:65:0x015e, B:67:0x017a), top: B:91:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x0205  */
    public static void sendPVExtend(Context context, Object obj, String text2, String text22, String text3, String text4, String text5, String text6, HashMap<String, String> map, HashMap<String, String> map2) {
        String string;
        String strValueOf;
        String text7 = "1";
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text22)) || isBlackId("pv", text22)) {
            return;
        }
        mCurrentPvTime = System.currentTimeMillis();
        getMaInitCommonInfo(context);
        if (context == null) {
            return;
        }
        if (obj != null) {
            string = obj instanceof String ? obj.toString() : obj.getClass().getName();
        } else {
            string = "";
        }
        PvInterfaceParam pvInterfaceParam = new PvInterfaceParam();
        String text8 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
        pvInterfaceParam.ma_full_cache = getAddressDetail(text8);
        pvInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        pvInterfaceParam.lat = getLatitude(text8);
        pvInterfaceParam.lon = getLongitude(text8);
        pvInterfaceParam.ma_lat_cache = getAddressLat(text8);
        pvInterfaceParam.ma_lon_cache = getAddressLon(text8);
        pvInterfaceParam.page_name = string;
        pvInterfaceParam.page_param = text2;
        pvInterfaceParam.pin = getUserPin();
        pvInterfaceParam.page_id = text22;
        pvInterfaceParam.sku = text4;
        pvInterfaceParam.sku_tag = text5;
        pvInterfaceParam.click_url = text6;
        pvInterfaceParam.lastPage_param = oldPageParam;
        pvInterfaceParam.loadTime = "0";
        pvInterfaceParam.shp = text3;
        pvInterfaceParam.ref_event_id = lastEvent_id;
        try {
            JSONObject json2 = new JSONObject();
            json2.put("event_param", lastEvent_param);
            json2.put("page_param", lastPage_Param);
            pvInterfaceParam.ref_event_param = json2.toString();
        } catch (Throwable unused) {
        }
        if (map == null) {
            map = new HashMap<>();
        }
        try {
            try {
                try {
                    if (!UnAndroidUtils.isFoldScreen()) {
                        text7 = "0";
                    }
                    map.put("isfold", text7);
                    if (context instanceof Activity) {
                        strValueOf = String.valueOf(UnAndroidUtils.getWindowLocSate((Activity) context));
                    } else {
                        if (!(obj instanceof Activity)) {
                            if ((obj instanceof Fragment) && ((Fragment) obj).getActivity() != null) {
                                strValueOf = String.valueOf(UnAndroidUtils.getWindowLocSate(((Fragment) obj).getActivity()));
                            }
                            map.put("extension_id", lastExtensionId);
                            if (isMaInit && mIJDMABridgeInit != null) {
                                map.put("unionwsws", mIJDMABridgeInit.getFingerPrint());
                            }
                            if (mIJDMABridgeInit != null) {
                                map.put(mIJDMABridgeInit.getActStackKey(), mIJDMABridgeInit.getActStackValue());
                            }
                            pvInterfaceParam.lastPage = oldClassName;
                            if (!string.endsWith("WebActivity")) {
                                oldClassName = text22;
                                oldPageParam = text2;
                            }
                            if (uid == -1) {
                                uid = context.getPackageManager().getApplicationInfo(JdSdk.getInstance().getApplication().getPackageName(), 1).uid;
                            }
                            long uidRxBytes = TrafficStats.getUidRxBytes(uid);
                            long uidTxBytes = TrafficStats.getUidTxBytes(uid);
                            map.put("c_r_byte", "" + uidRxBytes);
                            map.put("c_t_byte", "" + uidTxBytes);
                            if (mIJDMABridgeInit != null) {
                                map.put(mIJDMABridgeInit.getRollbackPVKey(), mIJDMABridgeInit.getRollbackPVTag(obj));
                            }
                            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
                            pvInterfaceParam.map = concurrentHashMap;
                            concurrentHashMap.putAll(getNoNullHashMap(map));
                            currentPageId.postValue(text22);
                            currentPageName = pvInterfaceParam.page_name;
                            if (map2 != null) {
                                if (map2.containsKey("scene")) {
                                    pvInterfaceParam.scene = map2.get("scene");
                                }
                                if (map2.containsKey("lat")) {
                                    pvInterfaceParam.lat = map2.get("lat");
                                }
                                if (map2.containsKey(LON)) {
                                    pvInterfaceParam.lon = map2.get(LON);
                                }
                            }
                            JDMaInterface.sendPvData(context, maInitCommonInfo, pvInterfaceParam);
                            deliver(pvInterfaceParam);
                            sendSectionPV(pvInterfaceParam);
                        }
                        strValueOf = String.valueOf(UnAndroidUtils.getWindowLocSate((Activity) obj));
                    }
                    map.put("pageposition", strValueOf);
                } catch (Throwable unused2) {
                }
                if (uid == -1) {
                    uid = context.getPackageManager().getApplicationInfo(JdSdk.getInstance().getApplication().getPackageName(), 1).uid;
                }
                long uidRxBytes2 = TrafficStats.getUidRxBytes(uid);
                long uidTxBytes2 = TrafficStats.getUidTxBytes(uid);
                map.put("c_r_byte", "" + uidRxBytes2);
                map.put("c_t_byte", "" + uidTxBytes2);
            } catch (Throwable unused3) {
            }
            ConcurrentHashMap<String, String> concurrentHashMap2 = new ConcurrentHashMap<>();
            pvInterfaceParam.map = concurrentHashMap2;
            concurrentHashMap2.putAll(getNoNullHashMap(map));
        } catch (Throwable unused4) {
        }
        map.put("extension_id", lastExtensionId);
        if (isMaInit) {
            map.put("unionwsws", mIJDMABridgeInit.getFingerPrint());
        }
        if (mIJDMABridgeInit != null) {
            map.put(mIJDMABridgeInit.getActStackKey(), mIJDMABridgeInit.getActStackValue());
        }
        pvInterfaceParam.lastPage = oldClassName;
        if (!string.endsWith("WebActivity")) {
            oldClassName = text22;
            oldPageParam = text2;
        }
        if (mIJDMABridgeInit != null) {
            map.put(mIJDMABridgeInit.getRollbackPVKey(), mIJDMABridgeInit.getRollbackPVTag(obj));
        }
        currentPageId.postValue(text22);
        currentPageName = pvInterfaceParam.page_name;
        if (map2 != null) {
            if (map2.containsKey("scene")) {
                pvInterfaceParam.scene = map2.get("scene");
            }
            if (map2.containsKey("lat")) {
                pvInterfaceParam.lat = map2.get("lat");
            }
            if (map2.containsKey(LON)) {
                pvInterfaceParam.lon = map2.get(LON);
            }
        }
        JDMaInterface.sendPvData(context, maInitCommonInfo, pvInterfaceParam);
        deliver(pvInterfaceParam);
        sendSectionPV(pvInterfaceParam);
    }

    public static void sendPagePv(Context context, Object obj, String text2, String text22, String text3) {
        sendPagePv(context, obj, text2, text22, text3, "", "");
    }

    @Deprecated
    public static void sendPagePv4Watch(Context context, String text2, String text22, String text3, long value) {
        String text4 = "1";
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text3)) || isBlackId("pv", text3)) {
            return;
        }
        mCurrentPvTime = System.currentTimeMillis();
        getMaInitCommonInfo(context);
        if (context == null) {
            return;
        }
        PvInterfaceParam pvInterfaceParam = new PvInterfaceParam();
        pvInterfaceParam.ma_full_cache = getAddressDetail("");
        pvInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        pvInterfaceParam.lat = getLatitude("");
        pvInterfaceParam.lon = getLongitude("");
        pvInterfaceParam.ma_lat_cache = getAddressLat("");
        pvInterfaceParam.ma_lon_cache = getAddressLon("");
        pvInterfaceParam.page_name = text2;
        pvInterfaceParam.page_param = text22;
        pvInterfaceParam.pin = getUserPin();
        pvInterfaceParam.page_id = text3;
        pvInterfaceParam.lastPage = "";
        pvInterfaceParam.lastPage_param = "";
        pvInterfaceParam.loadTime = "0";
        HashMap map = new HashMap();
        try {
            if (!UnAndroidUtils.isFoldScreen()) {
                text4 = "0";
            }
            map.put("isfold", text4);
            if (context instanceof Activity) {
                map.put("pageposition", String.valueOf(UnAndroidUtils.getWindowLocSate((Activity) context)));
            }
        } catch (Throwable unused) {
        }
        try {
            if (uid == -1) {
                uid = context.getPackageManager().getApplicationInfo(JdSdk.getInstance().getApplication().getPackageName(), 1).uid;
            }
            long uidRxBytes = TrafficStats.getUidRxBytes(uid);
            long uidTxBytes = TrafficStats.getUidTxBytes(uid);
            map.put("c_r_byte", "" + uidRxBytes);
            map.put("c_t_byte", "" + uidTxBytes);
            map.put("watch_sid", "" + value);
        } catch (Throwable unused2) {
        }
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            pvInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused3) {
        }
        currentPageId.postValue(text3);
        currentPageName = pvInterfaceParam.page_name;
        JDMaInterface.sendPvData(context, maInitCommonInfo, pvInterfaceParam);
        deliver(pvInterfaceParam);
        sendSectionPV(pvInterfaceParam);
    }

    @Deprecated
    public static void sendPropertyData(Context context, String text2, String text22, String text3, String text4) {
        getMaInitCommonInfo(context);
        if (context == null || text22 == null) {
            return;
        }
        PropertyInterfaceParam propertyInterfaceParam = new PropertyInterfaceParam();
        propertyInterfaceParam.pin = getUserPin();
        propertyInterfaceParam.page_ts = text2;
        propertyInterfaceParam.ma_full_cache = getAddressDetail("");
        propertyInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        propertyInterfaceParam.lon = getLongitude("");
        propertyInterfaceParam.lat = getLatitude("");
        propertyInterfaceParam.ma_lat_cache = getAddressLat("");
        propertyInterfaceParam.ma_lon_cache = getAddressLon("");
        propertyInterfaceParam.page_name = text22;
        propertyInterfaceParam.page_param = text3;
        propertyInterfaceParam.end_ts = text4;
        propertyInterfaceParam.ldns_ip = getIPAddressInternal();
        JDMaInterface.sendPropertyData(context, maInitCommonInfo, propertyInterfaceParam);
        deliver(propertyInterfaceParam);
    }

    @Deprecated
    public static void sendPropertyExtend(Context context, String text2, String text22, String text3, String text4, HashMap<String, String> map) {
        getMaInitCommonInfo(context);
        if (context == null || text22 == null) {
            return;
        }
        PropertyInterfaceParam propertyInterfaceParam = new PropertyInterfaceParam();
        propertyInterfaceParam.pin = getUserPin();
        propertyInterfaceParam.page_ts = text2;
        propertyInterfaceParam.ma_full_cache = getAddressDetail("");
        propertyInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        propertyInterfaceParam.lon = getLongitude("");
        propertyInterfaceParam.lat = getLatitude("");
        propertyInterfaceParam.ma_lat_cache = getAddressLat("");
        propertyInterfaceParam.ma_lon_cache = getAddressLon("");
        propertyInterfaceParam.page_name = text22;
        propertyInterfaceParam.page_param = text3;
        propertyInterfaceParam.end_ts = text4;
        propertyInterfaceParam.ldns_ip = getIPAddressInternal();
        if (map != null) {
            if (map.containsKey("scene")) {
                propertyInterfaceParam.scene = map.get("scene");
            }
            if (map.containsKey("lat")) {
                propertyInterfaceParam.lat = map.get("lat");
            }
            if (map.containsKey(LON)) {
                propertyInterfaceParam.lon = map.get(LON);
            }
        }
        JDMaInterface.sendPropertyData(context, maInitCommonInfo, propertyInterfaceParam);
        deliver(propertyInterfaceParam);
    }

    @Deprecated
    public static void sendPvData(MtaPvParam mtaPvParam) {
        mCurrentPvTime = System.currentTimeMillis();
        if (mtaPvParam == null) {
            return;
        }
        getMaInitCommonInfo(JdSdk.getInstance().getApplicationContext());
        completeCommonParams(mtaPvParam);
        currentPageId.postValue(mtaPvParam.pageId);
        JDMaInterface.sendData(JdSdk.getInstance().getApplicationContext(), maInitCommonInfo, mtaPvParam);
        deliver(mtaPvParam);
    }

    public static void sendSPMClickData(Context context, ClickInterfaceParam clickInterfaceParam, HashMap<String, String> map) {
        if (context == null || clickInterfaceParam == null) {
            return;
        }
        String text2 = "";
        if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "spmLeachNullEnable", "enable"))) {
            try {
                String text22 = clickInterfaceParam.spm;
                if (text22 == null || TNConstants.NULL_VALUE.equalsIgnoreCase(text22)) {
                    clickInterfaceParam.spm = "";
                }
            } catch (Throwable unused) {
            }
        }
        if (clickInterfaceParam.isIgnored) {
            return;
        }
        if (TextUtils.isEmpty(clickInterfaceParam.event_id)) {
            clickInterfaceParam.event_id = JDMaInterface.getSpmEventId(clickInterfaceParam.spm, clickInterfaceParam.biz_type, "cl");
        }
        if (TextUtils.isEmpty(clickInterfaceParam.page_id)) {
            clickInterfaceParam.page_id = JDMaInterface.getSpmPageId(clickInterfaceParam.spm);
        }
        if (isBlackId("cl", clickInterfaceParam.event_id)) {
            return;
        }
        currentClickSpm = clickInterfaceParam.event_id;
        getMaInitCommonInfo(context);
        if (map == null) {
            map = new HashMap<>();
        } else if (map.containsKey(BaseEvent.LBS_SCENE_ID)) {
            text2 = map.get(BaseEvent.LBS_SCENE_ID);
        }
        map.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        map.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        if (TextUtils.isEmpty(clickInterfaceParam.protocol_version)) {
            clickInterfaceParam.protocol_version = "1";
        }
        clickInterfaceParam.lat = getLatitude(text2);
        clickInterfaceParam.lon = getLongitude(text2);
        clickInterfaceParam.ma_lat_cache = getAddressLat(text2);
        clickInterfaceParam.ma_lon_cache = getAddressLon(text2);
        clickInterfaceParam.ma_full_cache = getAddressDetail(text2);
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        String text3 = clickInterfaceParam.next_page_name;
        if (text3 != null && text3.equals("ProductDetailNewActivity")) {
            clickInterfaceParam.next_page_name = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
        }
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            clickInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused2) {
        }
        updateLastExtensionID(clickInterfaceParam.map);
        updateLastClickParam(clickInterfaceParam.event_id, clickInterfaceParam.event_param, clickInterfaceParam.page_param);
        clickInterfaceParam.pin = getUserPin();
        lastEventId = clickInterfaceParam.event_id;
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        handlePage(context, clickInterfaceParam.event_id, clickInterfaceParam.event_param, clickInterfaceParam.event_func, clickInterfaceParam.page_name, clickInterfaceParam.page_param);
        if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "autoLogEnable", "enable"))) {
            SPMMtaEventListener.onSpmClick(clickInterfaceParam.spm, clickInterfaceParam.biz_type);
        }
    }

    public static void sendSPMClickDataAuto(Context context, ClickInterfaceParam clickInterfaceParam, HashMap<String, String> map) {
        if (clickInterfaceParam != null) {
            clickInterfaceParam.is_auto = "1";
        }
        if (clickInterfaceParam != null) {
            try {
                clickInterfaceParam.protocol_version = "3";
                SysInterfaceParam sysInterfaceParam = new SysInterfaceParam();
                sysInterfaceParam.eventId = "sys_auto_click";
                sysInterfaceParam.org_eid = clickInterfaceParam.event_id;
                String text2 = clickInterfaceParam.page_id;
                sysInterfaceParam.org_pageid = text2;
                sysInterfaceParam.spm = clickInterfaceParam.spm;
                sysInterfaceParam.biz_type = clickInterfaceParam.biz_type;
                sysInterfaceParam.page_param = clickInterfaceParam.page_param;
                sysInterfaceParam.page_id = text2;
                sysInterfaceParam.page_name = clickInterfaceParam.page_name;
                sysInterfaceParam.eventParam = clickInterfaceParam.event_param;
                sysInterfaceParam.jsonParam = clickInterfaceParam.jsonParam;
                sysInterfaceParam.protocol_version = clickInterfaceParam.protocol_version;
                sysInterfaceParam.shopId = clickInterfaceParam.shop;
                sysInterfaceParam.orderId = clickInterfaceParam.ord;
                sysInterfaceParam.sku = clickInterfaceParam.sku;
                sysInterfaceParam.next_page_name = clickInterfaceParam.next_page_name;
                sysInterfaceParam.event_func = clickInterfaceParam.event_func;
                sysInterfaceParam.sku_tag = clickInterfaceParam.sku_tag;
                sysInterfaceParam.is_auto = clickInterfaceParam.is_auto;
                sendSysDataSPM(context, sysInterfaceParam, map);
            } catch (Throwable unused) {
            }
        }
    }

    public static void sendSPMExposureData(Context context, ExposureInterfaceParam exposureInterfaceParam, HashMap<String, String> map, MtaViewParam mtaViewParam) {
        if (context == null || exposureInterfaceParam == null) {
            return;
        }
        try {
            if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "spmLeachNullEnable", "enable"))) {
                try {
                    String text2 = exposureInterfaceParam.spm;
                    if (text2 == null || TNConstants.NULL_VALUE.equalsIgnoreCase(text2)) {
                        exposureInterfaceParam.spm = "";
                    }
                } catch (Throwable unused) {
                }
            }
            if (TextUtils.isEmpty(exposureInterfaceParam.eventId)) {
                exposureInterfaceParam.eventId = JDMaInterface.getSpmEventId(exposureInterfaceParam.spm, exposureInterfaceParam.biz_type, ExposureInterfaceBean.event_type);
            }
            if (TextUtils.isEmpty(exposureInterfaceParam.page_id)) {
                exposureInterfaceParam.page_id = JDMaInterface.getSpmPageId(exposureInterfaceParam.spm);
            }
            if (isBlackId("ep", exposureInterfaceParam.eventId)) {
                return;
            }
            getMaInitCommonInfo(context);
            if (TextUtils.isEmpty(exposureInterfaceParam.protocol_version)) {
                exposureInterfaceParam.protocol_version = "1";
            }
            String text22 = exposureInterfaceParam.sceneId;
            exposureInterfaceParam.lat = getLatitude(text22);
            exposureInterfaceParam.lon = getLongitude(text22);
            exposureInterfaceParam.ma_full_cache = getAddressDetail(text22);
            exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
            exposureInterfaceParam.ma_lat_cache = getAddressLat(text22);
            exposureInterfaceParam.ma_lon_cache = getAddressLon(text22);
            exposureInterfaceParam.pin = getUserPin();
            if (map == null) {
                map = new HashMap<>();
            }
            map.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
            map.put("pv_seq", "" + JDMaInterface.getSeq());
            map.put("ma_trafficmap_fusion", "1");
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            exposureInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
            if (mtaViewParam != null) {
                exposureInterfaceParam.map.put(TRAFFIC_MAP_FLOOR_ID, "" + mtaViewParam.flowMapFloorId);
                exposureInterfaceParam.map.put(TRAFFIC_MAP_EXT_FLOOR_ID, "" + mtaViewParam.flowMapExtFloorId);
                exposureInterfaceParam.map.put(TRAFFIC_MAP_POSITION_ID, "" + mtaViewParam.flowMapPositionId);
                exposureInterfaceParam.map.put(TRAFFIC_MAP_MATERIAL_ID, "" + mtaViewParam.flowMapMaterialId);
                exposureInterfaceParam.map.put(TRAFFIC_MAP_MATERIAL_NAME, "" + mtaViewParam.flowMapMaterialName);
                exposureInterfaceParam.map.put(TRAFFIC_MAP_SEARCH_SOURCE, "" + mtaViewParam.flowMapSearchSource);
            }
            JDMaInterface.sendExposureData(context, exposureInterfaceParam, mtaViewParam);
            deliver(exposureInterfaceParam);
        } catch (Throwable unused2) {
        }
    }

    public static void sendSPMExposureDataList(Context context, ExposureInterfaceParam exposureInterfaceParam, HashMap<String, String> map, List<MtaViewParam> list) {
        if (context == null || exposureInterfaceParam == null) {
            return;
        }
        try {
            if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "spmLeachNullEnable", "enable"))) {
                try {
                    String text2 = exposureInterfaceParam.spm;
                    if (text2 == null || TNConstants.NULL_VALUE.equalsIgnoreCase(text2)) {
                        exposureInterfaceParam.spm = "";
                    }
                } catch (Throwable unused) {
                }
            }
            if (TextUtils.isEmpty(exposureInterfaceParam.eventId)) {
                exposureInterfaceParam.eventId = JDMaInterface.getSpmEventId(exposureInterfaceParam.spm, exposureInterfaceParam.biz_type, ExposureInterfaceBean.event_type);
            }
            if (TextUtils.isEmpty(exposureInterfaceParam.page_id)) {
                exposureInterfaceParam.page_id = JDMaInterface.getSpmPageId(exposureInterfaceParam.spm);
            }
            if (isBlackId("ep", exposureInterfaceParam.eventId)) {
                return;
            }
            getMaInitCommonInfo(context);
            if (TextUtils.isEmpty(exposureInterfaceParam.protocol_version)) {
                exposureInterfaceParam.protocol_version = "1";
            }
            String text22 = exposureInterfaceParam.sceneId;
            exposureInterfaceParam.lat = getLatitude(text22);
            exposureInterfaceParam.lon = getLongitude(text22);
            exposureInterfaceParam.ma_full_cache = getAddressDetail(text22);
            exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
            exposureInterfaceParam.ma_lat_cache = getAddressLat(text22);
            exposureInterfaceParam.ma_lon_cache = getAddressLon(text22);
            exposureInterfaceParam.pin = getUserPin();
            if (map == null) {
                map = new HashMap<>();
            }
            map.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
            map.put("pv_seq", "" + JDMaInterface.getSeq());
            map.put("ma_trafficmap_fusion", "1");
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            exposureInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
            if (list != null && list.size() != 0) {
                try {
                    String text3 = "";
                    String text4 = text3;
                    String text5 = text4;
                    String text6 = text5;
                    String text7 = text6;
                    String text8 = text7;
                    for (MtaViewParam mtaViewParam : list) {
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapFloorId)) {
                            text3 = TextUtils.isEmpty(text3) ? mtaViewParam.flowMapFloorId : text3 + "," + mtaViewParam.flowMapFloorId;
                        }
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapExtFloorId)) {
                            text4 = TextUtils.isEmpty(text4) ? mtaViewParam.flowMapExtFloorId : text4 + "," + mtaViewParam.flowMapExtFloorId;
                        }
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapPositionId)) {
                            text5 = TextUtils.isEmpty(text5) ? mtaViewParam.flowMapPositionId : text5 + "," + mtaViewParam.flowMapPositionId;
                        }
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapMaterialId)) {
                            text6 = TextUtils.isEmpty(text6) ? mtaViewParam.flowMapMaterialId : text6 + "," + mtaViewParam.flowMapMaterialId;
                        }
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapMaterialName)) {
                            text7 = TextUtils.isEmpty(text7) ? mtaViewParam.flowMapMaterialName : text7 + "," + mtaViewParam.flowMapMaterialName;
                        }
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapSearchSource)) {
                            text8 = TextUtils.isEmpty(text8) ? mtaViewParam.flowMapSearchSource : text8 + "," + mtaViewParam.flowMapSearchSource;
                        }
                    }
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_FLOOR_ID, "" + text3);
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_EXT_FLOOR_ID, "" + text4);
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_POSITION_ID, "" + text5);
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_MATERIAL_ID, "" + text6);
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_MATERIAL_NAME, "" + text7);
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_SEARCH_SOURCE, "" + text8);
                } catch (Throwable unused2) {
                }
            }
            JDMaInterface.sendExposureData(context, exposureInterfaceParam, list);
            deliver(exposureInterfaceParam);
        } catch (Throwable unused3) {
        }
    }

    public static void sendSPMPersonalizeData(Context context, PersonalizeInterfaceParam personalizeInterfaceParam, HashMap<String, String> map) {
        if (context == null || personalizeInterfaceParam == null || personalizeInterfaceParam.ma_subtype == null) {
            return;
        }
        if (TextUtils.isEmpty(personalizeInterfaceParam.eventId)) {
            personalizeInterfaceParam.eventId = JDMaInterface.getSpmEventId(personalizeInterfaceParam.spm, personalizeInterfaceParam.biz_type, "custom");
        }
        if (TextUtils.isEmpty(personalizeInterfaceParam.page_id)) {
            personalizeInterfaceParam.page_id = JDMaInterface.getSpmPageId(personalizeInterfaceParam.spm);
        }
        if (isBlackId("custom", personalizeInterfaceParam.eventId)) {
            return;
        }
        getMaInitCommonInfo(context);
        String text2 = personalizeInterfaceParam.sceneId;
        personalizeInterfaceParam.lat = getLatitude(text2);
        personalizeInterfaceParam.lon = getLongitude(text2);
        personalizeInterfaceParam.ma_full_cache = getAddressDetail(text2);
        personalizeInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        personalizeInterfaceParam.ma_lat_cache = getAddressLat(text2);
        personalizeInterfaceParam.ma_lon_cache = getAddressLon(text2);
        personalizeInterfaceParam.pin = getUserPin();
        if (map == null) {
            map = new HashMap<>();
        }
        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
        personalizeInterfaceParam.map = concurrentHashMap;
        concurrentHashMap.putAll(getNoNullHashMap(map));
        JDMaInterface.sendPersonalizeData(context, personalizeInterfaceParam);
        deliver(personalizeInterfaceParam);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0175  */
    /* JADX WARN: Code duplicated, block: B:74:0x0182 A[Catch: all -> 0x019c, TryCatch #2 {all -> 0x019c, blocks: (B:72:0x017d, B:74:0x0182, B:76:0x019e), top: B:88:0x017d }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d6  */
    public static void sendSPMPvData(Context context, Object obj, PvInterfaceParam pvInterfaceParam, HashMap<String, String> map) {
        String string;
        String strValueOf;
        if (context == null || pvInterfaceParam == null) {
            return;
        }
        String text2 = "1";
        if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "spmLeachNullEnable", "enable"))) {
            try {
                String text22 = pvInterfaceParam.spm;
                if (text22 == null || TNConstants.NULL_VALUE.equalsIgnoreCase(text22)) {
                    pvInterfaceParam.spm = "";
                }
            } catch (Throwable unused) {
            }
        }
        if (TextUtils.isEmpty(pvInterfaceParam.page_id)) {
            pvInterfaceParam.page_id = JDMaInterface.getSpmPageId(pvInterfaceParam.spm);
        }
        if (isBlackId("pv", pvInterfaceParam.page_id)) {
            return;
        }
        mCurrentPvTime = System.currentTimeMillis();
        getMaInitCommonInfo(context);
        currentPageSpm = pvInterfaceParam.spm;
        if (obj != null) {
            string = obj instanceof String ? obj.toString() : obj.getClass().getName();
        } else {
            string = "";
        }
        String text3 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
        if (TextUtils.isEmpty(pvInterfaceParam.protocol_version)) {
            pvInterfaceParam.protocol_version = "1";
        }
        pvInterfaceParam.ma_full_cache = getAddressDetail(text3);
        pvInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        pvInterfaceParam.lat = getLatitude(text3);
        pvInterfaceParam.lon = getLongitude(text3);
        pvInterfaceParam.ma_lat_cache = getAddressLat(text3);
        pvInterfaceParam.ma_lon_cache = getAddressLon(text3);
        pvInterfaceParam.page_name = string;
        pvInterfaceParam.pin = getUserPin();
        pvInterfaceParam.lastPage_param = oldPageParam;
        pvInterfaceParam.loadTime = "0";
        pvInterfaceParam.ref_event_id = lastEvent_id;
        currentPageName = pvInterfaceParam.page_name;
        try {
            JSONObject json2 = new JSONObject();
            json2.put("event_param", lastEvent_param);
            json2.put("page_param", lastPage_Param);
            pvInterfaceParam.ref_event_param = json2.toString();
        } catch (Throwable unused2) {
        }
        if (map == null) {
            map = new HashMap<>();
        }
        try {
            try {
                try {
                    if (!UnAndroidUtils.isFoldScreen()) {
                        text2 = "0";
                    }
                    map.put("isfold", text2);
                    if (context instanceof Activity) {
                        strValueOf = String.valueOf(UnAndroidUtils.getWindowLocSate((Activity) context));
                    } else {
                        if (!(obj instanceof Activity)) {
                            if ((obj instanceof Fragment) && ((Fragment) obj).getActivity() != null) {
                                strValueOf = String.valueOf(UnAndroidUtils.getWindowLocSate(((Fragment) obj).getActivity()));
                            }
                            map.put("extension_id", lastExtensionId);
                            if (isMaInit && mIJDMABridgeInit != null) {
                                map.put("unionwsws", mIJDMABridgeInit.getFingerPrint());
                            }
                            if (mIJDMABridgeInit != null) {
                                map.put(mIJDMABridgeInit.getActStackKey(), mIJDMABridgeInit.getActStackValue());
                            }
                            pvInterfaceParam.lastPage = oldClassName;
                            if (!string.endsWith("WebActivity")) {
                                oldClassName = pvInterfaceParam.page_id;
                                oldPageParam = pvInterfaceParam.page_param;
                            }
                            if (uid == -1) {
                                uid = context.getPackageManager().getApplicationInfo(JdSdk.getInstance().getApplication().getPackageName(), 1).uid;
                            }
                            long uidRxBytes = TrafficStats.getUidRxBytes(uid);
                            long uidTxBytes = TrafficStats.getUidTxBytes(uid);
                            map.put("c_r_byte", "" + uidRxBytes);
                            map.put("c_t_byte", "" + uidTxBytes);
                            if (mIJDMABridgeInit != null) {
                                map.put(mIJDMABridgeInit.getRollbackPVKey(), mIJDMABridgeInit.getRollbackPVTag(obj));
                            }
                            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
                            pvInterfaceParam.map = concurrentHashMap;
                            concurrentHashMap.putAll(getNoNullHashMap(map));
                            currentPageId.postValue(pvInterfaceParam.page_id);
                            currentPageName = pvInterfaceParam.page_name;
                            JDMaInterface.sendPvData(context, maInitCommonInfo, pvInterfaceParam);
                            deliver(pvInterfaceParam);
                            sendSectionPV(pvInterfaceParam);
                        }
                        strValueOf = String.valueOf(UnAndroidUtils.getWindowLocSate((Activity) obj));
                    }
                    map.put("pageposition", strValueOf);
                } catch (Throwable unused3) {
                }
                if (uid == -1) {
                    uid = context.getPackageManager().getApplicationInfo(JdSdk.getInstance().getApplication().getPackageName(), 1).uid;
                }
                long uidRxBytes2 = TrafficStats.getUidRxBytes(uid);
                long uidTxBytes2 = TrafficStats.getUidTxBytes(uid);
                map.put("c_r_byte", "" + uidRxBytes2);
                map.put("c_t_byte", "" + uidTxBytes2);
            } catch (Throwable unused4) {
            }
            ConcurrentHashMap<String, String> concurrentHashMap2 = new ConcurrentHashMap<>();
            pvInterfaceParam.map = concurrentHashMap2;
            concurrentHashMap2.putAll(getNoNullHashMap(map));
        } catch (Throwable unused5) {
        }
        map.put("extension_id", lastExtensionId);
        if (isMaInit) {
            map.put("unionwsws", mIJDMABridgeInit.getFingerPrint());
        }
        if (mIJDMABridgeInit != null) {
            map.put(mIJDMABridgeInit.getActStackKey(), mIJDMABridgeInit.getActStackValue());
        }
        pvInterfaceParam.lastPage = oldClassName;
        if (!string.endsWith("WebActivity")) {
            oldClassName = pvInterfaceParam.page_id;
            oldPageParam = pvInterfaceParam.page_param;
        }
        if (mIJDMABridgeInit != null) {
            map.put(mIJDMABridgeInit.getRollbackPVKey(), mIJDMABridgeInit.getRollbackPVTag(obj));
        }
        currentPageId.postValue(pvInterfaceParam.page_id);
        currentPageName = pvInterfaceParam.page_name;
        JDMaInterface.sendPvData(context, maInitCommonInfo, pvInterfaceParam);
        deliver(pvInterfaceParam);
        sendSectionPV(pvInterfaceParam);
    }

    public static void sendSPMPvDataAuto(Context context, Object obj, PvInterfaceParam pvInterfaceParam, HashMap<String, String> map, String text2) {
        if (pvInterfaceParam == null || TextUtils.isEmpty(text2) || !"placeholder".equals(pvInterfaceParam.track_type) || "0".equals(JDMobileConfig.getInstance().getConfig("jdma", "placeHolderPvEnable", "enable"))) {
            return;
        }
        try {
            PvInterfaceParam placeholderPvParam = JDMaInterface.getPlaceholderPvParam();
            if (placeholderPvParam != null) {
                SysInterfaceParam sysInterfaceParam = new SysInterfaceParam();
                sysInterfaceParam.eventId = "placeholder_page_event";
                sysInterfaceParam.is_auto = "1";
                sysInterfaceParam.spm = placeholderPvParam.spm;
                sysInterfaceParam.page_id = placeholderPvParam.page_id;
                sysInterfaceParam.url_full = placeholderPvParam.url_full;
                sysInterfaceParam.page_param = placeholderPvParam.page_param;
                sysInterfaceParam.protocol_version = "2";
                sysInterfaceParam.track_type = "placeholder";
                if (map == null) {
                    map = new HashMap<>();
                    map.put("ctm", String.valueOf(System.currentTimeMillis()));
                }
                sendSysDataSPM(JdSdk.getInstance().getApplicationContext(), sysInterfaceParam, map);
            }
            pvInterfaceParam.associate_id = text2;
            if (TextUtils.isEmpty(pvInterfaceParam.page_id)) {
                pvInterfaceParam.page_id = "placeholder_page";
            }
            if (map != null) {
                ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
                pvInterfaceParam.map = concurrentHashMap;
                concurrentHashMap.putAll(getNoNullHashMap(map));
            }
            JDMaInterface.setPlaceholderPvParam(pvInterfaceParam);
            JDMaInterface.setPlaceholderPvObject(obj);
        } catch (Throwable unused) {
        }
    }

    private static void sendSectionPV(PvInterfaceParam pvInterfaceParam) {
        try {
            if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "sendSectionPVEnable", "enable"))) {
                Bundle bundle = new Bundle();
                bundle.putString(JshopConst.KEY_PAGE_ID, pvInterfaceParam.page_id);
                bundle.putString("page_name", pvInterfaceParam.page_name);
                bundle.putString("page_param", pvInterfaceParam.page_param);
                bundle.putString("spm", pvInterfaceParam.spm);
                ResourceAllocationSDKHolder.startIntervention(bundle);
            }
        } catch (Throwable unused) {
        }
    }

    public static void sendSysData(Context context, SysInterfaceParam sysInterfaceParam, HashMap<String, String> map) {
        if (context == null || sysInterfaceParam == null || isBlackId("sys", sysInterfaceParam.eventId) || "0".equals(JDMobileConfig.getInstance().getConfig("jdma", "sysEnable", "sys"))) {
            return;
        }
        getMaInitCommonInfo(context);
        String text2 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
        sysInterfaceParam.ma_full_cache = getAddressDetail(text2);
        sysInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        sysInterfaceParam.lat = getLatitude(text2);
        sysInterfaceParam.lon = getLongitude(text2);
        sysInterfaceParam.ma_lat_cache = getAddressLat(text2);
        sysInterfaceParam.ma_lon_cache = getAddressLon(text2);
        sysInterfaceParam.pin = getUserPin();
        sysInterfaceParam.ep_flag = "1";
        if (map == null) {
            map = new HashMap<>();
        }
        try {
            map.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
            map.put("pv_seq", "" + JDMaInterface.getSeq());
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            sysInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused) {
        }
        JDMaInterface.sendSysData(context, sysInterfaceParam);
        deliver(sysInterfaceParam);
    }

    public static void sendSysDataSPM(Context context, SysInterfaceParam sysInterfaceParam, HashMap<String, String> map) {
        if (context == null || sysInterfaceParam == null || isBlackId("sys", sysInterfaceParam.eventId) || "0".equals(JDMobileConfig.getInstance().getConfig("jdma", "sysEnable", "sys"))) {
            return;
        }
        getMaInitCommonInfo(context);
        String text2 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
        if (TextUtils.isEmpty(sysInterfaceParam.protocol_version)) {
            sysInterfaceParam.protocol_version = "1";
        }
        sysInterfaceParam.ma_full_cache = getAddressDetail(text2);
        sysInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        sysInterfaceParam.lat = getLatitude(text2);
        sysInterfaceParam.lon = getLongitude(text2);
        sysInterfaceParam.ma_lat_cache = getAddressLat(text2);
        sysInterfaceParam.ma_lon_cache = getAddressLon(text2);
        sysInterfaceParam.pin = getUserPin();
        sysInterfaceParam.ep_flag = "1";
        if (map == null) {
            map = new HashMap<>();
        }
        try {
            map.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
            map.put("pv_seq", "" + JDMaInterface.getSeq());
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            sysInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused) {
        }
        JDMaInterface.sendSysData(context, sysInterfaceParam);
        deliver(sysInterfaceParam);
    }

    @Deprecated
    public static void sendUnplInfo(String text2) {
    }

    public static void sendWebViewTouchSwitch(boolean flag) {
        MtaInfoProvider cVar;
        String text2;
        if (!isPlaybackScreenshotModeEnable() && "1".equals(JDMobileConfig.getInstance().getConfig("jdma", "streamMapEnable", "enable")) && "1".equals(JDMobileConfig.getInstance().getConfig("jdma", "controlWebTouchEnable", "enable"))) {
            if (flag) {
                if (mIJDMABridgeInit == null) {
                    return;
                }
                mIJDMABridgeInit.BaseEventPost(JDMA_FLOW_WEBVIEW_TOUCH_ENABLE, "", "", "");
                cVar = mIJDMABridgeInit;
                text2 = JDReactEvent.JDMA_FLOW_RN_CLICK_ENABLE;
            } else {
                if (mIJDMABridgeInit == null) {
                    return;
                }
                mIJDMABridgeInit.BaseEventPost(JDMA_FLOW_WEBVIEW_TOUCH_DISABLE, "", "", "");
                cVar = mIJDMABridgeInit;
                text2 = "rn_click_disable";
            }
            cVar.BaseEventPost(text2, "", "", "");
        }
    }

    public static void sendWebviewLoadData(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7) {
        getMaInitCommonInfo(context);
        if (context == null || text2 == null) {
            return;
        }
        PropertyInterfaceParam propertyInterfaceParam = new PropertyInterfaceParam();
        propertyInterfaceParam.pin = getUserPin();
        propertyInterfaceParam.page_ts = getCurrentMicrosecond();
        propertyInterfaceParam.lon = getLongitude("");
        propertyInterfaceParam.lat = getLatitude("");
        propertyInterfaceParam.ma_full_cache = getAddressDetail("");
        propertyInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        propertyInterfaceParam.ma_lat_cache = getAddressLat("");
        propertyInterfaceParam.ma_lon_cache = getAddressLon("");
        propertyInterfaceParam.page_name = text2;
        propertyInterfaceParam.page_param = text22;
        propertyInterfaceParam.ldns_ip = getIPAddressInternal();
        HashMap map = new HashMap();
        map.put("mload_type", text3);
        map.put("mload_ts", text5);
        map.put("mload_url", text4);
        map.put("mload_endts", text6);
        map.put("mload_status", text7);
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            propertyInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused) {
        }
        JDMaInterface.sendPropertyData(context, maInitCommonInfo, propertyInterfaceParam);
        deliver(propertyInterfaceParam);
    }

    public static void set1Page(String text2, String text22, String text3, String text4) {
        set2Page(null, "", "", "");
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text3)) {
            String[] strArr = page1str;
            strArr[0] = "";
            strArr[1] = "";
            strArr[2] = "";
            strArr[3] = "";
            return;
        }
        if (TextUtils.isEmpty(text2)) {
            text2 = "";
        } else if (text2.endsWith("ProductDetailNewActivity")) {
            text2 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
        }
        String[] strArr2 = page1str;
        strArr2[0] = text2;
        strArr2[1] = text22;
        strArr2[2] = text3;
        strArr2[3] = text4;
    }

    public static void set2Page(String text2, String text22, String text3, String text4) {
        set3Page(null, "", "", "");
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text3)) {
            String[] strArr = page2str;
            strArr[0] = "";
            strArr[1] = "";
            strArr[2] = "";
            strArr[3] = "";
            return;
        }
        if (TextUtils.isEmpty(text2)) {
            text2 = "";
        } else if (text2.endsWith("ProductDetailNewActivity")) {
            text2 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
        }
        String[] strArr2 = page2str;
        strArr2[0] = text2;
        strArr2[1] = text22;
        strArr2[2] = text3;
        strArr2[3] = text4;
    }

    public static void set3Page(String text2, String text22, String text3, String text4) {
        set4Page(null, "", "", "");
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text3)) {
            String[] strArr = page3str;
            strArr[0] = "";
            strArr[1] = "";
            strArr[2] = "";
            strArr[3] = "";
            return;
        }
        if (TextUtils.isEmpty(text2)) {
            text2 = "";
        } else if (text2.endsWith("ProductDetailNewActivity")) {
            text2 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
        }
        String[] strArr2 = page3str;
        strArr2[0] = text2;
        strArr2[1] = text22;
        strArr2[2] = text3;
        strArr2[3] = text4;
    }

    public static void set4Page(String text2, String text22, String text3, String text4) {
        set5Page(null, "", "", "");
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text3)) {
            String[] strArr = page4str;
            strArr[0] = "";
            strArr[1] = "";
            strArr[2] = "";
            strArr[3] = "";
            return;
        }
        if (TextUtils.isEmpty(text2)) {
            text2 = "";
        } else if (text2.endsWith("ProductDetailNewActivity")) {
            text2 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
        }
        String[] strArr2 = page4str;
        strArr2[0] = text2;
        strArr2[1] = text22;
        strArr2[2] = text3;
        strArr2[3] = text4;
    }

    public static void set5Page(String text2, String text22, String text3, String text4) {
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text3)) {
            String[] strArr = page5str;
            strArr[0] = "";
            strArr[1] = "";
            strArr[2] = "";
            strArr[3] = "";
            return;
        }
        if (TextUtils.isEmpty(text2)) {
            text2 = "";
        } else if (text2.endsWith("ProductDetailNewActivity")) {
            text2 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
        }
        String[] strArr2 = page5str;
        strArr2[0] = text2;
        strArr2[1] = text22;
        strArr2[2] = text3;
        strArr2[3] = text4;
    }

    private static void setAoiPoi(String text2, String text22) {
        JDMaInterface.setAoiPoi(text2, text22);
    }

    public static void setAppMode(AppMode appMode) {
        JDMaInterface.setAppMode(appMode);
    }

    public static void setAreaCode(String text2) {
        JDMaInterface.setAreaCode(text2);
    }

    private static void setAssistive() {
        try {
            JDMaInterface.setAssistive(AccessibilityUtil.accessibilityEnable(JdSdk.getInstance().getApplicationContext()) ? "1" : "0");
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public static void setCaptureH5ViewList(final IRouterParams iRouterParams) {
        ThreadManager.light().post(new Runnable() { // from class: com.jingdong.jdsdk.mta.JDMtaUtils.10
            @Override // java.lang.Runnable
            public void run() {
                IRouterParams iRouterParams2 = iRouterParams;
                if (iRouterParams2 == null) {
                    return;
                }
                try {
                    JSONObject json2 = new JSONObject(iRouterParams2.getRouterParam());
                    JDMaInterface.setPlaybackH5ViewList(json2.optString(ConstKey.TRACE_ID), JDMtaUtils.parsePlaybackViewBeanList(json2));
                } catch (Throwable unused) {
                }
            }
        });
        iRouterParams.onCallBack(null);
    }

    public static void setCustomsInfo(String text2, String text22) {
        JDMaInterface.setCustomsInfo(text2, text22);
    }

    public static void setCustomsParam(String text2) {
        JDMaInterface.setCustomsParam(text2);
    }

    public static void setCyberTag(String text2) {
        JDMaInterface.setCyberTag(text2);
    }

    @JavascriptInterface
    public static void setFlowMapData(IRouterParams iRouterParams) {
        JSONObject json2;
        boolean flag;
        if (iRouterParams == null) {
            return;
        }
        try {
            json2 = new JSONObject(iRouterParams.getRouterParam());
            try {
                String strOptString = json2.optString("isSpmMode");
                if (!"0".equals(strOptString)) {
                    flag = "1".equals(strOptString);
                    iRouterParams.onCallBack(json2);
                }
                JDMaInterface.setSpmMode(flag);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            json2 = null;
        }
        iRouterParams.onCallBack(json2);
    }

    public static void setFlowMapLoginInfo(boolean flag, String text2, String text22) {
        if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "streamMapEnable", "enable"))) {
            isFlowMapEnable = flag;
            sFlowMapParam = text22;
            if (!flag) {
                Toast.makeText(JdSdk.getInstance().getApplicationContext(), text2, 1).show();
                return;
            }
            JDMaInterface.setFlowMapLoginInfo(flag, text2, text22, mIJDMABridgeInit != null ? mIJDMABridgeInit.getA2() : "");
            if (mIJDMABridgeInit != null) {
                mIJDMABridgeInit.BaseEventPost(JDMA_FLOW_MAP_ENABLE, "", "", "");
            }
        }
    }

    public static void setImeiTag() {
        JDMaInterface.setImeiTag("1");
    }

    private static void setInboundTrafficEvent() {
        try {
            JDMaInterface.setInboundTrafficEvent(u.b());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setInitInfoData() {
        try {
            setModeTag(getCurrentModeTag());
            if (mIJDMABridgeInit != null) {
                setAreaCode(mIJDMABridgeInit.getCurrentOverseasArea());
                if (TextUtils.isEmpty(channel)) {
                    channel = mIJDMABridgeInit.getChannel();
                    maInitCommonInfo.channel = channel;
                }
                if (TextUtils.isEmpty(maInitCommonInfo.guid)) {
                    maInitCommonInfo.guid = mIJDMABridgeInit.getUUID();
                }
                if (TextUtils.isEmpty(maInitCommonInfo.installationId)) {
                    maInitCommonInfo.installationId = mIJDMABridgeInit.getInstallationId();
                }
            } else {
                setAreaCode("0");
            }
            setNewAreaCode(MultiLanguageManager.getInstance().getCurrentSite());
            setMaIsSparse(String.valueOf(JDBModeUtils.getAdviseVersion()));
            setMaBGroup(String.valueOf(JDBModeUtils.getPopulationType()));
            setMaAbTest(JDBModeUtils.getBuriedExpLabel());
            setMaBInfo(JDBModeUtils.getShieldReason());
            setMaCurrency();
            setMaNewTag();
            setInboundTrafficEvent();
            setNetQuality();
            setAssistive();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setIsFold() {
        try {
            JDMaInterface.setIsFold(UnAndroidUtils.isFoldScreen() ? "1" : "0");
        } catch (Throwable unused) {
        }
    }

    public static void setMaAbTest(String text2) {
        JDMaInterface.setMaAbTest(text2);
    }

    public static void setMaBGroup(String text2) {
        JDMaInterface.setMaBGroup(text2);
    }

    public static void setMaBInfo(String text2) {
        JDMaInterface.setMaBInfo(text2);
    }

    private static void setMaCurrency() {
        try {
            JDMaInterface.setMaCurrency(MultiLanguageManager.getInstance().getCurrentCurrency());
        } catch (Throwable unused) {
        }
    }

    public static void setMaIsSparse(String text2) {
        JDMaInterface.setMaIsSparse(text2);
    }

    private static void setMaNewTag() {
        try {
            JDMaInterface.setMaNewTag(HomeTagUtil.getTags());
        } catch (Throwable unused) {
        }
    }

    public static void setModeTag(String text2) {
        JDMaInterface.setModeTag(text2);
    }

    public static void setMtaContent(Context context, String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject(text2);
            if (json2.has("jdv")) {
                json2.remove("jdv");
            }
            JDMaInterface.setMtaContent4Inside(json2.toString());
            if (json2.has("event_series")) {
                JSONObject jsonObjectOptJSONObject = json2.optJSONObject("event_series");
                String strOptString = jsonObjectOptJSONObject.optString("event_level");
                String strOptString2 = jsonObjectOptJSONObject.optString("event_id");
                String strOptString3 = jsonObjectOptJSONObject.optString("event_param");
                String strOptString4 = jsonObjectOptJSONObject.optString("page_name");
                String strOptString5 = jsonObjectOptJSONObject.optString("page_param");
                if ("1".equals(strOptString)) {
                    set1Page(strOptString4, strOptString5, strOptString2, strOptString3);
                } else if ("2".equals(strOptString)) {
                    set2Page(strOptString4, strOptString5, strOptString2, strOptString3);
                } else if ("3".equals(strOptString)) {
                    set3Page(strOptString4, strOptString5, strOptString2, strOptString3);
                } else if ("4".equals(strOptString)) {
                    set4Page(strOptString4, strOptString5, strOptString2, strOptString3);
                } else if ("5".equals(strOptString)) {
                    set5Page(strOptString4, strOptString5, strOptString2, strOptString3);
                }
            }
            setSessionInfo(context, text2);
        } catch (JSONException unused) {
        }
    }

    public static void setMtaContent4OpenApp(Context context, String text2, boolean flag) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject(text2);
            if (flag && json2.has("jdv") && (!json2.has("overwrite_jdv") || !json2.getBoolean("overwrite_jdv"))) {
                json2.remove("jdv");
            }
            JDMaInterface.setMtaContent4OpenApp(context, json2.toString());
            if (json2.has("event_series")) {
                JSONObject jsonObjectOptJSONObject = json2.optJSONObject("event_series");
                String strOptString = jsonObjectOptJSONObject.optString("event_level");
                String strOptString2 = jsonObjectOptJSONObject.optString("event_id");
                String strOptString3 = jsonObjectOptJSONObject.optString("event_param");
                String strOptString4 = jsonObjectOptJSONObject.optString("page_name");
                String strOptString5 = jsonObjectOptJSONObject.optString("page_param");
                if ("1".equals(strOptString)) {
                    set1Page(strOptString4, strOptString5, strOptString2, strOptString3);
                    return;
                }
                if ("2".equals(strOptString)) {
                    set2Page(strOptString4, strOptString5, strOptString2, strOptString3);
                    return;
                }
                if ("3".equals(strOptString)) {
                    set3Page(strOptString4, strOptString5, strOptString2, strOptString3);
                } else if ("4".equals(strOptString)) {
                    set4Page(strOptString4, strOptString5, strOptString2, strOptString3);
                } else if ("5".equals(strOptString)) {
                    set5Page(strOptString4, strOptString5, strOptString2, strOptString3);
                }
            }
        } catch (JSONException unused) {
        }
    }

    public static void setMtaContentUnion(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject(text2);
            if (json2.has("jdv")) {
                json2.remove("jdv");
            }
            JDMaInterface.setMtaContent4Inside(json2.toString());
        } catch (Throwable unused) {
        }
    }

    public static void setMtaContentUnion4OpenApp(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        JDMaInterface.setMtaContent4OpenApp(JdSdk.getInstance().getApplicationContext(), text2);
    }

    public static void setMtaWebViewParam(Object obj, Object obj2) {
        IXWinView xWinView;
        if (obj == null || obj2 == null || "1".equals(JDMobileConfig.getInstance().getConfig("jdma", "setMtaWebReduceEnable", "enable"))) {
            return;
        }
        try {
            String strValueOf = String.valueOf(System.identityHashCode(obj));
            if (obj2 instanceof IGetXWinPage) {
                xWinView = ((IGetXWinPage) obj2).getIXWinPage();
            } else if (!(obj2 instanceof JDWebView) || !(((JDWebView) obj2).getBridgeWebView() instanceof IGetXWinPage)) {
                return;
            } else {
                xWinView = ((JDWebView) obj2).getXWinView();
            }
            xWinView.getXWinBundle().putString("associate_id", strValueOf);
        } catch (Throwable unused) {
        }
    }

    private static void setNetQuality() {
        try {
            JDMaInterface.setNetQuality(String.valueOf(NetworkQualityHelper.getNetworkQualityValue()));
        } catch (Throwable unused) {
        }
    }

    public static void setNewAreaCode(String text2) {
        JDMaInterface.setNewAreaCode(text2);
    }

    public static void setOAID() {
        JDMaInterface.setOAID(BaseInfo.getOAID());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setPackageType() {
        try {
            JDMaInterface.setPackageType(String.valueOf(JdSdk.getInstance().getPkgType()));
        } catch (Throwable unused) {
        }
    }

    public static void setRollBackFlag(boolean flag) {
        JDMaInterface.setRollBackFlag(flag);
    }

    @JavascriptInterface
    public static void setSessionFromH5(IRouterParams iRouterParams) {
        if (iRouterParams == null || TextUtils.isEmpty(iRouterParams.getRouterParam())) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject(iRouterParams.getRouterParam());
            if (json2.has(TNReplayTrackProcessor.FIELD_PV_SID) && json2.has("pv_seq")) {
                JDMaInterface.setSessionInfo(JdSdk.getInstance().getApplicationContext(), iRouterParams.getRouterParam());
            }
            if (json2.has("jdv")) {
                JDMaInterface.setJdv(json2.optString("jdv"));
            }
            if (json2.has(TNReplayTrackProcessor.FIELD_REF)) {
                JDMaInterface.setRef(json2.optString(TNReplayTrackProcessor.FIELD_REF));
            }
            if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "maReferEnable", UnionConstants.BUNDLE_REFER))) {
                if (json2.has("ma_pg_refer")) {
                    JDMaInterface.setMaRefPage(json2.optString("ma_pg_refer"));
                }
                if (json2.has("ma_et_refer")) {
                    JDMaInterface.setMaRefEvent(json2.optString("ma_et_refer"));
                }
            }
            if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "tagEnable", "tag")) && json2.has("tag") && json2.has(JshopConst.KEY_PAGE_ID) && json2.optJSONObject("tag") != null && !TextUtils.isEmpty(json2.optString(JshopConst.KEY_PAGE_ID))) {
                JDMaInterface.addH5Tag(json2.optString(JshopConst.KEY_PAGE_ID), json2.optJSONObject("tag"));
            }
            if (json2.has("extension_id")) {
                String strOptString = json2.optString("extension_id");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                lastExtensionId = strOptString;
            }
        } catch (Throwable unused) {
        }
    }

    public static void setSessionInfo(Context context, String text2) {
        JDMaInterface.setSessionInfo(context, text2);
    }

    public static void setSourceData(String text2, String text22) {
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            return;
        }
        JDMaInterface.setSourceData(text2, text22, JdSdk.getInstance().getApplicationContext());
    }

    public static void setUserProperty(String text2, String text22) {
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            return;
        }
        JDMaInterface.setUserProperty(text2, text22);
    }

    @JavascriptInterface
    public static void showFlowMapSetting(IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        JdSdk.getInstance().getApplicationContext().sendBroadcast(new Intent(MtaPopUtil.JDMA_ACTION_FLOW_SETTING_SHOW));
        iRouterParams.onCallBack("1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void startFloatService(Context context, String text2) {
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "autoTestToolEnable", "enable"))) {
            return;
        }
        if (JDMATowerUtils.isFastDoubleInit()) {
            return;
        }
        if (ProcessUtil.isMainProcess()) {
            if (context == null) {
                return;
            }
            try {
                Intent intent = new Intent();
                intent.setAction("com.jdmt.ACTION_START_FLOAT_SERVICE");
                intent.putExtra("jdmt_service_msg", text2);
                int index = Build.VERSION.SDK_INT;
                intent.setPackage(context.getPackageName());
                if (index >= 26) {
                    context.startForegroundService(intent);
                } else {
                    context.startService(intent);
                }
                isTestFloatInit = true;
            } catch (Throwable unused) {
            }
        }
    }

    private static String substringAfter(String text2, String text22) {
        try {
            int iIndexOf = text2.indexOf(text22);
            return iIndexOf == -1 ? text2 : text2.substring(iIndexOf + 1);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String substringBefore(String text2, String text22) {
        try {
            int iIndexOf = text2.indexOf(text22);
            return iIndexOf == -1 ? "" : text2.substring(0, iIndexOf);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void updateJdv(Context context, String text2) {
        try {
            if (TextUtils.isEmpty(text2)) {
                return;
            }
            JSONObject json2 = new JSONObject();
            json2.put("jdv", text2);
            setMtaContent4OpenApp(context, json2.toString(), false);
        } catch (Throwable unused) {
        }
    }

    private static void updateLastClickParam(String text2, String text22, String text3) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        lastEvent_id = text2;
        lastEvent_param = text22;
        lastPage_Param = text3;
    }

    private static void updateLastExtensionID(ConcurrentHashMap<String, String> concurrentHashMap) {
        if (concurrentHashMap != null) {
            try {
                if (concurrentHashMap.containsKey("extension_id")) {
                    String text2 = concurrentHashMap.get("extension_id");
                    if (TextUtils.isEmpty(text2)) {
                        return;
                    }
                    lastExtensionId = text2;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void updatePvData(PvUpdateBean pvUpdateBean) {
        JDMaInterface.updatePvData(pvUpdateBean);
    }

    public static void updateSPMClickData(Context context, ClickInterfaceParam clickInterfaceParam, HashMap<String, String> map) {
        sendSPMClickData(context, clickInterfaceParam, map);
    }

    @JavascriptInterface
    public static void updateSPMPvData(IRouterParams iRouterParams) {
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "spmStandardEnable", "enable")) || iRouterParams == null || TextUtils.isEmpty(iRouterParams.getRouterParam())) {
            return;
        }
        try {
            JSONObject jsonObjectOptJSONObject = new JSONObject(iRouterParams.getRouterParam()).optJSONObject("data");
            if (jsonObjectOptJSONObject != null && jsonObjectOptJSONObject.has("spm") && jsonObjectOptJSONObject.has("page_param")) {
                PvUpdateBean pvUpdateBean = new PvUpdateBean();
                pvUpdateBean.spm = jsonObjectOptJSONObject.optString("spm");
                pvUpdateBean.page_param = jsonObjectOptJSONObject.optString("page_param");
                updatePvData(pvUpdateBean);
            }
        } catch (Throwable unused) {
        }
        iRouterParams.onCallBack("1");
    }

    public static void updateUnpl(String text2, String text22, String text3) {
        JDMaInterface.updateUnpl(text2, text22, text3);
    }

    @JavascriptInterface
    public static void getLatestJDTagString(IRouterParams iRouterParams) {
        JSONObject json2;
        if (iRouterParams == null) {
            return;
        }
        try {
            json2 = new JSONObject();
            try {
                json2.put(CartConstant.JD_TAG_KEY, JDMaInterface.getLatestJDTagString());
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            json2 = null;
        }
        iRouterParams.onCallBack(json2);
    }

    @JavascriptInterface
    public static void getMaReferString(IRouterParams iRouterParams) {
        JSONObject json2;
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "maReferInterfaceEnable", "enable")) || iRouterParams == null) {
            return;
        }
        try {
            json2 = new JSONObject();
            try {
                json2.put("ma_pg_refer", JDMaInterface.getMaRefPage());
                json2.put("ma_pg_spm", JDMaInterface.getMaPgSpm());
                json2.put("ma_et_spm", JDMaInterface.getMaEtSpm());
                json2.put("ma_et_refer", JDMaInterface.getMaRefEvent());
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            json2 = null;
        }
        iRouterParams.onCallBack(json2);
    }

    public static void init(Context context, MtaInfoProvider cVar) {
        if (context == null) {
            return;
        }
        if (cVar != null) {
            mIJDMABridgeInit = cVar;
        }
        isMaInit = true;
        JDMaInterface.setShowLog(false);
        getMaInitCommonInfo(context);
        setAppMode((mIJDMABridgeInit == null || !mIJDMABridgeInit.isAcceptPrivacy()) ? AppMode.SIMPLE : AppMode.NORMAL);
        JDMaInterface.init(context, maInitCommonInfo);
    }

    public static void onClick(Context context, String text2, String text22, String text3) {
        try {
            sendCommonData(context, text2, text3, "onClick", text22, "", "", "");
        } catch (Throwable unused) {
        }
    }

    public static void onClickWithPageId(Context context, String text2, String text22, String text3, String text4) {
        try {
            sendCommonData(context, text2, text3, "onClick", text22, "", "", "", text4, "");
        } catch (Throwable unused) {
        }
    }

    public static void removeUserProperty(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        JDMaInterface.removeUserProperty(strArr);
    }

    public static void sendClickDataWithExt(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, String text10, String text11, String text12, HashMap<String, String> map, HashMap<String, String> map2) {
        String text13 = text7;
        HashMap<String, String> map3 = map;
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("cl", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        String text14 = "";
        if (map3 == null) {
            map3 = new HashMap<>();
        } else if (map3.containsKey(BaseEvent.LBS_SCENE_ID)) {
            text14 = map3.get(BaseEvent.LBS_SCENE_ID);
        }
        map3.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        map3.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        clickInterfaceParam.ma_full_cache = getAddressDetail(text14);
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        clickInterfaceParam.lat = getLatitude(text14);
        clickInterfaceParam.lon = getLongitude(text14);
        clickInterfaceParam.ma_lat_cache = getAddressLat(text14);
        clickInterfaceParam.ma_lon_cache = getAddressLon(text14);
        clickInterfaceParam.event_id = text2;
        clickInterfaceParam.event_param = text22;
        clickInterfaceParam.event_func = text3;
        clickInterfaceParam.page_id = text4;
        clickInterfaceParam.page_name = text5;
        clickInterfaceParam.page_param = text6;
        if (text13 != null) {
            if (text13.equals("ProductDetailNewActivity")) {
                text13 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
            }
            clickInterfaceParam.next_page_name = text13;
        }
        clickInterfaceParam.jsonParam = text8;
        clickInterfaceParam.shop = text9;
        clickInterfaceParam.ord = text10;
        clickInterfaceParam.sku = text11;
        clickInterfaceParam.sku_tag = text12;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            clickInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map3));
        } catch (Throwable unused) {
        }
        updateLastExtensionID(clickInterfaceParam.map);
        updateLastClickParam(text2, text22, text6);
        clickInterfaceParam.pin = getUserPin();
        lastEventId = text2;
        if (map2 != null) {
            if (map2.containsKey("scene")) {
                clickInterfaceParam.scene = map2.get("scene");
            }
            if (map2.containsKey("lat")) {
                clickInterfaceParam.lat = map2.get("lat");
            }
            if (map2.containsKey(LON)) {
                clickInterfaceParam.lon = map2.get(LON);
            }
        }
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        handlePage(context, text2, text22, text3, text5, text6);
    }

    public static void sendCommonData(Context context, String text2, String text22, String text3, Object obj, String text4, Class cls, String text5, String text6) {
        sendCommonDataWithExt(context, text2, text22, text3, obj, text4, cls, text5, text6, (HashMap<String, String>) null);
    }

    public static void sendCommonData4ProductDetail(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, String text10, HashMap<String, String> map, HashMap<String, String> map2) {
        HashMap<String, String> map3 = map;
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("cl", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        String text11 = "";
        if (map3 == null) {
            map3 = new HashMap<>();
        } else if (map3.containsKey(BaseEvent.LBS_SCENE_ID)) {
            text11 = map3.get(BaseEvent.LBS_SCENE_ID);
        }
        map3.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        map3.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        clickInterfaceParam.ma_full_cache = getAddressDetail(text11);
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        clickInterfaceParam.lat = getLatitude(text11);
        clickInterfaceParam.lon = getLongitude(text11);
        clickInterfaceParam.ma_lat_cache = getAddressLat(text11);
        clickInterfaceParam.ma_lon_cache = getAddressLon(text11);
        clickInterfaceParam.event_id = text2;
        clickInterfaceParam.event_param = text22;
        clickInterfaceParam.next_page_name = text9;
        clickInterfaceParam.page_name = text5;
        clickInterfaceParam.page_param = text6;
        clickInterfaceParam.pin = getUserPin();
        clickInterfaceParam.page_id = text4;
        clickInterfaceParam.shop = text8;
        clickInterfaceParam.sku_tag = text7;
        lastEventId = text2;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            clickInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map3));
        } catch (Throwable unused) {
        }
        updateLastExtensionID(clickInterfaceParam.map);
        updateLastClickParam(text2, text22, text6);
        if (map2 != null) {
            if (map2.containsKey("scene")) {
                clickInterfaceParam.scene = map2.get("scene");
            }
            if (map2.containsKey("lat")) {
                clickInterfaceParam.lat = map2.get("lat");
            }
            if (map2.containsKey(LON)) {
                clickInterfaceParam.lon = map2.get(LON);
            }
        }
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        handlePage(context, text2, text22, text3, text5, text6);
    }

    public static void sendCommonDataForPromotionListPage(Context context, String text2, String text22, String text3, Object obj, String text4, String text5, String text6, String text7) {
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("cl", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        String string = obj != null ? obj.toString() : "";
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        clickInterfaceParam.ma_full_cache = getAddressDetail("");
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        clickInterfaceParam.lat = getLatitude("");
        clickInterfaceParam.lon = getLongitude("");
        clickInterfaceParam.ma_lat_cache = getAddressLat("");
        clickInterfaceParam.ma_lon_cache = getAddressLon("");
        clickInterfaceParam.event_id = text2;
        clickInterfaceParam.event_param = text22;
        if (!TextUtils.isEmpty(text5)) {
            clickInterfaceParam.next_page_name = text5;
        }
        clickInterfaceParam.page_name = string;
        clickInterfaceParam.page_param = text4;
        clickInterfaceParam.page_id = text7;
        clickInterfaceParam.event_func = text3;
        clickInterfaceParam.pin = getUserPin();
        HashMap map = new HashMap();
        map.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        map.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            clickInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused) {
        }
        lastEventId = text2;
        updateLastClickParam(text2, text22, text4);
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        handlePage(context, text2, text22, text3, string, text4);
    }

    public static void sendCommonDataWithExt(Context context, String text2, String text22, String text3, Object obj, String text4, String text5, String text6, String text7, String text8, HashMap<String, String> map) {
        String name;
        String text9 = text5;
        HashMap<String, String> map2 = map;
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("cl", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        String text10 = "";
        if (obj != null) {
            name = obj instanceof String ? (String) obj : obj.getClass().getName();
        } else {
            name = "";
        }
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        if (map2 == null) {
            map2 = new HashMap<>();
        } else if (map2.containsKey(BaseEvent.LBS_SCENE_ID)) {
            text10 = map2.get(BaseEvent.LBS_SCENE_ID);
        }
        map2.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        map2.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        clickInterfaceParam.ma_full_cache = getAddressDetail(text10);
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        clickInterfaceParam.lat = getLatitude(text10);
        clickInterfaceParam.lon = getLongitude(text10);
        clickInterfaceParam.ma_lat_cache = getAddressLat(text10);
        clickInterfaceParam.ma_lon_cache = getAddressLon(text10);
        clickInterfaceParam.event_id = text2;
        clickInterfaceParam.event_param = text22;
        if (text9 != null) {
            if (text9.endsWith("ProductDetailNewActivity")) {
                text9 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
            }
            clickInterfaceParam.next_page_name = text9;
        }
        clickInterfaceParam.page_name = name;
        clickInterfaceParam.page_param = text4;
        clickInterfaceParam.pin = getUserPin();
        clickInterfaceParam.page_id = text7;
        clickInterfaceParam.event_func = text3;
        clickInterfaceParam.shop = text8;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            clickInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map2));
        } catch (Throwable unused) {
        }
        updateLastExtensionID(clickInterfaceParam.map);
        updateLastClickParam(text2, text22, text4);
        lastEventId = text2;
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        handlePage(context, text2, text22, text3, name, text4);
    }

    @Deprecated
    public static void sendEpData(Context context, Object obj, String text2, String text22, String text3, String text4, String text5, String text6, String text7, HashMap<String, String> map) {
        String string;
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text3)) || isBlackId("ep", text3)) {
            return;
        }
        getMaInitCommonInfo(context);
        if (context == null) {
            return;
        }
        if (obj != null) {
            string = obj instanceof String ? obj.toString() : obj.getClass().getName();
        } else {
            string = "";
        }
        ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
        exposureInterfaceParam.lat = getLatitude("");
        exposureInterfaceParam.lon = getLongitude("");
        exposureInterfaceParam.ma_full_cache = getAddressDetail("");
        exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        exposureInterfaceParam.ma_lat_cache = getAddressLat("");
        exposureInterfaceParam.ma_lon_cache = getAddressLon("");
        exposureInterfaceParam.page_name = string;
        exposureInterfaceParam.page_id = text2;
        exposureInterfaceParam.page_param = text22;
        exposureInterfaceParam.pin = getUserPin();
        exposureInterfaceParam.orderId = text6;
        exposureInterfaceParam.shopId = text5;
        exposureInterfaceParam.eventId = text3;
        exposureInterfaceParam.eventParam = text4;
        exposureInterfaceParam.ep_flag = "1";
        HashMap map2 = new HashMap();
        map2.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
        map2.put("pv_seq", "" + JDMaInterface.getSeq());
        if (!TextUtils.isEmpty(text7)) {
            map2.put("sku_tag", "" + text7);
        }
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            exposureInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map2));
        } catch (Throwable unused) {
        }
        if (map != null) {
            if (map.containsKey("scene")) {
                exposureInterfaceParam.scene = map.get("scene");
            }
            if (map.containsKey("lat")) {
                exposureInterfaceParam.lat = map.get("lat");
            }
            if (map.containsKey(LON)) {
                exposureInterfaceParam.lon = map.get(LON);
            }
        }
        JDMaInterface.sendExposureData(context, maInitCommonInfo, exposureInterfaceParam);
        deliver(exposureInterfaceParam);
    }

    public static void sendExposureData(Context context, ExposureInterfaceParam exposureInterfaceParam, List<MtaViewParam> list) {
        if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "streamMapMixEnable", "enable")) && context != null) {
            if (exposureInterfaceParam == null) {
                exposureInterfaceParam = new ExposureInterfaceParam();
            }
            if (isBlackId("ep", exposureInterfaceParam.eventId)) {
                return;
            }
            getMaInitCommonInfo(context);
            String text2 = exposureInterfaceParam.sceneId;
            exposureInterfaceParam.lat = getLatitude(text2);
            exposureInterfaceParam.lon = getLongitude(text2);
            exposureInterfaceParam.ma_full_cache = getAddressDetail(text2);
            exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
            exposureInterfaceParam.ma_lat_cache = getAddressLat(text2);
            exposureInterfaceParam.ma_lon_cache = getAddressLon(text2);
            exposureInterfaceParam.pin = getUserPin();
            if (exposureInterfaceParam.map == null) {
                exposureInterfaceParam.map = new ConcurrentHashMap<>();
            }
            exposureInterfaceParam.map.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
            exposureInterfaceParam.map.put("pv_seq", "" + JDMaInterface.getSeq());
            exposureInterfaceParam.map.put("ma_trafficmap_fusion", "1");
            if (list != null && list.size() != 0) {
                try {
                    String text22 = "";
                    String text3 = text22;
                    String text4 = text3;
                    String text5 = text4;
                    String text6 = text5;
                    String text7 = text6;
                    for (MtaViewParam mtaViewParam : list) {
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapFloorId)) {
                            text22 = TextUtils.isEmpty(text22) ? mtaViewParam.flowMapFloorId : text22 + "," + mtaViewParam.flowMapFloorId;
                        }
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapExtFloorId)) {
                            text3 = TextUtils.isEmpty(text3) ? mtaViewParam.flowMapExtFloorId : text3 + "," + mtaViewParam.flowMapExtFloorId;
                        }
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapPositionId)) {
                            text4 = TextUtils.isEmpty(text4) ? mtaViewParam.flowMapPositionId : text4 + "," + mtaViewParam.flowMapPositionId;
                        }
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapMaterialId)) {
                            text5 = TextUtils.isEmpty(text5) ? mtaViewParam.flowMapMaterialId : text5 + "," + mtaViewParam.flowMapMaterialId;
                        }
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapMaterialName)) {
                            text6 = TextUtils.isEmpty(text6) ? mtaViewParam.flowMapMaterialName : text6 + "," + mtaViewParam.flowMapMaterialName;
                        }
                        if (mtaViewParam != null && !TextUtils.isEmpty(mtaViewParam.flowMapSearchSource)) {
                            text7 = TextUtils.isEmpty(text7) ? mtaViewParam.flowMapSearchSource : text7 + "," + mtaViewParam.flowMapSearchSource;
                        }
                    }
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_FLOOR_ID, "" + text22);
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_EXT_FLOOR_ID, "" + text3);
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_POSITION_ID, "" + text4);
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_MATERIAL_ID, "" + text5);
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_MATERIAL_NAME, "" + text6);
                    exposureInterfaceParam.map.put(TRAFFIC_MAP_SEARCH_SOURCE, "" + text7);
                } catch (Throwable unused) {
                }
            }
            JDMaInterface.sendExposureData(context, exposureInterfaceParam, list);
            deliver(exposureInterfaceParam);
        }
    }

    @Deprecated
    public static void sendExposureDataWithExt(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, HashMap<String, String> map) {
        sendExposureDataWithExt(context, getUserPin(), text2, text22, text3, text4, text5, text6, text7, text8, text9, map);
    }

    public static void sendOrderDatas(Context context, String text2, String text22, String text3, String text4, boolean flag, String text5, String text6) {
        sendOrderDatasWithExt(context, text2, text22, text3, text4, flag, text5, null, text6);
    }

    public static void sendPagePv(Context context, Object obj, String text2, String text22, String text3, String text4, String text5) {
        sendPagePv(context, obj, text2, text22, text3, "", text4, text5);
    }

    public static void sendSysData(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, HashMap<String, String> map, HashMap<String, String> map2) {
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("sys", text2) || "0".equals(JDMobileConfig.getInstance().getConfig("jdma", "sysEnable", "sys"))) {
            return;
        }
        getMaInitCommonInfo(context);
        if (context == null) {
            return;
        }
        SysInterfaceParam sysInterfaceParam = new SysInterfaceParam();
        String text10 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
        sysInterfaceParam.ma_full_cache = getAddressDetail(text10);
        sysInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        sysInterfaceParam.lat = getLatitude(text10);
        sysInterfaceParam.lon = getLongitude(text10);
        sysInterfaceParam.ma_lat_cache = getAddressLat(text10);
        sysInterfaceParam.ma_lon_cache = getAddressLon(text10);
        sysInterfaceParam.page_name = text4;
        sysInterfaceParam.page_id = text3;
        sysInterfaceParam.page_param = text5;
        sysInterfaceParam.pin = getUserPin();
        sysInterfaceParam.orderId = text8;
        sysInterfaceParam.shopId = text7;
        sysInterfaceParam.eventId = text2;
        sysInterfaceParam.eventParam = text22;
        sysInterfaceParam.jsonParam = text6;
        sysInterfaceParam.ep_flag = "1";
        HashMap<String, String> map3 = map == null ? new HashMap<>() : map;
        try {
            map3.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
            map3.put("pv_seq", "" + JDMaInterface.getSeq());
            if (!TextUtils.isEmpty(text9)) {
                map3.put("sku_tag", "" + text9);
            }
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            sysInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map3));
        } catch (Throwable unused) {
        }
        if (map2 != null) {
            if (map2.containsKey("scene")) {
                sysInterfaceParam.scene = map2.get("scene");
            }
            if (map2.containsKey("lat")) {
                sysInterfaceParam.lat = map2.get("lat");
            }
            if (map2.containsKey(LON)) {
                sysInterfaceParam.lon = map2.get(LON);
            }
        }
        JDMaInterface.sendSysData(context, sysInterfaceParam);
        deliver(sysInterfaceParam);
    }

    public static void setUserProperty(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        JDMaInterface.setUserProperty(map);
    }

    public static void onClick(Context context, String text2, String text22, String text3, String text4) {
        try {
            sendCommonData(context, text2, text3, "onClick", text22, text4, "", "");
        } catch (Throwable unused) {
        }
    }

    public static void onClickWithPageId(Context context, String text2, String text22, String text3, String text4, String text5) {
        try {
            sendCommonData(context, text2, text3, "onClick", text22, text4, "", "", text5, "");
        } catch (Throwable unused) {
        }
    }

    public static void sendClickDataWithExt(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, HashMap<String, String> map) {
        sendClickDataWithExt(context, text2, text22, text3, text4, text5, text6, text7, text8, "", "", "", "", map);
    }

    public static void sendCommonData(Context context, String text2, String text22, String text3, Object obj, String text4, String text5, String text6) {
        sendCommonData(context, text2, text22, text3, obj, text4, text5, text6, "");
    }

    public static void sendCommonDataWithExt(Context context, String text2, String text22, String text3, Object obj, String text4, String text5, String text6, String text7, String text8, HashMap<String, String> map, HashMap<String, String> map2) {
        String name;
        String text9 = text5;
        HashMap<String, String> map3 = map;
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("cl", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        String text10 = "";
        if (obj != null) {
            name = obj instanceof String ? (String) obj : obj.getClass().getName();
        } else {
            name = "";
        }
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        if (map3 == null) {
            map3 = new HashMap<>();
        } else if (map3.containsKey(BaseEvent.LBS_SCENE_ID)) {
            text10 = map3.get(BaseEvent.LBS_SCENE_ID);
        }
        map3.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        map3.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        clickInterfaceParam.ma_full_cache = getAddressDetail(text10);
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        clickInterfaceParam.lat = getLatitude(text10);
        clickInterfaceParam.lon = getLongitude(text10);
        clickInterfaceParam.ma_lat_cache = getAddressLat(text10);
        clickInterfaceParam.ma_lon_cache = getAddressLon(text10);
        clickInterfaceParam.event_id = text2;
        clickInterfaceParam.event_param = text22;
        if (text9 != null) {
            if (text9.endsWith("ProductDetailNewActivity")) {
                text9 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
            }
            clickInterfaceParam.next_page_name = text9;
        }
        clickInterfaceParam.page_name = name;
        clickInterfaceParam.page_param = text4;
        clickInterfaceParam.pin = getUserPin();
        clickInterfaceParam.page_id = text7;
        clickInterfaceParam.event_func = text3;
        clickInterfaceParam.shop = text8;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            clickInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map3));
        } catch (Throwable unused) {
        }
        updateLastExtensionID(clickInterfaceParam.map);
        updateLastClickParam(text2, text22, text4);
        lastEventId = text2;
        if (map2 != null) {
            if (map2.containsKey("scene")) {
                clickInterfaceParam.scene = map2.get("scene");
            }
            if (map2.containsKey("lat")) {
                clickInterfaceParam.lat = map2.get("lat");
            }
            if (map2.containsKey(LON)) {
                clickInterfaceParam.lon = map2.get(LON);
            }
        }
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        handlePage(context, text2, text22, text3, name, text4);
    }

    @Deprecated
    public static void sendEpData(Context context, String text2, String text22, String text3, String text4, String text5) {
        sendEpData(context, text5, text4, text3, text2, text22, "", "", "");
    }

    @Deprecated
    public static void sendExposureData(Context context, Object obj, String text2, String text22, String text3, String text4, String text5, String text6, String text7) {
        String string;
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text3)) || isBlackId("ep", text3)) {
            return;
        }
        getMaInitCommonInfo(context);
        if (context == null) {
            return;
        }
        if (obj != null) {
            string = obj instanceof String ? obj.toString() : obj.getClass().getName();
        } else {
            string = "";
        }
        ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
        exposureInterfaceParam.lat = getLatitude("");
        exposureInterfaceParam.lon = getLongitude("");
        exposureInterfaceParam.ma_full_cache = getAddressDetail("");
        exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        exposureInterfaceParam.ma_lat_cache = getAddressLat("");
        exposureInterfaceParam.ma_lon_cache = getAddressLon("");
        exposureInterfaceParam.page_name = string;
        exposureInterfaceParam.page_id = text2;
        exposureInterfaceParam.page_param = text22;
        exposureInterfaceParam.pin = getUserPin();
        exposureInterfaceParam.orderId = text6;
        exposureInterfaceParam.shopId = text5;
        exposureInterfaceParam.eventId = text3;
        exposureInterfaceParam.eventParam = text4;
        HashMap map = new HashMap();
        map.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
        map.put("pv_seq", "" + JDMaInterface.getSeq());
        if (!TextUtils.isEmpty(text7)) {
            map.put("sku_tag", "" + text7);
        }
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            exposureInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused) {
        }
        JDMaInterface.sendExposureData(context, maInitCommonInfo, exposureInterfaceParam);
        deliver(exposureInterfaceParam);
    }

    @Deprecated
    public static void sendExposureDataWithExt(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, HashMap<String, String> map) {
        sendExposureDataWithExt(context, text2, text22, text3, text4, text5, "", text6, text7, text8, map);
    }

    public static void sendPagePv(Context context, Object obj, String text2, String text22, String text3, String text4, String text5, String text6) {
        sendPagePv(context, obj, text2, text22, text3, text4, text5, text6, null);
    }

    public static void onClick(Context context, String text2, String text22, String text3, String text4, String text5) {
        try {
            sendCommonData(context, text2, "", "onClick", text22, text3, text4, text5);
        } catch (Throwable unused) {
        }
    }

    public static void sendCommonData(Context context, String text2, String text22, String text3, Object obj, String text4, String text5, String text6, String text7) {
        sendCommonDataWithExt(context, text2, text22, text3, obj, text4, text5, text6, text7, (HashMap<String, String>) null);
    }

    public static void sendCommonDataWithExt(Context context, String text2, String text22, String text3, Object obj, String text4, String text5, String text6, String text7, HashMap<String, String> map) {
        String name;
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("cl", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        String text8 = "";
        if (obj != null) {
            name = obj instanceof String ? (String) obj : obj.getClass().getName();
        } else {
            name = "";
        }
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        if (map == null) {
            map = new HashMap<>();
        } else if (map.containsKey(BaseEvent.LBS_SCENE_ID)) {
            text8 = map.get(BaseEvent.LBS_SCENE_ID);
        }
        map.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        map.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        clickInterfaceParam.ma_full_cache = getAddressDetail(text8);
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        clickInterfaceParam.lat = getLatitude(text8);
        clickInterfaceParam.lon = getLongitude(text8);
        clickInterfaceParam.ma_lat_cache = getAddressLat(text8);
        clickInterfaceParam.ma_lon_cache = getAddressLon(text8);
        clickInterfaceParam.event_id = text2;
        clickInterfaceParam.event_param = text22;
        clickInterfaceParam.page_name = name;
        clickInterfaceParam.page_param = text4;
        clickInterfaceParam.page_id = text7;
        clickInterfaceParam.event_func = text3;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            clickInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused) {
        }
        updateLastExtensionID(clickInterfaceParam.map);
        updateLastClickParam(text2, text22, text4);
        clickInterfaceParam.pin = getUserPin();
        if (text5 != null) {
            if (text5.endsWith("ProductDetailNewActivity")) {
                text5 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
            }
            clickInterfaceParam.next_page_name = text5;
        }
        lastEventId = text2;
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        handlePage(context, text2, text22, text3, name, text4);
    }

    @Deprecated
    public static void sendEpData(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, HashMap<String, String> map) {
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("ep", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        if (context == null) {
            return;
        }
        ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
        String text10 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
        exposureInterfaceParam.lat = getLatitude(text10);
        exposureInterfaceParam.lon = getLongitude(text10);
        exposureInterfaceParam.ma_full_cache = getAddressDetail(text10);
        exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        exposureInterfaceParam.ma_lat_cache = getAddressLat(text10);
        exposureInterfaceParam.ma_lon_cache = getAddressLon(text10);
        exposureInterfaceParam.page_name = text4;
        exposureInterfaceParam.page_id = text3;
        exposureInterfaceParam.page_param = text5;
        exposureInterfaceParam.pin = getUserPin();
        exposureInterfaceParam.orderId = text8;
        exposureInterfaceParam.shopId = text7;
        exposureInterfaceParam.eventId = text2;
        exposureInterfaceParam.eventParam = text22;
        exposureInterfaceParam.jsonParam = text6;
        exposureInterfaceParam.ep_flag = "1";
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
        map.put("pv_seq", "" + JDMaInterface.getSeq());
        if (!TextUtils.isEmpty(text9)) {
            map.put("sku_tag", "" + text9);
        }
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            exposureInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused) {
        }
        JDMaInterface.sendExposureData(context, maInitCommonInfo, exposureInterfaceParam);
        deliver(exposureInterfaceParam);
    }

    @Deprecated
    public static void sendExposureData(MtaExposureParam mtaExposureParam) {
        if (mtaExposureParam == null) {
            return;
        }
        getMaInitCommonInfo(JdSdk.getInstance().getApplicationContext());
        completeCommonParams(mtaExposureParam);
        JDMaInterface.sendData(JdSdk.getInstance().getApplicationContext(), maInitCommonInfo, mtaExposureParam);
        deliver(mtaExposureParam);
    }

    @Deprecated
    public static void sendExposureDataWithExt(Context context, String text2, String text22, String text3, String text4, String text5, String text6, HashMap<String, String> map) {
        sendExposureDataWithExt(context, text2, text22, text3, text4, text5, text6, "", "", "", map);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x014c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0167  */
    /* JADX WARN: Code duplicated, block: B:70:0x0170 A[Catch: all -> 0x018a, TryCatch #2 {all -> 0x018a, blocks: (B:68:0x016b, B:70:0x0170, B:72:0x018c), top: B:84:0x016b }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c4  */
    public static void sendPagePv(Context context, Object obj, String text2, String text22, String text3, String text4, String text5, String text6, HashMap<String, String> map) {
        String string;
        String strValueOf;
        String text7 = "1";
        if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable"))) {
            String text8 = map != null ? map.get("ma_is_h5") : "0";
            if (TextUtils.isEmpty(text22) && !"1".equals(text8)) {
                return;
            }
        }
        if (isBlackId("pv", text22)) {
            return;
        }
        mCurrentPvTime = System.currentTimeMillis();
        getMaInitCommonInfo(context);
        if (context == null) {
            return;
        }
        if (obj != null) {
            string = obj instanceof String ? obj.toString() : obj.getClass().getName();
        } else {
            string = "";
        }
        PvInterfaceParam pvInterfaceParam = new PvInterfaceParam();
        String text9 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
        pvInterfaceParam.ma_full_cache = getAddressDetail(text9);
        pvInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        pvInterfaceParam.lat = getLatitude(text9);
        pvInterfaceParam.lon = getLongitude(text9);
        pvInterfaceParam.ma_lat_cache = getAddressLat(text9);
        pvInterfaceParam.ma_lon_cache = getAddressLon(text9);
        pvInterfaceParam.page_name = string;
        pvInterfaceParam.page_param = text2;
        pvInterfaceParam.pin = getUserPin();
        pvInterfaceParam.page_id = text22;
        pvInterfaceParam.sku = text4;
        pvInterfaceParam.sku_tag = text5;
        pvInterfaceParam.click_url = text6;
        pvInterfaceParam.lastPage_param = oldPageParam;
        pvInterfaceParam.loadTime = "0";
        pvInterfaceParam.shp = text3;
        pvInterfaceParam.ref_event_id = lastEvent_id;
        try {
            JSONObject json2 = new JSONObject();
            json2.put("event_param", lastEvent_param);
            json2.put("page_param", lastPage_Param);
            pvInterfaceParam.ref_event_param = json2.toString();
        } catch (Throwable unused) {
        }
        if (map == null) {
            map = new HashMap<>();
        }
        try {
            try {
                try {
                    if (!UnAndroidUtils.isFoldScreen()) {
                        text7 = "0";
                    }
                    map.put("isfold", text7);
                    if (context instanceof Activity) {
                        strValueOf = String.valueOf(UnAndroidUtils.getWindowLocSate((Activity) context));
                    } else {
                        if (!(obj instanceof Activity)) {
                            if ((obj instanceof Fragment) && ((Fragment) obj).getActivity() != null) {
                                strValueOf = String.valueOf(UnAndroidUtils.getWindowLocSate(((Fragment) obj).getActivity()));
                            }
                            map.put("extension_id", lastExtensionId);
                            if (isMaInit && mIJDMABridgeInit != null) {
                                map.put("unionwsws", mIJDMABridgeInit.getFingerPrint());
                            }
                            if (mIJDMABridgeInit != null) {
                                map.put(mIJDMABridgeInit.getActStackKey(), mIJDMABridgeInit.getActStackValue());
                            }
                            pvInterfaceParam.lastPage = oldClassName;
                            if (!string.endsWith("WebActivity")) {
                                oldClassName = text22;
                                oldPageParam = text2;
                            }
                            if (uid == -1) {
                                uid = context.getPackageManager().getApplicationInfo(JdSdk.getInstance().getApplication().getPackageName(), 1).uid;
                            }
                            long uidRxBytes = TrafficStats.getUidRxBytes(uid);
                            long uidTxBytes = TrafficStats.getUidTxBytes(uid);
                            map.put("c_r_byte", "" + uidRxBytes);
                            map.put("c_t_byte", "" + uidTxBytes);
                            if (mIJDMABridgeInit != null) {
                                map.put(mIJDMABridgeInit.getRollbackPVKey(), mIJDMABridgeInit.getRollbackPVTag(obj));
                            }
                            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
                            pvInterfaceParam.map = concurrentHashMap;
                            concurrentHashMap.putAll(getNoNullHashMap(map));
                            currentPageId.postValue(text22);
                            currentPageName = pvInterfaceParam.page_name;
                            JDMaInterface.sendPvData(context, maInitCommonInfo, pvInterfaceParam);
                            deliver(pvInterfaceParam);
                            sendSectionPV(pvInterfaceParam);
                        }
                        strValueOf = String.valueOf(UnAndroidUtils.getWindowLocSate((Activity) obj));
                    }
                    map.put("pageposition", strValueOf);
                } catch (Throwable unused2) {
                }
                if (uid == -1) {
                    uid = context.getPackageManager().getApplicationInfo(JdSdk.getInstance().getApplication().getPackageName(), 1).uid;
                }
                long uidRxBytes2 = TrafficStats.getUidRxBytes(uid);
                long uidTxBytes2 = TrafficStats.getUidTxBytes(uid);
                map.put("c_r_byte", "" + uidRxBytes2);
                map.put("c_t_byte", "" + uidTxBytes2);
            } catch (Throwable unused3) {
            }
            ConcurrentHashMap<String, String> concurrentHashMap2 = new ConcurrentHashMap<>();
            pvInterfaceParam.map = concurrentHashMap2;
            concurrentHashMap2.putAll(getNoNullHashMap(map));
        } catch (Throwable unused4) {
        }
        map.put("extension_id", lastExtensionId);
        if (isMaInit) {
            map.put("unionwsws", mIJDMABridgeInit.getFingerPrint());
        }
        if (mIJDMABridgeInit != null) {
            map.put(mIJDMABridgeInit.getActStackKey(), mIJDMABridgeInit.getActStackValue());
        }
        pvInterfaceParam.lastPage = oldClassName;
        if (!string.endsWith("WebActivity")) {
            oldClassName = text22;
            oldPageParam = text2;
        }
        if (mIJDMABridgeInit != null) {
            map.put(mIJDMABridgeInit.getRollbackPVKey(), mIJDMABridgeInit.getRollbackPVTag(obj));
        }
        currentPageId.postValue(text22);
        currentPageName = pvInterfaceParam.page_name;
        JDMaInterface.sendPvData(context, maInitCommonInfo, pvInterfaceParam);
        deliver(pvInterfaceParam);
        sendSectionPV(pvInterfaceParam);
    }

    public static void sendCommonData(Context context, String text2, String text22, String text3, Object obj, String text4, String text5, String text6, String text7, String text8) {
        sendCommonDataWithExt(context, text2, text22, text3, obj, text4, text5, text6, text7, text8, null);
    }

    public static void sendCommonDataWithExt(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, int index, HashMap<String, String> map) {
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("cl", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        String text8 = "";
        if (map == null) {
            map = new HashMap<>();
        } else if (map.containsKey(BaseEvent.LBS_SCENE_ID)) {
            text8 = map.get(BaseEvent.LBS_SCENE_ID);
        }
        map.put(CLICK_DURING, String.valueOf(System.currentTimeMillis() - mCurrentPvTime));
        map.put("ma_native_finger", BiometricManager.getInstance().getCacheTokenByBizId(context, BIZID, getUserPin()));
        clickInterfaceParam.ma_full_cache = getAddressDetail(text8);
        clickInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        clickInterfaceParam.lat = getLatitude(text8);
        clickInterfaceParam.lon = getLongitude(text8);
        clickInterfaceParam.ma_lat_cache = getAddressLat(text8);
        clickInterfaceParam.ma_lon_cache = getAddressLon(text8);
        clickInterfaceParam.event_id = text2;
        clickInterfaceParam.event_param = text22;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            clickInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map));
        } catch (Throwable unused) {
        }
        updateLastExtensionID(clickInterfaceParam.map);
        updateLastClickParam(text2, text22, text5);
        if (text6 != null) {
            if (text6.equals("ProductDetailNewActivity")) {
                text6 = "com.jingdong.app.mall.product.ProductDetailNewLastActivity";
            }
            clickInterfaceParam.next_page_name = text6;
        }
        clickInterfaceParam.page_name = text4;
        clickInterfaceParam.page_param = text5;
        clickInterfaceParam.pin = getUserPin();
        lastEventId = text2;
        JDMaInterface.sendClickData(context, maInitCommonInfo, clickInterfaceParam);
        deliver(clickInterfaceParam);
        if (index == 1) {
            set1Page(text4, text5, text2, text22);
            return;
        }
        if (index == 2) {
            set2Page(text4, text5, text2, text22);
            return;
        }
        if (index == 3) {
            set3Page(text4, text5, text2, text22);
        } else if (index == 4) {
            set4Page(text4, text5, text2, text22);
        } else if (index == 5) {
            set5Page(text4, text5, text2, text22);
        }
    }

    @Deprecated
    public static void sendEpData(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, String text9, HashMap<String, String> map, HashMap<String, String> map2) {
        if (("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "standardEnable", "enable")) && TextUtils.isEmpty(text2)) || isBlackId("ep", text2)) {
            return;
        }
        getMaInitCommonInfo(context);
        if (context == null) {
            return;
        }
        ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
        String text10 = (map == null || !map.containsKey(BaseEvent.LBS_SCENE_ID)) ? "" : map.get(BaseEvent.LBS_SCENE_ID);
        exposureInterfaceParam.lat = getLatitude(text10);
        exposureInterfaceParam.lon = getLongitude(text10);
        exposureInterfaceParam.ma_full_cache = getAddressDetail(text10);
        exposureInterfaceParam.ma_lbs_cache = getLBSLocationAddress(lbsSource);
        exposureInterfaceParam.ma_lat_cache = getAddressLat(text10);
        exposureInterfaceParam.ma_lon_cache = getAddressLon(text10);
        exposureInterfaceParam.page_name = text4;
        exposureInterfaceParam.page_id = text3;
        exposureInterfaceParam.page_param = text5;
        exposureInterfaceParam.pin = getUserPin();
        exposureInterfaceParam.orderId = text8;
        exposureInterfaceParam.shopId = text7;
        exposureInterfaceParam.eventId = text2;
        exposureInterfaceParam.eventParam = text22;
        exposureInterfaceParam.jsonParam = text6;
        exposureInterfaceParam.ep_flag = "1";
        HashMap<String, String> map3 = map == null ? new HashMap<>() : map;
        map3.put(TNReplayTrackProcessor.FIELD_PV_SID, "" + JDMaInterface.getOpen_count());
        map3.put("pv_seq", "" + JDMaInterface.getSeq());
        if (!TextUtils.isEmpty(text9)) {
            map3.put("sku_tag", "" + text9);
        }
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            exposureInterfaceParam.map = concurrentHashMap;
            concurrentHashMap.putAll(getNoNullHashMap(map3));
        } catch (Throwable unused) {
        }
        if (map2 != null) {
            if (map2.containsKey("scene")) {
                exposureInterfaceParam.scene = map2.get("scene");
            }
            if (map2.containsKey("lat")) {
                exposureInterfaceParam.lat = map2.get("lat");
            }
            if (map2.containsKey(LON)) {
                exposureInterfaceParam.lon = map2.get(LON);
            }
        }
        JDMaInterface.sendExposureData(context, maInitCommonInfo, exposureInterfaceParam);
        deliver(exposureInterfaceParam);
    }

    public static void sendCommonData(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, int index) {
        sendCommonDataWithExt(context, text2, text22, text3, text4, text5, text6, text7, index, (HashMap<String, String>) null);
    }

    @Deprecated
    public static void sendEpData(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, String text8, HashMap<String, String> map) {
        sendEpData(context, text2, text22, text3, text4, text5, "", text6, text7, text8, map);
    }

    @Deprecated
    public static void sendCommonData(Context context, HashMap<String, String> map) {
    }

    @Deprecated
    public static void sendEpData(Context context, String text2, String text22, String text3, String text4, String text5, String text6, HashMap<String, String> map) {
        sendEpData(context, text2, text22, text3, text4, text5, text6, "", "", "", map);
    }

    @Deprecated
    public static void sendEpData(MtaExposureParam mtaExposureParam) {
        if (mtaExposureParam == null) {
            return;
        }
        getMaInitCommonInfo(JdSdk.getInstance().getApplicationContext());
        completeCommonParams(mtaExposureParam);
        mtaExposureParam.ep_flag = "1";
        JDMaInterface.sendData(JdSdk.getInstance().getApplicationContext(), maInitCommonInfo, mtaExposureParam);
        deliver(mtaExposureParam);
    }
}
