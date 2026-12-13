package com.jd.security.jdguard.env;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcel;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * SKMS 指纹信息读取（原混淆类 {@code zs.i0}，177 行）。
 *
 * <p>JDG EVA 的 **SKMS（Security Key Management Service）指纹读取**：
 * <ol>
 *   <li>绑定 `com.skms.android.agent.SKMSAgentService`；</li>
 *   <li>对 4 个操作码 {103, 104, 106, 107} 逐个 Parcel 事务 1；</li>
 *   <li>每个事务写入：token + int(1) + 操作码 + 5 个 null 字符串 + 5 组类型化数组；</li>
 *   <li>解析返回 String → {"1": 结果103, "2": 结果104, "3": 结果106, "4": 结果107}。</li>
 * </ol>
 *
 * <p>单例：{@link #getInstance()}。用于检测安全键盘/指纹 SDK（SKMS）状态。
 *
 * <p>可读化说明：原字段 field75307…field75314、内部类 a/b、方法 e/f/g/h/i/j 已语义化。
 */
public class SkmsFingerprintReader {

    /** SKMS 操作码（原 field75307）。 */
    private static final int[] OPERATIONS = {103, 104, 106, 107};

    /** 读取结果（原 field75308）。 */
    private volatile JSONObject result;

    /** 已启动标记（原 field75309）。 */
    private final AtomicBoolean started = new AtomicBoolean(false);

    /** 等待 latch（原 field75310）。 */
    private final CountDownLatch latch = new CountDownLatch(1);

    /** ServiceConnection（原内部类 a）。 */
    class Connection implements ServiceConnection {
        private final ExecutorService executor;
        private final Context context;

        Connection(ExecutorService executor, Context context) {
            this.executor = executor;
            this.context = context;
        }

        @Override
        public void onServiceConnected(ComponentName name, IBinder binder) {
            this.executor.submit(new Runnable() {
                @Override
                public void run() {
                    try {
                        readAll(binder);
                    } catch (Throwable unused) {
                    }
                    SkmsFingerprintReader.this.latch.countDown();
                }
            });
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            SkmsFingerprintReader.this.latch.countDown();
        }
    }

    /** 单例持有（原内部类 b）。 */
    private static final class Holder {
        static final SkmsFingerprintReader INSTANCE = new SkmsFingerprintReader();
    }

    /** 单例（原方法 f）。 */
    public static SkmsFingerprintReader getInstance() {
        return Holder.INSTANCE;
    }

    /** 绑定服务（原私有方法 h）。 */
    private void bindService(Context context, ExecutorService executor) {
        if (context == null) {
            this.latch.countDown();
            return;
        }
        Intent intent = new Intent("com.skms.android.agent.SKMSAgentService");
        intent.setComponent(new ComponentName("com.skms.android.agent",
                "com.skms.android.agent.SKMSAgentService"));
        try {
            if (!context.bindService(intent, new Connection(executor, context), 1)) {
                this.latch.countDown();
            }
        } catch (Throwable unused) {
            this.latch.countDown();
        }
    }

    /** 逐个操作读取（原私有方法 e）。 */
    private void readAll(IBinder binder) {
        try {
            JSONObject json = new JSONObject();
            int index = 0;
            for (int operation : OPERATIONS) {
                String value = transact(binder, operation);
                index++;
                json.put(String.valueOf(index), value == null ? "" : value);
            }
            this.result = json;
        } catch (Throwable unused) {
        }
    }

    /** 单次事务（原私有方法 j）：Parcel 事务 1。 */
    private String transact(IBinder binder, int operation) {
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        try {
            data.writeInterfaceToken("com.skms.android.agent.SKMSAgent");
            data.writeInt(1);
            data.writeInt(operation);
            data.writeString(null);
            data.writeString(null);
            data.writeString(null);
            data.writeString(null);
            data.writeStringArray(new String[5]);
            data.writeIntArray(new int[5]);
            data.writeDoubleArray(new double[5]);
            data.writeBooleanArray(new boolean[5]);
            if (binder.transact(1, data, reply, 0)) {
                reply.readException();
                return reply.readString();
            }
        } catch (Throwable unused) {
        } finally {
            data.recycle();
            reply.recycle();
        }
        return null;
    }

    /** 等待并取结果（原方法 g）。 */
    public JSONObject get() {
        try {
            this.latch.await(2000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
        return this.result;
    }

    /** 启动（原方法 i）。 */
    public void start(final Context context, final ExecutorService executor) {
        if (!this.started.compareAndSet(false, true)) {
            return;
        }
        if (executor == null) {
            this.started.set(false);
            return;
        }
        executor.submit(new Runnable() {
            @Override
            public void run() {
                bindService(context, executor);
            }
        });
    }
}
