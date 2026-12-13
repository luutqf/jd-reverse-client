package com.jingdong.common.utils.personal.platform;

import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/IPersonalPlatformHttp.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IPersonalPlatformHttp {
    @Nullable
    HttpSetting getHttpSetting();

    @Nullable
    /* JADX INFO: renamed from: getMenuStaticSource */
    String getMenuStaticSourceConfig();
}
