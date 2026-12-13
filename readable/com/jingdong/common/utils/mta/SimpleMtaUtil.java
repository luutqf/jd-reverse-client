package com.jingdong.common.utils.mta;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.common.abmta.ABMtaUtils;
import com.jingdong.common.entity.personal.LibMtaEntity;
import com.jingdong.common.utils.ABTestUtils;
import com.jingdong.common.utils.PersonalSwitchManager;
import com.jingdong.common.utils.mta.controller.ExposeOnlyOnceController;
import com.jingdong.common.utils.mta.imp.AbstractMtaUtil;
import com.jingdong.jdma.minterface.SysInterfaceParam;
import com.jingdong.jdsdk.constant.CartConstant;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.sdk.jdcrashreport.JdCrashReport;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/mta/SimpleMtaUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（22 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>checkEmpty</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>clickWithABTest</code></td><td>6</td></tr>
 * <tr><td>4</td><td>public</td><td><code>clickWithExtMap</code></td><td>2</td></tr>
 * <tr><td>5</td><td>private</td><td><code>copy</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>exposeOnlyOnceMtaWithFlowMap</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>exposeOnlyOnceNoRefNoBackWithJsonParam</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>exposeOnlyOnceNoRefreshWithJsonParam</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>exposeOnlyOnceReset</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>exposeOnlyOnceResetNoRef</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>exposeOnlyOnceResetNoRefNoBack</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>exposeOnlyOnceWithJsonParam</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>exposeWithABTest</code></td><td>6</td></tr>
 * <tr><td>14</td><td>public</td><td><code>exposeWithExtMap</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>exposureMtaWithFlowMap</code></td><td>2</td></tr>
 * <tr><td>16</td><td>private</td><td><code>getMtaMap</code></td><td>0</td></tr>
 * <tr><td>17</td><td>private</td><td><code>handleDoMta</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>sendSysData</code></td><td>6</td></tr>
 * <tr><td>19</td><td>public</td><td><code>sendSysMtaData</code></td><td>3</td></tr>
 * <tr><td>20</td><td>public</td><td><code>addExposureEntity</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>addJsonParam</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>doMta</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class SimpleMtaUtil extends AbstractMtaUtil {

    @NotNull
    private static final String DEFAULT_PAGE_NAME = "JDPersonalFragment";

    @NotNull
    public static final SimpleMtaUtil INSTANCE = new SimpleMtaUtil();

    /* JADX INFO: renamed from: mtaMap$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy mtaMap = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.mta.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SimpleMtaUtil.mtaMap_delegate$lambda$0();
        }
    });

    private SimpleMtaUtil() {
    }

    private final LibMtaEntity checkEmpty(LibMtaEntity mtaEntity) {
        return copy(mtaEntity);
    }

    @JvmStatic
    public static final void clickWithABTest(@Nullable Context context, @Nullable LibMtaEntity mtaEntity, @Nullable HashMap<String, String> abTest, @Nullable HashMap<String, String> ext) {
        String name;
        if (context == null || mtaEntity == null) {
            return;
        }
        SimpleMtaUtil simpleMtaUtil = INSTANCE;
        LibMtaEntity libMtaEntityCheckEmpty = simpleMtaUtil.checkEmpty(mtaEntity);
        if (context instanceof Activity) {
            name = context.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        } else {
            name = "JDPersonalFragment";
        }
        String text = name;
        try {
            if (PersonalSwitchManager.personalAbTestSPMDegrade()) {
                ABMtaUtils.sendClickDataWithExt(context, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventId : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventParam : null, "", libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageId : null, text, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageParam : null, "", libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.getCliParamCompat() : null, ext, abTest);
            } else {
                simpleMtaUtil.clickMtaWithSPM(context, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventId : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageId : null, text, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageParam : null, ABMtaUtils.joinJsonParamsWithAbTest(libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.getCliParamCompat() : null, abTest), libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.extendParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.spmId : null);
            }
            simpleMtaUtil.logMtaWithId(libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventId : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageId : null, text, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.getCliParamCompat() : null, true, abTest);
        } catch (Exception error11) {
            JdCrashReport.postCaughtException(new IllegalArgumentException("AbstractMtaUtil mtaWithABTest get error: " + error11));
        }
    }

    public static /* synthetic */ void clickWithABTest$default(Context context, LibMtaEntity libMtaEntity, HashMap map, HashMap map2, int index, Object obj) {
        if ((index & 8) != 0) {
            map2 = null;
        }
        clickWithABTest(context, libMtaEntity, map, map2);
    }

    @JvmStatic
    public static final void clickWithExtMap(@Nullable Context context, @Nullable LibMtaEntity mtaEntity) {
        String name;
        if (context == null || mtaEntity == null) {
            return;
        }
        SimpleMtaUtil simpleMtaUtil = INSTANCE;
        LibMtaEntity libMtaEntityCheckEmpty = simpleMtaUtil.checkEmpty(mtaEntity);
        if (context instanceof Activity) {
            name = context.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        } else {
            name = "JDPersonalFragment";
        }
        simpleMtaUtil.clickMtaWithSPM(context, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventId : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageId : null, name, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.getCliParamCompat() : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.extendParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.spmId : null);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:127:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:147:0x010b  */
    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:161:0x0124  */
    /* JADX WARN: Code duplicated, block: B:175:0x013d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0156  */
    /* JADX WARN: Code duplicated, block: B:29:0x0039  */
    /* JADX WARN: Code duplicated, block: B:43:0x0052  */
    /* JADX WARN: Code duplicated, block: B:57:0x006b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0084  */
    /* JADX WARN: Code duplicated, block: B:85:0x009d  */
    /* JADX WARN: Code duplicated, block: B:99:0x00b6  */
    private final LibMtaEntity copy(LibMtaEntity templateEntity) {
        String text;
        String text2;
        String text3;
        String text4;
        String text5;
        String text6;
        String text7;
        String text8;
        String text9;
        View view;
        String text10;
        String text11;
        String text12;
        String text13;
        String text14;
        LibMtaEntity libMtaEntity = new LibMtaEntity();
        String text15 = "";
        if (templateEntity == null || (text = templateEntity.eventId) == null) {
            text = "";
        } else {
            if (text.length() == 0) {
                text = null;
            }
            if (text == null) {
                text = "";
            }
        }
        libMtaEntity.eventId = text;
        if (templateEntity == null || (text2 = templateEntity.eventParam) == null) {
            text2 = "";
        } else {
            if (text2.length() == 0) {
                text2 = null;
            }
            if (text2 == null) {
                text2 = "";
            }
        }
        libMtaEntity.eventParam = text2;
        if (templateEntity == null || (text3 = templateEntity.pageId) == null) {
            text3 = "";
        } else {
            if (text3.length() == 0) {
                text3 = null;
            }
            if (text3 == null) {
                text3 = "";
            }
        }
        libMtaEntity.pageId = text3;
        if (templateEntity == null || (text4 = templateEntity.pageParam) == null) {
            text4 = "";
        } else {
            if (text4.length() == 0) {
                text4 = null;
            }
            if (text4 == null) {
                text4 = "";
            }
        }
        libMtaEntity.pageParam = text4;
        if (templateEntity == null || (text5 = templateEntity.jsonParam) == null) {
            text5 = "";
        } else {
            if (text5.length() == 0) {
                text5 = null;
            }
            if (text5 == null) {
                text5 = "";
            }
        }
        libMtaEntity.jsonParam = text5;
        if (templateEntity == null || (text6 = templateEntity.cliParam) == null) {
            text6 = "";
        } else {
            if (text6.length() == 0) {
                text6 = null;
            }
            if (text6 == null) {
                text6 = "";
            }
        }
        libMtaEntity.cliParam = text6;
        if (templateEntity == null || (text7 = templateEntity.expParam) == null) {
            text7 = "";
        } else {
            if (text7.length() == 0) {
                text7 = null;
            }
            if (text7 == null) {
                text7 = "";
            }
        }
        libMtaEntity.expParam = text7;
        if (templateEntity == null || (text8 = templateEntity.spmId) == null) {
            text8 = "";
        } else {
            if (text8.length() == 0) {
                text8 = null;
            }
            if (text8 == null) {
                text8 = "";
            }
        }
        libMtaEntity.spmId = text8;
        if (templateEntity == null || (text9 = templateEntity.flowMapPageKey) == null) {
            text9 = "";
        } else {
            if (text9.length() == 0) {
                text9 = null;
            }
            if (text9 == null) {
                text9 = "";
            }
        }
        libMtaEntity.flowMapPageKey = text9;
        if (templateEntity == null || (view = templateEntity.flowMapView) == null) {
            view = null;
        }
        libMtaEntity.flowMapView = view;
        if (templateEntity == null || (text10 = templateEntity.flowMapFloorId) == null) {
            text10 = "";
        } else {
            if (text10.length() == 0) {
                text10 = null;
            }
            if (text10 == null) {
                text10 = "";
            }
        }
        libMtaEntity.flowMapFloorId = text10;
        if (templateEntity == null || (text11 = templateEntity.flowMapExtFloorId) == null) {
            text11 = "";
        } else {
            if (text11.length() == 0) {
                text11 = null;
            }
            if (text11 == null) {
                text11 = "";
            }
        }
        libMtaEntity.flowMapExtFloorId = text11;
        if (templateEntity == null || (text12 = templateEntity.flowMapPositionId) == null) {
            text12 = "";
        } else {
            if (text12.length() == 0) {
                text12 = null;
            }
            if (text12 == null) {
                text12 = "";
            }
        }
        libMtaEntity.flowMapPositionId = text12;
        if (templateEntity == null || (text13 = templateEntity.flowMapMaterialId) == null) {
            text13 = "";
        } else {
            if (text13.length() == 0) {
                text13 = null;
            }
            if (text13 == null) {
                text13 = "";
            }
        }
        libMtaEntity.flowMapMaterialId = text13;
        if (templateEntity != null && (text14 = templateEntity.flowMapMaterialName) != null) {
            String text16 = text14.length() == 0 ? null : text14;
            if (text16 != null) {
                text15 = text16;
            }
        }
        libMtaEntity.flowMapMaterialName = text15;
        libMtaEntity.flowMapViewHolderPos = templateEntity != null ? templateEntity.flowMapViewHolderPos : -1;
        return libMtaEntity;
    }

    @JvmStatic
    public static final void exposeOnlyOnceMtaWithFlowMap(@Nullable Context context, @Nullable LibMtaEntity mtaEntity, @Nullable String expoId) {
        if (ExposeOnlyOnceController.INSTANCE.addExposeId(expoId)) {
            exposureMtaWithFlowMap(context, mtaEntity);
        }
    }

    @JvmStatic
    public static final void exposeOnlyOnceNoRefNoBackWithJsonParam(@Nullable Context context, @Nullable LibMtaEntity entity, @Nullable String expoId) {
        if (ExposeOnlyOnceController.INSTANCE.addNoRefNoBackExposedId(expoId)) {
            exposeWithExtMap(context, entity);
        }
    }

    @JvmStatic
    public static final void exposeOnlyOnceNoRefreshWithJsonParam(@Nullable Context context, @Nullable LibMtaEntity entity, @Nullable String expoId) {
        if (ExposeOnlyOnceController.INSTANCE.addNoRefExposedId(expoId)) {
            exposeWithExtMap(context, entity);
        }
    }

    @JvmStatic
    public static final void exposeOnlyOnceReset() {
        ExposeOnlyOnceController.INSTANCE.reset();
    }

    @JvmStatic
    public static final void exposeOnlyOnceResetNoRef() {
        ExposeOnlyOnceController.INSTANCE.resetNoRef();
    }

    @JvmStatic
    public static final void exposeOnlyOnceResetNoRefNoBack() {
        ExposeOnlyOnceController.INSTANCE.resetNoRefNoBack();
    }

    @JvmStatic
    public static final void exposeOnlyOnceWithJsonParam(@Nullable Context context, @Nullable LibMtaEntity entity, @Nullable String expoId) {
        if (ExposeOnlyOnceController.INSTANCE.addExposeId(expoId)) {
            exposeWithExtMap(context, entity);
        }
    }

    @JvmStatic
    public static final void exposeWithABTest(@Nullable Context context, @Nullable LibMtaEntity mtaEntity, @Nullable HashMap<String, String> abTest, @Nullable HashMap<String, String> ext) {
        String name;
        String expParamCompat;
        if (context == null || mtaEntity == null) {
            return;
        }
        SimpleMtaUtil simpleMtaUtil = INSTANCE;
        LibMtaEntity libMtaEntityCheckEmpty = simpleMtaUtil.checkEmpty(mtaEntity);
        if (context instanceof Activity) {
            name = context.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        } else {
            name = "JDPersonalFragment";
        }
        String text = name;
        if (libMtaEntityCheckEmpty != null) {
            try {
                expParamCompat = libMtaEntityCheckEmpty.getExpParamCompat();
            } catch (Exception error11) {
                JdCrashReport.postCaughtException(new IllegalArgumentException("AbstractMtaUtil exposureJsonParamWithABTest get error: " + error11));
                return;
            }
        } else {
            expParamCompat = null;
        }
        AbstractMtaUtil.exposureMtaWithSPM$default(simpleMtaUtil, context, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventId : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageId : null, text, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageParam : null, ABMtaUtils.joinJsonParamsWithAbTest(expParamCompat, abTest), libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.extendParam : null, null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.spmId : null, 256, null);
    }

    public static /* synthetic */ void exposeWithABTest$default(Context context, LibMtaEntity libMtaEntity, HashMap map, HashMap map2, int index, Object obj) {
        if ((index & 8) != 0) {
            map2 = null;
        }
        exposeWithABTest(context, libMtaEntity, map, map2);
    }

    @JvmStatic
    public static final void exposeWithExtMap(@Nullable Context context, @Nullable LibMtaEntity mtaEntity) {
        String name;
        if (context == null || mtaEntity == null) {
            return;
        }
        SimpleMtaUtil simpleMtaUtil = INSTANCE;
        LibMtaEntity libMtaEntityCheckEmpty = simpleMtaUtil.checkEmpty(mtaEntity);
        if (context instanceof Activity) {
            name = context.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        } else {
            name = "JDPersonalFragment";
        }
        AbstractMtaUtil.exposureMtaWithSPM$default(simpleMtaUtil, context, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventId : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageId : null, name, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.getExpParamCompat() : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.extendParam : null, null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.spmId : null, 256, null);
    }

    @JvmStatic
    public static final void exposureMtaWithFlowMap(@Nullable Context context, @Nullable LibMtaEntity mtaEntity) {
        String name;
        if (context == null || mtaEntity == null) {
            return;
        }
        SimpleMtaUtil simpleMtaUtil = INSTANCE;
        LibMtaEntity libMtaEntityCheckEmpty = simpleMtaUtil.checkEmpty(mtaEntity);
        if (context instanceof Activity) {
            name = context.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        } else {
            name = "JDPersonalFragment";
        }
        simpleMtaUtil.exposureMtaFlowMap(context, libMtaEntityCheckEmpty.eventId, libMtaEntityCheckEmpty.eventParam, libMtaEntityCheckEmpty.pageId, name, libMtaEntityCheckEmpty.pageParam, libMtaEntityCheckEmpty.getExpParamCompat(), libMtaEntityCheckEmpty.flowMapPageKey, libMtaEntityCheckEmpty.flowMapView, libMtaEntityCheckEmpty.flowMapFloorId, libMtaEntityCheckEmpty.flowMapExtFloorId, libMtaEntityCheckEmpty.flowMapPositionId, libMtaEntityCheckEmpty.flowMapMaterialId, libMtaEntityCheckEmpty.flowMapMaterialName, libMtaEntityCheckEmpty.flowMapViewHolderPos, libMtaEntityCheckEmpty.spmId);
    }

    private final HashMap<String, Pair<LibMtaEntity, LinkedHashSet<String>>> getMtaMap() {
        return (HashMap) mtaMap.getValue();
    }

    private final void handleDoMta() {
        LibMtaEntity first;
        for (Map.Entry<String, Pair<LibMtaEntity, LinkedHashSet<String>>> entry : getMtaMap().entrySet()) {
            entry.getKey();
            Pair<LibMtaEntity, LinkedHashSet<String>> value = entry.getValue();
            if (value != null && (first = value.getFirst()) != null) {
                LinkedHashSet<String> second = value.getSecond();
                if (second != null) {
                    if (second.size() == 0) {
                        second = null;
                    }
                    if (second != null) {
                        first.jsonParam = CollectionsKt.joinToString$default(second, ",", TNConstants.LEFT_SQUARE_BRACKET, "]", 0, null, null, 56, null);
                        first.expParam = null;
                        second.clear();
                    }
                }
                exposeWithExtMap(INSTANCE.getContext(), value.getFirst());
            }
        }
        getMtaMap().clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap mtaMap_delegate$lambda$0() {
        return new HashMap();
    }

    @JvmStatic
    public static final void sendSysData(@Nullable Context context, @Nullable LibMtaEntity mtaEntity, @Nullable HashMap<String, String> abTest, @Nullable HashMap<String, String> ext) {
        String name;
        String text;
        if (context == null || mtaEntity == null) {
            return;
        }
        SimpleMtaUtil simpleMtaUtil = INSTANCE;
        LibMtaEntity libMtaEntityCheckEmpty = simpleMtaUtil.checkEmpty(mtaEntity);
        if (context instanceof Activity) {
            name = context.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        } else {
            name = "JDPersonalFragment";
        }
        String text2 = name;
        if (libMtaEntityCheckEmpty != null) {
            try {
                text = libMtaEntityCheckEmpty.eventId;
            } catch (Exception error11) {
                JdCrashReport.postCaughtException(new IllegalArgumentException("AbstractMtaUtil sendSysData get error: " + error11));
                return;
            }
        } else {
            text = null;
        }
        simpleMtaUtil.sendSysData(context, text, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.eventParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageId : null, text2, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.pageParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.jsonParam : null, libMtaEntityCheckEmpty != null ? libMtaEntityCheckEmpty.extendParam : null);
    }

    public static /* synthetic */ void sendSysData$default(Context context, LibMtaEntity libMtaEntity, HashMap map, HashMap map2, int index, Object obj) {
        if ((index & 8) != 0) {
            map2 = null;
        }
        sendSysData(context, libMtaEntity, map, map2);
    }

    @JvmStatic
    public static final void sendSysMtaData(@Nullable Context context, @Nullable String pageName, @Nullable LibMtaEntity mtaEntity) {
        try {
            SysInterfaceParam sysInterfaceParam = new SysInterfaceParam();
            sysInterfaceParam.eventId = mtaEntity != null ? mtaEntity.eventId : null;
            sysInterfaceParam.eventParam = mtaEntity != null ? mtaEntity.eventParam : null;
            sysInterfaceParam.page_id = mtaEntity != null ? mtaEntity.pageId : null;
            sysInterfaceParam.page_name = pageName;
            sysInterfaceParam.page_param = mtaEntity != null ? mtaEntity.pageParam : null;
            sysInterfaceParam.jsonParam = mtaEntity != null ? mtaEntity.jsonParam : null;
            JDMtaUtils.sendSysData(context, sysInterfaceParam, null);
        } catch (Throwable error2) {
            INSTANCE.logThrowableExp(error2);
        }
    }

    @Override // com.jingdong.common.utils.mta.base.CommonMtaInterface
    public void addExposureEntity(@Nullable String refId, @Nullable LibMtaEntity mtaEntity) {
        HashMap<String, Pair<LibMtaEntity, LinkedHashSet<String>>> mtaMap2 = getMtaMap();
        if (mtaMap2.containsKey(refId)) {
            mtaMap2 = null;
        }
        if (mtaMap2 != null) {
            INSTANCE.getMtaMap().put(refId, new Pair<>(mtaEntity, new LinkedHashSet()));
        }
    }

    @Override // com.jingdong.common.utils.mta.base.CommonMtaInterface
    public void addJsonParam(@Nullable String refId, @Nullable String jsonParam) {
        LinkedHashSet<String> second;
        Pair<LibMtaEntity, LinkedHashSet<String>> pair = getMtaMap().get(refId);
        if (pair == null || (second = pair.getSecond()) == null) {
            return;
        }
        second.add(jsonParam);
    }

    @Override // com.jingdong.common.utils.mta.base.CommonMtaInterface
    public void doMta() {
        handleDoMta();
    }
}
