package com.jd.stat.security;

/**
 * 采集权限判定接口（原混淆接口 {@code com.jd.stat.security.InfoCollectHelper}）。
 *
 * <p>JD Stat 特征采集的统一准入控制：采集前通过
 * {@link #canCollect(int, String)} 判断某类信息（参数 1 = 采集类型/命令码，
 * 参数 2 = 字段名/函数 ID）是否允许采集。
 *
 * <p>判定通常结合：隐私协议状态、配置开关（CCF）、系统权限、设备风险等级。
 */
public interface InfoCollectHelper {
    /**
     * 是否允许采集。
     *
     * @param type   采集类型/命令码
     * @param field  字段名或函数 ID
     * @return true = 允许
     */
    boolean canCollect(int type, String field);
}
