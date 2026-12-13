package com.jingdong.web.sdk.g;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/t.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`iWebViewCallbackClientField`。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>VisualStateCallbackDelegate</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>WebViewTransportRunnable</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>FileChooserParamsDelegate</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>computeHorizontalScrollExtent</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>computeHorizontalScrollOffset</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>computeHorizontalScrollRange</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>computeScroll</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>computeVerticalScrollExtent</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>computeVerticalScrollOffset</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>computeVerticalScrollRange</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>dispatchTouchEvent</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>invalidate</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onInterceptTouchEvent</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onOverScrolled</code></td><td>4</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onScrollChanged</code></td><td>4</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onSizeChanged</code></td><td>4</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onTouchEvent</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>overScrollBy</code></td><td>9</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setWebViewCallbackClient</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>VisualStateCallbackDelegate</code></td><td>4</td></tr>
 * <tr><td>21</td><td>public</td><td><code>VisualStateCallbackDelegate</code></td><td>4</td></tr>
 * <tr><td>22</td><td>public</td><td><code>VisualStateCallbackDelegate</code></td><td>9</td></tr>
 * <tr><td>23</td><td>public</td><td><code>VisualStateCallbackDelegate</code></td><td>1</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebViewDelegate extends WebView {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public IWebViewCallbackClient iWebViewCallbackClientField;

    public WebViewDelegate(Context context, AttributeSet attributeSet, IWebViewCallbackClient iWebViewCallbackClient) {
        super(context, attributeSet);
        com.jingdong.web.sdk.webkit.WebView.sSysWebViewCreated = true;
        this.iWebViewCallbackClientField = iWebViewCallbackClient;
    }

    public final void VisualStateCallbackDelegate() {
        super.computeScroll();
    }

    public final boolean WebViewTransportRunnable(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final boolean FileChooserParamsDelegate(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.webkit.WebView, android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.webkit.WebView, android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.webkit.WebView, android.view.View
    public final void computeScroll() {
        this.iWebViewCallbackClientField.computeScroll(this);
    }

    @Override // android.webkit.WebView, android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.webkit.WebView, android.view.View
    public final int computeVerticalScrollOffset() {
        return super.computeVerticalScrollOffset();
    }

    @Override // android.webkit.WebView, android.view.View
    public final int computeVerticalScrollRange() {
        return super.computeVerticalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.iWebViewCallbackClientField.dispatchTouchEvent(motionEvent, this);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.iWebViewCallbackClientField.invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.iWebViewCallbackClientField.onInterceptTouchEvent(motionEvent, this);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onOverScrolled(int index, int index12, boolean flag, boolean flag12) {
        this.iWebViewCallbackClientField.onOverScrolled(index, index12, flag, flag12, this);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int index, int index12, int index13, int index14) {
        this.iWebViewCallbackClientField.onScrollChanged(index, index12, index13, index14, this);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int index, int index12, int index13, int index14) {
        super.onSizeChanged(index, index12, index13, index14);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!hasFocus()) {
            requestFocus();
        }
        return this.iWebViewCallbackClientField.onTouchEvent(motionEvent, this);
    }

    @Override // android.view.View
    public final boolean overScrollBy(int index, int index12, int index13, int index14, int index15, int index16, int index17, int index18, boolean flag) {
        return this.iWebViewCallbackClientField.overScrollBy(index, index12, index13, index14, index15, index16, index17, index18, flag, this);
    }

    public void setWebViewCallbackClient(IWebViewCallbackClient iWebViewCallbackClient) {
        this.iWebViewCallbackClientField = iWebViewCallbackClient;
    }

    public final void VisualStateCallbackDelegate(int index, int index12, int index13, int index14) {
        super.onScrollChanged(index, index12, index13, index14);
    }

    public final void VisualStateCallbackDelegate(int index, int index12, boolean flag, boolean flag12) {
        super.onOverScrolled(index, index12, flag, flag12);
    }

    public final boolean VisualStateCallbackDelegate(int index, int index12, int index13, int index14, int index15, int index16, int index17, int index18, boolean flag) {
        return super.overScrollBy(index, index12, index13, index14, index15, index16, index17, index18, flag);
    }

    public final boolean VisualStateCallbackDelegate(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }
}
