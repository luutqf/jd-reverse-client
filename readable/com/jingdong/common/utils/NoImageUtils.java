package com.jingdong.common.utils;

import android.content.SharedPreferences;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import com.jingdong.common.R;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.frame.IResumeListener;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.NetUtils;
import com.jingdong.jdsdk.widget.ExceptionDrawable;

/**
 * 逆向注释：`com/jingdong/common/utils/NoImageUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>initImageView</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isNeedAlertDialog</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>loadImage</code></td><td>5</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>needNoImage</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setIfNeedAlertDialog</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setIfNeedNoImage</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>initImageView</code></td><td>5</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onResume</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onLongClick</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class NoImageUtils {
    public static void initImageView(IMyActivity iMyActivity, ImageView imageView, View.OnLongClickListener onLongClickListener) {
        if (imageView == null || iMyActivity == null || onLongClickListener == null) {
            return;
        }
        imageView.setImageDrawable(new ExceptionDrawable(iMyActivity.getThisActivity(), JdSdk.getInstance().getApplication().getApplicationContext().getString(R.string.image_need_long_click)));
        imageView.setOnLongClickListener(onLongClickListener);
    }

    public static boolean isNeedAlertDialog() {
        return CommonBase.getJdSharedPreferences().getBoolean(com.jingdong.jdsdk.res.StringUtil.no_image_alert_dialog_key, true);
    }

    public static void loadImage(boolean flag, final IMyActivity iMyActivity, HttpGroup httpGroup, final ImageView imageView, String text) {
        final boolean flag12 = !flag && needNoImage();
        HttpGroup.OnCommonListener onCommonListener = new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.NoImageUtils.3
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(final HttpResponse httpResponse) {
                iMyActivity.post(new Runnable() { // from class: com.jingdong.common.utils.NoImageUtils.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageDrawable(new BitmapDrawable(ImageUtil.createBitmap(ImageUtil.InputWay.createInputWay(httpResponse), 0, 0)));
                        imageView.invalidate();
                    }
                });
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                iMyActivity.post(new Runnable() { // from class: com.jingdong.common.utils.NoImageUtils.3.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ImageView imageView2;
                        ExceptionDrawable exceptionDrawable;
                        if (flag12) {
                            String string = JdSdk.getInstance().getApplication().getApplicationContext().getString(R.string.image_need_long_click);
                            imageView2 = imageView;
                            exceptionDrawable = new ExceptionDrawable(iMyActivity.getThisActivity(), string);
                        } else {
                            String string2 = JdSdk.getInstance().getApplication().getApplicationContext().getString(R.string.image_no_image);
                            imageView2 = imageView;
                            exceptionDrawable = new ExceptionDrawable(iMyActivity.getThisActivity(), string2);
                        }
                        imageView2.setImageDrawable(exceptionDrawable);
                    }
                });
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
            }
        };
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setType(5000);
        httpSetting.setUrl(text);
        httpSetting.setListener(onCommonListener);
        if (flag12) {
            httpSetting.setCacheMode(1);
        }
        httpGroup.add(httpSetting);
    }

    public static boolean needNoImage() {
        return CommonBase.getJdSharedPreferences().getBoolean("jd_no_image_switch", false) && !NetUtils.isWifiForLoadImage();
    }

    public static void setIfNeedAlertDialog(boolean flag) {
        SharedPreferences.Editor editorEdit = CommonBase.getJdSharedPreferences().edit();
        editorEdit.putBoolean(com.jingdong.jdsdk.res.StringUtil.no_image_alert_dialog_key, flag);
        editorEdit.commit();
    }

    public static void setIfNeedNoImage(boolean flag) {
        SharedPreferences.Editor editorEdit = CommonBase.getJdSharedPreferences().edit();
        editorEdit.putBoolean("jd_no_image_switch", flag);
        editorEdit.commit();
    }

    public static void initImageView(final IMyActivity iMyActivity, final HttpGroup httpGroup, final ImageView imageView, final String text, boolean flag) {
        if (flag) {
            iMyActivity.addResumeListener(new IResumeListener() { // from class: com.jingdong.common.utils.NoImageUtils.1
                @Override // com.jingdong.common.frame.IResumeListener
                public void onResume() {
                    NoImageUtils.initImageView(iMyActivity, httpGroup, imageView, text, false);
                }
            });
        }
        if (needNoImage()) {
            imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.jingdong.common.utils.NoImageUtils.2
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    NoImageUtils.loadImage(true, iMyActivity, httpGroup, imageView, text);
                    return true;
                }
            });
        } else {
            imageView.setOnLongClickListener(null);
            imageView.setLongClickable(false);
        }
        loadImage(false, iMyActivity, httpGroup, imageView, text);
    }
}
