package com.jd.security.jdguard.stat;

/**
 * EVA 事件统计（原混淆类 {@code ss.b}，14 行）。
 *
 * <p>字段：
 * <ul>
 *   <li>{@link #code}：结果码（0 成功，负数为错误码）；</li>
 *   <li>{@link #duration}：耗时（ms）；</li>
 *   <li>{@link #subCode}：子码（如签名类型）。</li>
 * </ul>
 *
 * <p>由 {@link EvaCallbackReporter} 组装后上报（map: r=code, s=subCode, t=duration）。
 */
public class EvaEventStat {

    /** 结果码（原 field68527）。 */
    public int code = 0;

    /** 耗时 ms（原 field68528）。 */
    public long duration = 0;

    /** 子码（原 field68529）。 */
    public int subCode = 0;
}
