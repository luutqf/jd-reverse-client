package com.jingdong.common.utils.mta.imp;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.entity.personal.PersonalConstants;
import com.jingdong.common.utils.PersonalSwitchManager;
import com.jingdong.common.utils.mta.base.CommonMtaInterface;
import com.jingdong.common.utils.mta.base.JdPersonalMtaInterface;
import com.jingdong.common.utils.mta.base.MtaLifecycleObserver;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdma.minterface.ClickInterfaceParam;
import com.jingdong.jdma.minterface.ExposureInterfaceParam;
import com.jingdong.jdma.minterface.MtaViewParam;
import com.jingdong.jdma.widget.MtaPopUtil;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.jdsdk.network.toolbox.HttpConstant;
import com.jingdong.sdk.oklog.OKLog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/mta/imp/AbstractMtaUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MTA_TAG`、`TAG`。
 *
 * <h3>成员方法（26 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>checkTopActivity</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>flowMapEnable</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onCreate</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onPause</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onResume</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onStop</code></td><td>0</td></tr>
 * <tr><td>8</td><td>private</td><td><code>getLifecycleOwners</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>getMtaPopUtilHelper</code></td><td>0</td></tr>
 * <tr><td>10</td><td>private</td><td><code>logException</code></td><td>1</td></tr>
 * <tr><td>11</td><td>private</td><td><code>logMtaWithFlowMap</code></td><td>14</td></tr>
 * <tr><td>12</td><td>private</td><td><code>registerLifecycleObserver</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>attachLifecycleOwner</code></td><td>4</td></tr>
 * <tr><td>14</td><td>public</td><td><code>clickMta</code></td><td>7</td></tr>
 * <tr><td>15</td><td>public</td><td><code>clickMtaExtMap</code></td><td>9</td></tr>
 * <tr><td>16</td><td>public</td><td><code>clickMtaWithSPM</code></td><td>10</td></tr>
 * <tr><td>17</td><td>public</td><td><code>exposureMta</code></td><td>7</td></tr>
 * <tr><td>18</td><td>public</td><td><code>exposureMtaExtMap</code></td><td>9</td></tr>
 * <tr><td>19</td><td>public</td><td><code>exposureMtaFlowMap</code></td><td>16</td></tr>
 * <tr><td>20</td><td>public</td><td><code>exposureMtaWithSPM</code></td><td>11</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getContext</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>logMtaWithId</code></td><td>9</td></tr>
 * <tr><td>23</td><td>protected</td><td><code>logThrowableExp</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>release</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>sendSysData</code></td><td>9</td></tr>
 * <tr><td>26</td><td>public</td><td><code>attachLifecycleOwner</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class AbstractMtaUtil implements JdPersonalMtaInterface, MtaLifecycleObserver, CommonMtaInterface {

    @NotNull
    private static final String FLOW_MAP_MTA_TAG = "FlowMapMta";

    @NotNull
    public static final String MTA_TAG = "MtaEntity";

    @NotNull
    public static final String TAG = "AbstractMtaUtil";

    @Nullable
    private Context context;

    /* JADX INFO: renamed from: lifecycleOwners$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lifecycleOwners = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.mta.imp.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractMtaUtil.lifecycleOwners_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: mtaPopUtilHelper$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mtaPopUtilHelper = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.mta.imp.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractMtaUtil.mtaPopUtilHelper_delegate$lambda$0();
        }
    });

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\r\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/jingdong/common/utils/mta/imp/AbstractMtaUtil$MtaPopUtilHelper;", "Lcom/jingdong/common/utils/mta/base/MtaLifecycleObserver;", "key", "", "target", "Landroid/app/Activity;", "pageId", "supportFlowMap", "", "<init>", "(Lcom/jingdong/common/utils/mta/imp/AbstractMtaUtil;Ljava/lang/String;Landroid/app/Activity;Ljava/lang/String;Z)V", "mtaPopUtil", "Lcom/jingdong/jdma/widget/MtaPopUtil;", "onCreate", "", "onResume", "onPause", "onStop", "checkTopActivity", "from", "flowMapEnable", "()Ljava/lang/Boolean;", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAbstractMtaUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractMtaUtil.kt\ncom/jingdong/common/utils/mta/imp/AbstractMtaUtil$MtaPopUtilHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,508:1\n1#2:509\n*E\n"})
    public final class MtaPopUtilHelper implements MtaLifecycleObserver {

        @NotNull
        private final String key;

        @Nullable
        private MtaPopUtil mtaPopUtil;

        @NotNull
        private final String pageId;
        private final boolean supportFlowMap;

        @Nullable
        private final Activity target;
        final /* synthetic */ AbstractMtaUtil this$0;

        public MtaPopUtilHelper(@NotNull AbstractMtaUtil abstractMtaUtil, @Nullable String key, @NotNull Activity activity, String pageId, boolean flag) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(pageId, "pageId");
            this.this$0 = abstractMtaUtil;
            this.key = key;
            this.target = activity;
            this.pageId = pageId;
            this.supportFlowMap = flag;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
        
            r0 = r0.getClassName();
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final boolean checkTopActivity(java.lang.String r6) {
            /*
                r5 = this;
                android.app.Activity r0 = r5.target
                r1 = 0
                if (r0 == 0) goto Lc
                java.lang.String r2 = "activity"
                java.lang.Object r0 = r0.getSystemService(r2)
                goto Ld
            Lc:
                r0 = r1
            Ld:
                boolean r2 = r0 instanceof android.app.ActivityManager
                if (r2 == 0) goto L14
                android.app.ActivityManager r0 = (android.app.ActivityManager) r0
                goto L15
            L14:
                r0 = r1
            L15:
                if (r0 == 0) goto L59
                int r2 = android.os.Build.VERSION.SDK_INT
                r3 = 23
                r4 = 0
                if (r2 < r3) goto L3f
                java.util.List r0 = r0.getAppTasks()
                if (r0 == 0) goto L3d
                java.lang.Object r0 = r0.get(r4)
                android.app.ActivityManager$AppTask r0 = (android.app.ActivityManager.AppTask) r0
                if (r0 == 0) goto L3d
                android.app.ActivityManager$RecentTaskInfo r0 = r0.getTaskInfo()
                if (r0 == 0) goto L3d
                android.content.ComponentName r0 = y3.b.a(r0)
                if (r0 == 0) goto L3d
            L38:
                java.lang.String r0 = r0.getClassName()
                goto L55
            L3d:
                r0 = r1
                goto L55
            L3f:
                r2 = 1
                java.util.List r0 = com.jingdong.sdk.baseinfo.BaseInfo.getRunningTasksWithAOP(r0, r2)
                if (r0 == 0) goto L3d
                java.lang.Object r0 = r0.get(r4)
                android.app.ActivityManager$RunningTaskInfo r0 = (android.app.ActivityManager.RunningTaskInfo) r0
                if (r0 == 0) goto L3d
                android.content.ComponentName r0 = y3.c.a(r0)
                if (r0 == 0) goto L3d
                goto L38
            L55:
                if (r0 != 0) goto L58
                goto L59
            L58:
                r1 = r0
            L59:
                android.app.Activity r0 = r5.target
                if (r0 == 0) goto L66
                java.lang.Class r0 = r0.getClass()
                java.lang.String r0 = r0.getName()
                goto L68
            L66:
                java.lang.String r0 = "null"
            L68:
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                boolean r3 = com.jingdong.sdk.oklog.OKLog.I
                if (r3 == 0) goto L9e
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "checkTopActivity from:"
                r3.append(r4)
                r3.append(r6)
                java.lang.String r6 = " target:"
                r3.append(r6)
                r3.append(r0)
                java.lang.String r6 = " topActivityClassName:"
                r3.append(r6)
                r3.append(r1)
                java.lang.String r6 = " result:"
                r3.append(r6)
                r3.append(r2)
                java.lang.String r6 = r3.toString()
                java.lang.String r0 = "FlowMapMta"
                com.jingdong.sdk.oklog.OKLog.i(r0, r6)
            L9e:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jingdong.common.utils.mta.imp.AbstractMtaUtil.MtaPopUtilHelper.checkTopActivity(java.lang.String):boolean");
        }

        @Nullable
        public final Boolean flowMapEnable() {
            Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "flowMapReportDegradeV1328");
            if (((Intrinsics.areEqual(configs != null ? configs.get("flowMapReportDegradeV1328") : null, "1") || !MtaPopUtil.isFlowMapEnable) ? null : this) != null) {
                return Boolean.TRUE;
            }
            return null;
        }

        @Override // com.jingdong.common.utils.mta.base.MtaLifecycleObserver
        public void onCreate() {
            if (this.supportFlowMap && flowMapEnable() != null && checkTopActivity("onCreate") && this.mtaPopUtil == null) {
                this.mtaPopUtil = new MtaPopUtil(this.target, this.pageId);
                if (OKLog.D) {
                    String text = this.key;
                    String text2 = this.pageId;
                    Activity activity = this.target;
                    OKLog.d(AbstractMtaUtil.FLOW_MAP_MTA_TAG, "流量地图 onCreate key:" + text + " pageId:" + text2 + " target:" + (activity != null ? activity.getClass().getSimpleName() : TNConstants.NULL_VALUE));
                }
            }
        }

        @Override // com.jingdong.common.utils.mta.base.MtaLifecycleObserver
        public void onPause() {
            if (OKLog.D) {
                String text = this.key;
                String text2 = this.pageId;
                Activity activity = this.target;
                OKLog.d(AbstractMtaUtil.FLOW_MAP_MTA_TAG, "流量地图 onPause key:" + text + " pageId:" + text2 + " target:" + (activity != null ? activity.getClass().getSimpleName() : TNConstants.NULL_VALUE));
            }
        }

        @Override // com.jingdong.common.utils.mta.base.MtaLifecycleObserver
        public void onResume() {
            if (this.supportFlowMap && flowMapEnable() != null && checkTopActivity("onResume")) {
                MtaPopUtil mtaPopUtil = this.mtaPopUtil;
                if (mtaPopUtil != null) {
                    mtaPopUtil.onResume();
                }
                if (OKLog.D) {
                    String text = this.key;
                    String text2 = this.pageId;
                    Activity activity = this.target;
                    OKLog.d(AbstractMtaUtil.FLOW_MAP_MTA_TAG, "流量地图 onResume key:" + text + " pageId:" + text2 + " target:" + (activity != null ? activity.getClass().getSimpleName() : TNConstants.NULL_VALUE));
                }
            }
        }

        @Override // com.jingdong.common.utils.mta.base.MtaLifecycleObserver
        public void onStop() {
            if (!this.supportFlowMap || flowMapEnable() == null || checkTopActivity("onStop")) {
                return;
            }
            MtaPopUtil mtaPopUtil = this.mtaPopUtil;
            if (mtaPopUtil != null) {
                mtaPopUtil.onStop();
            }
            if (OKLog.D) {
                String text = this.key;
                String text2 = this.pageId;
                Activity activity = this.target;
                OKLog.d(AbstractMtaUtil.FLOW_MAP_MTA_TAG, "流量地图 onStop key:" + text + " pageId:" + text2 + " target:" + (activity != null ? activity.getClass().getSimpleName() : TNConstants.NULL_VALUE));
            }
        }

        public /* synthetic */ MtaPopUtilHelper(AbstractMtaUtil abstractMtaUtil, String text, Activity activity, String text2, boolean flag, int index, DefaultConstructorMarker defaultConstructorMarker) {
            this(abstractMtaUtil, text, activity, text2, (index & 8) != 0 ? false : flag);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void clickMtaWithSPM$default(AbstractMtaUtil abstractMtaUtil, Context context, String text, String text2, String text3, String text4, String text5, String text6, HashMap map, String text7, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clickMtaWithSPM");
        }
        abstractMtaUtil.clickMtaWithSPM(context, text, text2, text3, text4, text5, text6, (index & 128) != 0 ? null : map, (index & 256) != 0 ? null : text7);
    }

    public static /* synthetic */ void exposureMtaFlowMap$default(AbstractMtaUtil abstractMtaUtil, Context context, String text, String text2, String text3, String text4, String text5, String text6, String text7, View view, String text8, String text9, String text10, String text11, String text12, int index, String text13, int index12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exposureMtaFlowMap");
        }
        abstractMtaUtil.exposureMtaFlowMap(context, text, text2, text3, text4, text5, text6, text7, view, (index12 & 512) != 0 ? "" : text8, (index12 & 1024) != 0 ? "" : text9, (index12 & 2048) != 0 ? "" : text10, (index12 & 4096) != 0 ? "" : text11, (index12 & 8192) != 0 ? "" : text12, (index12 & 16384) != 0 ? -1 : index, (index12 & 32768) != 0 ? null : text13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void exposureMtaWithSPM$default(AbstractMtaUtil abstractMtaUtil, Context context, String text, String text2, String text3, String text4, String text5, String text6, HashMap map, MtaViewParam mtaViewParam, String text7, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exposureMtaWithSPM");
        }
        abstractMtaUtil.exposureMtaWithSPM(context, text, text2, text3, text4, text5, text6, (index & 128) != 0 ? null : map, (index & 256) != 0 ? null : mtaViewParam, (index & 512) != 0 ? null : text7);
    }

    private final HashMap<String, LifecycleOwner> getLifecycleOwners() {
        return (HashMap) this.lifecycleOwners.getValue();
    }

    private final HashMap<String, MtaPopUtilHelper> getMtaPopUtilHelper() {
        return (HashMap) this.mtaPopUtilHelper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap lifecycleOwners_delegate$lambda$0() {
        return new HashMap();
    }

    private final void logException(Exception error11) {
        if (OKLog.D) {
            Log.d(TAG, "Exception : " + error11.getMessage());
        }
    }

    private final void logMtaWithFlowMap(String eventId, String eventParam, String pageId, String pageName, String pageParam, String jsonParam, String flowMapPageKey, View flowMapView, String flowMapFloorId, String flowMapExtFloorId, String flowMapPositionId, String flowMapMaterialId, String flowMapMaterialName, int flowMapViewHolderPos) {
        if (OKLog.D) {
            OKLog.d(FLOW_MAP_MTA_TAG, "流量地图埋点融合上报：flowMapPageKey:" + flowMapPageKey + " eventId:" + eventId + "  eventParam:" + eventParam + " pageId:" + pageId + " pageName:" + pageName + " pageParam:" + pageParam + " jsonParam:" + jsonParam + " flowMapView:" + flowMapView + " flowMapFloorId:" + flowMapFloorId + " flowMapExtFloorId:" + flowMapExtFloorId + " flowMapPositionId:" + flowMapPositionId + " flowMapMaterialId:" + flowMapMaterialId + " flowMapMaterialName:" + flowMapMaterialName + " flowMapViewHolderPos:" + flowMapViewHolderPos);
        }
    }

    static /* synthetic */ void logMtaWithFlowMap$default(AbstractMtaUtil abstractMtaUtil, String text, String text2, String text3, String text4, String text5, String text6, String text7, View view, String text8, String text9, String text10, String text11, String text12, int index, int index12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logMtaWithFlowMap");
        }
        abstractMtaUtil.logMtaWithFlowMap(text, text2, text3, text4, text5, text6, text7, view, (index12 & 256) != 0 ? "" : text8, (index12 & 512) != 0 ? "" : text9, (index12 & 1024) != 0 ? "" : text10, (index12 & 2048) != 0 ? "" : text11, (index12 & 4096) != 0 ? "" : text12, (index12 & 8192) != 0 ? -1 : index);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logMtaWithId$default(AbstractMtaUtil abstractMtaUtil, String text, String text2, String text3, String text4, String text5, String text6, boolean flag, HashMap map, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logMtaWithId");
        }
        abstractMtaUtil.logMtaWithId(text, text2, text3, text4, text5, text6, flag, (index & 128) != 0 ? null : map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap mtaPopUtilHelper_delegate$lambda$0() {
        return new HashMap();
    }

    private final void registerLifecycleObserver(String key) {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = getLifecycleOwners().get(key);
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.addObserver(this);
    }

    @Override // com.jingdong.common.utils.mta.base.CommonMtaInterface
    public void attachLifecycleOwner(@NotNull String key, @Nullable Fragment target, @NotNull String pageId, boolean supportFlowMap) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.context = target != null ? target.getContext() : null;
        getLifecycleOwners().put(key, target != null ? target.getViewLifecycleOwner() : null);
        if (!getMtaPopUtilHelper().containsKey(key)) {
            getMtaPopUtilHelper().put(key, new MtaPopUtilHelper(this, key, target != null ? target.getActivity() : null, pageId, supportFlowMap));
        }
        registerLifecycleObserver(key);
    }

    @Override // com.jingdong.common.utils.mta.base.JdPersonalMtaInterface
    public void clickMta(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam) {
        clickMtaWithSPM$default(this, context, eventId, eventParam, pageId, pageName, pageParam, jsonParam, null, null, BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT, null);
    }

    @Override // com.jingdong.common.utils.mta.base.JdPersonalMtaInterface
    public void clickMtaExtMap(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam, @Nullable HashMap<String, String> ext) {
        clickMtaWithSPM$default(this, context, eventId, eventParam, pageId, pageName, pageParam, jsonParam, ext, null, 256, null);
    }

    public final void clickMtaWithSPM(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam, @Nullable HashMap<String, String> ext, @Nullable String spmId) {
        if (context == null) {
            return;
        }
        try {
            if (PersonalSwitchManager.mtaSPMDegrade()) {
                JDMtaUtils.sendClickDataWithExt(context, eventId, eventParam, "", pageId, pageName, pageParam, "", jsonParam, null);
            } else {
                ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
                clickInterfaceParam.event_id = eventId;
                clickInterfaceParam.event_param = eventParam;
                clickInterfaceParam.page_id = pageId;
                clickInterfaceParam.page_name = pageName;
                clickInterfaceParam.page_param = pageParam;
                clickInterfaceParam.jsonParam = jsonParam;
                clickInterfaceParam.spm = spmId;
                JDMtaUtils.sendSPMClickData(context, clickInterfaceParam, ext);
            }
            logMtaWithId$default(this, eventId, eventParam, pageId, pageName, pageParam, jsonParam, true, null, 128, null);
        } catch (NullPointerException error11) {
            logException(error11);
        } catch (Throwable error2) {
            logThrowableExp(error2);
        }
    }

    @Override // com.jingdong.common.utils.mta.base.JdPersonalMtaInterface
    public void exposureMta(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam) {
        exposureMtaWithSPM$default(this, context, eventId, eventParam, pageId, pageName, pageParam, jsonParam, null, null, null, 896, null);
    }

    @Override // com.jingdong.common.utils.mta.base.JdPersonalMtaInterface
    public void exposureMtaExtMap(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam, @Nullable HashMap<String, String> ext) {
        exposureMtaWithSPM$default(this, context, eventId, eventParam, pageId, pageName, pageParam, jsonParam, ext, null, null, 768, null);
    }

    public final void exposureMtaFlowMap(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam, @Nullable String flowMapPageKey, @Nullable View flowMapView, @Nullable String flowMapFloorId, @Nullable String flowMapExtFloorId, @Nullable String flowMapPositionId, @Nullable String flowMapMaterialId, @Nullable String flowMapMaterialName, int flowMapViewHolderPos, @Nullable String spmId) {
        if (context == null) {
            return;
        }
        try {
            MtaPopUtilHelper mtaPopUtilHelper = getMtaPopUtilHelper().get(flowMapPageKey);
            if (!(mtaPopUtilHelper != null ? Intrinsics.areEqual(mtaPopUtilHelper.flowMapEnable(), Boolean.TRUE) : false) || flowMapView == null) {
                JDMtaUtils.sendExposureDataWithExt(context, eventId, eventParam, pageId, pageName, pageParam, jsonParam, null);
            } else {
                ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
                exposureInterfaceParam.eventId = eventId;
                exposureInterfaceParam.eventParam = eventParam;
                exposureInterfaceParam.page_id = pageId;
                exposureInterfaceParam.page_name = pageName;
                exposureInterfaceParam.page_param = pageParam;
                exposureInterfaceParam.jsonParam = jsonParam;
                exposureInterfaceParam.spm = spmId;
                MtaViewParam mtaViewParam = new MtaViewParam();
                mtaViewParam.weakFlowMapView = new WeakReference<>(flowMapView);
                mtaViewParam.flowMapFloorId = flowMapFloorId;
                mtaViewParam.flowMapExtFloorId = flowMapExtFloorId;
                mtaViewParam.flowMapPositionId = flowMapPositionId;
                mtaViewParam.flowMapMaterialId = flowMapMaterialId;
                mtaViewParam.flowMapMaterialName = flowMapMaterialName;
                mtaViewParam.viewHolderPos = flowMapViewHolderPos;
                if (PersonalSwitchManager.mtaSPMDegrade()) {
                    JDMtaUtils.sendExposureData(context, exposureInterfaceParam, mtaViewParam);
                } else {
                    JDMtaUtils.sendSPMExposureData(context, exposureInterfaceParam, null, mtaViewParam);
                }
            }
            logMtaWithFlowMap(eventId, eventParam, pageId, pageName, pageParam, jsonParam, flowMapPageKey, flowMapView, flowMapFloorId, flowMapExtFloorId, flowMapPositionId, flowMapMaterialId, flowMapMaterialName, flowMapViewHolderPos);
        } catch (Exception error11) {
            logException(error11);
        }
    }

    public final void exposureMtaWithSPM(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam, @Nullable HashMap<String, String> ext, @Nullable MtaViewParam mtaViewParam, @Nullable String spmId) {
        if (context == null) {
            return;
        }
        try {
            if (PersonalSwitchManager.mtaSPMDegrade()) {
                JDMtaUtils.sendExposureDataWithExt(context, eventId, eventParam, pageId, pageName, pageParam, jsonParam, ext);
            } else {
                ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
                exposureInterfaceParam.eventId = eventId;
                exposureInterfaceParam.eventParam = eventParam;
                exposureInterfaceParam.page_id = pageId;
                exposureInterfaceParam.page_name = pageName;
                exposureInterfaceParam.page_param = pageParam;
                exposureInterfaceParam.jsonParam = jsonParam;
                exposureInterfaceParam.spm = spmId;
                JDMtaUtils.sendSPMExposureData(context, exposureInterfaceParam, ext, mtaViewParam);
            }
            logMtaWithId(eventId, eventParam, pageId, pageName, pageParam, jsonParam, false, ext);
        } catch (Exception error11) {
            logException(error11);
        }
    }

    @Nullable
    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public final void logMtaWithId(@Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam, boolean isClickMta, @Nullable HashMap<String, String> ext) {
        if (OKLog.D) {
            OKLog.d(MTA_TAG, (isClickMta ? "点击埋点参数" : "曝光埋点参数") + "： eventId:" + eventId + "  eventParam:" + eventParam + "  pageId:" + pageId + " pageName:" + pageName + " pageParam:" + pageParam + " jsonParam:" + jsonParam + "  extMap:" + (ext != null ? ext.toString() : null));
        }
    }

    protected final void logThrowableExp(@NotNull Throwable t11) {
        Intrinsics.checkNotNullParameter(t11, "t");
        if (OKLog.D) {
            Log.d(TAG, "Throwable : " + t11.getMessage());
        }
    }

    @Override // com.jingdong.common.utils.mta.base.MtaLifecycleObserver
    public void onCreate() {
        HashMap<String, MtaPopUtilHelper> mtaPopUtilHelper = getMtaPopUtilHelper();
        if (mtaPopUtilHelper != null) {
            Iterator<Map.Entry<String, MtaPopUtilHelper>> it = mtaPopUtilHelper.entrySet().iterator();
            while (it.hasNext()) {
                MtaPopUtilHelper value = it.next().getValue();
                if (value != null) {
                    value.onCreate();
                }
            }
        }
    }

    @Override // com.jingdong.common.utils.mta.base.MtaLifecycleObserver
    public void onPause() {
        doMta();
        if (OKLog.D) {
            OKLog.d(TAG, "onPause");
        }
        HashMap<String, MtaPopUtilHelper> mtaPopUtilHelper = getMtaPopUtilHelper();
        if (mtaPopUtilHelper != null) {
            Iterator<Map.Entry<String, MtaPopUtilHelper>> it = mtaPopUtilHelper.entrySet().iterator();
            while (it.hasNext()) {
                MtaPopUtilHelper value = it.next().getValue();
                if (value != null) {
                    value.onPause();
                }
            }
        }
    }

    @Override // com.jingdong.common.utils.mta.base.MtaLifecycleObserver
    public void onResume() {
        HashMap<String, MtaPopUtilHelper> mtaPopUtilHelper = getMtaPopUtilHelper();
        if (mtaPopUtilHelper != null) {
            Iterator<Map.Entry<String, MtaPopUtilHelper>> it = mtaPopUtilHelper.entrySet().iterator();
            while (it.hasNext()) {
                MtaPopUtilHelper value = it.next().getValue();
                if (value != null) {
                    value.onResume();
                }
            }
        }
    }

    @Override // com.jingdong.common.utils.mta.base.MtaLifecycleObserver
    public void onStop() {
        HashMap<String, MtaPopUtilHelper> mtaPopUtilHelper = getMtaPopUtilHelper();
        if (mtaPopUtilHelper != null) {
            Iterator<Map.Entry<String, MtaPopUtilHelper>> it = mtaPopUtilHelper.entrySet().iterator();
            while (it.hasNext()) {
                MtaPopUtilHelper value = it.next().getValue();
                if (value != null) {
                    value.onStop();
                }
            }
        }
    }

    @Override // com.jingdong.common.utils.mta.base.CommonMtaInterface
    public void release(@NotNull String key) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(key, "key");
        LifecycleOwner lifecycleOwner = getLifecycleOwners().get(key);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        getLifecycleOwners().put(key, null);
        HashMap<String, MtaPopUtilHelper> mtaPopUtilHelper = getMtaPopUtilHelper();
        if (mtaPopUtilHelper != null) {
            mtaPopUtilHelper.remove(key);
        }
    }

    @Override // com.jingdong.common.utils.mta.base.JdPersonalMtaInterface
    public void sendSysData(@Nullable Context context, @Nullable String eventId, @Nullable String eventParam, @Nullable String pageId, @Nullable String pageName, @Nullable String pageParam, @Nullable String jsonParam, @Nullable HashMap<String, String> ext) {
        if (context == null) {
            return;
        }
        try {
            JDMtaUtils.sendSysData(context, eventId, eventParam, pageId, pageName, pageParam, jsonParam, null, null, null, ext, null);
        } catch (Throwable error2) {
            logThrowableExp(error2);
        }
    }

    @Override // com.jingdong.common.utils.mta.base.CommonMtaInterface
    public void attachLifecycleOwner(@NotNull String key, @Nullable BaseActivity target, @NotNull String pageId, boolean supportFlowMap) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.context = target;
        getLifecycleOwners().put(key, target);
        if (!getMtaPopUtilHelper().containsKey(key)) {
            getMtaPopUtilHelper().put(key, new MtaPopUtilHelper(this, key, target, pageId, supportFlowMap));
        }
        registerLifecycleObserver(key);
    }
}
