package com.jingdong.jdsdk.auraSetting;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/jdsdk/auraSetting/b.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`intField3`、`stringField3`、`longField`、`stringField4`。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>dWrapper3</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>b</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>dWrapper2</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>d</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>e</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>f</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>g</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getBundleDownloadOrder</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getBundleNameFromBundleId</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getBundleNameFromUpdateID</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getUpdateIdFromBundleName</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>h</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>i</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
class dWrapper implements d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static String field40314 = "key_switch_default_value_1";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static String field40315 = "key_switch_default_value_2";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static String field40316 = "key_switch_default_value_3";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static String field40317 = "key_switch_max_value";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static String field40318 = "key_switch_min_value";

    /* JADX INFO: renamed from: dWrapper3, reason: collision with root package name */
    private List<dWrapper3> listField = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Long> longField = new HashMap();

    /* JADX INFO: renamed from: dWrapper2, reason: collision with root package name */
    private Map<Integer, dWrapper3> dWrapper3Field = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, dWrapper3> dWrapper3Field2 = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, dWrapper3> dWrapper3Field3 = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<Long, dWrapper3> dWrapper3Field4 = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] stringField2 = new String[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<String> listField2 = new ArrayList();

    private class dWrapper3 {

        /* JADX INFO: renamed from: dWrapper3, reason: collision with root package name */
        public int intField3;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String stringField3;

        /* JADX INFO: renamed from: dWrapper2, reason: collision with root package name */
        public long longField;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String stringField4;

        public dWrapper3(int index, String text, long value, String text2) {
            this.intField3 = index;
            this.stringField3 = text;
            this.longField = value;
            this.stringField4 = text2;
        }
    }

    dWrapper() {
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String[] dWrapper3() {
        return this.stringField2;
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getBByLong(long value) {
        return value & 8070450532247928832L;
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String dWrapper2(long value) {
        if (this.dWrapper3Field4.get(Long.valueOf(value)) == null) {
            return null;
        }
        return this.dWrapper3Field4.get(Long.valueOf(value)).stringField3;
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getDByLong(long value) {
        Map<String, Long> map;
        String text;
        long jB = getBByLong(value);
        long jLongValue = this.longField.get(field40315).longValue();
        if (0 == jB || 1152921504606846976L == jB) {
            map = this.longField;
            text = field40314;
        } else if (AuraBundleInfos.AURA_MASK_SWITCH_TYPE_2 == jB) {
            map = this.longField;
            text = field40315;
        } else {
            if (AuraBundleInfos.AURA_MASK_SWITCH_TYPE_3 != jB) {
                return jLongValue;
            }
            map = this.longField;
            text = field40316;
        }
        return map.get(text).longValue();
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public Set<String> getE() {
        return this.dWrapper3Field3.keySet();
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getF() {
        return this.longField.get(field40318).longValue();
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getGByInt(int index) {
        if (this.dWrapper3Field.get(Integer.valueOf(index)) == null) {
            return 0L;
        }
        return this.dWrapper3Field.get(Integer.valueOf(index)).longField;
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public List<String> getBundleDownloadOrder() {
        return this.listField2;
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String getBundleNameFromBundleId(int index) {
        if (this.dWrapper3Field.get(Integer.valueOf(index)) == null) {
            return null;
        }
        return this.dWrapper3Field.get(Integer.valueOf(index)).stringField3;
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String getBundleNameFromUpdateID(String text) {
        if (this.dWrapper3Field3.get(text) == null) {
            return null;
        }
        return this.dWrapper3Field3.get(text).stringField3;
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String getUpdateIdFromBundleName(String text) {
        if (this.dWrapper3Field2.get(text) == null) {
            return null;
        }
        return this.dWrapper3Field2.get(text).stringField4;
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getHByString(String text) {
        Map<String, dWrapper3> map = this.dWrapper3Field2;
        if (map != null && map.containsKey(text)) {
            return this.dWrapper3Field2.get(text).longField;
        }
        return 0L;
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getI() {
        return this.longField.get(field40317).longValue();
    }

    void j(String text) {
        this.listField2.add(text);
    }

    void k(int index, String text, long value, String text2) {
        dWrapper3 aVar = new dWrapper3(index, text, value, text2);
        this.listField.add(aVar);
        this.dWrapper3Field.put(Integer.valueOf(index), aVar);
        this.dWrapper3Field2.put(text, aVar);
        this.dWrapper3Field3.put(text2, aVar);
        this.dWrapper3Field4.put(Long.valueOf(value), aVar);
    }

    void l(String text, long value) {
        this.longField.put(text, Long.valueOf(value));
    }
}
