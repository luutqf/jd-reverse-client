package com.jingdong.common.utils;

import androidx.lifecycle.Observer;

/**
 * 逆向注释：`com/jingdong/common/utils/DeepDarkWrapper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onChanged</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepDarkWrapper implements Observer<Integer> {
    private DeepDarkObserver deepDarkObserver;
    private Object object;

    public DeepDarkWrapper(Object obj, DeepDarkObserver deepDarkObserver) {
        this.object = obj;
        this.deepDarkObserver = deepDarkObserver;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(Integer num) {
        DeepDarkObserver deepDarkObserver;
        Object obj = this.object;
        if (obj == null || (deepDarkObserver = this.deepDarkObserver) == null) {
            return;
        }
        deepDarkObserver.onUIModeChanged(obj, num.intValue());
    }
}
