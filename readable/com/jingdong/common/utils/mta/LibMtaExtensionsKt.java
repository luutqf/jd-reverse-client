package com.jingdong.common.utils.mta;

import android.content.Context;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.common.entity.personal.LibMtaEntity;
import com.jingdong.common.utils.ABTestUtils;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/mta/LibMtaExtensionsKt.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>clickWithABTest</code></td><td>4</td></tr>
 * <tr><td>2</td><td>public</td><td><code>clickWithExtMap</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>exposeOnlyOnce</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>exposeOnlyOnceMtaWithFlowMap</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>exposeOnlyOnceNoRefNoBackWithJsonParam</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>exposeOnlyOnceNoRefreshWithJsonParam</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>exposeWithABTest</code></td><td>4</td></tr>
 * <tr><td>8</td><td>public</td><td><code>exposeWithExtMap</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>exposureMtaWithFlowMap</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class LibMtaExtensionsKt {
    public static final void clickWithABTest(@Nullable LibMtaEntity libMtaEntity, @Nullable Context context, @Nullable HashMap<String, String> map) {
        if (libMtaEntity == null || context == null) {
            return;
        }
        SimpleMtaUtil.clickWithABTest$default(context, libMtaEntity, map, null, 8, null);
    }

    public static final void clickWithExtMap(@Nullable LibMtaEntity libMtaEntity, @Nullable Context context) {
        SimpleMtaUtil.clickWithExtMap(context, libMtaEntity);
    }

    public static final void exposeOnlyOnce(@Nullable LibMtaEntity libMtaEntity, @Nullable Context context, @Nullable String text) {
        if (libMtaEntity == null || context == null) {
            return;
        }
        SimpleMtaUtil.exposeOnlyOnceWithJsonParam(context, libMtaEntity, text);
    }

    public static final void exposeOnlyOnceMtaWithFlowMap(@Nullable LibMtaEntity libMtaEntity, @Nullable Context context, @Nullable String text) {
        if (libMtaEntity == null || context == null) {
            return;
        }
        SimpleMtaUtil.exposeOnlyOnceMtaWithFlowMap(context, libMtaEntity, text);
    }

    public static final void exposeOnlyOnceNoRefNoBackWithJsonParam(@Nullable LibMtaEntity libMtaEntity, @Nullable Context context, @Nullable String text) {
        if (libMtaEntity == null || context == null) {
            return;
        }
        SimpleMtaUtil.exposeOnlyOnceNoRefNoBackWithJsonParam(context, libMtaEntity, text);
    }

    public static final void exposeOnlyOnceNoRefreshWithJsonParam(@Nullable LibMtaEntity libMtaEntity, @Nullable Context context, @Nullable String text) {
        if (libMtaEntity == null || context == null) {
            return;
        }
        SimpleMtaUtil.exposeOnlyOnceNoRefreshWithJsonParam(context, libMtaEntity, text);
    }

    public static final void exposeWithABTest(@Nullable LibMtaEntity libMtaEntity, @Nullable Context context, @Nullable HashMap<String, String> map) {
        if (libMtaEntity == null || context == null) {
            return;
        }
        SimpleMtaUtil.exposeWithABTest$default(context, libMtaEntity, map, null, 8, null);
    }

    public static final void exposeWithExtMap(@Nullable LibMtaEntity libMtaEntity, @Nullable Context context) {
        SimpleMtaUtil.exposeWithExtMap(context, libMtaEntity);
    }

    public static final void exposureMtaWithFlowMap(@Nullable LibMtaEntity libMtaEntity, @Nullable Context context) {
        if (libMtaEntity == null || context == null) {
            return;
        }
        SimpleMtaUtil.exposureMtaWithFlowMap(context, libMtaEntity);
    }
}
