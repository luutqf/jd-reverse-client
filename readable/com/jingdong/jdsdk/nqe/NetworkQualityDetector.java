package com.jingdong.jdsdk.nqe;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.toolbox.GlobalExecutorService;
import com.jingdong.jdsdk.utils.NetUtils;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.oklog.OKLog;
import com.reactnativecommunity.netinfo.BroadcastReceiverConnectivityReceiver;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;

/**
 * 逆向注释：`com/jingdong/jdsdk/nqe/NetworkQualityDetector.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`booleanField10`、`longField4`、`longField5`、`longField6`、`doubleField7`。
 *
 * <h3>成员方法（16 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onReceive</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>compareTo</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>f</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>m</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>n</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>c</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>d</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>e</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>g</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>h</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>i</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>j</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>k</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>l</code></td><td>3</td></tr>
 * <tr><td>16</td><td>public</td><td><code>o</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class NetworkQualityDetector {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static double doubleField;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static double doubleField2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static double doubleField3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double doubleField5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double doubleField6;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long longField3 = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int intField13 = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deque<b> dequeField = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int intField12 = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double doubleField4 = getO();

    public class NetworkChangeReceiver extends BroadcastReceiver {
        public NetworkChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (NetUtils.isNetworkAvailable()) {
                NetworkQualityDetector.this.intField12 = 0;
                return;
            }
            NetworkQualityDetector.this.intField12 = 1;
            NetworkQualityDetector.this.n();
            if (OKLog.D) {
                OKLog.d("NetworkQualityDetector", "收到广播-本次计算网络状态为-> " + NetworkQualityDetector.this.i());
            }
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                NetworkQualityDetector.this.d();
            } catch (Throwable unused) {
            }
        }
    }

    public static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean booleanField10;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long longField4;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long longField5;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long longField6;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double doubleField7;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Long.compare(this.longField4, bVar.longField4);
        }
    }

    public NetworkQualityDetector() {
        getM();
    }

    private boolean getF() {
        if (this.longField3 == -1) {
            return this.dequeField.size() >= 5;
        }
        return System.currentTimeMillis() - this.longField3 > 30000 || this.dequeField.size() - this.intField13 > 5;
    }

    private void getM() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(BroadcastReceiverConnectivityReceiver.CONNECTIVITY_ACTION);
        JDHttpTookit.getEngine().getApplicationContext().registerReceiver(new NetworkChangeReceiver(), intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getN() {
        this.dequeField.clear();
        this.longField3 = -1L;
        this.intField13 = 0;
        this.doubleField5 = HourlyGoAddressHelper.ADDRESS_INVALID;
        this.doubleField6 = HourlyGoAddressHelper.ADDRESS_INVALID;
        doubleField = HourlyGoAddressHelper.ADDRESS_INVALID;
        doubleField2 = HourlyGoAddressHelper.ADDRESS_INVALID;
        doubleField3 = HourlyGoAddressHelper.ADDRESS_INVALID;
    }

    public void getC() {
        GlobalExecutorService.lightExecutorService().submit(new a());
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009b A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0005, B:6:0x000f, B:8:0x0013, B:11:0x001f, B:13:0x0021, B:14:0x002e, B:16:0x0034, B:18:0x0045, B:19:0x0049, B:20:0x0051, B:22:0x005a, B:24:0x005e, B:25:0x0066, B:27:0x0068, B:29:0x0074, B:31:0x007a, B:33:0x008b, B:50:0x00c4, B:52:0x00cf, B:54:0x00d4, B:56:0x00d8, B:57:0x0119, B:58:0x0127, B:53:0x00d2, B:60:0x0129, B:62:0x0136, B:64:0x013b, B:66:0x0141, B:67:0x0182, B:68:0x0190, B:63:0x0139, B:34:0x0091, B:39:0x00a2, B:41:0x00a8, B:44:0x00b0, B:47:0x00b7, B:36:0x009b), top: B:72:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0 A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0005, B:6:0x000f, B:8:0x0013, B:11:0x001f, B:13:0x0021, B:14:0x002e, B:16:0x0034, B:18:0x0045, B:19:0x0049, B:20:0x0051, B:22:0x005a, B:24:0x005e, B:25:0x0066, B:27:0x0068, B:29:0x0074, B:31:0x007a, B:33:0x008b, B:50:0x00c4, B:52:0x00cf, B:54:0x00d4, B:56:0x00d8, B:57:0x0119, B:58:0x0127, B:53:0x00d2, B:60:0x0129, B:62:0x0136, B:64:0x013b, B:66:0x0141, B:67:0x0182, B:68:0x0190, B:63:0x0139, B:34:0x0091, B:39:0x00a2, B:41:0x00a8, B:44:0x00b0, B:47:0x00b7, B:36:0x009b), top: B:72:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    public void getD() {
        double d11;
        synchronized (this.dequeField) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!getF()) {
                    if (OKLog.D) {
                        OKLog.d("NetworkQualityDetector", "不满足计算条件，等待下次时机");
                    }
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Iterator<b> it = this.dequeField.iterator();
                double d12 = 0.0d;
                while (it.hasNext()) {
                    b next = it.next();
                    long value = next.longField6;
                    if (jCurrentTimeMillis2 - value > 120000) {
                        it.remove();
                    } else {
                        double dG = getGByLong(jCurrentTimeMillis2, value);
                        next.doubleField7 = dG;
                        d12 += dG;
                    }
                }
                if (this.dequeField.size() < 5) {
                    if (OKLog.D) {
                        OKLog.d("NetworkQualityDetector", "发现此时可计算的请求数量少于5条，等待下次计算");
                    }
                    return;
                }
                double dE = getEByDouble(d12);
                this.doubleField5 = dE;
                doubleField2 = dE;
                if (dE > HourlyGoAddressHelper.ADDRESS_INVALID) {
                    double d13 = doubleField;
                    if (d13 > HourlyGoAddressHelper.ADDRESS_INVALID) {
                        double d14 = dE - d13;
                        doubleField = dE;
                        if (Math.abs(d14) < 0.01d) {
                            doubleField3 += d14;
                        } else if (Math.abs(d14) > 1.0d) {
                            doubleField3 = HourlyGoAddressHelper.ADDRESS_INVALID;
                        } else if (d14 > HourlyGoAddressHelper.ADDRESS_INVALID) {
                            d11 = doubleField3;
                            if (d11 > HourlyGoAddressHelper.ADDRESS_INVALID) {
                                doubleField3 = d11 + d14;
                            } else {
                                if (d14 < HourlyGoAddressHelper.ADDRESS_INVALID) {
                                    d11 = doubleField3;
                                    if (d11 < HourlyGoAddressHelper.ADDRESS_INVALID) {
                                        doubleField3 = d11 + d14;
                                    }
                                }
                                doubleField3 = d14;
                            }
                        } else {
                            if (d14 < HourlyGoAddressHelper.ADDRESS_INVALID) {
                                d11 = doubleField3;
                                if (d11 < HourlyGoAddressHelper.ADDRESS_INVALID) {
                                    doubleField3 = d11 + d14;
                                }
                            }
                            doubleField3 = d14;
                        }
                    } else {
                        doubleField3 = HourlyGoAddressHelper.ADDRESS_INVALID;
                    }
                } else {
                    doubleField3 = HourlyGoAddressHelper.ADDRESS_INVALID;
                }
                if (dE < 0.9d) {
                    if (doubleField3 > 0.2d) {
                        this.intField12 = 3;
                    } else {
                        this.intField12 = 2;
                    }
                    if (OKLog.D) {
                        OKLog.d("NetworkQualityDetector", "本次计算网络状态为-> " + getI() + "\n httpRtt加权中值为: " + this.doubleField6 + "ms\n 成功率为: " + this.doubleField5 + "\n 计算一次耗时: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                    }
                    this.longField3 = System.currentTimeMillis();
                    this.intField13 = this.dequeField.size();
                    return;
                }
                double dJ = getJByDouble(d12);
                if (dJ > 1220.0d) {
                    this.intField12 = 2;
                } else {
                    this.intField12 = 3;
                }
                this.doubleField6 = dJ;
                if (OKLog.D) {
                    OKLog.d("NetworkQualityDetector", "本次计算网络状态为-> " + getI() + "\n httpRtt加权中值为: " + this.doubleField6 + "ms\n 成功率为: " + this.doubleField5 + "\n 计算一次耗时: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                }
                this.longField3 = System.currentTimeMillis();
                this.intField13 = this.dequeField.size();
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    public double getEByDouble(double d11) {
        double d12 = HourlyGoAddressHelper.ADDRESS_INVALID;
        if (d11 <= HourlyGoAddressHelper.ADDRESS_INVALID) {
            return -1.0d;
        }
        for (b bVar : this.dequeField) {
            d12 += (bVar.booleanField10 ? 1.0d : 0.0d) * bVar.doubleField7;
        }
        return d12 / d11;
    }

    public double getGByLong(long value, long value12) {
        return Math.pow(this.doubleField4, (value - value12) / 1000.0d);
    }

    public int getH() {
        return this.intField12;
    }

    public String getI() {
        int index = this.intField12;
        if (index == 0) {
            return "Unknown";
        }
        if (index == 1) {
            return "Offline";
        }
        if (index != 2) {
            return index != 3 ? "" : "Good";
        }
        return "Bad";
    }

    public double getJByDouble(double d11) {
        long value;
        ArrayList arrayList = new ArrayList(this.dequeField);
        if (arrayList.isEmpty()) {
            return -1.0d;
        }
        Collections.sort(arrayList);
        double d12 = (((double) 75) / 100.0d) * d11;
        double d13 = HourlyGoAddressHelper.ADDRESS_INVALID;
        for (int index = 0; index < arrayList.size(); index++) {
            b bVar = (b) arrayList.get(index);
            if (bVar.booleanField10) {
                d13 += bVar.doubleField7;
                if (d13 >= d12) {
                    value = bVar.longField4;
                    return value;
                }
            }
        }
        value = ((b) arrayList.get(arrayList.size() - 1)).longField4;
        return value;
    }

    public void getKByException(Exception exc, long value) {
        if (OKLog.D) {
            OKLog.d("NetworkQualityDetector", "handleFailedRequestMetrics exception: " + exc + ",occurTime: " + value);
        }
        if (this.intField12 == 1) {
            return;
        }
        synchronized (this.dequeField) {
            b bVar = new b();
            bVar.booleanField10 = false;
            bVar.longField6 = value;
            this.dequeField.addFirst(bVar);
        }
        getC();
    }

    public void getLByLong(long value, long value12, long value13) {
        if (OKLog.D) {
            OKLog.d("NetworkQualityDetector", "handleSuccessRequestMetrics httpRtt: " + value + ",tcpRtt: " + value12 + ",occurTime: " + value13);
        }
        if (this.intField12 == 1) {
            return;
        }
        if (value < 10 || value > 300000) {
            value = 0;
        }
        if (value12 < 10 || value12 > 300000) {
            value12 = 0;
        }
        if (value == 0 && value12 == 0) {
            return;
        }
        synchronized (this.dequeField) {
            b bVar = new b();
            bVar.longField4 = value;
            bVar.longField5 = value12;
            bVar.booleanField10 = true;
            bVar.longField6 = value13;
            this.dequeField.addFirst(bVar);
        }
        getC();
    }

    public double getO() {
        return Math.pow(0.3d, 1.0d / ((double) 60));
    }
}
