package com.jingdong.common.utils.personal.platform.impl;

import com.jingdong.common.utils.personal.platform.IPersonalPlatformHttp;
import com.jingdong.common.utils.personal.platform.JDPersonalPlatformHttp;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/impl/JDPersonalPlatformHttpProxy.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getHttpSetting</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getMenuStaticSourceConfig</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JDPersonalPlatformHttpProxy implements IPersonalPlatformHttp {

    @Nullable
    private HttpSetting httpSetting;

    @Nullable
    private String menuStaticSourceConfig;

    public JDPersonalPlatformHttpProxy(@NotNull String menuStaticSource) {
        Intrinsics.checkNotNullParameter(menuStaticSource, "menuStaticSource");
        this.menuStaticSourceConfig = menuStaticSource;
        this.httpSetting = new JDPersonalPlatformHttp(menuStaticSource).getHttpSetting();
    }

    @Override // com.jingdong.common.utils.personal.platform.IPersonalPlatformHttp
    @Nullable
    public HttpSetting getHttpSetting() {
        return this.httpSetting;
    }

    @Override // com.jingdong.common.utils.personal.platform.IPersonalPlatformHttp
    @Nullable
    /* JADX INFO: renamed from: getMenuStaticSource, reason: from getter */
    public String getMenuStaticSourceConfig() {
        return this.menuStaticSourceConfig;
    }

    public /* synthetic */ JDPersonalPlatformHttpProxy(String text, int index, DefaultConstructorMarker defaultConstructorMarker) {
        this((index & 1) != 0 ? "0" : text);
    }
}
