package com.jd.stat.security.jma.feature.hookdetect;

/**
 * Root 检测路径/包名表（原混淆类 {@code com.jd.stat.security.jma.feature.hookdetect.RootDetectionConstants}，17 行）。
 *
 * <p>4 组常量：
 * <table border="1">
 *   <tr><th>常量</th><th>数量</th><th>内容</th></tr>
 *   <tr><td>ROOT_PACKAGES</td><td>16</td><td>SuperSU/Superuser/KingRoot/360/百度一键 root 包名</td></tr>
 *   <tr><td>HIDE_PACKAGES</td><td>7</td><td>Xposed/HideMyRoot/temprootremovejb 等隐藏工具</td></tr>
 *   <tr><td>SU_SEARCH_PATHS</td><td>14</td><td>su 搜索路径（/data/local、/sbin、/system/xbin…）</td></tr>
 *   <tr><td>WRITE_PATHS</td><td>7</td><td>可写系统路径（/system、/vendor/bin…）</td></tr>
 * </table>
 *
 * <p>被 {@code RootCheckUtils}（RootCheckUtils）与 {@code HookCheckUtils}（HookCheckUtils）使用。
 */
public final class RootPaths {

    /** Root 应用包名（原 field25046）。 */
    public static final String[] ROOT_PACKAGES = {
            "eu.chainfire.supersu", "com.koushikdutta.superuser",
            "com.thirdparty.superuser", "com.yellowes.su", "com.qihoo.permmgr",
            "com.wmshua.wmroot", "com.baidu.easyroot", "com.baiyi_mobile.easyroot",
            "com.mgyun.shua.su", "com.z4mod.z4root", "com.shuame.rootgenius",
            "com.zhiqupk.root", "com.kingroot.kinguser", "com.apkol.root",
            "com.corner23.android.universalandroot", "com.roothelper"
    };

    /** 隐藏 root 工具（原 field25047）。 */
    public static final String[] HIDE_PACKAGES = {
            "de.robv.android.xposed.installer", "com.saurik.substrate",
            "com.zachspong.temprootremovejb", "com.amphoras.hidemyroot",
            "com.amphoras.hidemyrootadfree", "com.formyhm.hiderootPremium",
            "com.formyhm.hideroot"
    };

    /** su 搜索路径（原 field25048）。 */
    public static final String[] SU_SEARCH_PATHS = {
            "/data/local/", "/data/local/bin/", "/data/local/xbin/", "/sbin/",
            "/su/bin/", "/system/bin/", "/system/bin/.ext/", "/system/bin/failsafe/",
            "/system/sd/xbin/", "/system/usr/we-need-root/", "/system/xbin/",
            "/cache/", "/data/", "/dev/"
    };

    /** 系统可写路径（原 field25049）。 */
    public static final String[] WRITE_PATHS = {
            "/system", "/system/bin", "/system/sbin", "/system/xbin",
            "/vendor/bin", "/sbin", "/etc"
    };
}
