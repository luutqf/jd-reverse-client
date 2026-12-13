package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jd.taronative.utils.TNConstants;
import java.io.Serializable;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDCombineTemplateItem.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`data`、`template`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDCombineTemplateItem implements Serializable {

    @SerializedName("data")
    @Expose
    public String data;

    @SerializedName("template")
    @Expose
    public TcpChatMsgBody.Template template;

    public String toString() {
        if (("CombineTemplateItem{template='" + this.template) == null) {
            return TNConstants.NULL_VALUE;
        }
        return this.template.toString() + "'data='" + this.data + '}';
    }
}
