package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jd.taronative.utils.TNConstants;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDCombineTemplate.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`tplData`、`message`、`style`、`templates`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDCombineTemplate implements Serializable {

    @SerializedName("tplData")
    @Expose
    public TplData tplData;

    public static class TplData implements Serializable {

        @SerializedName("message")
        @Expose
        public String message;

        @SerializedName("style")
        @Expose
        public String style;

        @SerializedName("templates")
        @Expose
        public ArrayList<DDCombineTemplateItem> templates;

        public String toString() {
            if (("CombineTemplate.TplData{message='" + this.message + "', style='" + this.style + "'templates='" + this.templates) == null) {
                return TNConstants.NULL_VALUE;
            }
            return this.templates.toString() + "'}";
        }
    }

    public String toString() {
        if (("CombineTemplate{tplData='" + this.tplData) == null) {
            return TNConstants.NULL_VALUE;
        }
        return this.tplData.toString() + "'}";
    }
}
