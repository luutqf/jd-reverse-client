package com.jingdong.common.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.entity.ShareInfo;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdshare.sdk.ShareConfig;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.jdshare.utils.ToolUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/utils/ScreenShotUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DISABLE`、`ERR_DOUBLE_CLICK`、`ERR_EMPTY`、`ERR_NO_CONTEXT`、`ERR_NO_PERMISSION`、`ERR_NO_VALID`、`ERR_OTHER`、`ERR_TIMEOUT`、`SLEEP_DUR`、`SUCCESS`、`VALID_DUR`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getDoubleClickTime</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getFirstImageFromGallery</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getValidTime</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getWaitTime</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>hasPermission</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>ifShowMyJdScreenShotSwitch</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>myJdScreenShotSwitchState</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>screenShotEnable</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setMyJdScreenShotSwitchState</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ScreenShotUtils {
    public static final int DISABLE = -3000;
    public static final int ERR_DOUBLE_CLICK = -4;
    public static final int ERR_EMPTY = 0;
    public static final int ERR_NO_CONTEXT = -1;
    public static final int ERR_NO_PERMISSION = -3;
    public static final int ERR_NO_VALID = -2;
    public static final int ERR_OTHER = -1000;
    public static final int ERR_TIMEOUT = -2000;
    private static final String JD_SHARED_SCREENSHOT_FROM_LOCAL = "jd_shared_screenshot_from_local";
    private static final String JD_SHARED_SCREENSHOT_STATUS = "jd_shared_screenshot_status";
    public static final long SLEEP_DUR = 500;
    public static final int SUCCESS = 1;
    public static final long VALID_DUR = 1000;
    private static long lastStartTime;

    static class Permission34 {
        static String READ_MEDIA_VISUAL_USER_SELECTED = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED";
        static List<String> Permissions34 = Arrays.asList("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        static String READ_MEDIA_IMAGES = "android.permission.READ_MEDIA_IMAGES";
        static List<String> Permissions33 = Arrays.asList(READ_MEDIA_IMAGES);
        static String READ_EXTERNAL_STORAGE = "android.permission.READ_EXTERNAL_STORAGE";
        static List<String> PermissionsOther = Arrays.asList(READ_EXTERNAL_STORAGE);

        Permission34() {
        }
    }

    public interface ScreenShotImgCB {
        void result(int index, Uri uri, String text);
    }

    private static int getDoubleClickTime() {
        return MobileConfigSwitchUtils.getShotScreenDoubleClickTime();
    }

    public static void getFirstImageFromGallery(final Activity activity, ShareInfo shareInfo, final ScreenShotImgCB screenShotImgCB) {
        if (!screenShotEnable()) {
            if (screenShotImgCB != null) {
                screenShotImgCB.result(DISABLE, null, "功能不可用");
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastStartTime <= getDoubleClickTime()) {
            if (screenShotImgCB != null) {
                screenShotImgCB.result(-4, null, "重复点击");
                return;
            }
            return;
        }
        lastStartTime = jCurrentTimeMillis;
        if (activity == null) {
            if (screenShotImgCB != null) {
                screenShotImgCB.result(-1, null, "context == null");
                return;
            }
            return;
        }
        if (shareInfo != null) {
            String shareUrl = ShareUtil.getShareUrl(shareInfo.getUrl(), "QRCode");
            JDJSONObject shareSourceJs = shareInfo.getShareSourceJs();
            shareSourceJs.put("shareid", (Object) shareInfo.getMtaShareId());
            shareSourceJs.put("url", (Object) shareUrl);
            shareSourceJs.put("from_type", (Object) (BaseInfo.getDeviceBrand() + "_" + BaseInfo.getDeviceModel()));
            ToolUtil.setSysMta("Share_ShotMonitor", shareUrl, "QRCode", false, shareSourceJs.toJSONString());
        }
        if (hasPermission(activity)) {
            new Thread(new Runnable() { // from class: com.jingdong.common.utils.ScreenShotUtils.1
                /* JADX WARN: Code duplicated, block: B:24:0x0084 A[Catch: all -> 0x004f, TryCatch #2 {all -> 0x004f, blocks: (B:5:0x0026, B:7:0x002c, B:9:0x0046, B:12:0x0051, B:14:0x005f, B:16:0x0063, B:21:0x0075, B:23:0x007d, B:24:0x0084, B:26:0x0088), top: B:53:0x0026 }] */
                /* JADX WARN: Code duplicated, block: B:26:0x0088 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #2 {all -> 0x004f, blocks: (B:5:0x0026, B:7:0x002c, B:9:0x0046, B:12:0x0051, B:14:0x005f, B:16:0x0063, B:21:0x0075, B:23:0x007d, B:24:0x0084, B:26:0x0088), top: B:53:0x0026 }] */
                @Override // java.lang.Runnable
                public void run() {
                    Cursor cursorQuery;
                    boolean zIsClosed;
                    ScreenShotImgCB screenShotImgCB2;
                    try {
                        Thread.sleep(ScreenShotUtils.getWaitTime());
                        ContentResolver contentResolver = activity.getContentResolver();
                        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        cursorQuery = contentResolver.query(uri, new String[]{"_id", "datetaken", "date_added"}, null, null, "date_added DESC");
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("datetaken");
                                    int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("date_added");
                                    long value = cursorQuery.getLong(columnIndexOrThrow);
                                    long value12 = cursorQuery.getLong(columnIndexOrThrow2);
                                    if (0 == value12) {
                                        value12 = cursorQuery.getLong(columnIndexOrThrow3) * 1000;
                                    }
                                    if (System.currentTimeMillis() - value12 > ScreenShotUtils.getValidTime()) {
                                        ScreenShotImgCB screenShotImgCB3 = screenShotImgCB;
                                        if (screenShotImgCB3 != null) {
                                            screenShotImgCB3.result(-2000, null, "图片超时");
                                        }
                                        if (cursorQuery.isClosed()) {
                                            return;
                                        }
                                        cursorQuery.close();
                                        return;
                                    }
                                    Uri uriWithAppendedId = ContentUris.withAppendedId(uri, value);
                                    ScreenShotImgCB screenShotImgCB4 = screenShotImgCB;
                                    if (screenShotImgCB4 != null) {
                                        screenShotImgCB4.result(1, uriWithAppendedId, "");
                                    }
                                } else {
                                    screenShotImgCB2 = screenShotImgCB;
                                    if (screenShotImgCB2 != null) {
                                        screenShotImgCB2.result(0, null, "未找到图片");
                                    }
                                }
                            } catch (Throwable error2) {
                                error = error2;
                                try {
                                    ScreenShotImgCB screenShotImgCB5 = screenShotImgCB;
                                    if (screenShotImgCB5 != null) {
                                        screenShotImgCB5.result(-1000, null, error.getMessage());
                                    }
                                    if (cursorQuery == null) {
                                        return;
                                    } else {
                                        if (zIsClosed) {
                                            return;
                                        }
                                    }
                                } finally {
                                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                                        cursorQuery.close();
                                    }
                                }
                            }
                        } else {
                            screenShotImgCB2 = screenShotImgCB;
                            if (screenShotImgCB2 != null) {
                                screenShotImgCB2.result(0, null, "未找到图片");
                            }
                        }
                        if (cursorQuery == null || cursorQuery.isClosed()) {
                        }
                    } catch (Throwable error3) {
                        error = error3;
                        cursorQuery = null;
                    }
                }
            }).start();
        } else if (screenShotImgCB != null) {
            screenShotImgCB.result(-3, null, "no permission");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getValidTime() {
        return MobileConfigSwitchUtils.getShotScreenValidTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getWaitTime() {
        return MobileConfigSwitchUtils.getWaitTimeAfterShotScreen();
    }

    public static boolean hasPermission(Activity activity) {
        List<String> list;
        ArrayList arrayList = new ArrayList();
        int index = Build.VERSION.SDK_INT;
        if (index >= 34) {
            list = Permission34.Permissions34;
        } else {
            list = index >= 33 ? Permission34.Permissions33 : Permission34.PermissionsOther;
        }
        arrayList.addAll(list);
        return ShareConfig.getShareConfigImpl().hasPermission(activity, arrayList);
    }

    public static boolean ifShowMyJdScreenShotSwitch() {
        return MobileConfigSwitchUtils.screenShotMySwitch();
    }

    public static boolean myJdScreenShotSwitchState() {
        return JdSdk.getInstance().getApplication().getSharedPreferences(JD_SHARED_SCREENSHOT_FROM_LOCAL, 0).getBoolean(JD_SHARED_SCREENSHOT_STATUS, true);
    }

    public static boolean screenShotEnable() {
        return MobileConfigSwitchUtils.screenShotEnable();
    }

    public static void setMyJdScreenShotSwitchState(boolean flag) {
        SharedPreferences.Editor editorEdit = JdSdk.getInstance().getApplication().getSharedPreferences(JD_SHARED_SCREENSHOT_FROM_LOCAL, 0).edit();
        editorEdit.putBoolean(JD_SHARED_SCREENSHOT_STATUS, flag);
        editorEdit.apply();
    }
}
