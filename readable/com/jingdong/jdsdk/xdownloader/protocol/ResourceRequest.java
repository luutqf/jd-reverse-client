package com.jingdong.jdsdk.xdownloader.protocol;

import android.text.TextUtils;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/xdownloader/protocol/ResourceRequest.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（16 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCacheMode</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getExtParams</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getMd5</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getMicroApp</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getRequestType</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getTimeoutMs</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getUrl</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getVersion</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isHighPriorityDownload</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isObsoleteResource</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setExtParams</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setHighPriorityDownload</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setIsObsoleteResource</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setMd5</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setTimeoutMs</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setVersion</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ResourceRequest {
    private volatile Map<String, String> extParams;
    private boolean highPriorityDownload;
    private boolean isObsoleteResource;
    private String md5;
    private final String microApp;
    private final CacheMode mode;
    private final RequestType requestType;
    private int timeoutMs;
    private final String url;
    private String version;

    public enum CacheMode {
        CACHE_MODE_AUTO,
        CACHE_MODE_BOTH,
        CACHE_MODE_ONLY_CACHE,
        CACHE_MODE_ONLY_NET
    }

    public ResourceRequest(String text2, RequestType requestType) {
        this.url = text2;
        this.requestType = requestType;
        this.mode = CacheMode.CACHE_MODE_ONLY_CACHE;
        this.microApp = "";
        this.version = "";
    }

    public CacheMode getCacheMode() {
        return this.mode;
    }

    public Map<String, String> getExtParams() {
        return this.extParams;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getMicroApp() {
        return this.microApp;
    }

    public RequestType getRequestType() {
        return this.requestType;
    }

    public int getTimeoutMs() {
        return this.timeoutMs;
    }

    public String getUrl() {
        return this.url;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isHighPriorityDownload() {
        return this.highPriorityDownload;
    }

    public boolean isObsoleteResource() {
        return this.isObsoleteResource;
    }

    public void setExtParams(Map<String, String> map) {
        this.extParams = map == null ? null : Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    public void setHighPriorityDownload(boolean flag) {
        this.highPriorityDownload = flag;
    }

    public void setIsObsoleteResource(boolean flag) {
        this.isObsoleteResource = flag;
    }

    public void setMd5(String text2) {
        this.md5 = text2;
    }

    public void setTimeoutMs(int index) {
        this.timeoutMs = index;
    }

    public void setVersion(String text2) {
        this.version = text2;
    }

    public ResourceRequest(String text2, String text22, RequestType requestType, CacheMode cacheMode) {
        this.url = text2;
        this.requestType = requestType;
        this.mode = cacheMode;
        this.microApp = text22;
        this.version = "";
    }

    public ResourceRequest(String text2, String text22, String text3, RequestType requestType, CacheMode cacheMode) {
        this.url = text2;
        this.microApp = text22;
        this.version = TextUtils.isEmpty(text3) ? "" : text3;
        this.requestType = requestType;
        this.mode = cacheMode;
    }
}
