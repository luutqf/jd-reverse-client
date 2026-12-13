package com.jingdong.jdsdk.widget;

import android.text.TextUtils;
import android.widget.TextView;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/jdsdk/widget/a.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>a</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>b</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class ToastTextWidthFixer {

    /* JADX INFO: renamed from: com.jingdong.jdsdk.widget.a$a, reason: collision with other inner class name */
    class RunnableC0652a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView field40476;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence field40477;

        RunnableC0652a(TextView textView, CharSequence charSequence) {
            this.field40476 = textView;
            this.field40477 = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int iCeil = ((int) Math.ceil(this.field40476.getPaint().measureText(this.field40477.toString()))) + 1;
                int paddingLeft = this.field40476.getPaddingLeft() + iCeil + this.field40476.getPaddingRight();
                int maxWidth = this.field40476.getMaxWidth();
                if (paddingLeft > maxWidth) {
                    paddingLeft = maxWidth;
                }
                if ((this.field40476.getWidth() - this.field40476.getPaddingLeft()) - this.field40476.getPaddingRight() < iCeil) {
                    this.field40476.setMinWidth(paddingLeft);
                    this.field40476.setMinimumWidth(paddingLeft);
                    this.field40476.requestLayout();
                    this.field40476.invalidate();
                }
            } catch (Throwable error2) {
                if (OKLog.D) {
                    OKLog.d("ToastTextWidthFixer", "fixAdaptiveTextWidth: error: ", error2);
                }
            }
        }
    }

    public static void getAByTextView(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence) || !getB() || !TextUtils.equals(JDMobileConfig.getInstance().getConfig("unification", "updateWidthToastSwitch", "isOpen", "1"), "1")) {
            return;
        }
        textView.post(new RunnableC0652a(textView, charSequence));
    }

    public static boolean getB() {
        try {
            String deviceBrand = BaseInfoForThird.getDeviceBrand("com/jingdong/jdsdk/widget/ToastTextWidthFixer.isVivoXs");
            String lowerCase = "";
            String lowerCase2 = deviceBrand == null ? "" : deviceBrand.toLowerCase();
            String deviceManufacture = BaseInfoForThird.getDeviceManufacture("com/jingdong/jdsdk/widget/ToastTextWidthFixer.isVivoXs");
            String lowerCase3 = deviceManufacture == null ? "" : deviceManufacture.toLowerCase();
            if (!lowerCase2.contains("vivo") && !lowerCase3.contains("vivo")) {
                return false;
            }
            String deviceModel = BaseInfoForThird.getDeviceModel("com/jingdong/jdsdk/widget/ToastTextWidthFixer.isVivoXs");
            if (deviceModel != null) {
                lowerCase = deviceModel.toLowerCase();
            }
            return lowerCase.contains("x100s") || lowerCase.contains("v2359a");
        } catch (Throwable unused) {
            return false;
        }
    }
}
