package com.jd.stat.common;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import org.json.JSONObject;
import java.io.File;
import java.util.LinkedList;

/**
 * 黑产/作弊应用检测（原混淆类 {@code com.jd.stat.common.CheatAppDetector}，223 行）。
 *
 * <ConnectivityUtils>JD Stat 的**作弊 App 黑名单检测器**，维护 176 个包名黑名单（field24441）+ 5 个 JD 开放协议（field24440）：
 *
 * <h3>A. JD 开放协议克隆检测（{@link #getHEX()}）</h3>
 * <pre>
 * schemes: openapp.jdmobile / openApp.jdMobile / openjd / jdpayopen / jdpay
 * 遍历 queryIntentActivities → 返回 (schemes, packages)（排除 com.jingdong.app.mall 自身）
 * </pre>
 *
 * <h3>B. 黑名单类别（176 个包名）</h3>
 * <table border="1">
 *   <tr><th>类别</th><th>数量</th><th>代表包名</th></tr>
 *   <tr><td><b>模拟器</b></td><td>6</td><td>genymotion / bluestacks / bignox / cloudmachine</td></tr>
 *   <tr><td><b>Root 工具</b></td><td>30</td><td>kingroot / magisk / supersu / rootcloak / xposed</td></tr>
 *   <tr><td><b>多开/分身</b></td><td>21</td><td>parallelspace / dualaid / 分身大师 / vapp / 虚拟空间</td></tr>
 *   <tr><td><b>虚拟定位</b></td><td>22</td><td>fakelocation / fakemap / 天下游 / 微信定位</td></tr>
 *   <tr><td><b>自动化脚本</b></td><td>13</td><td>autojs / touchsprite / 按键精灵 / appium / stf</td></tr>
 *   <tr><td><b>其他作弊/工具</b></td><td>84</td><td>minicap / sslcapture / 改机 / 模拟手势</td></tr>
 * </table>
 *
 * <h3>C. 176 个黑名单包名全表</h3>
 * <table border="1">
 *   <tr><th>包名</th><th>包名</th><th>包名</th><th>包名</th><th>包名</th></tr>
| `com.google.android.launcher.layouts.genymotion` | `com.bluestacks` | `com.bignox.app` | `com.eonsun.root` | `com.qihoo.permmgr` |
| `com.firstapq` | `cocoon.crimson.roots` | `com.hostei.exsetup` | `com.gmd.immersive` | `com.goodmooddroid.gesturecontrol` |
| `com.hroot.www.hrootnews` | `com.kingroot.kinguser` | `com.cafeteam.user` | `chili.app.mi6tool` | `com.pky.mifontinstaller` |
| `com.kdfly.miuihelper` | `app.greyshirts.sslcapture` | `com.speedsoftware.rootexplorer` | `com.apkol.root` | `com.rootuninstaller.pro` |
| `com.mgyun.shua.su` | `com.cpu82.roottoolcase` | `com.juxian.jxbestroot` | `com.shuame.rootgenius` | `com.myrootexplorer` |
| `com.NBRootwifl.urtws` | `com.vroot.hyn` | `com.zhiqupk.root` | `com.corner23.android.universalandroot` | `com.skeleton.root` |
| `com.fansapk.rootex` | `com.xxnoroot` | `com.jianjia.firewall` | `cn.com.opda.android.update` | `com.flamingo.cloudmachine` |
| `com.baiyi_mobile.easyroot` | `mobi.bihu.recovery` | `com.qitu.market` | `com.wmshua.wmroot` | `cn.hd.mobileforce` |
| `com.screeclibinvoke` | `shouyou.luping.jingl` | `com.smart.swkey` | `com.kiuasgames.rootworld` | `com.baidu.easyroot` |
| `com.wksall` | `com.genymotion.superuser` | `com.qihoo.magic` | `com.example.manyopen` | `com.parallelspace.multipleaccounts.appclone` |
| `com.excelliance.dualaid.vend` | `com.duv.example` | `com.wifi.box` | `com.godinsec.godinsec_private_space` | `com.lylm.dkzs` |
| `com.zeyilinxin.wavatar` | `com.youtang.youtang_private_space_multi` | `com.mi.multifission` | `com.sheep2.dkfs` | `com.qihoo.magic.xposed` |
| `com.cn.doubleapp` | `com.rinzz.avatar` | `com.excelliance.dualaid` | `com.ssapk.smartapp` | `com.wqhy.qqdkb` |
| `com.bly.dkplat` | `com.example.readidtest` | `com.magic.app.reader01` | `com.tyzhzxl.wxdkdsqd04` | `com.tom.kaikaikai` |
| `com.ludashi.dualspace` | `com.rinzz.avataryouzi` | `com.leaves.mulopen` | `com.rinzz.wdf` | `com.plda.dualapp` |
| `com.sheep2.xyfs` | `com.smallyin.Avaassis` | `com.xuanmutech.fenkai` | `com.jtjsb.yingyongfenshen` | `com.huihui.multopen` |
| `com.qihoo.magic_mutiple` | `com.weishang.sfduokai` | `com.keyuanmeng.wsfs` | `cn.fingera.mutlapp` | `com.tools.vaclone` |
| `com.juying.Jixiaomi.fenshen` | `com.svm.proteinbox_multi` | `com.xunrui.gamesaggregator` | `cn.com.vapp.nxfs` | `io.virtualapp.luohe` |
| `com.meta.app.fenshen` | `com.multi.app` | `com.soft.apk008v` | `com.cyzen.toolbox` | `com.lmiot.autotool` |
| `com.omarea.vboot` | `com.VTechno.androididchanger` | `com.shyl.artifact` | `com.doubee.ig` | `name.caiyao.sporteditor` |
| `zpp.wjy.xxsq` | `com.placering51.wap` | `com.lerist.fakelocation` | `com.hy.hywatch.t1` | `com.rong.xposed.fakelocation` |
| `com.finger.location` | `com.xingkong.kilolocation` | `com.dingweizshou` | `com.deniu.daniu` | `com.txy.anywhere` |
| `com.placeringqp.wap` | `com.cxjz.kaitian.locationsssh` | `com.yy.monidingwei` | `net.wecare.home` | `com.dtyh.locationfriend` |
| `com.xiaoqiang.location` | `com.ctbri.smartgraze` | `com.cc.meader.xdfree.locate` | `com.unking.weiguanai` | `com.dhuiwqna.xewqqem` |
| `com.kk.dingwei` | `com.zhongan.papa` | `com.pho.course` | `com.kmflocation.dn` | `com.findhim` |
| `com.yy.kaitian.phonelocationfifth` | `com.gps.appnew3` | `com.yy.kaitian.phonelocationone` | `com.ppkj.ppmonitor` | `com.xcloudtech.locate` |
| `com.lylm.virtualposition` | `com.chinamobile.iot.find` | `com.node.locationtrace` | `com.akuan.friend` | `xyz.wehere` |
| `com.app.aenson` | `cn.chinachip.qqwatch` | `com.seeworld.immediateposition` | `com.imibean.client` | `com.gps.location.gpstracker` |
| `com.yitong.pandabus.jingwei` | `com.sadjoke.fake` | `io.xudwoftencentmm` | `io.xudwofdd` | `com.felix.dingmock` |
| `com.xiaoya.xndw` | `com.perfay.blackcat.ui` | `de.robv.android.xposed.installer` | `com.devadvance.rootcloak2` | `just.trust.me` |
| `io.va.exposed` | `me.weishu.exp` | `com.topjohnwu.magisk` | `org.itxtech.daedalus` | `com.ansoft.utilitybox` |
| `zone.bytesreverser.xposeddeviceidmaskerfree` | `li.lingfeng.ltweaks` | `com.bigsing.fakemap` | `com.gnufabio.simeditor` | `com.fakemygps.android` |
| `eu.faircode.xlua` | `com.thermatk.android.xf.fakegapps` | `org.autojs.autojs` | `com.tsdev.android` | `com.touchspriteent.android` |
| `com.touchsprite.android` | `com.duokaiqi.virtual` | `com.bly.dkplat` | `com.example.timeshowfloating` | `com.stardust.scriptdroid` |
| `io.appium.android.apis` | `io.appium.settings` | `com.android.development` | `jp.co.cyberagent.stf` | `yk.juejin` |
| `com.cyjh.mobileanjianen` |
 * </table>
 *
 * <h3>D. 其他方法</h3>
 * <table border="1">
 *   <tr><th>方法</th><th>语义</th></tr>
 *   <tr><td>getSHA1()</td><td>默认 Launcher 包名（HOME intent → 脱敏）</td></tr>
 *   <tr><td>getMINICAPMINITOUCH()</td><td>minicap/minitouch 进程检测（SDK<26）/ "00"</td></tr>
 *   <tr><td>AppInfoUtils()</td><td>Q().X() root 文件列表存在检测</td></tr>
 *   <tr><td>getHEX(Context)</td><td>黑名单遍历已安装检测（含 Q().W() 动态黑名单）</td></tr>
 *   <tr><td>getSHA1(Context)</td><td>包信息 JSON（签名/应用名）</td></tr>
 *   <tr><td>getHEX(Context,String) / getSHA1(Context,String)</td><td>单包信息/签名数组</td></tr>
 *   <tr><td>getHEX(PackageManager,String,StringBuilder)</td><td>单包检测辅助</td></tr>
 *   <tr><td>getHEX(StringBuilder,String,PackageInfo,String)</td><td>包信息拼接辅助</td></tr>
 * </table>
 *
 * <ConnectivityUtils>可读化说明：本文件为结构文档 + 全量包名表；完整方法实现见原文件。
 */
