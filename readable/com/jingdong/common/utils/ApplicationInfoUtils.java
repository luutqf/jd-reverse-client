package com.jingdong.common.utils;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdshare.common.entity.ShareMetaInfo;
import com.jingdong.jdshare.sdk.ShareConfig;

/**
 * 逆向注释：`com/jingdong/common/utils/ApplicationInfoUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`JDAPP_APPCODE`、`JDAPP_UTM_CAMPAIGN`、`JDAPP_UTM_MEDIUM`、`JDAPP_UTM_SOURCE`。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getBlackChannelList</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getMetaData</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getMetaJDShareAppCode</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getMetaJDShareJDScheme</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getMetaJDShareUtmCampaign</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getMetaJDShareUtmMedium</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getMetaJDShareUtmSource</code></td><td>0</td></tr>
 * <tr><td>8</td><td>private</td><td><code>getShareMetaInfo</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ApplicationInfoUtils {
    public static final String JDAPP_APPCODE = "jApp";
    public static final String JDAPP_UTM_CAMPAIGN = "t_335139774";
    public static final String JDAPP_UTM_MEDIUM = "appshare";
    public static final String JDAPP_UTM_SOURCE = "androidapp";
    static Bundle metaData;

    public static String getBlackChannelList() {
        return getShareMetaInfo().blackChannelList;
    }

    public static String getMetaData(Context context, String text2, String text22) {
        String string;
        try {
            if (metaData == null) {
                metaData = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            }
            string = metaData.getString(text2);
        } catch (Exception unused) {
            string = "";
        }
        return TextUtils.isEmpty(string) ? text22 : string;
    }

    public static String getMetaJDShareAppCode() {
        return getShareMetaInfo().appCode;
    }

    public static String getMetaJDShareJDScheme() {
        return getShareMetaInfo().backScheme;
    }

    public static String getMetaJDShareUtmCampaign() {
        return getShareMetaInfo().utmCampaign;
    }

    public static String getMetaJDShareUtmMedium() {
        return getShareMetaInfo().utmMedium;
    }

    public static String getMetaJDShareUtmSource() {
        return getShareMetaInfo().utmSource;
    }

    private static ShareMetaInfo getShareMetaInfo() {
        ShareMetaInfo shareMetaInfo = ShareConfig.getShareConfigImpl().getShareMetaInfo();
        return shareMetaInfo == null ? new ShareMetaInfo(getMetaData(ShareConfig.getContext(), "JD_SHARE_APPCODE", JDAPP_APPCODE), getMetaData(ShareConfig.getContext(), "JD_SHARE_UTM_SOURCE", JDAPP_UTM_SOURCE), getMetaData(ShareConfig.getContext(), "JD_SHARE_UTM_MEDIUM", JDAPP_UTM_MEDIUM), getMetaData(ShareConfig.getContext(), "JD_SHARE_UTM_CAMPAIGN", JDAPP_UTM_CAMPAIGN), getMetaData(JdSdk.getInstance().getApplicationContext(), "SHARE_JD_SCHEME", "openapp.jdmobile://virtual")) : shareMetaInfo;
    }
}
