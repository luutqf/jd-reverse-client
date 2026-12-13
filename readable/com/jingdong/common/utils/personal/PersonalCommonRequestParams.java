package com.jingdong.common.utils.personal;

import android.app.Activity;
import android.text.TextUtils;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.corepage.core.ParamsUtils;
import com.jingdong.common.entity.LbsAddrInfo;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.lbs.jdlocation.JDLocationCache;
import com.jingdong.common.lbs.jdlocation.JDLocationCacheOption;
import com.jingdong.common.utils.CartHttpSetting;
import com.jingdong.common.utils.PersonalInfoManager;
import com.jingdong.common.utils.personal.fold.PersonalFoldManager;
import com.jingdong.pdj.libcore.address.LbsAddressEntity;
import com.jingdong.pdj.libcore.address.LbsAddressSDK;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.bmode.util.JDBModeUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/PersonalCommonRequestParams.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>handleCommonInfo</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>handleLocationInfo</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>injectParams</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalCommonRequestParams {

    @NotNull
    public static final PersonalCommonRequestParams INSTANCE = new PersonalCommonRequestParams();

    private PersonalCommonRequestParams() {
    }

    private final void handleCommonInfo() {
        try {
            Activity thisActivity = BaseFrameUtil.getInstance().getMainFrameActivity().getThisActivity();
            Intrinsics.checkNotNullExpressionValue(thisActivity, "getThisActivity(...)");
            ParamsUtils.injectKV("screens", PersonalFoldManager.supportFoldAdapter(thisActivity, JDBModeUtils.getCurrentMode()) ? "1" : "0");
            String userData = PersonalInfoManager.getInstance().getUserData();
            if (TextUtils.isEmpty(userData)) {
                return;
            }
            ParamsUtils.injectKV("userData", userData);
        } catch (Throwable unused) {
        }
    }

    @JvmStatic
    public static final void handleLocationInfo() {
        String text2;
        LbsAddrInfo lbsAddrInfo;
        try {
            JDLocationCacheOption jDLocationCacheOption = new JDLocationCacheOption();
            jDLocationCacheOption.setBusinessId(JDPersonalStaticConfigUtils.LBS_ID);
            JDLocation location = JDLocationCache.getInstance().getLocation(jDLocationCacheOption);
            if (location == null || (location.getLng() == HourlyGoAddressHelper.ADDRESS_INVALID && location.getLat() == HourlyGoAddressHelper.ADDRESS_INVALID && location.getProvinceId() == 1 && location.getCityId() == 0 && location.getDistrictId() == 0 && location.getTownId() == 0)) {
                text2 = null;
            } else {
                text2 = location.getProvinceId() + "_" + location.getCityId() + "_" + location.getDistrictId() + "_" + location.getTownId();
            }
            if (text2 == null) {
                text2 = HourlyGoAddressHelper.AREA_INVALID;
            }
            ParamsUtils.injectKV(CartHttpSetting.KEY_LOCATION_AREA, text2);
            LbsAddressEntity lBSLocation = LbsAddressSDK.INSTANCE.getInstance().getLBSLocation(JDPersonalPlatformConfigUtils.LBS_SOURCE, null);
            if (lBSLocation == null || (lbsAddrInfo = lBSLocation.address) == null) {
                return;
            }
            ParamsUtils.injectKV("lbsArea", lbsAddrInfo.provinceId + "_" + lbsAddrInfo.cityId + "_" + lbsAddrInfo.countyId + "_" + lbsAddrInfo.townId);
            String text22 = lbsAddrInfo.longitude;
            if (text22 != null) {
                if (text22.length() <= 0) {
                    text22 = null;
                }
                if (text22 != null) {
                    ParamsUtils.injectKV("lbsLng", text22);
                }
            }
            String text3 = lbsAddrInfo.latitude;
            if (text3 != null) {
                String text4 = text3.length() > 0 ? text3 : null;
                if (text4 != null) {
                    ParamsUtils.injectKV("lbsLat", text4);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @JvmStatic
    public static final void injectParams() {
        handleLocationInfo();
        INSTANCE.handleCommonInfo();
    }
}
