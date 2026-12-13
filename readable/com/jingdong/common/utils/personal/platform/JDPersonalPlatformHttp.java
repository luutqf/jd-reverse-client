package com.jingdong.common.utils.personal.platform;

import android.app.Activity;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.entity.LbsAddrInfo;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.lbs.jdlocation.JDLocationCache;
import com.jingdong.common.lbs.jdlocation.JDLocationCacheOption;
import com.jingdong.common.utils.CartHttpSetting;
import com.jingdong.common.utils.personal.JDPersonalPlatformConfigUtils;
import com.jingdong.common.utils.personal.JDPersonalStaticConfigUtils;
import com.jingdong.common.utils.personal.fold.PersonalFoldManager;
import com.jingdong.common.utils.wm.PersonalWMUtils;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.config.HostConstants;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.pdj.libcore.address.LbsAddressEntity;
import com.jingdong.pdj.libcore.address.LbsAddressSDK;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.bmode.util.JDBModeUtils;
import com.taro.api.TaroAppContext;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/JDPersonalPlatformHttp.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>handleDeviceInfo</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>handleLocationInfo</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getHttpSetting</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setHttpSetting</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JDPersonalPlatformHttp {

    @Nullable
    private HttpSetting httpSetting;

    public JDPersonalPlatformHttp(@NotNull String menuStaticSource) {
        Intrinsics.checkNotNullParameter(menuStaticSource, "menuStaticSource");
        HttpSetting httpSetting = new HttpSetting();
        this.httpSetting = httpSetting;
        httpSetting.setHost(HostConfig.getInstance().getHost(HostConstants.PERSONAL_HOST));
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setEffect(0);
        httpSetting.setTopPriority(true);
        httpSetting.setEnableGatewayQueue(Intrinsics.areEqual("0", menuStaticSource));
        httpSetting.setFunctionId(PersonalWMUtils.getFunctionId());
        handleLocationInfo(this.httpSetting);
        handleDeviceInfo(this.httpSetting);
        HttpSetting httpSetting2 = this.httpSetting;
        if (httpSetting2 != null) {
            httpSetting2.putJsonParam("taroSDKVersion", TaroAppContext.getSDKVersion());
        }
    }

    private final void handleDeviceInfo(HttpSetting httpSetting) {
        if (httpSetting != null) {
            try {
                Activity thisActivity = BaseFrameUtil.getInstance().getMainFrameActivity().getThisActivity();
                Intrinsics.checkNotNullExpressionValue(thisActivity, "getThisActivity(...)");
                httpSetting.putJsonParam("screens", PersonalFoldManager.supportFoldAdapter(thisActivity, JDBModeUtils.getCurrentMode()) ? "1" : "0");
            } catch (Throwable unused) {
            }
        }
    }

    private final void handleLocationInfo(HttpSetting httpSetting) {
        Object obj;
        LbsAddrInfo lbsAddrInfo;
        if (httpSetting != null) {
            JDLocationCacheOption jDLocationCacheOption = new JDLocationCacheOption();
            jDLocationCacheOption.setBusinessId(JDPersonalStaticConfigUtils.LBS_ID);
            JDLocation location = JDLocationCache.getInstance().getLocation(jDLocationCacheOption);
            if (location == null || (location.getLng() == HourlyGoAddressHelper.ADDRESS_INVALID && location.getLat() == HourlyGoAddressHelper.ADDRESS_INVALID && location.getProvinceId() == 1 && location.getCityId() == 0 && location.getDistrictId() == 0 && location.getTownId() == 0)) {
                obj = null;
            } else {
                obj = location.getProvinceId() + "_" + location.getCityId() + "_" + location.getDistrictId() + "_" + location.getTownId();
            }
            if (obj == null) {
                obj = HourlyGoAddressHelper.AREA_INVALID;
            }
            httpSetting.putJsonParam(CartHttpSetting.KEY_LOCATION_AREA, obj);
            LbsAddressEntity lBSLocation = LbsAddressSDK.INSTANCE.getInstance().getLBSLocation(JDPersonalPlatformConfigUtils.LBS_SOURCE, null);
            if (lBSLocation == null || (lbsAddrInfo = lBSLocation.address) == null) {
                return;
            }
            httpSetting.putJsonParam("lbsArea", lbsAddrInfo.provinceId + "_" + lbsAddrInfo.cityId + "_" + lbsAddrInfo.countyId + "_" + lbsAddrInfo.townId);
            String text = lbsAddrInfo.longitude;
            if (text != null) {
                if (text.length() <= 0) {
                    text = null;
                }
                if (text != null) {
                    httpSetting.putJsonParam("lbsLng", text);
                }
            }
            String text2 = lbsAddrInfo.latitude;
            if (text2 != null) {
                Object obj2 = text2.length() > 0 ? text2 : null;
                if (obj2 != null) {
                    httpSetting.putJsonParam("lbsLat", obj2);
                }
            }
        }
    }

    @Nullable
    public final HttpSetting getHttpSetting() {
        return this.httpSetting;
    }

    public final void setHttpSetting(@Nullable HttpSetting httpSetting) {
        this.httpSetting = httpSetting;
    }

    public /* synthetic */ JDPersonalPlatformHttp(String text, int index, DefaultConstructorMarker defaultConstructorMarker) {
        this((index & 1) != 0 ? "0" : text);
    }
}
