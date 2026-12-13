package com.jingdong.common.utils;

import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.recommend.RecommendClientMonitoring;
import com.jingdong.manto.utils.MantoConfigUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/CoreLibRecMobileConfig.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getListLoadMoreOptimizeConfig</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getRecommendPageContainerConfig</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class CoreLibRecMobileConfig {

    @NotNull
    public static final CoreLibRecMobileConfig INSTANCE = new CoreLibRecMobileConfig();

    private CoreLibRecMobileConfig() {
    }

    @Nullable
    public final JSONObject getListLoadMoreOptimizeConfig() {
        try {
            String config = JDMobileConfig.getInstance().getConfig("JDUniformRecommend", "listLoadMoreOptimize", "listLoadMoreOptimize", "");
            if (config != null && config.length() != 0) {
                return new JSONObject(config);
            }
            return null;
        } catch (Exception error11) {
            RecommendClientMonitoring.catchExceptionReport(error11);
            return null;
        }
    }

    @NotNull
    public final String getRecommendPageContainerConfig() {
        String config = JDMobileConfig.getInstance().getConfig("JDUniformRecommend", "jdFeedPageContainer", MantoConfigUtils.SWITCH_PAGE_CONTAINER);
        Intrinsics.checkNotNullExpressionValue(config, "getConfig(...)");
        return config;
    }
}
