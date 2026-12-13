package com.jingdong.common.network;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;

/**
 * 网络连通性变化观察者（原混淆类
 * {@code com.jingdong.common.network.ConnectivityChangeObserver}，116 行）。
 *
 * <p>监听系统连接变化并通知业务：
 * <ul>
 *   <li>{@link #checkConnect}（原方法 checkConnect）：后台线程比较新旧 NetworkInfo，
 *       判断是否发生「网络变化」并回调监听者；</li>
 *   <li>{@link #isNetworkChange}（原方法 isNetworkChange）：同 extraInfo（WiFi SSID/运营商）
 *       + subtype + type → 视为未变化；</li>
 *   <li>{@link #onNetworkChange}：遍历监听者回调 onNetworkChange()；</li>
 *   <li>{@link #addEventListener}：注册监听。</li>
 * </ul>
 *
 * <p>静态状态：lastActiveNetworkInfo / lastConnected 供跨实例判断。
 *
 * <p>可读化说明：原字段 context/eventListenerList、内部接口 Event 已语义化。
 */
public class ConnectivityChangeObserver {

    /** 日志 TAG。 */
    public static final String TAG = "ConnectivityChangeObserver";

    /** 上次网络信息（原 lastActiveNetworkInfo）。 */
    public static NetworkInfo lastActiveNetworkInfo = null;

    /** 上次是否已连接（原 lastConnected）。 */
    public static boolean lastConnected = true;

    /** 应用上下文。 */
    public Context context;

    /** 网络变化监听者（原 eventListenerList）。 */
    private final ArrayList<Event> listeners = new ArrayList<>();

    /** 网络变化监听接口（原内部接口 Event）。 */
    public interface Event {
        /** 网络发生变化。 */
        void onNetworkChange();
    }

    public ConnectivityChangeObserver(Context context) {
        this.context = context;
    }

    /** 注册监听。 */
    public void addEventListener(Event event) {
        if (this.listeners != null) {
            this.listeners.add(event);
        }
    }

    /**
     * 检查网络变化（原方法 checkConnect）：
     * <pre>
     * 后台线程执行：
     *   networkInfo == null → 清空旧值 + 回调
     *   非 CONNECTED → 若上次已连接则清空旧值 + 回调 + lastConnected=false
     *   CONNECTED → isNetworkChange() 为 true 则回调 + lastConnected=true
     * </pre>
     */
    public void checkConnect(final NetworkInfo networkInfo) {
        GlobalExecutorService.lightExecutorService().execute(new Runnable() {
            @Override
            public void run() {
                boolean connected;
                if (networkInfo == null) {
                    ConnectivityChangeObserver.lastActiveNetworkInfo = null;
                    ConnectivityChangeObserver.this.onNetworkChange();
                    return;
                }
                if (networkInfo.getDetailedState() != NetworkInfo.DetailedState.CONNECTED) {
                    if (ConnectivityChangeObserver.lastConnected) {
                        ConnectivityChangeObserver.lastActiveNetworkInfo = null;
                    }
                    ConnectivityChangeObserver.this.onNetworkChange();
                    connected = false;
                } else {
                    if (ConnectivityChangeObserver.this.isNetworkChange(networkInfo)) {
                        ConnectivityChangeObserver.this.onNetworkChange();
                    }
                    connected = true;
                }
                ConnectivityChangeObserver.lastConnected = connected;
            }
        });
    }

    /**
     * 是否发生网络变化（原方法 isNetworkChange）：
     * <pre>
     * 两者 extraInfo 均非空且相等 + subtype/type 相同 → 未变化
     * 两者 extraInfo 均空 + subtype/type 相同 → 未变化
     * 其他 → 更新 lastActiveNetworkInfo 视为变化
     * </pre>
     */
    public boolean isNetworkChange(NetworkInfo networkInfo) {
        try {
            NetworkInfo previous = lastActiveNetworkInfo;
            if (previous != null && previous.getExtraInfo() != null
                    && networkInfo.getExtraInfo() != null
                    && TextUtils.equals(previous.getExtraInfo(), networkInfo.getExtraInfo())
                    && previous.getSubtype() == networkInfo.getSubtype()
                    && previous.getType() == networkInfo.getType()) {
                return false;
            }
            if (previous != null && previous.getExtraInfo() == null
                    && networkInfo.getExtraInfo() == null
                    && previous.getSubtype() == networkInfo.getSubtype()
                    && previous.getType() == networkInfo.getType()) {
                OKLog.d("ConnectivityChangeObserver", "Same Network, do not NetworkChanged");
                return false;
            }
            lastActiveNetworkInfo = networkInfo;
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /** 通知全部监听者（原方法 onNetworkChange）。 */
    public void onNetworkChange() {
        ArrayList<Event> listeners = this.listeners;
        if (listeners == null) {
            return;
        }
        for (Event event : listeners) {
            if (event != null) {
                event.onNetworkChange();
            }
        }
    }
}
