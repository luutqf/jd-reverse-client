package com.jingdong.common.network;

import androidx.annotation.NonNull;

/**
 * 逆向注释：`com/jingdong/common/network/AbstractTask.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>compareTo</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>executeTask</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class AbstractTask<T> implements Comparable<AbstractTask> {
    private int mPriority;

    @Override // java.lang.Comparable
    public int compareTo(@NonNull AbstractTask abstractTask) {
        return this.mPriority - abstractTask.mPriority;
    }

    public abstract void executeTask(T t11);
}
