package com.jingdong.common.utils;

import android.content.Context;
import com.jingdong.jdma.minterface.ClickInterfaceParam;
import com.jingdong.jdma.minterface.ExposureInterfaceParam;
import com.jingdong.jdma.minterface.MtaViewParam;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/utils/MessageLibMtaUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>sendClickDataWithExt</code></td><td>12</td></tr>
 * <tr><td>2</td><td>public</td><td><code>sendExposureDataWithExt</code></td><td>10</td></tr>
 * <tr><td>3</td><td>public</td><td><code>sendClickDataWithExt</code></td><td>13</td></tr>
 * <tr><td>4</td><td>public</td><td><code>sendExposureDataWithExt</code></td><td>11</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MessageLibMtaUtils {
    public static void sendClickDataWithExt(String text, Context context, String text2, String text3, String text4, String text5, String text6, String text7, String text8, String text9, HashMap<String, String> map) {
        sendClickDataWithExt(text, null, context, text2, text3, text4, text5, text6, text7, text8, text9, map);
    }

    public static void sendExposureDataWithExt(String text, Context context, String text2, String text3, String text4, String text5, String text6, String text7, HashMap<String, String> map) {
        sendExposureDataWithExt(text, null, context, text2, text3, text4, text5, text6, text7, map);
    }

    public static void sendClickDataWithExt(String text, String text2, Context context, String text3, String text4, String text5, String text6, String text7, String text8, String text9, String text10, HashMap<String, String> map) {
        ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
        clickInterfaceParam.spm = text;
        clickInterfaceParam.scm = text2;
        clickInterfaceParam.event_id = text3;
        clickInterfaceParam.event_param = text4;
        clickInterfaceParam.event_func = text5;
        clickInterfaceParam.page_id = text6;
        clickInterfaceParam.page_name = text7;
        clickInterfaceParam.page_param = text8;
        clickInterfaceParam.next_page_name = text9;
        clickInterfaceParam.jsonParam = text10;
        JDMtaUtils.sendSPMClickData(context, clickInterfaceParam, map);
    }

    public static void sendExposureDataWithExt(String text, String text2, Context context, String text3, String text4, String text5, String text6, String text7, String text8, HashMap<String, String> map) {
        ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
        exposureInterfaceParam.spm = text;
        exposureInterfaceParam.scm = text2;
        exposureInterfaceParam.page_name = text6;
        exposureInterfaceParam.page_id = text5;
        exposureInterfaceParam.eventId = text3;
        exposureInterfaceParam.eventParam = text4;
        exposureInterfaceParam.page_param = text7;
        exposureInterfaceParam.jsonParam = text8;
        JDMtaUtils.sendExposureData(context, exposureInterfaceParam, new MtaViewParam());
    }
}
