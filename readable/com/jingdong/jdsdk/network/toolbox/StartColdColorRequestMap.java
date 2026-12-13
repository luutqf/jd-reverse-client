package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import java.util.Arrays;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/StartColdColorRequestMap.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`requestList`、`ignoreJDGuardList`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isStartColdRequest</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>shouldIgnoreJDGuard</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class StartColdColorRequestMap {
    public static final String[] requestList = {"welcomeHome", "uniformRecommend9", "uniformRecommend71", "uniformRecommend71c", "uniformRecommend9c", "search"};
    public static final String[] ignoreJDGuardList = {"uniformRecommend71c", "uniformRecommend9c"};

    public static boolean isStartColdRequest(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        List<String> coreRequestList = RuntimeConfigHelper.getCoreRequestList();
        return coreRequestList != null ? coreRequestList.contains(text2) : Arrays.asList(requestList).contains(text2);
    }

    public static boolean shouldIgnoreJDGuard(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        List<String> ignoreJDGuardRequestList = RuntimeConfigHelper.getIgnoreJDGuardRequestList();
        return ignoreJDGuardRequestList != null ? ignoreJDGuardRequestList.contains(text2) : Arrays.asList(ignoreJDGuardList).contains(text2);
    }
}
