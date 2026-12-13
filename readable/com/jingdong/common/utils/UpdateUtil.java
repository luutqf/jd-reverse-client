package com.jingdong.common.utils;

import android.app.Activity;
import com.jingdong.app.mall.update.UpdateInitialization;
import com.jingdong.app.mall.update.UpgradeInit;
import com.jingdong.common.frame.IMyActivity;
import java.util.ArrayList;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/utils/UpdateUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>checkMyJdGrayUpdate</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>checkVersion</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>dialogClean</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>dialogShowInit</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getMyJdLayerImgUrl</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getRemoteApkVersion</code></td><td>0</td></tr>
 * <tr><td>7</td><td>private</td><td><code>inWhitelist</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isGrayWifiAutoDownload</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>needShowUpgradeDialog</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>showMyJdGrayUpdateLayer</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>showMyJdLayer</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>showMyJdRedPoint</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>showMyJdUserSettingsRedPoint</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>showUpdateDialog</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>updateDialogShowInit</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UpdateUtil {
    private static final String INSTALL_APK_ACTIVITY = "com.jingdong.app.mall.update.view.InstallApkActivity";
    private static final String TAG = "UpdateUtil";
    private static final String UPGRADE_ACTIVITY = "com.jingdong.app.mall.update.UpgradeActivity";
    private static final List<String> whiteList;

    static {
        ArrayList arrayList = new ArrayList();
        whiteList = arrayList;
        arrayList.add(INSTALL_APK_ACTIVITY);
        arrayList.add(UPGRADE_ACTIVITY);
    }

    public static void checkMyJdGrayUpdate(IMyActivity iMyActivity) throws Throwable {
        UpdateInitialization.checkMyJdGrayUpdate(iMyActivity);
    }

    public static void checkVersion(IMyActivity iMyActivity) throws Throwable {
        UpdateInitialization.checkVersion(iMyActivity);
    }

    public static void dialogClean() {
        UpdateInitialization.cleanDialog();
    }

    public static void dialogShowInit(IDialogShow iDialogShow) {
        UpdateInitialization.checkDialogIsShowing(iDialogShow);
    }

    public static String getMyJdLayerImgUrl() {
        return UpdateInitialization.getMyJdLayerImgUrl();
    }

    public static String getRemoteApkVersion() {
        return UpdateInitialization.getRemoteApkVersion();
    }

    private static boolean inWhitelist(Activity activity) {
        return whiteList.contains(activity.getClass().getCanonicalName()) || (UpgradeInit.getRuntimeDependency() != null && UpgradeInit.getRuntimeDependency().a(activity));
    }

    public static boolean isGrayWifiAutoDownload() {
        return UpdateInitialization.isGrayWifiAutoDownload();
    }

    public static boolean needShowUpgradeDialog(Activity activity) {
        return !inWhitelist(activity) && UpdateInitialization.isUpdateMust();
    }

    public static void showMyJdGrayUpdateLayer(IMyActivity iMyActivity, IGrayUpdateLayerShow iGrayUpdateLayerShow) throws Throwable {
        UpdateInitialization.showMyJdGrayUpdateLayer(iMyActivity, iGrayUpdateLayerShow);
    }

    public static boolean showMyJdLayer() {
        return UpdateInitialization.showMyJdLayer();
    }

    public static boolean showMyJdRedPoint() {
        return UpdateInitialization.showMyJdRedPoint();
    }

    public static boolean showMyJdUserSettingsRedPoint() {
        return UpdateInitialization.showMyJdUserSettingsRedPoint();
    }

    public static void showUpdateDialog(IMyActivity iMyActivity) {
        UpdateInitialization.showUpdateDialog(iMyActivity);
    }

    public static void updateDialogShowInit(IDialogShow iDialogShow) {
        UpdateInitialization.checkUpdateDialogIsShowing(iDialogShow);
    }
}
