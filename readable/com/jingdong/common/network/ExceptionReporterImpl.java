package com.jingdong.common.network;

import android.content.Context;
import android.text.TextUtils;
import com.jingdong.app.mall.performance.PerformanceReporter;
import com.jingdong.jdexreport.einterface.InitCommonInfo;
import com.jingdong.jdexreport.einterface.OnPermissionCheckListener;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.depend.DependUtil;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.utils.PackageInfoUtil;
import performance.jd.jdreportperformance.JDReportInterface;

/**
 * 逆向注释：`com/jingdong/common/network/ExceptionReporterImpl.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>updateGuid</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>init</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ExceptionReporterImpl implements ExceptionReporter.ExtraComponentInitializer {

    class a implements OnPermissionCheckListener {
        a() {
        }

        @Override // com.jingdong.jdexreport.einterface.OnPermissionCheckListener
        public String updateGuid() {
            return DependUtil.getInstance().getDepend().getUUID();
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.ExceptionReporter.ExtraComponentInitializer
    public InitCommonInfo init() {
        String text2;
        InitCommonInfo initCommonInfo = new InitCommonInfo();
        initCommonInfo.appv = PackageInfoUtil.getVersionName();
        initCommonInfo.hmv = PackageInfoUtil.getHarmonyVersionName();
        initCommonInfo.cpuModel = PackageInfoUtil.getCpuModel();
        initCommonInfo.build = String.valueOf(PackageInfoUtil.getVersionCode());
        Context applicationContext = JdSdk.getInstance().getApplicationContext();
        if (applicationContext != null && TextUtils.equals("com.jd.waimai", applicationContext.getPackageName())) {
            text2 = PerformanceReporter.DRA_TAKEOUT;
        } else if (applicationContext != null && TextUtils.equals("com.jingdong.joyai.app", applicationContext.getPackageName())) {
            text2 = PerformanceReporter.DRA_JOYAI;
        } else if (applicationContext != null && TextUtils.equals("com.jingdong.app.jkcmall", applicationContext.getPackageName())) {
            text2 = PerformanceReporter.DRA_JKC;
        } else if (applicationContext != null && TextUtils.equals("com.jd.jkc", applicationContext.getPackageName())) {
            text2 = PerformanceReporter.DRA_JKC_NEW;
        } else if (applicationContext != null && TextUtils.equals("com.suhulei.ta", applicationContext.getPackageName())) {
            text2 = PerformanceReporter.DRA_TA;
        } else if (applicationContext == null || !TextUtils.equals("com.jingdong.pdj", applicationContext.getPackageName())) {
            text2 = (applicationContext == null || !TextUtils.equals("com.jd.jdlite", applicationContext.getPackageName())) ? "4" : "9";
        } else {
            text2 = PerformanceReporter.DRA_DAOJIA;
        }
        initCommonInfo.appId = text2;
        initCommonInfo.pkgType = JdSdk.getInstance().getPkgType();
        initCommonInfo.guid = DependUtil.getInstance().getDepend().getUUID();
        initCommonInfo.launchId = JDReportInterface.getLaunchId();
        initCommonInfo.setCheckListener(new a());
        initCommonInfo.zipFlag = 1;
        return initCommonInfo;
    }
}
