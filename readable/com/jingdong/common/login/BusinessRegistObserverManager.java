package com.jingdong.common.login;

import android.text.TextUtils;
import android.util.Pair;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * 业务注册观察者管理（原混淆类 {@code com.jingdong.common.login.BusinessRegistObserverManager}，167 行）。
 *
 * <p>继承 {@link RegistObserverManager}，但回调类型是 {@link IBusinessRegist}，
 * 并额外提供 fail/clear 能力：
 * <ul>
 *   <li>{@link #notifyRegistSuccess()}：注册成功 → 全部 {@code onSuccess(source)}；</li>
 *   <li>{@link #failRegistListener()}：注册失败 → 全部 {@code onFail(source)}；</li>
 *   <li>{@link #unRegisterRegistListener()}：注册取消 → 全部 {@code onCancel(source)}；</li>
 *   <li>{@link #clearRegistListener()}：直接清空；</li>
 *   <li>{@link #clearRegistListener(String tag)}：按 source/tag 精确移除。</li>
 * </ul>
 *
 * <p>线程安全：synchronized(lock)。用于业务侧（如企业注册）注册流程回调。
 */
public class BusinessRegistObserverManager extends RegistObserverManager {

    private static final String TAG = "BusinessRegistObserverManager";

    private static BusinessRegistObserverManager instance;

    /** 业务注册回调队列（原 iRegists）。 */
    private ArrayList<Pair<IBusinessRegist, String>> iRegists = new ArrayList<>();

    private final Object lock = new Object();

    public static synchronized BusinessRegistObserverManager getInstance() {
        if (instance == null) {
            instance = new BusinessRegistObserverManager();
        }
        return instance;
    }

    /** 清空所有回调（原方法 clearRegistListener()）。 */
    public void clearRegistListener() {
        if (OKLog.D) {
            OKLog.d(TAG, "clearRegistListener!!");
        }
        if (this.iRegists == null || this.iRegists.isEmpty()) {
            return;
        }
        synchronized (this.lock) {
            this.iRegists.clear();
        }
    }

    /** 注册失败通知（原方法 failRegistListener）。 */
    public void failRegistListener() {
        if (this.iRegists == null) {
            return;
        }
        synchronized (this.lock) {
            for (int i = 0; i < this.iRegists.size(); i++) {
                Pair<IBusinessRegist, String> pair = this.iRegists.get(i);
                IBusinessRegist regist = pair.first;
                String source = pair.second == null ? "" : pair.second;
                if (regist != null) {
                    regist.onFail(source);
                    if (OKLog.D) {
                        OKLog.d(TAG, "regist fail!!");
                    }
                }
            }
            this.iRegists.clear();
        }
    }

    /** 注册成功通知（原方法 notifyRegistSuccess）。 */
    @Override
    public void notifyRegistSuccess() {
        if (this.iRegists == null || this.iRegists.isEmpty()) {
            return;
        }
        synchronized (this.lock) {
            for (int i = 0; i < this.iRegists.size(); i++) {
                Pair<IBusinessRegist, String> pair = this.iRegists.get(i);
                IBusinessRegist regist = pair.first;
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

    /** 注册回调（原方法 registerRegistListener）。 */
    public void registerRegistListener(IBusinessRegist regist, String source) {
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
    @Override
    public void unRegisterRegistListener() {
        if (this.iRegists == null) {
            return;
        }
        synchronized (this.lock) {
            for (int i = 0; i < this.iRegists.size(); i++) {
                Pair<IBusinessRegist, String> pair = this.iRegists.get(i);
                IBusinessRegist regist = pair.first;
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

    /** 按 tag 精确移除（原方法 clearRegistListener(String)）。 */
    public void clearRegistListener(String tag) {
        if (OKLog.D) {
            OKLog.d(TAG, "clearRegistListener!! tag=" + tag);
        }
        if (this.iRegists == null) {
            return;
        }
        synchronized (this.lock) {
            Iterator<Pair<IBusinessRegist, String>> it = this.iRegists.iterator();
            while (it.hasNext()) {
                Pair<IBusinessRegist, String> pair = it.next();
                String source = pair.second == null ? "" : pair.second;
                if (!TextUtils.isEmpty(tag) && TextUtils.equals(tag, source)) {
                    if (OKLog.D) {
                        OKLog.d(TAG, "clearRegistListener!! remove");
                    }
                    it.remove();
                }
            }
        }
    }
}
