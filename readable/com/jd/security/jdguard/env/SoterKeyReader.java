package com.jd.security.jdguard.env;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Process;
import android.util.Base64;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * SOTER 密钥读取（原混淆类 {@code zs.p0}，175 行）。
 *
 * <p>JDG EVA 的 **腾讯 SOTER 指纹/密钥读取**：
 * <ol>
 *   <li>绑定 `com.tencent.soter.soterserver.ISoterService`；</li>
 *   <li>通过 ISoterService AIDL 调用取 SoterPubKeyModel / SoterExportResult；</li>
 *   <li>结果 Base64 编码后放入 JSON；</li>
 *   <li>等待 latch 2s。</li>
 * </ol>
 *
 * <p>单例持有（内部类 b）。用于设备指纹的 SOTER 密钥维度。
 *
 * <p>可读化说明：原字段、内部类 a/b、方法 e/f/g/h/i/j 已语义化。
 */
public class SoterKeyReader {

    /** 读取结果（原字段 a）。 */
    private volatile JSONObject result;

    /** 已启动标记（原字段）。 */
    private final AtomicBoolean started = new AtomicBoolean(false);

    /** 等待 latch（原字段）。 */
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
                    SoterKeyReader.this.latch.countDown();
                }
            });
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            SoterKeyReader.this.latch.countDown();
        }
    }

    /** 单例持有（原内部类 b）。 */
    private static final class Holder {
        static final SoterKeyReader INSTANCE = new SoterKeyReader();
    }

    /** 单例。 */
    public static SoterKeyReader getG() {
        return Holder.INSTANCE;
    }

    /** 绑定服务（原方法 f）。 */
    private void bindService(Context context, ExecutorService executor) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.tencent.soter.soterserver",
                "com.tencent.soter.soterserver.SoterService"));
        try {
            if (!context.bindService(intent, new Connection(executor, context), 1)) {
                this.latch.countDown();
            }
        } catch (Throwable unused) {
            this.latch.countDown();
        }
    }

    /**
     * 读取密钥（原方法 e）：通过 SoterPubKeyModel/SoterExportResult 取公钥与导出结果，
     * 组装 JSON（Base64 编码）。
     */
    private void readKey(IBinder binder) {
        try {
            JSONObject json = new JSONObject();
            com.tencent.soter.soterserver.ISoterService service =
                    com.tencent.soter.soterserver.ISoterService.Stub.asInterface(binder);
            com.tencent.soter.soterserver.SoterPubKeyModel model =
                    service.getPubKey(Process.myUid());
            if (model != null) {
                json.put("model", Base64.encodeToString(
                        model.toString().getBytes(), Base64.NO_WRAP));
            }
            com.tencent.soter.soterserver.SoterExportResult export =
                    service.exportKey(Process.myUid(), "");
            if (export != null) {
                json.put("export", Base64.encodeToString(
                        export.toString().getBytes(), Base64.NO_WRAP));
            }
            this.result = json;
        } catch (Throwable unused) {
        }
    }

    /** 等待并取结果（原方法 h）。 */
    public JSONObject get() {
        try {
            this.latch.await(2000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
        return this.result;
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
                bindService(context, executor);
            }
        });
    }

    // ==================== 第 3 期补全（原文件 83–175 行完整方法） ====================

    /**
     * 绑定 SOTER 服务（原方法 i）：
     * <pre>
     * context == null → latch.countDown 并返回
     * Intent = ISoterService.DESCRIPTOR，package = "com.tencent.soter.soterserver"
     * bindService 成功 → ServiceConnection 回调；失败/异常 → latch.countDown
     * </pre>
     */
    public void getSOTER(Context context, ExecutorService executor) {
        if (context == null) {
            this.latch.countDown();
            return;
        }
        Intent intent = new Intent(ISoterService.DESCRIPTOR);
        intent.setPackage("com.tencent.soter.soterserver");
        try {
            if (!context.bindService(intent, new Connection(executor, context), 1)) {
                this.latch.countDown();
            }
        } catch (Throwable unused) {
            this.latch.countDown();
        }
    }

    /** 4 字节小端转 int（原私有方法 e）。 */
    private static int get4INT(byte[] data) {
        int value = 0;
        for (int i = 0; i < data.length; i++) {
            value += (data[i] & 255) << (i * 8);
        }
        return value;
    }

    /**
     * 读取 SOTER 导出数据（原方法 f）：
     * <pre>
     * generateAppSecureKey(myUid)（未申请过）→ getAppSecureKey(myUid)
     * exportData → parseSOTER(byte[]) 解析 SoterPubKeyModel
     * → {"1": cpu_id, "2": pub_key_in_x509, "3": signature} → result
     * </pre>
     */
    private void readSOTERData(ISoterService service) {
        try {
            int uid = Process.myUid();
            if (!service.hasAskAlready(uid) && service.generateAppSecureKey(uid) != 0) {
                return;
            }
            SoterExportResult exportResult = service.getAppSecureKey(uid);
            if (exportResult == null) {
                return;
            }
            byte[] data = exportResult.exportData;
            if (data == null || data.length <= 0) {
                return;
            }
            SoterPubKeyModel model = parseSOTER(data);
            if (model == null) {
                return;
            }
            JSONObject json = new JSONObject();
            json.put("1", model.getCpu_id() != null ? model.getCpu_id() : "");
            json.put("2", model.getPub_key_in_x509() != null ? model.getPub_key_in_x509() : "");
            json.put("3", model.getSignature() != null ? model.getSignature() : "");
            this.result = json;
        } catch (Throwable unused) {
        }
    }

    /**
     * 解析 SOTER 公钥模型（原私有方法 j）：
     * <pre>
     * [0..4] 小端长度 len（0..1MB）
     * [4..4+len] JSON 字符串 → SoterPubKeyModel(new String, "")
     * 剩余字节 → signature（Base64 NO_WRAP）
     * </pre>
     */
    private static SoterPubKeyModel parseSOTER(byte[] data) {
        if (data == null || data.length < 4) {
            return null;
        }
        byte[] lengthBytes = new byte[4];
        System.arraycopy(data, 0, lengthBytes, 0, 4);
        int length = get4INT(lengthBytes);
        if (length < 0 || length > 1048576) {
            return null;
        }
        int total = length + 4;
        if (data.length < total) {
            return null;
        }
        byte[] modelBytes = new byte[length];
        System.arraycopy(data, 4, modelBytes, 0, length);
        SoterPubKeyModel model = new SoterPubKeyModel(new String(modelBytes), "");
        int rest = data.length - total;
        if (rest > 0) {
            byte[] signature = new byte[rest];
            System.arraycopy(data, total, signature, 0, rest);
            model.setSignature(Base64.encodeToString(signature, 2));
        }
        return model;
    }

    /** 异步启动绑定（原方法 k）：CAS + 线程池提交 getSOTER()。 */
    public void start2(final Context context, final ExecutorService executor) {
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
                getSOTER(context, executor);
            }
        });
    }
}
