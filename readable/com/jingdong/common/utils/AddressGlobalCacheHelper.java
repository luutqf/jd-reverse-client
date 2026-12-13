package com.jingdong.common.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.jd.mall.kmp.unifiedstorage.JDBusinessDomain;
import com.jd.mall.kmp.unifiedstorage.JDUnifiedStorage;
import com.jingdong.common.entity.AddressGlobal;
import com.jingdong.common.entity.settlement.AddressTagInfo;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/AddressGlobalCacheHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getString</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>buildAddressGlobal</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getStr</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>parseBool</code></td><td>2</td></tr>
 * <tr><td>5</td><td>private</td><td><code>parseInt</code></td><td>2</td></tr>
 * <tr><td>6</td><td>private</td><td><code>parseLong</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AddressGlobalCacheHelper {
    private static final String KEY_ADDRESS_CHANGE = "addrGlobal_AddressChange";
    private static final String PREFIX = "addrGlobal_";
    private static final String TAG = "AddressGlobalCacheHelper";
    private static JDBusinessDomain domain = JDUnifiedStorage.INSTANCE.getStorageBusinessDomain("addr_address_global", true, "");
    private static final String KEY_SERVICE_ID = "addrGlobal_serviceId";
    private static final String KEY_ID = "addrGlobal_id";
    private static final String KEY_ID_PROVINCE = "addrGlobal_idProvince";
    private static final String KEY_ID_CITY = "addrGlobal_idCity";
    private static final String KEY_ID_TOWN = "addrGlobal_idTown";
    private static final String KEY_ID_AREA = "addrGlobal_idArea";
    private static final String KEY_WHERE = "addrGlobal_where";
    private static final String KEY_PROVINCE_NAME = "addrGlobal_provinceName";
    private static final String KEY_CITY_NAME = "addrGlobal_cityName";
    private static final String KEY_TOWN_NAME = "addrGlobal_townName";
    private static final String KEY_AREA_NAME = "addrGlobal_areaName";
    private static final String KEY_IS_USER_ADDRESS = "addrGlobal_isUserAddress";
    private static final String KEY_NAME = "addrGlobal_name";
    private static final String KEY_MOBILE = "addrGlobal_mobile";
    private static final String KEY_MOBILE_REAL = "addrGlobal_mobileReal";
    private static final String KEY_ADDRESS_TITLE = "addrGlobal_addressTitle";
    private static final String KEY_ADDRESS_DETAIL = "addrGlobal_addressDetail";
    private static final String KEY_SUB_ADDRESS_DETAIL = "addrGlobal_subAddressDetail";
    private static final String KEY_SHORT_ADDRESS_NAME = "addrGlobal_shortAddressName";
    private static final String KEY_LONGITUDE = "addrGlobal_longitude";
    private static final String KEY_LATITUDE = "addrGlobal_latitude";
    private static final String KEY_COORD_TYPE = "addrGlobal_coordType";
    private static final String KEY_TIMESTAMP = "addrGlobal_timeStamp";
    private static final String KEY_ADDRESS_DEFAULT = "addrGlobal_addressDefault";
    private static final String KEY_IS_DEFAULT = "addrGlobal_isDefault";
    private static final String KEY_ADDRESS_NOT_USER_CHECKED = "addrGlobal_addressNotUserChecked";
    private static final String KEY_ADDRESS_UUID = "addrGlobal_addressUUID";
    private static final String KEY_ADDRESS_TYPE = "addrGlobal_addressType";
    private static final String KEY_SAVE_BUSINESS = "addrGlobal_saveBusiness";
    private static final String KEY_SOURCE = "addrGlobal_source";
    private static final String KEY_GEOHASH_LAT = "addrGlobal_geohashLat";
    private static final String KEY_GEOHASH_LNG = "addrGlobal_geohashLng";
    private static final String KEY_GANG_AO_NEW_UI_SWITCH = "addrGlobal_gangAoNewUISwitch";
    private static final String KEY_HIDE_POST_CODE = "addrGlobal_hidePostCode";
    private static final String KEY_EMAIL_DARK_GRAIN = "addrGlobal_emailDarkGrain";
    private static final String KEY_POI_ADDRESS = "addrGlobal_poiAddress";
    private static final String KEY_HAS_VERIFIED = "addrGlobal_hasVerified";
    private static final String KEY_AOI_INFO = "addrGlobal_aoiInfo";
    private static final String KEY_IS_FOREIGN_OVER_SEA = "addrGlobal_isForeignOverSea";
    private static final String KEY_IS_GANG_AO_TAI = "addrGlobal_isGangAoTai";
    private static final String KEY_AREA_CODE = "addrGlobal_areaCode";
    private static final String KEY_POST_CODE = "addrGlobal_postCode";
    private static final String KEY_EMAIL = "addrGlobal_email";
    private static final String KEY_NAME_CODE = "addrGlobal_nameCode";
    private static final String KEY_PHONE = "addrGlobal_phone";
    private static final String KEY_PLACE_NAME_ABBREVIATION = "addrGlobal_placeNameAbbreviation";
    private static final String KEY_TAG_TYPE = "addrGlobal_addressTagType";
    private static final String KEY_TAG_NAME = "addrGlobal_addressTagName";
    private static final String KEY_TAG_ID = "addrGlobal_addressTagId";
    private static final String KEY_TAG_TEXT_COLOR_ID = "addrGlobal_addressTagTextColorId";
    private static final String[] ALL_KEYS = {KEY_SERVICE_ID, KEY_ID, KEY_ID_PROVINCE, KEY_ID_CITY, KEY_ID_TOWN, KEY_ID_AREA, KEY_WHERE, KEY_PROVINCE_NAME, KEY_CITY_NAME, KEY_TOWN_NAME, KEY_AREA_NAME, KEY_IS_USER_ADDRESS, KEY_NAME, KEY_MOBILE, KEY_MOBILE_REAL, KEY_ADDRESS_TITLE, KEY_ADDRESS_DETAIL, KEY_SUB_ADDRESS_DETAIL, KEY_SHORT_ADDRESS_NAME, KEY_LONGITUDE, KEY_LATITUDE, KEY_COORD_TYPE, KEY_TIMESTAMP, KEY_ADDRESS_DEFAULT, KEY_IS_DEFAULT, KEY_ADDRESS_NOT_USER_CHECKED, KEY_ADDRESS_UUID, KEY_ADDRESS_TYPE, KEY_SAVE_BUSINESS, KEY_SOURCE, KEY_GEOHASH_LAT, KEY_GEOHASH_LNG, KEY_GANG_AO_NEW_UI_SWITCH, KEY_HIDE_POST_CODE, KEY_EMAIL_DARK_GRAIN, KEY_POI_ADDRESS, KEY_HAS_VERIFIED, KEY_AOI_INFO, KEY_IS_FOREIGN_OVER_SEA, KEY_IS_GANG_AO_TAI, KEY_AREA_CODE, KEY_POST_CODE, KEY_EMAIL, KEY_NAME_CODE, KEY_PHONE, KEY_PLACE_NAME_ABBREVIATION, KEY_TAG_TYPE, KEY_TAG_NAME, KEY_TAG_ID, KEY_TAG_TEXT_COLOR_ID};

    private static class MMKVValueReader implements ValueReader {
        private final String prefix;

        MMKVValueReader(String text2) {
            this.prefix = text2;
        }

        @Override // com.jingdong.common.utils.AddressGlobalCacheHelper.ValueReader
        public String getString(String text2) {
            return AddressGlobalCacheHelper.domain.getStringKV(this.prefix + text2);
        }
    }

    private static class SPValueReader implements ValueReader {
        private final String prefix;

        /* JADX INFO: renamed from: sp, reason: collision with root package name */
        private final SharedPreferences f37764sp;

        SPValueReader(SharedPreferences sharedPreferences, String text2) {
            this.f37764sp = sharedPreferences;
            this.prefix = text2;
        }

        @Override // com.jingdong.common.utils.AddressGlobalCacheHelper.ValueReader
        public String getString(String text2) {
            return this.f37764sp.getString(this.prefix + text2, "");
        }
    }

    private interface ValueReader {
        String getString(String text2);
    }

    private static AddressGlobal buildAddressGlobal(ValueReader valueReader) {
        AddressGlobal addressGlobal = new AddressGlobal();
        addressGlobal.setServiceId(parseLong(valueReader.getString(KEY_SERVICE_ID), 0L));
        addressGlobal.setId(parseLong(valueReader.getString(KEY_ID), 0L));
        addressGlobal.setIdProvince(parseInt(valueReader.getString(KEY_ID_PROVINCE), 0));
        addressGlobal.setIdCity(parseInt(valueReader.getString(KEY_ID_CITY), 0));
        addressGlobal.setIdTown(parseInt(valueReader.getString(KEY_ID_TOWN), 0));
        addressGlobal.setIdArea(parseInt(valueReader.getString(KEY_ID_AREA), 0));
        addressGlobal.setWhere(getStr(valueReader.getString(KEY_WHERE)));
        addressGlobal.setProvinceName(getStr(valueReader.getString(KEY_PROVINCE_NAME)));
        addressGlobal.setCityName(getStr(valueReader.getString(KEY_CITY_NAME)));
        addressGlobal.setTownName(getStr(valueReader.getString(KEY_TOWN_NAME)));
        addressGlobal.setAreaName(getStr(valueReader.getString(KEY_AREA_NAME)));
        addressGlobal.setIsUserAddress(Boolean.valueOf(parseBool(valueReader.getString(KEY_IS_USER_ADDRESS), false)));
        addressGlobal.setName(getStr(valueReader.getString(KEY_NAME)));
        addressGlobal.setMobile(getStr(valueReader.getString(KEY_MOBILE)));
        addressGlobal.setMobileReal(getStr(valueReader.getString(KEY_MOBILE_REAL)));
        addressGlobal.setAddressTitle(getStr(valueReader.getString(KEY_ADDRESS_TITLE)));
        addressGlobal.setAddressDetail(getStr(valueReader.getString(KEY_ADDRESS_DETAIL)));
        addressGlobal.setSubAddressDetail(getStr(valueReader.getString(KEY_SUB_ADDRESS_DETAIL)));
        addressGlobal.setShortAddressName(getStr(valueReader.getString(KEY_SHORT_ADDRESS_NAME)));
        addressGlobal.setLongitude(getStr(valueReader.getString(KEY_LONGITUDE)));
        addressGlobal.setLatitude(getStr(valueReader.getString(KEY_LATITUDE)));
        addressGlobal.setCoordType(getStr(valueReader.getString(KEY_COORD_TYPE)));
        addressGlobal.setTimeStamp(parseLong(valueReader.getString(KEY_TIMESTAMP), 0L));
        addressGlobal.setAddressDefault(Boolean.valueOf(parseBool(valueReader.getString(KEY_ADDRESS_DEFAULT), false)));
        addressGlobal.setIsDefault(Boolean.valueOf(parseBool(valueReader.getString(KEY_IS_DEFAULT), false)));
        addressGlobal.setAddressNotUserChecked(Boolean.valueOf(parseBool(valueReader.getString(KEY_ADDRESS_NOT_USER_CHECKED), false)));
        addressGlobal.setAddressUUID(getStr(valueReader.getString(KEY_ADDRESS_UUID)));
        addressGlobal.setAddressType(parseInt(valueReader.getString(KEY_ADDRESS_TYPE), 0));
        addressGlobal.setSaveBusiness(getStr(valueReader.getString(KEY_SAVE_BUSINESS)));
        addressGlobal.setSource(getStr(valueReader.getString(KEY_SOURCE)));
        addressGlobal.setGeohashLat(getStr(valueReader.getString(KEY_GEOHASH_LAT)));
        addressGlobal.setGeohashLng(getStr(valueReader.getString(KEY_GEOHASH_LNG)));
        addressGlobal.setGangAoNewUISwitch(parseBool(valueReader.getString(KEY_GANG_AO_NEW_UI_SWITCH), false));
        addressGlobal.setHidePostCode(parseBool(valueReader.getString(KEY_HIDE_POST_CODE), false));
        addressGlobal.setEmailDarkGrain(getStr(valueReader.getString(KEY_EMAIL_DARK_GRAIN)));
        addressGlobal.setPoiAddress(getStr(valueReader.getString(KEY_POI_ADDRESS)));
        addressGlobal.setHasVerified(Boolean.valueOf(parseBool(valueReader.getString(KEY_HAS_VERIFIED), false)));
        addressGlobal.setAoiInfo(getStr(valueReader.getString(KEY_AOI_INFO)));
        addressGlobal.isForeignOverSea = parseBool(valueReader.getString(KEY_IS_FOREIGN_OVER_SEA), false);
        addressGlobal.isGangAoTai = parseBool(valueReader.getString(KEY_IS_GANG_AO_TAI), false);
        addressGlobal.areaCode = getStr(valueReader.getString(KEY_AREA_CODE));
        addressGlobal.postCode = getStr(valueReader.getString(KEY_POST_CODE));
        addressGlobal.email = getStr(valueReader.getString(KEY_EMAIL));
        addressGlobal.nameCode = getStr(valueReader.getString(KEY_NAME_CODE));
        addressGlobal.phone = getStr(valueReader.getString(KEY_PHONE));
        addressGlobal.placeNameAbbreviation = getStr(valueReader.getString(KEY_PLACE_NAME_ABBREVIATION));
        String string = valueReader.getString(KEY_TAG_TYPE);
        if (!TextUtils.isEmpty(string)) {
            AddressTagInfo addressTagInfo = new AddressTagInfo();
            addressTagInfo.addressTagType = parseInt(string, 0);
            addressTagInfo.addressTagName = getStr(valueReader.getString(KEY_TAG_NAME));
            addressTagInfo.addressTagId = parseInt(valueReader.getString(KEY_TAG_ID), 0);
            addressTagInfo.addressTagTextColorId = parseInt(valueReader.getString(KEY_TAG_TEXT_COLOR_ID), 0);
            addressGlobal.addressTagMap = addressTagInfo;
        }
        return addressGlobal;
    }

    static void clearMMKV(String text2) {
        try {
            String text22 = text2 + "_";
            for (String text3 : ALL_KEYS) {
                domain.removeValueForKeyKV(text22 + text3);
            }
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
        }
    }

    static void clearSP(SharedPreferences sharedPreferences, String text2) {
        if (sharedPreferences == null) {
            return;
        }
        try {
            String text22 = text2 + "_";
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (String text3 : ALL_KEYS) {
                editorEdit.remove(text22 + text3);
            }
            editorEdit.commit();
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
        }
    }

    private static String getStr(String text2) {
        return text2 != null ? text2 : "";
    }

    static boolean isAddressChanged() {
        try {
            return domain.getBoolKV(KEY_ADDRESS_CHANGE, false);
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
            return false;
        }
    }

    private static boolean parseBool(String text2, boolean flag) {
        return TextUtils.isEmpty(text2) ? flag : "true".equals(text2);
    }

    private static int parseInt(String text2, int index) {
        if (TextUtils.isEmpty(text2)) {
            return index;
        }
        try {
            return Integer.parseInt(text2);
        } catch (NumberFormatException unused) {
            return index;
        }
    }

    private static long parseLong(String text2, long value) {
        if (TextUtils.isEmpty(text2)) {
            return value;
        }
        try {
            return Long.parseLong(text2);
        } catch (NumberFormatException unused) {
            return value;
        }
    }

    static AddressGlobal readFromMMKV(String text2) {
        try {
            String text22 = text2 + "_";
            String stringKV = domain.getStringKV(text22 + KEY_ID_PROVINCE);
            if (TextUtils.isEmpty(stringKV)) {
                return null;
            }
            int index = parseInt(stringKV, 0);
            int index12 = parseInt(domain.getStringKV(text22 + KEY_ID_CITY), 0);
            if (index != 0 && index12 != 0) {
                return buildAddressGlobal(new MMKVValueReader(text22));
            }
            return null;
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
            return null;
        }
    }

    static AddressGlobal readFromSP(SharedPreferences sharedPreferences, String text2) {
        if (sharedPreferences == null) {
            return null;
        }
        try {
            String text22 = text2 + "_";
            String string = sharedPreferences.getString(text22 + KEY_ID_PROVINCE, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            int index = parseInt(string, 0);
            int index12 = parseInt(sharedPreferences.getString(text22 + KEY_ID_CITY, ""), 0);
            if (index != 0 && index12 != 0) {
                return buildAddressGlobal(new SPValueReader(sharedPreferences, text22));
            }
            return null;
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
            return null;
        }
    }

    static boolean saveToMMKV(String text2, AddressGlobal addressGlobal, long value) {
        if (addressGlobal == null) {
            return false;
        }
        try {
            String text22 = text2 + "_";
            if (OKLog.D) {
                OKLog.d(TAG, "saveToMMKV start, keyPrefix=" + text2 + " fullKey=" + text22 + KEY_ID_PROVINCE + " value=" + addressGlobal.getIdProvince() + " domain=" + domain);
            }
            domain.setStringKV(String.valueOf(addressGlobal.getServiceId()), text22 + KEY_SERVICE_ID);
            domain.setStringKV(String.valueOf(addressGlobal.getId()), text22 + KEY_ID);
            domain.setStringKV(String.valueOf(addressGlobal.getIdProvince()), text22 + KEY_ID_PROVINCE);
            domain.setStringKV(String.valueOf(addressGlobal.getIdCity()), text22 + KEY_ID_CITY);
            domain.setStringKV(String.valueOf(addressGlobal.getIdTown()), text22 + KEY_ID_TOWN);
            domain.setStringKV(String.valueOf(addressGlobal.getIdArea()), text22 + KEY_ID_AREA);
            domain.setStringKV(addressGlobal.getWhere(), text22 + KEY_WHERE);
            domain.setStringKV(addressGlobal.getProvinceName(), text22 + KEY_PROVINCE_NAME);
            domain.setStringKV(addressGlobal.getCityName(), text22 + KEY_CITY_NAME);
            domain.setStringKV(addressGlobal.getTownName(), text22 + KEY_TOWN_NAME);
            domain.setStringKV(addressGlobal.getAreaName(), text22 + KEY_AREA_NAME);
            domain.setStringKV(String.valueOf(addressGlobal.getIsUserAddress()), text22 + KEY_IS_USER_ADDRESS);
            domain.setStringKV(addressGlobal.getName(), text22 + KEY_NAME);
            domain.setStringKV(addressGlobal.getMobile(), text22 + KEY_MOBILE);
            domain.setStringKV(addressGlobal.getMobileReal() != null ? addressGlobal.getMobileReal() : "", text22 + KEY_MOBILE_REAL);
            domain.setStringKV(addressGlobal.getAddressTitle(), text22 + KEY_ADDRESS_TITLE);
            domain.setStringKV(addressGlobal.getAddressDetail(), text22 + KEY_ADDRESS_DETAIL);
            domain.setStringKV(addressGlobal.getSubAddressDetail() != null ? addressGlobal.getSubAddressDetail() : "", text22 + KEY_SUB_ADDRESS_DETAIL);
            domain.setStringKV(addressGlobal.getShortAddressName() != null ? addressGlobal.getShortAddressName() : "", text22 + KEY_SHORT_ADDRESS_NAME);
            domain.setStringKV(addressGlobal.getLongitude(), text22 + KEY_LONGITUDE);
            domain.setStringKV(addressGlobal.getLatitude(), text22 + KEY_LATITUDE);
            domain.setStringKV(addressGlobal.getCoordType(), text22 + KEY_COORD_TYPE);
            domain.setStringKV(String.valueOf(value), text22 + KEY_TIMESTAMP);
            domain.setStringKV(String.valueOf(addressGlobal.getAddressDefault()), text22 + KEY_ADDRESS_DEFAULT);
            domain.setStringKV(String.valueOf(addressGlobal.getIsDefault()), text22 + KEY_IS_DEFAULT);
            domain.setStringKV(String.valueOf(addressGlobal.getAddressNotUserChecked()), text22 + KEY_ADDRESS_NOT_USER_CHECKED);
            domain.setStringKV(addressGlobal.getAddressUUID() != null ? addressGlobal.getAddressUUID() : "", text22 + KEY_ADDRESS_UUID);
            domain.setStringKV(String.valueOf(addressGlobal.getAddressType()), text22 + KEY_ADDRESS_TYPE);
            domain.setStringKV(addressGlobal.getSaveBusiness(), text22 + KEY_SAVE_BUSINESS);
            domain.setStringKV(addressGlobal.getSource(), text22 + KEY_SOURCE);
            domain.setStringKV(addressGlobal.getGeohashLat() != null ? addressGlobal.getGeohashLat() : "", text22 + KEY_GEOHASH_LAT);
            domain.setStringKV(addressGlobal.getGeohashLng() != null ? addressGlobal.getGeohashLng() : "", text22 + KEY_GEOHASH_LNG);
            domain.setStringKV(String.valueOf(addressGlobal.getGangAoNewUISwitch()), text22 + KEY_GANG_AO_NEW_UI_SWITCH);
            domain.setStringKV(String.valueOf(addressGlobal.getHidePostCode()), text22 + KEY_HIDE_POST_CODE);
            domain.setStringKV(addressGlobal.getEmailDarkGrain() != null ? addressGlobal.getEmailDarkGrain() : "", text22 + KEY_EMAIL_DARK_GRAIN);
            domain.setStringKV(addressGlobal.getPoiAddress(), text22 + KEY_POI_ADDRESS);
            domain.setStringKV(String.valueOf(addressGlobal.hasVerified()), text22 + KEY_HAS_VERIFIED);
            domain.setStringKV(addressGlobal.getAoiInfo(), text22 + KEY_AOI_INFO);
            domain.setStringKV(String.valueOf(addressGlobal.isForeignOverSea), text22 + KEY_IS_FOREIGN_OVER_SEA);
            domain.setStringKV(String.valueOf(addressGlobal.isGangAoTai), text22 + KEY_IS_GANG_AO_TAI);
            JDBusinessDomain jDBusinessDomain = domain;
            String text3 = addressGlobal.areaCode;
            if (text3 == null) {
                text3 = "";
            }
            jDBusinessDomain.setStringKV(text3, text22 + KEY_AREA_CODE);
            JDBusinessDomain jDBusinessDomain2 = domain;
            String text4 = addressGlobal.postCode;
            if (text4 == null) {
                text4 = "";
            }
            jDBusinessDomain2.setStringKV(text4, text22 + KEY_POST_CODE);
            JDBusinessDomain jDBusinessDomain3 = domain;
            String text5 = addressGlobal.email;
            if (text5 == null) {
                text5 = "";
            }
            jDBusinessDomain3.setStringKV(text5, text22 + KEY_EMAIL);
            JDBusinessDomain jDBusinessDomain4 = domain;
            String text6 = addressGlobal.nameCode;
            if (text6 == null) {
                text6 = "";
            }
            jDBusinessDomain4.setStringKV(text6, text22 + KEY_NAME_CODE);
            JDBusinessDomain jDBusinessDomain5 = domain;
            String text7 = addressGlobal.phone;
            if (text7 == null) {
                text7 = "";
            }
            jDBusinessDomain5.setStringKV(text7, text22 + KEY_PHONE);
            JDBusinessDomain jDBusinessDomain6 = domain;
            String text8 = addressGlobal.placeNameAbbreviation;
            if (text8 == null) {
                text8 = "";
            }
            jDBusinessDomain6.setStringKV(text8, text22 + KEY_PLACE_NAME_ABBREVIATION);
            AddressTagInfo addressTagInfo = addressGlobal.addressTagMap;
            if (addressTagInfo == null) {
                domain.setStringKV("", text22 + KEY_TAG_TYPE);
                domain.setStringKV("", text22 + KEY_TAG_NAME);
                domain.setStringKV("", text22 + KEY_TAG_ID);
                domain.setStringKV("", text22 + KEY_TAG_TEXT_COLOR_ID);
                return true;
            }
            domain.setStringKV(String.valueOf(addressTagInfo.addressTagType), text22 + KEY_TAG_TYPE);
            JDBusinessDomain jDBusinessDomain7 = domain;
            String text9 = addressGlobal.addressTagMap.addressTagName;
            jDBusinessDomain7.setStringKV(text9 != null ? text9 : "", text22 + KEY_TAG_NAME);
            domain.setStringKV(String.valueOf(addressGlobal.addressTagMap.addressTagId), text22 + KEY_TAG_ID);
            domain.setStringKV(String.valueOf(addressGlobal.addressTagMap.addressTagTextColorId), text22 + KEY_TAG_TEXT_COLOR_ID);
            return true;
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
            return false;
        }
    }

    static boolean saveToSP(SharedPreferences sharedPreferences, String text2, AddressGlobal addressGlobal, long value) {
        if (addressGlobal != null && sharedPreferences != null) {
            try {
                String text22 = text2 + "_";
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(text22 + KEY_SERVICE_ID, String.valueOf(addressGlobal.getServiceId()));
                editorEdit.putString(text22 + KEY_ID, String.valueOf(addressGlobal.getId()));
                editorEdit.putString(text22 + KEY_ID_PROVINCE, String.valueOf(addressGlobal.getIdProvince()));
                editorEdit.putString(text22 + KEY_ID_CITY, String.valueOf(addressGlobal.getIdCity()));
                editorEdit.putString(text22 + KEY_ID_TOWN, String.valueOf(addressGlobal.getIdTown()));
                editorEdit.putString(text22 + KEY_ID_AREA, String.valueOf(addressGlobal.getIdArea()));
                editorEdit.putString(text22 + KEY_WHERE, addressGlobal.getWhere());
                editorEdit.putString(text22 + KEY_PROVINCE_NAME, addressGlobal.getProvinceName());
                editorEdit.putString(text22 + KEY_CITY_NAME, addressGlobal.getCityName());
                editorEdit.putString(text22 + KEY_TOWN_NAME, addressGlobal.getTownName());
                editorEdit.putString(text22 + KEY_AREA_NAME, addressGlobal.getAreaName());
                editorEdit.putString(text22 + KEY_IS_USER_ADDRESS, String.valueOf(addressGlobal.getIsUserAddress()));
                editorEdit.putString(text22 + KEY_NAME, addressGlobal.getName());
                editorEdit.putString(text22 + KEY_MOBILE, addressGlobal.getMobile());
                editorEdit.putString(text22 + KEY_MOBILE_REAL, addressGlobal.getMobileReal() != null ? addressGlobal.getMobileReal() : "");
                editorEdit.putString(text22 + KEY_ADDRESS_TITLE, addressGlobal.getAddressTitle());
                editorEdit.putString(text22 + KEY_ADDRESS_DETAIL, addressGlobal.getAddressDetail());
                editorEdit.putString(text22 + KEY_SUB_ADDRESS_DETAIL, addressGlobal.getSubAddressDetail() != null ? addressGlobal.getSubAddressDetail() : "");
                editorEdit.putString(text22 + KEY_SHORT_ADDRESS_NAME, addressGlobal.getShortAddressName() != null ? addressGlobal.getShortAddressName() : "");
                editorEdit.putString(text22 + KEY_LONGITUDE, addressGlobal.getLongitude());
                editorEdit.putString(text22 + KEY_LATITUDE, addressGlobal.getLatitude());
                editorEdit.putString(text22 + KEY_COORD_TYPE, addressGlobal.getCoordType());
                editorEdit.putString(text22 + KEY_TIMESTAMP, String.valueOf(value));
                editorEdit.putString(text22 + KEY_ADDRESS_DEFAULT, String.valueOf(addressGlobal.getAddressDefault()));
                editorEdit.putString(text22 + KEY_IS_DEFAULT, String.valueOf(addressGlobal.getIsDefault()));
                editorEdit.putString(text22 + KEY_ADDRESS_NOT_USER_CHECKED, String.valueOf(addressGlobal.getAddressNotUserChecked()));
                editorEdit.putString(text22 + KEY_ADDRESS_UUID, addressGlobal.getAddressUUID() != null ? addressGlobal.getAddressUUID() : "");
                editorEdit.putString(text22 + KEY_ADDRESS_TYPE, String.valueOf(addressGlobal.getAddressType()));
                editorEdit.putString(text22 + KEY_SAVE_BUSINESS, addressGlobal.getSaveBusiness());
                editorEdit.putString(text22 + KEY_SOURCE, addressGlobal.getSource());
                editorEdit.putString(text22 + KEY_GEOHASH_LAT, addressGlobal.getGeohashLat() != null ? addressGlobal.getGeohashLat() : "");
                editorEdit.putString(text22 + KEY_GEOHASH_LNG, addressGlobal.getGeohashLng() != null ? addressGlobal.getGeohashLng() : "");
                editorEdit.putString(text22 + KEY_GANG_AO_NEW_UI_SWITCH, String.valueOf(addressGlobal.getGangAoNewUISwitch()));
                editorEdit.putString(text22 + KEY_HIDE_POST_CODE, String.valueOf(addressGlobal.getHidePostCode()));
                editorEdit.putString(text22 + KEY_EMAIL_DARK_GRAIN, addressGlobal.getEmailDarkGrain() != null ? addressGlobal.getEmailDarkGrain() : "");
                editorEdit.putString(text22 + KEY_POI_ADDRESS, addressGlobal.getPoiAddress());
                editorEdit.putString(text22 + KEY_HAS_VERIFIED, String.valueOf(addressGlobal.hasVerified()));
                editorEdit.putString(text22 + KEY_AOI_INFO, addressGlobal.getAoiInfo());
                editorEdit.putString(text22 + KEY_IS_FOREIGN_OVER_SEA, String.valueOf(addressGlobal.isForeignOverSea));
                editorEdit.putString(text22 + KEY_IS_GANG_AO_TAI, String.valueOf(addressGlobal.isGangAoTai));
                String text3 = text22 + KEY_AREA_CODE;
                String text4 = addressGlobal.areaCode;
                if (text4 == null) {
                    text4 = "";
                }
                editorEdit.putString(text3, text4);
                String text5 = text22 + KEY_POST_CODE;
                String text6 = addressGlobal.postCode;
                if (text6 == null) {
                    text6 = "";
                }
                editorEdit.putString(text5, text6);
                String text7 = text22 + KEY_EMAIL;
                String text8 = addressGlobal.email;
                if (text8 == null) {
                    text8 = "";
                }
                editorEdit.putString(text7, text8);
                String text9 = text22 + KEY_NAME_CODE;
                String text10 = addressGlobal.nameCode;
                if (text10 == null) {
                    text10 = "";
                }
                editorEdit.putString(text9, text10);
                String text11 = text22 + KEY_PHONE;
                String text12 = addressGlobal.phone;
                if (text12 == null) {
                    text12 = "";
                }
                editorEdit.putString(text11, text12);
                String text13 = text22 + KEY_PLACE_NAME_ABBREVIATION;
                String text14 = addressGlobal.placeNameAbbreviation;
                if (text14 == null) {
                    text14 = "";
                }
                editorEdit.putString(text13, text14);
                if (addressGlobal.addressTagMap != null) {
                    editorEdit.putString(text22 + KEY_TAG_TYPE, String.valueOf(addressGlobal.addressTagMap.addressTagType));
                    String text15 = text22 + KEY_TAG_NAME;
                    String text16 = addressGlobal.addressTagMap.addressTagName;
                    editorEdit.putString(text15, text16 != null ? text16 : "");
                    editorEdit.putString(text22 + KEY_TAG_ID, String.valueOf(addressGlobal.addressTagMap.addressTagId));
                    editorEdit.putString(text22 + KEY_TAG_TEXT_COLOR_ID, String.valueOf(addressGlobal.addressTagMap.addressTagTextColorId));
                } else {
                    editorEdit.putString(text22 + KEY_TAG_TYPE, "");
                    editorEdit.putString(text22 + KEY_TAG_NAME, "");
                    editorEdit.putString(text22 + KEY_TAG_ID, "");
                    editorEdit.putString(text22 + KEY_TAG_TEXT_COLOR_ID, "");
                }
                return editorEdit.commit();
            } catch (Exception error11) {
                if (OKLog.D) {
                    OKLog.e(TAG, error11);
                }
            }
        }
        return false;
    }

    static void setAddressChanged(boolean flag) {
        try {
            domain.setBoolKV(flag, KEY_ADDRESS_CHANGE);
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
        }
    }
}
