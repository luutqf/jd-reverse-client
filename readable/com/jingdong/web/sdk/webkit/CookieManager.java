package com.jingdong.web.sdk.webkit;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.b.JdGuardDeviceInfoManager;
import com.jingdong.web.sdk.f.CookieManagerHolder;
import com.jingdong.web.sdk.utils.XLog;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/CookieManager.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（19 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>acceptCookie</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>acceptThirdPartyCookies</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>flush</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getCookie</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>hasCookies</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isDongCookieStoreReady</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>removeAllCookie</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>removeAllCookies</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onReceiveValue</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>removeExpiredCookie</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>removeSessionCookie</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>removeSessionCookies</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setAcceptCookie</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setAcceptThirdPartyCookies</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setCookie</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setCookieFast</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setCookies</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setCookie</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CookieManager {
    public static CookieManager getInstance() {
        return a.cookieManagerField;
    }

    public boolean acceptCookie() {
        try {
            return android.webkit.CookieManager.getInstance().acceptCookie();
        } catch (Throwable error2) {
            XLog.getWByString2("dong.sdk.CookieManager", "acceptCookie exception: " + error2);
            return false;
        }
    }

    public boolean acceptThirdPartyCookies(WebView webView) {
        return android.webkit.CookieManager.getInstance().acceptThirdPartyCookies((webView == null || webView.isDongCore()) ? null : (android.webkit.WebView) webView.getRealWebView());
    }

    public void flush() {
        try {
            android.webkit.CookieManager.getInstance().flush();
        } catch (Throwable error2) {
            XLog.getWByString2("dong.sdk.CookieManager", "flush exception: " + error2);
        }
    }

    public String getCookie(String text2) {
        try {
            return android.webkit.CookieManager.getInstance().getCookie(text2);
        } catch (Throwable error2) {
            XLog.getWByString2("dong.sdk.CookieManager", "getCookie exception: " + error2 + ", url: " + text2);
            return null;
        }
    }

    public boolean hasCookies() {
        return android.webkit.CookieManager.getInstance().hasCookies();
    }

    public boolean isDongCookieStoreReady() {
        return false;
    }

    @Deprecated
    public void removeAllCookie() {
        android.webkit.CookieManager.getInstance().removeAllCookie();
    }

    public void removeAllCookies(@Nullable final ValueCallback<Boolean> valueCallback) {
        android.webkit.CookieManager.getInstance().removeAllCookies(valueCallback != null ? new android.webkit.ValueCallback() { // from class: rh0.b
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                valueCallback.onReceiveValue((Boolean) obj);
            }
        } : null);
    }

    @Deprecated
    public void removeExpiredCookie() {
        android.webkit.CookieManager.getInstance().removeExpiredCookie();
    }

    @Deprecated
    public void removeSessionCookie() {
        android.webkit.CookieManager.getInstance().removeSessionCookie();
    }

    public void removeSessionCookies(@Nullable final ValueCallback<Boolean> valueCallback) {
        android.webkit.CookieManager.getInstance().removeSessionCookies(valueCallback != null ? new android.webkit.ValueCallback() { // from class: rh0.c
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                valueCallback.onReceiveValue((Boolean) obj);
            }
        } : null);
    }

    public void setAcceptCookie(boolean flag) {
        android.webkit.CookieManager.getInstance().setAcceptCookie(flag);
    }

    public void setAcceptThirdPartyCookies(WebView webView, boolean flag) {
        try {
            android.webkit.CookieManager.getInstance().setAcceptThirdPartyCookies((webView == null || webView.isDongCore()) ? null : (android.webkit.WebView) webView.getRealWebView(), flag);
        } catch (Throwable error2) {
            XLog.getWByString2("dong.sdk.CookieManager", "setAcceptThirdPartyCookies exception: " + error2 + ", webview: " + webView + ", accept: " + flag);
        }
    }

    public void setCookie(String text2, String text22) {
        try {
            android.webkit.CookieManager.getInstance().setCookie(text2, text22);
        } catch (Throwable error2) {
            XLog.getWByString2("dong.sdk.CookieManager", "setCookie exception: " + error2 + ", url: " + text2 + ", value: " + text22);
        }
    }

    public boolean setCookieFast(String text2, String text22) {
        b bVar = com.jingdong.web.sdk.b.CodecUtils.field48106;
        if (bVar.b(text2, text22)) {
            XLog.getIByString2("dong.sdk.CookieManager", "setCookieFast skip setCookie since it's already existed");
            return false;
        }
        XLog.getIByString2("dong.sdk.CookieManager", "setCookieFast real setCookie");
        setCookie(text2, text22);
        if (!TextUtils.isEmpty(text2) && !TextUtils.isEmpty(text22) && DongSdkManager.getDongSettings().checkFlag(1)) {
            bVar.a(text2, b.a(true, text22));
        }
        return true;
    }

    public void setCookies(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            setCookie(entry.getKey(), entry.getValue());
        }
    }

    public void setCookie(String text2, String text22, @Nullable final ValueCallback<Boolean> valueCallback) {
        android.webkit.CookieManager.getInstance().setCookie(text2, text22, valueCallback != null ? new android.webkit.ValueCallback() { // from class: rh0.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                valueCallback.onReceiveValue((Boolean) obj);
            }
        } : null);
    }
}
