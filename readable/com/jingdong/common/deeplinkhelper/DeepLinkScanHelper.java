package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.R;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.common.permission.PermissionHelper;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkScanHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ALBUM_SOURCE`、`HOST_IMAGE_SEARCH`、`HOST_SCAN_AR_CAPTURE`、`HOST_SCAN_CAPTURE_NEW`、`REQ_M_TO_SCAN`、`SCAN`、`TAB_AR`、`TAB_PHOTOBUY`、`TAB_SCAN`。
 *
 * <h3>成员方法（35 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>clearAllActivity</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>finish2Activity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>finishActivity</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>finishInterfaceActivity</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>isCloseNewCameraPer</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>isScanBundleOpen</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>jumpToWaiMaiError</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>needIntercept</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>putActivity</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>removeActivity</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>startARCapterActivity</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>startArCaptureActivity</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startCaptureActivity</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>startCaptureActivity2</code></td><td>2</td></tr>
 * <tr><td>15</td><td>private</td><td><code>startCaptureActivity2Old</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onCanceled</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onDenied</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onGranted</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>onIgnored</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onOpenSetting</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>startCaptureActivityForOpenApp</code></td><td>2</td></tr>
 * <tr><td>22</td><td>private</td><td><code>startCaptureActivityForOpenAppOld</code></td><td>2</td></tr>
 * <tr><td>23</td><td>public</td><td><code>startCaptureActivityForResult</code></td><td>4</td></tr>
 * <tr><td>24</td><td>public</td><td><code>startCaptureActivityForResultFromOrderScan</code></td><td>3</td></tr>
 * <tr><td>25</td><td>public</td><td><code>startCaptureActivityForResultFromSam</code></td><td>2</td></tr>
 * <tr><td>26</td><td>private</td><td><code>startCaptureActivityForResultOld</code></td><td>4</td></tr>
 * <tr><td>27</td><td>public</td><td><code>startCaptureActivityForWeixinScan</code></td><td>2</td></tr>
 * <tr><td>28</td><td>private</td><td><code>startCaptureActivityForWeixinScanOld</code></td><td>2</td></tr>
 * <tr><td>29</td><td>private</td><td><code>startCaptureActivityOld</code></td><td>2</td></tr>
 * <tr><td>30</td><td>public</td><td><code>startImageSearchActivity</code></td><td>2</td></tr>
 * <tr><td>31</td><td>public</td><td><code>startNewPhotoBuyActivity</code></td><td>2</td></tr>
 * <tr><td>32</td><td>public</td><td><code>startPhotoBuyActivity</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>startPhotoBuyResultActivity</code></td><td>2</td></tr>
 * <tr><td>34</td><td>public</td><td><code>startScanCaptureDirect</code></td><td>2</td></tr>
 * <tr><td>35</td><td>public</td><td><code>startScanCaptureForResult</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkScanHelper {
    public static final String ALBUM_SOURCE = "1712030741509";
    public static final String HOST_IMAGE_SEARCH = "imageSearch";
    public static final String HOST_SCAN_AR_CAPTURE = "scanarcapture";
    public static final String HOST_SCAN_CAPTURE_NEW = "scancapturenew";
    private static final String OPEN = "1";
    public static final int REQ_M_TO_SCAN = 6667;
    public static final int SCAN = 1235;
    public static final int TAB_AR = 2;
    public static final int TAB_PHOTOBUY = 1;
    public static final int TAB_SCAN = 0;
    private static final HashMap<String, SoftReference<Activity>> taskMap = new HashMap<>();

    public static void clearAllActivity() {
        taskMap.clear();
    }

    public static void finish2Activity(String text, String text2) {
        HashMap<String, SoftReference<Activity>> map = taskMap;
        if (map == null || map.size() <= 0) {
            return;
        }
        Iterator<Map.Entry<String, SoftReference<Activity>>> it = map.entrySet().iterator();
        Activity activity = null;
        Activity activity2 = null;
        while (it.hasNext()) {
            SoftReference<Activity> value = it.next().getValue();
            if (value != null) {
                Activity activity3 = value.get();
                if (activity3 != null && text.equals(activity3.getClass().toString())) {
                    activity3.finish();
                    activity = activity3;
                }
                if (activity3 != null && text2.equals(activity3.getClass().toString())) {
                    activity3.finish();
                    activity2 = activity3;
                }
            }
        }
        if (activity != null) {
            removeActivity(activity);
        }
        if (activity2 != null) {
            removeActivity(activity2);
        }
    }

    public static void finishActivity(String text) {
        Activity activity;
        HashMap<String, SoftReference<Activity>> map = taskMap;
        if (map == null || map.size() <= 0) {
            return;
        }
        Iterator<Map.Entry<String, SoftReference<Activity>>> it = map.entrySet().iterator();
        Activity activity2 = null;
        while (it.hasNext()) {
            SoftReference<Activity> value = it.next().getValue();
            if (value != null && (activity = value.get()) != null && text.equals(activity.getClass().toString())) {
                activity.finish();
                activity2 = activity;
            }
        }
        if (activity2 != null) {
            removeActivity(activity2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void finishInterfaceActivity(IMyActivity iMyActivity) {
        if (iMyActivity == 0 || !(iMyActivity instanceof Context)) {
            return;
        }
        JumpUtil.finishInterfaceActivity((Context) iMyActivity);
    }

    private static boolean isCloseNewCameraPer() {
        String config = JDMobileConfig.getInstance().getConfig("JDScan", "cameraPermission", "isClose", "");
        if (OKLog.D) {
            OKLog.d("MMM", "isCloseNewCameraPer----isClose------" + config);
        }
        return "1".equals(config);
    }

    private static boolean isScanBundleOpen() {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(13))) {
            return true;
        }
        if (!OKLog.D) {
            return false;
        }
        OKLog.d("MMM", "=> MASK_AURA_SWITCH_SCAN close");
        return false;
    }

    public static void jumpToWaiMaiError(Context context) {
        DeepLinkHourReachSearchHelper.startWMSearchScanFallbackActivity(context, new Bundle());
    }

    public static boolean needIntercept() {
        return false;
    }

    public static void putActivity(Activity activity) {
        taskMap.put(activity.getClass().toString(), new SoftReference<>(activity));
    }

    public static void removeActivity(Activity activity) {
        taskMap.remove(activity.getClass().toString());
    }

    public static void startARCapterActivity(IMyActivity iMyActivity) {
        if (OKLog.D) {
            OKLog.d("MMM", "=> startARCapterActivity");
        }
        Bundle bundle = new Bundle();
        bundle.putInt("position", 2);
        startCaptureActivity(iMyActivity, bundle);
    }

    public static void startArCaptureActivity(IMyActivity iMyActivity, Bundle bundle) {
        startARCapterActivity(iMyActivity);
    }

    public static void startCaptureActivity(IMyActivity iMyActivity, Bundle bundle) {
        if (needIntercept()) {
            jumpToWaiMaiError(iMyActivity.getThisActivity());
            return;
        }
        if (OKLog.D) {
            OKLog.d("MMM", "=> startCaptureActivity");
        }
        if (isCloseNewCameraPer()) {
            startCaptureActivityOld(iMyActivity, bundle);
        } else {
            startScanCaptureDirect(iMyActivity.getThisActivity(), bundle);
        }
    }

    public static void startCaptureActivity2(Activity activity, Bundle bundle) {
        if (needIntercept()) {
            jumpToWaiMaiError(activity);
            return;
        }
        if (OKLog.D) {
            OKLog.d("MMM", "=> startCaptureActivity");
        }
        if (isCloseNewCameraPer()) {
            startCaptureActivity2Old(activity, bundle);
        } else {
            startScanCaptureDirect(activity, bundle);
        }
    }

    private static void startCaptureActivity2Old(final Activity activity, final Bundle bundle) {
        if (PermissionHelper.hasPermission(activity, "android.permission.CAMERA")) {
            startScanCaptureDirect(activity, bundle);
        } else {
            PermissionHelper.requestPermission(activity, PermissionHelper.generateBundle("deeplink", DeepLinkScanHelper.class.getSimpleName(), "startCaptureActivity", true), "android.permission.CAMERA", new PermissionHelper.PermissionResultCallBack() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkScanHelper.4
                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onCanceled() {
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onDenied() {
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onGranted() {
                    DeepLinkScanHelper.startScanCaptureDirect(activity, bundle);
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onIgnored() {
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onOpenSetting() {
                }
            }, JdSdk.getInstance().getApplication().getString(R.string.permission_camera), JdSdk.getInstance().getApplication().getString(R.string.permission_camera_full_msg));
        }
    }

    public static void startCaptureActivityForOpenApp(IMyActivity iMyActivity, Bundle bundle) {
        if (needIntercept()) {
            jumpToWaiMaiError(iMyActivity.getThisActivity());
            return;
        }
        if (OKLog.D) {
            OKLog.d("MMM", "=> startCaptureActivity");
        }
        if (isCloseNewCameraPer()) {
            startCaptureActivityForOpenAppOld(iMyActivity, bundle);
        } else if (startScanCaptureDirect(iMyActivity.getThisActivity(), bundle)) {
            finishInterfaceActivity(iMyActivity);
        }
    }

    private static void startCaptureActivityForOpenAppOld(final IMyActivity iMyActivity, final Bundle bundle) {
        if (!PermissionHelper.hasPermission(iMyActivity.getThisActivity(), "android.permission.CAMERA")) {
            PermissionHelper.requestPermission(iMyActivity.getThisActivity(), PermissionHelper.generateBundle("deeplink", DeepLinkScanHelper.class.getSimpleName(), "startCaptureActivity", true), "android.permission.CAMERA", new PermissionHelper.PermissionResultCallBack() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkScanHelper.2
                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onCanceled() {
                    if (OKLog.D) {
                        OKLog.d("MMM", "=> onCanceled");
                    }
                    DeepLinkScanHelper.finishInterfaceActivity(iMyActivity);
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onDenied() {
                    if (OKLog.D) {
                        OKLog.d("MMM", "=> onDenied");
                    }
                    DeepLinkScanHelper.finishInterfaceActivity(iMyActivity);
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onGranted() {
                    if (OKLog.D) {
                        OKLog.d("MMM", "=> onGranted");
                    }
                    if (DeepLinkScanHelper.startScanCaptureDirect(iMyActivity.getThisActivity(), bundle)) {
                        DeepLinkScanHelper.finishInterfaceActivity(iMyActivity);
                    }
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onIgnored() {
                    if (OKLog.D) {
                        OKLog.d("MMM", "=> onIgnored");
                    }
                    DeepLinkScanHelper.finishInterfaceActivity(iMyActivity);
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onOpenSetting() {
                    if (OKLog.D) {
                        OKLog.d("MMM", "=> onOpenSetting");
                    }
                    DeepLinkScanHelper.finishInterfaceActivity(iMyActivity);
                }
            }, JdSdk.getInstance().getApplication().getString(R.string.permission_camera), JdSdk.getInstance().getApplication().getString(R.string.permission_camera_full_msg));
        } else if (startScanCaptureDirect(iMyActivity.getThisActivity(), bundle)) {
            finishInterfaceActivity(iMyActivity);
        }
    }

    public static void startCaptureActivityForResult(Activity activity, Bundle bundle, int index, boolean flag) {
        if (needIntercept()) {
            jumpToWaiMaiError(activity);
            return;
        }
        if (OKLog.D) {
            OKLog.d("MMM", "=> startCaptureActivity");
        }
        if (isCloseNewCameraPer()) {
            startCaptureActivityForResultOld(activity, bundle, index, flag);
        } else {
            startScanCaptureForResult(activity, bundle, index);
        }
    }

    public static void startCaptureActivityForResultFromOrderScan(IMyActivity iMyActivity, Bundle bundle, int index) {
        if (needIntercept()) {
            jumpToWaiMaiError(iMyActivity.getThisActivity());
            return;
        }
        if (OKLog.D) {
            OKLog.d("MMM", "startCaptureActivityForResultFromOrderScan");
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("isFromOrderScan", 1);
        startCaptureActivityForResult(iMyActivity.getThisActivity(), bundle, index, false);
    }

    public static void startCaptureActivityForResultFromSam(IMyActivity iMyActivity, int index) {
        if (needIntercept()) {
            jumpToWaiMaiError(iMyActivity.getThisActivity());
            return;
        }
        if (OKLog.D) {
            OKLog.d("MMM", "startCaptureActivityForResultFromSam");
        }
        Bundle bundle = new Bundle();
        bundle.putInt("isFromSam", 1);
        startCaptureActivityForResult(iMyActivity.getThisActivity(), bundle, index, false);
    }

    private static void startCaptureActivityForResultOld(final Activity activity, final Bundle bundle, final int index, final boolean flag) {
        if (PermissionHelper.hasPermission(activity, "android.permission.CAMERA")) {
            startScanCaptureForResult(activity, bundle, index);
        } else {
            PermissionHelper.requestPermission(activity, PermissionHelper.generateBundle("deeplink", DeepLinkScanHelper.class.getSimpleName(), "startCaptureActivityForResult", true), "android.permission.CAMERA", new PermissionHelper.PermissionResultCallBack() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkScanHelper.5
                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onCanceled() {
                    if (!flag || activity.isFinishing()) {
                        return;
                    }
                    activity.finish();
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onDenied() {
                    if (!flag || activity.isFinishing()) {
                        return;
                    }
                    activity.finish();
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onGranted() {
                    DeepLinkScanHelper.startScanCaptureForResult(activity, bundle, index);
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onIgnored() {
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onOpenSetting() {
                }
            }, JdSdk.getInstance().getApplication().getString(R.string.permission_camera), JdSdk.getInstance().getApplication().getString(R.string.permission_camera_full_msg));
        }
    }

    public static void startCaptureActivityForWeixinScan(IMyActivity iMyActivity, Bundle bundle) {
        if (needIntercept()) {
            jumpToWaiMaiError(iMyActivity.getThisActivity());
            return;
        }
        if (OKLog.D) {
            OKLog.d("MMM", "=> startCaptureActivity");
        }
        if (isCloseNewCameraPer()) {
            startCaptureActivityForWeixinScanOld(iMyActivity, bundle);
        } else if (startScanCaptureDirect(iMyActivity.getThisActivity(), bundle) && !iMyActivity.getThisActivity().isFinishing()) {
            iMyActivity.getThisActivity().finish();
        }
    }

    private static void startCaptureActivityForWeixinScanOld(final IMyActivity iMyActivity, final Bundle bundle) {
        if (!PermissionHelper.hasPermission(iMyActivity.getThisActivity(), "android.permission.CAMERA")) {
            PermissionHelper.requestPermission(iMyActivity.getThisActivity(), PermissionHelper.generateBundle("deeplink", DeepLinkScanHelper.class.getSimpleName(), "startCaptureActivity", true), "android.permission.CAMERA", new PermissionHelper.PermissionResultCallBack() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkScanHelper.1
                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onCanceled() {
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onDenied() {
                    if (iMyActivity.getThisActivity().isFinishing()) {
                        return;
                    }
                    iMyActivity.getThisActivity().finish();
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onGranted() {
                    if (!DeepLinkScanHelper.startScanCaptureDirect(iMyActivity.getThisActivity(), bundle) || iMyActivity.getThisActivity().isFinishing()) {
                        return;
                    }
                    iMyActivity.getThisActivity().finish();
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onIgnored() {
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onOpenSetting() {
                }
            }, JdSdk.getInstance().getApplication().getString(R.string.permission_camera), JdSdk.getInstance().getApplication().getString(R.string.permission_camera_full_msg));
        } else {
            if (!startScanCaptureDirect(iMyActivity.getThisActivity(), bundle) || iMyActivity.getThisActivity().isFinishing()) {
                return;
            }
            iMyActivity.getThisActivity().finish();
        }
    }

    private static void startCaptureActivityOld(final IMyActivity iMyActivity, final Bundle bundle) {
        if (PermissionHelper.hasPermission(iMyActivity.getThisActivity(), "android.permission.CAMERA")) {
            startScanCaptureDirect(iMyActivity.getThisActivity(), bundle);
        } else {
            PermissionHelper.requestPermission(iMyActivity.getThisActivity(), PermissionHelper.generateBundle("deeplink", DeepLinkScanHelper.class.getSimpleName(), "startCaptureActivity", true), "android.permission.CAMERA", new PermissionHelper.PermissionResultCallBack() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkScanHelper.3
                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onCanceled() {
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onDenied() {
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onGranted() {
                    DeepLinkScanHelper.startScanCaptureDirect(iMyActivity.getThisActivity(), bundle);
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onIgnored() {
                }

                @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
                public void onOpenSetting() {
                }
            }, JdSdk.getInstance().getApplication().getString(R.string.permission_camera), JdSdk.getInstance().getApplication().getString(R.string.permission_camera_full_msg));
        }
    }

    public static void startImageSearchActivity(Activity activity, Bundle bundle) {
        if (needIntercept()) {
            jumpToWaiMaiError(activity);
            return;
        }
        if (!DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(13)) || activity == null) {
            return;
        }
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("ps_sourceid", (Object) bundle2.getString("source", "-100"));
        JDMtaUtils.sendSysData(activity, "photo_results_openapp_source_data", "", "photo_results", activity.getClass().getName(), "", jDJSONObject.toJSONString(), "", "", "", null, null);
        if (bundle2.getString("source") != null) {
            DeepLinkDispatch.startActivityDirect(activity, new DeepLinkUri.Builder().scheme("jingdong").host("imageSearch").toString(), bundle2);
        } else if (OKLog.E) {
            OKLog.e("imageSearch", " jump abort！！！ param[source] must not be null");
        }
    }

    public static void startNewPhotoBuyActivity(Activity activity, Bundle bundle) {
        if (needIntercept()) {
            jumpToWaiMaiError(activity);
            return;
        }
        if (!DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(13))) {
            if (OKLog.D) {
                OKLog.d("MMM", "=> MASK_AURA_SWITCH_SCAN close");
            }
        } else {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("source", ALBUM_SOURCE);
            startImageSearchActivity(activity, bundle);
        }
    }

    public static void startPhotoBuyActivity(IMyActivity iMyActivity) {
        if (OKLog.D) {
            OKLog.d("MMM", "=> startPhotoBuyActivity");
        }
        Bundle bundle = new Bundle();
        bundle.putInt("position", 1);
        startCaptureActivity(iMyActivity, bundle);
    }

    public static void startPhotoBuyResultActivity(Activity activity, Bundle bundle) {
        if (needIntercept()) {
            jumpToWaiMaiError(activity);
        } else {
            startNewPhotoBuyActivity(activity, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean startScanCaptureDirect(Activity activity, Bundle bundle) {
        if (!isScanBundleOpen()) {
            return false;
        }
        DeepLinkDispatch.startActivityDirect(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_SCAN_CAPTURE_NEW).toString(), bundle);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startScanCaptureForResult(Activity activity, Bundle bundle, int index) {
        if (isScanBundleOpen()) {
            DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_SCAN_CAPTURE_NEW).toString(), bundle, index);
        }
    }
}
