package com.jingdong.common.utils;

import android.text.TextUtils;
import android.view.View;
import com.jingdong.jdma.minterface.MtaViewParam;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.mta.JDMASchemaUtils;
import com.jingdong.jdsdk.mta.param.JDMASpmBean;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/utils/AddrKeyboardMtaHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>clickKeySPMMta</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>expSPMMta</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AddrKeyboardMtaHelper {
    private static final String EVENT_KEYBOARD_SPM_CLICK_PREFIX = "a0003.b000086.c00012894.";
    private static final String EVENT_KEYBOARD_SPM_EXP = "a0003.b000086.c00012894";
    private static final Map<String, String> KEY_SUFFIX_MAP;

    static {
        HashMap map = new HashMap();
        KEY_SUFFIX_MAP = map;
        map.put("楼", "Lou");
        map.put("号", "Hao");
        map.put("栋", "Dong");
        map.put("小区", "Xiaoqu");
        map.put("单元", "Danyuan");
        map.put("门", "Men");
        map.put("院", "Yuan");
        map.put("幢", "Zhuang");
        map.put("室", "Shi");
    }

    public static void clickKeySPMMta(String text2, String text22) {
        String text3 = KEY_SUFFIX_MAP.get(text22);
        if (TextUtils.isEmpty(text3)) {
            return;
        }
        JDMASchemaUtils.sendSchemaSpmClick(JdSdk.getInstance().getApplicationContext(), new JDMASpmBean.Builder(EVENT_KEYBOARD_SPM_CLICK_PREFIX + text3).setPageId(text2).build(), null);
    }

    public static void expSPMMta(String text2, View view) {
        JDMASpmBean jDMASpmBeanBuild = new JDMASpmBean.Builder(EVENT_KEYBOARD_SPM_EXP).setPageId(text2).build();
        MtaViewParam mtaViewParam = new MtaViewParam();
        mtaViewParam.weakFlowMapView = new WeakReference<>(view);
        JDMASchemaUtils.sendSchemaSpmExposure(JdSdk.getInstance().getApplicationContext(), jDMASpmBeanBuild, null, mtaViewParam);
    }
}
