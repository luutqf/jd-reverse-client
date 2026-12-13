package com.jingdong.common.utils.mta.base;

import android.content.Context;
import com.jingdong.amon.router.annotation.AnnoConst;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/mta/base/JdPersonalMtaInterface.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface JdPersonalMtaInterface {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void clickMta(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam);

    void clickMtaExtMap(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam, @Nullable HashMap<String, String> ext);

    void exposureMta(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam);

    void exposureMtaExtMap(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam, @Nullable HashMap<String, String> ext);

    void sendSysData(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam, @Nullable HashMap<String, String> ext);
}
