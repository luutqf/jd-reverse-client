package com.jd.security.jdguard.eva.scanner.env;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import qs.j;

/**
 * 逆向注释：`com/jd/security/jdguard/eva/scanner/env/SSOReceiver.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>b</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onReceive</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SSOReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile SSOReceiver sSOReceiverField;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicBoolean atomicBooleanField2 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j jField;

    private SSOReceiver(j jVar) {
        this.jField = jVar;
    }

    public static SSOReceiver getAByJ(j jVar) {
        if (sSOReceiverField == null) {
            synchronized (SSOReceiver.class) {
                try {
                    if (sSOReceiverField == null) {
                        sSOReceiverField = new SSOReceiver(jVar);
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return sSOReceiverField;
    }

    public void getBByContext(Context context) {
        if (context != null && this.atomicBooleanField2.compareAndSet(false, true)) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.jingdong.action.user.login.in");
            if (Build.VERSION.SDK_INT >= 34) {
                context.registerReceiver(this, intentFilter, 4);
            } else {
                context.registerReceiver(this, intentFilter);
            }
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
            if (action.equals("com.jingdong.action.user.login.in") && (extras = intent.getExtras()) != null) {
                int index = extras.getInt("type", -1);
                if (index == 1) {
                    this.jField.c();
                } else if (index == 0) {
                    this.jField.f();
                } else if (index == 2) {
                    this.jField.e();
                }
            }
        }
    }
}
