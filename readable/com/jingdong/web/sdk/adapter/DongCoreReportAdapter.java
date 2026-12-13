package com.jingdong.web.sdk.adapter;

import android.content.Context;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/web/sdk/adapter/DongCoreReportAdapter.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DONG_ERROR_CODE`、`DONG_ERROR_MSG`、`DONG_ERROR_TYPE`、`NAME`、`eventName`、`page`、`bizId`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getName</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>reportDongCustomData</code></td><td>4</td></tr>
 * <tr><td>3</td><td>public</td><td><code>reportDongData</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>reportDongErrorData</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>reportDongThrowable</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class DongCoreReportAdapter implements IDongAdapter {
    public static final String DONG_ERROR_CODE = "980";
    public static final String DONG_ERROR_MSG = "errMsg";
    public static final String DONG_ERROR_TYPE = "4";
    public static final String NAME = "dong_core_report_adapter";

    public static class DongMonitorParam {
        public String eventName = "";
        public String page = "";
        public String bizId = "";
    }

    @Override // com.jingdong.web.sdk.adapter.IDongAdapter
    public String getName() {
        return NAME;
    }

    public abstract void reportDongCustomData(Context context, DongMonitorParam dongMonitorParam, HashMap<String, String> map);

    public abstract void reportDongData(Context context, HashMap<String, String> map);

    public abstract void reportDongErrorData(Context context, HashMap<String, String> map);

    public abstract void reportDongThrowable(String text, String text2);
}
