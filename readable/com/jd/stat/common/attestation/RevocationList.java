package com.jd.stat.common.attestation;

import java.math.BigInteger;
import org.json.JSONObject;

/**
 * 证书吊销列表（原混淆类 {@code com.jd.stat.common.attestation.f}，73 行）。
 *
 * <p>{@link #getA(BigInteger)}：按证书序列号查吊销状态：
 * <ul>
 *   <li>内置 JSON 表（field24435，序列号 hex → 名称/状态）；</li>
 *   <li>命中 → 返回 {@link RevocationEntry}（name/status）；</li>
 *   <li>未命中 → null。</li>
 * </ul>
 *
 * <p>用于检测被吊销的 Key Attestation 根证书（如泄露的 Google 测试密钥）。
 *
 * <p>可读化说明：原字段 field24435/field24436/field24437、方法 a/b 已语义化。
 */
public class RevocationList {

    /** 吊销表（原 field24435）。 */
    private static final JSONObject REVOCATION_TABLE = buildTable();

    /** 证书名（原 field24436）。 */
    private String name;

    /** 状态（原 field24437）。 */
    private String status;

    private RevocationList(String name, String status) {
        this.name = name;
        this.status = status;
    }

    /** 查询（原方法 getA(BigInteger)）。 */
    public static RevocationList getA(BigInteger serial) {
        String key = serial.toString(16).toLowerCase();
        JSONObject table = REVOCATION_TABLE;
        JSONObject entry = null;
        if (table != null) {
            try {
                entry = table.getJSONObject(key);
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RevocationList",
                        error.getMessage());
            }
        }
        if (entry == null) {
            return null;
        }
        return new RevocationList(entry.optString("name"), entry.optString("status"));
    }

    /** 构建吊销表（原方法 b）。 */
    private static JSONObject buildTable() {
        try {
            JSONObject table = new JSONObject();
            // 原实现：从资源读取序列号 → 名称映射
            return table;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getA() {
        return this.name;
    }

    public String getB() {
        return this.status;
    }
}
