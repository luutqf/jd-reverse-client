package com.jingdong.web.sdk.utils;

import android.text.TextUtils;
import com.jd.lib.corecomponent.cartcheckout.utis.CartConst;
import com.jingdong.jdsdk.network.toolbox.NetLogTracer;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.DongSettings;
import com.jingdong.web.sdk.adapter.DongJdGuardAdapter;
import com.jingdong.web.sdk.e.SdkRemoteConfig;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/**
 * 逆向注释：`com/jingdong/web/sdk/utils/DongSigninHelper.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`dongJdGuardAdapterField`、`patternField`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getDLB</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDongSigninTimeoutMs</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getJDGS</code></td><td>4</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isInWhiteList</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isJdGuardAvailable</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>updateWhiteList</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DongSigninHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DongJdGuardAdapter dongJdGuardAdapterField = (DongJdGuardAdapter) DongSdkManager.getAdapter(DongJdGuardAdapter.NAME);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Pattern[] patternField;

    public static DongSigninHelper getInstance() {
        return h.field48147;
    }

    public String getDLB() {
        DongJdGuardAdapter dongJdGuardAdapter = this.dongJdGuardAdapterField;
        return dongJdGuardAdapter == null ? "" : dongJdGuardAdapter.getDlb();
    }

    public int getDongSigninTimeoutMs() {
        return ((Integer) DongSdkManager.getDongSettings().getKey(DongSettings.KEY_SIGNIN_TIMEOUT_MS, 100)).intValue();
    }

    public Map<String, String> getJDGS(String text2, byte[] bytes, String text22, String text3) {
        try {
            URI uri = new URI(text2);
            DongJdGuardAdapter dongJdGuardAdapter = this.dongJdGuardAdapterField;
            if (dongJdGuardAdapter == null) {
                return null;
            }
            return dongJdGuardAdapter.genSign(uri, bytes, text22, text3);
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    public boolean isInWhiteList(String text2) {
        String text22;
        if (TextUtils.isEmpty(text2)) {
            text22 = "url is null or empty";
        } else {
            Pattern[] patternArr = this.patternField;
            if (patternArr != null && patternArr.length != 0) {
                for (Pattern pattern : patternArr) {
                    if (pattern != null && pattern.matcher(text2).matches()) {
                        return true;
                    }
                }
                return false;
            }
            text22 = "WhiteList is empty";
        }
        XLog.getDByString2("DongSigninHelper", text22);
        return false;
    }

    public boolean isJdGuardAvailable() {
        DongJdGuardAdapter dongJdGuardAdapter = this.dongJdGuardAdapterField;
        return dongJdGuardAdapter != null && dongJdGuardAdapter.isEnable() && DongSdkManager.getDongSettings().checkFlag(8192);
    }

    public void updateWhiteList() {
        String[] strArr = (String[]) DongSdkManager.getDongSettings().getKey(DongSettings.KEY_JD_GUARD_WHITELIST);
        ArrayList arrayList = new ArrayList();
        if (strArr != null) {
            for (String text2 : strArr) {
                if (TextUtils.isEmpty(text2)) {
                    XLog.getEByString2("DongSigninHelper", "Invalid whitelist entry: null or empty");
                } else {
                    try {
                        String text22 = "^" + text2.replace(CartConst.CART_STRING_SPLIT_DOT, "\\.").replace("*", ".*") + NetLogTracer.DEFAULT_VALUE;
                        arrayList.add(Pattern.compile(text22));
                        XLog.getDByString2("DongSigninHelper", "updateWhiteList: " + text2 + ", regex: " + text22);
                    } catch (PatternSyntaxException error11) {
                        XLog.getEByString2("DongSigninHelper", "Invalid regex pattern for entry: " + text2, error11);
                    }
                }
            }
        }
        this.patternField = (Pattern[]) arrayList.toArray(new Pattern[0]);
    }
}
