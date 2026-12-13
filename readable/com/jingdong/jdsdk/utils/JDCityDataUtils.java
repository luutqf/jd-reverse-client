package com.jingdong.jdsdk.utils;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.UnLog;
import com.jingdong.common.stickyListView.StickyHeaderData;
import com.jingdong.common.ui.address.SelectAddressItemEntity;
import com.jingdong.common.ui.address.entity.AreaBeanVO;
import com.jingdong.common.ui.address.entity.PinYinBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/JDCityDataUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（22 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>compare</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>compare</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>checkParams</code></td><td>2</td></tr>
 * <tr><td>4</td><td>private</td><td><code>checkParamsAreaCode</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>convertToPinyin</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getMultiPinYinMap</code></td><td>0</td></tr>
 * <tr><td>7</td><td>private</td><td><code>getPinYinFromMultiMap</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>insertAreaCodeHeaderToArray</code></td><td>2</td></tr>
 * <tr><td>9</td><td>private</td><td><code>insertHeaderToArray</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isLetter</code></td><td>1</td></tr>
 * <tr><td>11</td><td>private</td><td><code>listToArray</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>listToArrayEntity</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>listToArrayEntityAreaCode</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>release</code></td><td>0</td></tr>
 * <tr><td>15</td><td>private</td><td><code>sortCityArray</code></td><td>1</td></tr>
 * <tr><td>16</td><td>private</td><td><code>sortCityArrayAreaCode</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>toHanyuPinyin</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>updateData</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>updateDataAreaCode</code></td><td>2</td></tr>
 * <tr><td>20</td><td>private</td><td><code>checkParams</code></td><td>2</td></tr>
 * <tr><td>21</td><td>private</td><td><code>insertHeaderToArray</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>updateData</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDCityDataUtils {
    private static final String TAG = "JDCityDataUtils";
    private static Map<String, Boolean> letterCache;
    private static HashMap<String, String> mMultiPinYinMap;
    private static Map<String, String> pinyinCache;

    class AesCipher implements Comparator<String> {
        AesCipher() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: AesCipher, reason: merged with bridge method [inline-methods] */
        public int compare(String text2, String text22) {
            String strConvertToPinyin = JDCityDataUtils.convertToPinyin(text2);
            String strConvertToPinyin2 = JDCityDataUtils.convertToPinyin(text22);
            boolean zIsLetter = JDCityDataUtils.isLetter(strConvertToPinyin);
            boolean zIsLetter2 = JDCityDataUtils.isLetter(strConvertToPinyin2);
            if (zIsLetter && zIsLetter2) {
                return strConvertToPinyin.compareTo(strConvertToPinyin2);
            }
            if (!zIsLetter || zIsLetter2) {
                return (zIsLetter || !zIsLetter2) ? 0 : 1;
            }
            return -1;
        }
    }

    class CryptoUtils implements Comparator<AreaBeanVO> {
        CryptoUtils() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: AesCipher, reason: merged with bridge method [inline-methods] */
        public int compare(AreaBeanVO areaBeanVO, AreaBeanVO areaBeanVO2) {
            String strConvertToPinyin = JDCityDataUtils.convertToPinyin(areaBeanVO.getName());
            String strConvertToPinyin2 = JDCityDataUtils.convertToPinyin(areaBeanVO2.getName());
            boolean zIsLetter = JDCityDataUtils.isLetter(strConvertToPinyin);
            boolean zIsLetter2 = JDCityDataUtils.isLetter(strConvertToPinyin2);
            if (zIsLetter && zIsLetter2) {
                return strConvertToPinyin.compareTo(strConvertToPinyin2);
            }
            if (!zIsLetter || zIsLetter2) {
                return (zIsLetter || !zIsLetter2) ? 0 : 1;
            }
            return -1;
        }
    }

    private static boolean checkParams(SelectAddressItemEntity[] selectAddressItemEntityArr, StickyHeaderData stickyHeaderData) {
        return (selectAddressItemEntityArr == null || stickyHeaderData == null) ? false : true;
    }

    private static boolean checkParamsAreaCode(AreaBeanVO[] areaBeanVOArr, StickyHeaderData stickyHeaderData) {
        return (areaBeanVOArr == null || stickyHeaderData == null) ? false : true;
    }

    public static String convertToPinyin(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return text2;
        }
        String pinYinFromMultiMap = getPinYinFromMultiMap(text2);
        if (TextUtils.isEmpty(pinYinFromMultiMap)) {
            if (UnLog.D) {
                UnLog.d(TAG, "hanzi2 = " + text2);
            }
            return toHanyuPinyin(text2);
        }
        if (UnLog.D) {
            String text22 = TAG;
            UnLog.d(text22, "tmpPinYin = " + pinYinFromMultiMap);
            UnLog.d(text22, "hanzi1 = " + text2);
        }
        return pinYinFromMultiMap.toUpperCase();
    }

    public static void getMultiPinYinMap() {
        String config;
        if (mMultiPinYinMap == null) {
            mMultiPinYinMap = new HashMap<>();
            try {
                config = JDMobileConfig.getInstance().getConfig("unification", "addressWidgetConfig", "pinyinList");
            } catch (Exception error11) {
                error11.printStackTrace();
                config = "";
            }
            if (UnLog.D) {
                UnLog.d(TAG, "multiPinYinStr = " + config);
            }
            if (TextUtils.isEmpty(config)) {
                return;
            }
            List<PinYinBean> array = JDJSON.parseArray(config, PinYinBean.class);
            if (UnLog.D) {
                UnLog.d(TAG, "multiPinYinSize = " + array.size());
            }
            if (mMultiPinYinMap == null || array == null || array.size() <= 0) {
                return;
            }
            for (PinYinBean pinYinBean : array) {
                if (pinYinBean != null) {
                    mMultiPinYinMap.put(pinYinBean.getCharacter(), pinYinBean.getPinyin());
                }
            }
        }
    }

    private static String getPinYinFromMultiMap(String text2) {
        HashMap<String, String> map;
        return (TextUtils.isEmpty(text2) || (map = mMultiPinYinMap) == null || map.size() <= 0) ? "" : mMultiPinYinMap.get(text2);
    }

    private static AreaBeanVO[] insertAreaCodeHeaderToArray(AreaBeanVO[] areaBeanVOArr, StickyHeaderData stickyHeaderData) {
        if (!checkParamsAreaCode(areaBeanVOArr, stickyHeaderData)) {
            return areaBeanVOArr;
        }
        stickyHeaderData.release();
        ArrayList arrayList = new ArrayList();
        char cCharAt = 0;
        char c11 = 0;
        for (int index = 0; index < areaBeanVOArr.length; index++) {
            String strConvertToPinyin = convertToPinyin(areaBeanVOArr[index].getName());
            if (!TextUtils.isEmpty(strConvertToPinyin)) {
                cCharAt = strConvertToPinyin.charAt(0);
            }
            if (!isLetter(cCharAt + "")) {
                cCharAt = '#';
            }
            if (cCharAt != c11) {
                AreaBeanVO areaBeanVO = new AreaBeanVO();
                areaBeanVO.setName(cCharAt + "");
                arrayList.add(areaBeanVO);
                int size = arrayList.size() - 1;
                String text2 = cCharAt + "";
                stickyHeaderData.putStrToPos(text2, Integer.valueOf(size));
                stickyHeaderData.addHeaderPos(size);
                stickyHeaderData.addLetter(text2);
                c11 = cCharAt;
            }
            arrayList.add(areaBeanVOArr[index]);
            int size2 = arrayList.size() - 1;
            stickyHeaderData.putRealToData(size2, index);
            stickyHeaderData.putDataToReal(index, size2);
        }
        return listToArrayEntityAreaCode(arrayList);
    }

    private static SelectAddressItemEntity[] insertHeaderToArray(SelectAddressItemEntity[] selectAddressItemEntityArr, StickyHeaderData stickyHeaderData) {
        if (!checkParams(selectAddressItemEntityArr, stickyHeaderData)) {
            return selectAddressItemEntityArr;
        }
        stickyHeaderData.release();
        ArrayList arrayList = new ArrayList();
        char cCharAt = 0;
        char c11 = 0;
        for (int index = 0; index < selectAddressItemEntityArr.length; index++) {
            String strConvertToPinyin = convertToPinyin(selectAddressItemEntityArr[index].content);
            if (!TextUtils.isEmpty(strConvertToPinyin)) {
                cCharAt = strConvertToPinyin.charAt(0);
            }
            if (!isLetter(cCharAt + "")) {
                cCharAt = '#';
            }
            if (cCharAt != c11) {
                SelectAddressItemEntity selectAddressItemEntity = new SelectAddressItemEntity();
                selectAddressItemEntity.content = cCharAt + "";
                arrayList.add(selectAddressItemEntity);
                int size = arrayList.size() - 1;
                String text2 = cCharAt + "";
                stickyHeaderData.putStrToPos(text2, Integer.valueOf(size));
                stickyHeaderData.addHeaderPos(size);
                stickyHeaderData.addLetter(text2);
                c11 = cCharAt;
            }
            arrayList.add(selectAddressItemEntityArr[index]);
            int size2 = arrayList.size() - 1;
            stickyHeaderData.putRealToData(size2, index);
            stickyHeaderData.putDataToReal(index, size2);
        }
        return listToArrayEntity(arrayList);
    }

    public static boolean isLetter(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        if (letterCache == null) {
            letterCache = new HashMap();
        }
        Boolean bool = letterCache.get(text2);
        if (bool == null) {
            bool = Boolean.TRUE;
            letterCache.put(text2, bool);
        }
        return bool.booleanValue();
    }

    private static String[] listToArray(List<String> list) {
        String[] strArr = new String[1];
        if (list != null && !list.isEmpty()) {
            strArr = new String[list.size()];
            for (int index = 0; index < list.size(); index++) {
                strArr[index] = list.get(index);
            }
        }
        return strArr;
    }

    private static SelectAddressItemEntity[] listToArrayEntity(List<SelectAddressItemEntity> list) {
        SelectAddressItemEntity[] selectAddressItemEntityArr = new SelectAddressItemEntity[1];
        if (list != null && !list.isEmpty()) {
            selectAddressItemEntityArr = new SelectAddressItemEntity[list.size()];
            for (int index = 0; index < list.size(); index++) {
                selectAddressItemEntityArr[index] = list.get(index);
            }
        }
        return selectAddressItemEntityArr;
    }

    private static AreaBeanVO[] listToArrayEntityAreaCode(List<AreaBeanVO> list) {
        AreaBeanVO[] areaBeanVOArr = new AreaBeanVO[1];
        if (list != null && !list.isEmpty()) {
            areaBeanVOArr = new AreaBeanVO[list.size()];
            for (int index = 0; index < list.size(); index++) {
                areaBeanVOArr[index] = list.get(index);
            }
        }
        return areaBeanVOArr;
    }

    public static void release() {
        Map<String, String> map = pinyinCache;
        if (map != null) {
            map.clear();
            pinyinCache = null;
        }
        Map<String, Boolean> map2 = letterCache;
        if (map2 != null) {
            map2.clear();
            letterCache = null;
        }
        HashMap<String, String> map3 = mMultiPinYinMap;
        if (map3 != null) {
            map3.clear();
            mMultiPinYinMap = null;
        }
    }

    private static void sortCityArray(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        Arrays.sort(strArr, new AesCipher());
    }

    private static void sortCityArrayAreaCode(AreaBeanVO[] areaBeanVOArr) {
        if (areaBeanVOArr == null || areaBeanVOArr.length == 0) {
            return;
        }
        Arrays.sort(areaBeanVOArr, new CryptoUtils());
    }

    public static String toHanyuPinyin(String text2) {
        try {
            char[] charArray = text2.trim().toCharArray();
            if (charArray == null || charArray.length <= 0) {
                return "";
            }
            LazyLoader.b("toHanyuPinyin");
            return o3.a.d(charArray[0]).toUpperCase();
        } catch (Exception error11) {
            error11.printStackTrace();
            return "";
        }
    }

    public static SelectAddressItemEntity[] updateData(SelectAddressItemEntity[] selectAddressItemEntityArr, StickyHeaderData stickyHeaderData) {
        return insertHeaderToArray(selectAddressItemEntityArr, stickyHeaderData);
    }

    public static AreaBeanVO[] updateDataAreaCode(AreaBeanVO[] areaBeanVOArr, StickyHeaderData stickyHeaderData) {
        sortCityArrayAreaCode(areaBeanVOArr);
        return insertAreaCodeHeaderToArray(areaBeanVOArr, stickyHeaderData);
    }

    private static boolean checkParams(String[] strArr, StickyHeaderData stickyHeaderData) {
        return (strArr == null || stickyHeaderData == null) ? false : true;
    }

    private static String[] insertHeaderToArray(String[] strArr, StickyHeaderData stickyHeaderData) {
        if (!checkParams(strArr, stickyHeaderData)) {
            return strArr;
        }
        stickyHeaderData.release();
        ArrayList arrayList = new ArrayList();
        char cCharAt = 0;
        char c11 = 0;
        for (int index = 0; index < strArr.length; index++) {
            String text2 = strArr[index];
            String strConvertToPinyin = convertToPinyin(text2);
            if (!TextUtils.isEmpty(strConvertToPinyin)) {
                cCharAt = strConvertToPinyin.charAt(0);
            }
            if (!isLetter(cCharAt + "")) {
                cCharAt = '#';
            }
            if (cCharAt != c11) {
                arrayList.add(cCharAt + "");
                int size = arrayList.size() - 1;
                String text22 = cCharAt + "";
                stickyHeaderData.putStrToPos(text22, Integer.valueOf(size));
                stickyHeaderData.addHeaderPos(size);
                stickyHeaderData.addLetter(text22);
                c11 = cCharAt;
            }
            arrayList.add(text2);
            int size2 = arrayList.size() - 1;
            stickyHeaderData.putRealToData(size2, index);
            stickyHeaderData.putDataToReal(index, size2);
        }
        return listToArray(arrayList);
    }

    public static String[] updateData(String[] strArr, StickyHeaderData stickyHeaderData) {
        return insertHeaderToArray(strArr, stickyHeaderData);
    }
}
