package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.lib.lightlog.Logger;

/**
 * 逆向注释：`com/jingdong/common/utils/MobileConfigWrapper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getBooleanSwitchValue</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getDoubleSwitchValue</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getIntSwitchValue</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getJsonArray</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getStringValue</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MobileConfigWrapper {
    private String config;
    private Logger logger;
    private String space;

    public MobileConfigWrapper(String text2, String text22, Logger logger) {
        this.space = text2;
        this.config = text22;
        this.logger = logger;
    }

    public boolean getBooleanSwitchValue(String text2, String text22) {
        String config = JDMobileConfig.getInstance().getConfig(this.space, this.config, text2, text22);
        this.logger.fd("getBooleanSwitchValue %s : %s", text2, config);
        return "1".equals(config);
    }

    public double getDoubleSwitchValue(String text2, double d11) {
        try {
            String config = JDMobileConfig.getInstance().getConfig(this.space, this.config, text2, String.valueOf(d11));
            this.logger.fd("getDoubleSwitchValue %s : %s", text2, config);
            return Double.parseDouble(config);
        } catch (Throwable error2) {
            this.logger.e("getDoubleSwitchValue  error ", error2);
            return d11;
        }
    }

    public int getIntSwitchValue(String text2, int index) {
        try {
            String config = JDMobileConfig.getInstance().getConfig(this.space, this.config, text2, String.valueOf(index));
            this.logger.fd("getIntSwitchValue %s : %s", text2, config);
            return Integer.parseInt(config);
        } catch (Throwable error2) {
            this.logger.e("getIntSwitchValue  error ", error2);
            return index;
        }
    }

    public JDJSONArray getJsonArray(String text2) {
        try {
            String stringValue = getStringValue(text2, "");
            if (!TextUtils.isEmpty(stringValue) && stringValue.startsWith(TNConstants.LEFT_SQUARE_BRACKET) && stringValue.endsWith("]")) {
                return JDJSON.parseArray(stringValue);
            }
            return new JDJSONArray();
        } catch (Exception error11) {
            this.logger.e("getJsonArray  error ", error11);
            return new JDJSONArray();
        }
    }

    public String getStringValue(String text2, String text22) {
        String config = JDMobileConfig.getInstance().getConfig(this.space, this.config, text2, text22);
        this.logger.fd("getStringValue - " + text2 + "： " + config, new Object[0]);
        return config;
    }
}
