package com.jd.security.jdguard.core;

import android.content.Context;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jd.security.jdguard.sdk.JdGuardInitializer;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 逆向注释：`com/jd/security/jdguard/core/Bridge.java`
 *
 * <p>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>androidId</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>entry</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getAppContext</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getAppKey</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getBizNum</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getJDGVN</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getPicName</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getSecName</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>main</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>privacyAgreed</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setContext</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class Bridge {
    private static Context mContext;

    @Target({ElementType.METHOD})
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    public @interface JDG {
    }

    public static String androidId() {
        try {
            return BaseInfo.getAndroidId();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Object[] entry(int index, Object[] objArr) {
        a.n();
        return main(index, objArr);
    }

    public static Context getAppContext() {
        return os.a.E();
    }

    public static String getAppKey() {
        return os.a.C();
    }

    public static String getBizNum(String text) {
        return os.a.J(text);
    }

    public static String getJDGVN() {
        return "3.6.6";
    }

    public static String getPicName() {
        return os.a.U();
    }

    public static String getSecName() {
        return os.a.V();
    }

    public static native Object[] main(int index, Object[] objArr);

    public static String privacyAgreed() {
        if (a.e() == null) {
            return "0";
        }
        return (a.e().h() == null || a.e().h().isPrivacyAgreed()) ? "1" : "0";
    }

    public static void setContext(Context context) {
        mContext = context;
    }
}
