package com.jingdong.jdsdk.network.dependency;

import com.jd.framework.network.toolbox.JDNetworkStatisticTool;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import java.util.HashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/IStatInfoConfig.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_CLEARTEXT`、`KEY_ENCRYPT`、`REPORT_PARAM_LBS_AREA`、`REPORT_PARAM_NETWORK_TYPE`、`REPORT_PARAM_SIGN`、`REPORT_PARAM_ST`、`REPORT_PARAM_SV`、`REPORT_PARAM_WIFI_BSSID`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IStatInfoConfig {
    public static final String KEY_CLEARTEXT = "clearText";
    public static final String KEY_ENCRYPT = "encrypt";
    public static final String REPORT_PARAM_LBS_AREA = "area=";
    public static final String REPORT_PARAM_NETWORK_TYPE = "networkType=";
    public static final String REPORT_PARAM_SIGN = "sign=";
    public static final String REPORT_PARAM_ST = "st=";
    public static final String REPORT_PARAM_SV = "sv=";
    public static final String REPORT_PARAM_WIFI_BSSID = "wifiBssid=";

    boolean canUseReferer();

    String encryptBody(String text);

    Map<String, String> getColorStatParamStr(boolean flag, boolean flag12, boolean flag13, Map<String, String> map, String text);

    Map<String, String> getCommonEncryptPostParams(HttpSetting httpSetting);

    Map<String, String> getCommonPostParams(HttpSetting httpSetting);

    String getDeviceUUID(String text, boolean flag);

    String getDeviceUUID(boolean flag);

    String getJdv();

    String getSseStatistic(String text);

    String getStatisticReportString(HttpSetting httpSetting);

    String getStatisticReportString(String text, boolean flag, boolean flag12, boolean flag13, Map<String, String> map, String text2);

    Map<String, String> getUniformHeaderField(boolean flag, boolean flag12);

    String getVersionName();

    void reportTlsHandshakeStatData(JDNetworkStatisticTool.TlsStatEntry tlsStatEntry);

    void saveNetworkStatistic(HashMap<String, Integer> map);

    void saveSseStatistic(String text, String text2);
}
