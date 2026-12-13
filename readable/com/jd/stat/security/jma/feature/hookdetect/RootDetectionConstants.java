package com.jd.stat.security.jma.feature.hookdetect;

/**
 * Root/Hook 检测常量（原混淆类 {@code com.jd.stat.security.jma.feature.hookdetect.RootDetectionConstants}）。

 * <p><HookCheckUtils>版本说明</HookCheckUtils>：本文件为第 133 号早期语义化版本（原类 hookdetect.a），
 * 最新/完整版见 {@code readable/com/jd/stat/security/jma/feature/hookdetect/RootPaths.java}（#363）。
 */
public final class RootDetectionConstants {

    /** root 管理 App 包名（原 field25046）。 */
    public static final String[] ROOT_APPS = {
            "eu.chainfire.supersu", "com.koushikdutta.superuser", "com.thirdparty.superuser",
            "com.yellowes.su", "com.qihoo.permmgr", "com.wmshua.wmroot", "com.baidu.easyroot",
            "com.baiyi_mobile.easyroot", "com.mgyun.shua.su", "com.z4mod.z4root",
            "com.shuame.rootgenius", "com.zhiqupk.root", "com.kingroot.kinguser",
            "com.apkol.root", "com.corner23.android.universalandroot", "com.roothelper"
    };

    /** Hook 框架包名（原 field25047）。 */
    public static final String[] HOOK_APPS = {
            "de.robv.android.xposed.installer", "com.saurik.substrate",
            "com.zachspong.temprootremovejb", "com.amphoras.hidemyroot",
            "com.amphoras.hidemyrootadfree", "com.formyhm.hiderootPremium",
            "com.formyhm.hideroot"
    };

    /** su 二进制搜索目录（原 field25048）。 */
    public static final String[] SU_PATHS = {
            "/data/local/", "/data/local/bin/", "/data/local/xbin/", "/sbin/", "/su/bin/",
            "/system/bin/", "/system/bin/.ext/", "/system/bin/failsafe/", "/system/sd/xbin/",
            "/system/usr/we-need-root/", "/system/xbin/", "/cache/", "/data/", "/dev/"
    };

    /** 可写系统目录（原 field25049）。 */
    public static final String[] SYSTEM_PATHS = {
            "/system", "/system/bin", "/system/sbin", "/system/xbin", "/vendor/bin",
            "/sbin", "/etc"
    };

    private RootDetectionConstants() {
    }
}
