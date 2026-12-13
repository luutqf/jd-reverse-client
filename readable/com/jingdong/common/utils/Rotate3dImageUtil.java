package com.jingdong.common.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.jingdong.app.util.image.JDDisplayImageOptions;
import com.jingdong.app.util.image.assist.JDFailReason;
import com.jingdong.app.util.image.listener.JDImageLoadingProgressListener;
import com.jingdong.app.util.image.listener.JDSimpleImageLoadingListener;
import com.jingdong.common.helper.PDHelper;
import com.jingdong.jdsdk.JdSdk;
import java.util.Iterator;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/utils/Rotate3dImageUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`lastExpoIndex`。
 *
 * <h3>成员方法（20 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onLoadingComplete</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>handleMessage</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onAccuracyChanged</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onSensorChanged</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>create</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isSupportRotate3d</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>loadAllImage</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onLoadingFailed</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>showImage</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isActivity</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isRegister</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onDestroy</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>register</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setImageUrls</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setImageView</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setMtaParam</code></td><td>3</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setOnLoadCompletedListener</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setOnlyImage</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>supportHighQuality</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>unRegister</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class Rotate3dImageUtil {
    private static final float FLIP_DEGREE = 20.0f;
    private static final float NS2S = 1.0E-9f;
    private static final String TAG = "Rotate3dImageUtil";
    private static final int what = 111;
    private Sensor gyroscopeSensor;
    private List<String> imageUrls;
    private ImageView imageView;
    private boolean isSupportRote3d;
    private int loadCount;
    private Context mContext;
    private SensorManager mSensorManager;
    Bitmap mTempBitmap;
    private OnLoadCompletedListener onLoadCompletedListener;
    private String pageName;
    private String skuId;
    private String skuTag;
    private long timestamp;
    private int imageCount = 0;
    private boolean loadFail = false;
    private float minDegree = -1.0f;
    private int lastIndex = -1;
    private boolean isDestroy = false;
    private boolean isRegister = false;
    private boolean forceShow = false;
    public int lastExpoIndex = -1;
    private JDSimpleImageLoadingListener jdSimpleImageLoadingListener = new JDSimpleImageLoadingListener() { // from class: com.jingdong.common.utils.Rotate3dImageUtil.1
        @Override // com.jingdong.app.util.image.listener.JDSimpleImageLoadingListener, com.jingdong.app.util.image.listener.JDImageLoadingListener
        public void onLoadingComplete(String text2, View view, Bitmap bitmap) {
            ImageView imageView;
            Rotate3dImageUtil rotate3dImageUtil = Rotate3dImageUtil.this;
            if (rotate3dImageUtil.isDestroy || bitmap == null || (imageView = rotate3dImageUtil.imageView) == null) {
                return;
            }
            imageView.setImageBitmap(bitmap);
            Bitmap bitmap2 = Rotate3dImageUtil.this.mTempBitmap;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                Rotate3dImageUtil.this.mTempBitmap.recycle();
            }
            Rotate3dImageUtil.this.mTempBitmap = bitmap;
        }
    };
    private JDDisplayImageOptions options = new JDDisplayImageOptions().bitmapConfig(Bitmap.Config.RGB_565);
    private Handler handler = new Handler() { // from class: com.jingdong.common.utils.Rotate3dImageUtil.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Rotate3dImageUtil rotate3dImageUtil = Rotate3dImageUtil.this;
            if (rotate3dImageUtil.isDestroy || message.what != 111 || rotate3dImageUtil.imageView == null || !rotate3dImageUtil.isRegister()) {
                return;
            }
            Rotate3dImageUtil.this.showImage(((Float) message.obj).floatValue());
        }
    };
    private MySensorEventListener mMySensorEventListener = new MySensorEventListener();
    private float[] angle = new float[3];
    private float[] degree = new float[3];

    class MySensorEventListener implements SensorEventListener {
        MySensorEventListener() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int index) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 4) {
                Rotate3dImageUtil rotate3dImageUtil = Rotate3dImageUtil.this;
                long value = rotate3dImageUtil.timestamp;
                if (value != 0) {
                    float floatValue11 = (sensorEvent.timestamp - value) * Rotate3dImageUtil.NS2S;
                    float[] fArr = rotate3dImageUtil.angle;
                    float floatValue12 = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    float floatValue13 = floatValue12 + (fArr2[0] * floatValue11);
                    fArr[0] = floatValue13;
                    fArr[1] = fArr[1] + (fArr2[1] * floatValue11);
                    fArr[2] = fArr[2] + (fArr2[2] * floatValue11);
                    rotate3dImageUtil.degree[0] = (float) Math.toDegrees(floatValue13);
                    Rotate3dImageUtil rotate3dImageUtil2 = Rotate3dImageUtil.this;
                    rotate3dImageUtil2.degree[1] = (float) Math.toDegrees(rotate3dImageUtil2.angle[1]);
                    Rotate3dImageUtil rotate3dImageUtil3 = Rotate3dImageUtil.this;
                    rotate3dImageUtil3.degree[2] = (float) Math.toDegrees(rotate3dImageUtil3.angle[2]);
                    Rotate3dImageUtil rotate3dImageUtil4 = Rotate3dImageUtil.this;
                    Handler handler = rotate3dImageUtil4.handler;
                    handler.sendMessage(handler.obtainMessage(111, Float.valueOf(rotate3dImageUtil4.degree[1])));
                }
                Rotate3dImageUtil.this.timestamp = sensorEvent.timestamp;
            }
        }
    }

    public interface OnLoadCompletedListener {
        void onLoadCompleted(boolean flag);
    }

    private Rotate3dImageUtil(Context context) {
        this.isSupportRote3d = false;
        this.mContext = context;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.mSensorManager = sensorManager;
        if (sensorManager != null) {
            Sensor defaultSensor = sensorManager.getDefaultSensor(4);
            this.gyroscopeSensor = defaultSensor;
            boolean flag = defaultSensor != null;
            this.isSupportRote3d = flag;
            if (flag && this.options != null && supportHighQuality()) {
                this.options.bitmapConfig(Bitmap.Config.ARGB_8888);
            }
        }
    }

    public static Rotate3dImageUtil create(Context context) {
        return new Rotate3dImageUtil(context);
    }

    public static boolean isSupportRotate3d(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        return (sensorManager == null || sensorManager.getDefaultSensor(4) == null) ? false : true;
    }

    private void loadAllImage() {
        this.loadCount = 0;
        this.loadFail = false;
        if (this.isSupportRote3d) {
            Iterator<String> it = this.imageUrls.iterator();
            while (it.hasNext()) {
                JDImageUtils.loadImageToDiskCache(it.next(), new JDSimpleImageLoadingListener() { // from class: com.jingdong.common.utils.Rotate3dImageUtil.3
                    @Override // com.jingdong.app.util.image.listener.JDSimpleImageLoadingListener, com.jingdong.app.util.image.listener.JDImageLoadingListener
                    public void onLoadingComplete(String text2, View view, Bitmap bitmap) {
                        OnLoadCompletedListener onLoadCompletedListener;
                        Rotate3dImageUtil rotate3dImageUtil = Rotate3dImageUtil.this;
                        int index = rotate3dImageUtil.loadCount + 1;
                        rotate3dImageUtil.loadCount = index;
                        if (rotate3dImageUtil.loadFail || index != rotate3dImageUtil.imageCount || (onLoadCompletedListener = rotate3dImageUtil.onLoadCompletedListener) == null) {
                            return;
                        }
                        onLoadCompletedListener.onLoadCompleted(true);
                    }

                    @Override // com.jingdong.app.util.image.listener.JDSimpleImageLoadingListener, com.jingdong.app.util.image.listener.JDImageLoadingListener
                    public void onLoadingFailed(String text2, View view, JDFailReason jDFailReason) {
                        Rotate3dImageUtil rotate3dImageUtil = Rotate3dImageUtil.this;
                        rotate3dImageUtil.loadFail = true;
                        OnLoadCompletedListener onLoadCompletedListener = rotate3dImageUtil.onLoadCompletedListener;
                        if (onLoadCompletedListener != null) {
                            onLoadCompletedListener.onLoadCompleted(false);
                        }
                    }
                });
            }
        } else {
            OnLoadCompletedListener onLoadCompletedListener = this.onLoadCompletedListener;
            if (onLoadCompletedListener != null) {
                onLoadCompletedListener.onLoadCompleted(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    public void showImage(float floatValue11) {
        List<String> list;
        float floatValue12;
        int index;
        int index12 = this.imageCount;
        if (index12 == 0 || (list = this.imageUrls) == null) {
            return;
        }
        float floatValue13 = this.minDegree;
        if (floatValue13 != -1.0f) {
            if (floatValue11 < floatValue13) {
                this.minDegree = floatValue11;
            } else if (floatValue11 > floatValue13 + 40.0f) {
                floatValue12 = floatValue11 - 40.0f;
            }
            index = (int) (((floatValue11 - this.minDegree) * index12) / 40.0f);
            if (index < 0) {
                index = 0;
            } else if (index >= index12) {
                index = index12 - 1;
            }
            if (this.forceShow && index == this.lastIndex) {
                return;
            }
            this.forceShow = false;
            JDImageUtils.loadImage(list.get(index), this.options, this.jdSimpleImageLoadingListener, (JDImageLoadingProgressListener) null);
            this.lastIndex = index;
            if (TextUtils.isEmpty(this.pageName)) {
            }
            if ((index != 0 || index == this.imageCount - 1) && this.lastExpoIndex != index) {
                this.lastExpoIndex = index;
                PDHelper.onExposure(this.pageName, this.skuId, "Productdetail_3DPanoramaEffect", null, null, this.skuTag);
            }
            return;
        }
        floatValue12 = floatValue11 - 20.0f;
        this.minDegree = floatValue12;
        index = (int) (((floatValue11 - this.minDegree) * index12) / 40.0f);
        if (index < 0) {
            index = 0;
        } else if (index >= index12) {
            index = index12 - 1;
        }
        if (this.forceShow) {
        }
        this.forceShow = false;
        JDImageUtils.loadImage(list.get(index), this.options, this.jdSimpleImageLoadingListener, (JDImageLoadingProgressListener) null);
        this.lastIndex = index;
        if (TextUtils.isEmpty(this.pageName)) {
            if (index != 0) {
            }
            this.lastExpoIndex = index;
            PDHelper.onExposure(this.pageName, this.skuId, "Productdetail_3DPanoramaEffect", null, null, this.skuTag);
        }
    }

    public boolean isActivity() {
        return this.imageCount > 0;
    }

    public boolean isRegister() {
        return this.isRegister;
    }

    public void onDestroy() {
        this.isDestroy = true;
        unRegister();
        this.mSensorManager = null;
        this.mMySensorEventListener = null;
        this.imageView = null;
        List<String> list = this.imageUrls;
        if (list != null) {
            list.clear();
            this.imageUrls = null;
        }
        this.mTempBitmap = null;
    }

    public synchronized void register() {
        SensorManager sensorManager;
        if (!this.isDestroy && (sensorManager = this.mSensorManager) != null && this.isSupportRote3d) {
            if (!this.isRegister) {
                sensorManager.registerListener(this.mMySensorEventListener, this.gyroscopeSensor, 1);
                this.isRegister = true;
                this.forceShow = true;
                Handler handler = this.handler;
                if (handler != null) {
                    handler.sendMessage(handler.obtainMessage(111, Float.valueOf(0.0f)));
                }
            }
        }
    }

    public Rotate3dImageUtil setImageUrls(List<String> list) {
        if (list != null) {
            this.imageUrls = list;
            this.imageCount = list.size();
            loadAllImage();
        } else {
            this.imageCount = 0;
        }
        return this;
    }

    public Rotate3dImageUtil setImageView(ImageView imageView) {
        if (imageView != null) {
            this.imageView = imageView;
        }
        return this;
    }

    public void setMtaParam(String text2, String text22, String text3) {
        this.pageName = text2;
        this.skuId = text22;
        this.skuTag = text3;
    }

    public void setOnLoadCompletedListener(OnLoadCompletedListener onLoadCompletedListener) {
        this.onLoadCompletedListener = onLoadCompletedListener;
    }

    public Rotate3dImageUtil setOnlyImage(List<String> list) {
        if (list != null) {
            this.imageUrls = list;
            this.imageCount = list.size();
        }
        return this;
    }

    public boolean supportHighQuality() {
        long value;
        ActivityManager activityManager = (ActivityManager) JdSdk.getInstance().getApplication().getSystemService("activity");
        if (activityManager != null) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            value = memoryInfo.totalMem;
        } else {
            value = 0;
        }
        return value > -2147483648L;
    }

    public synchronized void unRegister() {
        MySensorEventListener mySensorEventListener;
        this.isRegister = false;
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null && (mySensorEventListener = this.mMySensorEventListener) != null) {
            sensorManager.unregisterListener(mySensorEventListener);
        }
    }
}
