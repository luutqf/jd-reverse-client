package com.jd.stat.rules;

import android.app.Activity;
import android.content.ContentValues;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.jingdong.jdsdk.network.toolbox.HttpConstant;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 行为监控器（原混淆类 {@code com.jd.stat.rules.a}，BehaviorMonitor/BM）。
 *
 * <p>采集用户行为用于风控：
 * <ul>
 *   <li>触摸点：rawX/rawY/时间/设备/压力/精度/动作等（最多 maxPoints 个）；</li>
 *   <li>键盘可见性：WindowInsets IME 变化（弹出=1、收起=2）；</li>
 *   <li>事件记录写入 ContentValues 列表（e1/p1/t1/x1/y1/t2/k1）；</li>
 *   <li>按页面进入/退出（checkEvent "2_1"/"2_2"）决定采集与上报。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24737…field24752、内部类 a、方法 a~e 已语义化。
 */
public class BehaviorMonitor {

    /** 单例（原 field24737）。 */
    private static BehaviorMonitor instance;

    /** 触摸点记录（原 field24738）。 */
    private final CopyOnWriteArrayList<JSONObject> touchPoints = new CopyOnWriteArrayList<>();

    /** 键盘记录（原 field24739）。 */
    private final CopyOnWriteArrayList<JSONObject> keyboardEvents = new CopyOnWriteArrayList<>();

    /** 行为事件记录（写入 DB）（原 field24740）。 */
    private final CopyOnWriteArrayList<ContentValues> eventRecords = new CopyOnWriteArrayList<>();

    /** 页面 ID（原 field24741）。 */
    private String pageId = "";

    /** 场景/来源（原 field24742）。 */
    private String source = "";

    /** 采集类型集合（click/scroll/keyboard）（原 field24743）。 */
    private Set<String> recordTypes = new HashSet<>();

    /** 是否正在记录（原 field24744）。 */
    private volatile boolean recording = false;

    /** 最大点数（原 field24745）。 */
    private int maxPoints;

    /** 最小点数（原 field24746）。 */
    private int minPoints;

    /** 是否允许记录（原 field24747）。 */
    private boolean recordEnabled;

    /** 是否上报（原 field24748）。 */
    private boolean reportEnabled;

    /** 记录计数（原 field24749）。 */
    private long recordCount;

    /** 记录 ID（原 field24750）。 */
    private String recordId;

    /** 待上报对象（原 field24751）。 */
    private JSONObject reportObject;

    /** 键盘监听节流时间（原 field24752）。 */
    private long lastKeyboardCheck;

