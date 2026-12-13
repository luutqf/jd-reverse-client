package com.jingdong.common.utils.mta;

import android.content.Context;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.common.entity.personal.LibMtaEntity;
import com.jingdong.common.recommend.RecommendMtaUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/mta/MtaReportHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>floorMtaReport</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>dialogMtaReport</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class MtaReportHelper {

    @NotNull
    public static final MtaReportHelper INSTANCE = new MtaReportHelper();

    private MtaReportHelper() {
    }

    public static /* synthetic */ void dialogMtaReport$default(MtaReportHelper mtaReportHelper, Context context, String text, String text2, Boolean bool, int index, Object obj) {
        if ((index & 8) != 0) {
            bool = Boolean.FALSE;
        }
        mtaReportHelper.dialogMtaReport(context, text, text2, bool);
    }

    @JvmStatic
    public static final void floorMtaReport(@Nullable Context context, @Nullable String eventId) {
        if (context == null || eventId == null) {
            return;
        }
        try {
            LibMtaEntity libMtaEntity = new LibMtaEntity();
            libMtaEntity.eventId = eventId;
            libMtaEntity.pageId = RecommendMtaUtils.MyJD_PageId;
            SimpleMtaUtil.sendSysData(context, libMtaEntity, null, null);
        } catch (Throwable unused) {
        }
    }

    public final void dialogMtaReport(@Nullable Context context, @Nullable String eventId, @Nullable String jsonParam, @Nullable Boolean needPlatForm) {
        if (context == null || eventId == null || jsonParam == null) {
            return;
        }
        try {
            JSONObject json2 = new JSONObject(jsonParam);
            if (Intrinsics.areEqual(needPlatForm, Boolean.TRUE)) {
                json2.put("platform", "android");
            }
            LibMtaEntity libMtaEntity = new LibMtaEntity();
            libMtaEntity.eventId = eventId;
            libMtaEntity.pageId = RecommendMtaUtils.MyJD_PageId;
            libMtaEntity.jsonParam = json2.toString();
            SimpleMtaUtil.sendSysData(context, libMtaEntity, null, null);
        } catch (Throwable unused) {
        }
    }
}
