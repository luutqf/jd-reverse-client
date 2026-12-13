package com.jingdong.common.utils.inter;



/**
 * 逆向注释：`com/jingdong/common/utils/inter/JDInterConstant.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ACTION_SWITCH_BETWEEN_CN_AND_INTER_SITE`、`KEY_IS_IN_INTER_SITE`、`KEY_IS_OFFSHORE`、`KEY_IS_OFFSHORE_REMINDED`、`KEY_LAST_CHOICE`、`KEY_LAST_SITE_URL`、`TAG_INTER`、`INLAND`、`OFFSHORE`、`GOTO_INTER_SITE`、`STAY_CN_SITE`、`ERROR`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDInterConstant {
    public static final String ACTION_SWITCH_BETWEEN_CN_AND_INTER_SITE = "com.jingdong.inter.switchCnInterSite";
    public static final String KEY_IS_IN_INTER_SITE = "is_in_inter_site";
    public static final String KEY_IS_OFFSHORE = "key_is_offshore";
    public static final String KEY_IS_OFFSHORE_REMINDED = "key_is_offshore_reminded";
    public static final String KEY_LAST_CHOICE = "key_last_choice";
    public static final String KEY_LAST_SITE_URL = "key_last_site_url";
    public static final String TAG_INTER = "Inter_";

    public static final class AreaStat {
        public static final int INLAND = 0;
        public static final int OFFSHORE = 1;
    }

    public static final class LastChoice {
        public static final int GOTO_INTER_SITE = 2;
        public static final int STAY_CN_SITE = 1;
    }

    public static final class Tip {
        public static final String ERROR = "内容获取失败，请稍后再试";
    }
}
