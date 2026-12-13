package com.jingdong.common.deeplinkhelper.imhelper.session;

import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDGroupInfo.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`gid`、`groupId`、`groupMemberCount`、`groupName`、`shopId`、`cacheMemberInfo`、`cacheGroupInfo`、`cacheUserInfo`、`DISSOLVED`、`NORMAL`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>resetGroupInfo</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDGroupInfo {
    public static volatile String gid;
    public static volatile String groupId;
    public static volatile int groupMemberCount;
    public static volatile String groupName;
    public static volatile String shopId;
    public static HashMap<String, DDGroupMembers.ChatUsersBean> cacheMemberInfo = new HashMap<>();
    public static HashMap<String, DDGroupChatInfo> cacheGroupInfo = new HashMap<>();
    public static HashMap<String, DDGroupMembers.ChatUsersBean> cacheUserInfo = new HashMap<>();

    public static final class Status {
        public static final String DISSOLVED = "0";
        public static final String NORMAL = "1";
    }

    public static void resetGroupInfo() {
        gid = "";
        groupId = "";
        groupName = "";
        shopId = "";
        cacheMemberInfo.clear();
        groupMemberCount = 0;
    }
}
