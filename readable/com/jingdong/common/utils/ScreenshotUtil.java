package com.jingdong.common.utils;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.JDPicUploader.JDPicUploader;
import com.jingdong.common.ActivityManagerUtil;
import com.jingdong.common.entity.personal.PersonalConstants;
import com.jingdong.common.login.SafetyManager;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.Call;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * 逆向注释：`com/jingdong/common/utils/ScreenshotUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（29 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onPixelCopyFinished</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>finish</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onFail</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>collectResult</code></td><td>3</td></tr>
 * <tr><td>7</td><td>private</td><td><code>currentScreenshotActivity</code></td><td>0</td></tr>
 * <tr><td>8</td><td>private</td><td><code>drawWithCanvas</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>errorDetails</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>fallbackToCanvas</code></td><td>7</td></tr>
 * <tr><td>11</td><td>public</td><td><code>removeCallback</code></td><td>0</td></tr>
 * <tr><td>12</td><td>private</td><td><code>requestPixelCopy</code></td><td>6</td></tr>
 * <tr><td>13</td><td>private</td><td><code>retryOrFail</code></td><td>8</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setCallback</code></td><td>1</td></tr>
 * <tr><td>15</td><td>private</td><td><code>takeScreenshotInternal</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>upload</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onFailure</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>bitmapToBytes</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>takeScreenshot</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>onResult</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>takeScreenshotAndUpload</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>onResult</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>takeScreenshot</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>takeScreenshotAndUpload</code></td><td>3</td></tr>
 * <tr><td>26</td><td>public</td><td><code>upload</code></td><td>4</td></tr>
 * <tr><td>27</td><td>public</td><td><code>takeScreenshotAndUpload</code></td><td>5</td></tr>
 * <tr><td>28</td><td>public</td><td><code>takeScreenshotAndUpload</code></td><td>4</td></tr>
 * <tr><td>29</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ScreenshotUtil {
    private static final int PIXEL_COPY_RETRY_COUNT = 3;
    private static final long PIXEL_COPY_RETRY_DELAY_MS = 50;
    private static final String TAG = "ScreenshotUtil";
    private static ScreenshotListener mCallback;

    /* JADX INFO: renamed from: com.jingdong.common.utils.ScreenshotUtil$4, reason: invalid class name */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ Bitmap val$bitmap;
        final /* synthetic */ ScreenshotResultCallback val$callback;
        final /* synthetic */ int val$retry;
        final /* synthetic */ View val$view;
        final /* synthetic */ Window val$window;

        AnonymousClass4(Window window, Bitmap bitmap, Activity activity, ScreenshotResultCallback screenshotResultCallback, int index, View view) {
            this.val$window = window;
            this.val$bitmap = bitmap;
            this.val$activity = activity;
            this.val$callback = screenshotResultCallback;
            this.val$retry = index;
            this.val$view = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$1(Activity activity, final ScreenshotResultCallback screenshotResultCallback, final Bitmap bitmap, int index, Window window, View view, int index12) {
            if (index12 == 0) {
                activity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.utils.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        screenshotResultCallback.onResult(bitmap, null);
                    }
                });
                return;
            }
            OKLog.d(ScreenshotUtil.TAG, "PixelCopy failed, code=" + index12 + ", retry left=" + index);
            ScreenshotUtil screenshotUtil = ScreenshotUtil.this;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("PixelCopy failed: code=");
            sb2.append(index12);
            screenshotUtil.fallbackToCanvas(activity, window, view, bitmap, screenshotResultCallback, index, new IllegalStateException(sb2.toString()));
        }

        @Override // java.lang.Runnable
        public void run() {
            IllegalArgumentException illegalArgumentException;
            StringBuilder sb2;
            String text;
            try {
                final Window window = this.val$window;
                final Bitmap bitmap = this.val$bitmap;
                final Activity activity = this.val$activity;
                final ScreenshotResultCallback screenshotResultCallback = this.val$callback;
                final int index = this.val$retry;
                final View view = this.val$view;
                PixelCopy.request(window, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.jingdong.common.utils.f0
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int index12) {
                        this.field37820.lambda$run$1(activity, screenshotResultCallback, bitmap, index, window, view, index12);
                    }
                }, new Handler(Looper.getMainLooper()));
            } catch (IllegalArgumentException error11) {
                illegalArgumentException = error11;
                sb2 = new StringBuilder();
                text = "PixelCopy request failed: ";
                sb2.append(text);
                sb2.append(illegalArgumentException.getMessage());
                sb2.append(", retry left=");
                sb2.append(this.val$retry);
                OKLog.d(ScreenshotUtil.TAG, sb2.toString());
                ScreenshotUtil.this.fallbackToCanvas(this.val$activity, this.val$window, this.val$view, this.val$bitmap, this.val$callback, this.val$retry, illegalArgumentException);
            } catch (Throwable error2) {
                illegalArgumentException = error2;
                sb2 = new StringBuilder();
                text = "takeScreenshot failed: ";
                sb2.append(text);
                sb2.append(illegalArgumentException.getMessage());
                sb2.append(", retry left=");
                sb2.append(this.val$retry);
                OKLog.d(ScreenshotUtil.TAG, sb2.toString());
                ScreenshotUtil.this.fallbackToCanvas(this.val$activity, this.val$window, this.val$view, this.val$bitmap, this.val$callback, this.val$retry, illegalArgumentException);
            }
        }
    }

    public interface ScreenshotCallback {
        void onResult(Bitmap bitmap);
    }

    public interface ScreenshotListener {
        void onResult(Bitmap bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface ScreenshotResultCallback {
        void onResult(Bitmap bitmap, Throwable error2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class StageReporter {
        private final AtomicBoolean reported = new AtomicBoolean();
        private final String stage;

        StageReporter(String text) {
            this.stage = text;
        }

        void report(Throwable error2) {
            if (this.reported.compareAndSet(false, true)) {
                ScreenshotUtil.collectResult(this.stage, error2 == null ? "1" : "0", ScreenshotUtil.errorDetails(error2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class TimeoutUploadCallback implements UploadCallback, Runnable {
        private volatile Call call;
        private final TraceUploadCallback callback;
        private final long timeoutMillis;
        private final String traceId;
        private final Handler handler = new Handler(Looper.getMainLooper());
        private final long startTimeMillis = SystemClock.elapsedRealtime();
        private final AtomicReference<String> stage = new AtomicReference<>("Screenshot");

        TimeoutUploadCallback(String text, long value, TraceUploadCallback traceUploadCallback) {
            this.traceId = text;
            this.timeoutMillis = value;
            this.callback = traceUploadCallback;
        }

        private void finish(String text, Throwable error2, boolean flag) {
            String andSet = this.stage.getAndSet(null);
            if (andSet == null) {
                return;
            }
            this.handler.removeCallbacks(this);
            try {
                Call call = this.call;
                if (flag && call != null) {
                    call.cancel();
                }
            } catch (Throwable error3) {
                OKLog.e(ScreenshotUtil.TAG, error3.toString());
            }
            ScreenshotUtil.collectResult(andSet, error2 == null ? "1" : "0", ScreenshotUtil.errorDetails(error2));
            try {
                TraceUploadCallback traceUploadCallback = this.callback;
                if (traceUploadCallback != null) {
                    if (error2 == null) {
                        traceUploadCallback.onSuccess(text, this.traceId);
                    } else {
                        traceUploadCallback.onFail(error2, this.traceId);
                    }
                }
            } catch (Throwable error4) {
                OKLog.e(ScreenshotUtil.TAG, error4.toString());
            }
        }

        boolean isFinished() {
            if (this.stage.get() != null && SystemClock.elapsedRealtime() - this.startTimeMillis >= this.timeoutMillis) {
                run();
            }
            return this.stage.get() == null;
        }

        @Override // com.jingdong.common.utils.ScreenshotUtil.UploadCallback
        public void onFail(Throwable error2) {
            if (isFinished()) {
                return;
            }
            if (error2 == null) {
                error2 = new IllegalStateException("Upload failed without a cause");
            }
            finish(null, error2, false);
        }

        void onRequest(Call call) {
            this.call = call;
            if (isFinished()) {
                if (call != null) {
                    call.cancel();
                }
            } else if (call == null) {
                onFail(new IllegalStateException("Upload SDK returned no request"));
            }
        }

        boolean onScreenshot(Bitmap bitmap, Throwable error2) {
            if (isFinished()) {
                return false;
            }
            if (bitmap == null) {
                if (error2 == null) {
                    error2 = new IllegalStateException("Screenshot returned no bitmap or error");
                }
                onFail(error2);
                return false;
            }
            if (!androidx.lifecycle.i.a(this.stage, "Screenshot", "upload")) {
                return false;
            }
            ScreenshotUtil.collectResult("Screenshot", "1", "");
            return !isFinished();
        }

        @Override // com.jingdong.common.utils.ScreenshotUtil.UploadCallback
        public void onSuccess(String text) {
            if (isFinished()) {
                return;
            }
            finish(text, null, false);
        }

        @Override // java.lang.Runnable
        public void run() {
            finish(null, new TimeoutException("Screenshot/upload timed out after " + this.timeoutMillis + "ms"), true);
        }
    }

    public interface TraceUploadCallback {
        void onFail(Throwable error2, String text);

        void onSuccess(String text, String text2);
    }

    public interface UploadCallback {
        void onFail(Throwable error2);

        void onSuccess(String text);
    }

    public static void collectResult(String text, String text2, String text3) {
        try {
            HashMap map = new HashMap();
            map.put(TNConstants.STAGE, text);
            map.put("result", text2);
            map.put("errorMsg", text3);
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "1291";
            bizMonitorParam.eventName = PersonalConstants.FUNCTION_ID_SCREEN_SHOT;
            bizMonitorParam.page = "screenshot_utils_monitor_android";
            JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, map);
        } catch (Throwable unused) {
        }
    }

    private static Activity currentScreenshotActivity() {
        try {
            return ActivityManagerUtil.getScreenManager().currentActivity();
        } catch (Throwable error2) {
            collectResult("Screenshot", "0", errorDetails(error2));
            throw error2;
        }
    }

    private Throwable drawWithCanvas(View view, Bitmap bitmap) {
        try {
            view.draw(new Canvas(bitmap));
            return null;
        } catch (Throwable error2) {
            OKLog.e(TAG, "Canvas draw failed: " + error2);
            return error2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String errorDetails(Throwable error2) {
        if (error2 == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        error2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fallbackToCanvas(final Activity activity, final Window window, final View view, final Bitmap bitmap, final ScreenshotResultCallback screenshotResultCallback, final int index, final Throwable error2) {
        activity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.utils.z
            @Override // java.lang.Runnable
            public final void run() {
                this.field37921.lambda$fallbackToCanvas$2(view, bitmap, screenshotResultCallback, activity, window, index, error2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fallbackToCanvas$2(View view, Bitmap bitmap, ScreenshotResultCallback screenshotResultCallback, Activity activity, Window window, int index, Throwable error2) {
        Throwable thDrawWithCanvas = drawWithCanvas(view, bitmap);
        if (thDrawWithCanvas != null) {
            retryOrFail(activity, window, view, bitmap, screenshotResultCallback, index, error2, thDrawWithCanvas);
        } else {
            OKLog.d(TAG, "Canvas fallback success");
            screenshotResultCallback.onResult(bitmap, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$retryOrFail$3(Activity activity, Window window, View view, Bitmap bitmap, ScreenshotResultCallback screenshotResultCallback, int index) {
        requestPixelCopy(activity, window, view, bitmap, screenshotResultCallback, index - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$takeScreenshot$1(StageReporter stageReporter, ScreenshotCallback screenshotCallback, Bitmap bitmap, Throwable error2) {
        stageReporter.report(error2);
        screenshotCallback.onResult(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$takeScreenshotAndUpload$0(TimeoutUploadCallback timeoutUploadCallback, String text, JDPicUploader.LOGIN_TYPE login_type, Bitmap bitmap, Throwable error2) {
        if (timeoutUploadCallback.onScreenshot(bitmap, error2)) {
            try {
                upload(text, login_type, bitmap, timeoutUploadCallback);
            } catch (Throwable error3) {
                timeoutUploadCallback.onFail(error3);
            }
        }
    }

    public static void removeCallback() {
        mCallback = null;
    }

    private void requestPixelCopy(Activity activity, Window window, View view, Bitmap bitmap, ScreenshotResultCallback screenshotResultCallback, int index) {
        ThreadManager.light().post(new AnonymousClass4(window, bitmap, activity, screenshotResultCallback, index, view));
    }

    private void retryOrFail(final Activity activity, final Window window, final View view, final Bitmap bitmap, final ScreenshotResultCallback screenshotResultCallback, final int index, Throwable error2, Throwable error3) {
        if (index > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.jingdong.common.utils.b0
                @Override // java.lang.Runnable
                public final void run() {
                    this.field37803.lambda$retryOrFail$3(activity, window, view, bitmap, screenshotResultCallback, index);
                }
            }, PIXEL_COPY_RETRY_DELAY_MS);
            return;
        }
        final IllegalStateException illegalStateException = new IllegalStateException("Screenshot failed: PixelCopy and Canvas failed after 4 attempts, activity=" + activity.getClass().getName(), error2);
        illegalStateException.addSuppressed(error3);
        activity.runOnUiThread(new Runnable() { // from class: com.jingdong.common.utils.c0
            @Override // java.lang.Runnable
            public final void run() {
                screenshotResultCallback.onResult(null, illegalStateException);
            }
        });
    }

    public static void setCallback(ScreenshotListener screenshotListener) {
        mCallback = screenshotListener;
    }

    private void takeScreenshotInternal(Activity activity, ScreenshotResultCallback screenshotResultCallback) {
        if (screenshotResultCallback == null) {
            return;
        }
        if (activity == null) {
            screenshotResultCallback.onResult(null, new IllegalStateException("Screenshot failed: current Activity is null"));
            return;
        }
        Window window = activity.getWindow();
        if (window == null) {
            screenshotResultCallback.onResult(null, new IllegalStateException("Screenshot failed: Window is null, activity=" + activity.getClass().getName()));
            return;
        }
        View decorView = window.getDecorView();
        if (decorView == null) {
            screenshotResultCallback.onResult(null, new IllegalStateException("Screenshot failed: DecorView is null, activity=" + activity.getClass().getName()));
            return;
        }
        if (decorView.getWidth() > 0 && decorView.getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(decorView.getWidth(), decorView.getHeight(), Bitmap.Config.ARGB_8888);
            if (Build.VERSION.SDK_INT >= 26) {
                requestPixelCopy(activity, window, decorView, bitmapCreateBitmap, screenshotResultCallback, 3);
                return;
            }
            OKLog.d(TAG, "Current SDK is lower than Android 8.");
            Throwable thDrawWithCanvas = drawWithCanvas(decorView, bitmapCreateBitmap);
            screenshotResultCallback.onResult(thDrawWithCanvas == null ? bitmapCreateBitmap : null, thDrawWithCanvas);
            return;
        }
        screenshotResultCallback.onResult(null, new IllegalStateException("Screenshot failed: invalid DecorView size, width=" + decorView.getWidth() + ", height=" + decorView.getHeight() + ", activity=" + activity.getClass().getName()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void upload(final Bitmap bitmap, final UploadCallback uploadCallback) {
        final StageReporter stageReporter = new StageReporter("upload");
        if (bitmap == null) {
            stageReporter.report(new IllegalArgumentException("Upload input bitmap is null; request was not submitted"));
            if (uploadCallback != null) {
                uploadCallback.onFail(new NullPointerException("bitmap is null"));
                return;
            }
            return;
        }
        try {
            ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.ScreenshotUtil.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (JDPicUploader.submit(JDPicUploader.newRequestBuilder().appKey("0b0350ae701a4c4eb9fb52a4cdf820ad").loginType(JDPicUploader.LOGIN_TYPE.LOGIN_TYPE_APP).cookie(SafetyManager.getCookies()).fileContent(ScreenshotUtil.this.bitmapToBytes(bitmap)).client("Android").build(), new JDPicUploader.RequestListener() { // from class: com.jingdong.common.utils.ScreenshotUtil.5.1
                            @Override // com.jingdong.app.mall.bundle.JDPicUploader.JDPicUploader.RequestListener
                            public void onFailure(JDPicUploader.UploadRequest uploadRequest, Throwable error2) {
                                stageReporter.report(error2 != null ? error2 : new IllegalStateException("Upload failed without a cause"));
                                OKLog.d(ScreenshotUtil.TAG, "上传失败" + error2.toString());
                                uploadCallback.onFail(error2);
                            }

                            @Override // com.jingdong.app.mall.bundle.JDPicUploader.JDPicUploader.RequestListener
                            public void onSuccess(JDPicUploader.UploadResponse uploadResponse) {
                                stageReporter.report(uploadResponse == null ? new NullPointerException("uploadResponse is null") : null);
                                OKLog.d(ScreenshotUtil.TAG, "上传成功http://img11.360buyimg.com/pop/" + uploadResponse.msg);
                                uploadCallback.onSuccess("http://img11.360buyimg.com/pop/" + uploadResponse.msg);
                            }
                        }) == null) {
                            stageReporter.report(new IllegalStateException("Upload SDK returned no request"));
                        }
                    } catch (Throwable error2) {
                        stageReporter.report(error2);
                        OKLog.e(ScreenshotUtil.TAG, error2.toString());
                        UploadCallback uploadCallback2 = uploadCallback;
                        if (uploadCallback2 != null) {
                            uploadCallback2.onFail(error2);
                        }
                    }
                }
            });
        } catch (Throwable error2) {
            stageReporter.report(error2);
            throw error2;
        }
    }

    public byte[] bitmapToBytes(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public void takeScreenshot(Activity activity, final ScreenshotCallback screenshotCallback) {
        if (screenshotCallback == null) {
            return;
        }
        final StageReporter stageReporter = new StageReporter("Screenshot");
        try {
            takeScreenshotInternal(activity, new ScreenshotResultCallback() { // from class: com.jingdong.common.utils.a0
                @Override // com.jingdong.common.utils.ScreenshotUtil.ScreenshotResultCallback
                public final void onResult(Bitmap bitmap, Throwable error2) {
                    ScreenshotUtil.lambda$takeScreenshot$1(stageReporter, screenshotCallback, bitmap, error2);
                }
            });
        } catch (Throwable error2) {
            stageReporter.report(error2);
            throw error2;
        }
    }

    @Deprecated
    public void takeScreenshotAndUpload(final UploadCallback uploadCallback) {
        takeScreenshot(currentScreenshotActivity(), new ScreenshotCallback() { // from class: com.jingdong.common.utils.ScreenshotUtil.1
            @Override // com.jingdong.common.utils.ScreenshotUtil.ScreenshotCallback
            public void onResult(Bitmap bitmap) {
                if (ScreenshotUtil.mCallback != null) {
                    ScreenshotUtil.mCallback.onResult(bitmap);
                }
                if (bitmap != null) {
                    ScreenshotUtil.this.upload(bitmap, uploadCallback);
                    return;
                }
                UploadCallback uploadCallback2 = uploadCallback;
                if (uploadCallback2 != null) {
                    uploadCallback2.onFail(new NullPointerException("bitmap is null"));
                }
            }
        });
    }

    public static void takeScreenshot(ScreenshotCallback screenshotCallback) {
        new ScreenshotUtil().takeScreenshot(currentScreenshotActivity(), screenshotCallback);
    }

    public static void takeScreenshotAndUpload(final String text, final JDPicUploader.LOGIN_TYPE login_type, final UploadCallback uploadCallback) {
        OKLog.d(TAG, "takeScreenshotAndUpload Current appkey:" + text);
        takeScreenshot(new ScreenshotCallback() { // from class: com.jingdong.common.utils.ScreenshotUtil.2
            @Override // com.jingdong.common.utils.ScreenshotUtil.ScreenshotCallback
            public void onResult(Bitmap bitmap) {
                if (bitmap != null) {
                    ScreenshotUtil.upload(text, login_type, bitmap, uploadCallback);
                    return;
                }
                UploadCallback uploadCallback2 = uploadCallback;
                if (uploadCallback2 != null) {
                    uploadCallback2.onFail(new NullPointerException("bitmap is null"));
                }
            }
        });
    }

    public static void upload(final String text, final JDPicUploader.LOGIN_TYPE login_type, final Bitmap bitmap, final UploadCallback uploadCallback) {
        final TimeoutUploadCallback timeoutUploadCallback = uploadCallback instanceof TimeoutUploadCallback ? (TimeoutUploadCallback) uploadCallback : null;
        StageReporter stageReporter = timeoutUploadCallback == null ? new StageReporter("upload") : null;
        if (bitmap == null) {
            if (stageReporter != null) {
                stageReporter.report(new IllegalArgumentException("Upload input bitmap is null; request was not submitted"));
            }
            if (uploadCallback != null) {
                uploadCallback.onFail(new NullPointerException("bitmap is null"));
                return;
            }
            return;
        }
        final StageReporter stageReporter2 = stageReporter;
        try {
            ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.ScreenshotUtil.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        TimeoutUploadCallback timeoutUploadCallback2 = timeoutUploadCallback;
                        if (timeoutUploadCallback2 == null || !timeoutUploadCallback2.isFinished()) {
                            JDPicUploader.UploadRequest uploadRequestBuild = JDPicUploader.newRequestBuilder().appKey(text).loginType(login_type).cookie(SafetyManager.getCookies()).fileContent(new ScreenshotUtil().bitmapToBytes(bitmap)).client("Android").build();
                            TimeoutUploadCallback timeoutUploadCallback3 = timeoutUploadCallback;
                            if (timeoutUploadCallback3 == null || !timeoutUploadCallback3.isFinished()) {
                                Call callSubmit = JDPicUploader.submit(uploadRequestBuild, new JDPicUploader.RequestListener() { // from class: com.jingdong.common.utils.ScreenshotUtil.6.1
                                    @Override // com.jingdong.app.mall.bundle.JDPicUploader.JDPicUploader.RequestListener
                                    public void onFailure(JDPicUploader.UploadRequest uploadRequest, Throwable error2) {
                                        StageReporter stageReporter3 = stageReporter2;
                                        if (stageReporter3 != null) {
                                            stageReporter3.report(error2 != null ? error2 : new IllegalStateException("Upload failed without a cause"));
                                        }
                                        OKLog.d(ScreenshotUtil.TAG, "上传失败" + error2.toString());
                                        OKLog.d(ScreenshotUtil.TAG, "Current appkey: " + text);
                                        uploadCallback.onFail(error2);
                                    }

                                    @Override // com.jingdong.app.mall.bundle.JDPicUploader.JDPicUploader.RequestListener
                                    public void onSuccess(JDPicUploader.UploadResponse uploadResponse) {
                                        StageReporter stageReporter3 = stageReporter2;
                                        if (stageReporter3 != null) {
                                            stageReporter3.report(uploadResponse == null ? new NullPointerException("uploadResponse is null") : null);
                                        }
                                        OKLog.d(ScreenshotUtil.TAG, "上传成功http://img11.360buyimg.com/pop/" + uploadResponse.msg);
                                        OKLog.d(ScreenshotUtil.TAG, "Current appkey: " + text);
                                        uploadCallback.onSuccess("http://img11.360buyimg.com/pop/" + uploadResponse.msg);
                                    }
                                });
                                TimeoutUploadCallback timeoutUploadCallback4 = timeoutUploadCallback;
                                if (timeoutUploadCallback4 != null) {
                                    timeoutUploadCallback4.onRequest(callSubmit);
                                } else if (callSubmit == null) {
                                    stageReporter2.report(new IllegalStateException("Upload SDK returned no request"));
                                }
                            }
                        }
                    } catch (Throwable error2) {
                        StageReporter stageReporter3 = stageReporter2;
                        if (stageReporter3 != null) {
                            stageReporter3.report(error2);
                        }
                        OKLog.e(ScreenshotUtil.TAG, error2.toString());
                        UploadCallback uploadCallback2 = uploadCallback;
                        if (uploadCallback2 != null) {
                            uploadCallback2.onFail(error2);
                        }
                    }
                }
            });
        } catch (Throwable error2) {
            if (stageReporter != null) {
                stageReporter.report(error2);
            }
            throw error2;
        }
    }

    public static void takeScreenshotAndUpload(final String text, final JDPicUploader.LOGIN_TYPE login_type, String text2, long value, TraceUploadCallback traceUploadCallback) {
        final TimeoutUploadCallback timeoutUploadCallback = new TimeoutUploadCallback(text2, value, traceUploadCallback);
        try {
            if (timeoutUploadCallback.isFinished()) {
                return;
            }
            if (!timeoutUploadCallback.handler.postDelayed(timeoutUploadCallback, Math.min(value, Long.MAX_VALUE - SystemClock.uptimeMillis()))) {
                throw new IllegalStateException("Cannot schedule upload timeout");
            }
            new ScreenshotUtil().takeScreenshotInternal(ActivityManagerUtil.getScreenManager().currentActivity(), new ScreenshotResultCallback() { // from class: com.jingdong.common.utils.d0
                @Override // com.jingdong.common.utils.ScreenshotUtil.ScreenshotResultCallback
                public final void onResult(Bitmap bitmap, Throwable error2) {
                    ScreenshotUtil.lambda$takeScreenshotAndUpload$0(timeoutUploadCallback, text, login_type, bitmap, error2);
                }
            });
        } catch (Throwable error2) {
            timeoutUploadCallback.onFail(error2);
        }
    }

    public static void takeScreenshotAndUpload(String text, JDPicUploader.LOGIN_TYPE login_type, final String text2, final TraceUploadCallback traceUploadCallback) {
        takeScreenshotAndUpload(text, login_type, new UploadCallback() { // from class: com.jingdong.common.utils.ScreenshotUtil.3
            @Override // com.jingdong.common.utils.ScreenshotUtil.UploadCallback
            public void onFail(Throwable error2) {
                TraceUploadCallback traceUploadCallback2 = traceUploadCallback;
                if (traceUploadCallback2 != null) {
                    traceUploadCallback2.onFail(error2, text2);
                }
            }

            @Override // com.jingdong.common.utils.ScreenshotUtil.UploadCallback
            public void onSuccess(String text3) {
                TraceUploadCallback traceUploadCallback2 = traceUploadCallback;
                if (traceUploadCallback2 != null) {
                    traceUploadCallback2.onSuccess(text3, text2);
                }
            }
        });
    }
}
