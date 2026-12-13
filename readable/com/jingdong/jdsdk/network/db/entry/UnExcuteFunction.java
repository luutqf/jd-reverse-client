package com.jingdong.jdsdk.network.db.entry;

import android.text.TextUtils;
import com.jingdong.jdsdk.config.Configuration;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/db/entry/UnExcuteFunction.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`FALSE`、`TRUE`。
 *
 * <h3>成员方法（18 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCallBack</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getFunctionId</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getHost</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getId</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getIfNeedLodingModel</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getIfNeedNotifyUser</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getJsonParams</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getMd5</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isIfNeedLodingModel</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isIfNeedNotifyUser</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setCallBack</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setFunctionId</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setHost</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setId</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setIfNeedLodingModel</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setIfNeedNotifyUser</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setJsonParams</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setMd5</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UnExcuteFunction {
    public static final int FALSE = 0;
    public static final int TRUE = 1;
    private String callBack;
    private String functionId;
    private String host;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f40377id;
    private int ifNeedLodingModel;
    private int ifNeedNotifyUser;
    private String jsonParams;
    private String md5;

    public UnExcuteFunction() {
    }

    public String getCallBack() {
        String text2 = this.callBack;
        return text2 == null ? "" : text2;
    }

    public String getFunctionId() {
        String text2 = this.functionId;
        return text2 == null ? "" : text2;
    }

    public String getHost() {
        if (TextUtils.isEmpty(this.host)) {
            this.host = Configuration.getProperty("host");
        }
        return this.host;
    }

    public int getId() {
        return this.f40377id;
    }

    public int getIfNeedLodingModel() {
        return this.ifNeedLodingModel;
    }

    public int getIfNeedNotifyUser() {
        return this.ifNeedNotifyUser;
    }

    public String getJsonParams() {
        String text2 = this.jsonParams;
        return text2 == null ? "" : text2;
    }

    public String getMd5() {
        return this.md5;
    }

    public boolean isIfNeedLodingModel() {
        return this.ifNeedLodingModel == 1;
    }

    public boolean isIfNeedNotifyUser() {
        return this.ifNeedNotifyUser == 1;
    }

    public void setCallBack(String text2) {
        this.callBack = text2;
    }

    public void setFunctionId(String text2) {
        this.functionId = text2;
    }

    public void setHost(String text2) {
        this.host = text2;
    }

    public void setId(int index) {
        this.f40377id = index;
    }

    public void setIfNeedLodingModel(int index) {
        this.ifNeedLodingModel = index;
    }

    public void setIfNeedNotifyUser(int index) {
        this.ifNeedNotifyUser = index;
    }

    public void setJsonParams(String text2) {
        this.jsonParams = text2;
    }

    public void setMd5(String text2) {
        this.md5 = text2;
    }

    public UnExcuteFunction(int index, String text2, int index12, int index13, String text22, String text3, String text4, String text5) {
        this.f40377id = index;
        this.functionId = text2;
        this.ifNeedNotifyUser = index12;
        this.ifNeedLodingModel = index13;
        this.jsonParams = text22;
        this.callBack = text3;
        this.host = text4;
        this.md5 = text5;
    }
}
