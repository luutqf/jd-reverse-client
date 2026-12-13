package com.jingdong.common.utils;

import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/CoreLibConfigHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`、`SWITCH_SEARCH_LOAD_WITH_BUNDLE_ID_MINI_PRODUCT`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>canRefactorCommonFeedPage</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>enableFlatten</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>enableMsgPack</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>useFeedRenderPostAtFrontOfQueue</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isMiniProductUseBundleIdOn</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class CoreLibConfigHelper {

    @NotNull
    private static final String CONFIG_DISABLED = "0";

    @NotNull
    private static final String CONFIG_ENABLED = "1";

    @NotNull
    public static final CoreLibConfigHelper INSTANCE = new CoreLibConfigHelper();

    @NotNull
    public static final String SWITCH_SEARCH_LOAD_WITH_BUNDLE_ID_MINI_PRODUCT = "switchSearchLoadWithBundleIdMiniProduct15260";

    private CoreLibConfigHelper() {
    }

    @JvmStatic
    public static final boolean canRefactorCommonFeedPage() {
        return Intrinsics.areEqual("1", JDMobileConfig.getInstance().getConfig("JDUniformRecommend", "TNCardRefactor", "refactorFeedPage", "0"));
    }

    @JvmStatic
    public static final boolean enableFlatten() {
        return Intrinsics.areEqual("1", JDMobileConfig.getInstance().getConfig("JDUniformRecommend", "coreLibTnFlatten", "coreLibTnFlatten", "1"));
    }

    @JvmStatic
    public static final boolean enableMsgPack() {
        return Intrinsics.areEqual("1", JDMobileConfig.getInstance().getConfig("JDUniformRecommend", "coreLibTnMsgPack", "coreLibTnMsgPack", "1"));
    }

    @JvmStatic
    public static final boolean useFeedRenderPostAtFrontOfQueue() {
        return Intrinsics.areEqual("1", JDMobileConfig.getInstance().getConfig("JDUniformRecommend", "feedRenderPostV16050", "feedRenderPostV16050", "0"));
    }

    public final boolean isMiniProductUseBundleIdOn(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.areEqual("1", JDMobileConfig.getInstance().getConfig("JDSearch", key, key));
    }
}
