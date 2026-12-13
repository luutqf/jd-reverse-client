package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.common.entity.JDReminderNewEntity;
import com.jingdong.common.web.IRouterParams;
import com.jingdong.jdsdk.constant.JDReminderConstant;
import com.jingdong.jdsdk.constant.JshopConst;
import com.jingdong.jdsdk.network.toolbox.FileService;
import com.jingdong.jdsdk.utils.MyCountdownTimer;
import com.jingdong.sdk.oklog.OKLog;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JDMiaoShaUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MIAOSHA_BEGINING`、`MIAOSHA_FINISH`、`MIAOSHA_WILLBEGIN`、`TAG`。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>checkReminder</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getTwoDaysAgoTimeMillis</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getWareInfoStyle</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isExistWareInfoStyle</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>readFileData</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>readInputStream</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>countdownCancel</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getCountdownTime</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isStop</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>resetTime</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setCountdown</code></td><td>3</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onFinish</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onTick</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setHMS</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>toHMS</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDMiaoShaUtil {
    public static final int MIAOSHA_BEGINING = 2;
    public static final int MIAOSHA_FINISH = 3;
    public static final int MIAOSHA_WILLBEGIN = 1;
    public static final String TAG = "JDMiaoSha";
    private MyCountdownTimer myCountdownTimer;
    private int what = 2;
    private boolean isStop = true;

    public interface CountDownListener {
        void changed(MyCountdownTimer myCountdownTimer, long value, long[] jArr, int index);

        boolean finish(MyCountdownTimer myCountdownTimer, long value, int index);
    }

    public static void checkReminder(IRouterParams iRouterParams) {
        if (iRouterParams != null) {
            JSONObject json2 = new JSONObject();
            JSONArray jsonArray = new JSONArray();
            JSONArray jsonArray2 = new JSONArray();
            ArrayList<JDReminderNewEntity> allRemindersByBusinessTypeAndTime = JDReminderNewUtils.getAllRemindersByBusinessTypeAndTime(JDReminderConstant.BUSINESS_TYPE_SECKILL, getTwoDaysAgoTimeMillis());
            ArrayList<JDReminderNewEntity> allRemindersByBusinessTypeAndTime2 = JDReminderNewUtils.getAllRemindersByBusinessTypeAndTime(JDReminderConstant.BUSUNESS_TYPE_SECKILL_BRAND, getTwoDaysAgoTimeMillis());
            for (int index = 0; index < allRemindersByBusinessTypeAndTime.size(); index++) {
                try {
                    jsonArray.put(allRemindersByBusinessTypeAndTime.get(index).getIdentificationId() + "_" + allRemindersByBusinessTypeAndTime.get(index).getStartTimeMillis());
                } catch (Exception error11) {
                    error11.printStackTrace();
                }
            }
            for (int index12 = 0; index12 < allRemindersByBusinessTypeAndTime2.size(); index12++) {
                jsonArray2.put(allRemindersByBusinessTypeAndTime2.get(index12).getIdentificationId());
            }
            json2.put("wareId", jsonArray);
            json2.put(JshopConst.JSHOP_ACTIVITY_IDS, jsonArray2);
            iRouterParams.onCallBack(json2);
            return;
        }
        iRouterParams.onCallBack("1");
    }

    public static long getTwoDaysAgoTimeMillis() {
        return System.currentTimeMillis() - 172800000;
    }

    public static String getWareInfoStyle() {
        return readFileData(FileService.getDirectory(6).getDir().getAbsolutePath() + "/WareInfoStyle");
    }

    public static boolean isExistWareInfoStyle() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(FileService.getDirectory(6).getDir().getAbsolutePath());
        sb2.append("/WareInfoStyle");
        return !TextUtils.isEmpty(readFileData(sb2.toString()));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0044 A[Catch: IOException -> 0x003a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x003a, blocks: (B:27:0x0036, B:33:0x0044), top: B:42:0x0003 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    private static String readFileData(String text2) throws Throwable {
        Object r11 = "";
        Object text22 = 0;
        text22 = 0;
        text22 = 0;
        text22 = 0;
        try {
            try {
                try {
                    if (TextUtils.isEmpty(text2)) {
                        return "";
                    }
                    FileInputStream fileInputStream = new FileInputStream(text2);
                    try {
                        text22 = new String(readInputStream(fileInputStream));
                        try {
                            fileInputStream.close();
                        } catch (IOException error11) {
                            error11.printStackTrace();
                        }
                        r11 = text22;
                    } catch (FileNotFoundException error12) {
                        error4 = error12;
                        text22 = fileInputStream;
                        error4.printStackTrace();
                        if (text22 != 0) {
                            text22.close();
                            text22 = text22;
                        }
                    } catch (Exception error13) {
                        error4 = error13;
                        text22 = fileInputStream;
                        error4.printStackTrace();
                        if (text22 != 0) {
                            text22.close();
                            text22 = text22;
                        }
                    } catch (Throwable error2) {
                        error = error2;
                        text22 = fileInputStream;
                        if (text22 != 0) {
                            try {
                                text22.close();
                            } catch (IOException error14) {
                                error14.printStackTrace();
                            }
                        }
                        throw error;
                    }
                    return r11;
                } catch (IOException error15) {
                    error15.printStackTrace();
                }
            } catch (FileNotFoundException error16) {
                error4 = error16;
            } catch (Exception error17) {
                error4 = error17;
            }
            error4.printStackTrace();
            if (text22 != 0) {
                text22.close();
                text22 = text22;
            }
            return r11;
        } catch (Throwable error3) {
            error = error3;
        }
    }

    private static byte[] readInputStream(FileInputStream fileInputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bytes = new byte[1024];
            while (true) {
                int index = fileInputStream.read(bytes);
                if (index == -1) {
                    fileInputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bytes, 0, index);
            }
        } catch (Exception error11) {
            error11.printStackTrace();
            return null;
        }
    }

    public void countdownCancel() {
        MyCountdownTimer myCountdownTimer = this.myCountdownTimer;
        if (myCountdownTimer != null) {
            this.isStop = true;
            myCountdownTimer.cancel(2);
            this.myCountdownTimer.cancel(1);
            this.myCountdownTimer.cancel(3);
        }
    }

    public long getCountdownTime(long value, long value12) {
        if (value > 0) {
            this.what = 1;
            return value;
        }
        if (value12 > 0 && value < 0) {
            this.what = 2;
            return value12;
        }
        if (value12 >= 0 || value >= 0) {
            return 0L;
        }
        this.what = 3;
        return 1L;
    }

    public boolean isStop() {
        return this.isStop;
    }

    public void resetTime(long value) {
        MyCountdownTimer myCountdownTimer = this.myCountdownTimer;
        if (myCountdownTimer == null || value <= 0) {
            return;
        }
        this.isStop = false;
        myCountdownTimer.reset(value, 1000L, this.what);
    }

    public void setCountdown(long value, final long value12, final CountDownListener countDownListener) {
        long countdownTime = getCountdownTime(value, value12);
        OKLog.d("JDMiaoSha", " -->>setCountdown countdownTime=" + countdownTime);
        MyCountdownTimer myCountdownTimer = this.myCountdownTimer;
        if (myCountdownTimer == null) {
            this.myCountdownTimer = new MyCountdownTimer(countdownTime, 1000L, this.what) { // from class: com.jingdong.common.utils.JDMiaoShaUtil.1
                @Override // com.jingdong.jdsdk.utils.MyCountdownTimer
                public void onFinish(int index) {
                    CountDownListener countDownListener2 = countDownListener;
                    if (countDownListener2 != null) {
                        countDownListener2.finish(this, value12, index);
                    }
                    JDMiaoShaUtil.this.countdownCancel();
                }

                @Override // com.jingdong.jdsdk.utils.MyCountdownTimer
                public void onTick(long value13, int index) {
                    long[] hms = JDMiaoShaUtil.this.toHMS(value13);
                    CountDownListener countDownListener2 = countDownListener;
                    if (countDownListener2 != null) {
                        countDownListener2.changed(this, value13, hms, index);
                    }
                }
            }.start();
        } else {
            myCountdownTimer.reset(countdownTime, 1000L, this.what);
        }
        this.isStop = false;
    }

    public void setHMS(long value) {
        MyCountdownTimer myCountdownTimer = this.myCountdownTimer;
        if (myCountdownTimer != null) {
            myCountdownTimer.reset(value, 1000L, this.what);
        }
    }

    public long[] toHMS(long value) {
        long value12 = value / 1000;
        long value13 = (value12 / 60) / 60;
        long value14 = ((value - (3600000 * value13)) / 1000) / 60;
        long value15 = (value12 - (3600 * value13)) - (60 * value14);
        if (value13 < 0) {
            value13 = 0;
        }
        if (value14 < 0) {
            value14 = 0;
        }
        if (value15 < 0) {
            value15 = 0;
        }
        return new long[]{value13, value14, value15};
    }
}
