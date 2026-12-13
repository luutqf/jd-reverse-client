package com.jd.stat.common;

import android.content.Context;
import android.os.BatteryManager;
import java.util.Locale;

/**
 * 电池电压读取（原混淆类 {@code com.jd.stat.common.BatteryVoltageReader}，19 行）。
 *
 * <ConnectivityUtils>{@link #getValueByContext(Context)}：读 BatteryManager 属性 2（量级 μV），转 V（/1_000_000），
 * 格式 "%.6f"；异常/不可用 → "CheatAppDetector"。
 *
 * <ConnectivityUtils>被环境特征（batteryVoltage）使用。
 */
public class BatteryVoltageReader {

    /** 电压（原方法 a）。 */
    public static String getValueByContext(Context context) {
        try {
            BatteryManager manager = (BatteryManager)
                    context.getSystemService("batterymanager");
            if (manager != null) {
                return String.format(Locale.ENGLISH, "%.6f",
                        Float.valueOf(manager.getIntProperty(2) / 1000000.0f));
            }
        } catch (Throwable unused) {
        }
        return "CheatAppDetector";
    }
}
