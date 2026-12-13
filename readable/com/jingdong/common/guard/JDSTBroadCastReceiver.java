package com.jingdong.common.guard;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.jd.security.jdguard.sdk.JdGuardInitializer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import qs.b;

/**
 * 逆向注释：`com/jingdong/common/guard/JDSTBroadCastReceiver.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ACTION_SSO_DLB`、`ACTION_SSO_TYPE_A2`、`ACTION_SSO_TYPE_ADD`、`ACTION_SSO_TYPE_LOGIN`、`ACTION_SSO_TYPE_LOGOUT`、`ACTION_SSO_TYPE_REMOVE`、`ACTION_SSO_TYPE_SWITCH`。
 *
 * <h3>成员方法（12 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>clearDlb</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>onA2refresh</code></td><td>6</td></tr>
 * <tr><td>4</td><td>private</td><td><code>onAdd</code></td><td>6</td></tr>
 * <tr><td>5</td><td>private</td><td><code>onLogin</code></td><td>4</td></tr>
 * <tr><td>6</td><td>private</td><td><code>onLogout</code></td><td>2</td></tr>
 * <tr><td>7</td><td>private</td><td><code>onRemove</code></td><td>2</td></tr>
 * <tr><td>8</td><td>private</td><td><code>onSwitch</code></td><td>5</td></tr>
 * <tr><td>9</td><td>private</td><td><code>saveDlb</code></td><td>5</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onReceive</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>register</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>unregister</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDSTBroadCastReceiver extends BroadcastReceiver {
    public static final String ACTION_SSO_DLB = "login_jdst_action";
    public static final int ACTION_SSO_TYPE_A2 = 2;
    public static final int ACTION_SSO_TYPE_ADD = 6;
    public static final int ACTION_SSO_TYPE_LOGIN = 1;
    public static final int ACTION_SSO_TYPE_LOGOUT = 3;
    public static final int ACTION_SSO_TYPE_REMOVE = 5;
    public static final int ACTION_SSO_TYPE_SWITCH = 4;
    private static final String BUNDLE_DLB_KEY_APPID = "appId";
    private static final String BUNDLE_DLB_KEY_CURR_A2 = "currentA2";
    private static final String BUNDLE_DLB_KEY_CURR_PIN = "currentPin";
    private static final String BUNDLE_DLB_KEY_JDST = "jdst";
    private static final String BUNDLE_DLB_KEY_PRE_A2 = "previousA2";
    private static final String BUNDLE_DLB_KEY_PRE_PIN = "previousPin";
    private static final String TAG = "DLB";
    private static volatile JDSTBroadCastReceiver instance;
    private AtomicBoolean mRegistered = new AtomicBoolean(false);

    private boolean clearDlb(String text2) {
        try {
            b bVarF = a.f();
            if (bVarF == null) {
                return false;
            }
            return bVarF.clear(text2);
        } catch (Exception unused) {
            return false;
        }
    }

    public static JDSTBroadCastReceiver getInstance() {
        if (instance == null) {
            synchronized (JDSTBroadCastReceiver.class) {
                try {
                    if (instance == null) {
                        instance = new JDSTBroadCastReceiver();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    private void onA2refresh(String text2, String text22, String text3, String text4, String text5, String text6) {
        boolean zSaveDlb = saveDlb(text2, text22, text5, true, text6);
        if (!zSaveDlb) {
            zSaveDlb = saveDlb(text2, text22, text5, true, text6);
        }
        bt.b.b("[3285] onA2Refresh[%s] -> cpin=[%s] ca2=[%s] ppin=[%s] pa2=[%s] dlb=[%s]", Boolean.valueOf(zSaveDlb), text2, text22, text3, text4, text5);
    }

    private void onAdd(String text2, String text22, String text3, String text4, String text5, String text6) {
        boolean zSaveDlb = saveDlb(text2, text22, text5, true, text6);
        if (!zSaveDlb) {
            zSaveDlb = saveDlb(text2, text22, text5, true, text6);
        }
        bt.b.b("[3285] onAdd[%s] -> cpin=[%s] ca2=[%s] dlb=[%s]", Boolean.valueOf(zSaveDlb), text2, text22, text5);
    }

    private void onLogin(String text2, String text22, String text3, String text4) {
        boolean zSaveDlb = saveDlb(text2, text22, text3, true, text4);
        if (!zSaveDlb) {
            zSaveDlb = saveDlb(text2, text22, text3, true, text4);
        }
        bt.b.b("[3285] onLogin[%s] -> cpin=[%s] ca2=[%s] dlb=[%s]", Boolean.valueOf(zSaveDlb), text2, text22, text3);
    }

    private void onLogout(String text2, String text22) {
        boolean zClearDlb = clearDlb(text2);
        if (!zClearDlb) {
            zClearDlb = clearDlb(text2);
        }
        bt.b.b("[3285] onLogout[%s] -> cpin=[%s] ca2=[%s]", Boolean.valueOf(zClearDlb), text2, text22);
    }

    private void onRemove(String text2, String text22) {
        boolean zClearDlb = clearDlb(text2);
        if (!zClearDlb) {
            zClearDlb = clearDlb(text2);
        }
        bt.b.b("[3285] onRemove[%s] -> cpin=[%s] ca2=[%s]", Boolean.valueOf(zClearDlb), text2, text22);
    }

    private void onSwitch(String text2, String text22, String text3, String text4, String text5) {
        boolean zSaveDlb = saveDlb(text2, text22, null, true, text5);
        if (!zSaveDlb) {
            zSaveDlb = saveDlb(text2, text22, null, true, text5);
        }
        bt.b.b("[3285] onSwitch[%s] -> cpin=[%s] ca2=[%s] ppin=[%s] pa2=[%s]", Boolean.valueOf(zSaveDlb), text2, text22, text3, text4);
    }

    private boolean saveDlb(String text2, String text22, @Nullable String text3, boolean flag, String text4) {
        try {
            b bVarF = a.f();
            if (bVarF == null) {
                return false;
            }
            if (TextUtils.isEmpty(text3)) {
                return bVarF.j(text2, text22, text3, flag, text4);
            }
            String strOptString = new JSONObject(text3).optString(BUNDLE_DLB_KEY_JDST);
            if (TextUtils.isEmpty(strOptString)) {
                return false;
            }
            return bVarF.j(text2, text22, strOptString, flag, text4);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            action.hashCode();
            if (action.equals(ACTION_SSO_DLB) && (extras = intent.getExtras()) != null) {
                String string = extras.getString("type", "-1");
                if (bt.a.l(string)) {
                    int index = Integer.parseInt(string);
                    String string2 = extras.getString(BUNDLE_DLB_KEY_PRE_PIN, "");
                    String string3 = extras.getString(BUNDLE_DLB_KEY_PRE_A2, "");
                    String string4 = extras.getString(BUNDLE_DLB_KEY_CURR_PIN, "");
                    String string5 = extras.getString(BUNDLE_DLB_KEY_CURR_A2, "");
                    String string6 = extras.getString(BUNDLE_DLB_KEY_JDST);
                    String string7 = extras.getString("appId");
                    bt.b.a("wxResponseReceiver onReceive type =" + string + " jdst=" + string6 + " previousPin=" + string2 + " previousA2=" + string3 + " currentPin=" + string4 + " currentA2=" + string5 + " appId=" + string7);
                    switch (index) {
                        case 1:
                            onLogin(string4, string5, string6, string7);
                            break;
                        case 2:
                            onA2refresh(string4, string5, string2, string3, string6, string7);
                            break;
                        case 3:
                            onLogout(string4, string5);
                            break;
                        case 4:
                            onSwitch(string4, string5, string2, string3, string7);
                            break;
                        case 5:
                            onRemove(string4, string5);
                            break;
                        case 6:
                            onAdd(string4, string5, string2, string3, string6, string7);
                            break;
                    }
                }
            }
        }
    }

    public void register(Context context) {
        if (context == null) {
            bt.b.a("[3285] SSOReceiver -> 开启SSO监控失败，context 是null");
            return;
        }
        if (this.mRegistered.compareAndSet(false, true)) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(ACTION_SSO_DLB);
            bt.b.a("[3285] SSOReceiver -> 开启SSO监控");
            if (Build.VERSION.SDK_INT >= 34) {
                context.registerReceiver(this, intentFilter, 4);
            } else {
                context.registerReceiver(this, intentFilter);
            }
        }
    }

    public void unregister(Context context) {
        if (context != null && this.mRegistered.compareAndSet(true, false)) {
            bt.b.a("[3285] SSOReceiver -> 注销SSO监控");
            context.unregisterReceiver(this);
        }
    }
}
