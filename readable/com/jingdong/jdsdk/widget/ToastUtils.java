package com.jingdong.jdsdk.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.jdtoast.R;
import com.jingdong.sdk.utils.DPIUtil;
import ie0.h;
import ie0.i;

/**
 * 逆向注释：`com/jingdong/jdsdk/widget/ToastUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（24 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getHandler</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>longToast</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>newCenter</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>shortToast</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>showToast</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>showToastInCenter</code></td><td>4</td></tr>
 * <tr><td>8</td><td>private</td><td><code>showToastPrivate</code></td><td>3</td></tr>
 * <tr><td>9</td><td>private</td><td><code>showToastPrivateY</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>showToastWithNetworkAvailable</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>showToastY</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>longToast</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>newCenter</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>shortToast</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>showToast</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>showToastInCenter</code></td><td>4</td></tr>
 * <tr><td>17</td><td>private</td><td><code>showToastPrivate</code></td><td>3</td></tr>
 * <tr><td>18</td><td>public</td><td><code>showToastY</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>longToast</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>shortToast</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>showToastInCenter</code></td><td>3</td></tr>
 * <tr><td>22</td><td>public</td><td><code>longToast</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>shortToast</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>showToastInCenter</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ToastUtils {
    private static JDToast centerToast;
    private static JDToast centerToastNoIcon;
    private static Handler mHandler;
    private static JDToast sToast;

    class ToastTextWidthFixer implements Runnable {

        /* JADX INFO: renamed from: ToastTextWidthFixer, reason: collision with root package name */
        final /* synthetic */ String field40459;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context field40460;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int field40461;

        ToastTextWidthFixer(String text2, Context context, int index) {
            this.field40459 = text2;
            this.field40460 = context;
            this.field40461 = index;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.jingdong.sdk.jdtoast.ToastUtils.ensureToastInitialized();
            if (!ie0.e.field57661) {
                ie0.e.f(new i());
                ie0.e.j(R.layout.jd_common_toast_style_bottom, 1);
                ie0.e.l(this.field40459, "");
            } else {
                if (this.field40460 == null || TextUtils.isEmpty(this.field40459)) {
                    return;
                }
                if (ToastUtils.sToast != null) {
                    ToastUtils.sToast.cancel();
                }
                JDToast unused = ToastUtils.sToast = new JDToast(this.field40460.getApplicationContext(), (byte) 2);
                ToastUtils.sToast.setText(this.field40459);
                ToastUtils.sToast.setDuration(this.field40461);
                ToastUtils.sToast.show();
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: ToastTextWidthFixer, reason: collision with root package name */
        final /* synthetic */ String field40462;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context field40463;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int field40464;

        b(String text2, Context context, int index) {
            this.field40462 = text2;
            this.field40463 = context;
            this.field40464 = index;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.jingdong.sdk.jdtoast.ToastUtils.ensureToastInitialized();
            if (!ie0.e.field57661) {
                ie0.e.f(new i());
                ie0.e.j(R.layout.jd_common_toast_style_bottom, 1);
                ie0.e.l(this.field40462, "");
            } else {
                if (this.field40463 == null || TextUtils.isEmpty(this.field40462)) {
                    return;
                }
                if (ToastUtils.sToast != null) {
                    ToastUtils.sToast.cancel();
                }
                JDToast unused = ToastUtils.sToast = new JDToast(this.field40463.getApplicationContext(), DPIUtil.dip2px(100.0f));
                ToastUtils.sToast.setText(this.field40462);
                ToastUtils.sToast.setDuration(this.field40464);
                ToastUtils.sToast.show();
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: ToastTextWidthFixer, reason: collision with root package name */
        final /* synthetic */ Context field40465;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String field40466;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ byte field40467;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int field40468;

        c(Context context, String text2, byte b11, int index) {
            this.field40465 = context;
            this.field40466 = text2;
            this.field40467 = b11;
            this.field40468 = index;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.jingdong.sdk.jdtoast.ToastUtils.ensureToastInitialized();
            if (ie0.e.field57661) {
                try {
                    ToastUtils.newCenter(this.field40465, this.field40466, this.field40467);
                    return;
                } catch (Throwable error2) {
                    error2.printStackTrace();
                }
            }
            if (this.field40465 == null || TextUtils.isEmpty(this.field40466)) {
                return;
            }
            if (ToastUtils.centerToast != null) {
                ToastUtils.centerToast.cancel();
            }
            JDToast unused = ToastUtils.centerToast = new JDToast(this.field40465.getApplicationContext(), (byte) 1);
            ToastUtils.centerToast.setImage(this.field40467);
            ToastUtils.centerToast.setText(this.field40466);
            ToastUtils.centerToast.setDuration(this.field40468);
            ToastUtils.centerToast.show();
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: ToastTextWidthFixer, reason: collision with root package name */
        final /* synthetic */ Context field40469;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String field40470;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int field40471;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int field40472;

        d(Context context, String text2, int index, int index12) {
            this.field40469 = context;
            this.field40470 = text2;
            this.field40471 = index;
            this.field40472 = index12;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.jingdong.sdk.jdtoast.ToastUtils.ensureToastInitialized();
            if (!ie0.e.field57661) {
                try {
                    ToastUtils.newCenter(this.field40469, this.field40470, this.field40471);
                    return;
                } catch (Throwable error2) {
                    error2.printStackTrace();
                }
            }
            if (this.field40469 == null || TextUtils.isEmpty(this.field40470)) {
                return;
            }
            if (ToastUtils.centerToast != null) {
                ToastUtils.centerToast.cancel();
            }
            JDToast unused = ToastUtils.centerToast = new JDToast(this.field40469.getApplicationContext(), (byte) 1);
            ToastUtils.centerToast.setImageResource(this.field40471);
            ToastUtils.centerToast.setText(this.field40470);
            ToastUtils.centerToast.setDuration(this.field40472);
            ToastUtils.centerToast.show();
        }
    }

    class error implements Runnable {

        /* JADX INFO: renamed from: ToastTextWidthFixer, reason: collision with root package name */
        final /* synthetic */ String field40473;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context field40474;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int field40475;

        error(String text2, Context context, int index) {
            this.field40473 = text2;
            this.field40474 = context;
            this.field40475 = index;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.jingdong.sdk.jdtoast.ToastUtils.ensureToastInitialized();
            if (!ie0.e.field57661) {
                ie0.e.f(new h());
                ie0.e.j(R.layout.jd_common_toast_style_bottom, 1);
                ie0.e.l(this.field40473, "");
            } else {
                if (this.field40474 == null || TextUtils.isEmpty(this.field40473)) {
                    return;
                }
                if (ToastUtils.centerToastNoIcon != null) {
                    ToastUtils.centerToastNoIcon.cancel();
                }
                JDToast unused = ToastUtils.centerToastNoIcon = new JDToast(this.field40474.getApplicationContext(), (byte) 4);
                ToastUtils.centerToastNoIcon.setText(this.field40473);
                ToastUtils.centerToastNoIcon.setDuration(this.field40475);
                ToastUtils.centerToastNoIcon.show();
            }
        }
    }

    private static Handler getHandler() {
        if (mHandler == null) {
            mHandler = new Handler(Looper.getMainLooper());
        }
        return mHandler;
    }

    public static void longToast(int index) {
        showToastPrivate(JdSdk.getInstance().getApplicationContext(), index, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void newCenter(Context context, String text2, byte b11) throws Throwable {
        int index;
        boolean zIsDark = com.jingdong.sdk.jdtoast.ToastUtils.isDark();
        ie0.e.f(new h());
        View viewInflate = LayoutInflater.from(context.getApplicationContext()).inflate(R.layout.jd_common_toast_style_center, (ViewGroup) null);
        ie0.e.k(viewInflate, 1);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.jd_toast_image);
        if (b11 == 1) {
            index = zIsDark ? R.drawable.jd_toast_exclamation_dark : R.drawable.jd_toast_exclamation;
        } else if (b11 == 2) {
            index = zIsDark ? R.drawable.jd_toast_tick_dark : R.drawable.jd_toast_tick;
        } else {
            if (b11 != 3) {
                if (b11 == 5) {
                    index = zIsDark ? R.drawable.jd_toast_warning_dark : R.drawable.jd_toast_warning;
                }
                ie0.e.l(text2, "");
            }
            index = zIsDark ? R.drawable.jd_toast_error_dark : R.drawable.jd_toast_error;
        }
        imageView.setBackgroundResource(index);
        ie0.e.l(text2, "");
    }

    public static void shortToast(int index) {
        showToastPrivate(JdSdk.getInstance().getApplicationContext(), index, 0);
    }

    public static void showToast(Context context, String text2) {
        longToast(text2);
    }

    public static void showToastInCenter(Context context, byte b11, String text2, int index) {
        getHandler().post(new c(context, text2, b11, index));
    }

    private static void showToastPrivate(Context context, int index, int index12) {
        if (context == null) {
            return;
        }
        showToastPrivate(context, context.getString(index), index12);
    }

    private static void showToastPrivateY(Context context, String text2, int index) {
        getHandler().post(new b(text2, context, index));
    }

    public static void showToastWithNetworkAvailable(Context context, String text2) {
        if (BaseInfo.isNetworkAvailable()) {
            longToast(text2);
        }
    }

    public static void showToastY(int index) {
        showToastPrivateY(JdSdk.getInstance().getApplicationContext(), JdSdk.getInstance().getApplicationContext().getString(index), 0);
    }

    public static void longToast(Context context, int index) {
        showToastPrivate(context, index, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void newCenter(Context context, String text2, int index) throws Throwable {
        ie0.e.f(new h());
        View viewInflate = LayoutInflater.from(context.getApplicationContext()).inflate(R.layout.jd_common_toast_style_center, (ViewGroup) null);
        ie0.e.k(viewInflate, 1);
        ((ImageView) viewInflate.findViewById(R.id.jd_toast_image)).setBackgroundResource(index);
        ie0.e.l(text2, " ");
    }

    public static void shortToast(Context context, int index) {
        showToastPrivate(context, index, 0);
    }

    public static void showToast(String text2) {
        longToast(text2);
    }

    public static void showToastInCenter(Context context, int index, String text2, int index12) {
        getHandler().post(new d(context, text2, index, index12));
    }

    private static void showToastPrivate(Context context, String text2, int index) {
        getHandler().post(new ToastTextWidthFixer(text2, context, index));
    }

    public static void showToastY(String text2) {
        showToastPrivateY(JdSdk.getInstance().getApplicationContext(), text2, 0);
    }

    public static void longToast(Context context, String text2) {
        showToastPrivate(context, text2, 1);
    }

    public static void shortToast(Context context, String text2) {
        showToastPrivate(context, text2, 0);
    }

    public static void showToastInCenter(Context context, String text2, int index) {
        getHandler().post(new error(text2, context, index));
    }

    public static void longToast(String text2) {
        showToastPrivate(JdSdk.getInstance().getApplicationContext(), text2, 1);
    }

    public static void shortToast(String text2) {
        shortToast(JdSdk.getInstance().getApplicationContext(), text2);
    }

    public static void showToastInCenter(String text2) {
        showToastInCenter(JdSdk.getInstance().getApplicationContext(), text2, 0);
    }
}
