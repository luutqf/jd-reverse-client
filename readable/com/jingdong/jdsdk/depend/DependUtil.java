package com.jingdong.jdsdk.depend;

import com.jingdong.common.depend.DependImpl;

/**
 * 逆向注释：`com/jingdong/jdsdk/depend/DependUtil.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getDepend</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setDepend</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DependUtil {
    private static DependUtil dependUtil;
    private Idepend depend = new DependImpl();

    private DependUtil() {
    }

    @Deprecated
    public static DependUtil getInstance() {
        if (dependUtil == null) {
            synchronized (DependUtil.class) {
                try {
                    if (dependUtil == null) {
                        dependUtil = new DependUtil();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return dependUtil;
    }

    @Deprecated
    public Idepend getDepend() {
        return this.depend;
    }

    @Deprecated
    public void setDepend(Idepend idepend) {
    }
}
