package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDUniformBizInfo.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`buId`、`channelId`、`channelTag`、`tenantId`、`f36381ua`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDUniformBizInfo implements Serializable {
    private static final String TAG = "DDUniformBizInfo";
    private static final long serialVersionUID = 1;

    @SerializedName("buId")
    @Expose
    public int buId;

    @SerializedName("channelId")
    @Expose
    public int channelId;

    @SerializedName("channelTag")
    @Expose
    public int channelTag;

    @SerializedName("tenantId")
    @Expose
    public int tenantId;

    /* JADX INFO: renamed from: ua, reason: collision with root package name */
    @SerializedName("ua")
    @Expose
    public int f36381ua;

    public DDUniformBizInfo() {
    }

    public String toString() {
        return "UniformBizInfo{tenantId=" + this.tenantId + ", buId=" + this.buId + ", channelId=" + this.channelId + ", ua=" + this.f36381ua + ", channelTag=" + this.channelTag + '}';
    }

    public DDUniformBizInfo(int index, int index12, int index13, int index14, int index15) {
        this.tenantId = index;
        this.buId = index12;
        this.channelId = index13;
        this.f36381ua = index14;
        this.channelTag = index15;
    }
}
