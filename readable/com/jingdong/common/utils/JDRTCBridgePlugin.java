package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jd.lib.annotation.DongBridge;
import com.jd.xbridge.base.Destroyable;
import com.jd.xbridge.base.IBridgeCallback;
import com.jd.xbridge.base.IBridgePlugin;
import com.jd.xbridge.base.IBridgeWebView;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Observable;
import java.util.Observer;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/JDRTCBridgePlugin.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>destroy</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>execute</code></td><td>4</td></tr>
 * <tr><td>3</td><td>public</td><td><code>update</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDRTCBridgePlugin implements IBridgePlugin, Destroyable {
    public static final String TAG = "JDRTCBridgePlugin";

    @Override // com.jd.xbridge.base.Destroyable
    public void destroy() {
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.jd.xbridge.base.IBridgePlugin
    public boolean execute(@Nullable IBridgeWebView iBridgeWebView, @Nullable String text2, @Nullable String text22, @Nullable final IBridgeCallback iBridgeCallback) {
        byte b11;
        if (text22 == null || text2 == null) {
            return false;
        }
        try {
            String text3 = TAG;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("---avsdkH5----start-----action = ");
            sb2.append(text2);
            switch (text2.hashCode()) {
                case -907994080:
                    if (!text2.equals("isStateBusy")) {
                        b11 = -1;
                    } else {
                        b11 = 1;
                    }
                    break;
                case -855529497:
                    if (!text2.equals("downloadRTCResource")) {
                        b11 = -1;
                    } else {
                        b11 = 3;
                    }
                    break;
                case -417811504:
                    if (!text2.equals("QueryRegistStatus")) {
                        b11 = -1;
                    } else {
                        b11 = 0;
                    }
                    break;
                case 259875371:
                    if (!text2.equals("upLoadSDKLog")) {
                        b11 = -1;
                    } else {
                        b11 = 2;
                    }
                    break;
                default:
                    b11 = -1;
                    break;
            }
            if (b11 == 0) {
                JdSdk.getInstance().getApplicationContext();
                JDJSONObject jDJSONObject = (JDJSONObject) JDJSON.parse(text22);
                String strOptString = jDJSONObject.optString("instname");
                String strOptString2 = jDJSONObject.optString("user");
                String strOptString3 = jDJSONObject.optString("appid");
                if ((TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) && iBridgeCallback != null) {
                    iBridgeCallback.onError("UserPin or Appid is null");
                }
                boolean zQueryRegistStatus = JDAvSdkUtil.JDRtcUtils.QueryRegistStatus(strOptString2, strOptString3, strOptString);
                OKLog.d(text3, "---avsdkH5----QueryRegistStatus---start-----instanceId = " + strOptString + " registStatus = " + zQueryRegistStatus);
                if (iBridgeCallback != null) {
                    iBridgeCallback.onSuccess(Boolean.valueOf(zQueryRegistStatus));
                }
                return true;
            }
            if (b11 == 1) {
                String strOptString4 = ((JDJSONObject) JDJSON.parse(text22)).optString("instname");
                boolean zIsStateBusy = JDAvSdkUtil.JDRtcUtils.isStateBusy(strOptString4);
                OKLog.d(text3, "---avsdkH5---isStateBusy---start-----instanceId2 = " + strOptString4 + " stateBusy = " + zIsStateBusy);
                if (iBridgeCallback != null) {
                    iBridgeCallback.onSuccess(Boolean.valueOf(zIsStateBusy));
                }
                return true;
            }
            if (b11 != 2) {
                if (b11 == 3) {
                    JDRtcDownloadUtils.downloadFaceSdk(JdSdk.getInstance().getApplicationContext(), new Observer() { // from class: com.jingdong.common.utils.JDRTCBridgePlugin.1
                        @Override // java.util.Observer
                        public void update(Observable observable, Object obj) {
                            IBridgeCallback iBridgeCallback2;
                            Boolean bool;
                            try {
                                double dDoubleValue = ((Double) obj).doubleValue();
                                if (dDoubleValue < HourlyGoAddressHelper.ADDRESS_INVALID) {
                                    String text4 = JDRTCBridgePlugin.TAG;
                                    iBridgeCallback2 = iBridgeCallback;
                                    if (iBridgeCallback2 == null) {
                                        return;
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                } else {
                                    if (dDoubleValue < 1.0d) {
                                        return;
                                    }
                                    String text5 = JDRTCBridgePlugin.TAG;
                                    iBridgeCallback2 = iBridgeCallback;
                                    if (iBridgeCallback2 == null) {
                                        return;
                                    } else {
                                        bool = Boolean.TRUE;
                                    }
                                }
                                iBridgeCallback2.onSuccess(bool);
                            } catch (Throwable error2) {
                                error2.printStackTrace();
                            }
                        }
                    });
                    return true;
                }
                return false;
            }
            JDJSONObject jDJSONObject2 = (JDJSONObject) JDJSON.parse(text22);
            String strOptString5 = jDJSONObject2.optString("instname");
            String strOptString6 = jDJSONObject2.optString("appid");
            String strOptString7 = jDJSONObject2.optString("clientType");
            JDAvSdkUtil.JDRtcUtils.uploadLogFileCustom(strOptString5, strOptString6, strOptString7);
            OKLog.d(text3, "---avsdkH5---upLoadSDKLog---start-----instanceId3 = " + strOptString5 + " appId3 = " + strOptString6 + " clientType3 = " + strOptString7);
            return true;
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }
}
