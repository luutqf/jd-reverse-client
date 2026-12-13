package com.jd.stat.common;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.jd.stat.security.jma.JMA;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.wangyin.payment.jdpaysdk.tn.TNConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlinx.coroutines.DebugKt;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JD Stat 系统状态监听服务（原混淆类 {@code com.jd.stat.common.MonitorService}）。
 *
 * <ConnectivityUtils>监听并上报：
 * <ul>
 *   <li>飞行模式变化（`ap_first` 首次标记 + `ap_rec` 历史记录）；</li>
 *   <li>亮屏/灭屏（记录时间戳，计算灭屏时长）；</li>
 *   <li>电池状态（电量/状态/电压/温度/充电类型/健康度）。</li>
 * </ul>
 *
 * <ConnectivityUtils>上报方式：`JMA.report(context, {"eventid":"AutoReport"})`。
 *
 * <ConnectivityUtils>注册：优先用 BaseInfo.registerReceiver（配置开关 `registerReceiver`），
 * 否则 SDK≥33 用 RECEIVER_EXPORTED 风格，SDK≥26 加飞行模式 action。
 *
 * <ConnectivityUtils>可读化说明：原字段 field24397…field24404、方法 a~DebugDetect、onReceive 已语义化。
 */
public class SystemMonitorService extends BroadcastReceiver {

    /** 单例（原 field24397）。 */
    private static SystemMonitorService instance;

    /** 上次电量（用于变化检测，原 field24398）。 */
    private static int lastBatteryLevel;

    /** 电池技术（原 field24401）。 */
    private String batteryTechnology;

    /** 亮屏/灭屏时间戳（原 field24402）。 */
    private long screenEventTs;

    /** 是否已注册（原 field24399）。 */
    private boolean registered = false;

    /** 电池信息（原 field24400）。 */
    private JSONObject batteryInfo = new JSONObject();

    /** 首次标记 key（原 field24403）。 */
    private final String FIRST_FLAG_KEY = "ap_first";

    /** 上次充电类型（原 field24404）。 */
    private String lastPluggedType = "a";

