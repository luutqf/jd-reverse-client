package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.sdk.perfmonitor.PerfMonitor;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/utils/CartDraUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DRA_KEY_ERROR_CODE`、`DRA_KEY_ERROR_MESSAGE`、`DRA_KEY_ERROR_TYPE`、`DRA_KEY_ERROR_TYPE_BUSINESS`、`DRA_KEY_EXCEPTION_INFO`、`DRA_KEY_EXTRA_EXCEPTION`、`DRA_KEY_EXTRA_PARAMS`、`DRA_KEY_FUNCTION_CODE`、`DRA_KEY_PAGE_NAME_URL`、`DRA_KEY_PARAM`、`DRA_KEY_SCENE`、`DRA_KEY_TIME`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addExtraStr</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>draAddExtraOpen</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>draCostOpt</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getExceptionInfo</code></td><td>5</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getExceptionMtaDraBaseData</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CartDraUtil {
    public static final String DRA_KEY_ERROR_CODE = "errCode";
    public static final String DRA_KEY_ERROR_MESSAGE = "errMsg";
    public static final String DRA_KEY_ERROR_TYPE = "errType";
    public static final String DRA_KEY_ERROR_TYPE_BUSINESS = "2";
    public static final String DRA_KEY_EXCEPTION_INFO = "exception";
    public static final String DRA_KEY_EXTRA_EXCEPTION = "exception";
    public static final String DRA_KEY_EXTRA_PARAMS = "extraParams";
    public static final String DRA_KEY_FUNCTION_CODE = "function";
    public static final String DRA_KEY_PAGE_NAME_URL = "url";
    public static final String DRA_KEY_PARAM = "postData";
    public static final String DRA_KEY_SCENE = "scene";
    public static final String DRA_KEY_TIME = "occurTime";
    public static final String DRA_VALUE_ERROR_CODE = "991";
    public static final String DRA_VALUE_ERROR_TYPE_NET = "1";
    public static final String DRA_VALUE_SCENE_WHITE = "0";
    public static final String EXTRA_BM_LOGIC_CACHE_END = "bmlogic_cache_end";
    public static final String EXTRA_BM_LOGIC_CACHE_START = "bmlogic_cache_start";
    public static final String EXTRA_BM_LOGIC_END = "bmlogic_end";
    public static final String EXTRA_BM_LOGIC_START = "bmlogic_start";
    public static final String EXTRA_CACHE_READ_END = "cacheread_end";
    public static final String EXTRA_CACHE_READ_START = "cacheread_start";
    public static final String EXTRA_CACHE_RENDER_END = "cacherender_end";
    public static final String EXTRA_CREATE_END = "oncreate_end";
    public static final String EXTRA_CREATE_START = "oncreate_start";
    public static final String EXTRA_FLOOR_CACHE_END = "floor_cache_end";
    public static final String EXTRA_FLOOR_CACHE_START = "floor_cache_start";
    public static final String EXTRA_FLOOR_END = "floor_end";
    public static final String EXTRA_FLOOR_START = "floor_start";
    public static final String EXTRA_HANDLE_SYNC_CACHE_END = "handleSyncEndPaging_cache_end";
    public static final String EXTRA_HANDLE_SYNC_CACHE_START = "handleSyncEndPaging_cache_start";
    public static final String EXTRA_HANDLE_SYNC_END = "handleSyncEndPaging_end";
    public static final String EXTRA_HANDLE_SYNC_START = "handleSyncEndPaging_start";
    public static final String EXTRA_INIT_VIEW_END = "initview_end";
    public static final String EXTRA_INIT_VIEW_START = "initview_start";
    public static final String EXTRA_NET_RENDER_END = "netrender_end";
    public static final String EXTRA_NET_REQ_END = "netreq_end";
    public static final String EXTRA_NET_REQ_START = "netreq_start";
    public static final String EXTRA_PACKAGE_CACHE_END = "packege_cache_end";
    public static final String EXTRA_PACKAGE_CACHE_START = "packege_cache_start";
    public static final String EXTRA_PACKAGE_END = "packege_end";
    public static final String EXTRA_PACKAGE_START = "packege_start";
    public static final String EXTRA_PAGE_REFRESH_CACHE_END = "pageRefreshPaging_cache_end";
    public static final String EXTRA_PAGE_REFRESH_CACHE_START = "pageRefreshPaging_cache_start";
    public static final String EXTRA_PAGE_REFRESH_END = "pageRefreshPaging_end";
    public static final String EXTRA_PAGE_REFRESH_START = "pageRefreshPaging_start";
    public static final String EXTRA_PARSE_CACHE_DATA_END = "parse_cachedata_end";
    public static final String EXTRA_PARSE_CACHE_DATA_START = "parse_cachedata_start";
    public static final String EXTRA_PARSE_DATA_END = "parsedata_end";
    public static final String EXTRA_PARSE_DATA_START = "parsedata_start";
    public static final String EXTRA_POST_CACHE_DATA_END = "post_cachedata_end";
    public static final String EXTRA_POST_CACHE_DATA_START = "post_cachedata_start";
    public static final String EXTRA_POST_DATA_END = "postdata_end";
    public static final String EXTRA_POST_DATA_START = "postdata_start";
    public static final String EXTRA_PRE_PARAMS_END = "pre_params_end";
    public static final String EXTRA_PRE_PARAMS_START = "pre_params_start";
    public static final String EXTRA_STC = "startStcTime";
    public static final String EXTRA_SYNC_PAGING_CACHE_END = "handleCartSyncEndPaging_cache_end";
    public static final String EXTRA_SYNC_PAGING_CACHE_START = "handleCartSyncEndPaging_cache_start";
    public static final String EXTRA_SYNC_PAGING_END = "handleCartSyncEndPaging_end";
    public static final String EXTRA_SYNC_PAGING_START = "handleCartSyncEndPaging_start";

    public static void addExtraStr(String text2, String text22, String text3) {
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22) || !draAddExtraOpen()) {
            return;
        }
        PerfMonitor.getInstance().addExtraStr(text2, text22, text3);
    }

    public static boolean draAddExtraOpen() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "draAddExtraOpen", "enable", "1"), "1");
    }

    public static boolean draCostOpt() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "draCostOpt", "enable", "1"), "1");
    }

    public static String getExceptionInfo(String text2, Integer num, Integer num2, String text22, JDJSONObject jDJSONObject) {
        JDJSONObject jDJSONObject2 = new JDJSONObject();
        jDJSONObject2.put("scene", (Object) text2);
        if (num != null) {
            jDJSONObject2.put("code", (Object) String.valueOf(num));
        }
        if (num2 != null) {
            jDJSONObject2.put("resultCode", (Object) String.valueOf(num2));
        }
        if (!TextUtils.isEmpty(text22)) {
            jDJSONObject2.put("errMsg", (Object) text22);
        }
        if (jDJSONObject != null && jDJSONObject.size() > 0) {
            jDJSONObject2.put(DRA_KEY_EXTRA_PARAMS, (Object) jDJSONObject);
        }
        return jDJSONObject2.toJSONString();
    }

    public static HashMap<String, String> getExceptionMtaDraBaseData(String text2, String text22, String text3, String text4) {
        HashMap<String, String> map = new HashMap<>();
        map.put("errCode", DRA_VALUE_ERROR_CODE);
        if (!TextUtils.isEmpty(text22)) {
            map.put("function", text22);
        }
        map.put("occurTime", ExceptionReporter.getCurrentMicrosecond());
        if (!TextUtils.isEmpty(text3)) {
            map.put(DRA_KEY_PARAM, text3);
        }
        if (!TextUtils.isEmpty(text4)) {
            map.put("errMsg", text4);
        }
        if (!TextUtils.isEmpty(text2)) {
            map.put("url", text2);
        }
        return map;
    }
}
