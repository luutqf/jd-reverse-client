package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.common.entity.DesCommonUtils;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.corelib.utils.Log;

/**
 * 逆向注释：`com/jingdong/common/utils/FirstCommentUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getDesKey</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isFirstComment</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>putFirstCommentFlag</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FirstCommentUtils {
    private static final String IS_FIRST_COMMENT_FLAG = "true";
    private static final String KEY_FIRST_COMMENT_USER_TAG = "personal_first_comment_user_";
    private static final String NOT_FIRST_COMMENT_FLAG = "false";
    private static final String TAG = "FirstCommentUtils";

    private static String getDesKey(String text2) throws Exception {
        return KEY_FIRST_COMMENT_USER_TAG + DesCommonUtils.encryptThreeDESECB(text2, DesCommonUtils.KEY_CART_SHARE);
    }

    public static boolean isFirstComment() {
        String userPin = LoginUserBase.getUserPin();
        if (TextUtils.isEmpty(userPin)) {
            return false;
        }
        try {
            String string = CommonBase.getJdSharedPreferences().getString(getDesKey(userPin), null);
            if (TextUtils.isEmpty(string)) {
                return false;
            }
            int iHashCode = string.hashCode();
            if (iHashCode != 3569038) {
                if (iHashCode == 97196323) {
                    string.equals("false");
                }
            } else if (string.equals("true")) {
                return true;
            }
            return false;
        } catch (Exception error11) {
            if (Log.D) {
                Log.d(TAG, "isFirstComment: exception: " + error11.getLocalizedMessage());
            }
            return false;
        }
    }

    public static void putFirstCommentFlag(boolean flag) {
        String userPin = LoginUserBase.getUserPin();
        if (TextUtils.isEmpty(userPin)) {
            return;
        }
        try {
            CommonBase.getJdSharedPreferences().edit().putString(getDesKey(userPin), flag ? "true" : "false").apply();
        } catch (Exception error11) {
            if (Log.D) {
                Log.d(TAG, "putFirstCommentFlag exception: " + error11.getLocalizedMessage());
            }
        }
    }
}
