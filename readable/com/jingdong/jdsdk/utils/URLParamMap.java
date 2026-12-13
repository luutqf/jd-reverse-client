package com.jingdong.jdsdk.utils;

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
 * URL 参数 Map（原混淆类 {@code com.jingdong.jdsdk.utils.URLParamMap}，164 行，
 * implements Map&lt;String,String&gt; 且 Serializable）。
 *
 * <p>京东 URL/DeepLink 参数容器：
 * <ul>
 *   <li>基于 HashMap 的 String→String 映射（charset UTF-8）；</li>
 *   <li>{@code put(Uri)}：从 Uri 解析全部 query 参数写入（UrlQuerySanitizer）；</li>
 *   <li>实现 Serializable 以支持 Bundle 跨组件传递；</li>
 *   <li>{@code putAll} 被禁用（抛 RuntimeException，防止绕过 URL 编码/校验）。</li>
 * </ul>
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

    /** 指定 charset 构造（原构造 URLParamMap(String)）。 */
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

    /** 从 Uri 解析 query 参数写入（原方法 put(Uri)）。 */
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
