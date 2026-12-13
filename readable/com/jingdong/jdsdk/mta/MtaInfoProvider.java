package com.jingdong.jdsdk.mta;



/**
 * 逆向注释：`com/jingdong/jdsdk/mta/c.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface MtaInfoProvider {
    String Base64EncodeBytes(byte[] bytes);

    void BaseEventPost(String text, String text2, String text3, String text4);

    String getA2();

    String getActStackKey();

    String getActStackValue();

    String getChannel();

    String getCurrentOverseasArea();

    String getFingerPrint();

    void getH5Login(String text);

    String getInstallationId();

    String getLBSLocationAddress(String text);

    String getLatitude(String text);

    String getLongitude(String text);

    String getPin();

    String getRollbackPVKey();

    String getRollbackPVTag(Object obj);

    String getUUID();

    boolean isAcceptPrivacy();

    boolean isDark();
}
