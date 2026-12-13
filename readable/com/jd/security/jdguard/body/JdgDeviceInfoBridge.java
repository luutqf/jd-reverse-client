package com.jd.security.jdguard.body;

/**
 * JDG Bridge 102 设备信息接口（原接口 qs.a，38 个命令方法）。
 *
 * <p>实现类：{@code us.JdgDeviceInfoDispatcher}（@Bridge.JDG 转发到 native Bridge.entry(102)）。
 * 方法名按命令码命名（deviceInfoN，N = Bridge 102 的 cmd 码）。
 */
public interface JdgDeviceInfoBridge {

    /** 设备信息命令 collectMultiValueInfo（原方法 r）。 */
    Map<String, String> collectMultiValueInfo(Map<String, String[]> arg);

    /** 设备信息命令 collectSensorFrequencies（原方法 f）。 */
    Map<String, Long> collectSensorFrequencies(Map<String, String[]> arg);

    /** 设备信息命令 deviceInfo0（原方法 E）。 */
    int deviceInfo0();

    /** 设备信息命令 deviceInfo1（原方法 k）。 */
    String deviceInfo1(String arg);

    /** 设备信息命令 deviceInfo10（原方法 m）。 */
    String deviceInfo10();

    /** 设备信息命令 deviceInfo11（原方法 C）。 */
    String deviceInfo11();

    /** 设备信息命令 deviceInfo12（原方法 D）。 */
    String deviceInfo12(String arg);

    /** 设备信息命令 deviceInfo13（原方法 d）。 */
    String deviceInfo13(String arg);

    /** 设备信息命令 deviceInfo14（原方法 l）。 */
    String deviceInfo14(String arg, int arg2);

    /** 设备信息命令 deviceInfo15（原方法 H）。 */
    String deviceInfo15(String arg);

    /** 设备信息命令 deviceInfo16（原方法 x）。 */
    String deviceInfo16(String arg);

    /** 设备信息命令 deviceInfo17（原方法 n）。 */
    String deviceInfo17(String arg);

    /** 设备信息命令 deviceInfo18（原方法 L）。 */
    int deviceInfo18(String arg);

    /** 设备信息命令 deviceInfo19（原方法 t）。 */
    String deviceInfo19(String arg);

    /** 设备信息命令 deviceInfo2（原方法 I）。 */
    String deviceInfo2();

    /** 设备信息命令 deviceInfo20（原方法 e）。 */
    int deviceInfo20(String arg);

    /** 设备信息命令 deviceInfo21（原方法 i）。 */
    String deviceInfo21(String[] arg);

    /** 设备信息命令 deviceInfo22（原方法 j）。 */
    String deviceInfo22();

    /** 设备信息命令 deviceInfo23（原方法 B）。 */
    String deviceInfo23();

    /** 设备信息命令 deviceInfo24（原方法 q）。 */
    String deviceInfo24(int arg, String[] arg2);

    /** 设备信息命令 deviceInfo25（原方法 A）。 */
    void deviceInfo25(int value);

    /** 设备信息命令 deviceInfo26（原方法 K）。 */
    String deviceInfo26();

    /** 设备信息命令 deviceInfo27（原方法 p）。 */
    String deviceInfo27();

    /** 设备信息命令 deviceInfo30（原方法 z）。 */
    String deviceInfo30(String arg);

    /** 设备信息命令 deviceInfo31（原方法 G）。 */
    String deviceInfo31(int arg);

    /** 设备信息命令 deviceInfo32（原方法 a）。 */
    String deviceInfo32(String arg1, String arg2);

    /** 设备信息命令 deviceInfo33（原方法 c）。 */
    String deviceInfo33();

    /** 设备信息命令 deviceInfo34（原方法 h）。 */
    String deviceInfo34();

    /** 设备信息命令 deviceInfo35（原方法 o）。 */
    String deviceInfo35();

    /** 设备信息命令 deviceInfo36（原方法 u）。 */
    String deviceInfo36();

    /** 设备信息命令 deviceInfo37（原方法 w）。 */
    String deviceInfo37();

    /** 设备信息命令 deviceInfo4（原方法 y）。 */
    String deviceInfo4();

    /** 设备信息命令 deviceInfo5（原方法 J）。 */
    String deviceInfo5();

    /** 设备信息命令 deviceInfo6（原方法 g）。 */
    String deviceInfo6(int arg);

    /** 设备信息命令 deviceInfo7（原方法 F）。 */
    String deviceInfo7(int arg);

    /** 设备信息命令 deviceInfo8（原方法 b）。 */
    String deviceInfo8();

    /** 设备信息命令 deviceInfo9（原方法 s）。 */
    String deviceInfo9(byte[] arg, String arg2);

    /** 设备信息命令 getSdkVersion（原方法 v）。 */
    String getSdkVersion();
}
