package com.jd.security.jdguard.stat;

import com.jingdong.common.guard.JDGuardHelper;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * EVA 回调上报器（原混淆类 {@code ss.g}，194 行，implements qs.h）。
 *
 * <p>接收 EVA 各阶段回调（a=ENV / b=init / c=sign / d=EVA），组装事件并通过
 * `os.a.e0(map, stage.name(), "JDGuardHelper", code)` 上报到服务端：
 * <pre>
 * map: r = 结果码, s = 子码, t = 耗时(ms)
 * </pre>
 *
 * <p>关键规则：
 * <ul>
 *   <li>错误码过滤 {@link #i(int)}：0/-6102/-1103/-1104 视为正常；</li>
 *   <li>采样 {@link #n(int)}：random(100) < 采样率 才上报（用于成功事件降噪）；</li>
 *   <li>签名错误码 -3111 限流（最多 100 次）；</li>
 *   <li>仅当 {@code gs.a.e()}（配置）存在且 debug 开启时上报。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field68543、内部类 a、方法 i~q 已语义化。
 */
public class EvaCallbackReporter implements qs.h {

    /** -3111 已上报次数（原 field68543）。 */
    private int limitCount = 0;

    /** 是否错误码（原静态方法 i）：非 0/-6102/-1103/-1104 视为错误。 */
    static boolean isError(int code) {
        return code != 0 && code != -6102 && code != -1103 && code != -1104;
    }

    /** 采样（原静态方法 n）：random(100) < rate。 */
    static boolean shouldSample(int rate) {
        Random random = new Random();
        random.setSeed(System.currentTimeMillis());
        return random.nextInt(100) < rate;
    }

    /** ENV 回调（原方法 j）。 */
    private void onEnv(int code, long duration) {
        reportEvent(EvaStage.env, code, duration);
    }

    /** init 回调（原方法 k）。 */
    private void onInit(int code, long duration) {
        reportEvent(EvaStage.init, code, duration);
    }

    /** sign 回调（原方法 l）。 */
    private void onSign(long duration, int code, int subCode) {
        EvaEventStat stat = new EvaEventStat();
        stat.duration = duration;
        stat.code = code;
        stat.subCode = subCode;
        report(EvaStage.sign, stat);
    }

    /** EVA 回调（原方法 m）。 */
    private void onEva(int code, long duration) {
        reportEvent(EvaStage.eva, code, duration);
    }

    /** 组装事件（原方法 o）。 */
    private void reportEvent(EvaStage stage, int code, long duration) {
        EvaEventStat stat = new EvaEventStat();
        stat.subCode = 0;
        stat.code = code;
        stat.duration = duration;
        report(stage, stat);
    }

    /**
     * 上报（原方法 p）：
     * <pre>
     * init：错误 → 直接上报；正常 → 仅当 i(code) 为真（几乎总真）时上报，code=1
     * env ：始终上报，code=0
     * sign/eva：错误 → 上报；正常 → 采样后上报；-3111 限流 100 次
     * 前提：gs.a.e() != null && gs.a.e().a()（debug）
     * </pre>
     */
    private void report(EvaStage stage, EvaEventStat stat) {
        if (stage == null || stat == null || gs.a.e() == null || !gs.a.e().a()) {
            return;
        }
        switch (stage) {
            case init:
                if (isError(stat.code)) {
                    send(stage, stat.code, stat.duration, stat.subCode, 1);
                }
                return;
            case env:
                send(stage, stat.code, stat.duration, stat.subCode, 0);
                return;
            case sign:
            case eva:
                if (isError(stat.code)) {
                    if (stat.code == -3111 && this.limitCount <= 100) {
                        this.limitCount++;
                        return;
                    }
                    send(stage, stat.code, stat.duration, stat.subCode, 1);
                    return;
                }
                if (!shouldSample(gs.a.e().c())) {
                    return;
                }
                send(stage, stat.code, stat.duration, stat.subCode, 1);
                return;
            default:
        }
    }

    /** 发送（原方法 q）：os.a.e0(map, stage.name(), "JDGuardHelper", code)。 */
    private void send(EvaStage stage, int code, long duration, int subCode, int flag) {
        String event = stage.name();
        HashMap<String, String> map = new HashMap<>();
        map.put("r", Integer.toString(code));
        map.put("s", Integer.toString(subCode));
        map.put("t", Long.toString(duration));
        os.EvaEngineContext.e0(map, event, JDGuardHelper.TAG, flag);
    }

    /** ENV 事件回调（原方法 a）：线程池执行 onEnv。 */
    @Override
    public void getENVEvent(final int code, final long duration) {
        bt.c scheduler = os.EvaEngineContext.getConfig3();
        if (scheduler != null) {
            scheduler.a(new Runnable() {
                @Override
                public void run() {
                    onEnv(code, duration);
                }
            }, 0L, TimeUnit.SECONDS);
        }
    }

    /** init 事件回调（原方法 b）：线程池执行 onInit。 */
    @Override
    public void getINITEvent(final int code, final long duration) {
        bt.c scheduler = os.EvaEngineContext.getConfig3();
        if (scheduler != null) {
            scheduler.a(new Runnable() {
                @Override
                public void run() {
                    onInit(code, duration);
                }
            }, 0L, TimeUnit.SECONDS);
        }
    }

    /** sign 事件回调（原方法 c）：线程池执行 onSign。 */
    @Override
    public void getSIGNEvent(final int code, final int subCode, final long duration) {
        bt.c scheduler = os.EvaEngineContext.getConfig3();
        if (scheduler != null) {
            scheduler.a(new Runnable() {
                @Override
                public void run() {
                    onSign(duration, code, subCode);
                }
            }, 0L, TimeUnit.SECONDS);
        }
    }

    /** EVA 事件回调（原方法 d）：线程池执行 onEva。 */
    @Override
    public void getEVAEvent(final int code, final long duration) {
        bt.c scheduler = os.EvaEngineContext.getConfig3();
        if (scheduler != null) {
            scheduler.a(new Runnable() {
                @Override
                public void run() {
                    onEva(code, duration);
                }
            }, 0L, TimeUnit.SECONDS);
        }
    }
}
