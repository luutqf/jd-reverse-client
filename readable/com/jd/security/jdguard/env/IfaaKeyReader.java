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

/**
 * IFAA 密钥读取（原混淆类 {@code zs.e0}，170 行）。
 *
 * <p>JDG EVA **IFAA（互联网金融身份认证联盟）指纹密钥读取**：
 * <ol>
 *   <li>绑定 `org.ifaa.aidl.manager.IfaaManagerService`；</li>
 *   <li>Parcel 事务 4：writeInterfaceToken + byte[16]（[12]=1）→ transact；</li>
 *   <li>解析返回 byte[]：前 4 字节=0（status），次 4 字节=长度，后 8 字节起=key hex；</li>
 *   <li>等待 latch 2s，返回 key 字符串（16 进制）。</li>
 * </ol>
 *
 * <p>单例：{@link #getInstance()}。用于检测 IFAA 指纹能力/密钥一致性（风控设备指纹一部分）。
 *
 * <p>可读化说明：原字段 field75287…field75293、内部类 a/b、方法 e/f/g/h/i/j/k/l 已语义化。
 */
public class IfaaKeyReader {

    /** IFAA 密钥（原 field75287）。 */
    private volatile String key;

    /** 已启动标记（原 field75288）。 */
    private final AtomicBoolean started = new AtomicBoolean(false);

    /** 等待 latch（原 field75289）。 */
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
                        readKey(binder);
                    } catch (Throwable unused) {
                    }
                    IfaaKeyReader.this.latch.countDown();
                }
            });
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            IfaaKeyReader.this.latch.countDown();
        }
    }

    /** 单例持有（原内部类 b）。 */
    private static final class Holder {
        static final IfaaKeyReader INSTANCE = new IfaaKeyReader();
    }

    /** 单例（原方法 g）。 */
    public static IfaaKeyReader getInstance() {
        return Holder.INSTANCE;
    }

    /** 绑定服务（原私有方法 f）。 */
    private void bindService(Context context, ExecutorService executor) {
        Intent intent = new Intent("org.ifaa.aidl.manager.IfaaManagerService");
        intent.setPackage("org.ifaa.aidl.manager");
        try {
            if (!context.bindService(intent, new Connection(executor, context), 1)) {
                this.latch.countDown();
            }
        } catch (Throwable unused) {
            this.latch.countDown();
        }
    }

    /** 读取密钥（原私有方法 e）：Parcel 事务 4。 */
    private void readKey(IBinder binder) {
        try {
            byte[] request = new byte[16];
            request[12] = 1;
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken("org.ifaa.aidl.manager.IfaaManagerService");
                data.writeByteArray(request);
                binder.transact(4, data, reply, 0);
                reply.readException();
                String value = decodeKey(reply.createByteArray());
                if (value != null) {
                    this.key = value;
                }
            } finally {
                data.recycle();
                reply.recycle();
            }
        } catch (Throwable unused) {
        }
    }

    /** 解析密钥（原私有方法 j）：status(4B)+length(4B)+hex。 */
    private static String decodeKey(byte[] data) {
        if (data == null || data.length < 8 || readInt(data, 0) != 0) {
            return null;
        }
        int length = readInt(data, 4);
        if (length <= 0 || data.length < length + 8) {
            return null;
        }
        StringBuilder sb = new StringBuilder(length * 2);
        for (int i = 8; i < length + 8; i++) {
            sb.append(String.format("%02x", Integer.valueOf(data[i] & 0xFF)));
        }
        return sb.toString();
    }

    /** 小端 int（原私有方法 k）。 */
    private static int readInt(byte[] data, int offset) {
        return ((data[offset + 3] & 255) << 24) | (data[offset] & 255)
                | ((data[offset + 1] & 255) << 8) | ((data[offset + 2] & 255) << 16);
    }

    /** 等待并取密钥（原方法 h）：latch 2s。 */
    public String get() {
        try {
            this.latch.await(2000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
        return this.key;
    }

    /** 启动（原方法 l）。 */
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
                if (context == null) {
                    latch.countDown();
                    return;
                }
                try {
                    bindService(context, executor);
                } catch (Throwable unused) {
                    latch.countDown();
                }
            }
        });
    }
}
