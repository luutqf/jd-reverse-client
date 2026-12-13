package com.jingdong.common.deeplinkhelper.imhelper;

import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.app.mall.miaosha.MiaoShaPublicConstants;
import com.jingdong.common.icssdk.AiGuideKeys;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/DDParameterBuilder.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ACTION_BROADCAST_APP_GET_UNREAD_MSG_COUNT`、`ACTION_BROADCAST_APP_REQUEST_LATEST_MSG`、`ACTION_BROADCAST_ENTRY_ASK`、`ACTION_BROADCAST_GLOBAL_ASK`、`ACTION_BROADCAST_M_PRODUCT_ASK`、`ACTION_BROADCAST_ORDER_ASK`、`ACTION_BROADCAST_PRODUCT_ASK`、`ACTION_BROADCAST_SHOP_ASK`、`ACTION_BROADCAST_START_IM`、`ACTION_BROADCAST_START_IM_CUSTOMER_SERVICE_MANAGER`、`ACTION_BROADCAST_START_IM_PRIVATEORDERASK`、`ACTION_BROADCAST_START_LOGOUT`。
 *
 * <h3>成员方法（61 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>convertFromWebParameter</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>generateWithPin</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>generateWithoutPin</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getAction</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getBody</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>addActivityName</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>addAddressCode</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>addArea</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>addAskType</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>addAuctionId</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>addAuctionType</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>addAutoAsk</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>addAvatar</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>addBbtf</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>addBuId</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>addChannelId</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>addChannelTag</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>addCity</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>addClass3</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>addContent</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>addCustomeType</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>addDaysPerInstallment</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>addDdPageCode</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>addDdTransInfo</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>addDirectWaiter</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>addDisputeId</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>addEntry</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>addFrom</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>addFromShopId</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>addFromSupplierCode</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>addFromVenderId</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>addGid</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>addInstallmentNum</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>addIntention</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>addMsgCenterParam</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>addName</code></td><td>1</td></tr>
 * <tr><td>37</td><td>public</td><td><code>addOrderID</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>addOrderTime</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>addOrderValue</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>addPopSellerOperFlag</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 21 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDParameterBuilder {
    public static final String ACTION_BROADCAST_APP_GET_UNREAD_MSG_COUNT = "com.jd.IM_JIMI_GET_UNREAD_MSG_COUNT";
    public static final String ACTION_BROADCAST_APP_REQUEST_LATEST_MSG = "com.jd.IM_JIMI_REQUEST_LATEST_MSG";
    public static final String ACTION_BROADCAST_ENTRY_ASK = "com.jd.start.dd.entryask";
    public static final String ACTION_BROADCAST_GLOBAL_ASK = "com.jd.start.dd.globalask";
    public static final String ACTION_BROADCAST_M_PRODUCT_ASK = "com.jd.start.dd.m.productask";
    public static final String ACTION_BROADCAST_ORDER_ASK = "com.jd.start.dd.orderask";
    public static final String ACTION_BROADCAST_PRODUCT_ASK = "com.jd.start.dd.productask";
    public static final String ACTION_BROADCAST_SHOP_ASK = "com.jd.start.dd.shopask";
    public static final String ACTION_BROADCAST_START_IM = "com.jd.start.jd.im.dd";
    public static final String ACTION_BROADCAST_START_IM_CUSTOMER_SERVICE_MANAGER = "com.jd.start.dd.customer.service.mgr";
    public static final String ACTION_BROADCAST_START_IM_PRIVATEORDERASK = "com.jd.start.dd.privateorderask";
    public static final String ACTION_BROADCAST_START_LOGOUT = "com.jd.start.jd.im.dd.logout";
    private static final String TAG = "DDParameterBuilder";
    private String bbtf;
    private int buId;
    private int channelId;
    private int channelTag;
    private String class3;
    private String mActivityName;
    private String mAddressCode;
    private String mArea;
    private String mAskType;
    private String mAuctionId;
    private int mAuctionType;
    private String mAutoAsk;
    private String mAvatar;
    private String mCity;
    private String mContent;
    private int mCustomType = -1;
    private String mDaysPerInstallment;
    private String mDdPageCode;
    private String mDdTransInfo;
    private String mDirectWaiter;
    private Integer mDisputeId;
    private String mEntry;
    private String mExtRelativeId;
    private String mFrom;
    private String mFromShopId;
    private String mFromSupplierCode;
    private String mFromVenderId;
    private String mGid;
    private String mInstallmentNum;
    private String mIntention;
    private String mMsgCenterParam;
    private String mName;
    private String mOrderID;
    private String mOrderTime;
    private String mOrderValue;
    private String mPin;
    private String mPopSellerOperFlag;
    private String mPreciseIntention;
    private String mProductImageUrl;
    private String mProductName;
    private String mProductPrice;
    private String mProductUrl;
    private String mRentDay;
    private int mRouteRule;
    private String mServiceId;
    private String mShopID;
    private int mSiteId;
    private String mSkillID;
    private String mSkuID;
    private String mStoreId;
    private String mTemplate;
    private String mToApp;
    private String mToPin;
    private String mVenderID;
    private String mWaybillNum;
    private String searchKeyword;

    public DDParameterBuilder(String text2) {
        this.mPin = text2;
    }

    public static DDParameterBuilder convertFromWebParameter(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("orderID");
        if (string != null) {
            bundle.remove("orderID");
            bundle.putString("orderId", string);
        }
        String string2 = bundle.getString("skuID");
        if (string2 != null) {
            bundle.remove("skuID");
            bundle.putString("pid", string2);
        }
        String string3 = bundle.getString("skillID");
        if (string3 != null) {
            bundle.remove("skillID");
            bundle.putString("skillId", string3);
        }
        String string4 = bundle.getString("skuId");
        if (string4 != null) {
            bundle.remove("skuId");
            bundle.putString("pid", string4);
        }
        String string5 = bundle.getString("name");
        if (string5 != null) {
            bundle.remove("name");
            bundle.putString("pname", string5);
        }
        String string6 = bundle.getString("imgUrl");
        if (string6 != null) {
            bundle.remove("imgUrl");
            bundle.putString("purl", string6);
        }
        String string7 = bundle.getString("price");
        if (string7 != null) {
            bundle.remove("price");
            bundle.putString("pprice", string7);
        }
        DDParameterBuilder dDParameterBuilderGenerateWithPin = generateWithPin();
        if (dDParameterBuilderGenerateWithPin == null) {
            return null;
        }
        dDParameterBuilderGenerateWithPin.addFrom(bundle.getString("from"));
        dDParameterBuilderGenerateWithPin.addSkuID(bundle.getString("pid"));
        dDParameterBuilderGenerateWithPin.addProductName(bundle.getString("pname"));
        dDParameterBuilderGenerateWithPin.addProductPrice(bundle.getString("pprice"));
        dDParameterBuilderGenerateWithPin.addProductImageUrl(bundle.getString("purl"));
        dDParameterBuilderGenerateWithPin.addShopID(bundle.getString("shopId"));
        dDParameterBuilderGenerateWithPin.addVenderID(bundle.getString("venderId"));
        dDParameterBuilderGenerateWithPin.addOrderID(bundle.getString("orderId"));
        dDParameterBuilderGenerateWithPin.addProductUrl(bundle.getString("productUrl"));
        dDParameterBuilderGenerateWithPin.addOrderValue(bundle.getString("orderValue"));
        dDParameterBuilderGenerateWithPin.addOrderTime(bundle.getString("orderTime"));
        dDParameterBuilderGenerateWithPin.addSkillID(bundle.getString("skillId"));
        dDParameterBuilderGenerateWithPin.addEntry(bundle.getString(AiGuideKeys.KEY_ENTRY));
        dDParameterBuilderGenerateWithPin.addServiceId(bundle.getString("serviceId"));
        dDParameterBuilderGenerateWithPin.addextRelativeId(bundle.getString("extRelativeId"));
        dDParameterBuilderGenerateWithPin.addContent(bundle.getString("content"));
        dDParameterBuilderGenerateWithPin.addTemplate(bundle.getString("template"));
        dDParameterBuilderGenerateWithPin.addCustomeType(bundle.getInt("customer_type", -1));
        dDParameterBuilderGenerateWithPin.addMsgCenterParam(bundle.getString("msgCenterParam"));
        dDParameterBuilderGenerateWithPin.addDisputeId(Integer.valueOf(bundle.getInt("disputeId", -1)));
        dDParameterBuilderGenerateWithPin.addWaybillNum(bundle.getString("waybillNum"));
        dDParameterBuilderGenerateWithPin.addAuctionId(bundle.getString("auctionId"));
        dDParameterBuilderGenerateWithPin.addAuctionType(bundle.getInt("auctionType"));
        dDParameterBuilderGenerateWithPin.addRouteRule(bundle.getInt("routeRule"));
        dDParameterBuilderGenerateWithPin.addIntention(bundle.getString("intention"));
        dDParameterBuilderGenerateWithPin.addPreciseIntention(bundle.getString("preciseIntention"));
        return dDParameterBuilderGenerateWithPin;
    }

    public static DDParameterBuilder generateWithPin() {
        String loginUserName = LoginUserBase.getLoginUserName();
        if (TextUtils.isEmpty(loginUserName)) {
            return null;
        }
        return new DDParameterBuilder(loginUserName);
    }

    public static DDParameterBuilder generateWithoutPin() {
        return new DDParameterBuilder("");
    }

    private String getAction() {
        try {
            JSONObject json2 = new JSONObject();
            json2.put("from", this.mFrom);
            json2.put("pin", this.mPin);
            json2.put(MiaoShaPublicConstants.KEY_GID, this.mGid);
            int index = this.mCustomType;
            if (index != -1) {
                json2.put("customer_type", index);
            }
            String body = getBody();
            if (body != null) {
                json2.put("body", body);
            }
            return json2.toString();
        } catch (JSONException error11) {
            OKLog.e(TAG, error11);
            if (!OKLog.D) {
                return null;
            }
            OKLog.d(TAG, error11.toString());
            return null;
        }
    }

    private String getBody() {
        try {
            JSONObject json2 = new JSONObject();
            String text2 = this.mSkuID;
            if (text2 != null) {
                json2.put("pid", text2);
            }
            String text22 = this.mProductName;
            if (text22 != null) {
                json2.put("pname", text22);
            }
            String text3 = this.mProductPrice;
            if (text3 != null) {
                json2.put("pprice", text3);
            }
            String text4 = this.mProductImageUrl;
            if (text4 != null) {
                json2.put("purl", text4);
            }
            String text5 = this.mShopID;
            if (text5 != null) {
                json2.put("shopId", text5);
            }
            String text6 = this.mVenderID;
            if (text6 != null) {
                json2.put("venderId", text6);
            }
            String text7 = this.mStoreId;
            if (text7 != null) {
                json2.put("storeId", text7);
            }
            String text8 = this.mAskType;
            if (text8 != null) {
                json2.put("askType", text8);
            }
            String text9 = this.mDirectWaiter;
            if (text9 != null) {
                json2.put("directWaiter", text9);
            }
            String text10 = this.searchKeyword;
            if (text10 != null) {
                json2.put("searchKeyword", text10);
            }
            String text11 = this.class3;
            if (text11 != null) {
                json2.put("class3", text11);
            }
            int index = this.buId;
            if (index > 0) {
                json2.put("buId", index);
            }
            int index12 = this.channelId;
            if (index12 > 0) {
                json2.put("channelId", index12);
            }
            int index13 = this.channelTag;
            if (index13 > 0) {
                json2.put("channelTag", index13);
            }
            if (!TextUtils.isEmpty(this.bbtf)) {
                json2.put("bbtf", this.bbtf);
            }
            String text12 = this.mOrderID;
            if (text12 != null) {
                json2.put("orderId", text12);
            }
            String text13 = this.mProductUrl;
            if (text13 != null) {
                json2.put("productUrl", text13);
            }
            String text14 = this.mOrderValue;
            if (text14 != null) {
                json2.put("orderValue", text14);
            }
            String text15 = this.mOrderTime;
            if (text15 != null) {
                json2.put("orderTime", text15);
            }
            String text16 = this.mSkillID;
            if (text16 != null) {
                json2.put("skillId", text16);
            }
            Integer num = this.mDisputeId;
            if (num != null) {
                json2.put("disputeId", num);
            }
            String text17 = this.mEntry;
            if (text17 != null) {
                json2.put(AiGuideKeys.KEY_ENTRY, text17);
            }
            String text18 = this.mServiceId;
            if (text18 != null) {
                json2.put("serviceId", text18);
            }
            String text19 = this.mExtRelativeId;
            if (text19 != null) {
                json2.put("extRelativeId", text19);
            }
            String text20 = this.mContent;
            if (text20 != null) {
                json2.put("content", text20);
            }
            String text21 = this.mTemplate;
            if (text21 != null) {
                json2.put("template", text21);
            }
            String text222 = this.mMsgCenterParam;
            if (text222 != null) {
                json2.put("msgCenterParam", text222);
            }
            String text23 = this.mToPin;
            if (text23 != null) {
                json2.put("toPin", text23);
            }
            String text24 = this.mToApp;
            if (text24 != null) {
                json2.put("toApp", text24);
            }
            String text25 = this.mName;
            if (text25 != null) {
                json2.put("name", text25);
            }
            String text26 = this.mAvatar;
            if (text26 != null) {
                json2.put("avatar", text26);
            }
            String text27 = this.mWaybillNum;
            if (text27 != null) {
                json2.put("waybillNum", text27);
            }
            String text28 = this.mAuctionId;
            if (text28 != null) {
                json2.put("auctionId", text28);
            }
            json2.put("auctionType", this.mAuctionType);
            json2.put("routeRule", this.mRouteRule);
            if (!TextUtils.isEmpty(this.mIntention)) {
                json2.put("intention", this.mIntention);
            }
            if (!TextUtils.isEmpty(this.mPreciseIntention)) {
                json2.put("preciseIntention", this.mPreciseIntention);
            }
            json2.put("siteId", this.mSiteId);
            String text29 = this.mArea;
            if (text29 != null) {
                json2.put("area", text29);
            }
            String text30 = this.mCity;
            if (text30 != null) {
                json2.put("city", text30);
            }
            String text31 = this.mPopSellerOperFlag;
            if (text31 != null) {
                json2.put("popSellerOperFlag", text31);
            }
            String text32 = this.mDdPageCode;
            if (text32 != null) {
                json2.put("ddPageCode", text32);
            }
            String text33 = this.mDdTransInfo;
            if (text33 != null) {
                json2.put("ddTransInfo", text33);
            }
            String text34 = this.mActivityName;
            if (text34 != null) {
                json2.put("activityName", text34);
            }
            String text35 = this.mFromVenderId;
            if (text35 != null) {
                json2.put("fromVenderId", text35);
            }
            String text36 = this.mFromSupplierCode;
            if (text36 != null) {
                json2.put("fromSupplierCode", text36);
            }
            String text37 = this.mFromShopId;
            if (text37 != null) {
                json2.put("fromShopId", text37);
            }
            String text38 = this.mAutoAsk;
            if (text38 != null) {
                json2.put("autoAsk", text38);
            }
            String text39 = this.mAddressCode;
            if (text39 != null) {
                json2.put("addressCode", text39);
            }
            if (!TextUtils.isEmpty(this.mRentDay)) {
                json2.put("rentDay", this.mRentDay);
            }
            if (!TextUtils.isEmpty(this.mInstallmentNum)) {
                json2.put("installmentNum", this.mInstallmentNum);
            }
            if (!TextUtils.isEmpty(this.mDaysPerInstallment)) {
                json2.put("daysPerInstallment", this.mDaysPerInstallment);
            }
            if (json2.length() > 0) {
                return json2.toString();
            }
            return null;
        } catch (JSONException error11) {
            OKLog.e(TAG, error11);
            if (OKLog.D) {
                OKLog.d(TAG, error11.toString());
            }
            return null;
        }
    }

    public DDParameterBuilder addActivityName(String text2) {
        this.mActivityName = text2;
        return this;
    }

    public DDParameterBuilder addAddressCode(String text2) {
        this.mAddressCode = text2;
        return this;
    }

    public DDParameterBuilder addArea(String text2) {
        this.mArea = text2;
        return this;
    }

    public DDParameterBuilder addAskType(String text2) {
        this.mAskType = text2;
        return this;
    }

    public DDParameterBuilder addAuctionId(String text2) {
        this.mAuctionId = text2;
        return this;
    }

    public DDParameterBuilder addAuctionType(int index) {
        this.mAuctionType = index;
        return this;
    }

    public DDParameterBuilder addAutoAsk(String text2) {
        this.mAutoAsk = text2;
        return this;
    }

    public DDParameterBuilder addAvatar(String text2) {
        this.mAvatar = text2;
        return this;
    }

    public DDParameterBuilder addBbtf(String text2) {
        this.bbtf = text2;
        return this;
    }

    public DDParameterBuilder addBuId(int index) {
        this.buId = index;
        return this;
    }

    public DDParameterBuilder addChannelId(int index) {
        this.channelId = index;
        return this;
    }

    public DDParameterBuilder addChannelTag(int index) {
        this.channelTag = index;
        return this;
    }

    public DDParameterBuilder addCity(String text2) {
        this.mCity = text2;
        return this;
    }

    public DDParameterBuilder addClass3(String text2) {
        this.class3 = text2;
        return this;
    }

    public DDParameterBuilder addContent(String text2) {
        this.mContent = text2;
        return this;
    }

    public DDParameterBuilder addCustomeType(int index) {
        this.mCustomType = index;
        return this;
    }

    public DDParameterBuilder addDaysPerInstallment(String text2) {
        if (!TextUtils.isEmpty(text2)) {
            this.mDaysPerInstallment = text2;
        }
        return this;
    }

    public DDParameterBuilder addDdPageCode(String text2) {
        this.mDdPageCode = text2;
        return this;
    }

    public DDParameterBuilder addDdTransInfo(String text2) {
        this.mDdTransInfo = text2;
        return this;
    }

    public DDParameterBuilder addDirectWaiter(String text2) {
        this.mDirectWaiter = text2;
        return this;
    }

    public DDParameterBuilder addDisputeId(Integer num) {
        this.mDisputeId = num;
        return this;
    }

    public DDParameterBuilder addEntry(String text2) {
        this.mEntry = text2;
        return this;
    }

    public DDParameterBuilder addFrom(String text2) {
        this.mFrom = text2;
        return this;
    }

    public DDParameterBuilder addFromShopId(String text2) {
        this.mFromShopId = text2;
        return this;
    }

    public DDParameterBuilder addFromSupplierCode(String text2) {
        this.mFromSupplierCode = text2;
        return this;
    }

    public DDParameterBuilder addFromVenderId(String text2) {
        this.mFromVenderId = text2;
        return this;
    }

    public DDParameterBuilder addGid(String text2) {
        this.mGid = text2;
        return this;
    }

    public DDParameterBuilder addInstallmentNum(String text2) {
        if (!TextUtils.isEmpty(text2)) {
            this.mInstallmentNum = text2;
        }
        return this;
    }

    public DDParameterBuilder addIntention(String text2) {
        this.mIntention = text2;
        return this;
    }

    public DDParameterBuilder addMsgCenterParam(String text2) {
        this.mMsgCenterParam = text2;
        return this;
    }

    public DDParameterBuilder addName(String text2) {
        this.mName = text2;
        return this;
    }

    public DDParameterBuilder addOrderID(String text2) {
        this.mOrderID = text2;
        return this;
    }

    public DDParameterBuilder addOrderTime(String text2) {
        this.mOrderTime = text2;
        return this;
    }

    public DDParameterBuilder addOrderValue(String text2) {
        this.mOrderValue = text2;
        return this;
    }

    public DDParameterBuilder addPopSellerOperFlag(String text2) {
        this.mPopSellerOperFlag = text2;
        return this;
    }

    public DDParameterBuilder addPreciseIntention(String text2) {
        this.mPreciseIntention = text2;
        return this;
    }

    public DDParameterBuilder addProductImageUrl(String text2) {
        this.mProductImageUrl = text2;
        return this;
    }

    public DDParameterBuilder addProductName(String text2) {
        this.mProductName = text2;
        return this;
    }

    public DDParameterBuilder addProductPrice(String text2) {
        this.mProductPrice = text2;
        return this;
    }

    public DDParameterBuilder addProductUrl(String text2) {
        this.mProductUrl = text2;
        return this;
    }

    public DDParameterBuilder addRentDay(String text2) {
        if (!TextUtils.isEmpty(text2)) {
            this.mRentDay = text2;
        }
        return this;
    }

    public DDParameterBuilder addRouteRule(int index) {
        this.mRouteRule = index;
        return this;
    }

    public DDParameterBuilder addSearchKeyword(String text2) {
        this.searchKeyword = text2;
        return this;
    }

    public DDParameterBuilder addServiceId(String text2) {
        this.mServiceId = text2;
        return this;
    }

    public DDParameterBuilder addShopID(String text2) {
        this.mShopID = text2;
        return this;
    }

    public DDParameterBuilder addSiteId(int index) {
        this.mSiteId = index;
        return this;
    }

    public DDParameterBuilder addSkillID(String text2) {
        this.mSkillID = text2;
        return this;
    }

    public DDParameterBuilder addSkuID(String text2) {
        this.mSkuID = text2;
        return this;
    }

    public DDParameterBuilder addStoreId(String text2) {
        this.mStoreId = text2;
        return this;
    }

    public DDParameterBuilder addTemplate(String text2) {
        this.mTemplate = text2;
        return this;
    }

    public DDParameterBuilder addToApp(String text2) {
        this.mToApp = text2;
        return this;
    }

    public DDParameterBuilder addToPin(String text2) {
        this.mToPin = text2;
        return this;
    }

    public DDParameterBuilder addVenderID(String text2) {
        this.mVenderID = text2;
        return this;
    }

    public DDParameterBuilder addWaybillNum(String text2) {
        this.mWaybillNum = text2;
        return this;
    }

    public DDParameterBuilder addextRelativeId(String text2) {
        this.mExtRelativeId = text2;
        return this;
    }

    public Bundle getBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("action", getAction());
        return bundle;
    }
}
