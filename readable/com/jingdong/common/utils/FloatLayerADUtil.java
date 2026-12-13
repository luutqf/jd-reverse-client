package com.jingdong.common.utils;

import com.jingdong.common.utils.personal.JDPersonalSharedPreferencesUtil;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/**
 * 逆向注释：`com/jingdong/common/utils/FloatLayerADUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>clearAdFourTypeCloseSu</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>clearAdFourTypeDay</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getAdFourTypeCloseSuList</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getAdFourTypeDay</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>putAdFourTypeCloseSu</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>putAdFourTypeDay</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class FloatLayerADUtil {

    @NotNull
    public static final FloatLayerADUtil INSTANCE = new FloatLayerADUtil();

    @NotNull
    private static final String KEY_FOUR_AD_TYPE = "closeAdFourType";

    @NotNull
    private static final String KEY_SHOW_DAY = "fourTypeShowDay";

    private FloatLayerADUtil() {
    }

    private final void clearAdFourTypeCloseSu() {
        JDPersonalSharedPreferencesUtil.getSharedPreferences().edit().putString(KEY_FOUR_AD_TYPE, "").apply();
    }

    private final void clearAdFourTypeDay() {
        JDPersonalSharedPreferencesUtil.getSharedPreferences().edit().putInt(KEY_SHOW_DAY, -1).apply();
    }

    @JvmStatic
    @NotNull
    public static final List<String> getAdFourTypeCloseSuList() {
        ArrayList arrayList = new ArrayList();
        FloatLayerADUtil floatLayerADUtil = INSTANCE;
        if (floatLayerADUtil.getAdFourTypeDay() != Calendar.getInstance().get(6)) {
            floatLayerADUtil.clearAdFourTypeDay();
            floatLayerADUtil.clearAdFourTypeCloseSu();
            return arrayList;
        }
        try {
            JSONArray jsonArray = new JSONArray(JDPersonalSharedPreferencesUtil.getSharedPreferences().getString(KEY_FOUR_AD_TYPE, ""));
            int length = jsonArray.length();
            for (int index = 0; index < length; index++) {
                String string = jsonArray.getString(index);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(string);
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    private final int getAdFourTypeDay() {
        return JDPersonalSharedPreferencesUtil.getSharedPreferences().getInt(KEY_SHOW_DAY, -1);
    }

    @JvmStatic
    public static final void putAdFourTypeCloseSu(@Nullable String closeId) {
        if (closeId == null || closeId.length() == 0) {
            return;
        }
        List<String> adFourTypeCloseSuList = getAdFourTypeCloseSuList();
        INSTANCE.putAdFourTypeDay();
        try {
            JSONArray jsonArray = new JSONArray((Collection) adFourTypeCloseSuList);
            jsonArray.put(closeId);
            JDPersonalSharedPreferencesUtil.getSharedPreferences().edit().putString(KEY_FOUR_AD_TYPE, jsonArray.toString()).apply();
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void putAdFourTypeCloseSu$default(String text, int index, Object obj) {
        if ((index & 1) != 0) {
            text = "";
        }
        putAdFourTypeCloseSu(text);
    }

    private final void putAdFourTypeDay() {
        JDPersonalSharedPreferencesUtil.getSharedPreferences().edit().putInt(KEY_SHOW_DAY, Calendar.getInstance().get(6)).apply();
    }
}
