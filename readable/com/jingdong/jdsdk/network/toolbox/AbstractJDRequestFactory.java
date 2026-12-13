package com.jingdong.jdsdk.network.toolbox;

import com.jd.framework.network.JDResponseListener;
import com.jd.framework.network.request.JDRequest;

/**
 * 请求工厂抽象基类（原混淆类
 * {@code com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory}，55 行）。
 *
 * <p>统一「HttpSetting 配置 → JDRequest」的转换，供 JDJson/JDByteArray/JDFile/JDImage 等
 * 工厂继承：
 * <ul>
 *   <li>{@link #convertCacheToJDRequestCache}（原方法）：缓存模式映射
 *       0→0、1→2、2→3、3→4、4→1；</li>
 *   <li>{@link #convertPriorityToJDRequestPriority}（原方法）：优先级映射
 *       500→LOW、1000→NORMAL、5000→HIGH、10000→IMMEDIATE；</li>
 *   <li>{@link #createJDRequest} / {@link #createResponseListener}：子类实现（请求/监听器创建）。</li>
 * </ul>
 */
public abstract class AbstractJDRequestFactory {
    /** 缓存模式映射（原方法 convertCacheToJDRequestCache）。 */
    public int convertCacheToJDRequestCache(int index) {
        if (index == 0) {
            return 0;
        }
        if (index == 1) {
            return 2;
        }
        if (index == 2) {
            return 3;
        }
        if (index != 3) {
            return index != 4 ? 0 : 1;
        }
        return 4;
    }

    /** 优先级映射（原方法 convertPriorityToJDRequestPriority）。 */
    public JDRequest.Priority convertPriorityToJDRequestPriority(int index) {
        if (index == 500) {
            return JDRequest.Priority.LOW;
        }
        if (index == 1000) {
            return JDRequest.Priority.NORMAL;
        }
        if (index != 5000) {
            return index != 10000 ? JDRequest.Priority.LOW : JDRequest.Priority.IMMEDIATE;
        }
        return JDRequest.Priority.HIGH;
    }

    /** 创建 JDRequest（子类实现）。 */
    public abstract JDRequest createJDRequest(HttpGroup httpGroup, HttpRequest httpRequest, HttpSetting httpSetting, String text);

    /** 创建响应监听器（子类实现）。 */
    public abstract JDResponseListener createResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest jDRequest);
}
