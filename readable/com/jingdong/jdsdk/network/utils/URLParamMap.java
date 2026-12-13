package com.jingdong.jdsdk.network.utils;

import android.net.Uri;
import android.net.UrlQuerySanitizer;
import com.jingdong.sdk.oklog.OKLog;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/utils/URLParamMap.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（17 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>mapToString</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>clear</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>containsKey</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>containsValue</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>entrySet</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>equals</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>hashCode</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isEmpty</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>keySet</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>putAll</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>size</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>values</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>get</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>put</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>remove</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>put</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class URLParamMap implements Map<String, String>, Serializable {
    private static final String TAG = "URLParamMap";
    private final String charset;
    private Map<String, String> map;

    public URLParamMap() {
        this.map = new HashMap();
        this.charset = "UTF-8";
    }

    private String mapToString() {
        Map<String, String> map = this.map;
        return map == null ? "" : map.toString();
    }

    @Override // java.util.Map
    public void clear() {
        this.map.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        throw new RuntimeException("Can't use putAll method");
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, String>> entrySet() {
        return this.map.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.map.equals(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.map.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return this.map.keySet();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends String> map) {
        throw new RuntimeException("Can't use putAll method");
    }

    @Override // java.util.Map
    public int size() {
        return this.map.size();
    }

    public String toString() {
        return "URLParamMap[" + mapToString() + "]";
    }

    @Override // java.util.Map
    public Collection<String> values() {
        return this.map.values();
    }

    public URLParamMap(String text) {
        this.map = new HashMap();
        this.charset = text;
    }

    @Override // java.util.Map
    public String get(Object obj) {
        return this.map.get(obj);
    }

    @Override // java.util.Map
    public String put(String text, String text2) {
        try {
            return this.map.put(text, URLEncoder.encode(text2, this.charset));
        } catch (UnsupportedEncodingException error11) {
            throw new RuntimeException(error11);
        }
    }

    @Override // java.util.Map
    public String remove(Object obj) {
        return this.map.remove(obj);
    }

    public void put(Uri uri) {
        String string = uri.toString();
        if (OKLog.D) {
            OKLog.d(TAG, "put() url -->> " + string);
        }
        List<UrlQuerySanitizer.ParameterValuePair> parameterList = new UrlQuerySanitizer(string).getParameterList();
        if (OKLog.D) {
            OKLog.d(TAG, "put() parameterList.size() -->> " + parameterList.size());
        }
        Iterator<UrlQuerySanitizer.ParameterValuePair> it = parameterList.iterator();
        while (it.hasNext()) {
            String text = it.next().mParameter;
            String queryParameter = uri.getQueryParameter(text);
            if (OKLog.D) {
                OKLog.d(TAG, "put() -->> key:" + text + ",value:" + queryParameter);
            }
            if (queryParameter != null) {
                put(text, queryParameter);
            }
        }
    }
}
