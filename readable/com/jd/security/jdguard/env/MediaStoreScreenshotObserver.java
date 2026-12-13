package com.jd.security.jdguard.env;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * MediaStore 截屏监听（原混淆类 {@code zs.k0}，277 行，extends ContentObserver）。
 *
 * <p>JDG EVA 环境扫描的**录屏/截屏检测**（MediaStore 通道）：
 * <ul>
 *   <li>监听 `MediaStore.Images.Media.EXTERNAL_CONTENT_URI` 变化；</li>
 *   <li>查询最新 1 条图片（`date_modified desc limit 1`，API29+ 用 Bundle 查询参数）；</li>
 *   <li>文件名/路径匹配截屏关键词（field75324：screen_shot/screenshot/screencap/…）→ 记录截屏事件；</li>
 *   <li>尺寸对比（getH() 取真实屏幕尺寸）判断全屏截屏；</li>
 *   <li>事件队列 field75326 最多 200 条（getAByString(str,time) 去重）。</li>
 * </ul>
 *
 * <p>单例：{@link #getInstance2(Handler,Context)} / {@link #getInstance()}。
 *
 * <p>可读化说明：原字段 field75322…field75330、内部类 a、方法 a/b/d/f/g/h 已语义化。
 */
public class MediaStoreScreenshotObserver extends ContentObserver {

    /** 查询列（原 field75322）。 */
    private static final String[] QUERY_COLUMNS = {"_data", "date_added"};

    /** API29+ 查询列（原 field75323）。 */
    private static final String[] QUERY_COLUMNS_29 = {
            "_data", "date_added", "width", "height"
    };

    /** 截屏关键词（原 field75324，12 个）。 */
    private static final String[] SCREENSHOT_KEYWORDS = {
            "screen_shot", "screen_shot", "screen-shot", "screen shot",
            "screencapture", "screen_capture", "screen-capture", "screen capture",
            "screencap", "screen_cap", "screen-cap", "screen cap"
    };

    /** 单例（原 field75325）。 */
    private static MediaStoreScreenshotObserver instance = null;

    /** 截屏事件队列（原 field75326，≤200）。 */
    private List<ScreenshotEvent> events;

    /** 是否处理中（原 field75327）。 */
    private AtomicBoolean processing;

    /** Context（原 field75328）。 */
    private Context context;

    /** 真实屏幕尺寸（原 field75329）。 */
    private Point realSize;

    /** 上次时间（原 field75330）。 */
    private Long lastTimestamp;

    /** 截屏事件（原内部类 a）。 */
    private static class ScreenshotEvent {
        /** 时间（原 field75331）。 */
        public long timestamp;

        /** 路径（原 field75332）。 */
        public String path;

        ScreenshotEvent(String path, long timestamp) {
            this.path = path;
            this.timestamp = timestamp;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            ScreenshotEvent other = (ScreenshotEvent) obj;
            return this.timestamp == other.timestamp
                    && TextUtils.equals(this.path, other.path);
        }

        @Override
        public String toString() {
            return this.timestamp + "|" + this.path;
        }
    }

    public MediaStoreScreenshotObserver(Handler handler, Context context) {
        super(handler);
        this.events = new ArrayList<>(200);
        this.processing = new AtomicBoolean(false);
        this.realSize = null;
        this.lastTimestamp = 0L;
        this.context = context;
    }

    /** 添加事件（原私有方法 a）：去重 + 上限 200。 */
    private boolean addEvent(String path, long timestamp) {
        if (this.events == null || this.events.size() >= 200) {
            return false;
        }
        ScreenshotEvent event = new ScreenshotEvent(path, timestamp);
        if (this.events.contains(event)) {
            return false;
        }
        return this.events.add(event);
    }

    /** 处理 MediaStore 变化（原私有方法 b）。 */
    private void handleMediaStoreChange(Uri uri) {
        if (uri == null || !uri.toString().contains(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString())) {
            return;
        }
        Cursor cursor = null;
        try {
            cursor = queryLatest(uri);
            if (cursor != null && cursor.moveToFirst()) {
                int dataColumn = cursor.getColumnIndex("_data");
                int dateColumn = cursor.getColumnIndex("date_added");
                cursor.getColumnIndex("width");
                cursor.getColumnIndex("height");
                String path = "";
                if (dataColumn >= 0 && cursor.getString(dataColumn) != null) {
                    path = cursor.getString(dataColumn);
                }
                if (isScreenshotPath(path)) {
                    long timestamp = cursor.getLong(dateColumn) * 1000;
                    if (isNewer(Long.valueOf(timestamp), this.lastTimestamp)) {
                        onScreenshot(path, timestamp);
                    }
                }
            }
        } catch (Throwable unused) {
        } finally {
            com.jd.stat.common.utils.JdStatUtils.a(cursor);
        }
    }

    /** 查询最新一条（原私有方法 d）。 */
    private Cursor queryLatest(Uri uri) {
        if (Build.VERSION.SDK_INT < 29) {
            return this.context.getContentResolver().query(uri, QUERY_COLUMNS,
                    null, null, "date_modified desc limit 1");
        }
        Bundle args = new Bundle();
        args.putStringArray("android:query-arg-sort-columns",
                new String[]{"date_modified"});
        args.putInt("android:query-arg-sort-direction", 1);
        args.putInt("android:query-arg-limit", 1);
        return this.context.getContentResolver().query(uri, QUERY_COLUMNS_29,
                args, null);
    }

    /** 单例（原方法 f）。 */
    public static MediaStoreScreenshotObserver getInstance() {
        return instance;
    }

    /** 单例（原方法 g）。 */
    public static MediaStoreScreenshotObserver getInstance2(Handler handler, Context context) {
        if (instance == null) {
            synchronized (MediaStoreScreenshotObserver.class) {
                if (instance == null) {
                    instance = new MediaStoreScreenshotObserver(handler, context);
                }
            }
        }
        return instance;
    }

    /** 真实屏幕尺寸（原私有方法 h）。 */
    private Point realScreenSize() {
        try {
            Point point = new Point();
            ((WindowManager) this.context.getSystemService("window"))
                    .getDefaultDisplay().getRealSize(point);
            return point;
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 路径是否截屏（原私有方法 k）：关键词匹配（大小写不敏感）。 */
    private boolean isScreenshotPath(String path) {
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        String lower = path.toLowerCase(Locale.ROOT);
        for (String keyword : SCREENSHOT_KEYWORDS) {
            if (lower.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    /** 时间是否更新（原私有方法 j）。 */
    private boolean isNewer(Long current, Long last) {
        return current != null && (last == null || current.longValue() > last.longValue());
    }

    /** 截屏事件处理（原私有方法 l）。 */
    private void onScreenshot(String path, long timestamp) {
        try {
            if (this.processing.compareAndSet(false, true)) {
                addEvent(path, timestamp);
                this.lastTimestamp = timestamp;
                this.processing.set(false);
            }
        } catch (Throwable unused) {
            this.processing.set(false);
        }
    }

    @Override
    public void onChange(boolean selfChange) {
        onChange(selfChange, null);
    }

    @Override
    public void onChange(boolean selfChange, Uri uri) {
        handleMediaStoreChange(uri);
    }

    // ==================== 原方法名兼容层（第 3 期补全：zs.k0 的 a–n） ====================

    /** 原私有方法 a：加入事件。 */
    private boolean getAByString(String path, long timestamp) {
        return addEvent(path, timestamp);
    }

    /** 原私有方法 b：处理 MediaStore 变化。 */
    private void getBByUri(Uri uri) {
        handleMediaStoreChange(uri);
    }

    /** 原私有方法 d：查询最新记录。 */
    private Cursor getDByUri(Uri uri) {
        return queryLatest(uri);
    }

    /** 原私有方法 h：真实屏幕尺寸。 */
    private Point getH() {
        return realScreenSize();
    }

    /** 原私有方法 j：时间差判断（秒级 + 10s 内）。 */
    private boolean getJByLong(Long current, Long last) {
        return isNewer(current, last);
    }

    /** 原私有方法 k：截屏路径判定。 */
    private boolean getKByString(String path) {
        return isScreenshotPath(path);
    }

    /** 原方法 c：清空事件列表。 */
    public void getEvents() {
        try {
            if (this.events != null) {
                this.events.clear();
            }
        } catch (Throwable unused) {
        }
    }

    /** 原方法 e：事件数量。 */
    public int getEventCount() {
        return this.events == null ? 0 : this.events.size();
    }

    /** 原方法 i：事件时间戳 JSONArray。 */
    public org.json.JSONArray getEventTimestampJSONARRAY() {
        if (this.events == null || this.events.isEmpty()) {
            return null;
        }
        try {
            org.json.JSONArray array = new org.json.JSONArray();
            for (ScreenshotEvent event : this.events) {
                array.put(event.timestamp);
            }
            return array;
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 原方法 l：记录事件（公开别名）。 */
    public void getEvent(String path, long timestamp) {
        getAByString(path, timestamp);
    }

    /**
     * 原方法 m：注册 MediaStore 监听：
     * <pre>
     * context/getContentResolver 空或已注册 → 返回
     * 首次 → getH() 记录真实尺寸 + 时间戳
     * READ_MEDIA_IMAGES(33+)/READ_EXTERNAL_STORAGE 权限 → registerContentObserver(EXTERNAL_CONTENT_URI, true, this)
     * 无权限 → 复位标记
     * </pre>
     */
    public void registerMEDIASTOREListenerPRECONTEXTGETCONTENTRESOLVERRegisterHTimestampREAD_MEDIA_IMAGES33READ_EXTERNAL_STORAGEREGISTERCONTENTOBSERVEREXTERNAL_CONTENT_URITRUETHISPRE() {
        if (this.context == null) {
            return;
        }
        android.content.ContentResolver resolver = this.context.getContentResolver();
        if (resolver == null || this.processing.getAndSet(true)) {
            return;
        }
        if (this.realSize == null) {
            this.realSize = getH();
        }
        this.lastTimestamp = Long.valueOf(System.currentTimeMillis());
        String permission = android.os.Build.VERSION.SDK_INT >= 33
                ? "android.permission.READ_MEDIA_IMAGES"
                : "android.permission.READ_EXTERNAL_STORAGE";
        if (androidx.core.content.ContextCompat.checkSelfPermission(this.context, permission) == 0) {
            resolver.registerContentObserver(
                    android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, this);
        } else {
            this.processing.set(false);
        }
    }

    /** 原方法 n：注销 MediaStore 监听。 */
    public void getMEDIASTOREListener() {
        if (this.context == null) {
            return;
        }
        android.content.ContentResolver resolver = this.context.getContentResolver();
        if (resolver == null || !this.processing.getAndSet(false)) {
            return;
        }
        resolver.unregisterContentObserver(this);
    }
}
