package com.jingdong.jdsdk.mta;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Keep;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.jdma.minterface.ClickInterfaceParam;
import com.jingdong.jdma.minterface.ExposureInterfaceParam;
import com.jingdong.jdma.minterface.MtaViewParam;
import com.jingdong.jdsdk.constant.JshopConst;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/JDMATowerUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getMap</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isFastDoubleInit</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>sendSPMClickData</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>sendSPMExposureData</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDMATowerUtils {
    private static long lastInitTime;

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

    public static void sendSPMClickData(Context context, String text2) {
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "JDMATowerEnable", "enable")) || context == null || TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            ClickInterfaceParam clickInterfaceParam = new ClickInterfaceParam();
            HashMap<String, String> map = getMap(new JSONObject(text2));
            if (map.containsKey("spm")) {
                clickInterfaceParam.spm = map.get("spm");
                map.remove("spm");
            }
            if (map.containsKey("biz_type")) {
                clickInterfaceParam.biz_type = map.get("biz_type");
                map.remove("biz_type");
            }
            if (map.containsKey("event_id")) {
                clickInterfaceParam.event_id = map.get("event_id");
                map.remove("event_id");
            }
            if (map.containsKey("event_param")) {
                clickInterfaceParam.event_param = map.get("event_param");
                map.remove("event_param");
            }
            if (map.containsKey("json_param")) {
                clickInterfaceParam.jsonParam = map.get("json_param");
                map.remove("json_param");
            }
            if (map.containsKey(JshopConst.KEY_PAGE_ID)) {
                clickInterfaceParam.page_id = map.get(JshopConst.KEY_PAGE_ID);
                map.remove(JshopConst.KEY_PAGE_ID);
            }
            if (map.containsKey("page_param")) {
                clickInterfaceParam.page_param = map.get("page_param");
                map.remove("page_param");
            }
            if (map.containsKey("page_name")) {
                clickInterfaceParam.page_name = map.get("page_name");
                map.remove("page_name");
            }
            JDMtaUtils.sendSPMClickData(context, clickInterfaceParam, map);
        } catch (Throwable unused) {
        }
    }

    public static void sendSPMExposureData(Context context, String text2, WeakReference<View> weakReference) {
        if ("0".equals(JDMobileConfig.getInstance().getConfig("jdma", "JDMATowerEnable", "enable")) || context == null || TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            ExposureInterfaceParam exposureInterfaceParam = new ExposureInterfaceParam();
            HashMap<String, String> map = getMap(new JSONObject(text2));
            if (map.containsKey("spm")) {
                exposureInterfaceParam.spm = map.get("spm");
                map.remove("spm");
            }
            if (map.containsKey("biz_type")) {
                exposureInterfaceParam.biz_type = map.get("biz_type");
                map.remove("biz_type");
            }
            if (map.containsKey("event_id")) {
                exposureInterfaceParam.eventId = map.get("event_id");
                map.remove("event_id");
            }
            if (map.containsKey("event_param")) {
                exposureInterfaceParam.eventParam = map.get("event_param");
                map.remove("event_param");
            }
            if (map.containsKey("json_param")) {
                exposureInterfaceParam.jsonParam = map.get("json_param");
                map.remove("json_param");
            }
            if (map.containsKey(JshopConst.KEY_PAGE_ID)) {
                exposureInterfaceParam.page_id = map.get(JshopConst.KEY_PAGE_ID);
                map.remove(JshopConst.KEY_PAGE_ID);
            }
            if (map.containsKey("page_param")) {
                exposureInterfaceParam.page_param = map.get("page_param");
                map.remove("page_param");
            }
            if (map.containsKey("page_name")) {
                exposureInterfaceParam.page_name = map.get("page_name");
                map.remove("page_name");
            }
            MtaViewParam mtaViewParam = new MtaViewParam();
            mtaViewParam.weakFlowMapView = weakReference;
            if (map.containsKey(JDMtaUtils.TRAFFIC_MAP_FLOOR_ID)) {
                mtaViewParam.flowMapFloorId = map.get(JDMtaUtils.TRAFFIC_MAP_FLOOR_ID);
            }
            if (map.containsKey(JDMtaUtils.TRAFFIC_MAP_EXT_FLOOR_ID)) {
                mtaViewParam.flowMapExtFloorId = map.get(JDMtaUtils.TRAFFIC_MAP_EXT_FLOOR_ID);
            }
            if (map.containsKey(JDMtaUtils.TRAFFIC_MAP_POSITION_ID)) {
                mtaViewParam.flowMapPositionId = map.get(JDMtaUtils.TRAFFIC_MAP_POSITION_ID);
            }
            if (map.containsKey(JDMtaUtils.TRAFFIC_MAP_MATERIAL_ID)) {
                mtaViewParam.flowMapMaterialId = map.get(JDMtaUtils.TRAFFIC_MAP_MATERIAL_ID);
            }
            if (map.containsKey(JDMtaUtils.TRAFFIC_MAP_MATERIAL_NAME)) {
                mtaViewParam.flowMapMaterialName = map.get(JDMtaUtils.TRAFFIC_MAP_MATERIAL_NAME);
            }
            if (map.containsKey(JDMtaUtils.TRAFFIC_MAP_SEARCH_SOURCE)) {
                mtaViewParam.flowMapSearchSource = map.get(JDMtaUtils.TRAFFIC_MAP_SEARCH_SOURCE);
            }
            JDMtaUtils.sendSPMExposureData(context, exposureInterfaceParam, map, mtaViewParam);
        } catch (Throwable unused) {
        }
    }
}
