package com.jingdong.jdsdk.depend;

import android.content.Context;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;

/**
 * 逆向注释：`com/jingdong/jdsdk/depend/Idepend.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface Idepend {
    @Deprecated
    void autoNetDiagnose();

    @Deprecated
    String getCookies();

    @Deprecated
    String getReportParamNetworkType();

    @Deprecated
    String getSignFromJni(Context context, String text, String text2, String text3, String text4, String text5) throws Exception;

    @Deprecated
    String getSoftwareVersionName();

    @Deprecated
    String getStringFromPreference(String text);

    @Deprecated
    String getUUID();

    @Deprecated
    JSONObjectProxy handlerEncrypt(JSONObjectProxy jsonObjectProxy) throws JSONException, UnsupportedEncodingException;

    @Deprecated
    boolean isAllowNetworkConnection();

    @Deprecated
    boolean isUseOkhttp();

    @Deprecated
    void networkSettingsPreSignature();

    @Deprecated
    void saveCookies(String text);
}
