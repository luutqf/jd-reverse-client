package com.jingdong.common.deeplinkhelper.imhelper.session;

import java.util.Comparator;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/SessionComparator.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>compare</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SessionComparator implements Comparator<SessionList> {
    @Override // java.util.Comparator
    public int compare(SessionList sessionList, SessionList sessionList2) {
        if (sessionList != null && sessionList2 != null) {
            long value = sessionList.message_datetime;
            long value12 = sessionList2.message_datetime;
            if (value == value12) {
                return 0;
            }
            if (value <= value12 && value < value12) {
                return 1;
            }
        }
        return -1;
    }
}
