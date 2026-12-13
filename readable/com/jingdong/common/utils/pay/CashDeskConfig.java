package com.jingdong.common.utils.pay;

import android.graphics.Color;
import android.text.TextUtils;

/**
 * 逆向注释：`com/jingdong/common/utils/pay/CashDeskConfig.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CLOSE_TYPE_1`、`CLOSE_TYPE_2`、`CLOSE_TYPE_3`、`DIALOG_SWITCH`、`SOURCE_BANLANCE`、`SOURCE_CART`、`SOURCE_NOMAL`、`SOURCE_PRODUCTDETAIL`、`closeType`、`colorType`、`containerType`、`finishBtn`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>parseStr2Color</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getColorType</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDialogSwitch</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setDialogSwitch</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CashDeskConfig {
    public static final String CLOSE_TYPE_1 = "1";
    public static final String CLOSE_TYPE_2 = "2";
    public static final String CLOSE_TYPE_3 = "3";
    public static final int DIALOG_SWITCH = 1;
    public static final String SOURCE_BANLANCE = "banlance";
    public static final String SOURCE_CART = "cart";
    public static final String SOURCE_NOMAL = "nomal";
    public static final String SOURCE_PRODUCTDETAIL = "productdetail";
    public String closeType;
    public String colorType;
    public String containerType;
    private int dialogSwitch;
    public String finishBtn;
    public String finishUrl;
    public String leftBtn;
    public String rightBtn;
    public String rightBtnUrl;
    public String title;
    public String source = "";
    public String sourceType = "";
    public String leaveto = "";
    public int parseColor = -1;
    public String orderId = "";

    public CashDeskConfig() {
    }

    public static int parseStr2Color(String text2) {
        if (!TextUtils.isEmpty(text2)) {
            try {
                return Color.parseColor(text2);
            } catch (Exception unused) {
            }
        }
        return -1;
    }

    public int getColorType() {
        if (this.parseColor == -1 && !TextUtils.isEmpty(this.colorType)) {
            this.parseColor = parseStr2Color(this.colorType);
        }
        return this.parseColor;
    }

    public int getDialogSwitch() {
        return this.dialogSwitch;
    }

    public void setDialogSwitch(int index) {
        this.dialogSwitch = index;
    }

    public CashDeskConfig(int index) {
        this.dialogSwitch = index;
    }
}
