package com.jingdong.common.login;

import android.util.Pair;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;

/**
 * 注册观察者管理（原混淆类 {@code com.jingdong.common.login.RegistObserverManager}，96 行）。
 *
 * <p>与 {@link LoginObserverManager} 同构，但用于**注册**流程：
 * <ul>
 *   <li>{@link #registerRegistListener(IRegist, String)}：注册前登记；</li>
 *   <li>{@link #notifyRegistSuccess()}：注册成功后逐个 {@link IRegist#onSuccess(String)}；</li>
 *   <li>{@link #unRegisterRegistListener()}：注册取消时逐个 {@link IRegist#onCancel(String)}。</li>
 * </ul>
 *
 * <p>线程安全：synchronized(lock)。
 */
public class RegistObserverManager {

    private static final String TAG = "WJRegistObserverManager";

    private static RegistObserverManager instance;

    /** 等待注册结果的回调队列（原 iRegists）。 */
    private ArrayList<Pair<IRegist, String>> iRegists = new ArrayList<>();

    private final Object lock = new Object();

    public static synchronized RegistObserverManager getInstance() {
        if (instance == null) {
            instance = new RegistObserverManager();
        }
        if (OKLog.D) {
            OKLog.d(TAG, " RegistObserverManager getInstance()");
        }
        return instance;
    }

    /** 通知注册成功（原方法 notifyRegistSuccess）。 */
    public void notifyRegistSuccess() {
        if (this.iRegists == null || this.iRegists.isEmpty()) {
            return;
        }
        synchronized (this.lock) {
            for (int i = 0; i < this.iRegists.size(); i++) {
                Pair<IRegist, String> pair = this.iRegists.get(i);
                IRegist regist = pair.first;
                String source = pair.second == null ? "" : pair.second;
                if (regist != null) {
                    regist.onSuccess(source);
                    if (OKLog.D) {
                        OKLog.d(TAG, "regist success!!");
                    }
                }
            }
            this.iRegists.clear();
        }
    }

    /** 注册注册回调（原方法 registerRegistListener）。 */
    public void registerRegistListener(IRegist regist, String source) {
        if (OKLog.D) {
            OKLog.d(TAG, " registerRegistListener");
        }
        if (source == null) {
            source = "";
        }
        if (this.iRegists == null || regist == null) {
            return;
        }
        synchronized (this.lock) {
            this.iRegists.add(new Pair<>(regist, source));
        }
    }

    /** 注册取消通知（原方法 unRegisterRegistListener）。 */
    public void unRegisterRegistListener() {
        if (this.iRegists == null) {
            return;
        }
        synchronized (this.lock) {
            for (int i = 0; i < this.iRegists.size(); i++) {
                Pair<IRegist, String> pair = this.iRegists.get(i);
                IRegist regist = pair.first;
                String source = pair.second == null ? "" : pair.second;
                if (regist != null) {
                    regist.onCancel(source);
                    if (OKLog.D) {
                        OKLog.d(TAG, "regist cancel!!");
                    }
                }
            }
            this.iRegists.clear();
        }
    }
}
