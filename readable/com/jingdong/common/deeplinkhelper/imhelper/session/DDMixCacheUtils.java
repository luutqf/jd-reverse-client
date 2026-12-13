package com.jingdong.common.deeplinkhelper.imhelper.session;



/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDMixCacheUtils.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getMixSessionSwitch</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDMixCacheUtils {
    public static boolean getMixSessionSwitch() {
        return DDSharedPreferencesUtil.getInt("mix_session_switch", 1) == 1;
    }
}
