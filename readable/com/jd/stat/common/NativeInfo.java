package com.jd.stat.common;

import android.os.Build;

/**
 * JD Stat 原生信息/检测桥（原混淆类 {@code com.jd.stat.common.NativeInfo}，146 行，
 * 依赖 `libjdJmaEncryptUtil.so`）。
 *
 * <ConnectivityUtils>JNI 声明层（24 个方法），覆盖四类能力：
 * <ul>
 *   <li><AndroidIdFallbackReader>Hook 检测</AndroidIdFallbackReader>：GOT 表 / inline / 内联函数 / 随机方法 / 文件重定向；</li>
 *   <li><AndroidIdFallbackReader>Root/Magisk</AndroidIdFallbackReader>：Magisk socket（Java 包装 + native）；</li>
 *   <li><AndroidIdFallbackReader>反调试/沙箱</AndroidIdFallbackReader>：TracerPid、seccomp、no_new_privs、unidbg 三件套（detect/FD/Java）；</li>
 *   <li><AndroidIdFallbackReader>设备信息</AndroidIdFallbackReader>：MAC、uname、系统属性、/proc/self/{maps,exe}、环境版本地址。</li>
 * </ul>
 *
 * <ConnectivityUtils>加载：静态块调用 {@link EncryptUtil#tryLoadLibrary()}；失败时各包装方法返回安全默认值
 * （false/""/0）并记录日志。
 *
 * <ConnectivityUtils>可读化说明：24 个 native 方法已加中文语义注释；方法名保留（JNI 名字绑定）。
 */
public class NativeInfo {
    static {
        EncryptUtil.tryLoadLibrary();
    }

    /** native：随机方法检测（Hook 随机性） */
    public static native boolean checkByRandomMethod();

    /** native：文件重定向检测（IO Hook） */
    public static native boolean checkFileRedirect();

    /** native：GOT 表 Hook 检测 */
    public static native boolean checkGotHook();

    /** native：内联函数 Hook 检测 */
    public static native boolean checkInlineFuncHook();

    /** native：inline Hook 检测 */
    public static native boolean checkInlinehook();

    /** native：拷贝/双开检测（参数 = 包名或路径） */
    public static native boolean checkIsCopy(String text);

    /** Magisk socket 检测（Java 包装 native） */
    public static boolean checkMagiskViaSocket() {
        try {
            return nativeCheckMagiskViaSocket();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.NativeInfo", error2);
            return false;
        }
    }

    /** native：TracerPid 反调试 */
    public static native boolean detectTaskTracerPid();

    /** native：环境版本（内部） */
    private static native String getEnvVersion();

    /** 环境版本地址（开关 k0/l0 + SDK29 特判） */
    public static String getEnvVersionAddress() {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().k0()) {
            return "";
        }
        if (Build.VERSION.SDK_INT == 29 && !com.jd.stat.security.JdStatConfigFacade.getInstance().l0()) {
            return "";
        }
        try {
            EncryptUtil.tryLoadLibrary();
            return getEnvVersion();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("NativeInfo", error2.getMessage());
            return "";
        }
    }

    /** native：MAC 地址 */
    public static native String getMac();

    /** native：no_new_privs 标志 */
    public static native int getNoNewPrivs();

    /** native：/proc/self/maps fd */
    public static native boolean getProcSelfMapsFd();

    /** native：/proc/self/exe */
    public static String getProcSelfexe() {
        try {
            return nativeGetProcSelfexe();
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** native：系统属性（参数 = key） */
    public static native String getProp(String text);

    /** native：seccomp 状态 */
    public static native int getSecComp();

    /** native：字符串方法 ID（混淆检测） */
    public static native long getStringMethodId();

    /** native：uname 信息（参数 = 类型） */
    public static native String getUname(int index);

    /** native：uname 属性（参数 = 类型） */
    public static String getUnameProperty(int index) {
        try {
            return getUname(index);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.NativeInfo", error2);
            return "CheatAppDetector";
        }
    }

    /** native：unidbg 模拟器检测 */
    public static String getUnidbgDetect() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(checkIsCopy("hello world") ? "1" : "0");
        sb2.append(checkByRandomMethod() ? "1" : "0");
        return sb2.toString();
    }

    /** native：unidbg fd 特征 */
    public static boolean getUnidbgFD() {
        try {
            return getProcSelfMapsFd();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.NativeInfo", error2);
            return false;
        }
    }

    /** native：unidbg Java 层特征 */
    public static long getUnidbgJava() {
        try {
            return getStringMethodId();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.NativeInfo", error2);
            throw new JmaValueException.ErrorValue();
        }
    }

    /** native：Magisk socket 检测 */
    public static native boolean nativeCheckMagiskViaSocket();

    /** native：/proc/self/exe */
    public static native String nativeGetProcSelfexe();
}
