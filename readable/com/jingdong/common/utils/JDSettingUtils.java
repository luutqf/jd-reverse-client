package com.jingdong.common.utils;

import android.app.Activity;
import android.view.View;
import com.jd.perf.boost.profile.PerfProfile;
import com.jd.perf.boost.profile.Tier;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.R;
import com.jingdong.common.ui.JDDialog;
import com.jingdong.common.ui.JDDialogFactory;
import com.jingdong.jdsdk.auraSetting.AuraBundleConfig;
import com.jingdong.jdsdk.constant.Constants;
import com.jingdong.jdsdk.image.JDFrescoUtils;
import com.jingdong.jdsdk.network.toolbox.FileService;
import com.jingdong.tracker.EventCollector;
import tv.danmaku.ijk.media.utils.MobileConfigUtil;

/**
 * 逆向注释：`com/jingdong/common/utils/JDSettingUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>clearImgCache</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isMobileVideoAutoPlay</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>isVideoAutoPlayDefaultEnabled</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isWifiVideoAutoPlay</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onClearCache</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onClick</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onForceCleanCache</code></td><td>5</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDSettingUtils {

    public interface ClearCacheCallBack {
        void onClearCacheClicked();
    }

    private JDSettingUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearImgCache() {
        new Thread(new Runnable() { // from class: com.jingdong.common.utils.JDSettingUtils.3
            @Override // java.lang.Runnable
            public void run() {
                FileService.clearAllCacheImages();
            }
        }).start();
    }

    public static boolean isMobileVideoAutoPlay() {
        return CommonBase.getBooleanFromPreference(Constants.AUTO_PLAY_VIDEO_MOBILE_SETTED_KEY, Boolean.valueOf(isVideoAutoPlayDefaultEnabled())).booleanValue();
    }

    private static boolean isVideoAutoPlayDefaultEnabled() {
        try {
            return ("1".equals(JDMobileConfig.getInstance().getConfig(MobileConfigUtil.CONFIG_LIVE_ROOM, "use1610VideoAutoPlay", "value", "0")) && PerfProfile.getCurrent().getDeviceLevel().getTier() == Tier.LOW) ? false : true;
        } catch (Exception unused) {
            return true;
        }
    }

    public static boolean isWifiVideoAutoPlay() {
        return CommonBase.getBooleanFromPreference(Constants.AUTO_PLAY_VIDEO_WIFI_SETTED_KEY, Boolean.valueOf(isVideoAutoPlayDefaultEnabled())).booleanValue();
    }

    public static void onClearCache(Activity activity, final ClearCacheCallBack clearCacheCallBack) {
        if (activity == null) {
            return;
        }
        final JDDialog jDDialogCreateJdDialogWithStyle2 = JDDialogFactory.getInstance().createJdDialogWithStyle2(activity, activity.getString(R.string.bundle_setting_local_cache_clear_prompt), activity.getString(R.string.bundle_setting_lib_setting_cancel), activity.getString(R.string.bundle_setting_lib_setting_ok));
        jDDialogCreateJdDialogWithStyle2.setOnLeftButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.JDSettingUtils.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventCollector.onViewPreClickedStatic(view);
                jDDialogCreateJdDialogWithStyle2.cancel();
            }
        });
        jDDialogCreateJdDialogWithStyle2.setOnRightButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.JDSettingUtils.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventCollector.onViewPreClickedStatic(view);
                new Thread() { // from class: com.jingdong.common.utils.JDSettingUtils.2.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        JDFrescoUtils.clearDiskCache();
                        CleanCacheUtils.cleanCache();
                    }
                }.start();
                JDSettingUtils.clearImgCache();
                ClearCacheCallBack clearCacheCallBack2 = clearCacheCallBack;
                if (clearCacheCallBack2 != null) {
                    clearCacheCallBack2.onClearCacheClicked();
                }
                jDDialogCreateJdDialogWithStyle2.cancel();
            }
        });
        jDDialogCreateJdDialogWithStyle2.setCancelable(true);
        jDDialogCreateJdDialogWithStyle2.setCanceledOnTouchOutside(true);
        jDDialogCreateJdDialogWithStyle2.show();
    }

    public static void onForceCleanCache(Activity activity, String text, String text2, String text3, final ClearCacheCallBack clearCacheCallBack) {
        if (activity == null) {
            return;
        }
        final JDDialog jDDialogCreateJdDialogWithStyle2 = JDDialogFactory.getInstance().createJdDialogWithStyle2(activity, text, text2, text3);
        jDDialogCreateJdDialogWithStyle2.setOnLeftButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.JDSettingUtils.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventCollector.onViewPreClickedStatic(view);
                jDDialogCreateJdDialogWithStyle2.cancel();
            }
        });
        jDDialogCreateJdDialogWithStyle2.setOnRightButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.JDSettingUtils.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventCollector.onViewPreClickedStatic(view);
                new Thread() { // from class: com.jingdong.common.utils.JDSettingUtils.5.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        JDFrescoUtils.clearDiskCache();
                    }
                }.start();
                JDSettingUtils.clearImgCache();
                AuraBundleConfig.getInstance().cleanAuraCache();
                jDDialogCreateJdDialogWithStyle2.cancel();
                ClearCacheCallBack clearCacheCallBack2 = clearCacheCallBack;
                if (clearCacheCallBack2 != null) {
                    clearCacheCallBack2.onClearCacheClicked();
                }
            }
        });
        jDDialogCreateJdDialogWithStyle2.setCancelable(true);
        jDDialogCreateJdDialogWithStyle2.setCanceledOnTouchOutside(true);
        jDDialogCreateJdDialogWithStyle2.show();
    }
}
