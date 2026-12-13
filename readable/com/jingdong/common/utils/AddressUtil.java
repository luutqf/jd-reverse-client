package com.jingdong.common.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.cashierprepay.entity.PrePayUserActionInfo;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.entity.AddressGlobal;
import com.jingdong.common.entity.DesCommonUtils;
import com.jingdong.common.entity.SelfUserAddress;
import com.jingdong.common.entity.UserAddress;
import com.jingdong.common.entity.UserInfo;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.ui.UnAddressSelectUtils;
import com.jingdong.common.ui.address.entity.UnWebAddrInfo;
import com.jingdong.common.ui.address.listener.OnShortAddressListener;
import com.jingdong.common.utils.inter.JdOverSeasCtrl;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.JdStringUtils;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import de.greenrobot.event.EventBus;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/AddressUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DEF_ADDR_REQ_TYPE_APP_INIT`、`DEF_ADDR_REQ_TYPE_AREA_CHANGE`、`DEF_ADDR_REQ_TYPE_LOGIN`、`DEF_ADDR_REQ_TYPE_MAIN_PAGE`、`DEF_ADDR_REQ_TYPE_NOTIFY`、`UPDATE_TYPE_AOI_POI`、`UPDATE_TYPE_DEFAULT`、`UPDATE_TYPE_NORMAL`、`UPDATE_TYPE_REMOTE_AREA_CHANGE`、`UPDATE_TYPE_REMOTE_HOME`、`UPDATE_TYPE_REMOTE_LOGIN`、`UPDATE_TYPE_REMOTE_VERIFY`。
 *
 * <h3>成员方法（48 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>appInit</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>checkDefaultAddr</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>clearAddressChange</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>clearAddressGlobal</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>decodeValue</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>encodeValue</code></td><td>3</td></tr>
 * <tr><td>8</td><td>private</td><td><code>ensureLoginEventObserver</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getAddressGlobal</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getAddressGlobalByAll</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getAddressListSize</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getAreaParameter</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getCityMapjsonObject</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getDefaultAddress</code></td><td>1</td></tr>
 * <tr><td>15</td><td>private</td><td><code>getFirstNormalAddress</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getGlobalUserKey</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getGlobalUserKeyMD5</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getLBSAddresss</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getLocalDefaultAddresss</code></td><td>0</td></tr>
 * <tr><td>20</td><td>private</td><td><code>getOldAddress</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getSelectedUserAddress</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getUnWebAddrInfo</code></td><td>3</td></tr>
 * <tr><td>23</td><td>private</td><td><code>getUpdateAddrMsg</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getUpdateUserInfo</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>hasCompleteReqAfterLogin</code></td><td>0</td></tr>
 * <tr><td>26</td><td>private</td><td><code>innerGetAddressGlobal</code></td><td>1</td></tr>
 * <tr><td>27</td><td>private</td><td><code>innerGetAddressGlobalFromSP</code></td><td>3</td></tr>
 * <tr><td>28</td><td>public</td><td><code>isAddressChanged</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>isContainCurrentSelectedAddress</code></td><td>2</td></tr>
 * <tr><td>30</td><td>public</td><td><code>isForeignOverSea</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>isGangAoTai</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>isLocalDefaultAddr</code></td><td>1</td></tr>
 * <tr><td>33</td><td>private</td><td><code>isValidAddr</code></td><td>1</td></tr>
 * <tr><td>34</td><td>private</td><td><code>languageChangeEventObserverInit</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>matchCurrentUserAddress</code></td><td>2</td></tr>
 * <tr><td>36</td><td>public</td><td><code>onAddressChanged</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>requestDefUserAddr</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>updateAddressByAll</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>updateAddressGlobal</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>updateAddressGlobalNotUserChecked</code></td><td>2</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 8 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AddressUtil {
    private static final String ADDRESS_CHANGE = "AddressChange";
    private static final String ADDRESS_GLOBAL_ALL = "AddressGlobal";
    private static final String ADDRESS_GLOBAL_TAG = "Global_";
    public static final int DEF_ADDR_REQ_TYPE_APP_INIT = 1;
    public static final int DEF_ADDR_REQ_TYPE_AREA_CHANGE = 5;
    public static final int DEF_ADDR_REQ_TYPE_LOGIN = 2;
    public static final int DEF_ADDR_REQ_TYPE_MAIN_PAGE = 4;
    public static final int DEF_ADDR_REQ_TYPE_NOTIFY = 3;
    private static final String EVENT_ID_USE_DEFAULT_ADDR = "shipping_add_cache_coveraddr";
    private static final String SYMBOL_BOUND = "_";
    private static final String TAG = "AddressUtil";
    public static final int UPDATE_TYPE_AOI_POI = 7;
    public static final int UPDATE_TYPE_DEFAULT = 8;
    public static final int UPDATE_TYPE_NORMAL = 1;
    public static final int UPDATE_TYPE_REMOTE_AREA_CHANGE = 5;
    public static final int UPDATE_TYPE_REMOTE_HOME = 4;
    public static final int UPDATE_TYPE_REMOTE_LOGIN = 3;
    public static final int UPDATE_TYPE_REMOTE_VERIFY = 6;
    public static final int UPDATE_TYPE_SYNC_FOUR_ADDR = 2;
    private static JSONObject cityMapjsonObject;
    private static LanguageChangeEventObserver languageChangeEventObserver;
    private static LoginEventObserver loginEventObserver;
    private static SharedPreferences sharedPreferences = CommonBase.getJdSharedPreferences();
    private static AddressGlobal sAddressGlobalCache = null;
    private static AtomicBoolean addrChangeStatus = new AtomicBoolean(true);
    private static boolean hasExecuteInit = false;
    private static long lastCallTime = 0;
    private static final long CALL_INTERVAL = TimeUnit.SECONDS.toMillis(3);
    private static AtomicBoolean hasReportDefault = new AtomicBoolean(false);
    private static final AtomicLong lastUpdateTime = new AtomicLong(0);

    @Retention(RetentionPolicy.SOURCE)
    public @interface UpdateType {
    }

    public static void appInit() {
        if (hasExecuteInit) {
            return;
        }
        AddressGlobal addressGlobal = getAddressGlobal();
        if (isLocalDefaultAddr(addressGlobal)) {
            ThreadManager.light().postDelay(new Runnable() { // from class: com.jingdong.common.utils.c
                @Override // java.lang.Runnable
                public final void run() {
                    AddressUtil.lambda$appInit$0();
                }
            }, 1000L);
        }
        AddressNetUpdateUtil.updateAddressWithNet(addressGlobal, 6, true);
        ensureLoginEventObserver();
        languageChangeEventObserverInit();
        if (TextUtils.isEmpty(addressGlobal.getAoiInfo())) {
            AddressNetUpdateUtil.updateAoi(addressGlobal);
        }
        hasExecuteInit = true;
    }

    public static void checkDefaultAddr(AddressGlobal addressGlobal) {
        if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("unification", "checkDefaultAddr", "enable", "1"), "1") && !addressGlobal.getIsDefault().booleanValue() && Objects.equals(addressGlobal.getLatitude(), "39.944093") && Objects.equals(addressGlobal.getLongitude(), "116.482276")) {
            addressGlobal.setIsDefault(Boolean.TRUE);
        }
    }

    public static void clearAddressChange() {
        try {
            String strAddrCacheType = AddrSwitcher.addrCacheType();
            if ("2".equals(strAddrCacheType) || "3".equals(strAddrCacheType)) {
                AddressGlobalCacheHelper.setAddressChanged(false);
            }
            if ("1".equals(strAddrCacheType) || "3".equals(strAddrCacheType)) {
                sharedPreferences.edit().putBoolean(ADDRESS_CHANGE, false).commit();
            }
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public static void clearAddressGlobal() {
        sharedPreferences.edit().remove(ADDRESS_GLOBAL_ALL).commit();
        sharedPreferences.edit().remove(getGlobalUserKey()).commit();
        sharedPreferences.edit().remove(getGlobalUserKeyMD5()).commit();
        String strAddrCacheType = AddrSwitcher.addrCacheType();
        if ("1".equals(strAddrCacheType) || "3".equals(strAddrCacheType)) {
            AddressGlobalCacheHelper.clearSP(sharedPreferences, ADDRESS_GLOBAL_ALL);
            AddressGlobalCacheHelper.clearSP(sharedPreferences, getGlobalUserKeyMD5());
        }
        if ("2".equals(strAddrCacheType) || "3".equals(strAddrCacheType)) {
            AddressGlobalCacheHelper.clearMMKV(ADDRESS_GLOBAL_ALL);
            AddressGlobalCacheHelper.clearMMKV(getGlobalUserKeyMD5());
        }
    }

    public static String decodeValue(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return "";
        }
        try {
            if (JdStringUtils.isEncrypt(text2)) {
                return DesCommonUtils.decryptThreeDESECB(text2, DesCommonUtils.key);
            }
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
        }
        return text2;
    }

    public static void encodeValue(JSONObject json2, String text2, String text22) {
        if (json2 == null || TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            if (JdStringUtils.isEncrypt(text22)) {
                text22 = decodeValue(text22);
                try {
                    json2.put(text2, DesCommonUtils.encryptThreeDESECB(text22, DesCommonUtils.key));
                    return;
                } catch (Exception unused) {
                }
            }
            json2.put(text2, text22);
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
        }
    }

    private static void ensureLoginEventObserver() {
        if (loginEventObserver == null) {
            loginEventObserver = new LoginEventObserver();
        }
    }

    public static AddressGlobal getAddressGlobal() {
        return getAddressGlobal(null);
    }

    public static AddressGlobal getAddressGlobalByAll() {
        AddressGlobal fromMMKV;
        AddressGlobal addressGlobal;
        Exception error11;
        String strAddrCacheType = AddrSwitcher.addrCacheType();
        if (("2".equals(strAddrCacheType) || "3".equals(strAddrCacheType)) && (fromMMKV = AddressGlobalCacheHelper.readFromMMKV(ADDRESS_GLOBAL_ALL)) != null) {
            fromMMKV.setIsUserAddress(Boolean.FALSE);
            return fromMMKV;
        }
        AddressGlobal fromSP = AddressGlobalCacheHelper.readFromSP(sharedPreferences, ADDRESS_GLOBAL_ALL);
        if (fromSP == null) {
            try {
                String string = sharedPreferences.getString(ADDRESS_GLOBAL_ALL, "");
                if (!TextUtils.isEmpty(string)) {
                    addressGlobal = (AddressGlobal) JDJSON.parseObject(string, AddressGlobal.class);
                    if (addressGlobal != null) {
                        try {
                            AddressGlobalCacheHelper.saveToSP(sharedPreferences, ADDRESS_GLOBAL_ALL, addressGlobal, addressGlobal.getTimeStamp());
                            sharedPreferences.edit().remove(ADDRESS_GLOBAL_ALL).commit();
                        } catch (Exception error12) {
                            error11 = error12;
                            OKLog.e(TAG, error11);
                        }
                    }
                    fromSP = addressGlobal;
                }
            } catch (Exception error13) {
                addressGlobal = fromSP;
                error11 = error13;
            }
        }
        if (fromSP != null) {
            fromSP.setIsUserAddress(Boolean.FALSE);
        }
        return fromSP;
    }

    public static int getAddressListSize(ArrayList<UserAddress> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return 0;
        }
        return arrayList.size();
    }

    public static String getAreaParameter() {
        AddressGlobal addressGlobal = getAddressGlobal();
        if (addressGlobal == null || addressGlobal.getIdProvince() == 0) {
            return null;
        }
        return addressGlobal.getIdProvince() + "_" + addressGlobal.getIdCity() + "_" + addressGlobal.getIdArea() + "_" + addressGlobal.getIdTown();
    }

    public static JSONObject getCityMapjsonObject() {
        if (cityMapjsonObject == null) {
            try {
                cityMapjsonObject = new JSONObject("{\"5\":\"河北\",\"6\":\"山西\",\"7\":\"河南\",\"8\":\"辽宁\",\"9\":\"吉林\",\"10\":\"黑龙江\",\"11\":\"内蒙古\",\"12\":\"江苏\",\"13\":\"山东\",\"14\":\"安徽\",\"15\":\"浙江\",\"16\":\"福建\",\"17\":\"湖北\",\"18\":\"湖南\",\"19\":\"广东\",\"20\":\"广西\",\"21\":\"江西\",\"22\":\"四川\",\"23\":\"海南\",\"24\":\"贵州\",\"25\":\"云南\",\"26\":\"西藏\",\"27\":\"陕西\",\"28\":\"甘肃\",\"29\":\"青海\",\"30\":\"宁夏\",\"31\":\"新疆\",\"32\":\"台湾\",\"72\":\"朝阳区\",\"78\":\"黄浦区\",\"84\":\"钓鱼岛\",\"113\":\"万州区\",\"114\":\"涪陵区\",\"115\":\"梁平区\",\"119\":\"南川区\",\"123\":\"潼南区\",\"126\":\"大足区\",\"128\":\"黔江区\",\"129\":\"武隆区\",\"130\":\"丰都县\",\"131\":\"奉节县\",\"132\":\"开州区\",\"133\":\"云阳县\",\"134\":\"忠县\",\"135\":\"巫溪县\",\"136\":\"巫山县\",\"137\":\"石柱县\",\"138\":\"彭水县\",\"139\":\"垫江县\",\"140\":\"酉阳县\",\"141\":\"秀山县\",\"142\":\"石家庄市\",\"148\":\"邯郸市\",\"164\":\"邢台市\",\"199\":\"保定市\",\"224\":\"张家口市\",\"239\":\"承德市\",\"248\":\"秦皇岛市\",\"258\":\"唐山市\",\"264\":\"沧州市\",\"274\":\"廊坊市\",\"275\":\"衡水市\",\"303\":\"太原市\",\"309\":\"大同市\",\"318\":\"阳泉市\",\"325\":\"晋城市\",\"330\":\"朔州市\",\"336\":\"晋中市\",\"350\":\"忻州市\",\"368\":\"吕梁市\",\"379\":\"临汾市\",\"398\":\"运城市\",\"412\":\"郑州市\",\"420\":\"开封市\",\"427\":\"洛阳市\",\"438\":\"平顶山市\",\"446\":\"焦作市\",\"454\":\"鹤壁市\",\"458\":\"新乡市\",\"468\":\"安阳市\",\"475\":\"濮阳市\",\"482\":\"许昌市\",\"489\":\"漯河市\",\"495\":\"三门峡市\",\"502\":\"南阳市\",\"517\":\"商丘市\",\"527\":\"周口市\",\"538\":\"驻马店市\",\"549\":\"信阳市\",\"560\":\"沈阳市\",\"573\":\"大连市\",\"579\":\"鞍山市\",\"584\":\"抚顺市\",\"589\":\"本溪市\",\"593\":\"丹东市\",\"598\":\"锦州市\",\"604\":\"葫芦岛市\",\"609\":\"营口市\",\"613\":\"盘锦市\",\"617\":\"阜新市\",\"621\":\"辽阳市\",\"632\":\"朝阳市\",\"639\":\"长春市\",\"644\":\"吉林市\",\"651\":\"四平市\",\"657\":\"通化市\",\"664\":\"白山市\",\"674\":\"松原市\",\"681\":\"白城市\",\"687\":\"延边州\",\"698\":\"哈尔滨市\",\"712\":\"齐齐哈尔市\",\"727\":\"鹤岗市\",\"731\":\"双鸭山市\",\"737\":\"鸡西市\",\"742\":\"大庆市\",\"753\":\"伊春市\",\"757\":\"牡丹江市\",\"765\":\"佳木斯市\",\"773\":\"七台河市\",\"776\":\"黑河市\",\"782\":\"绥化市\",\"793\":\"大兴安岭地区\",\"799\":\"呼和浩特市\",\"805\":\"包头市\",\"810\":\"乌海市\",\"812\":\"赤峰市\",\"823\":\"乌兰察布市\",\"835\":\"锡林郭勒盟\",\"848\":\"呼伦贝尔市\",\"870\":\"鄂尔多斯市\",\"880\":\"巴彦淖尔市\",\"891\":\"阿拉善盟\",\"895\":\"兴安盟\",\"902\":\"通辽市\",\"904\":\"南京市\",\"911\":\"徐州市\",\"919\":\"连云港市\",\"925\":\"淮安市\",\"933\":\"宿迁市\",\"939\":\"盐城市\",\"951\":\"扬州市\",\"959\":\"泰州市\",\"965\":\"南通市\",\"972\":\"镇江市\",\"978\":\"常州市\",\"984\":\"无锡市\",\"988\":\"苏州市\",\"1000\":\"济南市\",\"1007\":\"青岛市\",\"1016\":\"淄博市\",\"1022\":\"枣庄市\",\"1025\":\"东营市\",\"1032\":\"潍坊市\",\"1042\":\"烟台市\",\"1053\":\"威海市\",\"1058\":\"莱芜市\",\"1060\":\"德州市\",\"1072\":\"临沂市\",\"1081\":\"聊城市\",\"1090\":\"滨州市\",\"1099\":\"菏泽市\",\"1108\":\"日照市\",\"1112\":\"泰安市\",\"1114\":\"铜陵市\",\"1116\":\"合肥市\",\"1121\":\"淮南市\",\"1124\":\"淮北市\",\"1127\":\"芜湖市\",\"1132\":\"蚌埠市\",\"1137\":\"马鞍山市\",\"1140\":\"安庆市\",\"1151\":\"黄山市\",\"1158\":\"宁波市\",\"1159\":\"滁州市\",\"1167\":\"阜阳市\",\"1174\":\"亳州市\",\"1180\":\"宿州市\",\"1201\":\"池州市\",\"1206\":\"六安市\",\"1213\":\"杭州市\",\"1233\":\"温州市\",\"1243\":\"嘉兴市\",\"1250\":\"湖州市\",\"1255\":\"绍兴市\",\"1262\":\"金华市\",\"1273\":\"衢州市\",\"1280\":\"丽水市\",\"1290\":\"台州市\",\"1298\":\"舟山市\",\"1303\":\"福州市\",\"1310\":\"钓鱼岛\",\"1315\":\"厦门市\",\"1317\":\"三明市\",\"1329\":\"莆田市\",\"1332\":\"泉州市\",\"1341\":\"漳州市\",\"1352\":\"南平市\",\"1362\":\"龙岩市\",\"1370\":\"宁德市\",\"1381\":\"武汉市\",\"1387\":\"黄石市\",\"1396\":\"襄阳市\",\"1405\":\"十堰市\",\"1413\":\"荆州市\",\"1421\":\"宜昌市\",\"1432\":\"孝感市\",\"1441\":\"黄冈市\",\"1458\":\"咸宁市\",\"1466\":\"恩施州\",\"1475\":\"鄂州市\",\"1477\":\"荆门市\",\"1479\":\"随州市\",\"1482\":\"长沙市\",\"1488\":\"株洲市\",\"1495\":\"湘潭市\",\"1501\":\"衡阳市\",\"1511\":\"邵阳市\",\"1522\":\"岳阳市\",\"1530\":\"常德市\",\"1540\":\"张家界市\",\"1544\":\"郴州市\",\"1555\":\"益阳市\",\"1560\":\"永州市\",\"1574\":\"怀化市\",\"1586\":\"娄底市\",\"1592\":\"湘西州\",\"1601\":\"广州市\",\"1607\":\"深圳市\",\"1609\":\"珠海市\",\"1611\":\"汕头市\",\"1617\":\"韶关市\",\"1627\":\"河源市\",\"1634\":\"梅州市\",\"1643\":\"惠州市\",\"1650\":\"汕尾市\",\"1655\":\"东莞市\",\"1657\":\"中山市\",\"1659\":\"江门市\",\"1666\":\"佛山市\",\"1672\":\"阳江市\",\"1677\":\"湛江市\",\"1684\":\"茂名市\",\"1690\":\"肇庆市\",\"1698\":\"云浮市\",\"1704\":\"清远市\",\"1705\":\"潮州市\",\"1709\":\"揭阳市\",\"1715\":\"南宁市\",\"1720\":\"柳州市\",\"1726\":\"桂林市\",\"1740\":\"梧州市\",\"1746\":\"北海市\",\"1749\":\"防城港市\",\"1753\":\"钦州市\",\"1757\":\"贵港市\",\"1761\":\"玉林市\",\"1792\":\"贺州市\",\"1806\":\"百色市\",\"1818\":\"河池市\",\"1827\":\"南昌市\",\"1832\":\"景德镇市\",\"1836\":\"萍乡市\",\"1842\":\"新余市\",\"1845\":\"九江市\",\"1857\":\"鹰潭市\",\"1861\":\"上饶市\",\"1874\":\"宜春市\",\"1885\":\"抚州市\",\"1898\":\"吉安市\",\"1911\":\"赣州市\",\"1930\":\"成都市\",\"1946\":\"自贡市\",\"1950\":\"攀枝花市\",\"1954\":\"泸州市\",\"1960\":\"绵阳市\",\"1962\":\"德阳市\",\"1977\":\"广元市\",\"1983\":\"遂宁市\",\"1988\":\"内江市\",\"1993\":\"乐山市\",\"2005\":\"宜宾市\",\"2016\":\"广安市\",\"2022\":\"南充市\",\"2033\":\"达州市\",\"2042\":\"巴中市\",\"2047\":\"雅安市\",\"2058\":\"眉山市\",\"2065\":\"资阳市\",\"2070\":\"阿坝州\",\"2084\":\"甘孜州\",\"2103\":\"凉山州\",\"2121\":\"海口市\",\"2144\":\"贵阳市\",\"2150\":\"六盘水市\",\"2155\":\"遵义市\",\"2169\":\"铜仁市\",\"2180\":\"毕节市\",\"2189\":\"安顺市\",\"2196\":\"黔西南州\",\"2205\":\"黔东南州\",\"2222\":\"黔南州\",\"2235\":\"昆明市\",\"2247\":\"曲靖市\",\"2258\":\"玉溪市\",\"2270\":\"昭通市\",\"2281\":\"普洱市\",\"2291\":\"临沧市\",\"2298\":\"保山市\",\"2304\":\"丽江市\",\"2309\":\"文山州\",\"2318\":\"红河州\",\"2332\":\"西双版纳州\",\"2336\":\"楚雄州\",\"2347\":\"大理州\",\"2360\":\"德宏州\",\"2366\":\"怒江州\",\"2376\":\"西安市\",\"2386\":\"铜川市\",\"2390\":\"宝鸡市\",\"2402\":\"咸阳市\",\"2416\":\"渭南市\",\"2428\":\"延安市\",\"2442\":\"汉中市\",\"2454\":\"榆林市\",\"2468\":\"商洛市\",\"2476\":\"安康市\",\"2487\":\"兰州市\",\"2492\":\"金昌市\",\"2495\":\"白银市\",\"2501\":\"天水市\",\"2509\":\"嘉峪关市\",\"2518\":\"平凉市\",\"2525\":\"庆阳市\",\"2534\":\"陇南市\",\"2544\":\"武威市\",\"2549\":\"张掖市\",\"2556\":\"酒泉市\",\"2564\":\"甘南州\",\"2573\":\"临夏州\",\"2580\":\"西宁市\",\"2585\":\"海东地区\",\"2592\":\"海北州\",\"2597\":\"黄南州\",\"2603\":\"海南州\",\"2605\":\"果洛州\",\"2612\":\"玉树州\",\"2620\":\"海西州\",\"2628\":\"银川市\",\"2632\":\"石嘴山市\",\"2637\":\"吴忠市\",\"2644\":\"固原市\",\"2652\":\"乌鲁木齐市\",\"2654\":\"克拉玛依市\",\"2656\":\"石河子市\",\"2658\":\"吐鲁番地区\",\"2662\":\"哈密地区\",\"2666\":\"和田地区\",\"2675\":\"阿克苏地区\",\"2686\":\"喀什地区\",\"2699\":\"克孜勒苏柯尔克孜自治州\",\"2704\":\"巴音郭楞州\",\"2714\":\"昌吉州\",\"2723\":\"博尔塔拉州\",\"2727\":\"伊犁州\",\"2736\":\"塔城地区\",\"2744\":\"阿勒泰地区\",\"2768\":\"台湾\",\"2780\":\"济源市\",\"2800\":\"海淀区\",\"2801\":\"西城区\",\"2802\":\"东城区\",\"2803\":\"崇文区\",\"2804\":\"宣武区\",\"2805\":\"丰台区\",\"2806\":\"石景山区\",\"2807\":\"门头沟\",\"2808\":\"房山区\",\"2809\":\"通州区\",\"2810\":\"大兴区\",\"2812\":\"顺义区\",\"2813\":\"徐汇区\",\"2814\":\"怀柔区\",\"2815\":\"长宁区\",\"2816\":\"密云区\",\"2817\":\"静安区\",\"2820\":\"闸北区\",\"2822\":\"虹口区\",\"2823\":\"杨浦区\",\"2824\":\"宝山区\",\"2825\":\"闵行区\",\"2826\":\"嘉定区\",\"2830\":\"浦东新区\",\"2833\":\"青浦区\",\"2834\":\"松江区\",\"2835\":\"金山区\",\"2837\":\"奉贤区\",\"2841\":\"普陀区\",\"2900\":\"济宁市\",\"2901\":\"昌平区\",\"2919\":\"崇明区\",\"2922\":\"潜江市\",\"2951\":\"拉萨市\",\"2953\":\"平谷区\",\"2971\":\"宣城市\",\"2980\":\"天门市\",\"2983\":\"仙桃市\",\"2992\":\"辽源市\",\"3034\":\"儋州市\",\"3044\":\"来宾市\",\"3065\":\"延庆区\",\"3071\":\"中卫市\",\"3074\":\"长治市\",\"3080\":\"定西市\",\"3107\":\"那曲地区\",\"3115\":\"琼海市\",\"3129\":\"山南地区\",\"3137\":\"万宁市\",\"3138\":\"昌都地区\",\"3144\":\"日喀则地区\",\"3154\":\"神农架林区\",\"3168\":\"崇左市\",\"3173\":\"东方市\",\"3690\":\"三亚市\",\"3698\":\"文昌市\",\"3699\":\"五指山市\",\"3701\":\"临高县\",\"3702\":\"澄迈县\",\"3703\":\"定安县\",\"3704\":\"屯昌县\",\"3705\":\"昌江县\",\"3706\":\"白沙县\",\"3707\":\"琼中县\",\"3708\":\"陵水县\",\"3709\":\"保亭县\",\"3710\":\"乐东县\",\"3711\":\"三沙市\",\"3970\":\"阿里地区\",\"3971\":\"林芝市\",\"4108\":\"迪庆州\",\"4110\":\"五家渠市\",\"4164\":\"城口县\",\"6858\":\"铁岭市\",\"15945\":\"阿拉尔市\",\"15946\":\"图木舒克市\",\"48131\":\"璧山区\",\"48132\":\"荣昌区\",\"48133\":\"铜梁区\",\"48201\":\"合川区\",\"48202\":\"巴南区\",\"48203\":\"北碚区\",\"48204\":\"江津区\",\"48205\":\"渝北区\",\"48206\":\"长寿区\",\"48207\":\"永川区\",\"50950\":\"江北区\",\"50951\":\"南岸区\",\"50952\":\"九龙坡区\",\"50953\":\"沙坪坝区\",\"50954\":\"大渡口区\",\"50995\":\"綦江区\",\"51026\":\"渝中区\",\"51027\":\"高新区\",\"51028\":\"北部新区\",\"51035\":\"东丽区\",\"51036\":\"和平区\",\"51037\":\"河北区\",\"51038\":\"河东区\",\"51039\":\"河西区\",\"51040\":\"红桥区\",\"51041\":\"蓟州区\",\"51042\":\"静海区\",\"51043\":\"南开区\",\"51044\":\"滨海新区\",\"51045\":\"西青区\",\"51046\":\"武清区\",\"51047\":\"津南区\",\"51048\":\"汉沽区\",\"51049\":\"大港区\",\"51050\":\"北辰区\",\"51051\":\"宝坻区\",\"51052\":\"宁河区\",\"52993\":\"港澳\",\"52994\":\"香港特别行政区\",\"52995\":\"澳门特别行政区\",\"53090\":\"铁门关市\",\"53668\":\"昆玉市\"}");
            } catch (Exception unused) {
            }
        }
        return cityMapjsonObject;
    }

    public static UserAddress getDefaultAddress(ArrayList<UserAddress> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            for (UserAddress userAddress : arrayList) {
                if (userAddress != null && userAddress.IsDefaultAddr().booleanValue()) {
                    return userAddress;
                }
            }
        }
        return null;
    }

    private static UserAddress getFirstNormalAddress(ArrayList<UserAddress> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        for (UserAddress userAddress : arrayList) {
            if (userAddress != null && !(userAddress instanceof SelfUserAddress)) {
                return userAddress;
            }
        }
        return null;
    }

    public static String getGlobalUserKey() {
        String loginUserName = LoginUserBase.getLoginUserName();
        if (TextUtils.isEmpty(loginUserName)) {
            return "";
        }
        return ADDRESS_GLOBAL_TAG + loginUserName;
    }

    public static String getGlobalUserKeyMD5() {
        String loginUserName = LoginUserBase.getLoginUserName();
        String strMd5 = "";
        if (!TextUtils.isEmpty(loginUserName)) {
            try {
                strMd5 = Md5Encrypt.md5(loginUserName);
            } catch (Exception unused) {
            }
        }
        return ADDRESS_GLOBAL_TAG + strMd5;
    }

    public static AddressGlobal getLBSAddresss(String text2) {
        if (!AddrSwitcher.lbsEnable()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastCallTime < CALL_INTERVAL) {
            return null;
        }
        lastCallTime = jCurrentTimeMillis;
        try {
            if (ContextCompat.checkSelfPermission(JdSdk.getInstance().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") != 0) {
                return null;
            }
            AddressGlobal lastLocAddress = UnAddressSelectUtils.getLastLocAddress(text2);
            if (lastLocAddress == null) {
                if (OKLog.D) {
                    OKLog.d("AddressUtilLBS", "----获取异步LBS地址   ");
                }
                UnAddressSelectUtils.getLocAddress(text2);
                return null;
            }
            if (OKLog.D) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("----同步LBS地址不为空：   ");
                sb2.append(lastLocAddress.getAddressDetail());
                sb2.append("   详细地址是否为空：");
                sb2.append(lastLocAddress.getAddressDetail() == null);
                OKLog.d("AddressUtilLBS", sb2.toString());
            }
            updateAddressGlobal(lastLocAddress);
            return lastLocAddress;
        } catch (Exception unused) {
            return null;
        }
    }

    @NonNull
    public static AddressGlobal getLocalDefaultAddresss() {
        AddressGlobal addressGlobal = new AddressGlobal();
        addressGlobal.setIdProvince(1);
        addressGlobal.setProvinceName(com.jingdong.jdsdk.res.StringUtil.product_province_beijing);
        addressGlobal.setIdCity(72);
        addressGlobal.setCityName("朝阳区");
        addressGlobal.setIdArea(55674);
        addressGlobal.setAreaName("麦子店街道");
        addressGlobal.setAddressDetail("朝阳公园");
        addressGlobal.setLongitude("116.482276");
        addressGlobal.setLatitude("39.944093");
        addressGlobal.setIsDefault(Boolean.TRUE);
        addressGlobal.setGeohashLng("116.482276");
        addressGlobal.setGeohashLat("39.944093");
        return addressGlobal;
    }

    private static AddressGlobal getOldAddress() {
        int index;
        int index12;
        int index13;
        int index14;
        int index15;
        String provinceIDFromSharedPreferences = AddressStorageUtil.getProvinceIDFromSharedPreferences();
        String cityIDFromSharedPreferences = AddressStorageUtil.getCityIDFromSharedPreferences();
        String districtIdFromSharedPreferences = AddressStorageUtil.getDistrictIdFromSharedPreferences();
        String townIdFromSharedPreferences = AddressStorageUtil.getTownIdFromSharedPreferences();
        int index16 = 0;
        try {
            index = !TextUtils.isEmpty(provinceIDFromSharedPreferences) ? Integer.parseInt(provinceIDFromSharedPreferences) : 0;
            try {
                index14 = !TextUtils.isEmpty(cityIDFromSharedPreferences) ? Integer.parseInt(cityIDFromSharedPreferences) : 0;
                try {
                    index15 = !TextUtils.isEmpty(districtIdFromSharedPreferences) ? Integer.parseInt(districtIdFromSharedPreferences) : 0;
                    try {
                        if (!TextUtils.isEmpty(townIdFromSharedPreferences)) {
                            index16 = Integer.parseInt(townIdFromSharedPreferences);
                        }
                    } catch (NumberFormatException error11) {
                        error = error11;
                        index13 = index15;
                        index12 = index14;
                        OKLog.e(TAG, error);
                        index = index;
                        index14 = index12;
                        index15 = index13;
                    }
                } catch (NumberFormatException error12) {
                    index13 = 0;
                    error = error12;
                }
            } catch (NumberFormatException error13) {
                index12 = 0;
                index13 = 0;
                index = index;
                error = error13;
            }
        } catch (NumberFormatException error14) {
            error = error14;
            index = 0;
            index12 = 0;
            index13 = 0;
        }
        if (index == 0 || index14 == 0) {
            return null;
        }
        AddressGlobal addressGlobal = new AddressGlobal();
        addressGlobal.setIdProvince(index);
        addressGlobal.setIdCity(index14);
        addressGlobal.setIdArea(index15);
        addressGlobal.setIdTown(index16);
        addressGlobal.setIsUserAddress(Boolean.FALSE);
        updateAddressGlobal(addressGlobal);
        checkDefaultAddr(addressGlobal);
        return addressGlobal;
    }

    public static UserAddress getSelectedUserAddress(UserAddress userAddress, ArrayList<UserAddress> arrayList) {
        if (getAddressListSize(arrayList) <= 0) {
            return null;
        }
        if (isContainCurrentSelectedAddress(userAddress, arrayList)) {
            return userAddress;
        }
        UserAddress defaultAddress = getDefaultAddress(arrayList);
        return defaultAddress == null ? getFirstNormalAddress(arrayList) : defaultAddress;
    }

    @Nullable
    public static UnWebAddrInfo getUnWebAddrInfo(JDJSONObject jDJSONObject, boolean flag, String text2) {
        String strOptString;
        String strOptString2;
        if (jDJSONObject == null) {
            return null;
        }
        UnWebAddrInfo unWebAddrInfo = (UnWebAddrInfo) jDJSONObject.toJavaObject(UnWebAddrInfo.class);
        if (unWebAddrInfo != null) {
            if (flag) {
                unWebAddrInfo.addressDetail = AddressEncryptUtil.getDESDecryptedValue(unWebAddrInfo.addressDetail, text2);
                unWebAddrInfo.cityName = AddressEncryptUtil.getDESDecryptedValue(unWebAddrInfo.cityName, text2);
                unWebAddrInfo.countyName = AddressEncryptUtil.getDESDecryptedValue(unWebAddrInfo.countyName, text2);
                unWebAddrInfo.fullAddress = AddressEncryptUtil.getDESDecryptedValue(unWebAddrInfo.fullAddress, text2);
                unWebAddrInfo.provinceName = AddressEncryptUtil.getDESDecryptedValue(unWebAddrInfo.provinceName, text2);
                unWebAddrInfo.townName = AddressEncryptUtil.getDESDecryptedValue(unWebAddrInfo.townName, text2);
                unWebAddrInfo.shortAddressName = AddressEncryptUtil.getDESDecryptedValue(jDJSONObject.optString("shortAddress"), text2);
                strOptString = AddressEncryptUtil.getDESDecryptedValue(jDJSONObject.optString("latitudeString"), text2);
                strOptString2 = AddressEncryptUtil.getDESDecryptedValue(jDJSONObject.optString("longitudeString"), text2);
                unWebAddrInfo.name = AddressEncryptUtil.getDESDecryptedValue(jDJSONObject.optString("name"), text2);
            } else {
                unWebAddrInfo.shortAddressName = jDJSONObject.optString("shortAddress");
                strOptString = jDJSONObject.optString("latitudeString");
                strOptString2 = jDJSONObject.optString("longitudeString");
            }
            try {
                unWebAddrInfo.latitude = Double.parseDouble(strOptString);
                unWebAddrInfo.longitude = Double.parseDouble(strOptString2);
            } catch (Throwable unused) {
            }
            unWebAddrInfo.addressDefault = unWebAddrInfo.isDefault;
            unWebAddrInfo.isDefault = false;
        }
        return unWebAddrInfo;
    }

    private static String getUpdateAddrMsg(int index) {
        switch (index) {
            case 1:
                return "业务";
            case 2:
                return "登出&切换账号";
            case 3:
                return "登录";
            case 4:
                return "首页";
            case 5:
                return "站点切换";
            case 6:
                return "远程校验";
            case 7:
                return "更新aoi&poi";
            default:
                return PrePayUserActionInfo.ACTION_UNKNOWN;
        }
    }

    public static UserInfo getUpdateUserInfo(UserAddress userAddress) {
        if (userAddress == null) {
            return null;
        }
        UserInfo userInfo = new UserInfo();
        userInfo.setUserAddress(userAddress);
        return userInfo;
    }

    public static boolean hasCompleteReqAfterLogin() {
        ensureLoginEventObserver();
        LoginEventObserver loginEventObserver2 = loginEventObserver;
        if (loginEventObserver2 != null) {
            return loginEventObserver2.hasCompleteReqRemoteAddr();
        }
        return true;
    }

    private static AddressGlobal innerGetAddressGlobal(String text2) {
        if (!JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext())) {
            if (OKLog.D) {
                OKLog.d(TAG, "not accept privacy, return default address");
            }
            return getLocalDefaultAddresss();
        }
        String globalUserKeyMD5 = getGlobalUserKeyMD5();
        String globalUserKey = getGlobalUserKey();
        String strAddrCacheType = AddrSwitcher.addrCacheType();
        if (!"2".equals(strAddrCacheType) && !"3".equals(strAddrCacheType)) {
            return innerGetAddressGlobalFromSP(text2, globalUserKeyMD5, globalUserKey);
        }
        AddressGlobal fromMMKV = AddressGlobalCacheHelper.readFromMMKV(globalUserKeyMD5);
        AddressGlobal fromMMKV2 = AddressGlobalCacheHelper.readFromMMKV(ADDRESS_GLOBAL_ALL);
        if (fromMMKV == null && fromMMKV2 == null) {
            if (OKLog.D) {
                OKLog.d(TAG, "MMKV读取失败，回退SP");
            }
            return innerGetAddressGlobalFromSP(text2, globalUserKeyMD5, globalUserKey);
        }
        if (OKLog.D) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("MMKV读取地址缓存成功 user:");
            sb2.append(fromMMKV != null);
            sb2.append(" all:");
            sb2.append(fromMMKV2 != null);
            OKLog.i(TAG, sb2.toString());
        }
        if (fromMMKV2 == null) {
            fromMMKV2 = getLocalDefaultAddresss();
        }
        if (LoginUserBase.hasLogin()) {
            if (fromMMKV != null && fromMMKV2 != null) {
                if (fromMMKV.getTimeStamp() >= fromMMKV2.getTimeStamp()) {
                    if (OKLog.D) {
                        OKLog.d(TAG, "3.获取全局地址缓存 ADDRESS_GLOBAL_USER = " + fromMMKV.getTimeStamp());
                    }
                    checkDefaultAddr(fromMMKV);
                    return fromMMKV;
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "3.获取全局地址缓存 ADDRESS_GLOBAL_ALL = " + fromMMKV2.getTimeStamp());
                }
                checkDefaultAddr(fromMMKV2);
                return fromMMKV2;
            }
            if (fromMMKV != null) {
                checkDefaultAddr(fromMMKV);
                return fromMMKV;
            }
            if (fromMMKV2 != null) {
                if (OKLog.D) {
                    OKLog.d(TAG, "4.获取全局地址缓存 返回模糊定位 login isLocation = " + fromMMKV2.isLocation() + " ，sceneId ： " + text2 + " ，isSceneSwitch ： " + UnAddressSelectUtils.isSceneSwitch(text2));
                }
                if (fromMMKV2.isLocation() && !UnAddressSelectUtils.isSceneSwitch(text2)) {
                    fromMMKV2.setLatitude(fromMMKV2.getGeohashLat());
                    fromMMKV2.setLongitude(fromMMKV2.getGeohashLng());
                    fromMMKV2.setAddressDetail("");
                    fromMMKV2.setWhere("");
                    if (OKLog.D) {
                        OKLog.d(TAG, "4.获取全局地址缓存 返回模糊定位 login ADDRESS_GLOBAL_ALL = " + fromMMKV2);
                    }
                }
                checkDefaultAddr(fromMMKV2);
                return fromMMKV2;
            }
        } else if (fromMMKV2 != null) {
            if (OKLog.D) {
                OKLog.d(TAG, "4.获取全局地址缓存 返回模糊定位 not login isLocation = " + fromMMKV2.isLocation() + " ，sceneId ： " + text2 + " ，isSceneSwitch ： " + UnAddressSelectUtils.isSceneSwitch(text2));
            }
            if (fromMMKV2.isLocation() && !UnAddressSelectUtils.isSceneSwitch(text2)) {
                fromMMKV2.setLatitude(fromMMKV2.getGeohashLat());
                fromMMKV2.setLongitude(fromMMKV2.getGeohashLng());
                fromMMKV2.setAddressDetail("");
                fromMMKV2.setWhere("");
                if (OKLog.D) {
                    OKLog.d(TAG, "4.获取全局地址缓存 返回模糊定位 not login ADDRESS_GLOBAL_ALL = " + fromMMKV2);
                }
            }
            checkDefaultAddr(fromMMKV2);
            return fromMMKV2;
        }
        return getOldAddress();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static AddressGlobal innerGetAddressGlobalFromSP(String text2, String text22, String text3) {
        String string;
        String string2;
        AddressGlobal addressGlobal;
        Object fromSP = AddressGlobalCacheHelper.readFromSP(sharedPreferences, text22);
        AddressGlobal fromSP2 = AddressGlobalCacheHelper.readFromSP(sharedPreferences, ADDRESS_GLOBAL_ALL);
        String string3 = null;
        AddressGlobal localDefaultAddresss = fromSP;
        if (fromSP == null) {
            try {
                string = sharedPreferences.getString(text3, "");
                try {
                    string2 = sharedPreferences.getString(text22, "");
                } catch (Exception error11) {
                    error = error11;
                    OKLog.e(TAG, error);
                    string2 = "";
                }
            } catch (Exception error12) {
                error = error12;
                string = null;
            }
            try {
                try {
                    if (!TextUtils.isEmpty(string2)) {
                        addressGlobal = (AddressGlobal) JDJSON.parseObject(string2, AddressGlobal.class);
                        if (addressGlobal != null) {
                            AddressGlobalCacheHelper.saveToSP(sharedPreferences, text22, addressGlobal, addressGlobal.getTimeStamp());
                            sharedPreferences.edit().remove(text22).commit();
                        }
                        if (!TextUtils.equals(text3, text22) && addressGlobal != null && sharedPreferences.contains(text3)) {
                            sharedPreferences.edit().remove(text3).commit();
                        }
                    } else if (!TextUtils.isEmpty(string)) {
                        addressGlobal = (AddressGlobal) JDJSON.parseObject(string, AddressGlobal.class);
                        if (addressGlobal != null) {
                            AddressGlobalCacheHelper.saveToSP(sharedPreferences, text22, addressGlobal, addressGlobal.getTimeStamp());
                            if (sharedPreferences.contains(text3)) {
                                localDefaultAddresss = fromSP;
                                sharedPreferences.edit().remove(text3).commit();
                            }
                        } else {
                            localDefaultAddresss = fromSP;
                            localDefaultAddresss = getLocalDefaultAddresss();
                        }
                    }
                    localDefaultAddresss = fromSP;
                    fromSP = addressGlobal;
                    localDefaultAddresss = fromSP;
                } catch (Exception error13) {
                    error = error13;
                    OKLog.e(TAG, error);
                    localDefaultAddresss = fromSP;
                }
            } catch (Exception error14) {
                error = error14;
                fromSP = string;
                OKLog.e(TAG, error);
                localDefaultAddresss = fromSP;
            }
        }
        if (fromSP2 == null) {
            try {
                string3 = sharedPreferences.getString(ADDRESS_GLOBAL_ALL, "");
            } catch (Exception error15) {
                OKLog.e(TAG, error15);
            }
            if (TextUtils.isEmpty(string3)) {
                fromSP2 = getLocalDefaultAddresss();
            } else {
                try {
                    AddressGlobal addressGlobal2 = (AddressGlobal) JDJSON.parseObject(string3, AddressGlobal.class);
                    if (addressGlobal2 != null) {
                        try {
                            AddressGlobalCacheHelper.saveToSP(sharedPreferences, ADDRESS_GLOBAL_ALL, addressGlobal2, addressGlobal2.getTimeStamp());
                            sharedPreferences.edit().remove(ADDRESS_GLOBAL_ALL).commit();
                        } catch (Exception error16) {
                            error = error16;
                            fromSP2 = addressGlobal2;
                            OKLog.e(TAG, error);
                        }
                    }
                    fromSP2 = addressGlobal2;
                } catch (Exception error17) {
                    error = error17;
                }
            }
        }
        if (OKLog.D) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SP按字段读取地址缓存 user:");
            sb2.append(localDefaultAddresss != 0);
            sb2.append(" all:");
            sb2.append(fromSP2 != null);
            OKLog.i(TAG, sb2.toString());
        }
        if (LoginUserBase.hasLogin()) {
            if (localDefaultAddresss != 0 && fromSP2 != null) {
                long timeStamp = localDefaultAddresss.getTimeStamp();
                long timeStamp2 = fromSP2.getTimeStamp();
                boolean flag = OKLog.D;
                if (timeStamp >= timeStamp2) {
                    if (flag) {
                        OKLog.d(TAG, "3.获取全局地址缓存 ADDRESS_GLOBAL_USER = " + localDefaultAddresss.getTimeStamp());
                    }
                    checkDefaultAddr(localDefaultAddresss);
                    return localDefaultAddresss;
                }
                if (flag) {
                    OKLog.d(TAG, "3.获取全局地址缓存 ADDRESS_GLOBAL_ALL = " + fromSP2.getTimeStamp());
                }
                checkDefaultAddr(fromSP2);
                return fromSP2;
            }
            if (localDefaultAddresss != 0) {
                checkDefaultAddr(localDefaultAddresss);
                return localDefaultAddresss;
            }
            if (fromSP2 != null) {
                if (OKLog.D) {
                    OKLog.d(TAG, "4.获取全局地址缓存 返回模糊定位 login isLocation = " + fromSP2.isLocation() + " ，sceneId ： " + text2 + " ，isSceneSwitch ： " + UnAddressSelectUtils.isSceneSwitch(text2));
                }
                if (fromSP2.isLocation() && !UnAddressSelectUtils.isSceneSwitch(text2)) {
                    fromSP2.setLatitude(fromSP2.getGeohashLat());
                    fromSP2.setLongitude(fromSP2.getGeohashLng());
                    fromSP2.setAddressDetail("");
                    fromSP2.setWhere("");
                    if (OKLog.D) {
                        OKLog.d(TAG, "4.获取全局地址缓存 返回模糊定位 login ADDRESS_GLOBAL_ALL = " + fromSP2);
                    }
                }
                checkDefaultAddr(fromSP2);
                return fromSP2;
            }
        } else if (fromSP2 != null) {
            if (OKLog.D) {
                OKLog.d(TAG, "4.获取全局地址缓存 返回模糊定位 not login isLocation = " + fromSP2.isLocation() + " ，sceneId ： " + text2 + " ，isSceneSwitch ： " + UnAddressSelectUtils.isSceneSwitch(text2));
            }
            if (fromSP2.isLocation() && !UnAddressSelectUtils.isSceneSwitch(text2)) {
                fromSP2.setLatitude(fromSP2.getGeohashLat());
                fromSP2.setLongitude(fromSP2.getGeohashLng());
                fromSP2.setAddressDetail("");
                fromSP2.setWhere("");
                if (OKLog.D) {
                    OKLog.d(TAG, "4.获取全局地址缓存 返回模糊定位 not login ADDRESS_GLOBAL_ALL = " + fromSP2);
                }
            }
            checkDefaultAddr(fromSP2);
            return fromSP2;
        }
        return getOldAddress();
    }

    public static boolean isAddressChanged() {
        try {
            String strAddrCacheType = AddrSwitcher.addrCacheType();
            if (!"2".equals(strAddrCacheType) && !"3".equals(strAddrCacheType)) {
                return sharedPreferences.getBoolean(ADDRESS_CHANGE, false);
            }
            return AddressGlobalCacheHelper.isAddressChanged();
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
            return false;
        }
    }

    public static boolean isContainCurrentSelectedAddress(UserAddress userAddress, List<UserAddress> list) {
        if (userAddress != null && list != null && list.size() > 0) {
            for (UserAddress userAddress2 : list) {
                long value = userAddress.f36423id;
                if (value != 0 && userAddress2.f36423id == value) {
                    return true;
                }
                if (value != 0 && matchCurrentUserAddress(userAddress2, userAddress)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isForeignOverSea(int index) {
        return index == 53283;
    }

    public static boolean isGangAoTai(int index) {
        return index == 52993 || index == 32;
    }

    public static boolean isLocalDefaultAddr(AddressGlobal addressGlobal) {
        return addressGlobal.getIsDefault().booleanValue() && "116.482276_39.944093".equals(addressGlobal.getLongLat());
    }

    private static boolean isValidAddr(AddressGlobal addressGlobal) {
        if (AddrSwitcher.isJudgeAddressValidity() && TextUtils.equals(addressGlobal.getFourLevelAddress(), "1_0_0_0")) {
            return false;
        }
        if (!TextUtils.equals(JDMobileConfig.getInstance().getConfig("unification", "checkAddrLatLng", "enable", "1"), "1")) {
            return true;
        }
        try {
            String longitude = addressGlobal.getLongitude();
            String latitude = addressGlobal.getLatitude();
            if (!TextUtils.isEmpty(longitude) && !longitude.matches("^([-+]?((1[0-7]?\\d(\\.\\d+)?)|([1-9]?\\d(\\.\\d+)?)|180(\\.0+)?))$")) {
                com.jingdong.jdsdk.utils.LazyLoader.c("invalid longitude", addressGlobal);
                return false;
            }
            if (TextUtils.isEmpty(latitude) || latitude.matches("^([-+]?([1-8]?\\d(\\.\\d+)?|90(\\.0+)?))$")) {
                return true;
            }
            com.jingdong.jdsdk.utils.LazyLoader.c("invalid latitude", addressGlobal);
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$appInit$0() {
        com.jingdong.jdsdk.utils.EncryptHelper.b(JdSdk.getInstance().getApplication(), EVENT_ID_USE_DEFAULT_ADDR, "", "", "", "", "", null);
    }

    private static void languageChangeEventObserverInit() {
        if (languageChangeEventObserver == null) {
            languageChangeEventObserver = new LanguageChangeEventObserver();
        }
    }

    public static boolean matchCurrentUserAddress(UserAddress userAddress, UserAddress userAddress2) {
        if (userAddress == null || userAddress2 == null) {
            return false;
        }
        String name = userAddress2.getName();
        String where = userAddress2.getWhere();
        String mobile = userAddress2.getMobile();
        String name2 = userAddress.getName();
        String where2 = userAddress.getWhere();
        String mobile2 = userAddress.getMobile();
        return (TextUtils.isEmpty(name) || TextUtils.isEmpty(where) || TextUtils.isEmpty(mobile) || TextUtils.isEmpty(name2) || TextUtils.isEmpty(where2) || TextUtils.isEmpty(mobile2) || !TextUtils.equals(name.trim(), name2.trim()) || !TextUtils.equals(where.trim(), where2.trim()) || !TextUtils.equals(mobile.trim(), mobile2.trim())) ? false : true;
    }

    public static void onAddressChanged() {
        addrChangeStatus.set(true);
        String strAddrCacheType = AddrSwitcher.addrCacheType();
        if ("2".equals(strAddrCacheType) || "3".equals(strAddrCacheType)) {
            AddressGlobalCacheHelper.setAddressChanged(true);
        }
        if ("1".equals(strAddrCacheType) || "3".equals(strAddrCacheType)) {
            sharedPreferences.edit().putBoolean(ADDRESS_CHANGE, true).apply();
        }
    }

    public static void requestDefUserAddr(int index) {
        if (5 == index) {
            AddressNetUpdateUtil.requestDefUserAddr(index);
        }
    }

    public static void updateAddressByAll(AddressGlobal addressGlobal) {
        AddressGlobal addressGlobalByAll = getAddressGlobalByAll();
        if (addressGlobalByAll == null) {
            addressGlobalByAll = new AddressGlobal();
        }
        updateAddressGlobal(AddressGlobal.cloneAddressGlobal(addressGlobal, addressGlobalByAll), System.currentTimeMillis(), null, true, 2);
    }

    public static boolean updateAddressGlobal(AddressGlobal addressGlobal) {
        if (addressGlobal != null) {
            addressGlobal.setAddressNotUserChecked(Boolean.FALSE);
        }
        return updateAddressGlobal(addressGlobal, System.currentTimeMillis(), null, true, 1);
    }

    static boolean updateAddressGlobalFromValidate(AddressGlobal addressGlobal, int index) {
        boolean zSaveToSP;
        if (addressGlobal == null || !isValidAddr(addressGlobal)) {
            return false;
        }
        String strAddrCacheType = AddrSwitcher.addrCacheType();
        if (addressGlobal.getIsUserAddress().booleanValue() && !TextUtils.isEmpty(LoginUserBase.getLoginUserName())) {
            String globalUserKeyMD5 = getGlobalUserKeyMD5();
            if ("2".equals(strAddrCacheType)) {
                zSaveToSP = AddressGlobalCacheHelper.saveToMMKV(globalUserKeyMD5, addressGlobal, addressGlobal.getTimeStamp());
            } else if ("3".equals(strAddrCacheType)) {
                zSaveToSP = AddressGlobalCacheHelper.saveToMMKV(globalUserKeyMD5, addressGlobal, addressGlobal.getTimeStamp());
                AddressGlobalCacheHelper.saveToSP(sharedPreferences, globalUserKeyMD5, addressGlobal, addressGlobal.getTimeStamp());
            } else {
                zSaveToSP = AddressGlobalCacheHelper.saveToSP(sharedPreferences, globalUserKeyMD5, addressGlobal, addressGlobal.getTimeStamp());
            }
        } else if ("2".equals(strAddrCacheType)) {
            zSaveToSP = AddressGlobalCacheHelper.saveToMMKV(ADDRESS_GLOBAL_ALL, addressGlobal, addressGlobal.getTimeStamp());
        } else if ("3".equals(strAddrCacheType)) {
            zSaveToSP = AddressGlobalCacheHelper.saveToMMKV(ADDRESS_GLOBAL_ALL, addressGlobal, addressGlobal.getTimeStamp());
            AddressGlobalCacheHelper.saveToSP(sharedPreferences, ADDRESS_GLOBAL_ALL, addressGlobal, addressGlobal.getTimeStamp());
        } else {
            zSaveToSP = AddressGlobalCacheHelper.saveToSP(sharedPreferences, ADDRESS_GLOBAL_ALL, addressGlobal, addressGlobal.getTimeStamp());
        }
        onAddressChanged(addressGlobal, index, zSaveToSP);
        if (OKLog.D) {
            OKLog.i(TAG, "1.更新补全之后的全局地址缓存 ：" + JDJSON.toJSONString(addressGlobal));
        }
        return zSaveToSP;
    }

    public static boolean updateAddressGlobalNotUserChecked(AddressGlobal addressGlobal, boolean flag) {
        if (addressGlobal != null) {
            addressGlobal.setAddressNotUserChecked(Boolean.valueOf(flag));
        }
        return updateAddressGlobal(addressGlobal, System.currentTimeMillis(), null, false, 1);
    }

    public static boolean updateDefUserAddr(UnWebAddrInfo unWebAddrInfo, String text2, int index) {
        if (unWebAddrInfo == null || TextUtils.isEmpty(text2)) {
            return false;
        }
        AddressGlobal addressGlobalUnWebAddrInfoToAddressGlobal = UnAddressSelectUtils.unWebAddrInfoToAddressGlobal(unWebAddrInfo);
        addressGlobalUnWebAddrInfoToAddressGlobal.setIsUserAddress(Boolean.TRUE);
        addressGlobalUnWebAddrInfoToAddressGlobal.setAddressNotUserChecked(Boolean.FALSE);
        if (OKLog.D) {
            OKLog.d(TAG, " 首页更新地址");
        }
        return updateAddressGlobal(addressGlobalUnWebAddrInfoToAddressGlobal, System.currentTimeMillis(), null, false, 4);
    }

    public static String decodeValue(JSONObject json2, String text2) {
        return (json2 == null || TextUtils.isEmpty(text2)) ? "" : decodeValue(json2.optString(text2));
    }

    public static AddressGlobal getAddressGlobal(String text2) {
        return getAddressGlobal(text2, AddrSwitcher.useObtainAddrOptimize());
    }

    @Nullable
    public static UnWebAddrInfo getUnWebAddrInfo(String text2, boolean flag, String text22) {
        if (TextUtils.isEmpty(text2)) {
            return null;
        }
        return getUnWebAddrInfo(JDJSON.parseObject(text2), flag, text22);
    }

    private static void onAddressChanged(AddressGlobal addressGlobal, int index, boolean flag) {
        LoginEventObserver loginEventObserver2;
        if (flag) {
            addrChangeStatus.set(true);
            String strAddrCacheType = AddrSwitcher.addrCacheType();
            if ("2".equals(strAddrCacheType) || "3".equals(strAddrCacheType)) {
                AddressGlobalCacheHelper.setAddressChanged(true);
            }
            if ("1".equals(strAddrCacheType) || "3".equals(strAddrCacheType)) {
                sharedPreferences.edit().putBoolean(ADDRESS_CHANGE, true).apply();
            }
            JdOverSeasCtrl.getInstance().onGlobalAddressChanged();
            ensureLoginEventObserver();
            if (index == 3) {
                LoginEventObserver loginEventObserver3 = loginEventObserver;
                if (loginEventObserver3 != null) {
                    loginEventObserver3.requestStatus = flag;
                }
                if (OKLog.D) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    OKLog.d(TAG, " UPDATE_TYPE_REMOTE_LOGIN  complete time:" + jCurrentTimeMillis + "  cost::" + (jCurrentTimeMillis - loginEventObserver.receivePreLoginEventTime) + "  hasCompleteBetweenTwoEvent:" + loginEventObserver.hasCompleteBetweenTwoEvent);
                }
            } else if (index == 4 && (loginEventObserver2 = loginEventObserver) != null) {
                loginEventObserver2.requestStatus = flag;
            }
            EventBus.getDefault().post(new AddressChangeEvent());
            if (OKLog.D) {
                OKLog.d(TAG, "onAddressChanged event！！！ updateType:" + getUpdateAddrMsg(index));
            }
            if (index != 7 && index != 2) {
                AddressNetUpdateUtil.updateAoi(addressGlobal);
            }
            AddrCacheMtaHelper.updateAddressMta(addressGlobal, flag, index);
        }
    }

    static boolean updateAddressGlobal(AddressGlobal addressGlobal, long value, OnShortAddressListener onShortAddressListener, boolean flag, int index) {
        boolean zSaveToSP;
        boolean zSaveToSP2;
        if (addressGlobal == null) {
            return false;
        }
        if (addressGlobal.getIsDefault().booleanValue()) {
            if (OKLog.D) {
                OKLog.i(TAG, "写入失败，兜底地址不能写入");
            }
            return false;
        }
        if (!isValidAddr(addressGlobal)) {
            return false;
        }
        addressGlobal.isForeignOverSea = isForeignOverSea(addressGlobal.getIdProvince());
        addressGlobal.isGangAoTai = isGangAoTai(addressGlobal.getIdProvince());
        String loginUserName = LoginUserBase.getLoginUserName();
        if (OKLog.D) {
            OKLog.i(TAG, "1.更新全局地址缓存 ADDRESS_GLOBAL_USER = " + loginUserName + "  updateType:" + getUpdateAddrMsg(index) + "   " + JDJSON.toJSONString(addressGlobal));
        }
        if (!addressGlobal.getIsUserAddress().booleanValue() || TextUtils.isEmpty(loginUserName)) {
            addressGlobal.setIsUserAddress(Boolean.FALSE);
            String strAddrCacheType = AddrSwitcher.addrCacheType();
            if ("2".equals(strAddrCacheType)) {
                zSaveToSP = AddressGlobalCacheHelper.saveToMMKV(ADDRESS_GLOBAL_ALL, addressGlobal, value);
            } else if ("3".equals(strAddrCacheType)) {
                zSaveToSP = AddressGlobalCacheHelper.saveToMMKV(ADDRESS_GLOBAL_ALL, addressGlobal, value);
                AddressGlobalCacheHelper.saveToSP(sharedPreferences, ADDRESS_GLOBAL_ALL, addressGlobal, value);
            } else {
                zSaveToSP = AddressGlobalCacheHelper.saveToSP(sharedPreferences, ADDRESS_GLOBAL_ALL, addressGlobal, value);
            }
            zSaveToSP2 = zSaveToSP;
            onAddressChanged(addressGlobal, index, zSaveToSP2);
        } else {
            addressGlobal.setAddressTitle("");
            if (flag) {
                addressGlobal.setSubAddressDetail("");
            }
            addressGlobal.setAddressType(2);
            String globalUserKeyMD5 = getGlobalUserKeyMD5();
            String strAddrCacheType2 = AddrSwitcher.addrCacheType();
            if ("2".equals(strAddrCacheType2)) {
                zSaveToSP2 = AddressGlobalCacheHelper.saveToMMKV(globalUserKeyMD5, addressGlobal, value);
            } else if ("3".equals(strAddrCacheType2)) {
                boolean zSaveToMMKV = AddressGlobalCacheHelper.saveToMMKV(globalUserKeyMD5, addressGlobal, value);
                AddressGlobalCacheHelper.saveToSP(sharedPreferences, globalUserKeyMD5, addressGlobal, value);
                zSaveToSP2 = zSaveToMMKV;
            } else {
                zSaveToSP2 = AddressGlobalCacheHelper.saveToSP(sharedPreferences, globalUserKeyMD5, addressGlobal, value);
            }
            onAddressChanged(addressGlobal, index, zSaveToSP2);
            if (onShortAddressListener != null) {
                onShortAddressListener.shortAddress(addressGlobal);
            }
        }
        addressGlobal.setTimeStamp(value);
        AddressNetUpdateUtil.updateAddressWithNet(addressGlobal, index, false);
        return zSaveToSP2;
    }

    private static AddressGlobal getAddressGlobal(String text2, boolean flag) {
        if (!flag) {
            return innerGetAddressGlobal(text2);
        }
        if (addrChangeStatus.get()) {
            sAddressGlobalCache = innerGetAddressGlobal(text2);
            addrChangeStatus.set(false);
        }
        AddressGlobal addressGlobal = sAddressGlobalCache;
        if (addressGlobal != null && addressGlobal.getIsDefault().booleanValue()) {
            AddressGlobal lBSAddresss = getLBSAddresss(text2);
            if (lBSAddresss != null) {
                sAddressGlobalCache = lBSAddresss;
            } else if (hasReportDefault.compareAndSet(false, true)) {
                AddrCacheMtaHelper.updateAddressMta(sAddressGlobalCache, true, 8);
            }
        }
        checkDefaultAddr(sAddressGlobalCache);
        return sAddressGlobalCache;
    }

    public static boolean updateAddressGlobal(AddressGlobal addressGlobal, OnShortAddressListener onShortAddressListener) {
        if (addressGlobal != null) {
            addressGlobal.setAddressNotUserChecked(Boolean.FALSE);
        }
        return updateAddressGlobal(addressGlobal, System.currentTimeMillis(), onShortAddressListener, true, 1);
    }

    public static boolean updateAddressGlobal(AddressGlobal addressGlobal, boolean flag) {
        if (addressGlobal != null) {
            addressGlobal.setAddressNotUserChecked(Boolean.FALSE);
        }
        return updateAddressGlobal(addressGlobal, System.currentTimeMillis(), null, flag, 1);
    }
}
