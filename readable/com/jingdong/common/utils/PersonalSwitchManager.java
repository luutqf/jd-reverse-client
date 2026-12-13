package com.jingdong.common.utils;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.entity.personal.PersonalConstants;
import com.jingdong.common.utils.personal.JDPersonalSharedPreferencesUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/PersonalSwitchManager.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ASYNC_INFLATE_KEY`、`FOLD_ADAPTER`、`INSTANCE`、`NORMANDY_LOGIN`、`PRE_LOADER`、`RX_JAVA_IO_SCHEDULER_KEY`。
 *
 * <h3>成员方法（70 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>activityClickReportDegrade</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>autoWidthSwitch</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>autoWidthTNSwitch</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>avatarNickNameDegrade</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>browseHistoryJumpGunDegrade</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>darkModeSysDegrade</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>enableTNDegradeDegrade</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>feedBackToAppletDegrade</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>floorDataDegrade</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>floorEmptyErrorDegrade</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>floorRepeatHandleDegrade</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>flowMapCheckTopActivityDegrade</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getAsyncInflateSwitch</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getNormandyLoginSwitch</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getPreLoaderSwitch</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getSupportFoldAdapter</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getSwitch</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>imgPerfLowDeviceDegradeDegrade</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>imgPerfTNPreloadDegrade</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>isForceLogin</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>isRenderFlattenTemplate</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>logXDegrade</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>mtaSPMDegrade</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>perfCacheFilterHeightSwitch</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>perfCacheFilterSwitch</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>perfDynamicSwitch</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>perfExpiredTime</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>perfExpiredTimeFilterSwitch</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>perfImageFlattenSwitch</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>perfImageSwitch</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>perfPreLoadImageSwitch</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>perfPreNetSwitch</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>perfReuseGsonSwitch</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>perfTNTemplateSwitch</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>perfUISwitch</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>personalAbTestSPMDegrade</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>personalHomePerfDegrade</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>personalMultiTabPerformance</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>personalPageTNCDegrade</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>personalRequestSwitch</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 30 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalSwitchManager {

    @NotNull
    public static final String ASYNC_INFLATE_KEY = "asyncInflate";

    @NotNull
    public static final String FOLD_ADAPTER = "foldAdapter";

    @NotNull
    public static final PersonalSwitchManager INSTANCE = new PersonalSwitchManager();

    @NotNull
    public static final String NORMANDY_LOGIN = "normandyLoginSwitch";

    @NotNull
    public static final String PRE_LOADER = "isPreLoader";

    @NotNull
    public static final String RX_JAVA_IO_SCHEDULER_KEY = "rxJavaIOScheduler";
    private static boolean forceLoginSwitch;
    private static boolean supportFoldAdapter;

    private PersonalSwitchManager() {
    }

    @JvmStatic
    public static final boolean activityClickReportDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "activityClickReportDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean autoWidthSwitch() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "autoWidthSwitch");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean autoWidthTNSwitch() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "autoWidthTNSwitch");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean avatarNickNameDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "avatarNickNameDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean browseHistoryJumpGunDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "browseHistoryJumpGunDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean darkModeSysDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "darkModeSysDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean enableTNDegradeDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "enableTNDegradeDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean feedBackToAppletDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "feedBackToAppletDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean floorDataDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "floorDataDegrade");
        return !Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "0");
    }

    @JvmStatic
    public static final boolean floorEmptyErrorDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "floorEmptyErrorDegrade");
        return !Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "0");
    }

    @JvmStatic
    public static final boolean floorRepeatHandleDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "floorRepeatHandleDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean flowMapCheckTopActivityDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "flowMapCheckTopActivityDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean getAsyncInflateSwitch() {
        return JDPersonalSharedPreferencesUtil.getSharedPreferences().getBoolean(ASYNC_INFLATE_KEY, false);
    }

    @JvmStatic
    public static final boolean getNormandyLoginSwitch() {
        return JDPersonalSharedPreferencesUtil.getSharedPreferences().getBoolean(NORMANDY_LOGIN, false);
    }

    @JvmStatic
    public static final boolean getPreLoaderSwitch() {
        return JDPersonalSharedPreferencesUtil.getSharedPreferences().getBoolean(PRE_LOADER, false);
    }

    public static final boolean getSupportFoldAdapter() {
        return supportFoldAdapter;
    }

    @JvmStatic
    public static /* synthetic */ void getSupportFoldAdapter$annotations() {
    }

    @JvmStatic
    public static final boolean getSwitch(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return JDPersonalSharedPreferencesUtil.getSharedPreferences().getBoolean(key, false);
    }

    @JvmStatic
    public static final boolean imgPerfLowDeviceDegradeDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "imgPerfLowDeviceDegradeDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean imgPerfTNPreloadDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "imgPerfTNPreloadDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean isForceLogin() {
        return forceLoginSwitch;
    }

    @JvmStatic
    public static final boolean isRenderFlattenTemplate(@Nullable String templateId) {
        if (templateId == null || templateId.length() == 0) {
            return false;
        }
        String strRenderFlattenTemplateIds = renderFlattenTemplateIds();
        if (strRenderFlattenTemplateIds.length() == 0) {
            return false;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) strRenderFlattenTemplateIds, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            if (StringsKt.contains$default((CharSequence) templateId, (CharSequence) it2.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean logXDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "logXDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean mtaSPMDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "mtaSPMDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean perfCacheFilterHeightSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfCacheFilterHeightSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final boolean perfCacheFilterSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfCacheFilterSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final boolean perfDynamicSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfDynamicSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final long perfExpiredTime() {
        String text2;
        Long longOrNull;
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfExpiredTime");
        if (configs == null || (text2 = configs.get("expiredtime")) == null || (longOrNull = StringsKt.toLongOrNull(text2)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    @JvmStatic
    public static final boolean perfExpiredTimeFilterSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfExpiredTimeFilterSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final boolean perfImageFlattenSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfImageFlattenSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final boolean perfImageSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfImageSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final boolean perfPreLoadImageSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfPreLoadImageSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final boolean perfPreNetSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfPreNetSwitch", "switch", "1"), "1");
    }

    @JvmStatic
    public static final boolean perfReuseGsonSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfReuseGsonSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final boolean perfTNTemplateSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfTNTemplateSwitch", "switch", "1"), "1");
    }

    @JvmStatic
    public static final boolean perfUISwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "perfUISwitch", "switch", "1"), "1");
    }

    @JvmStatic
    public static final boolean personalAbTestSPMDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalAbTestSPMDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean personalHomePerfDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalHomePerfDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean personalMultiTabPerformance() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalMultiTabPerformance");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean personalPageTNCDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalPageTNCDegrade");
        return !Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "0");
    }

    @JvmStatic
    public static final boolean personalRequestSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalRequestSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final boolean personalTNCDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalTNCDegrade");
        return !Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "0");
    }

    @JvmStatic
    public static final boolean personalTNCardPreloadLazy() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalTNCardPreloadLazy");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean personalTNCardPreloadSwitch() {
        if (personalTNDetachSwitch()) {
            return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalTNCardPreloadSwitch", "switch", "0"), "1");
        }
        return false;
    }

    @JvmStatic
    public static final boolean personalTNCardPreloadTemplateSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalTNCardPreloadTemplateSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final boolean personalTNDetachSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalTNDetachSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final boolean personalTNFirstScreenCostDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalTNFirstScreenCostDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean personalTitleBarBlurDegraded() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "personalTitleBarBlurDegraded");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean printLogDegrade() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "printLogDegrade", "switch", "1"), "1");
    }

    @JvmStatic
    public static final void putAsyncInflateSwitch(boolean asyncInflate) {
        JDPersonalSharedPreferencesUtil.getSharedPreferences().edit().putBoolean(ASYNC_INFLATE_KEY, asyncInflate).apply();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000b  */
    @JvmStatic
    public static final void putForceLogin(@Nullable Integer forceLogin) {
        boolean flag;
        if (forceLogin != null) {
            flag = forceLogin.intValue() == 1;
        }
        forceLoginSwitch = flag;
    }

    public static /* synthetic */ void putForceLogin$default(Integer num, int index, Object obj) {
        if ((index & 1) != 0) {
            num = 0;
        }
        putForceLogin(num);
    }

    @JvmStatic
    public static final void putNormandyLoginSwitch(boolean result) {
        JDPersonalSharedPreferencesUtil.getSharedPreferences().edit().putBoolean(NORMANDY_LOGIN, result).apply();
    }

    @JvmStatic
    public static final void putPreLoaderSwitch(boolean sound) {
        JDPersonalSharedPreferencesUtil.getSharedPreferences().edit().putBoolean(PRE_LOADER, sound).apply();
    }

    @JvmStatic
    public static final void putSwitch(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        JDPersonalSharedPreferencesUtil.getSharedPreferences().edit().putBoolean(key, value).apply();
    }

    @JvmStatic
    public static final boolean recommendFilterDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "recommendFilterDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean recommendPreRequestSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "recommendPreRequestSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    public static final boolean removeStaticTNFloorSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "removeStaticTNFloorSwitch", "switch", "0"), "1");
    }

    @JvmStatic
    @NotNull
    public static final String renderFlattenTemplateIds() {
        String config = JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "renderFlattenTemplate", "templateIds", "");
        return config == null ? "" : config;
    }

    @JvmStatic
    public static final boolean revision2026Degrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "revision2026Degrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    public static final void setSupportFoldAdapter(boolean flag) {
        supportFoldAdapter = flag;
    }

    @JvmStatic
    public static final boolean taroBundleExceptionDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "taroBundleExceptionDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean taroExceptionSwitchOpenDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "taroExceptionSwitchOpenDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean taroModuleSwitch() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "taroModuleSwitch", "switch", "1"), "1");
    }

    @JvmStatic
    @Nullable
    public static final Map<String, String> taroSecondBundleConfig() {
        return JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "myjdTaroBundleInfo");
    }

    @JvmStatic
    @Nullable
    public static final Map<String, String> taroSecondPageSwitch() {
        return JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "taroSecondPageSwitch");
    }

    @JvmStatic
    public static final boolean tnDegradeMonitorDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "tnDegradeMonitorDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean tncCommonPopContainerDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "tncCommonPopContainerDegrade");
        return !Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "0");
    }

    @JvmStatic
    public static final boolean tncCommonPopDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "tncCommonPopDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean tncCommonPopDestroyDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "tncCommonPopDestroyDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean tncCommonPopFinishDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "tncCommonPopFinishDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }

    @JvmStatic
    public static final boolean tncCommonPopTipsDegrade() {
        Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "tncCommonPopTipsDegrade");
        return Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1");
    }
}
