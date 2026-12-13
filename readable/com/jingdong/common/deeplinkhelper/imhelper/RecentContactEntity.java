package com.jingdong.common.deeplinkhelper.imhelper;

import android.os.Parcel;
import android.os.Parcelable;
import com.jingdong.app.mall.bundle.icssdk_log.LogProxy;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/RecentContactEntity.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CREATOR`、`avatar`、`bbtf`、`buId`、`businessType`、`channelId`、`channelTag`、`ddSessionExt`、`ddTNJson`、`externInfo`、`groupDesc`、`groupUserAvatars`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createFromParcel</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>newArray</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>clone</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>describeContents</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>writeToParcel</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class RecentContactEntity implements Cloneable, Parcelable {
    public static final Parcelable.Creator<RecentContactEntity> CREATOR = new Parcelable.Creator<RecentContactEntity>() { // from class: com.jingdong.common.deeplinkhelper.imhelper.RecentContactEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecentContactEntity createFromParcel(Parcel parcel) {
            return new RecentContactEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecentContactEntity[] newArray(int index) {
            return new RecentContactEntity[index];
        }
    };
    private static final String TAG = "RecentContactEntity";
    public String avatar;
    public String bbtf;
    public int buId;
    public int businessType;
    public int channelId;
    public int channelTag;
    public String ddSessionExt;
    public String ddTNJson;
    public ExternInfo externInfo;
    public String groupDesc;
    public String groupUserAvatars;
    public String isDissolve;
    public String jumpInfo;
    public String jumpLink;
    public String lastMsg;
    public long lastMsgDate;
    public String lastMsgId;
    public String name;
    public int noDisturbTotalCount;
    public int opt;
    public String pid;
    public String sessionAppId;
    public String sessionId;
    public int sessionType;
    public int subKind;
    public String toApp;
    public String toPin;
    public long topTimestamp;
    public int totalCount;
    public Transmission transmission;
    public int unread;
    public String venderLabelIcons;
    public String venderQuality;
    public String venderType;

    public interface BusinessType {
        public static final int TYPE_CONTACT = 1;
        public static final int TYPE_CUSTOMER = 0;
        public static final int TYPE_FOLD = 4;
        public static final int TYPE_GROUP = 2;
        public static final int TYPE_MIX = 3;
    }

    public static class ExternInfo implements Cloneable, Parcelable {
        public final Parcelable.Creator<ExternInfo> CREATOR = new Parcelable.Creator<ExternInfo>() { // from class: com.jingdong.common.deeplinkhelper.imhelper.RecentContactEntity.ExternInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ExternInfo createFromParcel(Parcel parcel) {
                return new ExternInfo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ExternInfo[] newArray(int index) {
                return new ExternInfo[index];
            }
        };
        public int sessionPhase;
        public int subKind;
        public String verifyCode;

        public ExternInfo() {
        }

        public Object clone() {
            try {
                return super.clone();
            } catch (CloneNotSupportedException error11) {
                LogProxy.e(RecentContactEntity.TAG, error11.toString());
                return null;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "ExterInfo{subKind='" + this.subKind + "', sessionPhase=" + this.sessionPhase + ", verifyCode=" + this.verifyCode + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int index) {
            parcel.writeInt(this.subKind);
            parcel.writeInt(this.sessionPhase);
            parcel.writeString(this.verifyCode);
        }

        public ExternInfo(Parcel parcel) {
            this.subKind = parcel.readInt();
            this.sessionPhase = parcel.readInt();
            this.verifyCode = parcel.readString();
        }
    }

    public interface Mute {
        public static final int MUTE_OFF = 0;
        public static final int MUTE_ON = 1;
    }

    public interface SessionAppId {
        public static final String DAOJIA_CUSTOMER = "open.daojiacustomer.cc";
        public static final String DAOJIA_JD = "open.dadajd.cc";
        public static final String DONGDA = "open.dongda.cc";
        public static final String LOGISTICS = "open.kdkyjd.cc";
    }

    public interface SessionType {
        public static final int TYPE_CONTACT = 1;
        public static final int TYPE_CUSTOMER = 4;
        public static final int TYPE_GROUP = 2;
        public static final int TYPE_VENDER = 5;
    }

    public interface SubKind {
        public static final int TYPE_AI_GUIDE = 33;
        public static final int TYPE_PURCHASE_SALES = 128;
    }

    public interface SubType {
        public static final int TYPE_MULTICHAT = 1;
    }

    public static class Transmission implements Cloneable, Parcelable {
        public final Parcelable.Creator<Transmission> CREATOR = new Parcelable.Creator<Transmission>() { // from class: com.jingdong.common.deeplinkhelper.imhelper.RecentContactEntity.Transmission.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Transmission createFromParcel(Parcel parcel) {
                return new Transmission(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Transmission[] newArray(int index) {
                return new Transmission[index];
            }
        };
        public int businessType;
        public String ddSessionExt;
        public String ddTNJson;
        public String isDissolve;
        public String jumpLink;
        public String sessionAppId;
        public String sessionId;
        public int sessionType;
        public int subKind;
        public String toApp;
        public String toPin;

        public Transmission(Parcel parcel) {
            this.sessionId = parcel.readString();
            this.sessionType = parcel.readInt();
            this.businessType = parcel.readInt();
            this.sessionAppId = parcel.readString();
            this.ddSessionExt = parcel.readString();
            this.ddTNJson = parcel.readString();
            this.subKind = parcel.readInt();
            this.isDissolve = parcel.readString();
            this.jumpLink = parcel.readString();
            this.toPin = parcel.readString();
            this.toApp = parcel.readString();
        }

        public Object clone() {
            try {
                return super.clone();
            } catch (CloneNotSupportedException error11) {
                LogProxy.e(RecentContactEntity.TAG, error11.toString());
                return null;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Transmission{sessionId='" + this.sessionId + "', sessionType=" + this.sessionType + ", businessType=" + this.businessType + ", sessionAppId=" + this.sessionAppId + ", ddSessionExt=" + this.ddSessionExt + ", ddTNJson=" + this.ddTNJson + ", subKind=" + this.subKind + ", isDissolve=" + this.isDissolve + ", jumpLink=" + this.jumpLink + ", toPin='" + this.toPin + "', toApp='" + this.toApp + "'}";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int index) {
            parcel.writeString(this.sessionId);
            parcel.writeInt(this.sessionType);
            parcel.writeInt(this.businessType);
            parcel.writeString(this.sessionAppId);
            parcel.writeString(this.ddSessionExt);
            parcel.writeString(this.ddTNJson);
            parcel.writeInt(this.subKind);
            parcel.writeString(this.isDissolve);
            parcel.writeString(this.jumpLink);
            parcel.writeString(this.toPin);
            parcel.writeString(this.toApp);
        }
    }

    public RecentContactEntity() {
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException error11) {
            LogProxy.e(TAG, error11.toString());
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "RecentContactEntity{, venderType='" + this.venderType + "', venderQuality='" + this.venderQuality + "', pid='" + this.pid + "', unread=" + this.unread + ", lastMsgDate=" + this.lastMsgDate + ", lastMsgId='" + this.lastMsgId + "', lastMsg='" + this.lastMsg + "', sessionId='" + this.sessionId + "', sessionType=" + this.sessionType + ", businessType=" + this.businessType + ", sessionAppId=" + this.sessionAppId + ", ddSessionExt=" + this.ddSessionExt + ", ddTNJson=" + this.ddTNJson + ", subKind=" + this.subKind + ", isDissolve=" + this.isDissolve + ", jumpLink=" + this.jumpLink + ", toPin='" + this.toPin + "', toApp='" + this.toApp + "', name='" + this.name + "', avatar='" + this.avatar + "', opt=" + this.opt + ", topTimestamp=" + this.topTimestamp + ", transmission=" + this.transmission + ", totalCount=" + this.totalCount + ", noDisturbTotalCount=" + this.noDisturbTotalCount + ", buId=" + this.buId + ", channelId=" + this.channelId + ", channelTag=" + this.channelTag + ", bbtf=" + this.bbtf + ", venderLabelIcons=" + this.venderLabelIcons + ", jumpInfo=" + this.jumpInfo + ", externInfo=" + this.externInfo + ", groupUserAvatars=" + this.groupUserAvatars + ", groupDesc=" + this.groupDesc + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int index) {
        parcel.writeString(this.venderType);
        parcel.writeString(this.venderQuality);
        parcel.writeString(this.pid);
        parcel.writeInt(this.unread);
        parcel.writeLong(this.lastMsgDate);
        parcel.writeString(this.lastMsgId);
        parcel.writeString(this.lastMsg);
        parcel.writeString(this.sessionId);
        parcel.writeInt(this.sessionType);
        parcel.writeInt(this.businessType);
        parcel.writeString(this.sessionAppId);
        parcel.writeString(this.ddSessionExt);
        parcel.writeString(this.ddTNJson);
        parcel.writeInt(this.subKind);
        parcel.writeString(this.isDissolve);
        parcel.writeString(this.jumpLink);
        parcel.writeString(this.toPin);
        parcel.writeString(this.toApp);
        parcel.writeString(this.name);
        parcel.writeString(this.avatar);
        parcel.writeInt(this.opt);
        parcel.writeLong(this.topTimestamp);
        parcel.writeParcelable(this.transmission, index);
        parcel.writeInt(this.totalCount);
        parcel.writeInt(this.noDisturbTotalCount);
        parcel.writeInt(this.buId);
        parcel.writeInt(this.channelId);
        parcel.writeInt(this.channelTag);
        parcel.writeString(this.bbtf);
        parcel.writeString(this.venderLabelIcons);
        parcel.writeString(this.jumpInfo);
        parcel.writeParcelable(this.externInfo, index);
        parcel.writeString(this.groupUserAvatars);
        parcel.writeString(this.groupDesc);
    }

    protected RecentContactEntity(Parcel parcel) {
        this.venderType = parcel.readString();
        this.venderQuality = parcel.readString();
        this.pid = parcel.readString();
        this.unread = parcel.readInt();
        this.lastMsgDate = parcel.readLong();
        this.lastMsgId = parcel.readString();
        this.lastMsg = parcel.readString();
        this.sessionId = parcel.readString();
        this.sessionType = parcel.readInt();
        this.businessType = parcel.readInt();
        this.sessionAppId = parcel.readString();
        this.ddSessionExt = parcel.readString();
        this.ddTNJson = parcel.readString();
        this.subKind = parcel.readInt();
        this.isDissolve = parcel.readString();
        this.jumpLink = parcel.readString();
        this.toPin = parcel.readString();
        this.toApp = parcel.readString();
        this.name = parcel.readString();
        this.avatar = parcel.readString();
        this.opt = parcel.readInt();
        this.topTimestamp = parcel.readLong();
        this.transmission = (Transmission) parcel.readParcelable(Transmission.class.getClassLoader());
        this.totalCount = parcel.readInt();
        this.noDisturbTotalCount = parcel.readInt();
        this.buId = parcel.readInt();
        this.channelId = parcel.readInt();
        this.channelTag = parcel.readInt();
        this.bbtf = parcel.readString();
        this.venderLabelIcons = parcel.readString();
        this.jumpInfo = parcel.readString();
        this.externInfo = (ExternInfo) parcel.readParcelable(ExternInfo.class.getClassLoader());
        this.groupUserAvatars = parcel.readString();
        this.groupDesc = parcel.readString();
    }
}
