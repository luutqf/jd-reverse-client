package com.jingdong.common.utils;

import android.view.View;
import com.jingdong.jdma.minterface.MtaViewParam;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.mta.JDMASchemaUtils;
import com.jingdong.jdsdk.mta.param.JDMASpmBean;
import java.lang.ref.WeakReference;

/**
 * 逆向注释：`com/jingdong/common/utils/AddrBannerMtaHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>clickSPMMta</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>expSPMMta</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AddrBannerMtaHelper {
    private static final String EVENT_BANNER_SPM_CLICK = "a0003.b002693.c00012512.Notice_Bar";
    private static final String EVENT_BANNER_SPM_EXP = "a0003.b002693.c00012512.Notice_Bar";

    public static void clickSPMMta(String text) {
        JDMASchemaUtils.sendSchemaSpmClick(JdSdk.getInstance().getApplicationContext(), new JDMASpmBean.Builder("a0003.b002693.c00012512.Notice_Bar").setPageId(text).build(), null);
    }

    public static void expSPMMta(String text, View view) {
        JDMASpmBean jDMASpmBeanBuild = new JDMASpmBean.Builder("a0003.b002693.c00012512.Notice_Bar").setPageId(text).build();
        MtaViewParam mtaViewParam = new MtaViewParam();
        mtaViewParam.weakFlowMapView = new WeakReference<>(view);
        JDMASchemaUtils.sendSchemaSpmExposure(JdSdk.getInstance().getApplicationContext(), jDMASpmBeanBuild, null, mtaViewParam);
    }
}
