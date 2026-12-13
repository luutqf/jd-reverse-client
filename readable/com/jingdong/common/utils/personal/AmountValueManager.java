package com.jingdong.common.utils.personal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.utils.PersonalPreferenceUtil;
import com.jingdong.sdk.oklog.OKLog;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/AmountValueManager.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onReceive</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>objectEquals</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>updateAmountShowStatus</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>changeAmountValueState</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>clearListener</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isShowAmountValue</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>notifyChangeList</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>register</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>registerLoginAndExitReceiver</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>unregister</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>unregisterLoginAndExitReceiver</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>clearListener</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AmountValueManager {
    private static String TAG = "AmountValueManager";
    private final Map<String, IAmountValueChanged> changedList;
    private boolean isShowAmount;
    private final ReentrantReadWriteLock lock;
    private final BroadcastReceiver loginAndExitReceiver;

    private static class AmountValueManagerHolder {
        private static final AmountValueManager INSTANCE = new AmountValueManager();

        private AmountValueManagerHolder() {
        }
    }

    public interface IAmountValueChanged {
        void onAmountStateChanged(boolean flag);
    }

    private AmountValueManager() {
        this.lock = new ReentrantReadWriteLock();
        this.changedList = new IdentityHashMap();
        this.loginAndExitReceiver = new BroadcastReceiver() { // from class: com.jingdong.common.utils.personal.AmountValueManager.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                if ("com.jingdong.action.user.login.in".equals(action) || "com.jingdong.action.user.login.out".equals(action)) {
                    AmountValueManager.this.updateAmountShowStatus();
                }
            }
        };
        try {
            this.isShowAmount = PersonalPreferenceUtil.getAmountValueShowFlag();
        } catch (Throwable unused) {
        }
    }

    public static AmountValueManager getInstance() {
        return AmountValueManagerHolder.INSTANCE;
    }

    private boolean objectEquals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAmountShowStatus() {
        this.isShowAmount = LoginUserBase.hasLogin() ? PersonalPreferenceUtil.getAmountValueShowFlag() : true;
    }

    public void changeAmountValueState(boolean flag) {
        this.isShowAmount = flag;
        PersonalPreferenceUtil.setAmountValueShowFlag(flag);
        notifyChangeList(flag);
    }

    public void clearListener() {
        clearListener("new_wallet");
    }

    public boolean isShowAmountValue() {
        return this.isShowAmount;
    }

    public void notifyChangeList(boolean flag) {
        for (Map.Entry<String, IAmountValueChanged> entry : this.changedList.entrySet()) {
            if (entry != null) {
                entry.getValue().onAmountStateChanged(flag);
            }
        }
    }

    public void register(String text2, IAmountValueChanged iAmountValueChanged) {
        this.lock.writeLock().lock();
        try {
            Map<String, IAmountValueChanged> map = this.changedList;
            if (map != null && !map.containsValue(iAmountValueChanged)) {
                this.changedList.put(text2, iAmountValueChanged);
            }
        } finally {
            this.lock.writeLock().unlock();
        }
    }

    public void registerLoginAndExitReceiver(Context context) {
        if (context == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.jingdong.action.user.login.in");
        intentFilter.addAction("com.jingdong.action.user.login.out");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.loginAndExitReceiver, intentFilter, 4);
            } else {
                context.registerReceiver(this.loginAndExitReceiver, intentFilter);
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, "AmountValueManager-registerLoginAndExitReceiver: " + error2);
            }
        }
    }

    public void unregister(String text2, IAmountValueChanged iAmountValueChanged) {
        Map<String, IAmountValueChanged> map;
        if (TextUtils.isEmpty(text2) || (map = this.changedList) == null) {
            return;
        }
        Iterator<Map.Entry<String, IAmountValueChanged>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, IAmountValueChanged> next = it.next();
            if (next.getKey().equals(text2) && objectEquals(next.getValue(), iAmountValueChanged)) {
                it.remove();
                return;
            }
        }
    }

    public void unregisterLoginAndExitReceiver(Context context) {
        if (context == null) {
            return;
        }
        try {
            context.unregisterReceiver(this.loginAndExitReceiver);
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, "AmountValueManager-unregisterLoginAndExitReceiver: " + error2);
            }
        }
    }

    public void clearListener(String text2) {
        this.lock.readLock().lock();
        try {
            Map<String, IAmountValueChanged> map = this.changedList;
            if (map != null) {
                Iterator<Map.Entry<String, IAmountValueChanged>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getKey().equals(text2)) {
                        it.remove();
                    }
                }
            }
        } finally {
            this.lock.readLock().unlock();
        }
    }
}
