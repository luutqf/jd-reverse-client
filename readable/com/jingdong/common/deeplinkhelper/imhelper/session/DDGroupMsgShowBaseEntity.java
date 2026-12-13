package com.jingdong.common.deeplinkhelper.imhelper.session;

import java.io.Serializable;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDGroupMsgShowBaseEntity.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`canChoiceState`、`checkState`、`data`、`duration`、`format`、`groupMemberInfo`、`hasGetInventoryInfoSuccess`、`hasTransfer2InventoryTemplet`、`hasTransfer2ProductTemplet`、`height`、`isGroupSessionLogMode`、`localPin`。
 *
 * <h3>成员方法（37 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setCanChoiceState</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setDuration</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setFormat</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setGroupMemberInfo</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setGroupSessionLogMode</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setHasTransfer2ProductTemplet</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setHeight</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setLocalPin</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setMid</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setMsgId</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setMsgTypeExtra</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setNativeId</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setPin</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setProductJudge</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setProductPrice</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setProductTitle</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setProductVenderType</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setSendLinkProduct</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>setSessionKey</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>setShowChatTime</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>setShowType</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>setSize</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>setSource</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>setState</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>setTemplateData</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>setTextContent</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>setThumbHeight</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>setThumbWidth</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>setThumbnail</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>setTimeStamp</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>setToApp</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>setToPin</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>setUrl</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>setVideoPath</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>setWidth</code></td><td>1</td></tr>
 * <tr><td>37</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDGroupMsgShowBaseEntity implements Serializable {
    public boolean canChoiceState;
    public boolean checkState;
    public String data;
    public int duration;
    public String format;
    public DDGroupMembers.ChatUsersBean groupMemberInfo;
    public boolean hasGetInventoryInfoSuccess;
    public boolean hasTransfer2InventoryTemplet;
    public boolean hasTransfer2ProductTemplet;
    public int height;
    public boolean isGroupSessionLogMode;
    public String localPin;
    public LocalState localState;
    public DDInventoryTemplateEntity.MaterialBriefInfo materialBriefInfo;
    public long mid;
    public String msgId;
    public int msgTypeExtra;
    public String nativeId;
    public String pin;
    public String productImageUrl;
    public String productJudge;
    public String productPrice;
    public String productTitle;
    public String productVenderType;
    public boolean sendLinkProduct;
    public String sessionKey;
    public boolean showChatTime;
    public int showType;
    public long size;
    public String source;
    public int state;
    public String textContent;
    public int thumbHeight;
    public int thumbWidth;
    public String thumbnail;
    public long timeStamp;
    public String toApp;
    public String toPin;
    public String url;
    public String videoPath;
    public int width;

    public static class GroupMsgShowBaseEntityBuilder {
        private boolean canChoiceState;
        private String data;
        public int duration;
        public String format;
        private DDGroupMembers.ChatUsersBean groupMemberInfo;
        private boolean hasTransfer2ProductTemplet;
        private int height;
        private boolean isGroupSessionLogMode;
        private String localPin;
        private long mid;
        private String msgId;
        private int msgTypeExtra;
        private String nativeId;
        private String pin;
        private String productJudge;
        private String productPrice;
        private String productTitle;
        private String productVenderType;
        public boolean sendLinkProduct;
        private String sessionKey;
        private boolean showChatTime;
        private int showType;
        public long size;
        private String source;
        private int state;
        private String textContent;
        public int thumbHeight;
        public int thumbWidth;
        private String thumbnail;
        private long timeStamp;
        private String toApp;
        private String toPin;
        private String url;
        public String videoPath;
        private int width;

        public DDGroupMsgShowBaseEntity build() {
            return new DDGroupMsgShowBaseEntity(this);
        }

        public GroupMsgShowBaseEntityBuilder setCanChoiceState(boolean flag) {
            this.canChoiceState = flag;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setDuration(int index) {
            this.duration = index;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setFormat(String text) {
            this.format = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setGroupMemberInfo(DDGroupMembers.ChatUsersBean chatUsersBean) {
            this.groupMemberInfo = chatUsersBean;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setGroupSessionLogMode(boolean flag) {
            this.isGroupSessionLogMode = flag;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setHasTransfer2ProductTemplet(boolean flag) {
            this.hasTransfer2ProductTemplet = flag;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setHeight(int index) {
            this.height = index;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setLocalPin(String text) {
            this.localPin = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setMid(long value) {
            this.mid = value;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setMsgId(String text) {
            this.msgId = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setMsgTypeExtra(int index) {
            this.msgTypeExtra = index;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setNativeId(String text) {
            this.nativeId = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setPin(String text) {
            this.pin = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setProductJudge(String text) {
            this.productJudge = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setProductPrice(String text) {
            this.productPrice = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setProductTitle(String text) {
            this.productTitle = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setProductVenderType(String text) {
            this.productVenderType = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setSendLinkProduct(boolean flag) {
            this.sendLinkProduct = flag;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setSessionKey(String text) {
            this.sessionKey = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setShowChatTime(boolean flag) {
            this.showChatTime = flag;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setShowType(int index) {
            this.showType = index;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setSize(long value) {
            this.size = value;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setSource(String text) {
            this.source = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setState(int index) {
            this.state = index;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setTemplateData(String text) {
            this.data = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setTextContent(String text) {
            this.textContent = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setThumbHeight(int index) {
            this.thumbHeight = index;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setThumbWidth(int index) {
            this.thumbWidth = index;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setThumbnail(String text) {
            this.thumbnail = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setTimeStamp(long value) {
            this.timeStamp = value;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setToApp(String text) {
            this.toApp = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setToPin(String text) {
            this.toPin = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setUrl(String text) {
            this.url = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setVideoPath(String text) {
            this.videoPath = text;
            return this;
        }

        public GroupMsgShowBaseEntityBuilder setWidth(int index) {
            this.width = index;
            return this;
        }
    }

    public static class LocalState implements Serializable {
        public boolean isCacheMessage = false;
        public boolean hasExproMta = false;

        public String toString() {
            return "LocalState{, isCacheMessage=" + this.isCacheMessage + ", hasExproMta=" + this.hasExproMta + '}';
        }
    }

    public interface MsgState {
        public static final int DECRYPTFAILED = 9;
        public static final int DELETE = 0;
        public static final int DRAFT = 1;
        public static final int FAILED = 5;
        public static final int FALSEREAD = 7;
        public static final int REALREAD = 8;
        public static final int RECEIVED = 6;
        public static final int REVOKE = 2;
        public static final int SENDING = 3;
        public static final int SENT = 4;
    }

    private DDGroupMsgShowBaseEntity(GroupMsgShowBaseEntityBuilder groupMsgShowBaseEntityBuilder) {
        this.isGroupSessionLogMode = false;
        this.localState = new LocalState();
        this.textContent = groupMsgShowBaseEntityBuilder.textContent;
        this.state = groupMsgShowBaseEntityBuilder.state;
        this.showType = groupMsgShowBaseEntityBuilder.showType;
        this.msgId = groupMsgShowBaseEntityBuilder.msgId;
        this.url = groupMsgShowBaseEntityBuilder.url;
        this.thumbnail = groupMsgShowBaseEntityBuilder.thumbnail;
        this.height = groupMsgShowBaseEntityBuilder.height;
        this.width = groupMsgShowBaseEntityBuilder.width;
        this.showChatTime = groupMsgShowBaseEntityBuilder.showChatTime;
        this.timeStamp = groupMsgShowBaseEntityBuilder.timeStamp;
        this.mid = groupMsgShowBaseEntityBuilder.mid;
        this.sessionKey = groupMsgShowBaseEntityBuilder.sessionKey;
        this.pin = groupMsgShowBaseEntityBuilder.pin;
        this.toPin = groupMsgShowBaseEntityBuilder.toPin;
        this.toApp = groupMsgShowBaseEntityBuilder.toApp;
        this.localPin = groupMsgShowBaseEntityBuilder.localPin;
        this.hasTransfer2ProductTemplet = groupMsgShowBaseEntityBuilder.hasTransfer2ProductTemplet;
        this.productTitle = groupMsgShowBaseEntityBuilder.productTitle;
        this.productVenderType = groupMsgShowBaseEntityBuilder.productVenderType;
        this.productPrice = groupMsgShowBaseEntityBuilder.productPrice;
        this.productJudge = groupMsgShowBaseEntityBuilder.productJudge;
        this.groupMemberInfo = groupMsgShowBaseEntityBuilder.groupMemberInfo;
        this.isGroupSessionLogMode = groupMsgShowBaseEntityBuilder.isGroupSessionLogMode;
        this.canChoiceState = groupMsgShowBaseEntityBuilder.canChoiceState;
        this.data = groupMsgShowBaseEntityBuilder.data;
        this.sendLinkProduct = groupMsgShowBaseEntityBuilder.sendLinkProduct;
        this.msgTypeExtra = groupMsgShowBaseEntityBuilder.msgTypeExtra;
        this.nativeId = groupMsgShowBaseEntityBuilder.nativeId;
        this.source = groupMsgShowBaseEntityBuilder.source;
        this.videoPath = groupMsgShowBaseEntityBuilder.videoPath;
        this.duration = groupMsgShowBaseEntityBuilder.duration;
        this.format = groupMsgShowBaseEntityBuilder.format;
        this.size = groupMsgShowBaseEntityBuilder.size;
        this.thumbHeight = groupMsgShowBaseEntityBuilder.thumbHeight;
        this.thumbWidth = groupMsgShowBaseEntityBuilder.thumbWidth;
    }
}
