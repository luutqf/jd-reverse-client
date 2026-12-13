package com.jingdong.common.utils;

import android.app.Activity;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Message;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.permission.PermissionHelper;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/InteractionServicesUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`SOUND_SERVICE`、`mSoundHandle`。
 *
 * <h3>成员方法（20 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>handleMessage</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>findAudioRecord</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setRun</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>start</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>7</td><td>private</td><td><code>getSoundService</code></td><td>0</td></tr>
 * <tr><td>8</td><td>private</td><td><code>startSoundService</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>stopSoundService</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getData</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setListener</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>startService</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>stopService</code></td><td>1</td></tr>
 * <tr><td>14</td><td>private</td><td><code>startSoundService</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onCanceled</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onDenied</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onGranted</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onIgnored</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>onOpenSetting</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>startService</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class InteractionServicesUtil {
    public static final int SOUND_SERVICE = 1001;
    private static final String TAG = "InteractionServicesUtil";
    private static InteractionServicesUtil mInstance;
    private static int[] mSampleRates = {8000, 11025, 22050, 44100};
    private int mSoundBufferSize;
    private SoundThread mSoundThread = null;
    private SoundListener mSoundListener = null;
    private double mSoundDb = HourlyGoAddressHelper.ADDRESS_INVALID;
    public Handler mSoundHandle = new Handler() { // from class: com.jingdong.common.utils.InteractionServicesUtil.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            InteractionServicesUtil.this.mSoundDb = Double.parseDouble(message.obj.toString());
        }
    };

    public interface SoundListener {
        void onEnd();
    }

    class SoundThread extends Thread {
        private int mInterval;
        private Handler mhandle;
        private boolean isRun = false;
        private AudioRecord audioRecord = findAudioRecord();

        public SoundThread(Handler handler, int index) {
            this.mhandle = handler;
            this.mInterval = index;
        }

        public AudioRecord findAudioRecord() {
            int index;
            short[] sArr;
            short s11;
            int index12;
            int index13 = 3;
            int[] iArr = InteractionServicesUtil.mSampleRates;
            int length = iArr.length;
            int index14 = 0;
            while (index14 < length) {
                int index15 = iArr[index14];
                short[] sArr2 = {2, 3};
                int index16 = 0;
                while (index16 < 2) {
                    short s12 = sArr2[index16];
                    short[] sArr3 = new short[index13];
                    // fill-array-data instruction
                    sArr3[0] = 1;
                    sArr3[1] = 16;
                    sArr3[2] = 12;
                    int index17 = 0;
                    while (index17 < index13) {
                        short s13 = sArr3[index17];
                        try {
                            InteractionServicesUtil.this.mSoundBufferSize = AudioRecord.getMinBufferSize(index15, s13, s12);
                            if (InteractionServicesUtil.this.mSoundBufferSize != -2) {
                                index = index17;
                                sArr = sArr3;
                                s11 = s12;
                                index12 = index16;
                                try {
                                    AudioRecord audioRecord = new AudioRecord(1, index15, s13, s12, InteractionServicesUtil.this.mSoundBufferSize);
                                    if (audioRecord.getState() == 1) {
                                        return audioRecord;
                                    }
                                } catch (Exception unused) {
                                    continue;
                                }
                            } else {
                                index = index17;
                                sArr = sArr3;
                                s11 = s12;
                                index12 = index16;
                            }
                        } catch (Exception unused2) {
                        }
                        index17 = index + 1;
                        s12 = s11;
                        sArr3 = sArr;
                        index16 = index12;
                        index13 = 3;
                    }
                    index16++;
                    index13 = 3;
                }
                index14++;
                index13 = 3;
            }
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            AudioRecord audioRecord = this.audioRecord;
            if (audioRecord == null) {
                if (OKLog.D) {
                    OKLog.d(InteractionServicesUtil.TAG, " AudioRecord is null! ");
                    return;
                }
                return;
            }
            audioRecord.startRecording();
            int index = InteractionServicesUtil.this.mSoundBufferSize;
            short[] sArr = new short[index];
            while (this.isRun) {
                int index12 = this.audioRecord.read(sArr, 0, InteractionServicesUtil.this.mSoundBufferSize);
                long value = 0;
                for (int index13 = 0; index13 < index; index13++) {
                    short s11 = sArr[index13];
                    value += (long) (s11 * s11);
                }
                double d11 = value / ((double) index12);
                double dLog10 = Math.log10(d11) * 10.0d;
                if (d11 < HourlyGoAddressHelper.ADDRESS_INVALID || dLog10 < HourlyGoAddressHelper.ADDRESS_INVALID) {
                    dLog10 = 0.0d;
                }
                this.mhandle.sendMessage(this.mhandle.obtainMessage(1, Double.valueOf(dLog10)));
                try {
                    Thread.sleep(this.mInterval);
                } catch (InterruptedException unused) {
                }
            }
            this.audioRecord.stop();
            this.audioRecord.release();
            this.audioRecord = null;
        }

        public void setRun(boolean flag) {
            this.isRun = flag;
        }

        @Override // java.lang.Thread
        public void start() {
            this.isRun = true;
            super.start();
        }
    }

    public static InteractionServicesUtil getInstance() {
        if (mInstance == null) {
            mInstance = new InteractionServicesUtil();
        }
        return mInstance;
    }

    private double getSoundService() {
        return this.mSoundDb;
    }

    private void startSoundService() {
        startSoundService(150);
    }

    private void stopSoundService() {
        SoundThread soundThread = this.mSoundThread;
        if (soundThread != null) {
            soundThread.setRun(false);
            this.mSoundThread.interrupt();
            this.mSoundThread = null;
        }
    }

    public Object getData(int index) {
        if (index == 1001) {
            return Double.valueOf(getSoundService());
        }
        return null;
    }

    public void setListener(SoundListener soundListener) {
        this.mSoundListener = soundListener;
    }

    public void startService(int index) {
        if (index == 1001) {
            startSoundService();
        }
    }

    public void stopService(int index) {
        if (index == 1001) {
            stopSoundService();
        }
    }

    private void startSoundService(final int index) {
        if (this.mSoundThread != null) {
            stopSoundService();
        }
        if (index <= 0) {
            index = 150;
        }
        Activity activity = (Activity) BaseFrameUtil.getInstance().getCurrentMyActivity();
        if (activity == null || !PermissionHelper.hasGrantedRecordAudio(activity, PermissionHelper.generateBundle("jdwebview", InteractionServicesUtil.class.getSimpleName(), "startSoundServiceUtil"), new PermissionHelper.PermissionResultCallBack() { // from class: com.jingdong.common.utils.InteractionServicesUtil.1
            @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
            public void onCanceled() {
            }

            @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
            public void onDenied() {
            }

            @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
            public void onGranted() {
                InteractionServicesUtil interactionServicesUtil = InteractionServicesUtil.this;
                InteractionServicesUtil interactionServicesUtil2 = InteractionServicesUtil.this;
                interactionServicesUtil.mSoundThread = interactionServicesUtil2.new SoundThread(interactionServicesUtil2.mSoundHandle, index);
                InteractionServicesUtil.this.mSoundThread.start();
            }

            @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
            public void onIgnored() {
            }

            @Override // com.jingdong.common.permission.PermissionHelper.PermissionResultCallBack
            public void onOpenSetting() {
            }
        })) {
            return;
        }
        SoundThread soundThread = new SoundThread(this.mSoundHandle, index);
        this.mSoundThread = soundThread;
        soundThread.start();
    }

    public void startService(int index, int index12) {
        if (index == 1001) {
            startSoundService(index12);
        }
    }
}