    /** 是否飞行模式（原方法 AppInfoUtils）。 */
    private boolean isAirplaneModeOn() {
        try {
            return Settings.Global.getInt(com.jd.stat.security.JdStatGlobalContext.field24887.getContentResolver(),
                    "airplane_mode_on", 0) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /** 获取单例（原方法 ClipboardMonitor）。 */
    public static SystemMonitorService ClipboardMonitor() {
        if (instance == null) {
            synchronized (SystemMonitorService.class) {
                try {
                    if (instance == null) {
                        SystemMonitorService service = new SystemMonitorService();
                        instance = service;
                        if (service.consumeFirstFlag()) {
                            instance.recordAirplane(instance.isAirplaneModeOn(), true);
                        }
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    /** 消费首次标记（原方法 DebugDetect）：第一次返回 true 并写回 false。 */
    private boolean consumeFirstFlag() {
        boolean first = com.jd.stat.common.utils.JdStatPrefs.a(FIRST_FLAG_KEY, true);
        if (first) {
            com.jd.stat.common.utils.JdStatPrefs.b(FIRST_FLAG_KEY, false);
        }
        return first;
    }

    /** 读取并清空飞行模式历史记录（原方法 a）。 */
    public String read() {
        String record = com.jd.stat.common.utils.JdStatPrefs.a("ap_rec", "");
        if (record.length() > 3) {
            record = record.substring(0, record.length() - 3);
        }
        com.jd.stat.common.utils.JdStatPrefs.c("ap_rec", "");
        return record;
    }

    /** 读取电池信息（原方法 AndroidIdFallbackReader）。 */
    public JSONObject AndroidIdFallbackReader() {
        try {
            BatteryManager batteryManager = (BatteryManager) com.jd.stat.security.JdStatGlobalContext.field24887
                    .getSystemService("batterymanager");
            try {
                this.batteryInfo.put("remainingBatteryLevel",
                        String.valueOf(batteryManager.getIntProperty(4)));
                this.batteryInfo.put("batteryStatus",
                        String.valueOf(batteryManager.getIntProperty(6)));
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.MonitorService", error.getMessage());
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.MonitorService", error2);
        }
        return this.batteryInfo;
    }

    /** 上次充电类型（原方法 CheatAppDetector）。 */
    public String CheatAppDetector() {
        return TextUtils.isEmpty(this.lastPluggedType) ? "a" : this.lastPluggedType;
    }

    /** 灭屏时长（原方法 e）。 */
    public String getValue() {
        return this.screenEventTs == 0 ? "" : String.valueOf(System.currentTimeMillis() - this.screenEventTs);
    }

    /** 电池技术（原方法 BatteryVoltageReader）。 */
    public String BatteryVoltageReader() {
        String technology = this.batteryTechnology;
        return technology == null ? "" : technology;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        try {
            String action = intent.getAction();
            if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                com.jd.stat.security.JdStatGlobalContext.a(context);
                com.jd.stat.common.utils.JdStatPrefs.c("ap_rec",
                        appendAirplaneRecord(isAirplaneModeOn(), consumeFirstFlag()));
                reportAuto(context);
            }
            if ("android.intent.action.SCREEN_ON".equals(action)) {
                this.screenEventTs = System.currentTimeMillis();
                reportAuto(context);
            }
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                this.screenEventTs = System.currentTimeMillis();
                reportAuto(context);
            }
            if (!"android.intent.action.BATTERY_CHANGED".equals(action)) {
                return;
            }
            int level = intent.getIntExtra(TNConstants.BridgeData.KEY_LEVEL, 0);
            if (lastBatteryLevel == 0) {
                lastBatteryLevel = level;
            }
            if (level - lastBatteryLevel != 0) {
                reportAuto(context);
                lastBatteryLevel = level;
            }
            int status = intent.getIntExtra("status", 0);
            boolean present = intent.getBooleanExtra("present", false);
            int voltage = intent.getIntExtra("voltage", 0);
            int temperature = intent.getIntExtra("temperature", 0);
            this.batteryTechnology = intent.getStringExtra("technology");
            int plugged = intent.getIntExtra("plugged", 0);
            try {
                this.lastPluggedType = pluggedType(plugged);
                int health = intent.getIntExtra("health", 0);
                if (this.batteryInfo == null) {
                    this.batteryInfo = new JSONObject();
                }
                this.batteryInfo.put("remainingBatteryLevel", String.valueOf(level));
                this.batteryInfo.put("batteryStatus", String.valueOf(status));
                this.batteryInfo.put("present", present);
                this.batteryInfo.put("voltage", String.valueOf(voltage));
                this.batteryInfo.put("temperature", String.valueOf(temperature));
                this.batteryInfo.put("plugged", String.valueOf(plugged));
                this.batteryInfo.put("health", String.valueOf(health));
            } catch (JSONException error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.MonitorService", error.getMessage());
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.MonitorService", error2);
        }
    }

    /** 充电类型映射（原代码内联分支）。 */
    private static String pluggedType(int plugged) {
        switch (plugged) {
            case 0:
                return "0";
            case 1:
                return "1";
            case 2:
                return "2";
            case 4:
                return "4";
            default:
                return "0";
        }
    }

    /** 追加飞行模式记录到 ap_rec（原方法 read(boolean,boolean)）。 */
    @SuppressLint({"SimpleDateFormat"})
    private String appendAirplaneRecord(boolean airplaneOn, boolean first) {
        StringBuilder sb = new StringBuilder();
        sb.append(com.jd.stat.common.utils.JdStatPrefs.a("ap_rec", ""));
        sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        sb.append(";");
        sb.append(first ? "start" : "change");
        sb.append(";");
        sb.append(airplaneOn ? "on" : DebugKt.DEBUG_PROPERTY_VALUE_OFF);
        sb.append("###");
        return sb.toString();
    }

    /** 注册广播监听（原方法 AndroidIdFallbackReader(Context)）。 */
    public void AndroidIdFallbackReader(Context context) {
        try {
            if (this.registered || context == null) {
                return;
            }
            IntentFilter filter = new IntentFilter();
            filter.addAction("android.intent.action.BATTERY_CHANGED");
            filter.addAction("android.intent.action.SCREEN_ON");
            filter.addAction("android.intent.action.SCREEN_OFF");
            int sdk = Build.VERSION.SDK_INT;
            if (sdk >= 26) {
                filter.addAction("android.intent.action.AIRPLANE_MODE");
            }
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().j("registerReceiver")) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.MonitorService",
                        "BaseInfoApi use! BaseInfo.registerReceive");
                BaseInfo.registerReceiver(this, filter, true);
            } else if (sdk >= 33) {
                context.registerReceiver(this, filter, 2);
            } else {
                context.registerReceiver(this, filter);
            }
            this.registered = true;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.MonitorService", error.getMessage());
        }
    }

    /** 自动上报（原方法 read(Context)）：eventid=AutoReport。 */
    private void reportAuto(Context context) {
        if (context == null) {
            return;
        }
        try {
            JSONObject json = new JSONObject();
            json.put("eventid", "AutoReport");
            JMA.report(context, json);
        } catch (Exception unused) {
        }
    }
}