public class CheatAppDetector {

    /** JD 开放协议 scheme（原 field24440）。 */
    private static final String[] JD_SCHEMES = {
            "openapp.jdmobile", "openApp.jdMobile", "openjd", "jdpayopen", "jdpay"
    };

    /** 作弊应用黑名单（原 field24441，176 个）。 */
    private static final String[] CHEAT_PACKAGES = {

            "com.google.android.launcher.layouts.genymotion",
            "com.bluestacks",
            "com.bignox.app",
            "com.eonsun.root",
            "com.qihoo.permmgr",
            "com.firstapq",
            "cocoon.crimson.roots",
            "com.hostei.exsetup",
            "com.gmd.immersive",
            "com.goodmooddroid.gesturecontrol",
            "com.hroot.www.hrootnews",
            "com.kingroot.kinguser",
            "com.cafeteam.user",
            "chili.app.mi6tool",
            "com.pky.mifontinstaller",
            "com.kdfly.miuihelper",
            "app.greyshirts.sslcapture",
            "com.speedsoftware.rootexplorer",
            "com.apkol.root",
            "com.rootuninstaller.pro",
            "com.mgyun.shua.su",
            "com.cpu82.roottoolcase",
            "com.juxian.jxbestroot",
            "com.shuame.rootgenius",
            "com.myrootexplorer",
            "com.NBRootwifl.urtws",
            "com.vroot.hyn",
            "com.zhiqupk.root",
            "com.corner23.android.universalandroot",
            "com.skeleton.root",
            "com.fansapk.rootex",
            "com.xxnoroot",
            "com.jianjia.firewall",
            "cn.com.opda.android.update",
            "com.flamingo.cloudmachine",
            "com.baiyi_mobile.easyroot",
            "mobi.bihu.recovery",
            "com.qitu.market",
            "com.wmshua.wmroot",
            "cn.hd.mobileforce",
            "com.screeclibinvoke",
            "shouyou.luping.jingl",
            "com.smart.swkey",
            "com.kiuasgames.rootworld",
            "com.baidu.easyroot",
            "com.wksall",
            "com.genymotion.superuser",
            "com.qihoo.magic",
            "com.example.manyopen",
            "com.parallelspace.multipleaccounts.appclone",
            "com.excelliance.dualaid.vend",
            "com.duv.example",
            "com.wifi.box",
            "com.godinsec.godinsec_private_space",
            "com.lylm.dkzs",
            "com.zeyilinxin.wavatar",
            "com.youtang.youtang_private_space_multi",
            "com.mi.multifission",
            "com.sheep2.dkfs",
            "com.qihoo.magic.xposed",
            "com.cn.doubleapp",
            "com.rinzz.avatar",
            "com.excelliance.dualaid",
            "com.ssapk.smartapp",
            "com.wqhy.qqdkb",
            "com.bly.dkplat",
            "com.example.readidtest",
            "com.magic.app.reader01",
            "com.tyzhzxl.wxdkdsqd04",
            "com.tom.kaikaikai",
            "com.ludashi.dualspace",
            "com.rinzz.avataryouzi",
            "com.leaves.mulopen",
            "com.rinzz.wdf",
            "com.plda.dualapp",
            "com.sheep2.xyfs",
            "com.smallyin.Avaassis",
            "com.xuanmutech.fenkai",
            "com.jtjsb.yingyongfenshen",
            "com.huihui.multopen",
            "com.qihoo.magic_mutiple",
            "com.weishang.sfduokai",
            "com.keyuanmeng.wsfs",
            "cn.fingera.mutlapp",
            "com.tools.vaclone",
            "com.juying.Jixiaomi.fenshen",
            "com.svm.proteinbox_multi",
            "com.xunrui.gamesaggregator",
            "cn.com.vapp.nxfs",
            "io.virtualapp.luohe",
            "com.meta.app.fenshen",
            "com.multi.app",
            "com.soft.apk008v",
            "com.cyzen.toolbox",
            "com.lmiot.autotool",
            "com.omarea.vboot",
            "com.VTechno.androididchanger",
            "com.shyl.artifact",
            "com.doubee.ig",
            "name.caiyao.sporteditor",
            "zpp.wjy.xxsq",
            "com.placering51.wap",
            "com.lerist.fakelocation",
            "com.hy.hywatch.t1",
            "com.rong.xposed.fakelocation",
            "com.finger.location",
            "com.xingkong.kilolocation",
            "com.dingweizshou",
            "com.deniu.daniu",
            "com.txy.anywhere",
            "com.placeringqp.wap",
            "com.cxjz.kaitian.locationsssh",
            "com.yy.monidingwei",
            "net.wecare.home",
            "com.dtyh.locationfriend",
            "com.xiaoqiang.location",
            "com.ctbri.smartgraze",
            "com.cc.meader.xdfree.locate",
            "com.unking.weiguanai",
            "com.dhuiwqna.xewqqem",
            "com.kk.dingwei",
            "com.zhongan.papa",
            "com.pho.course",
            "com.kmflocation.dn",
            "com.findhim",
            "com.yy.kaitian.phonelocationfifth",
            "com.gps.appnew3",
            "com.yy.kaitian.phonelocationone",
            "com.ppkj.ppmonitor",
            "com.xcloudtech.locate",
            "com.lylm.virtualposition",
            "com.chinamobile.iot.find",
            "com.node.locationtrace",
            "com.akuan.friend",
            "xyz.wehere",
            "com.app.aenson",
            "cn.chinachip.qqwatch",
            "com.seeworld.immediateposition",
            "com.imibean.client",
            "com.gps.location.gpstracker",
            "com.yitong.pandabus.jingwei",
            "com.sadjoke.fake",
            "io.xudwoftencentmm",
            "io.xudwofdd",
            "com.felix.dingmock",
            "com.xiaoya.xndw",
            "com.perfay.blackcat.ui",
            "de.robv.android.xposed.installer",
            "com.devadvance.rootcloak2",
            "just.trust.me",
            "io.va.exposed",
            "me.weishu.exp",
            "com.topjohnwu.magisk",
            "org.itxtech.daedalus",
            "com.ansoft.utilitybox",
            "zone.bytesreverser.xposeddeviceidmaskerfree",
            "li.lingfeng.ltweaks",
            "com.bigsing.fakemap",
            "com.gnufabio.simeditor",
            "com.fakemygps.android",
            "eu.faircode.xlua",
            "com.thermatk.android.xf.fakegapps",
            "org.autojs.autojs",
            "com.tsdev.android",
            "com.touchspriteent.android",
            "com.touchsprite.android",
            "com.duokaiqi.virtual",
            "com.bly.dkplat",
            "com.example.timeshowfloating",
            "com.stardust.scriptdroid",
            "io.appium.android.apis",
            "io.appium.settings",
            "com.android.development",
            "jp.co.cyberagent.stf",
            "yk.juejin",
            "com.cyjh.mobileanjianen"
    };

