package com.jingdong.common.login;

import android.util.Pair;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;

/**
 * 登录观察者管理（原混淆类 {@code com.jingdong.common.login.LoginObserverManager}，96 行）。
 *
 * <p>维护一组 `(ILogin, source)` 回调：
 * <ul>
 *   <li>{@link #registerLoginListener(ILogin, String)}：登录前注册；</li>
 *   <li>{@link #notifyLoginSuccess()}：登录成功后逐个回调 {@link ILogin#onSuccess(String)} 并清空；</li>
 *   <li>{@link #unRegisterLoginListener()}：登录取消时，对实现了 {@link ICancelLogin} 且仍未登录的回调
 *       {@link ICancelLogin#onCancel(String)} 并清空。</li>
 * </ul>
 *
 * <p>线程安全：所有操作 synchronized(lock)。用于弹窗登录/登录页返回后恢复调用方后续流程。
 */
public class LoginObserverManager {

    private static final String TAG = "WJLoginLoginObserverManager";

    private static LoginObserverManager instance;

    /** 等待登录结果的回调队列（原 iLogins）。 */
    private ArrayList<Pair<ILogin, String>> iLogins = new ArrayList<>();

    private final Object lock = new Object();

    private LoginObserverManager() {
    }

    public static synchronized LoginObserverManager getInstance() {
        if (instance == null) {
            instance = new LoginObserverManager();
        }
        return instance;
    }

    /** 通知登录成功（原方法 notifyLoginSuccess）。 */
    public void notifyLoginSuccess() {
        if (this.iLogins == null || this.iLogins.isEmpty()) {
            return;
        }
        synchronized (this.lock) {
            for (int i = 0; i < this.iLogins.size(); i++) {
                Pair<ILogin, String> pair = this.iLogins.get(i);
                ILogin login = pair.first;
                String source = pair.second == null ? "" : pair.second;
                if (login != null) {
                    login.onSuccess(source);
                    if (OKLog.D) {
                        OKLog.d(TAG, "log in success!!");
                    }
                }
            }
            this.iLogins.clear();
        }
    }

    /** 注册登录回调（原方法 registerLoginListener）。 */
    public void registerLoginListener(ILogin login, String source) {
        if (OKLog.D) {
            OKLog.d(TAG, " registerLoginListener");
        }
        if (source == null) {
            source = "";
        }
        if (this.iLogins == null || login == null) {
            return;
        }
        synchronized (this.lock) {
            this.iLogins.add(new Pair<>(login, source));
        }
    }

    /** 登录取消通知（原方法 unRegisterLoginListener）。 */
    public void unRegisterLoginListener() {
        if (this.iLogins == null) {
            return;
        }
        synchronized (this.lock) {
            for (int i = 0; i < this.iLogins.size(); i++) {
                Pair<ILogin, String> pair = this.iLogins.get(i);
                ILogin login = pair.first;
                String source = pair.second == null ? "" : pair.second;
                if (login instanceof ICancelLogin && !LoginUserBase.hasLogin()) {
                    ((ICancelLogin) login).onCancel(source);
                    if (OKLog.D) {
                        OKLog.d(TAG, "log in cancel!!");
                    }
                }
            }
            this.iLogins.clear();
        }
    }
}
