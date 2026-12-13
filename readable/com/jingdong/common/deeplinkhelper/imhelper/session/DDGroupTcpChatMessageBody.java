package com.jingdong.common.deeplinkhelper.imhelper.session;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDGroupTcpChatMessageBody.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`atUsers`、`content`、`data`、`duration`、`format`、`gids`、`height`、`keyWordPrompt`、`param`、`size`、`template`、`thumbHeight`。
 *
 * <h3>成员方法（20 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setAtUsers</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setContent</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setData</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setDuration</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setFormat</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setGids</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setHeight</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setKeyWordPrompt</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setParam</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setSize</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setTemplateNativeId</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setThumbHeight</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setThumbWidth</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setThumbnail</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setType</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setUrl</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setUrlPrompMap</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setVideoPath</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>setWidth</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDGroupTcpChatMessageBody implements Serializable {

    @SerializedName("atUsers")
    @Expose
    public List<DDGroupAtUserInfo> atUsers;

    @SerializedName("content")
    @Expose
    public String content;
    public String data;

    @SerializedName("duration")
    @Expose
    public int duration;

    @SerializedName("format")
    @Expose
    public String format;

    @SerializedName("gids")
    @Expose
    public List<String> gids;

    @SerializedName("height")
    @Expose
    public int height;

    @SerializedName("keyWordPrompt")
    @Expose
    public String keyWordPrompt;

    @SerializedName("param")
    @Expose
    public ExtendSendInfo param;

    @SerializedName("size")
    @Expose
    public long size;
    public TcpChatMsgBody.Template template;

    @SerializedName("thumbHeight")
    @Expose
    public int thumbHeight;

    @SerializedName("thumbWidth")
    @Expose
    public int thumbWidth;

    @SerializedName("thumbnail")
    @Expose
    public String thumbnail;

    @SerializedName("type")
    @Expose
    public String type;

    @SerializedName("url")
    @Expose
    public String url;

    @SerializedName("urlPrompMap")
    @Expose
    public String urlPrompMap;
    public String videoPath;

    @SerializedName("width")
    @Expose
    public int width;

    public static class ExtendSendInfo implements Serializable {

        @SerializedName("importantMsg")
        @Expose
        public boolean importantMsg;

        @SerializedName("senderNickName")
        @Expose
        public String senderNickName;
    }

    public static class GroupTcpChatMessageBodyBuilder {
        private List<DDGroupAtUserInfo> atUsers;
        private String content;
        public String data;
        public int duration;
        public String format;
        private List<String> gids;
        private int height;
        private String keyWordPrompt;
        private ExtendSendInfo param;
        public long size;
        public TcpChatMsgBody.Template template;
        public int thumbHeight;
        public int thumbWidth;
        private String thumbnail;
        private String type;
        private String url;
        private String urlPrompMap;
        public String videoPath;
        private int width;

        public DDGroupTcpChatMessageBody build() {
            return new DDGroupTcpChatMessageBody(this);
        }

        public GroupTcpChatMessageBodyBuilder setAtUsers(List<DDGroupAtUserInfo> list) {
            this.atUsers = list;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setContent(String text) {
            this.content = text;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setData(String text) {
            this.data = text;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setDuration(int index) {
            this.duration = index;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setFormat(String text) {
            this.format = text;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setGids(List<String> list) {
            this.gids = list;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setHeight(int index) {
            this.height = index;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setKeyWordPrompt(String text) {
            this.keyWordPrompt = text;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setParam(ExtendSendInfo extendSendInfo) {
            this.param = extendSendInfo;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setSize(long value) {
            this.size = value;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setTemplateNativeId(String text) {
            TcpChatMsgBody.Template template = new TcpChatMsgBody.Template();
            this.template = template;
            template.nativeId = text;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setThumbHeight(int index) {
            this.thumbHeight = index;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setThumbWidth(int index) {
            this.thumbWidth = index;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setThumbnail(String text) {
            this.thumbnail = text;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setType(String text) {
            this.type = text;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setUrl(String text) {
            this.url = text;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setUrlPrompMap(String text) {
            this.urlPrompMap = text;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setVideoPath(String text) {
            this.videoPath = text;
            return this;
        }

        public GroupTcpChatMessageBodyBuilder setWidth(int index) {
            this.width = index;
            return this;
        }
    }

    private DDGroupTcpChatMessageBody(GroupTcpChatMessageBodyBuilder groupTcpChatMessageBodyBuilder) {
        this.content = groupTcpChatMessageBodyBuilder.content;
        this.type = groupTcpChatMessageBodyBuilder.type;
        this.keyWordPrompt = groupTcpChatMessageBodyBuilder.keyWordPrompt;
        this.urlPrompMap = groupTcpChatMessageBodyBuilder.urlPrompMap;
        this.url = groupTcpChatMessageBodyBuilder.url;
        this.thumbnail = groupTcpChatMessageBodyBuilder.thumbnail;
        this.width = groupTcpChatMessageBodyBuilder.width;
        this.height = groupTcpChatMessageBodyBuilder.height;
        this.gids = groupTcpChatMessageBodyBuilder.gids;
        this.atUsers = groupTcpChatMessageBodyBuilder.atUsers;
        this.param = groupTcpChatMessageBodyBuilder.param;
        this.template = groupTcpChatMessageBodyBuilder.template;
        this.data = groupTcpChatMessageBodyBuilder.data;
        this.duration = groupTcpChatMessageBodyBuilder.duration;
        this.format = groupTcpChatMessageBodyBuilder.format;
        this.size = groupTcpChatMessageBodyBuilder.size;
        this.thumbHeight = groupTcpChatMessageBodyBuilder.thumbHeight;
        this.thumbWidth = groupTcpChatMessageBodyBuilder.thumbWidth;
        this.videoPath = groupTcpChatMessageBodyBuilder.videoPath;
    }
}
