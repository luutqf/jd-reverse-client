package com.jingdong.jdsdk.network.config;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jd.framework.json.JDJSON;
import com.jingdong.jdsdk.utils.NetworkSharePreferenceUtil;
import com.jingdong.sdk.oklog.OKLog;
import com.wangyin.payment.jdpaysdk.counter.ui.qrcode.QrHelper;
import java.net.URI;
import java.util.List;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/config/PlaybackBean.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`SP_NEED_MOCK_KEY`、`SP_PLAYBACK_KEY`、`TAG`、`category`、`des`、`param`、`cyber_session`、`extHeader`、`extParam`、`functionIds`、`mockDomain`、`needMock`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createInstanceFromJson</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getGlobalInstance</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>loadFromSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>saveToSharedPreferences</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getCyberSession</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getExtHeader</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getExtParam</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getFunctionIds</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getMockDomain</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getNeedMock</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PlaybackBean {
    public static final String SP_NEED_MOCK_KEY = "needMock";
    public static final String SP_PLAYBACK_KEY = "playback_key";
    public static final String TAG = "PlaybackBean";
    private static PlaybackBean sGlobalInstance;
    public String category;
    public String des;
    public Param param;

    public static class Param {
        public String cyber_session;
        public Map<String, String> extHeader;
        public Map<String, String> extParam;
        public List<String> functionIds;
        public String mockDomain;
        public String needMock;
    }

    public static void createInstanceFromJson(String text2) {
        PlaybackBean playbackBean;
        try {
            playbackBean = (PlaybackBean) JDJSON.parseObject(text2, PlaybackBean.class);
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.e(TAG, "parseObject error " + error2 + ",json:" + text2);
            }
            playbackBean = null;
        }
        try {
            if (playbackBean == null) {
                if (OKLog.D) {
                    OKLog.e(TAG, "解析规则参数为空");
                    return;
                }
                return;
            }
            String mockDomain = playbackBean.getMockDomain();
            if (TextUtils.isEmpty(mockDomain)) {
                if (OKLog.D) {
                    OKLog.e(TAG, "mockDomain为空");
                    return;
                }
                return;
            }
            URI uri = new URI(mockDomain);
            if (!"https".equalsIgnoreCase(uri.getScheme())) {
                if (OKLog.D) {
                    OKLog.e(TAG, "mockDomain schema为http");
                    return;
                }
                return;
            }
            String host = uri.getHost();
            if (host != null && host.toLowerCase().endsWith(QrHelper.HOST_JD_SUFFIX)) {
                saveToSharedPreferences(text2, playbackBean);
                sGlobalInstance = playbackBean;
            } else if (OKLog.D) {
                OKLog.e(TAG, "mockDomain 不是京东域名");
            }
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public static PlaybackBean getGlobalInstance() {
        PlaybackBean playbackBean = sGlobalInstance;
        return playbackBean == null ? loadFromSharedPreferences() : playbackBean;
    }

    private static PlaybackBean loadFromSharedPreferences() {
        PlaybackBean playbackBean = null;
        String string = NetworkSharePreferenceUtil.getString(SP_PLAYBACK_KEY, null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            playbackBean = (PlaybackBean) JDJSON.parseObject(string, PlaybackBean.class);
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.e(TAG, "Failed to load and parse from SharedPreferences: " + error2);
            }
        }
        sGlobalInstance = playbackBean;
        return playbackBean;
    }

    private static void saveToSharedPreferences(String text2, PlaybackBean playbackBean) {
        Param param;
        NetworkSharePreferenceUtil.putString(SP_PLAYBACK_KEY, text2);
        String text22 = (playbackBean == null || (param = playbackBean.param) == null) ? null : param.needMock;
        if (TextUtils.equals(text22, "1")) {
            NetworkSharePreferenceUtil.putString(SP_NEED_MOCK_KEY, text22);
        } else {
            NetworkSharePreferenceUtil.remove(SP_NEED_MOCK_KEY);
        }
        if (OKLog.D) {
            OKLog.d(TAG, "saveToSharedPreferences: " + text2);
        }
    }

    public String getCyberSession() {
        return this.param.cyber_session;
    }

    public Map<String, String> getExtHeader() {
        return this.param.extHeader;
    }

    public Map<String, String> getExtParam() {
        return this.param.extParam;
    }

    public List<String> getFunctionIds() {
        return this.param.functionIds;
    }

    public String getMockDomain() {
        return this.param.mockDomain;
    }

    public String getNeedMock() {
        return this.param.needMock;
    }

    @NonNull
    public String toString() {
        return "PlaybackBean{cyberSession='" + getCyberSession() + "', category='" + this.category + "', des='" + this.des + "', neekMock=" + getNeedMock() + "', mockDomain=" + getMockDomain() + "', functionIds=" + getFunctionIds() + "', extParam=" + getExtParam() + "'}";
    }
}
