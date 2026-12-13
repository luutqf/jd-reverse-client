package com.jd.stat.common.utils;

import org.json.JSONObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 集合/字符串工具集（原混淆类 {@code com.jd.stat.common.utils.CollectionUtils}，87 行）。
 *
 * <p>方法表：
 * <table border="1">
 *   <tr><th>方法</th><th>语义</th></tr>
 *   <tr><td>AesCipher(T...)</td><td>数组 → CollectionWrapper</td></tr>
 *   <tr><td>CryptoUtils(String,String)</td><td>字符串按分隔符切分（-1 全切）</td></tr>
 *   <tr><td>CryptoUtils(String,String,int)</td><td>切分并限制段数</td></tr>
 *   <tr><td>AesCipher(Collection,String)</td><td>join（分隔符）</td></tr>
 *   <tr><td>AesCipher(Collection,Mapper,Collection)</td><td>map 映射</td></tr>
 *   <tr><td>AesCipher(K[],Mapper)</td><td>数组 map → Map</td></tr>
 *   <tr><td>AesCipher(Map)</td><td>Map → JSONObject</td></tr>
 *   <tr><td>AesCipher(String,String)</td><td>split 为 String[]</td></tr>
 * </table>
 *
 * <p>函数接口 {@link Mapper}&lt;K,V&gt;（原 c.a）：V AesCipher(K)。
 */
public class CollectionUtils {

    /** 映射函数接口（原接口 AesCipher）。 */
    public interface Mapper<K, V> {
        V AesCipher(K key);
    }

    /** 数组转集合（原方法 AesCipher）。 */
    @SafeVarargs
    public static <T> CollectionWrapper<T> AesCipher(T... values) {
        return new CollectionWrapper<>(java.util.Arrays.asList(values));
    }

    /** 字符串切分（原方法 CryptoUtils）。 */
    public static List<String> CryptoUtils(String text, String separator) {
        return CryptoUtils(text, separator, -1);
    }

    /** 集合 join（原方法 AesCipher）。 */
    public static <T> String AesCipher(Collection<T> collection, String separator) {
        if (collection.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (T item : collection) {
            if (first) {
                first = false;
            } else {
                sb.append(separator);
            }
            sb.append(item.toString());
        }
        return sb.toString();
    }

    /** 字符串切分（原方法 CryptoUtils，带 limit）。 */
    public static List<String> CryptoUtils(String text, String separator, int limit) {
        ArrayList<String> result = new ArrayList<>();
        if (text == null) {
            return result;
        }
        for (String part : text.split(separator, limit)) {
            result.add(part);
        }
        return result;
    }

    /** 映射（原方法 AesCipher）。 */
    public static <K, V> Collection<V> AesCipher(Collection<K> source, Mapper<K, V> mapper,
                                         Collection<V> target) {
        if (target == null) {
            target = new ArrayList<>(source.size());
        }
        for (K key : source) {
            target.add(mapper.a(key));
        }
        return target;
    }

    /** 数组映射为 Map（原方法 AesCipher）。 */
    public static <K, V> Map<K, V> AesCipher(K[] keys, Mapper<K, V> mapper) {
        HashMap<K, V> result = new HashMap<>();
        for (K key : keys) {
            result.put(key, mapper.a(key));
        }
        return result;
    }

    /** Map → JSONObject（原方法 AesCipher）。 */
    public static JSONObject AesCipher(Map<?, ?> map) {
        JSONObject json = new JSONObject();
        try {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                json.put(String.valueOf(entry.getKey()), entry.getValue());
            }
        } catch (Throwable unused) {
        }
        return json;
    }

    /** 字符串 split（原方法 AesCipher）。 */
    public static String[] AesCipher(String text, String separator) {
        return text == null ? new String[0] : text.split(separator);
    }
}
