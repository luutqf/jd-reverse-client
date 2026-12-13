package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.sdk.dialingtest.JdDTSdk;
import java.util.LinkedList;
import java.util.Queue;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/ActiveTestUtils.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`isEnable`、`probeCount`、`probePeriod`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getSlowRequestProbeConfig</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>triggerEvent</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ActiveTestUtils {
    private static volatile ActiveTestUtils instance;
    private volatile SlowRequestProbeConfig slowRequestProbeConfig;
    private final Queue<Long> timestamps = new LinkedList();

    private static class SlowRequestProbeConfig {
        public boolean isEnable;
        public int probeCount;
        public int probePeriod;

        private SlowRequestProbeConfig() {
        }
    }

    private ActiveTestUtils() {
    }

    public static ActiveTestUtils getInstance() {
        if (instance == null) {
            synchronized (ActiveTestUtils.class) {
                try {
                    if (instance == null) {
                        instance = new ActiveTestUtils();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    private SlowRequestProbeConfig getSlowRequestProbeConfig() {
        if (this.slowRequestProbeConfig == null) {
            boolean zEquals = TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDImage", "reqProbe", "enableSlowReqProbe", "0"), "1");
            int index = Integer.parseInt(JDMobileConfig.getInstance().getConfig("JDImage", "reqProbe", "slowReqProbeCnt", "5"));
            int index12 = Integer.parseInt(JDMobileConfig.getInstance().getConfig("JDImage", "reqProbe", "slowReqProbePeriod", "60000"));
            SlowRequestProbeConfig slowRequestProbeConfig = new SlowRequestProbeConfig();
            slowRequestProbeConfig.isEnable = zEquals;
            slowRequestProbeConfig.probeCount = index;
            slowRequestProbeConfig.probePeriod = index12;
            this.slowRequestProbeConfig = slowRequestProbeConfig;
        }
        return this.slowRequestProbeConfig;
    }

    public void triggerEvent() {
        Long lPeek;
        synchronized (this.timestamps) {
            try {
                SlowRequestProbeConfig slowRequestProbeConfig = getSlowRequestProbeConfig();
                if (!slowRequestProbeConfig.isEnable) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.timestamps.add(Long.valueOf(jCurrentTimeMillis));
                while (!this.timestamps.isEmpty() && (lPeek = this.timestamps.peek()) != null && lPeek.longValue() < jCurrentTimeMillis - ((long) slowRequestProbeConfig.probePeriod)) {
                    this.timestamps.poll();
                }
                if (this.timestamps.size() >= slowRequestProbeConfig.probeCount) {
                    JdDTSdk.doActiveTestImmediately();
                }
            } catch (Exception unused) {
            }
        }
    }
}
