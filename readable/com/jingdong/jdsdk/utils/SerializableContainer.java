package com.jingdong.jdsdk.utils;

import java.io.Serializable;

/**
 * 可序列化参数容器（原混淆类
 * {@code com.jingdong.jdsdk.utils.SerializableContainer}，37 行）。
 *
 * <p>把 {@link URLParamMap} 包装为 `Serializable`，以便通过 Bundle/Intent 跨组件传递
 * URL 参数（DeepLink/WebView 跳转常用）：
 * <pre>
 * Bundle bundle = new Bundle();
 * bundle.putSerializable("urlParamMap", new SerializableContainer(urlParamMap));
 * </pre>
 *
 * <p>可读化说明：getMap/setMap/toString 已语义化注释。
 */
public class SerializableContainer implements Serializable {
    private URLParamMap map;

    /** 取参数 Map（原方法 getMap）。 */
    public URLParamMap getMap() {
        return this.map;
    }

    /** 设置参数 Map（原方法 setMap）。 */
    public void setMap(URLParamMap uRLParamMap) {
        this.map = uRLParamMap;
    }

    /** 序列化描述 `SerializableContainer[map:...]`（原方法 toString）。 */
    public String toString() {
        if (("SerializableContainer[map:" + this.map) == null) {
            return "";
        }
        return this.map.toString() + "]";
    }
}
