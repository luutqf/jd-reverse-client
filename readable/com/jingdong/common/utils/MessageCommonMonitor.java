package com.jingdong.common.utils;

import android.util.Log;
import com.jd.lib.message.common.MsgConfig;
import com.jd.lib.message.common.MsgLibUtils;
import com.jd.lib.message.common.MsgRun;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.messagecenter.StationMessageUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.threadpool.ThreadManager;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * 逆向注释：`com/jingdong/common/utils/MessageCommonMonitor.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`reportMax`。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addMsg</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>addParams</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>postMonitor</code></td><td>0</td></tr>
 * <tr><td>4</td><td>protected</td><td><code>safeRun</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setInt1</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setInt2</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setLevel</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setMaxHash</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setMsg</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setReportMax</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setScene</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setSubType</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setTask</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setType</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setTask</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MessageCommonMonitor {
    private static int sAllHash;
    private static int sPostHash;
    protected String eventName;
    private final HashMap<String, String> mParams = new HashMap<>();
    private int maxHash = 100;
    public int reportMax = 200;
    private static AtomicInteger sPostCount = new AtomicInteger(0);
    private static int sHashCode = -1;

    public MessageCommonMonitor(String text) {
        this.eventName = text;
    }

    public MessageCommonMonitor addMsg(Object... objArr) {
        if (objArr == null) {
            return this;
        }
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : objArr) {
            sb2.append(obj);
            sb2.append("_");
        }
        addParams("msg", sb2.toString());
        return this;
    }

    public MessageCommonMonitor addParams(String text, String text2) {
        try {
            this.mParams.put(text, text2);
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
        return this;
    }

    public void postMonitor() {
        ThreadManager.light().post(new MsgRun() { // from class: com.jingdong.common.utils.MessageCommonMonitor.1
            @Override // com.jd.lib.message.common.MsgRun
            protected void safeRun() {
                try {
                    if (MessageCommonMonitor.sHashCode < 0) {
                        MessageCommonMonitor.sHashCode = Math.abs(StatisticsReportUtil.readDeviceUUID().hashCode()) % 100;
                        MessageCommonMonitor.sPostHash = MsgConfig.getConfigInt("CommonMonitor", MessageCommonMonitor.this.eventName + "Hash", MessageCommonMonitor.this.maxHash);
                        MessageCommonMonitor.sAllHash = MsgConfig.getConfigInt("CommonMonitor", "AllHash", MessageCommonMonitor.this.maxHash);
                    }
                    if (MessageCommonMonitor.sPostCount.getAndIncrement() <= MessageCommonMonitor.this.reportMax && MessageCommonMonitor.sPostHash > MessageCommonMonitor.sHashCode && MessageCommonMonitor.sAllHash > MessageCommonMonitor.sHashCode) {
                        BizMonitorParam bizMonitorParam = new BizMonitorParam();
                        bizMonitorParam.bizId = "1191";
                        bizMonitorParam.eventName = MessageCommonMonitor.this.eventName;
                        bizMonitorParam.page = StationMessageUtils.getPageId();
                        JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, MessageCommonMonitor.this.mParams);
                    }
                } catch (Throwable error2) {
                    error2.printStackTrace();
                }
            }
        });
    }

    public MessageCommonMonitor setInt1(long value) {
        addParams("int1", String.valueOf(value));
        return this;
    }

    public MessageCommonMonitor setInt2(long value) {
        addParams("int2", String.valueOf(value));
        return this;
    }

    public MessageCommonMonitor setLevel(String text) {
        addParams("lev", text);
        return this;
    }

    public MessageCommonMonitor setMaxHash(int index) {
        this.maxHash = index;
        addParams("maxHash", String.valueOf(index));
        return this;
    }

    public MessageCommonMonitor setMsg(String text) {
        addParams("msg", text);
        return this;
    }

    public MessageCommonMonitor setReportMax(int index) {
        this.reportMax = index;
        return this;
    }

    public MessageCommonMonitor setScene(String text) {
        addParams("scene", text);
        return this;
    }

    public MessageCommonMonitor setSubType(String text) {
        addParams("sType", text);
        return this;
    }

    public MessageCommonMonitor setTask(String text) {
        addParams(TNConstants.TASK, text);
        return this;
    }

    public MessageCommonMonitor setType(String text) {
        addParams("type", text);
        return this;
    }

    public MessageCommonMonitor setTask(Throwable error2) {
        MsgLibUtils.debugToast(error2);
        return setTask(Log.getStackTraceString(error2));
    }
}
