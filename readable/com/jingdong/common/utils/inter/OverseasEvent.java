package com.jingdong.common.utils.inter;

import com.jingdong.cleanmvp.common.BaseEvent;
import de.greenrobot.event.EventBus;

/**
 * 逆向注释：`com/jingdong/common/utils/inter/OverseasEvent.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`OVERSEAS_CHANGE`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>postOverseasChanged</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class OverseasEvent extends BaseEvent {
    public static final String OVERSEAS_CHANGE = "OVERSEAS_CHANGE";

    public OverseasEvent() {
        super(OVERSEAS_CHANGE, OVERSEAS_CHANGE);
    }

    public static void postOverseasChanged() {
        EventBus.getDefault().post(new OverseasEvent());
    }
}
