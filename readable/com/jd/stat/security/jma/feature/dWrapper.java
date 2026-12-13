package com.jd.stat.security.jma.feature;

import android.content.Context;

/**
 * 逆向注释：`com/jd/stat/security/jma/feature/k6.java`
 *
 * <p>模块：JD Stat 特征采集（provider/lambda）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>FeatureGroupAdapterDelegate</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final /* synthetic */ class dWrapper implements d {

    /* JADX INFO: renamed from: FeatureGroupAdapterDelegate, reason: collision with root package name */
    public final /* synthetic */ Context contextField;

    @Override // com.jd.stat.security.jma.feature.FeatureProvider
    public final Object FeatureGroupAdapterDelegate() {
        return this.contextField.getPackageName();
    }
}
