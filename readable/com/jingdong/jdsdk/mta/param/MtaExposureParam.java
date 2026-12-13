package com.jingdong.jdsdk.mta.param;

import com.jingdong.jdma.minterface.BaseEvent;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/param/MtaExposureParam.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`eventId`、`ext`、`moduleId`、`pageId`、`param`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addDataToMap</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getLogType</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getLts</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MtaExposureParam extends BaseEvent {
    private static final String LOG_TYPE = "sr";
    private static final String LTS = "ep";
    public String eventId;
    public HashMap<String, String> ext;
    public String moduleId;
    public String pageId;
    public String param;

    public MtaExposureParam(String text, String text2, String text3, String text4) {
        this(text, text2, text3, text4, null);
    }

    @Override // com.jingdong.jdma.minterface.BaseEvent
    public void addDataToMap(HashMap<String, String> map) {
        if (map != null) {
            map.put("moid", this.moduleId);
            map.put("pgid", this.pageId);
            map.put("eid", this.eventId);
            map.put("param", this.param);
            HashMap<String, String> map2 = this.ext;
            if (map2 != null) {
                map.putAll(map2);
            }
        }
    }

    @Override // com.jingdong.jdma.minterface.BaseEvent
    public String getLogType() {
        return "sr";
    }

    @Override // com.jingdong.jdma.minterface.BaseEvent
    public String getLts() {
        return LTS;
    }

    public MtaExposureParam(String text, String text2, String text3, String text4, HashMap<String, String> map) {
        this.moduleId = text;
        this.pageId = text2;
        this.eventId = text3;
        this.param = text4;
        this.ext = map;
    }
}
