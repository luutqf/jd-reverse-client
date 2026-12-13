package com.jingdong.jdsdk.network.utils;

import android.text.TextUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.bundle.mobileConfig.JDMoblieConfigListener;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.sdk.jdhttpdns.JDHttpDnsToolkit;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/utils/JDDnsUtil.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CONFIG_DNS_VIP_V6`、`CONFIG_HTTPDNS`、`CONFIG_IMAGE_DNS`、`CONFIG_IMAGE_V6`、`KEY_DNS_VIP`、`KEY_DNS_VIP_V6`、`KEY_HTTP_DNS`、`KEY_IMAGE_DNS`、`KEY_IMAGE_V6`、`SCOPE_NAME`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onConfigUpdate</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isImageDnsControlEnable</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isImageV6Enable</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isNeedUseIp</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isNetworkDnsControlEnable</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>preloadHttpDnsIp</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setDnsControl</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>shouldOpenDnsControl</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDDnsUtil {
    public static final String CONFIG_DNS_VIP_V6 = "dnsvipV6";
    public static final String CONFIG_HTTPDNS = "httpdns";
    public static final String CONFIG_IMAGE_DNS = "imageDNS";
    public static final String CONFIG_IMAGE_V6 = "imageV6Flag";
    public static final String KEY_DNS_VIP = "dnsvip";
    public static final String KEY_DNS_VIP_V6 = "dnsvip_v6";
    public static final String KEY_HTTP_DNS = "httpdns";
    public static final String KEY_IMAGE_DNS = "imageDNS";
    public static final String KEY_IMAGE_V6 = "imageV6Flag";
    public static final String SCOPE_NAME = "JDHttpToolKit";
    private static final String TAG = "JDDnsUtil";
    private static final String[] defaultNetworkDomains = {Configuration.getUniformHost(), Configuration.PERSONAL_CONFIG_HOST, Configuration.COMMUNITY_HOST, "api-ai.jd.com"};
    private static final String[] defaultNetworkDomainsDebug = {Configuration.getUniformHost(), Configuration.PERSONAL_CONFIG_HOST, Configuration.COMMUNITY_HOST, "api.m.jd.care", "beta-api.m.jd.com", "api-ai.jd.com"};
    private static volatile JDDnsUtil instance;
    private boolean isImageDnsControlEnable;
    private boolean isImageV6Enable;
    private boolean isNetworkDnsControlEnable;
    private JDMoblieConfigListener mJdMobileConfigListener = new AnonymousClass1();

    /* JADX INFO: renamed from: com.jingdong.jdsdk.network.utils.JDDnsUtil$1, reason: invalid class name */
    class AnonymousClass1 implements JDMoblieConfigListener {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onConfigUpdate$0() {
            if (OKLog.D) {
                OKLog.d(JDDnsUtil.TAG, "JDMobileConfig on loaded.");
            }
            if (JDDnsUtil.this.shouldOpenDnsControl()) {
                JDDnsUtil.this.preloadHttpDnsIp();
            }
        }

        @Override // com.jingdong.app.mall.bundle.mobileConfig.JDMoblieConfigListener
        public void onConfigUpdate() {
            ThreadManager.light().post(new Runnable() { // from class: com.jingdong.jdsdk.network.utils.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.field40398.lambda$onConfigUpdate$0();
                }
            });
        }
    }

    private JDDnsUtil() {
        JDMobileConfig.getInstance().registerListener(this.mJdMobileConfigListener);
    }

    public static JDDnsUtil getInstance() {
        if (instance == null) {
            synchronized (JDDnsUtil.class) {
                try {
                    if (instance == null) {
                        instance = new JDDnsUtil();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    public boolean isImageDnsControlEnable() {
        if (NetworkXConfig.isXTime()) {
            return false;
        }
        return this.isImageDnsControlEnable;
    }

    public boolean isImageV6Enable() {
        return this.isImageV6Enable;
    }

    public boolean isNeedUseIp(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        for (String text22 : Configuration.isBeta() ? defaultNetworkDomainsDebug : defaultNetworkDomains) {
            if (TextUtils.equals(text2, text22)) {
                return true;
            }
        }
        return false;
    }

    public boolean isNetworkDnsControlEnable() {
        if (NetworkXConfig.isXTime()) {
            return false;
        }
        return this.isNetworkDnsControlEnable;
    }

    public void preloadHttpDnsIp() {
        JDHttpDnsToolkit.getInstance().startDomainResolve("preload");
    }

    public void setDnsControl(boolean flag) {
        this.isNetworkDnsControlEnable = flag;
        this.isImageDnsControlEnable = flag;
    }

    public boolean shouldOpenDnsControl() {
        String config;
        String config2;
        boolean flag = false;
        if (NetworkXConfig.isXTime()) {
            return false;
        }
        this.isNetworkDnsControlEnable = TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "httpdns", "httpdns"));
        boolean zEquals = TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "imageDNS", "imageDNS"));
        this.isImageDnsControlEnable = zEquals;
        if (zEquals) {
            this.isImageV6Enable = TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "imageV6Flag", "imageV6Flag"));
            if (JDHttpDnsToolkit.getInstance() != null) {
                JDHttpDnsToolkit.getInstance().setCdnIpv6Enable(this.isImageV6Enable);
            }
        }
        boolean flag12 = this.isImageDnsControlEnable || this.isNetworkDnsControlEnable;
        if (flag12) {
            config = JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "httpdns", KEY_DNS_VIP);
            config2 = JDMobileConfig.getInstance().getConfig("JDHttpToolKit", CONFIG_DNS_VIP_V6, KEY_DNS_VIP_V6);
            if (!TextUtils.isEmpty(config) || !TextUtils.isEmpty(config2)) {
                if (JDHttpDnsToolkit.getInstance() != null) {
                    JDHttpDnsToolkit.getInstance().setDnsVipV4(config);
                    JDHttpDnsToolkit.getInstance().setDnsVipV6(config2);
                }
                flag = flag12;
            }
        } else {
            config = "";
            flag = flag12;
            config2 = "";
        }
        if (OKLog.D) {
            OKLog.d(TAG, "【移动配置HTTPDNS线上开关配置】\n --->  isNetworkDnsControlEnable : " + this.isNetworkDnsControlEnable + "\n --->  isImageDnsControlEnable : " + this.isImageDnsControlEnable + "\n --->  isImageV6Enable : " + this.isImageV6Enable + "\n --->  dnsvip : " + config + "\n --->  dnsvip_v6 : " + config2);
        }
        return flag;
    }
}
