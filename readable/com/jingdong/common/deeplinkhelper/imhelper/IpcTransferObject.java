package com.jingdong.common.deeplinkhelper.imhelper;

import android.os.Parcel;
import android.os.Parcelable;
import com.jingdong.app.mall.bundle.icssdk_log.LogProxy;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/IpcTransferObject.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CREATOR`、`body`、`customer_type`、`from`、`fromjimi`、`gid`、`isDissolve`、`pin`、`source`、`subKind`、`uuid`、`activityName`。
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
public class IpcTransferObject implements Cloneable, Parcelable {
    public static final Parcelable.Creator<IpcTransferObject> CREATOR = new Parcelable.Creator<IpcTransferObject>() { // from class: com.jingdong.common.deeplinkhelper.imhelper.IpcTransferObject.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IpcTransferObject createFromParcel(Parcel parcel) {
            return new IpcTransferObject(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IpcTransferObject[] newArray(int index) {
            return new IpcTransferObject[index];
        }
    };
    private static final String TAG = "IpcTransferObject";
    public UnifiedEntry body;
    public int customer_type;
    public String from;
    public int fromjimi;
    public String gid;
    public String isDissolve;
    public String pin;
    public String source;
    public int subKind;
    public String uuid;

    public static class UnifiedEntry implements Cloneable, Parcelable {
        public static final Parcelable.Creator<UnifiedEntry> CREATOR = new Parcelable.Creator<UnifiedEntry>() { // from class: com.jingdong.common.deeplinkhelper.imhelper.IpcTransferObject.UnifiedEntry.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public UnifiedEntry createFromParcel(Parcel parcel) {
                return new UnifiedEntry(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public UnifiedEntry[] newArray(int index) {
                return new UnifiedEntry[index];
            }
        };
        public String activityName;
        public String addressCode;
        public String appId;
        public String area;
        public String art;
        public String askType;
        public String auctionId;
        public String auctionType;
        public String autoAsk;
        public String avatar;
        public String bbtf;
        public int buId;
        public int channelId;
        public int channelTag;
        public String city;
        public String class3;
        public String content;
        public String daysPerInstallment;
        public String ddPageCode;
        public String ddTransInfo;
        public String directWaiter;
        public int disputeId;
        public String entry;
        public String extRelativeId;
        public String fromShopId;
        public String fromSupplierCode;
        public String fromVenderId;
        public String groupId;
        public String installmentNum;
        public String intention;
        public MsgCenterParam msgCenterParam;
        public String name;
        public String orderId;
        public String orderTime;
        public String orderUrl;
        public String orderValue;
        public String pStoreName;
        public String pid;
        public String pname;
        public String popSellerOperFlag;
        public String pprice;
        public String preciseIntention;
        public String purl;
        public String rentDay;
        public String repairId;
        public int routeRule;
        public String searchKeyword;
        public String serviceId;
        public String sessionType;
        public int siteId;
        public String skillId;
        public String storeId;
        public String subentry;
        public String template;
        public String toApp;
        public String toPin;
        public String venderId;
        public String venderLabel;
        public String venderName;
        public String waybillNum;

        public static class MsgCenterParam implements Cloneable, Parcelable {
            public static final Parcelable.Creator<MsgCenterParam> CREATOR = new Parcelable.Creator<MsgCenterParam>() { // from class: com.jingdong.common.deeplinkhelper.imhelper.IpcTransferObject.UnifiedEntry.MsgCenterParam.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public MsgCenterParam createFromParcel(Parcel parcel) {
                    return new MsgCenterParam(parcel);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public MsgCenterParam[] newArray(int index) {
                    return new MsgCenterParam[index];
                }
            };
            public String art;
            public String askType;
            public String auctionId;
            public String auctionType;
            public String avatar;
            public String cmd;
            public String groupId;
            public String isDissolve;
            public String msgType;
            public String name;
            public String pid;
            public String storeId;
            public int subKind;
            public String toApp;
            public String toPin;
            public String uuid;
            public String venderId;

            public MsgCenterParam() {
            }

            public Object clone() {
                try {
                    return super.clone();
                } catch (CloneNotSupportedException error11) {
                    LogProxy.e(IpcTransferObject.TAG, error11.toString());
                    return null;
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "MsgCenterParam{cmd='" + this.cmd + "', venderId='" + this.venderId + "', pid='" + this.pid + "', auctionId='" + this.auctionId + "', auctionType='" + this.auctionType + "', groupId='" + this.groupId + "', msgType='" + this.msgType + "', toPin='" + this.toPin + "', toApp='" + this.toApp + "', name='" + this.name + "', avatar='" + this.avatar + "', art='" + this.art + "', storeId='" + this.storeId + "', askType='" + this.askType + "', subKind='" + this.subKind + "', isDissolve='" + this.isDissolve + "', uuid='" + this.uuid + "'}";
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int index) {
                parcel.writeString(this.cmd);
                parcel.writeString(this.venderId);
                parcel.writeString(this.pid);
                parcel.writeString(this.auctionId);
                parcel.writeString(this.auctionType);
                parcel.writeString(this.groupId);
                parcel.writeString(this.msgType);
                parcel.writeString(this.toPin);
                parcel.writeString(this.toApp);
                parcel.writeString(this.name);
                parcel.writeString(this.avatar);
                parcel.writeString(this.art);
                parcel.writeString(this.storeId);
                parcel.writeString(this.askType);
                parcel.writeInt(this.subKind);
                parcel.writeString(this.isDissolve);
                parcel.writeString(this.uuid);
            }

            protected MsgCenterParam(Parcel parcel) {
                this.cmd = parcel.readString();
                this.venderId = parcel.readString();
                this.pid = parcel.readString();
                this.auctionId = parcel.readString();
                this.auctionType = parcel.readString();
                this.groupId = parcel.readString();
                this.msgType = parcel.readString();
                this.toPin = parcel.readString();
                this.toApp = parcel.readString();
                this.name = parcel.readString();
                this.avatar = parcel.readString();
                this.art = parcel.readString();
                this.storeId = parcel.readString();
                this.askType = parcel.readString();
                this.subKind = parcel.readInt();
                this.isDissolve = parcel.readString();
                this.uuid = parcel.readString();
            }
        }

        public UnifiedEntry() {
            this.disputeId = -1;
        }

        public Object clone() {
            try {
                return super.clone();
            } catch (CloneNotSupportedException error11) {
                LogProxy.e(IpcTransferObject.TAG, error11.toString());
                return null;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "UnifiedEntry{disputeId=" + this.disputeId + ", content='" + this.content + "', template='" + this.template + "', entry='" + this.entry + "', serviceId='" + this.serviceId + "', extRelativeId='" + this.extRelativeId + "', groupId='" + this.groupId + "', skillId='" + this.skillId + "', venderId='" + this.venderId + "', directWaiter='" + this.directWaiter + "', orderId='" + this.orderId + "', subentry='" + this.subentry + "', orderValue='" + this.orderValue + "', orderTime='" + this.orderTime + "', orderUrl='" + this.orderUrl + "', pid='" + this.pid + "', auctionId='" + this.auctionId + "', auctionType='" + this.auctionType + "', purl='" + this.purl + "', pname='" + this.pname + "', pprice='" + this.pprice + "', repairId='" + this.repairId + "', pStoreName='" + this.pStoreName + "', toPin='" + this.toPin + "', toApp='" + this.toApp + "', name='" + this.name + "', storeId='" + this.storeId + "', askType='" + this.askType + "', searchKeyword='" + this.searchKeyword + "', class3='" + this.class3 + "', waybillNum='" + this.waybillNum + "', routeRule=" + this.routeRule + ", intention='" + this.intention + "', preciseIntention='" + this.preciseIntention + "', siteId=" + this.siteId + ", buId=" + this.buId + ", channelId=" + this.channelId + ", channelTag=" + this.channelTag + ", bbtf='" + this.bbtf + "', area='" + this.area + "', city='" + this.city + "', popSellerOperFlag='" + this.popSellerOperFlag + "', ddPageCode='" + this.ddPageCode + "', ddTransInfo='" + this.ddTransInfo + "', activityName='" + this.activityName + "', fromVenderId='" + this.fromVenderId + "', fromSupplierCode='" + this.fromSupplierCode + "', fromShopId='" + this.fromShopId + "', autoAsk='" + this.autoAsk + "', addressCode='" + this.addressCode + "', msgCenterParam=" + this.msgCenterParam + ", appId='" + this.appId + "', sessionType='" + this.sessionType + "', avatar='" + this.avatar + "', art='" + this.art + "', venderName='" + this.venderName + "', venderLabel='" + this.venderLabel + "'}";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int index) {
            parcel.writeInt(this.disputeId);
            parcel.writeString(this.content);
            parcel.writeString(this.template);
            parcel.writeString(this.entry);
            parcel.writeString(this.serviceId);
            parcel.writeString(this.extRelativeId);
            parcel.writeString(this.groupId);
            parcel.writeString(this.skillId);
            parcel.writeString(this.venderId);
            parcel.writeString(this.directWaiter);
            parcel.writeString(this.orderId);
            parcel.writeString(this.subentry);
            parcel.writeString(this.orderValue);
            parcel.writeString(this.orderTime);
            parcel.writeString(this.orderUrl);
            parcel.writeString(this.pid);
            parcel.writeString(this.auctionId);
            parcel.writeString(this.auctionType);
            parcel.writeString(this.purl);
            parcel.writeString(this.pname);
            parcel.writeString(this.pprice);
            parcel.writeString(this.repairId);
            parcel.writeString(this.pStoreName);
            parcel.writeString(this.toPin);
            parcel.writeString(this.toApp);
            parcel.writeString(this.name);
            parcel.writeString(this.storeId);
            parcel.writeString(this.askType);
            parcel.writeString(this.searchKeyword);
            parcel.writeString(this.class3);
            parcel.writeString(this.waybillNum);
            parcel.writeInt(this.routeRule);
            parcel.writeString(this.intention);
            parcel.writeString(this.preciseIntention);
            parcel.writeInt(this.siteId);
            parcel.writeInt(this.buId);
            parcel.writeInt(this.channelId);
            parcel.writeInt(this.channelTag);
            parcel.writeString(this.bbtf);
            parcel.writeString(this.area);
            parcel.writeString(this.city);
            parcel.writeString(this.popSellerOperFlag);
            parcel.writeString(this.ddPageCode);
            parcel.writeString(this.ddTransInfo);
            parcel.writeString(this.activityName);
            parcel.writeString(this.fromVenderId);
            parcel.writeString(this.fromSupplierCode);
            parcel.writeString(this.fromShopId);
            parcel.writeString(this.autoAsk);
            parcel.writeString(this.addressCode);
            parcel.writeParcelable(this.msgCenterParam, index);
            parcel.writeString(this.appId);
            parcel.writeString(this.sessionType);
            parcel.writeString(this.avatar);
            parcel.writeString(this.art);
            parcel.writeString(this.venderName);
            parcel.writeString(this.venderLabel);
            parcel.writeString(this.rentDay);
            parcel.writeString(this.installmentNum);
            parcel.writeString(this.daysPerInstallment);
        }

        protected UnifiedEntry(Parcel parcel) {
            this.disputeId = -1;
            this.disputeId = parcel.readInt();
            this.content = parcel.readString();
            this.template = parcel.readString();
            this.entry = parcel.readString();
            this.serviceId = parcel.readString();
            this.extRelativeId = parcel.readString();
            this.groupId = parcel.readString();
            this.skillId = parcel.readString();
            this.venderId = parcel.readString();
            this.directWaiter = parcel.readString();
            this.orderId = parcel.readString();
            this.subentry = parcel.readString();
            this.orderValue = parcel.readString();
            this.orderTime = parcel.readString();
            this.orderUrl = parcel.readString();
            this.pid = parcel.readString();
            this.auctionId = parcel.readString();
            this.auctionType = parcel.readString();
            this.purl = parcel.readString();
            this.pname = parcel.readString();
            this.pprice = parcel.readString();
            this.repairId = parcel.readString();
            this.pStoreName = parcel.readString();
            this.toPin = parcel.readString();
            this.toApp = parcel.readString();
            this.name = parcel.readString();
            this.storeId = parcel.readString();
            this.askType = parcel.readString();
            this.searchKeyword = parcel.readString();
            this.class3 = parcel.readString();
            this.waybillNum = parcel.readString();
            this.routeRule = parcel.readInt();
            this.intention = parcel.readString();
            this.preciseIntention = parcel.readString();
            this.siteId = parcel.readInt();
            this.buId = parcel.readInt();
            this.channelId = parcel.readInt();
            this.channelTag = parcel.readInt();
            this.bbtf = parcel.readString();
            this.area = parcel.readString();
            this.city = parcel.readString();
            this.popSellerOperFlag = parcel.readString();
            this.ddPageCode = parcel.readString();
            this.ddTransInfo = parcel.readString();
            this.activityName = parcel.readString();
            this.fromVenderId = parcel.readString();
            this.fromSupplierCode = parcel.readString();
            this.fromShopId = parcel.readString();
            this.autoAsk = parcel.readString();
            this.addressCode = parcel.readString();
            this.msgCenterParam = (MsgCenterParam) parcel.readParcelable(MsgCenterParam.class.getClassLoader());
            this.appId = parcel.readString();
            this.sessionType = parcel.readString();
            this.avatar = parcel.readString();
            this.art = parcel.readString();
            this.venderName = parcel.readString();
            this.venderLabel = parcel.readString();
            this.rentDay = parcel.readString();
            this.installmentNum = parcel.readString();
            this.daysPerInstallment = parcel.readString();
        }
    }

    public IpcTransferObject() {
    }

    public Object clone() {
        IpcTransferObject ipcTransferObject;
        try {
            ipcTransferObject = (IpcTransferObject) super.clone();
        } catch (CloneNotSupportedException error11) {
            LogProxy.e(TAG, error11.toString());
            ipcTransferObject = null;
        }
        UnifiedEntry unifiedEntry = this.body;
        if (unifiedEntry != null) {
            ipcTransferObject.body = (UnifiedEntry) unifiedEntry.clone();
        }
        return ipcTransferObject;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "IpcTransferObject{source='" + this.source + "', fromjimi=" + this.fromjimi + ", from='" + this.from + "', pin='" + this.pin + "', customer_type=" + this.customer_type + ", body=" + this.body + ", gid='" + this.gid + "', subKind=" + this.subKind + ", isDissolve='" + this.isDissolve + "', uuid='" + this.uuid + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int index) {
        parcel.writeString(this.source);
        parcel.writeInt(this.fromjimi);
        parcel.writeString(this.from);
        parcel.writeString(this.pin);
        parcel.writeInt(this.customer_type);
        parcel.writeParcelable(this.body, index);
        parcel.writeString(this.gid);
        parcel.writeInt(this.subKind);
        parcel.writeString(this.isDissolve);
        parcel.writeString(this.uuid);
    }

    protected IpcTransferObject(Parcel parcel) {
        this.source = parcel.readString();
        this.fromjimi = parcel.readInt();
        this.from = parcel.readString();
        this.pin = parcel.readString();
        this.customer_type = parcel.readInt();
        this.body = (UnifiedEntry) parcel.readParcelable(UnifiedEntry.class.getClassLoader());
        this.gid = parcel.readString();
        this.subKind = parcel.readInt();
        this.isDissolve = parcel.readString();
        this.uuid = parcel.readString();
    }
}