    /** 键盘可见性监听（原内部类 a）。 */
    class KeyboardInsetsListener implements OnApplyWindowInsetsListener {
        @Override
        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull View view,
                                                      @NonNull WindowInsetsCompat insets) {
            if (System.currentTimeMillis() - BehaviorMonitor.this.lastKeyboardCheck > 200) {
                BehaviorMonitor.this.lastKeyboardCheck = System.currentTimeMillis();
                boolean visible = insets.isVisible(WindowInsetsCompat.Type.ime());
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BM",
                        "onKeyboardVisibilityChanged isKeyboardVisible=" + visible);
                countRecord();
                if (visible) {
                    if (count() < BehaviorMonitor.this.maxPoints) {
                        BehaviorMonitor.this.keyboardEvents.add(
                                BehaviorMonitor.this.buildKeyboardEvent("1"));
                        BehaviorMonitor.this.addEventRecord("", "", "keyboard", "1");
                    }
                } else if (count() < BehaviorMonitor.this.maxPoints) {
                    BehaviorMonitor.this.keyboardEvents.add(
                            BehaviorMonitor.this.buildKeyboardEvent("2"));
                    BehaviorMonitor.this.addEventRecord("", "", "keyboard", "2");
                }
            }
            return ViewCompat.onApplyWindowInsets(view, insets);
        }
    }

    /** 计数（原静态方法 b(a)）。 */
    static long countRecord() {
        return 0;
    }

    /** 记录总数（原私有方法 f()）。 */
    private int count() {
        return this.touchPoints.size() + this.keyboardEvents.size();
    }

    /** 构建键盘事件（原私有方法 b(String)）。 */
    private JSONObject buildKeyboardEvent(String type) {
        try {
            JSONObject json = new JSONObject();
            json.put("type", type);
            json.put(HttpConstant.REQUEST_PARAM_T, "" + System.currentTimeMillis());
            return json;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BM", error.getMessage());
            return new JSONObject();
        }
    }

    /** 单例（原方法 getInstance()）。 */
    public static BehaviorMonitor getInstance() {
        if (instance == null) {
            synchronized (BehaviorMonitor.class) {
                try {
                    if (instance == null) {
                        instance = new BehaviorMonitor();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    /** 重置上报对象（原方法 report()）。 */
    public void report() {
        this.recordId = null;
        this.reportObject = null;
    }

    /** 读取上报对象副本（原方法 readReport()）。 */
    public JSONObject readReport() {
        try {
            return this.reportObject == null
                    ? new JSONObject() : new JSONObject(this.reportObject.toString());
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    /** 构建触摸点 JSON（原私有方法 is(MotionEvent)）。 */
    private JSONObject buildTouchPoint(MotionEvent event) {
        try {
            JSONObject json = new JSONObject();
            JSONArray points = new JSONArray();
            JSONArray values = new JSONArray();
            values.put("" + event.getRawX());
            values.put("" + event.getRawY());
            values.put("" + System.currentTimeMillis());
            values.put("" + event.getDeviceId());
            values.put("" + event.getSize());
            values.put("" + event.getTouchMajor());
            values.put("" + event.getTouchMinor());
            values.put("" + event.getXPrecision());
            values.put("" + event.getYPrecision());
            values.put("" + event.getToolType(0));
            values.put("" + event.getPressure());
            values.put("" + event.getAction());
            points.put(values);
            json.put("p", points);
            json.put("type", "touch");
            return json;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BM", error.getMessage());
            return new JSONObject();
        }
    }

    /** 清空记录（原私有方法 b()）。 */
    private void resetRecords() {
        try {
            this.recordCount = 0L;
            this.recording = false;
            this.touchPoints.clear();
            this.keyboardEvents.clear();
            this.eventRecords.clear();
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BM", error.getMessage());
        }
    }

    /** 记录触摸事件（原私有方法 b(MotionEvent)）。 */
    private void recordTouch(MotionEvent event) {
        if (event != null) {
            try {
                if (this.recordTypes != null && this.recording) {
                    if (!this.recordTypes.contains("click") && !this.recordTypes.contains("scroll")) {
                        return;
                    }
                    this.recordCount++;
                    if (count() >= this.maxPoints) {
                        return;
                    }
                    this.touchPoints.add(buildTouchPoint(event));
                    addEventRecord("" + event.getRawX(), "" + event.getRawY(), "touch", "");
                }
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BM", error.getMessage());
            }
        }
    }

    /** 构建页面记录（原私有方法 is(String)）。 */
    private JSONObject buildPageRecord(String page) {
        try {
            JSONObject json = new JSONObject();
            json.put("pageid", page);
            if (!TextUtils.isEmpty(this.recordId)) {
                page = this.recordId;
            }
            json.put("id", page);
            json.put("c", "" + this.recordCount);
            json.put("size", BaseInfo.getScreenWidth() + "_" + BaseInfo.getScreenHeight());
            if (!this.touchPoints.isEmpty()) {
                JSONArray points = new JSONArray();
                Iterator<JSONObject> it = this.touchPoints.iterator();
                while (it.hasNext()) {
                    points.put(it.next());
                }
                json.put("points", points);
            }
            if (!this.keyboardEvents.isEmpty()) {
                JSONArray keyboard = new JSONArray();
                Iterator<JSONObject> it2 = this.keyboardEvents.iterator();
                while (it2.hasNext()) {
                    keyboard.put(it2.next());
                }
                json.put("keyboard", keyboard);
            }
            return json;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BM", error.getMessage());
            return new JSONObject();
        }
    }

    /** 触摸事件入口（原方法 is(Activity,MotionEvent)）。 */
    public void is(Activity activity, MotionEvent event) {
        if (event != null) {
            try {
                if (com.jd.stat.security.JdStatConfigFacade.getInstance().t() && this.recording) {
                    recordTouch(event);
                }
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BM", error.getMessage());
            }
        }
    }

    /** 页面进入/退出检查（原方法 is(d,String,String)）。 */
    public void is(com.jd.stat.rules.d rule, String type, String page) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BM", "checkEvent");
            if (rule != null && rule.h() != null) {
                this.pageId = rule.c();
                this.source = page;
                if ("2_1".equals(type) && rule.h().field24781 != null) {
                    com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BM", "checkEvent in");
                    resetRecords();
                    this.recordId = page + "_" + System.currentTimeMillis();
                    com.jd.stat.rules.d.C0395d entry = rule.h().field24781;
                    this.maxPoints = entry.field24785;
                    this.minPoints = entry.field24786;
                    this.recordTypes = com.jd.stat.rules.j.a(entry.field24784);
                    boolean record = entry.field24783;
                    this.recordEnabled = record;
                    this.recording = record && count() < this.maxPoints
                            && !this.recordTypes.isEmpty();
                    com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BM",
                            "checkEvent in isRealRecord=" + this.recording
                                    + " record=" + entry.field24783 + " total=" + count()
                                    + " maxPoints=" + this.maxPoints
                                    + " minPoints=" + this.minPoints
                                    + " types=" + this.recordTypes);
                    getInstance().a(com.jd.stat.common.ActivityLifecycleCallbacksDelegate.b(
                            com.jd.stat.security.JdStatGlobalContext.field24887).currentActivityRef);
                    return;
                }
                if (!"2_2".equals(type) || rule.h().field24782 == null) {
                    return;
                }
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BM", "checkEvent out");
                com.jd.stat.rules.d.e exit = rule.h().field24782;
                this.reportEnabled = exit.field24787;
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BM",
                        "checkEvent out report=" + exit.field24787 + " save=" + exit.field24788
                                + " total=" + count() + " minPoints=" + this.minPoints
                                + " id=" + exit.field24789);
                if (count() > 0 && count() >= this.minPoints) {
                    if (exit.field24787) {
                        this.reportObject = buildPageRecord(page);
                        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BM",
                                "checkEvent out id=" + this.recordId
                                        + " reportObj=" + this.reportObject);
                    }
                    if (exit.field24788) {
                        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BM",
                                "checkEvent out save dbList.size()=" + this.eventRecords.size());
                        com.jd.stat.rules.h.b().c(this.eventRecords);
                    }
                }
                resetRecords();
            }
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BM", error.getMessage());
        }
    }

    /** 添加事件记录（原私有方法 is(String,String,String,String)）。 */
    private void addEventRecord(String x, String y, String type, String key) {
        try {
            if (TextUtils.isEmpty(this.pageId)) {
                return;
            }
            ContentValues values = new ContentValues();
            values.put("e1", this.pageId);
            values.put("p1", this.source);
            values.put("t1", "" + System.currentTimeMillis());
            values.put("x1", x);
            values.put("y1", y);
            values.put("t2", type);
            values.put("k1", key);
            values.put("extra", "");
            this.eventRecords.add(values);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BM", error.getMessage());
        }
    }

    /** 注册键盘监听（原方法 is(WeakReference<Activity>)）。 */
    public void is(WeakReference<Activity> activityRef) {
        Set<String> types;
        Activity activity;
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().t() || !this.recording || activityRef == null
                    || (types = this.recordTypes) == null || !types.contains("keyboard")
                    || (activity = activityRef.get()) == null) {
                return;
            }
            ViewGroup decorView = (ViewGroup) activity.getWindow().getDecorView();
            this.lastKeyboardCheck = System.currentTimeMillis();
            ViewCompat.setOnApplyWindowInsetsListener(decorView, new KeyboardInsetsListener());
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BM", error.getMessage());
        }
    }

    /** 是否处于有效采集状态（原方法 is()）。 */
    public boolean is() {
        Set<String> types;
        return this.recordEnabled && this.maxPoints > 0 && this.reportEnabled
                && (types = this.recordTypes) != null && !types.isEmpty();
    }
}
