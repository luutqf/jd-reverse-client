package com.jingdong.jdsdk.mta;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.jdma.minterface.ClickInterfaceParam;
import com.jingdong.jdma.minterface.ExposureInterfaceParam;
import com.jingdong.jdma.minterface.MtaViewParam;
import com.jingdong.jdma.minterface.PvInterfaceParam;
import com.jingdong.jdma.minterface.SysInterfaceParam;
import com.jingdong.jdsdk.mta.param.JDMASpmBean;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/JDMASchemaUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getJsonSchemaString</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getMap</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isFastDoubleInit</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>sendSchemaSpmClick</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>sendSchemaSpmExposure</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>sendSchemaSpmPv</code></td><td>4</td></tr>
 * <tr><td>7</td><td>public</td><td><code>sendSchemaSpmSys</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDMASchemaUtils {
    private static long lastInitTime;

    private static String getJsonSchemaString(Object obj) {
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "schemaSpmReduceEnable", "enable")) || obj == null) {
            return "";
        }
        try {
            return new Gson().toJson(obj);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static HashMap<String, String> getMap(JSONObject json2) {
        HashMap<String, String> map = new HashMap<>();
        if (json2 == null) {
            return map;
        }
        try {
            Iterator<String> itKeys = json2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = json2.optString(next);
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                    map.put(next, strOptString);
                }
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    public static boolean isFastDoubleInit() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long value = jCurrentTimeMillis - lastInitTime;
        if (0 < value && value < 1000) {
            return true;
        }
        lastInitTime = jCurrentTimeMillis;
        return false;
    }

    public static void sendSchemaSpmClick(@NonNull Context context, @NonNull JDMASpmBean jDMASpmBean, Object obj) {
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "schemaSpmEnable", "enable")) || context == null || jDMASpmBean == null) {
            return;
        }
        try {
            ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
            clickInterfaceParam.event_id = jDMASpmBean.getEventId();
            clickInterfaceParam.page_id = jDMASpmBean.getPageId();
            clickInterfaceParam.spm = jDMASpmBean.getSpm();
            clickInterfaceParam.scm = jDMASpmBean.getScm();
            clickInterfaceParam.biz_type = jDMASpmBean.getBiz_type();
            clickInterfaceParam.scene = jDMASpmBean.getScene();
            clickInterfaceParam.jsonParam = getJsonSchemaString(obj);
            JDMtaUtils.sendSPMClickData(context, clickInterfaceParam, null);
        } catch (Throwable unused) {
        }
    }

    public static void sendSchemaSpmExposure(@NonNull Context context, @NonNull JDMASpmBean jDMASpmBean, Object obj, MtaViewParam mtaViewParam) {
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "schemaSpmEnable", "enable")) || context == null || jDMASpmBean == null) {
            return;
        }
        try {
            ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
            exposureInterfaceParam.eventId = jDMASpmBean.getEventId();
            exposureInterfaceParam.page_id = jDMASpmBean.getPageId();
            exposureInterfaceParam.spm = jDMASpmBean.getSpm();
            exposureInterfaceParam.scm = jDMASpmBean.getScm();
            exposureInterfaceParam.biz_type = jDMASpmBean.getBiz_type();
            exposureInterfaceParam.scene = jDMASpmBean.getScene();
            exposureInterfaceParam.jsonParam = getJsonSchemaString(obj);
            JDMtaUtils.sendSPMExposureData(context, exposureInterfaceParam, null, mtaViewParam);
        } catch (Throwable unused) {
        }
    }

    public static void sendSchemaSpmPv(@NonNull Context context, @NonNull Object obj, @NonNull JDMASpmBean jDMASpmBean, Object obj2) {
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "schemaSpmEnable", "enable")) || context == null || jDMASpmBean == null) {
            return;
        }
        try {
            PvInterfaceParam pvInterfaceParam = new PvInterfaceParam();
            pvInterfaceParam.page_id = jDMASpmBean.getPageId();
            pvInterfaceParam.spm = jDMASpmBean.getSpm();
            pvInterfaceParam.scm = jDMASpmBean.getScm();
            pvInterfaceParam.biz_type = jDMASpmBean.getBiz_type();
            pvInterfaceParam.scene = jDMASpmBean.getScene();
            pvInterfaceParam.page_param = getJsonSchemaString(obj2);
            JDMtaUtils.sendSPMPvData(context, obj, pvInterfaceParam, null);
        } catch (Throwable unused) {
        }
    }

    public static void sendSchemaSpmSys(@NonNull Context context, @NonNull JDMASpmBean jDMASpmBean, Object obj) {
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "schemaSpmEnable", "enable")) || context == null || jDMASpmBean == null) {
            return;
        }
        try {
            SysInterfaceParam sysInterfaceParam = new SysInterfaceParam();
            sysInterfaceParam.spm = jDMASpmBean.getSpm();
            sysInterfaceParam.scm = jDMASpmBean.getScm();
            sysInterfaceParam.biz_type = jDMASpmBean.getBiz_type();
            sysInterfaceParam.scene = jDMASpmBean.getScene();
            sysInterfaceParam.jsonParam = getJsonSchemaString(obj);
            JDMtaUtils.sendSysDataSPM(context, sysInterfaceParam, null);
        } catch (Throwable unused) {
        }
    }
}
