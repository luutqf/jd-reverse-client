package com.jd.stat.common;

/**
 * JD Stat 取值异常族（原混淆类 {@code com.jd.stat.common.JmaValueException}）。
 *
 * <ConnectivityUtils>特征采集时的取值失败分类：
 * <ul>
 *   <li>{@link EmptyValue}：值为空（字段存在但空）；</li>
 *   <li>{@link ErrorValue}：取值过程异常；</li>
 *   <li>{@link NoPermission}：无权限（如 READ_PHONE_STATE 被拒）；</li>
 *   <li>{@link NoValue}：无值（字段不存在/不可用）。</li>
 * </ul>
 *
 * <ConnectivityUtils>调用方：JD Stat 特征采集（feature）在 provider 取值失败时按类别返回 "a"/"CheatAppDetector"/"JEN"/"JEPE"。
 */
public class JmaValueException extends RuntimeException {

    /** 空值（原 EmptyValue）。 */
    public static class EmptyValue extends JmaValueException {
    }

    /** 取值异常（原 ErrorValue）。 */
    public static class ErrorValue extends JmaValueException {
    }

    /** 无权限（原 NoPermission）。 */
    public static class NoPermission extends JmaValueException {
    }

    /** 无值（原 NoValue）。 */
    public static class NoValue extends JmaValueException {
    }
}
