package com.jingdong.common.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.ui.address.entity.PickUpSiteBean;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/PickUpSiteUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getGlobalUserKeyMD5</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getPickUpSite</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>updatePickUpSite</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PickUpSiteUtil {
    private static final String PICK_UP_SITEL_TAG = "Site_";
    private static final String PICK_UP_SITE_ALL = "PickUpSiteAll";
    private static final String TAG = "PickUpSiteUtil";
    private static SharedPreferences sharedPreferences = CommonBase.getJdSharedPreferences();

    private static String getGlobalUserKeyMD5() {
        String loginUserName = LoginUserBase.getLoginUserName();
        String strMd5 = "";
        if (!TextUtils.isEmpty(loginUserName)) {
            try {
                strMd5 = Md5Encrypt.md5(loginUserName);
            } catch (Exception unused) {
            }
        }
        return PICK_UP_SITEL_TAG + strMd5;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static PickUpSiteBean getPickUpSite() {
        String string;
        String string2;
        PickUpSiteBean pickUpSiteBean;
        PickUpSiteBean pickUpSiteBean2;
        String globalUserKeyMD5 = getGlobalUserKeyMD5();
        try {
            string = sharedPreferences.getString(globalUserKeyMD5, "");
            try {
                string2 = sharedPreferences.getString(PICK_UP_SITE_ALL, "");
                try {
                    if (OKLog.D) {
                        OKLog.d(TAG, "1.获取全局地址缓存 PICK_UP_SITE_USER " + globalUserKeyMD5 + " = " + string);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("2.获取全局地址缓存 PICK_UP_SITE_ALL = ");
                        sb2.append(string2);
                        OKLog.d(TAG, sb2.toString());
                    }
                } catch (Exception error11) {
                    error = error11;
                    OKLog.e(TAG, error);
                }
            } catch (Exception error12) {
                error = error12;
                string2 = null;
                OKLog.e(TAG, error);
                if (TextUtils.isEmpty(string)) {
                    pickUpSiteBean = null;
                } else {
                    try {
                        pickUpSiteBean = (PickUpSiteBean) JDJSON.parseObject(string, PickUpSiteBean.class);
                    } catch (Exception error13) {
                        OKLog.e(TAG, error13);
                        pickUpSiteBean = null;
                    }
                }
                if (TextUtils.isEmpty(string2)) {
                    pickUpSiteBean2 = null;
                } else {
                    try {
                        pickUpSiteBean2 = (PickUpSiteBean) JDJSON.parseObject(string2, PickUpSiteBean.class);
                    } catch (Exception error14) {
                        OKLog.e(TAG, error14);
                        pickUpSiteBean2 = null;
                    }
                }
                if (LoginUserBase.hasLogin()) {
                    if (pickUpSiteBean != null) {
                        return pickUpSiteBean;
                    }
                    if (pickUpSiteBean2 != null) {
                        return pickUpSiteBean2;
                    }
                } else if (pickUpSiteBean2 != null) {
                    return pickUpSiteBean2;
                }
                return null;
            }
        } catch (Exception error15) {
            error = error15;
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            pickUpSiteBean = (PickUpSiteBean) JDJSON.parseObject(string, PickUpSiteBean.class);
        } else {
            pickUpSiteBean = null;
        }
        if (TextUtils.isEmpty(string2)) {
            pickUpSiteBean2 = (PickUpSiteBean) JDJSON.parseObject(string2, PickUpSiteBean.class);
        } else {
            pickUpSiteBean2 = null;
        }
        if (LoginUserBase.hasLogin()) {
            if (pickUpSiteBean != null) {
                return pickUpSiteBean;
            }
            if (pickUpSiteBean2 != null) {
                return pickUpSiteBean2;
            }
        } else if (pickUpSiteBean2 != null) {
            return pickUpSiteBean2;
        }
        return null;
    }

    public static boolean updatePickUpSite(PickUpSiteBean pickUpSiteBean) {
        String globalUserKeyMD5;
        if (pickUpSiteBean == null) {
            return false;
        }
        String loginUserName = LoginUserBase.getLoginUserName();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (TextUtils.isEmpty(loginUserName)) {
            if (OKLog.D) {
                OKLog.d(TAG, "1.更新全局自提点 PICK_UP_SITE_ALL = PickUpSiteAll 详细内容=" + pickUpSiteBean.getSiteId() + pickUpSiteBean.getSiteName() + pickUpSiteBean.getWeight());
            }
            globalUserKeyMD5 = PICK_UP_SITE_ALL;
        } else {
            if (OKLog.D) {
                OKLog.d(TAG, "1.更新全局自提点缓存 PICK_UP_SITE_USER = " + loginUserName + " 详细内容=" + pickUpSiteBean.getSiteId() + pickUpSiteBean.getSiteName() + pickUpSiteBean.getWeight());
            }
            globalUserKeyMD5 = getGlobalUserKeyMD5();
        }
        return editorEdit.putString(globalUserKeyMD5, pickUpSiteBean.toString()).commit();
    }
}
