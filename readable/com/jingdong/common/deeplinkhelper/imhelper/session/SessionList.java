package com.jingdong.common.deeplinkhelper.imhelper.session;



/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/SessionList.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`RESERVED_WORD1`、`RESERVED_WORD2`、`RESERVED_WORD3`、`appId`、`avatar`、`bbtf`、`businessType`、`content`、`ddSessionExt`、`externInfo`、`groupDesc`、`groupUserAvatars`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>equals</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>hashCode</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setOpt</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SessionList {
    public String RESERVED_WORD1;
    public String RESERVED_WORD2;
    public String RESERVED_WORD3;
    public String appId;
    public String avatar;
    public String bbtf;
    public int businessType;
    public String content;
    public String ddSessionExt;
    public String externInfo;
    public String groupDesc;
    public String groupUserAvatars;
    public String isDissolve;
    public String jumpInfo;
    public String jumpLink;
    public String label;
    public long lastReadMid;
    public String message_body_chatinfo_entry;
    public String message_body_chatinfo_groupId;
    public String message_body_chatinfo_orderId;
    public String message_body_chatinfo_pid;
    public String message_body_chatinfo_venderId;
    public String message_body_type;
    public long message_datetime;
    public String message_id;
    public int message_mid;
    public long msgTimestamp;
    public String nameCn;
    public String nameEn;
    public int newUnreadCount;
    public String realName;
    public String sessionAppId;
    public String sessionkey;
    public int subKind;
    public String toApp;
    public String toPin;
    public long topTimeStamp;
    public long unreadCount;
    public String venderLabelIcons;
    public String venderQuality;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public String f36382id = "";
    public int state = -1;
    public int sessionType = -1;
    public int isShow = -1;
    public int mutiLangFilter = 0;
    public int opt = -1;

    public enum SessionStatus {
        IS_MUTE_MODE(1),
        IS_EARPLUG_MODE(2),
        IS_TEXT_INPUT_MODE(4),
        IS_TOP(8),
        IS_SHOW_NAME(16),
        IS_ATME(32),
        IS_AUDIO_UNREAD(64),
        IS_BURN_AFTER_READ(128);

        public int mode;

        SessionStatus(int index) {
            this.mode = index;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            try {
                if (getClass() == obj.getClass()) {
                    return this.sessionkey.equals(((SessionList) obj).sessionkey);
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public int hashCode() {
        try {
            String text = this.sessionkey;
            if ((((text != null ? text.hashCode() : 0) * 31) + this.sessionkey) != null) {
                return this.sessionkey.hashCode();
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public void setOpt(SessionStatus sessionStatus, boolean flag) {
        int index;
        if (this.opt < 0) {
            this.opt = 0;
        }
        if (flag) {
            index = sessionStatus.mode | this.opt;
        } else {
            index = (~sessionStatus.mode) & this.opt;
        }
        this.opt = index;
    }

    public String toString() {
        return "MsgList{id='" + this.f36382id + "', appId='" + this.appId + "', avatar='" + this.avatar + "', label='" + this.label + "', message_id='" + this.message_id + "', message_mid=" + this.message_mid + ", message_datetime=" + this.message_datetime + ", message_body_type='" + this.message_body_type + "', message_body_chatinfo_groupId='" + this.message_body_chatinfo_groupId + "', message_body_chatinfo_venderId='" + this.message_body_chatinfo_venderId + "', message_body_chatinfo_pid='" + this.message_body_chatinfo_pid + "', message_body_chatinfo_orderId='" + this.message_body_chatinfo_orderId + "', message_body_chatinfo_entry='" + this.message_body_chatinfo_entry + "', content='" + this.content + "', state=" + this.state + ", sessionType='" + this.sessionType + "', isShow=" + this.isShow + ", RESERVED_WORD1='" + this.RESERVED_WORD1 + "', RESERVED_WORD2='" + this.RESERVED_WORD2 + "', RESERVED_WORD3='" + this.RESERVED_WORD3 + "', venderQuality='" + this.venderQuality + "', toPin='" + this.toPin + "', toApp='" + this.toApp + "', sessionkey='" + this.sessionkey + "', realName='" + this.realName + "', nameCn='" + this.nameCn + "', nameEn='" + this.nameEn + "', mutiLangFilter='" + this.mutiLangFilter + "', opt=" + this.opt + ", lastReadMid=" + this.lastReadMid + ", unreadCount=" + this.unreadCount + ", businessType=" + this.businessType + ", jumpLink=" + this.jumpLink + '}';
    }
}
