package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.jingdong.common.deeplinkhelper.imhelper.RecentContactEntity;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDAiGroupManager.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`isClose`、`recentContactEntity`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDAiGroupManager {
    private static volatile DDAiGroupManager instance;
    public boolean isClose;
    public RecentContactEntity recentContactEntity;

    private DDAiGroupManager() {
    }

    public static synchronized DDAiGroupManager getInstance() {
        try {
            if (instance == null) {
                instance = new DDAiGroupManager();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return instance;
    }
}
