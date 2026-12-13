package com.jd.stat.common;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/**
 * 三指触摸采集（原混淆类 {@code com.jd.stat.common.TriTouchUtil}，152 行）。
 *
 * <ConnectivityUtils>JD Stat 的**三指滑动/触摸特征**采集（人机/自动化检测维度）：
 * <ul>
 *   <li>{@link #collectTouchEvent(JSONObject,Activity)}：从页面上报 JSON 的 "motionparam"
 *       取 MotionEvent，按下/移动/抬起时记录；最多 3 条；</li>
 *   <li>记录格式（~ 分隔）：up~deviceId~toolType~size~touchMinor~touchMajor~
 *       actionIndex~pressure~xPrecision~yPrecision~source~flags~eventTime~downTime；</li>
 *   <li>{@link #getTriTouch()}：返回最多 3 条记录（逗号拼接），读取后清空；</li>
 *   <li>开关：{@code BatteryVoltageReader.Q().r0()}（triTouch flag），关闭 → "a"；异常 → "CheatAppDetector"。</li>
 * </ul>
 *
 * <ConnectivityUtils>单例：{@link #getInstance()}。
 *
 * <ConnectivityUtils>可读化说明：原字段 field24405/field24406/field24407、方法 a/collectTouchEvent/getInstance/
 * getTouchEventSize/getTriTouch 已语义化。
 */
public class TriTouchUtil {

    /** 单例（原 field24405）。 */
    private static TriTouchUtil instance;

    /** 当前手势 action 状态（原 field24406）。 */
    private int actionState = 0;

    /** 触摸记录（原 field24407，≤3）。 */
    private CopyOnWriteArrayList<String> events = new CopyOnWriteArrayList<>();

    /** 构造一条记录（原私有方法 a）：~ 分隔字段串。 */
    private String buildRecord(MotionEvent event, int actionIndex) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("up");
            sb.append("~");
            sb.append(event.getDeviceId());
            sb.append("~");
            sb.append(event.getToolType(0));
            sb.append("~");
            sb.append(event.getSize());
            sb.append("~");
            sb.append(event.getTouchMinor());
            sb.append("~");
            sb.append(event.getTouchMajor());
            sb.append("~");
            sb.append(actionIndex);
            sb.append("~");
            sb.append(event.getPressure());
            sb.append("~");
            sb.append(event.getXPrecision());
            sb.append("~");
            sb.append(event.getYPrecision());
            sb.append("~");
            sb.append(event.getSource());
            sb.append("~");
            sb.append(event.getFlags());
            sb.append("~");
            sb.append(event.getEventTime());
            sb.append("~");
            sb.append(event.getDownTime());
            return sb.toString();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TriTouchUtil",
                    error2.getMessage());
            return "";
        }
    }

    /** 单例（原方法 getInstance）。 */
    public static TriTouchUtil getInstance() {
        if (instance == null) {
            synchronized (TriTouchUtil.class) {
                if (instance == null) {
                    instance = new TriTouchUtil();
                }
            }
        }
        return instance;
    }

    /**
     * 采集触摸事件（原方法 collectTouchEvent）：
     * <pre>
     * JSON["motionparam"] instanceof MotionEvent → 取值
     * size >= 3 → 不再记录
     * ACTION_DOWN(0) → actionState=0
     * ACTION_MOVE(2) → actionState=1
     * ACTION_UP(1)   → 记录一条（actionState）
     * </pre>
     */
    public void collectTouchEvent(JSONObject json, Activity activity) {
        if (json == null) {
            return;
        }
        try {
            Object motion = json.opt("motionparam");
            if (!(motion instanceof MotionEvent)) {
                return;
            }
            MotionEvent event = (MotionEvent) motion;
            try {
                if (getTouchEventSize() >= 3) {
                    return;
                }
                int action = event.getAction();
                if (action == MotionEvent.ACTION_DOWN) {
                    this.actionState = 0;
                } else if (action == MotionEvent.ACTION_MOVE) {
                    this.actionState = 1;
                } else if (action == MotionEvent.ACTION_UP) {
                    this.events.add(buildRecord(event, this.actionState));
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("TriTouchUtil", error2);
            }
        } catch (Throwable error3) {
            com.jd.stat.common.utils.JdStatLogger.a("TriTouchUtil", error3);
        }
    }

    /** 记录数（原方法 getTouchEventSize）。 */
    public int getTouchEventSize() {
        return this.events == null ? 0 : this.events.size();
    }

    /** 取三指触摸串（原方法 getTriTouch）：≤3 条，读取后清空。 */
    public String getTriTouch() {
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().r0()) {
                return "a";
            }
            String result = "";
            int count = Math.min(this.events.size(), 3);
            for (int i = 0; i < count; i++) {
                if (TextUtils.isEmpty(result)) {
                    result = this.events.get(i);
                } else {
                    result = result + "," + this.events.get(i);
                }
            }
            this.events.clear();
            return result;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }
}
