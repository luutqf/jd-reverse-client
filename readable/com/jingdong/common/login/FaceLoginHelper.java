package com.jingdong.common.login;

import android.app.Activity;
import com.jingdong.common.BaseActivity;
import jd.wjlogin_sdk.common.listener.OnCommonCallback;

/**
 * 人脸登录辅助（原混淆类 {@code com.jingdong.common.login.FaceLoginHelper}，40 行）。
 *
 * <p><b>说明</b>：本类在 16.2.0 中**全部方法已废弃（空实现）**，
 * 人脸登录实际实现位于 H5/独立模块（通过 {@link DialogLoginUtil} 或登录页跳转）。
 *
 * <p>历史接口：
 * <ul>
 *   <li>{@link #isShowEgg()}：是否展示彩蛋；</li>
 *   <li>{@link #isShowFaceLogin(String)}：是否展示人脸登录；</li>
 *   <li>{@link #isTheSameAccountWithOld()}：是否与旧账号相同；</li>
 *   <li>{@link #jumpEgg}：跳彩蛋页；</li>
 *   <li>{@link #jumpFaceLogin}：跳人脸登录（多个重载，带 OnCommonCallback 回调）。</li>
 * </ul>
 */
@Deprecated
public class FaceLoginHelper {

    /** 是否展示彩蛋（已废弃，恒 false）。 */
    @Deprecated
    public static boolean isShowEgg() {
        return false;
    }

    /** 是否展示人脸登录（已废弃，恒 false）。 */
    @Deprecated
    public static boolean isShowFaceLogin(String pin) {
        return false;
    }

    /** 是否与旧账号相同（已废弃，恒 false）。 */
    @Deprecated
    public static boolean isTheSameAccountWithOld() {
        return false;
    }

    /** 跳彩蛋页（已废弃，空实现）。 */
    @Deprecated
    public static void jumpEgg(BaseActivity activity, String param1, String param2,
                               String param3) {
    }

    /** 跳人脸登录（已废弃，空实现）。 */
    @Deprecated
    public static void jumpFaceLogin(Activity activity, String param1, String param2,
                                     String param3, String param4, int requestCode,
                                     OnCommonCallback callback) {
    }

    /** 跳人脸登录（已废弃，空实现）。 */
    @Deprecated
    public static void jumpFaceLogin(Activity activity, String param1, String param2,
                                     String param3, String param4, String param5,
                                     int requestCode, OnCommonCallback callback) {
    }

    /** 跳人脸登录（已废弃，空实现）。 */
    @Deprecated
    public static void jumpFaceLogin(Activity activity, String param1, String param2,
                                     String param3, String param4, String param5,
                                     int requestCode, OnCommonCallback callback,
                                     boolean flag, OnCommonCallback callback2) {
    }
}
