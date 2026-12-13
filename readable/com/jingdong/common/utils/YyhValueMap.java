package com.jingdong.common.utils;

import androidx.annotation.NonNull;
import com.google.common.primitives.SignedBytes;
import com.jd.lib.un.basewidget.R;
import com.jingdong.common.UnLog;
import jd.wjlogin_sdk.util.ReplyCode;
import kotlin.io.encoding.Base64;

/**
 * 逆向注释：`com/jingdong/common/utils/YyhValueMap.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>containsColor</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getColorResId</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class YyhValueMap {
    private static final String TAG = "YyhValueMap";

    private YyhValueMap() {
    }

    public static boolean containsColor(@NonNull String text) {
        try {
            return getColorResId(text) != -1;
        } catch (Exception error11) {
            if (UnLog.E) {
                UnLog.e(TAG, "containsColor: ", error11);
            }
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int getColorResId(@NonNull String text) {
        byte b11;
        text.hashCode();
        switch (text.hashCode()) {
            case -2099149451:
                if (!text.equals("color_primary_disabled")) {
                    b11 = -1;
                } else {
                    b11 = 0;
                }
                break;
            case -2088275170:
                if (!text.equals("color_mask_fault_toleran_dark")) {
                    b11 = -1;
                } else {
                    b11 = 1;
                }
                break;
            case -1891583328:
                if (!text.equals("color_primary_light_pressed")) {
                    b11 = -1;
                } else {
                    b11 = 2;
                }
                break;
            case -1872244581:
                if (!text.equals("color_background_overlay")) {
                    b11 = -1;
                } else {
                    b11 = 3;
                }
                break;
            case -1865138293:
                if (!text.equals("color_success_pressed_dark")) {
                    b11 = -1;
                } else {
                    b11 = 4;
                }
                break;
            case -1780285286:
                if (!text.equals("color_background_overlay_dark")) {
                    b11 = -1;
                } else {
                    b11 = 5;
                }
                break;
            case -1773363443:
                if (!text.equals("color_mask_dark")) {
                    b11 = -1;
                } else {
                    b11 = 6;
                }
                break;
            case -1773005942:
                if (!text.equals("color_mask_part")) {
                    b11 = -1;
                } else {
                    b11 = 7;
                }
                break;
            case -1665638302:
                if (!text.equals("color_service_text_dark")) {
                    b11 = -1;
                } else {
                    b11 = 8;
                }
                break;
            case -1643288596:
                if (!text.equals("color_primary_pressed_dark")) {
                    b11 = -1;
                } else {
                    b11 = 9;
                }
                break;
            case -1642848826:
                if (!text.equals("color_primary_disabled_special_dark")) {
                    b11 = -1;
                } else {
                    b11 = 10;
                }
                break;
            case -1533107784:
                if (!text.equals("color_primary_light_dark")) {
                    b11 = -1;
                } else {
                    b11 = 11;
                }
                break;
            case -1496405137:
                if (!text.equals("color_primary_text_dark")) {
                    b11 = -1;
                } else {
                    b11 = 12;
                }
                break;
            case -1364550135:
                if (!text.equals("color_primary_pressed")) {
                    b11 = -1;
                } else {
                    b11 = 13;
                }
                break;
            case -1178050050:
                if (!text.equals("color_success_light")) {
                    b11 = -1;
                } else {
                    b11 = 14;
                }
                break;
            case -1176724510:
                if (!text.equals("color_border_disabled_dark")) {
                    b11 = -1;
                } else {
                    b11 = 15;
                }
                break;
            case -1145775138:
                if (!text.equals("color_warning_light_dark")) {
                    b11 = -1;
                } else {
                    b11 = 16;
                }
                break;
            case -1138486264:
                if (!text.equals("color_primary_stop_1_dark")) {
                    b11 = -1;
                } else {
                    b11 = 17;
                }
                break;
            case -1125192299:
                if (!text.equals("color_warning_dark")) {
                    b11 = -1;
                } else {
                    b11 = 18;
                }
                break;
            case -1109857113:
                if (!text.equals("color_primary_stop_2_dark")) {
                    b11 = -1;
                } else {
                    b11 = 19;
                }
                break;
            case -1049130489:
                if (!text.equals("color_service_btnbgpressed")) {
                    b11 = -1;
                } else {
                    b11 = 20;
                }
                break;
            case -1013859462:
                if (!text.equals("color_service_btnbg_dark")) {
                    b11 = -1;
                } else {
                    b11 = 21;
                }
                break;
            case -1001563873:
                if (!text.equals("color_service_border1")) {
                    b11 = -1;
                } else {
                    b11 = 22;
                }
                break;
            case -1001563872:
                if (!text.equals("color_service_border2")) {
                    b11 = -1;
                } else {
                    b11 = 23;
                }
                break;
            case -907902666:
                if (!text.equals("color_danger_dark")) {
                    b11 = -1;
                } else {
                    b11 = 24;
                }
                break;
            case -878781545:
                if (!text.equals("color_mask_fault_toleran")) {
                    b11 = -1;
                } else {
                    b11 = 25;
                }
                break;
            case -861635293:
                if (!text.equals("color_service_btntext")) {
                    b11 = -1;
                } else {
                    b11 = 26;
                }
                break;
            case -817114842:
                if (!text.equals("color_primary")) {
                    b11 = -1;
                } else {
                    b11 = 27;
                }
                break;
            case -513606953:
                if (!text.equals("color_warning_light")) {
                    b11 = -1;
                } else {
                    b11 = 28;
                }
                break;
            case -508231784:
                if (!text.equals("color_background_sunken_dark")) {
                    b11 = -1;
                } else {
                    b11 = 29;
                }
                break;
            case -489911669:
                if (!text.equals("color_info_dark")) {
                    b11 = -1;
                } else {
                    b11 = 30;
                }
                break;
            case -480623616:
                if (!text.equals("color_primary_disabled_dark")) {
                    b11 = -1;
                } else {
                    b11 = 31;
                }
                break;
            case -370656501:
                if (!text.equals("color_mask_part_dark")) {
                    b11 = -1;
                } else {
                    b11 = 32;
                }
                break;
            case -324021890:
                if (!text.equals("color_text_help_dark")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x21;
                }
                break;
            case -279919992:
                if (!text.equals("color_background_component")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x22;
                }
                break;
            case -223306001:
                if (!text.equals("color_primary_dark")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x23;
                }
                break;
            case -222825306:
                if (!text.equals("color_primary_text")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x24;
                }
                break;
            case -143850077:
                if (!text.equals("color_warning_pressed")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x25;
                }
                break;
            case -42849642:
                if (!text.equals("color_service_border1_dark")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x26;
                }
                break;
            case -14220491:
                if (!text.equals("color_service_border2_dark")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x27;
                }
                break;
            case 124242363:
                if (!text.equals("color_service_btnbg")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x28;
                }
                break;
            case 147122450:
                if (!text.equals("color_service_btntext_dark")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x29;
                }
                break;
            case 238847374:
                if (!text.equals("color_success_dark")) {
                    b11 = -1;
                } else {
                    b11 = 42;
                }
                break;
            case 361464013:
                if (!text.equals("color_border_dark")) {
                    b11 = -1;
                } else {
                    b11 = 43;
                }
                break;
            case 396118099:
                if (!text.equals("color_border_disabled")) {
                    b11 = -1;
                } else {
                    b11 = 44;
                }
                break;
            case 469101277:
                if (!text.equals("color_background_sunken")) {
                    b11 = -1;
                } else {
                    b11 = 45;
                }
                break;
            case 475347661:
                if (!text.equals("color_background_component_dark")) {
                    b11 = -1;
                } else {
                    b11 = 46;
                }
                break;
            case 495747442:
                if (!text.equals("color_text_disabled")) {
                    b11 = -1;
                } else {
                    b11 = 47;
                }
                break;
            case 520768174:
                if (!text.equals("color_service_btnbgpressed_dark")) {
                    b11 = -1;
                } else {
                    b11 = 48;
                }
                break;
            case 598200429:
                if (!text.equals("color_primary_stop_1")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x31;
                }
                break;
            case 598200430:
                if (!text.equals("color_primary_stop_2")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x32;
                }
                break;
            case 622097088:
                if (!text.equals("color_warning")) {
                    b11 = -1;
                } else {
                    b11 = 51;
                }
                break;
            case 707524441:
                if (!text.equals("color_title_dark")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x34;
                }
                break;
            case 1014546187:
                if (!text.equals("color_background_dark")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x35;
                }
                break;
            case 1149177738:
                if (!text.equals("color_background")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x36;
                }
                break;
            case 1216196754:
                if (!text.equals("color_warning_pressed_dark")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x37;
                }
                break;
            case 1250975260:
                if (!text.equals("color_service_dark")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x38;
                }
                break;
            case 1251455955:
                if (!text.equals("color_service_text")) {
                    b11 = -1;
                } else {
                    b11 = ReplyCode.reply0x39;
                }
                break;
            case 1276460810:
                if (!text.equals("color_success_pressed")) {
                    b11 = -1;
                } else {
                    b11 = 58;
                }
                break;
            case 1289360394:
                if (!text.equals("color_info")) {
                    b11 = -1;
                } else {
                    b11 = 59;
                }
                break;
            case 1289467464:
                if (!text.equals("color_mask")) {
                    b11 = -1;
                } else {
                    b11 = 60;
                }
                break;
            case 1289680009:
                if (!text.equals("color_text")) {
                    b11 = -1;
                } else {
                    b11 = Base64.padSymbol;
                }
                break;
            case 1325489788:
                if (!text.equals("color_title")) {
                    b11 = -1;
                } else {
                    b11 = 62;
                }
                break;
            case 1481804249:
                if (!text.equals("color_service")) {
                    b11 = -1;
                } else {
                    b11 = 63;
                }
                break;
            case 1535844716:
                if (!text.equals("color_text_dark")) {
                    b11 = -1;
                } else {
                    b11 = SignedBytes.MAX_POWER_OF_TWO;
                }
                break;
            case 1535967543:
                if (!text.equals("color_text_help")) {
                    b11 = -1;
                } else {
                    b11 = 65;
                }
                break;
            case 1613026583:
                if (!text.equals("color_success_light_dark")) {
                    b11 = -1;
                } else {
                    b11 = 66;
                }
                break;
            case 1661877795:
                if (!text.equals("color_text_disabled_dark")) {
                    b11 = -1;
                } else {
                    b11 = 67;
                }
                break;
            case 1675064509:
                if (!text.equals("color_primary_light")) {
                    b11 = -1;
                } else {
                    b11 = 68;
                }
                break;
            case 1764386900:
                if (!text.equals("color_info_light_dark")) {
                    b11 = -1;
                } else {
                    b11 = 69;
                }
                break;
            case 1925448487:
                if (!text.equals("color_success")) {
                    b11 = -1;
                } else {
                    b11 = 70;
                }
                break;
            case 1925627016:
                if (!text.equals("color_border")) {
                    b11 = -1;
                } else {
                    b11 = 71;
                }
                break;
            case 1927404374:
                if (!text.equals("color_danger_light")) {
                    b11 = -1;
                } else {
                    b11 = 72;
                }
                break;
            case 1955893685:
                if (!text.equals("color_primary_light_pressed_dark")) {
                    b11 = -1;
                } else {
                    b11 = 73;
                }
                break;
            case 1969839743:
                if (!text.equals("color_danger")) {
                    b11 = -1;
                } else {
                    b11 = 74;
                }
                break;
            case 2000223393:
                if (!text.equals("color_info_light")) {
                    b11 = -1;
                } else {
                    b11 = 75;
                }
                break;
            case 2007771119:
                if (!text.equals("color_primary_disabled_special")) {
                    b11 = -1;
                } else {
                    b11 = 76;
                }
                break;
            case 2134471359:
                if (!text.equals("color_danger_light_dark")) {
                    b11 = -1;
                } else {
                    b11 = 77;
                }
                break;
            default:
                b11 = -1;
                break;
        }
        switch (b11) {
            case 0:
                return R.color.color_primary_disabled;
            case 1:
                return R.color.color_mask_fault_toleran_dark;
            case 2:
                return R.color.color_primary_light_pressed;
            case 3:
                return R.color.color_background_overlay;
            case 4:
                return R.color.color_success_pressed_dark;
            case 5:
                return R.color.color_background_overlay_dark;
            case 6:
                return R.color.color_mask_dark;
            case 7:
                return R.color.color_mask_part;
            case 8:
                return R.color.color_service_text_dark;
            case 9:
                return R.color.color_primary_pressed_dark;
            case 10:
                return R.color.color_primary_disabled_special_dark;
            case 11:
                return R.color.color_primary_light_dark;
            case 12:
                return R.color.color_primary_text_dark;
            case 13:
                return R.color.color_primary_pressed;
            case 14:
                return R.color.color_success_light;
            case 15:
                return R.color.color_border_disabled_dark;
            case 16:
                return R.color.color_warning_light_dark;
            case 17:
                return R.color.color_primary_stop_1_dark;
            case 18:
                return R.color.color_warning_dark;
            case 19:
                return R.color.color_primary_stop_2_dark;
            case 20:
                return R.color.color_service_btnbgpressed;
            case 21:
                return R.color.color_service_btnbg_dark;
            case 22:
                return R.color.color_service_border1;
            case 23:
                return R.color.color_service_border2;
            case 24:
                return R.color.color_danger_dark;
            case 25:
                return R.color.color_mask_fault_toleran;
            case 26:
                return R.color.color_service_btntext;
            case 27:
                return R.color.base_widget_color_primary;
            case 28:
                return R.color.color_warning_light;
            case 29:
                return R.color.color_background_sunken_dark;
            case 30:
                return R.color.color_info_dark;
            case 31:
                return R.color.color_primary_disabled_dark;
            case 32:
                return R.color.color_mask_part_dark;
            case 33:
                return R.color.color_text_help_dark;
            case 34:
                return R.color.color_background_component;
            case 35:
                return R.color.base_widget_color_primary_dark;
            case 36:
                return R.color.color_primary_text;
            case 37:
                return R.color.color_warning_pressed;
            case 38:
                return R.color.color_service_border1_dark;
            case 39:
                return R.color.color_service_border2_dark;
            case 40:
                return R.color.color_service_btnbg;
            case 41:
                return R.color.color_service_btntext_dark;
            case 42:
                return R.color.color_success_dark;
            case 43:
                return R.color.color_border_dark;
            case 44:
                return R.color.color_border_disabled;
            case 45:
                return R.color.color_background_sunken;
            case 46:
                return R.color.color_background_component_dark;
            case 47:
                return R.color.color_text_disabled;
            case 48:
                return R.color.color_service_btnbgpressed_dark;
            case 49:
                return R.color.color_primary_stop_1;
            case 50:
                return R.color.color_primary_stop_2;
            case 51:
                return R.color.color_warning;
            case 52:
                return R.color.color_title_dark;
            case 53:
                return R.color.color_background_dark;
            case 54:
                return R.color.color_background;
            case 55:
                return R.color.color_warning_pressed_dark;
            case 56:
                return R.color.color_service_dark;
            case 57:
                return R.color.color_service_text;
            case 58:
                return R.color.color_success_pressed;
            case 59:
                return R.color.color_info;
            case 60:
                return R.color.color_mask;
            case 61:
                return R.color.color_text;
            case 62:
                return R.color.color_title;
            case 63:
                return R.color.color_service;
            case 64:
                return R.color.color_text_dark;
            case 65:
                return R.color.color_text_help;
            case 66:
                return R.color.color_success_light_dark;
            case 67:
                return R.color.color_text_disabled_dark;
            case 68:
                return R.color.color_primary_light;
            case 69:
                return R.color.color_info_light_dark;
            case 70:
                return R.color.color_success;
            case 71:
                return R.color.color_border;
            case 72:
                return R.color.color_danger_light;
            case 73:
                return R.color.color_primary_light_pressed_dark;
            case 74:
                return R.color.color_danger;
            case 75:
                return R.color.color_info_light;
            case 76:
                return R.color.color_primary_disabled_special;
            case 77:
                return R.color.color_danger_light_dark;
            default:
                return -1;
        }
    }
}
