package com.jingdong.web.sdk.b;

import android.os.Build;
import com.jingdong.web.sdk.internal.interfaces.IDongCoreService;

/**
 * 逆向注释：`com/jingdong/web/sdk/JdGuardDeviceInfoManager/f.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCacheDirectory</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCoreVersion</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getCoreVersionName</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getSysCookiesDirectory</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isMultiProcessEnabled</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>refreshHttpDnsConfig</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>tryToSwitchSingleProcessAtRuntime</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class IDongCoreServiceDelegate implements IDongCoreService {
    public IDongCoreServiceDelegate() {
    }

    @Override // com.jingdong.web.sdk.internal.interfaces.IDongCoreService
    public final String getCacheDirectory() {
        return "";
    }

    @Override // com.jingdong.web.sdk.internal.interfaces.IDongCoreService
    public final int getCoreVersion() {
        return 0;
    }

    @Override // com.jingdong.web.sdk.internal.interfaces.IDongCoreService
    public final String getCoreVersionName() {
        return "0";
    }

    @Override // com.jingdong.web.sdk.internal.interfaces.IDongCoreService
    public final String getSysCookiesDirectory() {
        return "";
    }

    @Override // com.jingdong.web.sdk.internal.interfaces.IDongCoreService
    public final boolean isMultiProcessEnabled() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @Override // com.jingdong.web.sdk.internal.interfaces.IDongCoreService
    public final void refreshHttpDnsConfig() {
    }

    @Override // com.jingdong.web.sdk.internal.interfaces.IDongCoreService
    public final boolean tryToSwitchSingleProcessAtRuntime() {
        return false;
    }

    public /* synthetic */ IDongCoreServiceDelegate(int index) {
        this();
    }
}
