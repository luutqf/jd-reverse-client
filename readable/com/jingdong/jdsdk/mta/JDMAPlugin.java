package com.jingdong.jdsdk.mta;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.jd.lib.annotation.DongBridge;
import com.jd.libs.xwin.interfaces.IGetXWinPage;
import com.jd.xbridge.base.Destroyable;
import com.jd.xbridge.base.IBridgeCallback;
import com.jd.xbridge.base.IBridgePlugin;
import com.jd.xbridge.base.IBridgeWebView;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.jdsdk.constant.JshopConst;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/JDMAPlugin.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>destroy</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>execute</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDMAPlugin implements IBridgePlugin, Destroyable {
    private final String TAG = "JDMAPlugin";

    @Override // com.jd.xbridge.base.Destroyable
    public void destroy() {
    }

    @Override // com.jd.xbridge.base.IBridgePlugin
    public boolean execute(@Nullable IBridgeWebView iBridgeWebView, @Nullable String text2, @Nullable String text22, @Nullable IBridgeCallback iBridgeCallback) {
        if (!"1".equals(JDMobileConfig.getInstance().getConfig("jdma", "JDMAPluginEnable", "enable")) || !"setMtaSpmParam".equals(text2)) {
            return false;
        }
        if (TextUtils.isEmpty(text22)) {
            return true;
        }
        String string = "";
        if (iBridgeWebView != null) {
            try {
                string = ((IGetXWinPage) iBridgeWebView).getIXWinPage().getXWinBundle().getString("associate_id");
            } catch (Throwable unused) {
                return true;
            }
        }
        JSONObject json2 = new JSONObject(text22);
        JDMtaUtils.doH5SpmPvByJs(string, json2.optString("spm"), json2.optString("url_full"), json2.optString(JshopConst.KEY_PAGE_ID, "placeholder_page"), json2.optString("page_param"));
        return true;
    }
}
