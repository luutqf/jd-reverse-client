package com.jingdong.common.network;



/**
 * 逆向注释：`com/jingdong/common/network/IpModel.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TTL_RATIO`、`ttl`、`updateTime`。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getHost</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getMaster</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getMasterV2</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getV4Backup</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getV6Backup</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setHost</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setMaster</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setV4Backup</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setV6Backup</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class IpModel {
    public static final float TTL_RATIO = 0.75f;
    private String host;
    private String master;
    private String masterV2;
    public String ttl;
    public String updateTime;
    private String[] v4Backup;
    private String[] v6Backup;

    public IpModel(String text, String text2, String text3, String[] strArr, String[] strArr2, String text4, String text5) {
        this.host = text;
        this.master = text2;
        this.masterV2 = text3;
        this.v4Backup = strArr;
        this.v6Backup = strArr2;
        this.updateTime = text4;
        this.ttl = text5;
    }

    public String getHost() {
        return this.host;
    }

    public String getMaster() {
        return this.master;
    }

    public String getMasterV2() {
        return this.masterV2;
    }

    public String[] getV4Backup() {
        return this.v4Backup;
    }

    public String[] getV6Backup() {
        return this.v6Backup;
    }

    public void setHost(String text) {
        this.host = text;
    }

    public void setMaster(String text) {
        this.master = text;
    }

    public void setV4Backup(String[] strArr) {
        this.v4Backup = strArr;
    }

    public void setV6Backup(String[] strArr) {
        this.v6Backup = strArr;
    }

    public IpModel(String text, String text2, String[] strArr, String[] strArr2) {
        this(text, text2, null, strArr, strArr2, null, null);
    }

    public IpModel(String text, String text2, String[] strArr, String[] strArr2, String text3) {
        this(text, text2, null, strArr, strArr2, text3, null);
    }

    public IpModel(String text, String text2, String[] strArr, String[] strArr2, String text3, String text4) {
        this(text, text2, null, strArr, strArr2, text3, text4);
    }
}
