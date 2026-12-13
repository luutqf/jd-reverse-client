package com.jingdong.web.sdk;

import android.text.TextUtils;
import com.jingdong.web.sdk.b.CodecHolder;
import com.jingdong.web.sdk.e.BusinessEventSender;
import com.jingdong.web.sdk.utils.DongSigninHelper;
import com.jingdong.web.sdk.utils.XLog;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 逆向注释：`com/jingdong/web/sdk/DongSettings.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DEFAULT_INIT_COOKIE_LIST`、`DEFAULT_INIT_COOKIE_URL`、`FLAG_ENABLE_AUTO_FALLBACK_SINGLE_PROCESS`、`FLAG_ENABLE_BUILT_IN_DNS`、`FLAG_ENABLE_COOKIE_SHARE`、`FLAG_ENABLE_DOM_STORAGE_EXPANSION`、`FLAG_ENABLE_DONG_PLUGIN`、`FLAG_ENABLE_DONG_SIGNIN`、`FLAG_ENABLE_FONT_PRELOAD`、`FLAG_ENABLE_HTTP_CACHE`、`FLAG_ENABLE_MULTI_PROCESS`、`FLAG_ENABLE_MULTI_PROCESS_AUTO_RECOVERY`。
 *
 * <h3>成员方法（28 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>a</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>apiLicence</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>autoFallbackSingleProcess</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>autoRecovery</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>debug</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>domStorage</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>dongPlugin</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>fontPreload</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>httpCache</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>initCookieUrlList</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>mock</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>multiProcess</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>preheatCookie</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>preheatWebView</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>sandbox</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setHttpDnsConfig</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>shareCookie</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>checkFlag</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>enableFunction</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getFlags</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getKey</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>removeFunction</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>updateFlag</code></td><td>2</td></tr>
 * <tr><td>25</td><td>public</td><td><code>updateFlagInternal</code></td><td>3</td></tr>
 * <tr><td>26</td><td>public</td><td><code>updateFlags</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>updateKeyMap</code></td><td>2</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getKey</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DongSettings {
    public static final String[] DEFAULT_INIT_COOKIE_LIST = {".jd.com"};
    public static final String DEFAULT_INIT_COOKIE_URL = ".dong.com";
    public static final int FLAG_ENABLE_AUTO_FALLBACK_SINGLE_PROCESS = 1024;
    public static final int FLAG_ENABLE_BUILT_IN_DNS = 32768;
    public static final int FLAG_ENABLE_COOKIE_SHARE = 32;
    public static final int FLAG_ENABLE_DOM_STORAGE_EXPANSION = 512;
    public static final int FLAG_ENABLE_DONG_PLUGIN = 64;
    public static final int FLAG_ENABLE_DONG_SIGNIN = 8192;
    public static final int FLAG_ENABLE_FONT_PRELOAD = 256;
    public static final int FLAG_ENABLE_HTTP_CACHE = 128;
    public static final int FLAG_ENABLE_MULTI_PROCESS = 4;
    public static final int FLAG_ENABLE_MULTI_PROCESS_AUTO_RECOVERY = 16;
    public static final int FLAG_ENABLE_NETWORK_CHANGE_OPT = 65536;
    public static final int FLAG_ENABLE_PREHEAT_COOKIE_STORE = 1;
    public static final int FLAG_ENABLE_PREHEAT_WEBVIEW = 2;
    public static final int FLAG_ENABLE_RENDER_KEEP_ALIVE = 4096;
    public static final int FLAG_ENABLE_SANDBOX = 8;
    public static final int FLAG_MAX_VALUE = 65536;
    public static final int FLAG_USE_DNS_HTTPS_SVCB = 2048;
    public static final String KEY_API_LICENCE = "api_licence";
    public static final String KEY_COOKIE_MONITOR_ENABLED = "cookie_monitor_enabled";
    public static final String KEY_COOKIE_MONITOR_INTERVAL_IN_MS = "cookie_monitor_interval";
    public static final String KEY_DATA_DIR_SUFFIX = "data_dir_suffix";
    public static final String KEY_DEBUG = "debug";
    public static final String KEY_DISABLE_WEBVIEW = "disable_webview";
    public static final String KEY_ENABLE_SANDBOX_BYPASS = "enable_sandbox_bypass";
    public static final String KEY_FIX_APP_CLONE_ISSUE = "fix_app_clone_issue";
    public static final String KEY_HTTP_DNS_CONFIG = "http_dns_config";
    public static final String KEY_INIT_COOKIE_URL_LIST = "init_cookie_url_list";
    public static final String KEY_JD_GUARD_WHITELIST = "jd_guard_whitelist";
    public static final String KEY_METRIC_BLACKLIST = "metric_blacklist";
    public static final String KEY_MIN_SDK_VERSION = "min_sdk_version";
    public static final String KEY_MOCK = "mock";
    public static final String KEY_SIGNIN_TIMEOUT_MS = "signin_timeout_ms";
    public static final String KEY_USE_HIDDEN_BY_PASS = "use_hidden_by_pass";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger atomicIntegerField4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap concurrentHashMapField2;

    public static class Builder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ConcurrentHashMap concurrentHashMapField3 = new ConcurrentHashMap();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int intField25 = 5086;

        public final void getAByInt(int index, boolean flag) {
            int index12;
            if (flag) {
                index12 = index | this.intField25;
            } else {
                index12 = (~index) & this.intField25;
            }
            this.intField25 = index12;
        }

        public Builder apiLicence(String text2) {
            if (!TextUtils.isEmpty(DongSettings.KEY_API_LICENCE) && text2 != null) {
                this.concurrentHashMapField3.put(DongSettings.KEY_API_LICENCE, text2);
            }
            return this;
        }

        public Builder autoFallbackSingleProcess(boolean flag) {
            getAByInt(1024, flag);
            return this;
        }

        public Builder autoRecovery(boolean flag) {
            getAByInt(16, flag);
            return this;
        }

        public DongSettings build() {
            return new DongSettings(new AtomicInteger(this.intField25), this.concurrentHashMapField3);
        }

        public Builder debug(boolean flag) {
            Boolean boolValueOf = Boolean.valueOf(flag);
            if (!TextUtils.isEmpty("debug")) {
                this.concurrentHashMapField3.put("debug", boolValueOf);
            }
            return this;
        }

        public Builder domStorage(boolean flag) {
            getAByInt(512, flag);
            return this;
        }

        public Builder dongPlugin(boolean flag) {
            getAByInt(64, flag);
            return this;
        }

        public Builder fontPreload(boolean flag) {
            getAByInt(256, flag);
            return this;
        }

        public Builder httpCache(boolean flag) {
            getAByInt(128, flag);
            return this;
        }

        public Builder initCookieUrlList(String[] strArr) {
            if (!TextUtils.isEmpty(DongSettings.KEY_INIT_COOKIE_URL_LIST) && strArr != null) {
                this.concurrentHashMapField3.put(DongSettings.KEY_INIT_COOKIE_URL_LIST, strArr);
            }
            return this;
        }

        public Builder mock(boolean flag) {
            Boolean boolValueOf = Boolean.valueOf(flag);
            if (!TextUtils.isEmpty("mock")) {
                this.concurrentHashMapField3.put("mock", boolValueOf);
            }
            return this;
        }

        public Builder multiProcess(boolean flag) {
            getAByInt(4, flag);
            return this;
        }

        public Builder preheatCookie(boolean flag) {
            getAByInt(1, flag);
            return this;
        }

        public Builder preheatWebView(boolean flag) {
            getAByInt(2, flag);
            return this;
        }

        public Builder sandbox(boolean flag) {
            getAByInt(8, flag);
            return this;
        }

        public Builder setHttpDnsConfig(String text2) {
            if (!TextUtils.isEmpty(DongSettings.KEY_HTTP_DNS_CONFIG) && text2 != null) {
                this.concurrentHashMapField3.put(DongSettings.KEY_HTTP_DNS_CONFIG, text2);
            }
            return this;
        }

        public Builder shareCookie(boolean flag) {
            getAByInt(32, flag);
            return this;
        }
    }

    public DongSettings(AtomicInteger atomicInteger, ConcurrentHashMap concurrentHashMap) {
        this.atomicIntegerField4 = atomicInteger;
        this.concurrentHashMapField2 = concurrentHashMap;
    }

    public boolean checkFlag(int index) {
        return (index & this.atomicIntegerField4.get()) != 0;
    }

    public void enableFunction(boolean flag, String text2) {
    }

    public int getFlags() {
        AtomicInteger atomicInteger = this.atomicIntegerField4;
        if (atomicInteger != null) {
            return atomicInteger.get();
        }
        return 0;
    }

    public <R> R getKey(String text2) {
        return (R) getKey(text2, null);
    }

    public void removeFunction(String text2) {
    }

    public void updateFlag(int index, boolean flag) {
        updateFlagInternal(index, flag, false);
    }

    public void updateFlagInternal(int index, boolean flag, boolean flag12) {
        boolean zCheckFlag = checkFlag(index);
        boolean flag13 = (35055 & index) == 0;
        if (flag12 || !DongSdkManager.isDongCoreInit() || flag13) {
            if (flag12 && !flag && index == 32) {
                synchronized (b.field48139) {
                    XLog.getIByString2("DongCookieHelper", "no need to restore sys cookie");
                }
            }
            AtomicInteger atomicInteger = this.atomicIntegerField4;
            int index12 = atomicInteger.get();
            atomicInteger.set(flag ? index12 | index : index12 & (~index));
        }
        XLog.getIByString2("DongSettings", String.format(Locale.US, "updateFlag flag: %d, isHotFlag: %b, enable: %b, force: %b, oldState: %b, newState: %b", Integer.valueOf(index), Boolean.valueOf(flag13), Boolean.valueOf(flag), Boolean.valueOf(flag12), Boolean.valueOf(zCheckFlag), Boolean.valueOf(checkFlag(index))));
    }

    public void updateFlags(int index) {
        int index12 = this.atomicIntegerField4.get();
        if (DongSdkManager.isDongCoreInit()) {
            index = (index & (-35056)) | (35055 & index12);
        }
        this.atomicIntegerField4.set(index);
        XLog.getIByString2("DongSettings", String.format(Locale.US, "updateFlags flags: %d, newFlags: %d", Integer.valueOf(index12), Integer.valueOf(this.atomicIntegerField4.get())));
    }

    public void updateKeyMap(Map<String, Object> map) {
        if (this.concurrentHashMapField2 == null || map == null || map.size() <= 0) {
            return;
        }
        this.concurrentHashMapField2.putAll(map);
        if (map.containsKey(KEY_HTTP_DNS_CONFIG)) {
            g.dongSdkManagerIsDongCoreInvokerField.a().getClass();
        }
        if (map.containsKey(KEY_JD_GUARD_WHITELIST)) {
            DongSigninHelper.getInstance().updateWhiteList();
        }
    }

    public <R> R getKey(String text2, R r11) {
        ConcurrentHashMap concurrentHashMap = this.concurrentHashMapField2;
        if (concurrentHashMap != null && concurrentHashMap.get(text2) != null) {
            try {
                return (R) this.concurrentHashMapField2.get(text2);
            } catch (Throwable unused) {
            }
        }
        return r11;
    }
}
