package com.jingdong.common.deeplinkhelper.imhelper.session;

import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/SessionUtils.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addSession</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>clearSessions</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getSessions</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SessionUtils {
    private static CopyOnWriteArrayList<SessionList> sessionLists = new CopyOnWriteArrayList<>();

    public static void addSession(SessionList sessionList) {
        if (sessionLists.contains(sessionList)) {
            return;
        }
        sessionLists.add(sessionList);
    }

    public static void clearSessions() {
        sessionLists.clear();
    }

    public static CopyOnWriteArrayList<SessionList> getSessions() {
        return sessionLists;
    }
}
