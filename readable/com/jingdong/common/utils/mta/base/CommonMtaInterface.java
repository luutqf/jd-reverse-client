package com.jingdong.common.utils.mta.base;

import androidx.fragment.app.Fragment;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.entity.personal.LibMtaEntity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/mta/base/CommonMtaInterface.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface CommonMtaInterface {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void addExposureEntity(@Nullable String refId, @Nullable LibMtaEntity mtaEntity);

    void addJsonParam(@Nullable String refId, @Nullable String jsonParam);

    void attachLifecycleOwner(@NotNull String key, @Nullable Fragment target, @NotNull String pageId, boolean supportFlowMap);

    void attachLifecycleOwner(@NotNull String key, @Nullable BaseActivity activity, @NotNull String pageId, boolean supportFlowMap);

    void doMta();

    void release(@NotNull String key);
}
