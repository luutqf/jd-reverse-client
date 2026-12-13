package com.jingdong.common.utils;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.jd.lib.corecomponent.cartcheckout.utis.CartConst;
import com.jd.lib.productdetail.core.protocol.PdLVBody;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.ActivityManagerUtil;
import com.jingdong.common.address.protocal.AddressConstants;
import com.jingdong.common.entity.AddressGlobal;
import com.jingdong.common.ui.UnAddressSelectUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.constant.CartConstant;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * 逆向注释：`com/jingdong/common/utils/AddrCacheMtaHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getActivityStackInfo</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getAreaInfo</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getBusReportMap</code></td><td>5</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getMtaReportMap</code></td><td>3</td></tr>
 * <tr><td>5</td><td>private</td><td><code>reportBusMta</code></td><td>2</td></tr>
 * <tr><td>6</td><td>private</td><td><code>reportCommonMta</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>8</td><td>private</td><td><code>useBusReport</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
class AddrCacheMtaHelper {
    private static final String EVENT_ID_UPDATE_ADDR = "shipping_add_cache";
    static List<String> sUpdateAddrMethods;

    static {
        ArrayList arrayList = new ArrayList();
        sUpdateAddrMethods = arrayList;
        arrayList.add("updateAddressGlobal");
        sUpdateAddrMethods.add("updateAddressGlobalFormNet");
        sUpdateAddrMethods.add("updateDefUserAddr");
        sUpdateAddrMethods.add("updateDefUserAddrForSelf");
    }

    AddrCacheMtaHelper() {
    }

    private static String getActivityStackInfo() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace == null) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (OKLog.D) {
            OKLog.i("TEST", "handleMta  length:  " + stackTrace.length);
        }
        boolean flag = false;
        for (int index = 0; index < stackTrace.length; index++) {
            StackTraceElement stackTraceElement = stackTrace[index];
            if (stackTraceElement != null) {
                String className = stackTraceElement.getClassName();
                String methodName = stackTrace[index].getMethodName();
                if (TextUtils.equals(className, "com.jingdong.common.utils.AddressUtil") && sUpdateAddrMethods.contains(methodName)) {
                    flag = true;
                }
                if (flag) {
                    spannableStringBuilder.append((CharSequence) className);
                    spannableStringBuilder.append((CharSequence) CartConst.CART_STRING_SPLIT_DOT);
                    spannableStringBuilder.append((CharSequence) methodName);
                    spannableStringBuilder.append((CharSequence) "--->");
                }
            }
        }
        return spannableStringBuilder.toString();
    }

    private static String getAreaInfo(int index) {
        if (AddressUtil.isForeignOverSea(index)) {
            return "2";
        }
        return AddressUtil.isGangAoTai(index) ? "1" : "0";
    }

    private static HashMap<String, String> getBusReportMap(AddressGlobal addressGlobal, String text2, String text22, boolean flag, int index) {
        HashMap<String, String> map = new HashMap<>();
        map.put("none_sys_classname", text2);
        map.put("page_classname", text22);
        map.put("address_type", String.valueOf(addressGlobal.getAddressType()));
        map.put("isLocation", String.valueOf(addressGlobal.isLocation()));
        map.put("four_level_address_name", addressGlobal.getFourLevelName());
        map.put("four_level_address_code", addressGlobal.getFourLevelAddress());
        map.put("add_cache_source", addressGlobal.getSource());
        map.put("add_cache_buss_tag", addressGlobal.getSaveBusiness());
        map.put(PdLVBody.GCLNG, addressGlobal.getLongitude());
        map.put(PdLVBody.GCLAT, addressGlobal.getLatitude());
        map.put("isDefault", addressGlobal.getIsDefault().booleanValue() ? "1" : "0");
        map.put(CartConstant.KEY_ADDRESS_ID, String.valueOf(addressGlobal.getId()));
        map.put("shortAddressName", addressGlobal.getShortAddressName());
        map.put("addressDetail", addressGlobal.getAddressDetail());
        map.put("updateTypeMsg", String.valueOf(index));
        map.put("provinceId", String.valueOf(addressGlobal.getIdProvince()));
        map.put("cityId", String.valueOf(addressGlobal.getIdCity()));
        map.put("countyId", String.valueOf(addressGlobal.getIdArea()));
        map.put("townId", String.valueOf(addressGlobal.getIdTown()));
        map.put("provinceName", addressGlobal.getProvinceName());
        map.put("cityName", addressGlobal.getCityName());
        map.put("countyName", addressGlobal.getAreaName());
        map.put("townName", addressGlobal.getTownName());
        map.put("updateStatus", flag ? "1" : "0");
        return map;
    }

    private static HashMap<String, String> getMtaReportMap(AddressGlobal addressGlobal, String text2, String text22) {
        HashMap<String, String> map = new HashMap<>();
        map.put("none_sys_classname", text2);
        map.put("page_classname", text22);
        map.put("address_type", String.valueOf(addressGlobal.getAddressType()));
        map.put("isLocation", String.valueOf(addressGlobal.isLocation()));
        map.put("four_level_address_name", addressGlobal.getFourLevelName());
        map.put("four_level_address_code", addressGlobal.getFourLevelAddress());
        map.put("add_cache_source", addressGlobal.getSource());
        map.put("add_cache_buss_tag", addressGlobal.getSaveBusiness());
        map.put(PdLVBody.GCLNG, addressGlobal.getLongitude());
        map.put(PdLVBody.GCLAT, addressGlobal.getLatitude());
        map.put("isDefault", addressGlobal.getIsDefault().booleanValue() ? "1" : "0");
        map.put(CartConstant.KEY_ADDRESS_ID, String.valueOf(addressGlobal.getId()));
        map.put("shortAddressName", addressGlobal.getShortAddressName());
        map.put("overseas_addrtype", getAreaInfo(addressGlobal.getIdProvince()));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateAddressMta$0(boolean flag, AddressGlobal addressGlobal, String text2, String text22, boolean flag12, boolean flag13, int index) {
        if (flag) {
            reportCommonMta(getMtaReportMap(addressGlobal, text2, text22));
        }
        if (flag12) {
            reportBusMta(getBusReportMap(addressGlobal, text2, text22, flag13, index));
        }
    }

    private static void reportBusMta(HashMap<String, String> map) {
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "82";
            bizMonitorParam.eventName = "update_address_monitor";
            JDReportInterface.reportCustomData(JdSdk.getInstance().getApplication(), bizMonitorParam, map);
        } catch (Throwable unused) {
        }
    }

    private static void reportCommonMta(HashMap<String, String> map) {
        try {
            com.jingdong.jdsdk.utils.EncryptHelper.b(JdSdk.getInstance().getApplication(), EVENT_ID_UPDATE_ADDR, "", EVENT_ID_UPDATE_ADDR, "", "", new JSONObject(map).toString(), null);
        } catch (Throwable unused) {
        }
    }

    static void updateAddressMta(final AddressGlobal addressGlobal, final boolean flag, final int index) {
        if (addressGlobal == null) {
            return;
        }
        if (OKLog.D) {
            OKLog.i("TEST", "handleMta  isOpenMta :  " + UnAddressSelectUtils.isOpenMta());
        }
        final boolean zIsOpenMta = UnAddressSelectUtils.isOpenMta();
        final boolean zUseBusReport = useBusReport();
        if (zIsOpenMta || zUseBusReport) {
            Activity activityCurrentActivity = ActivityManagerUtil.getScreenManager().currentActivity();
            final String name = activityCurrentActivity != null ? activityCurrentActivity.getClass().getName() : "";
            final String activityStackInfo = getActivityStackInfo();
            ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.a
                @Override // java.lang.Runnable
                public final void run() {
                    AddrCacheMtaHelper.lambda$updateAddressMta$0(zIsOpenMta, addressGlobal, activityStackInfo, name, zUseBusReport, flag, index);
                }
            });
        }
    }

    private static boolean useBusReport() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, "useBusReport", "enable", "1"));
    }
}
