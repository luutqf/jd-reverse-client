package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.UnLog;
import com.jingdong.common.address.protocal.AddressConstants;
import com.jingdong.common.entity.AddressGlobal;
import com.jingdong.common.ui.address.UnAddressConstants;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/utils/AddrSwitcher.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getRelegateConfig</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getRelegateRetryHost</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getRemoteUrlConfig</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>interceptDuplicateShow</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isCustomKeyboardEnable</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>lbsEnable</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>needReqContactsPermission</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>showReportPoiBtn</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>useHybridOfflineLoader</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>useRelegateRetry</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AddrSwitcher {
    static final String CACHE_TYPE_BOTH = "3";
    static final String CACHE_TYPE_MMKV = "2";
    static final String CACHE_TYPE_SP = "1";
    private static final String CONFIG_ADDR_NET_UPDATE = "addressNetUpdate";
    private static final String TAG = "AddrSwitcher";

    static String addrCacheType() {
        return JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, "addrCacheUseMMKV", "type", "1");
    }

    static boolean addressNetUpdateEnable() {
        String config = JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, CONFIG_ADDR_NET_UPDATE, "enable");
        return !TextUtils.isEmpty(config) && TextUtils.equals(config, "1");
    }

    static boolean canReqCompleteAddr(AddressGlobal addressGlobal, int index, boolean flag) {
        boolean flag12 = false;
        if (!useNameCodeFix()) {
            if (UnLog.D) {
                UnLog.d(TAG, "nameCodeFixEnable switcher off");
            }
            return false;
        }
        if (!addressNetUpdateEnable()) {
            if (UnLog.D) {
                UnLog.d(TAG, "total switcher off");
            }
            return false;
        }
        if (UnLog.D) {
            UnLog.d(TAG, "addressGlobal info:" + addressGlobal.toString());
        }
        if (addressGlobal.isForeignOverSea && !"1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, CONFIG_ADDR_NET_UPDATE, "isForeignEnable", "0"))) {
            if (UnLog.D) {
                UnLog.d(TAG, "verify isForeignOverSea not request");
            }
            return false;
        }
        if (addressGlobal.isGangAoTai && !"1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, CONFIG_ADDR_NET_UPDATE, "isGangAoTaiEnable", "0"))) {
            if (UnLog.D) {
                UnLog.d(TAG, "verify isGangAoTai not request");
            }
            return false;
        }
        if (AddressUtil.isLocalDefaultAddr(addressGlobal) && !"1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, CONFIG_ADDR_NET_UPDATE, "isAppDefAddrEnable", "0"))) {
            if (UnLog.D) {
                UnLog.d(TAG, "verify 兜底朝阳公园 not request");
            }
            return false;
        }
        if (addressGlobal.hasVerified()) {
            if (UnLog.D) {
                UnLog.d(TAG, "verify hasVerified not request");
            }
            return false;
        }
        if ("address".equals(addressGlobal.getSource()) && !"1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, CONFIG_ADDR_NET_UPDATE, "allowUniAddrWidget", "0"))) {
            if (UnLog.D) {
                UnLog.d(TAG, "verify 识别组件写入 not request");
            }
            return false;
        }
        if (flag) {
            boolean zEquals = "1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, CONFIG_ADDR_NET_UPDATE, "isAppInitEnable", "0"));
            boolean zContains = AddressNetUpdateUtil.validUpdateSources.contains(addressGlobal.getSource());
            if (zEquals && !zContains) {
                flag12 = true;
            }
            if (UnLog.D) {
                UnLog.d(TAG, "verify appInit enable:  " + flag12 + "  isVerifiedSource:" + zContains + "  isAppInitEnable:" + zEquals + "  source:" + addressGlobal.getSource());
            }
            return flag12;
        }
        if (index == 2) {
            if (UnLog.D) {
                UnLog.d(TAG, "verify 同步更新三四级地址 not request");
            }
            return false;
        }
        if (index != 3) {
            if (index != 4) {
                if (index != 5) {
                    if (index == 6) {
                        if (UnLog.D) {
                            UnLog.d(TAG, "verify 请求远程补齐写入 not request");
                        }
                        return false;
                    }
                } else if (!"1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, CONFIG_ADDR_NET_UPDATE, "allowStationChange", "0"))) {
                    if (UnLog.D) {
                        UnLog.d(TAG, "verify 站点切换更新默认地址场景 not request");
                    }
                    return false;
                }
            } else if (!"1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, CONFIG_ADDR_NET_UPDATE, "allowHomeReq", "0"))) {
                if (UnLog.D) {
                    UnLog.d(TAG, "verify 首页更新默认地址场景 not request");
                }
                return false;
            }
        } else if (!"1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, CONFIG_ADDR_NET_UPDATE, "allowLoginReq", "0"))) {
            if (UnLog.D) {
                UnLog.d(TAG, "verify 登录场景 not request");
            }
            return false;
        }
        if (UnLog.D) {
            UnLog.d(TAG, "verify 请求补齐地址信息！！！");
        }
        return true;
    }

    public static String getRelegateConfig() {
        return JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, UnAddressConstants.ADDR_MC_CONFIG, UnAddressConstants.ADDR_MC_RELEGATE);
    }

    public static String getRelegateRetryHost() {
        return JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, UnAddressConstants.ADDR_MC_CONFIG, UnAddressConstants.ADDR_HOST_RELEGATE, JdSdk.getInstance().getBuildConfigDebug() ? "beta-dizhi.m.jd.com" : "dizhi.m.jd.com");
    }

    public static Map<String, String> getRemoteUrlConfig() {
        return JDMobileConfig.getInstance().getConfigs(AddressConstants.ADDR_MC_NAMESPACE, UnAddressConstants.ADDR_MC_CONFIG);
    }

    public static boolean interceptDuplicateShow() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, UnAddressConstants.ADDR_MC_INTERCET_DUPLICATE_SHOW, "enable", "1"));
    }

    public static boolean isCustomKeyboardEnable() {
        String config = JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, UnAddressConstants.ADDRESS_CALL_NATIVE_ACTION_CUSTOM_KEYBOARD, "enable", "0");
        if (OKLog.D) {
            OKLog.d(TAG, "isCustomKeyboardEnable:" + config);
        }
        return "1".equals(config);
    }

    static boolean isJudgeAddressValidity() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, "validateAddr", "enable", "1"));
    }

    public static boolean lbsEnable() {
        String config = JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, "addrUseLBS", "addrUseLBSEnable", "1");
        if (UnLog.D) {
            UnLog.d(TAG, "lbsEnable:" + config);
        }
        return TextUtils.equals(config, "1");
    }

    public static boolean needReqContactsPermission() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, "reqContactsPermission", "enable", "1"));
    }

    public static boolean showReportPoiBtn() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, "showReportPoiBtn", "enable", "0"));
    }

    static boolean useAreaChangeRequest() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, "useAreaChangeUpdate", "enable", "1"));
    }

    public static boolean useHybridOfflineLoader() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, "hybridPreLoad", "enable", "1"));
    }

    static boolean useNameCodeFix() {
        String config = JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, "nameCodeFixEnable", "enable", "1");
        return !TextUtils.isEmpty(config) && TextUtils.equals(config, "1");
    }

    static boolean useObtainAddrOptimize() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, "useAddrCache", "enable", "0"));
    }

    public static boolean useRelegateRetry() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, UnAddressConstants.ADDR_MC_CONFIG, "relegateRetryEnable", "0"));
    }

    static boolean useReqDefAddr() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, "useReqDefAddr", "enable", "0"));
    }

    static boolean useUpdateAoi() {
        String config = JDMobileConfig.getInstance().getConfig(AddressConstants.ADDR_MC_NAMESPACE, CONFIG_ADDR_NET_UPDATE, "useAoi", "1");
        return !TextUtils.isEmpty(config) && TextUtils.equals(config, "1");
    }
}
