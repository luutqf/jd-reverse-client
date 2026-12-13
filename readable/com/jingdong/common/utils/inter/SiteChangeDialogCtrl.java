package com.jingdong.common.utils.inter;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Handler;
import com.jd.mobile.image.ImageRequestListener;
import com.jingdong.app.mall.home.utils.HomeMobileConfig;
import com.jingdong.common.area.JdAreaInfo;

/**
 * 逆向注释：`com/jingdong/common/utils/inter/SiteChangeDialogCtrl.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onCancel</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onFailure</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>log</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>resetShowState</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>showDialog</code></td><td>4</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onConfirm</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onDialogDismiss</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onUserClose</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>showDialogView</code></td><td>3</td></tr>
 * <tr><td>12</td><td>public</td><td><code>updateGlobalAddress</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>showDialogView</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SiteChangeDialogCtrl {
    private static final String TAG = "JDOverseas_";
    private static boolean sAlreadyShow = false;

    /* JADX INFO: renamed from: com.jingdong.common.utils.inter.SiteChangeDialogCtrl$1, reason: invalid class name */
    class AnonymousClass1 implements ImageRequestListener<Bitmap> {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ BaseOverseasListener val$listener;
        final /* synthetic */ JDOverseasModel val$overseasModel;
        final /* synthetic */ boolean val$switchChinese;

        AnonymousClass1(Activity activity, JDOverseasModel jDOverseasModel, BaseOverseasListener baseOverseasListener, boolean flag) {
            this.val$activity = activity;
            this.val$overseasModel = jDOverseasModel;
            this.val$listener = baseOverseasListener;
            this.val$switchChinese = flag;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onFailure$1(BaseOverseasListener baseOverseasListener) {
            SiteChangeDialogCtrl.log("加载弹窗面板图片失败");
            baseOverseasListener.unShowDialog();
        }

        @Override // com.jd.mobile.image.ImageRequestListener
        public void onCancel() {
        }

        @Override // com.jd.mobile.image.ImageRequestListener
        public void onFailure(Throwable error2) {
            Handler handler = JDOverseasDialogUtil.sHandler;
            final BaseOverseasListener baseOverseasListener = this.val$listener;
            handler.post(new Runnable() { // from class: com.jingdong.common.utils.inter.k
                @Override // java.lang.Runnable
                public final void run() {
                    SiteChangeDialogCtrl.AnonymousClass1.lambda$onFailure$1(baseOverseasListener);
                }
            });
        }

        @Override // com.jd.mobile.image.ImageRequestListener
        public void onSuccess(Bitmap bitmap) {
            Handler handler = JDOverseasDialogUtil.sHandler;
            final Activity activity = this.val$activity;
            final JDOverseasModel jDOverseasModel = this.val$overseasModel;
            final BaseOverseasListener baseOverseasListener = this.val$listener;
            final boolean flag = this.val$switchChinese;
            handler.post(new Runnable() { // from class: com.jingdong.common.utils.inter.l
                @Override // java.lang.Runnable
                public final void run() {
                    SiteChangeDialogCtrl.showDialogBridge(activity, jDOverseasModel, baseOverseasListener, flag);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void showDialogBridge(Activity activity, JDOverseasModel jDOverseasModel, BaseOverseasListener baseOverseasListener, boolean flag) {
        showDialog(activity, jDOverseasModel, baseOverseasListener, flag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void log(String text) {
        JDOverseasUtil.log(text);
    }

    public static void resetShowState() {
        sAlreadyShow = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showDialog(Activity activity, final JDOverseasModel jDOverseasModel, final BaseOverseasListener baseOverseasListener, final boolean flag) {
        SiteChangeDialog siteChangeDialog = new SiteChangeDialog(activity);
        siteChangeDialog.bindView(jDOverseasModel, new SiteChangeDialog.IListener() { // from class: com.jingdong.common.utils.inter.SiteChangeDialogCtrl.2
            @Override // com.jingdong.common.utils.inter.SiteChangeDialog.IListener
            public void onConfirm() {
                String text;
                if (flag) {
                    baseOverseasListener.onOverseasChanged(jDOverseasModel);
                    jDOverseasModel.postExpoLog(true);
                    text = "click switch chinese...";
                } else {
                    if (JDOverseasUtil.getCurrentOverseasArea() != jDOverseasModel.getAreaCode()) {
                        JDOverseasUtil.updateAreaInfo(new JdAreaInfo(jDOverseasModel));
                        SiteChangeDialogCtrl.updateGlobalAddress(jDOverseasModel);
                        baseOverseasListener.onOverseasChanged(jDOverseasModel);
                        jDOverseasModel.postExpoLog(true);
                    }
                    text = "click change overseas code...";
                }
                SiteChangeDialogCtrl.log(text);
            }

            @Override // com.jingdong.common.utils.inter.SiteChangeDialog.IListener
            public void onDialogDismiss() {
                baseOverseasListener.onDialogDismiss();
            }

            @Override // com.jingdong.common.utils.inter.SiteChangeDialog.IListener
            public void onUserClose(boolean flag12) {
                baseOverseasListener.onDialogClose(flag12);
                jDOverseasModel.postExpoLog(false);
                SiteChangeDialogCtrl.log("click close overseas dialog...");
            }
        }, flag);
        siteChangeDialog.show();
        baseOverseasListener.onDialogShow();
        sAlreadyShow = true;
        log("show overseas dialog...");
    }

    public static void showDialogView(Activity activity, JDOverseasModel jDOverseasModel, BaseOverseasListener baseOverseasListener) {
        showDialogView(activity, jDOverseasModel, baseOverseasListener, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateGlobalAddress(JDOverseasModel jDOverseasModel) {
        if (jDOverseasModel == null || jDOverseasModel.getAreaCode() <= 0 || HomeMobileConfig.isConfigOpen("unHomeDialogUpdateGlobalAddress1560", true, true)) {
            return;
        }
        JDOverseasUtil.updateGlobalAddress(jDOverseasModel.getAreaCode(), jDOverseasModel.getDesSiteAddress(), null);
    }

    public static void showDialogView(Activity activity, JDOverseasModel jDOverseasModel, BaseOverseasListener baseOverseasListener, boolean flag) {
        if (activity == null || jDOverseasModel == null || baseOverseasListener == null) {
            return;
        }
        if (sAlreadyShow || !baseOverseasListener.canShowDialog()) {
            log("request dialog can't show...");
            baseOverseasListener.unShowDialog();
        } else {
            if (jDOverseasModel.loadAreaPopBitmap(new AnonymousClass1(activity, jDOverseasModel, baseOverseasListener, flag))) {
                return;
            }
            showDialog(activity, jDOverseasModel, baseOverseasListener, flag);
        }
    }
}
