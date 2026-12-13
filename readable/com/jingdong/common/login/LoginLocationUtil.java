package com.jingdong.common.login;

import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.lbs.jdlocation.JDLocationCache;
import com.jingdong.common.lbs.jdlocation.JDLocationCacheOption;

/**
 * 登录定位工具（原混淆类 {@code com.jingdong.common.login.LoginLocationUtil}，26 行）。
 *
 * <p>读取 JDLocation 缓存（businessId `26ba26b59fcf391fb4c9868d9c6a25df`），
 * 供登录页/国家码判断使用。
 *
 * <p>缓存选项单例复用（{@link #cacheOption}）。
 */
public class LoginLocationUtil {

    /** 定位业务 ID。 */
    private static final String BUSSINESS_ID = "26ba26b59fcf391fb4c9868d9c6a25df";

    /** 缓存选项单例。 */
    private static JDLocationCacheOption cacheOption;

    /** 取缓存定位（原方法 getCacheLocation）。 */
    public static JDLocation getCacheLocation() {
        return JDLocationCache.getInstance().getLocation(getCacheOption());
    }

    /** 构建/复用缓存选项（原方法 getCacheOption）。 */
    private static JDLocationCacheOption getCacheOption() {
        if (cacheOption != null) {
            return cacheOption;
        }
        JDLocationCacheOption option = new JDLocationCacheOption();
        cacheOption = option;
        option.setBusinessId(BUSSINESS_ID);
        return cacheOption;
    }
}