    /** JD 协议克隆检测（原方法 a）。 */
    public static Pair<String, String> getHEX() {
        Intent intent = new Intent();
        StringBuilder schemes = new StringBuilder();
        StringBuilder packages = new StringBuilder();
        for (String scheme : JD_SCHEMES) {
            intent.setData(new Uri.Builder().scheme(scheme).build());
            for (ResolveInfo info : com.jd.stat.security.JdStatGlobalContext.field24887
                    .getPackageManager().queryIntentActivities(intent, 0)) {
                String pkg = info.activityInfo.packageName;
                if (!TextUtils.equals("com.jingdong.app.mall", pkg)) {
                    packages.append(pkg).append(",");
                    schemes.append(scheme).append(",");
                }
            }
        }
        if (packages.length() > 0) {
            packages.deleteCharAt(packages.length() - 1);
        }
        if (schemes.length() > 0) {
            schemes.deleteCharAt(schemes.length() - 1);
        }
        return new Pair<>(schemes.toString(), packages.toString());
    }

    /** 默认 Launcher（原方法 b）。 */
    public static String getSHA1() {
        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_HOME);
        ResolveInfo info = com.jd.stat.security.JdStatGlobalContext.field24887.getPackageManager()
                .resolveActivity(intent, 0);
        return info == null ? "" : com.jd.stat.common.utils.JdStatUtils.getNULL(
                info.activityInfo.packageName);
    }

    /** minicap/minitouch 检测（原方法 c）。 */
    public static String getMINICAPMINITOUCH() {
        if (Build.VERSION.SDK_INT >= 26) {
            return "00";
        }
        LinkedList<String> list = new LinkedList<>();
        list.add("minicap");
        list.add("minitouch");
        return com.jd.stat.common.process.ProcessScanner.a(list);
    }

    /** root 文件存在检测（原方法 AppInfoUtils）。 */
    public static String AppInfoUtils() {
        LinkedList<String> found = new LinkedList<>();
        for (String path : com.jd.stat.security.JdStatConfigFacade.getInstance().X()) {
            File file = new File(path);
            if (file.exists()) {
                found.add(file.getName());
            }
        }
        return com.jd.stat.common.utils.JdStatUtils.a("###", found);
    }

    /** 黑名单检测（原方法 getHEX(Context)）。 */
    public static String getHEX(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            PackageManager manager = context.getPackageManager();
            for (String pkg : CHEAT_PACKAGES) {
                getHEX(manager, pkg, sb);
            }
            java.util.Set<String> dynamic = com.jd.stat.security.JdStatConfigFacade.getInstance().W();
            if (dynamic != null && !dynamic.isEmpty()) {
                for (String pkg : dynamic) {
                    getHEX(manager, pkg, sb);
                }
            }
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    /** 单包检测辅助（原私有方法 getHEX(PackageManager,String,StringBuilder)）。 */
    private static void getHEX(PackageManager manager, String pkg, StringBuilder sb) {
        try {
            PackageInfo info = manager.getPackageInfo(pkg, 0);
            if (info != null) {
                sb.append(pkg).append("|").append(info.versionName).append(",");
            }
        } catch (Throwable unused) {
        }
    }

    /** 包信息 JSON（原方法 getSHA1(Context)）。 */
    public static JSONObject getSHA1(Context context) {
        JSONObject json = new JSONObject();
        try {
            PackageInfo info = context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 0);
            if (info != null) {
                json.put("packageName", info.packageName);
                json.put("versionName", info.versionName);
                json.put("versionCode", info.versionCode);
                json.put("signature", getHEX(context, info.packageName));
            }
        } catch (Throwable unused) {
        }
        return json;
    }

    /** 签名摘要（原方法 getHEX(Context,String)）。 */
    public static String getHEX(Context context, String pkg) {
        try {
            Signature[] signatures = getSHA1(context, pkg);
            return signatures == null || signatures.length == 0 ? ""
                    : getHEX(signatures[0].toByteArray());
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 签名数组（原方法 getSHA1(Context,String)）。 */
    public static Signature[] getSHA1(Context context, String pkg) {
        try {
            return context.getPackageManager().getPackageInfo(pkg,
                    PackageManager.GET_SIGNATURES).signatures;
        } catch (Throwable unused) {
            return null;
        }
    }

    /** SHA-1 （原私有方法 getSHA1(byte[])）。 */
    private static String getSHA1(byte[] data) {
        try {
            return getHEX(java.security.MessageDigest.getInstance("SHA1").digest(data));
        } catch (Throwable unused) {
            return "";
        }
    }

    /** hex（原私有方法 getHEX(byte[])）。 */
    private static String getHEX(byte[] data) {
        StringBuilder sb = new StringBuilder(data.length * 2);
        for (byte b : data) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }
}
