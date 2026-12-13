package com.jingdong.common.login;

import android.os.Bundle;
import java.io.Serializable;

/**
 * 逆向注释：`com/jingdong/common/login/LoginRouterParamObject.java`
 *
 * <p>模块：登录链路。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getBundle</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getBusRegist</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getCalltag</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getIntentFlag</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getLogin</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getRegist</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getRequestCode</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setBundle</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setBusRegist</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setCalltag</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setIntentFlag</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setLogin</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setRegist</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setRequestCode</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class LoginRouterParamObject implements Serializable {
    private Bundle bundle;
    private IBusinessRegist busRegist;
    private String calltag;
    private int intentFlag;
    private ILogin login;
    private IRegist regist;
    private int requestCode;

    public Bundle getBundle() {
        return this.bundle;
    }

    public IBusinessRegist getBusRegist() {
        return this.busRegist;
    }

    public String getCalltag() {
        return this.calltag;
    }

    public int getIntentFlag() {
        return this.intentFlag;
    }

    public ILogin getLogin() {
        return this.login;
    }

    public IRegist getRegist() {
        return this.regist;
    }

    public int getRequestCode() {
        return this.requestCode;
    }

    public void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    public void setBusRegist(IBusinessRegist iBusinessRegist) {
        this.busRegist = iBusinessRegist;
    }

    public void setCalltag(String text) {
        this.calltag = text;
    }

    public void setIntentFlag(int index) {
        this.intentFlag = index;
    }

    public void setLogin(ILogin iLogin) {
        this.login = iLogin;
    }

    public void setRegist(IRegist iRegist) {
        this.regist = iRegist;
    }

    public void setRequestCode(int index) {
        this.requestCode = index;
    }
}
