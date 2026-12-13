package com.jingdong.common.network;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.mobile.image.ConfigHelper;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.JdImageToolKit;
import com.jingdong.common.httpdns.DialingExecutor;
import com.jingdong.common.httpdns.GlobalExecutorService;
import com.jingdong.common.httpdns.NetworkExceptionFilter;
import com.jingdong.sdk.oklog.OKLog;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import okhttp3.Dns;

/**
 * 逆向注释：`com/jingdong/common/network/CDNRouteSelector.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DNS_TYPE_MASTER`、`DNS_TYPE_MASTER_V2`、`DNS_TYPE_UNKNOWN`、`DNS_TYPE_V4_BACKUP`、`ROUTE_TYPE_BK_DOMAIN`、`ROUTE_TYPE_HTTPDNS`、`ROUTE_TYPE_LOCAL`、`TAG`、`RUNNING_STATUS_COMPLETED`、`RUNNING_STATUS_INITIAL`、`RUNNING_STATUS_RUNNING`、`dnsType`。
 *
 * <h3>成员方法（20 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>lookup</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>clear</code></td><td>0</td></tr>
 * <tr><td>3</td><td>protected</td><td><code>dialing</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getAddress</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isFinish</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>call</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isBackDomainHealthVip</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isBackHttpDnsHealthVip</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>getBackDomainList</code></td><td>0</td></tr>
 * <tr><td>10</td><td>private</td><td><code>getHealthAddressNewFlow</code></td><td>2</td></tr>
 * <tr><td>11</td><td>private</td><td><code>getHealthAddressOldFlow</code></td><td>2</td></tr>
 * <tr><td>12</td><td>private</td><td><code>getHealthIp</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getHealthIpFromHttpDns</code></td><td>1</td></tr>
 * <tr><td>14</td><td>private</td><td><code>getHttpDNSHealthVIP</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isCndAdvancedMode</code></td><td>1</td></tr>
 * <tr><td>16</td><td>private</td><td><code>isLocalDnsDialingFinish</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>addFailedIP</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getFailingSet</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getHealthAddress</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onNetworkChange</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CDNRouteSelector implements ConnectivityChangeObserver.Event {
    public static final int DNS_TYPE_MASTER = 2;
    public static final int DNS_TYPE_MASTER_V2 = 1;
    public static final int DNS_TYPE_UNKNOWN = 0;
    public static final int DNS_TYPE_V4_BACKUP = 3;
    public static final int ROUTE_TYPE_BK_DOMAIN = 2;
    public static final int ROUTE_TYPE_HTTPDNS = 3;
    public static final int ROUTE_TYPE_LOCAL = 1;
    static Dns SYSTEM = new Dns() { // from class: com.jingdong.common.network.CDNRouteSelector.1
        @Override // okhttp3.Dns
        public List<InetAddress> lookup(String text2) throws UnknownHostException {
            if (text2 != null) {
                return Arrays.asList(InetAddress.getAllByName(text2));
            }
            throw new UnknownHostException("hostname == null");
        }
    };
    public static final String TAG = "CDNRouteSelectorV2";
    private final ConcurrentHashMap<String, DomainDialingTask> domainTaskMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, HttpDnsDialingTask> httpDnsTaskMap = new ConcurrentHashMap<>();
    private Set<String> mFailingSet = new HashSet();
    private ConcurrentHashMap<String, Long> mAvailableIPSet = new ConcurrentHashMap<>();
    private List<String> mBackUpDomains = new ArrayList();

    public abstract class BaseDialingTask implements Callable<String> {
        public static final int RUNNING_STATUS_COMPLETED = 2;
        public static final int RUNNING_STATUS_INITIAL = 0;
        public static final int RUNNING_STATUS_RUNNING = 1;
        protected String mCachedAddress;
        protected final String mDomain;
        protected int mStatus = 0;

        public BaseDialingTask(String text2) {
            this.mDomain = text2;
        }

        public synchronized void clear() {
            try {
                if (OKLog.D) {
                    OKLog.d(CDNRouteSelector.TAG, "网络切换 清除缓存 " + this.mCachedAddress);
                }
                this.mCachedAddress = null;
                this.mStatus = 0;
            } catch (Throwable error2) {
                throw error2;
            }
        }

        protected abstract String dialing();

        public synchronized String getAddress() {
            try {
                int index = this.mStatus;
                if (index == 0) {
                    this.mStatus = 1;
                    GlobalExecutorService.lightExecutorService().submit(this);
                } else if (index != 1 && !TextUtils.isEmpty(this.mCachedAddress) && CDNRouteSelector.this.getFailingSet().contains(this.mCachedAddress)) {
                    if (OKLog.D) {
                        OKLog.d(CDNRouteSelector.TAG, "DialingTask 缓存ip地址命中黑名单: " + this.mDomain + " -> " + this.mCachedAddress);
                    }
                    this.mCachedAddress = null;
                }
            } catch (Throwable error2) {
                throw error2;
            }
            return this.mCachedAddress;
        }

        public boolean isFinish() {
            return this.mStatus == 2;
        }

        @Override // java.util.concurrent.Callable
        public String call() {
            return dialing();
        }
    }

    public class DomainDialingTask extends BaseDialingTask {
        public DomainDialingTask(String text2) {
            super(text2);
        }

        /* JADX WARN: Code duplicated, block: B:109:0x02e7  */
        /* JADX WARN: Code duplicated, block: B:66:0x01ba A[Catch: all -> 0x0026, TryCatch #2 {all -> 0x0026, blocks: (B:3:0x0004, B:6:0x000a, B:9:0x002a, B:11:0x003f, B:14:0x0066, B:17:0x006e, B:18:0x007c, B:20:0x0082, B:22:0x008c, B:23:0x0094, B:25:0x0098, B:26:0x00a0, B:29:0x00a9, B:31:0x00b2, B:33:0x00b8, B:35:0x00c1, B:37:0x00c5, B:40:0x00d2, B:41:0x00f7, B:43:0x00fd, B:44:0x0122, B:47:0x0132, B:50:0x0140, B:52:0x0144, B:53:0x0161, B:73:0x01f8, B:75:0x01fe, B:78:0x020c, B:80:0x0210, B:81:0x022d, B:106:0x02d1, B:107:0x02df, B:114:0x0300, B:116:0x030c, B:112:0x02ef, B:82:0x023f, B:84:0x0243, B:85:0x0260, B:87:0x026f, B:92:0x0280, B:94:0x0284, B:97:0x02aa, B:90:0x027b, B:54:0x0175, B:56:0x0179, B:57:0x0196, B:59:0x01a5, B:64:0x01b6, B:66:0x01ba, B:71:0x01e6, B:62:0x01b1, B:119:0x0361, B:121:0x0365), top: B:130:0x0004, inners: #0, #1 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x01df  */
        /* JADX WARN: Code duplicated, block: B:71:0x01e6 A[Catch: all -> 0x0026, TryCatch #2 {all -> 0x0026, blocks: (B:3:0x0004, B:6:0x000a, B:9:0x002a, B:11:0x003f, B:14:0x0066, B:17:0x006e, B:18:0x007c, B:20:0x0082, B:22:0x008c, B:23:0x0094, B:25:0x0098, B:26:0x00a0, B:29:0x00a9, B:31:0x00b2, B:33:0x00b8, B:35:0x00c1, B:37:0x00c5, B:40:0x00d2, B:41:0x00f7, B:43:0x00fd, B:44:0x0122, B:47:0x0132, B:50:0x0140, B:52:0x0144, B:53:0x0161, B:73:0x01f8, B:75:0x01fe, B:78:0x020c, B:80:0x0210, B:81:0x022d, B:106:0x02d1, B:107:0x02df, B:114:0x0300, B:116:0x030c, B:112:0x02ef, B:82:0x023f, B:84:0x0243, B:85:0x0260, B:87:0x026f, B:92:0x0280, B:94:0x0284, B:97:0x02aa, B:90:0x027b, B:54:0x0175, B:56:0x0179, B:57:0x0196, B:59:0x01a5, B:64:0x01b6, B:66:0x01ba, B:71:0x01e6, B:62:0x01b1, B:119:0x0361, B:121:0x0365), top: B:130:0x0004, inners: #0, #1 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:66:0x01ba, please report this as an issue */
        @Override // com.jingdong.common.network.CDNRouteSelector.BaseDialingTask
        protected String dialing() {
            long jLongValue;
            long jLongValue2;
            String string;
            StringBuilder sb2;
            long jLongValue3;
            try {
                if (OKLog.D) {
                    OKLog.d(CDNRouteSelector.TAG, "DialingTask Dns查询开始: " + this.mDomain + " ===================");
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<InetAddress> listDnsLookup = CDNRouteSelector.this.dnsLookup(this.mDomain);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (OKLog.D) {
                    OKLog.d(CDNRouteSelector.TAG, "DialingTask Dns查询结束，耗时 : " + this.mDomain + " -> " + jCurrentTimeMillis2 + " ms.");
                }
                if (listDnsLookup != null && !listDnsLookup.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (InetAddress inetAddress : listDnsLookup) {
                        if (inetAddress instanceof Inet4Address) {
                            arrayList.add(inetAddress.getHostAddress());
                        } else if (inetAddress instanceof Inet6Address) {
                            arrayList2.add(inetAddress.getHostAddress());
                        }
                    }
                    String text2 = "";
                    final String text22 = !arrayList.isEmpty() ? (String) arrayList.get(0) : "";
                    final String text3 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : "";
                    if (OKLog.D) {
                        if (!TextUtils.isEmpty(text22)) {
                            OKLog.d(CDNRouteSelector.TAG, "DialingTask Dns查询结果 " + this.mDomain + " V4s : " + arrayList + "，选取第一位 : " + text22 + " 即将探测");
                        }
                        if (!TextUtils.isEmpty(text3)) {
                            OKLog.d(CDNRouteSelector.TAG, "DialingTask Dns查询结果 " + this.mDomain + " V6s : " + arrayList2 + "，选取第一位 : " + text3 + " 即将探测");
                        }
                    }
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    if (TextUtils.isEmpty(text22)) {
                        text2 = "";
                        jLongValue = 0;
                    } else if (CDNRouteSelector.this.mAvailableIPSet.contains(text22)) {
                        if (OKLog.D) {
                            OKLog.e(CDNRouteSelector.TAG, "DialingTask " + this.mDomain + " 对应v4 " + text22 + " 命中缓存结果");
                        }
                        jLongValue = ((Long) CDNRouteSelector.this.mAvailableIPSet.get(text22)).longValue();
                        text2 = "";
                    } else {
                        if (OKLog.D) {
                            OKLog.e(CDNRouteSelector.TAG, "DialingTask " + this.mDomain + " 对应v4 " + text22 + " 启动探测");
                        }
                        Future futureSubmit = GlobalExecutorService.lightExecutorService().submit(new Callable<Long>() { // from class: com.jingdong.common.network.CDNRouteSelector.DomainDialingTask.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // java.util.concurrent.Callable
                            public Long call() {
                                return Long.valueOf(DialingExecutor.connect(text22, 443, 2000));
                            }
                        });
                        if (futureSubmit != null) {
                            try {
                                jLongValue = ((Long) futureSubmit.get()).longValue();
                            } catch (Exception error11) {
                                error11.printStackTrace();
                                jLongValue = 0;
                            }
                            if (OKLog.D) {
                                OKLog.e(CDNRouteSelector.TAG, "DialingTask " + this.mDomain + " 对应v4 " + text22 + " 探测结果: " + jLongValue);
                            }
                            if (jLongValue > 0) {
                                CDNRouteSelector.this.mAvailableIPSet.put(text22, Long.valueOf(jLongValue));
                            }
                        } else {
                            jLongValue = 0;
                            if (OKLog.D) {
                                OKLog.e(CDNRouteSelector.TAG, "DialingTask " + this.mDomain + " 对应v4 " + text22 + " 探测结果: " + jLongValue);
                            }
                            if (jLongValue > 0) {
                                CDNRouteSelector.this.mAvailableIPSet.put(text22, Long.valueOf(jLongValue));
                            }
                        }
                    }
                    if (TextUtils.isEmpty(text3)) {
                        jLongValue2 = 0;
                    } else if (CDNRouteSelector.this.mAvailableIPSet.contains(text3)) {
                        if (OKLog.D) {
                            OKLog.e(CDNRouteSelector.TAG, "DialingTask " + this.mDomain + " 对应v6 " + text3 + " 命中缓存结果");
                        }
                        jLongValue2 = ((Long) CDNRouteSelector.this.mAvailableIPSet.get(text3)).longValue();
                    } else {
                        if (OKLog.D) {
                            OKLog.e(CDNRouteSelector.TAG, "DialingTask " + this.mDomain + " 对应v6 " + text3 + " 启动探测");
                        }
                        Future futureSubmit2 = GlobalExecutorService.lightExecutorService().submit(new Callable<Long>() { // from class: com.jingdong.common.network.CDNRouteSelector.DomainDialingTask.2
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // java.util.concurrent.Callable
                            public Long call() {
                                return Long.valueOf(DialingExecutor.connect(text3, 443, 2000));
                            }
                        });
                        if (futureSubmit2 != null) {
                            try {
                                jLongValue3 = ((Long) futureSubmit2.get()).longValue();
                            } catch (Exception error12) {
                                error12.printStackTrace();
                                jLongValue3 = 0;
                            }
                        } else {
                            jLongValue3 = 0;
                        }
                        if (OKLog.D) {
                            OKLog.e(CDNRouteSelector.TAG, "DialingTask " + this.mDomain + " 对应v6 " + text3 + " 探测结果: " + jLongValue3);
                        }
                        if (jLongValue3 > 0) {
                            CDNRouteSelector.this.mAvailableIPSet.put(text3, Long.valueOf(jLongValue3));
                        }
                        jLongValue2 = jLongValue3;
                    }
                    if (jLongValue <= 0 || jLongValue2 <= 0) {
                        if (jLongValue > 0) {
                            string = text22;
                        } else if (jLongValue2 > 0) {
                            sb2 = new StringBuilder();
                            sb2.append(TNConstants.LEFT_SQUARE_BRACKET);
                            sb2.append(text3);
                            sb2.append("]");
                            string = sb2.toString();
                        } else {
                            string = text2;
                        }
                    } else if (jLongValue2 - jLongValue <= 150) {
                        sb2 = new StringBuilder();
                        sb2.append(TNConstants.LEFT_SQUARE_BRACKET);
                        sb2.append(text3);
                        sb2.append("]");
                        string = sb2.toString();
                    } else {
                        string = text22;
                    }
                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                    this.mCachedAddress = string;
                    if (OKLog.D) {
                        OKLog.d(CDNRouteSelector.TAG, "DialingTask Dns探测结果 : " + this.mDomain + "【v4速度 : " + jLongValue + "，v6速度 : " + jLongValue2 + "】 探测耗时 ：" + jCurrentTimeMillis4 + "毫秒");
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("DialingTask Dns探测结果 : ");
                        sb3.append(this.mDomain);
                        sb3.append(" 最终结果 : ");
                        sb3.append(string);
                        OKLog.d(CDNRouteSelector.TAG, sb3.toString());
                    }
                    this.mStatus = 2;
                    return string;
                }
                if (OKLog.D) {
                    OKLog.e(CDNRouteSelector.TAG, "DialingTask " + this.mDomain + "Dns解析失败 :<");
                }
                this.mStatus = 2;
                return null;
            } catch (Throwable error2) {
                this.mStatus = 2;
                throw error2;
            }
        }
    }

    public static class HealthVIP {
        public int dnsType;
        public String domain;
        public int type;
        public String vip;

        public boolean isBackDomainHealthVip() {
            return this.type == 2;
        }

        public boolean isBackHttpDnsHealthVip() {
            return this.type == 3;
        }
    }

    public class HttpDnsDialingTask extends BaseDialingTask {
        private int dnsType;
        private final com.jingdong.common.httpdns.IpModel mIpModel;

        public HttpDnsDialingTask(String text2, com.jingdong.common.httpdns.IpModel ipModel) {
            super(text2);
            this.dnsType = 0;
            this.mIpModel = ipModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ IPEntry lambda$dialing$0(String text2) {
            IPEntry iPEntry = new IPEntry();
            iPEntry.f36731ip = text2;
            iPEntry.time = CDNRouteSelector.this.mAvailableIPSet.containsKey(text2) ? ((Long) CDNRouteSelector.this.mAvailableIPSet.get(text2)).longValue() : DialingExecutor.connect(text2, 443, 2000);
            this.dnsType = 3;
            return iPEntry;
        }

        /* JADX WARN: Code duplicated, block: B:90:0x023d  */
        /* JADX WARN: Instruction removed from duplicated block: B:90:0x023d, please report this as an issue */
        @Override // com.jingdong.common.network.CDNRouteSelector.BaseDialingTask
        protected String dialing() throws Throwable {
            String text2;
            String masterV2;
            long jCurrentTimeMillis;
            int index;
            IPEntry iPEntry;
            int index12;
            Future[] futureArr;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            int index13 = 2;
            try {
                if (OKLog.D) {
                    OKLog.d(CDNRouteSelector.TAG, "DialingTask 开始VIP探测: " + this.mDomain);
                }
                boolean zIsHttpDNSMaster = ConfigHelper.isHttpDNSMaster();
                if (OKLog.D) {
                    OKLog.d(CDNRouteSelector.TAG, "DialingTask HttpDNSMaster开关状态: " + zIsHttpDNSMaster);
                }
                long value = 0;
                if (zIsHttpDNSMaster) {
                    masterV2 = this.mIpModel.getMasterV2();
                    try {
                        if (!TextUtils.isEmpty(masterV2)) {
                            if (OKLog.D) {
                                OKLog.d(CDNRouteSelector.TAG, "DialingTask 开始VIP探测, masterV2: " + masterV2);
                            }
                            if (DialingExecutor.connect(masterV2, 443, 2000) > 0) {
                                this.mCachedAddress = masterV2;
                                if (OKLog.D) {
                                    OKLog.d(CDNRouteSelector.TAG, "DialingTask 探测到masterV2可用: " + masterV2);
                                }
                                this.dnsType = 1;
                                String text22 = this.mCachedAddress;
                                this.mStatus = 2;
                                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                                if (OKLog.D) {
                                    OKLog.d(CDNRouteSelector.TAG, "DialingTask HttpDns可用vip探测结果 : " + this.mDomain + " 最终结果 : " + masterV2 + "，耗时: " + jCurrentTimeMillis3);
                                }
                                return text22;
                            }
                        }
                        String master = this.mIpModel.getMaster();
                        if (!TextUtils.isEmpty(master)) {
                            if (OKLog.D) {
                                OKLog.d(CDNRouteSelector.TAG, "DialingTask 开始VIP探测, master: " + master);
                            }
                            if (DialingExecutor.connect(master, 443, 2000) > 0) {
                                this.mCachedAddress = master;
                                if (OKLog.D) {
                                    OKLog.d(CDNRouteSelector.TAG, "DialingTask 探测到master可用: " + master);
                                }
                                this.dnsType = 2;
                                String text3 = this.mCachedAddress;
                                this.mStatus = 2;
                                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis2;
                                if (OKLog.D) {
                                    OKLog.d(CDNRouteSelector.TAG, "DialingTask HttpDns可用vip探测结果 : " + this.mDomain + " 最终结果 : " + master + "，耗时: " + jCurrentTimeMillis4);
                                }
                                return text3;
                            }
                        }
                    } catch (Throwable error2) {
                        error = error2;
                        this.mStatus = index13;
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        if (OKLog.D) {
                            OKLog.d(CDNRouteSelector.TAG, "DialingTask HttpDns可用vip探测结果 : " + this.mDomain + " 最终结果 : " + masterV2 + "，耗时: " + jCurrentTimeMillis);
                        }
                        throw error;
                    }
                }
                if (this.mIpModel.getV4Backup() == null || this.mIpModel.getV4Backup().length <= 0) {
                    index = 2;
                    text2 = null;
                } else {
                    List listAsList = Arrays.asList(this.mIpModel.getV4Backup());
                    int size = listAsList.size();
                    Future[] futureArr2 = new Future[size];
                    for (int index14 = 0; index14 < listAsList.size(); index14++) {
                        final String text4 = (String) listAsList.get(index14);
                        futureArr2[index14] = GlobalExecutorService.lightExecutorService().submit(new Callable() { // from class: com.jingdong.common.network.a
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return this.field36734.lambda$dialing$0(text4);
                            }
                        });
                    }
                    ArrayList arrayList = new ArrayList();
                    int index15 = 0;
                    while (index15 < size) {
                        try {
                            iPEntry = (IPEntry) futureArr2[index15].get();
                        } catch (Throwable error3) {
                            if (OKLog.D) {
                                OKLog.e(CDNRouteSelector.TAG, "dailing error: " + error3);
                            }
                            iPEntry = null;
                        }
                        if (iPEntry != null) {
                            index12 = size;
                            futureArr = futureArr2;
                            if (iPEntry.time > value) {
                                arrayList.add(iPEntry.f36731ip);
                                CDNRouteSelector.this.mAvailableIPSet.put(iPEntry.f36731ip, Long.valueOf(iPEntry.time));
                            }
                        } else {
                            index12 = size;
                            futureArr = futureArr2;
                        }
                        index15++;
                        size = index12;
                        futureArr2 = futureArr;
                        value = 0;
                    }
                    text2 = !arrayList.isEmpty() ? (String) arrayList.get(new Random().nextInt(arrayList.size())) : null;
                    try {
                        if (!TextUtils.isEmpty(text2)) {
                            this.mCachedAddress = text2;
                        }
                        index = 2;
                    } catch (Throwable error4) {
                        error = error4;
                        masterV2 = text2;
                        index13 = 2;
                        this.mStatus = index13;
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        if (OKLog.D) {
                            OKLog.d(CDNRouteSelector.TAG, "DialingTask HttpDns可用vip探测结果 : " + this.mDomain + " 最终结果 : " + masterV2 + "，耗时: " + jCurrentTimeMillis);
                        }
                        throw error;
                    }
                }
                this.mStatus = index;
                long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (OKLog.D) {
                    OKLog.d(CDNRouteSelector.TAG, "DialingTask HttpDns可用vip探测结果 : " + this.mDomain + " 最终结果 : " + text2 + "，耗时: " + jCurrentTimeMillis5);
                }
                return text2;
            } catch (Throwable error5) {
                error = error5;
                text2 = null;
                masterV2 = text2;
                index13 = 2;
                this.mStatus = index13;
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (OKLog.D) {
                    OKLog.d(CDNRouteSelector.TAG, "DialingTask HttpDns可用vip探测结果 : " + this.mDomain + " 最终结果 : " + masterV2 + "，耗时: " + jCurrentTimeMillis);
                }
                throw error;
            }
        }
    }

    public static class IPEntry {

        /* JADX INFO: renamed from: ip, reason: collision with root package name */
        public String f36731ip;
        public long time;
    }

    private List<String> getBackDomainList() {
        List<String> list;
        synchronized (this.mBackUpDomains) {
            try {
                if (this.mBackUpDomains.isEmpty()) {
                    String cDNDomainsConfig = ConfigHelper.getCDNDomainsConfig();
                    if (OKLog.D) {
                        OKLog.d(TAG, "获取移动配置: " + cDNDomainsConfig);
                    }
                    if (!TextUtils.isEmpty(cDNDomainsConfig)) {
                        try {
                            JDJSONArray array = JDJSON.parseArray(cDNDomainsConfig);
                            for (int index = 0; index < array.size(); index++) {
                                this.mBackUpDomains.add(array.get(index).toString());
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                list = this.mBackUpDomains;
            } catch (Throwable error2) {
                throw error2;
            }
        }
        return list;
    }

    private HealthVIP getHealthAddressNewFlow(String text2, HealthVIP healthVIP) {
        int index;
        if (OKLog.D) {
            OKLog.d(TAG, "getHealthAddress 进入新流程，优先使用HttpDNS");
        }
        HealthVIP httpDNSHealthVIP = getHttpDNSHealthVIP(text2, healthVIP);
        if (httpDNSHealthVIP != null) {
            return httpDNSHealthVIP;
        }
        List<String> backDomainList = getBackDomainList();
        for (int index12 = 0; index12 < backDomainList.size(); index12++) {
            String healthIp = getHealthIp(backDomainList.get(index12));
            if (!TextUtils.isEmpty(healthIp)) {
                if (OKLog.D) {
                    OKLog.d(TAG, "getHealthAddress 域名: " + text2 + ",选取备选域名IP地址: " + backDomainList.get(index12) + " -> ip: " + healthIp);
                }
                healthVIP.vip = healthIp;
                healthVIP.domain = backDomainList.get(index12);
                index = 2;
                healthVIP.type = index;
                return healthVIP;
            }
        }
        String healthIp2 = getHealthIp(text2);
        if (!isLocalDnsDialingFinish(text2)) {
            if (OKLog.D) {
                OKLog.d(TAG, "getHealthAddress LocalDns解析任务还未完成，使用原始域名进行请求");
            }
            return null;
        }
        if (TextUtils.isEmpty(healthIp2)) {
            return null;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "getHealthAddress 选取LocalDNS IP地址: " + text2 + " -> ip: " + healthIp2);
        }
        healthVIP.vip = healthIp2;
        healthVIP.domain = text2;
        index = 1;
        healthVIP.type = index;
        return healthVIP;
    }

    private HealthVIP getHealthAddressOldFlow(String text2, HealthVIP healthVIP) {
        int index;
        if (OKLog.D) {
            OKLog.d(TAG, "getHealthAddress 使用旧流程");
        }
        String healthIp = getHealthIp(text2);
        if (!isLocalDnsDialingFinish(text2)) {
            if (OKLog.D) {
                OKLog.d(TAG, "getHealthAddress LocalDns解析任务还未完成，使用原始域名进行请求");
            }
            return null;
        }
        if (TextUtils.isEmpty(healthIp)) {
            List<String> backDomainList = getBackDomainList();
            for (int index12 = 0; index12 < backDomainList.size(); index12++) {
                String healthIp2 = getHealthIp(backDomainList.get(index12));
                if (!TextUtils.isEmpty(healthIp2)) {
                    if (OKLog.D) {
                        OKLog.d(TAG, "getHealthAddress 域名: " + text2 + ",选取备选域名IP地址: " + backDomainList.get(index12) + " -> ip: " + healthIp2);
                    }
                    healthVIP.vip = healthIp2;
                    healthVIP.domain = backDomainList.get(index12);
                    index = 2;
                }
            }
            HealthVIP httpDNSHealthVIP = getHttpDNSHealthVIP(text2, healthVIP);
            if (httpDNSHealthVIP != null) {
                return httpDNSHealthVIP;
            }
            return null;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "getHealthAddress 选取LocalDNS IP地址: " + text2 + " -> ip: " + healthIp);
        }
        healthVIP.vip = healthIp;
        healthVIP.domain = text2;
        index = 1;
        healthVIP.type = index;
        return healthVIP;
    }

    private String getHealthIp(String text2) {
        try {
            if (!this.domainTaskMap.containsKey(text2)) {
                this.domainTaskMap.put(text2, new DomainDialingTask(text2));
            }
            return this.domainTaskMap.get(text2).getAddress();
        } catch (Throwable unused) {
            return null;
        }
    }

    private HttpDnsDialingTask getHealthIpFromHttpDns(String text2) {
        try {
            com.jingdong.common.httpdns.IpModel ipModelByHost = getIpModelByHost(text2, true);
            if (ipModelByHost != null && !this.httpDnsTaskMap.containsKey(text2)) {
                this.httpDnsTaskMap.put(text2, new HttpDnsDialingTask(text2, ipModelByHost));
            }
            return this.httpDnsTaskMap.get(text2);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    private HealthVIP getHttpDNSHealthVIP(String text2, HealthVIP healthVIP) {
        HttpDnsDialingTask healthIpFromHttpDns = getHealthIpFromHttpDns(text2);
        if (healthIpFromHttpDns == null) {
            return null;
        }
        String address = healthIpFromHttpDns.getAddress();
        if (TextUtils.isEmpty(address)) {
            return null;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "getHealthAddress 域名: " + text2 + "，选取HttpDns备选VIP -> " + address + "dnsType: " + healthIpFromHttpDns.dnsType);
        }
        healthVIP.vip = address;
        healthVIP.domain = text2;
        healthVIP.type = 3;
        healthVIP.dnsType = healthIpFromHttpDns.dnsType;
        return healthVIP;
    }

    public static boolean isCndAdvancedMode(String text2) {
        return MobileConfigHelper.isCDNAdvancedModeEnable() && MobileConfigHelper.isSupportCDNAdvancedMode(text2);
    }

    private boolean isLocalDnsDialingFinish(String text2) {
        if (this.domainTaskMap.containsKey(text2)) {
            return this.domainTaskMap.get(text2).isFinish();
        }
        return false;
    }

    public void addFailedIP(String text2, Exception exc) {
        if (TextUtils.isEmpty(text2) || exc == null) {
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "检测到ip地址 " + text2 + " 发生异常 " + exc);
        }
        if (!this.mFailingSet.contains(text2) && NetworkExceptionFilter.filter(exc)) {
            if (OKLog.D) {
                OKLog.d(TAG, "属于特定的异常类型，将故障ip " + text2 + " 加入到黑名单中");
            }
            this.mFailingSet.add(text2);
            this.mAvailableIPSet.remove(text2);
        }
        if (this.mFailingSet.contains(text2) || DialingExecutor.isHealthIP(text2)) {
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "不属于特定的异常类型，对 " + text2 + " 进行探测后不可用，将其加入到黑名单中");
        }
        this.mFailingSet.add(text2);
        this.mAvailableIPSet.remove(text2);
    }

    List<InetAddress> dnsLookup(final String text2) {
        try {
            return (List) GlobalExecutorService.lightExecutorService().submit(new Callable<List<InetAddress>>() { // from class: com.jingdong.common.network.CDNRouteSelector.2
                @Override // java.util.concurrent.Callable
                public List<InetAddress> call() {
                    try {
                        return CDNRouteSelector.SYSTEM.lookup(text2);
                    } catch (Throwable error2) {
                        error2.printStackTrace();
                        return null;
                    }
                }
            }).get(250L, TimeUnit.MILLISECONDS);
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
            return null;
        }
    }

    public Set<String> getFailingSet() {
        return this.mFailingSet;
    }

    public HealthVIP getHealthAddress(String text2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HealthVIP healthVIP = new HealthVIP();
        try {
            boolean zIsDNSNewFlow = ConfigHelper.isDNSNewFlow();
            if (OKLog.D) {
                OKLog.d(TAG, "getHealthAddress CdnNewFlow开关状态: " + zIsDNSNewFlow);
            }
            return zIsDNSNewFlow ? getHealthAddressNewFlow(text2, healthVIP) : getHealthAddressOldFlow(text2, healthVIP);
        } finally {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (OKLog.D) {
                OKLog.d(TAG, "getHealthAddress 域名: " + text2 + "最终 VIP -> " + healthVIP.vip + ",耗时: " + jCurrentTimeMillis2 + "毫秒");
            }
        }
    }

    com.jingdong.common.httpdns.IpModel getIpModelByHost(String text2, boolean flag) {
        return JdImageToolKit.getEngine().getHttpDnsDependency().getIpModelByHost(text2, flag);
    }

    @Override // com.jingdong.common.network.ConnectivityChangeObserver.Event
    public void onNetworkChange() {
        try {
            this.domainTaskMap.clear();
        } catch (Throwable unused) {
        }
        try {
            this.httpDnsTaskMap.clear();
        } catch (Throwable unused2) {
        }
        this.mAvailableIPSet.clear();
        this.mFailingSet.clear();
    }
}
