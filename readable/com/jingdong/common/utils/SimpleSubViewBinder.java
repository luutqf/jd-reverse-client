package com.jingdong.common.utils;

import android.net.Uri;
import android.view.KeyEvent;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.TextView;
import com.jingdong.app.util.image.JDDisplayImageOptions;
import com.jingdong.common.utils.adapter.SimpleImageProcessor;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/SimpleSubViewBinder.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>bind</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getSimpleImageProcessor</code></td><td>0</td></tr>
 * <tr><td>3</td><td>protected</td><td><code>subBind</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SimpleSubViewBinder implements SubViewBinder {
    private JDDisplayImageOptions imageOptions;
    private SimpleImageProcessor imageProcessor;

    public SimpleSubViewBinder(SimpleImageProcessor simpleImageProcessor) {
        this.imageProcessor = simpleImageProcessor;
    }

    @Override // com.jingdong.common.utils.SubViewBinder
    public boolean bind(SimpleBeanAdapter.SubViewHolder subViewHolder) {
        if (OKLog.D) {
            OKLog.d(SimpleSubViewBinder.class.getName(), "bind() -->> ");
        }
        if (subBind(subViewHolder)) {
            return true;
        }
        KeyEvent.Callback subView = subViewHolder.getSubView();
        Object subData = subViewHolder.getSubData();
        if ((subView instanceof Checkable) && (subData instanceof Boolean)) {
            if (OKLog.D) {
                OKLog.d(SimpleSubViewBinder.class.getName(), "bind() checkable -->> ");
            }
            ((Checkable) subView).setChecked(((Boolean) subData).booleanValue());
            return true;
        }
        if ((subView instanceof TextView) && (subData instanceof CharSequence)) {
            if (OKLog.D) {
                OKLog.d(SimpleSubViewBinder.class.getName(), "bind() text -->> ");
            }
            ((TextView) subView).setText((CharSequence) subData);
            return true;
        }
        if (subView instanceof ImageView) {
            if (subData instanceof Integer) {
                if (OKLog.D) {
                    OKLog.d(SimpleSubViewBinder.class.getName(), "bind() image id 1 -->> ");
                }
                ((ImageView) subView).setImageResource(((Integer) subData).intValue());
                return true;
            }
            if (subData instanceof String) {
                try {
                    if (OKLog.D) {
                        OKLog.d(SimpleSubViewBinder.class.getName(), "bind() image id 2 -->> ");
                    }
                    ((ImageView) subView).setImageResource(Integer.parseInt((String) subData));
                    return true;
                } catch (NumberFormatException unused) {
                    String text = (String) subData;
                    if (!text.startsWith("http")) {
                        if (OKLog.D) {
                            OKLog.d(SimpleSubViewBinder.class.getName(), "bind() image uri -->> ");
                        }
                        ((ImageView) subView).setImageURI(Uri.parse(text));
                        return true;
                    }
                    if (OKLog.D) {
                        OKLog.d(SimpleSubViewBinder.class.getName(), "bind() image url -->> ");
                    }
                    JDDisplayImageOptions jDDisplayImageOptions = this.imageOptions;
                    ImageView imageView = (ImageView) subView;
                    if (jDDisplayImageOptions == null) {
                        JDImageUtils.displayImage(text, imageView);
                    } else {
                        JDImageUtils.displayImage(text, imageView, jDDisplayImageOptions);
                    }
                    return true;
                }
            }
        }
        if (!OKLog.D) {
            return false;
        }
        OKLog.d(SimpleSubViewBinder.class.getName(), "bind() return false -->> ");
        return false;
    }

    public SimpleImageProcessor getSimpleImageProcessor() {
        return this.imageProcessor;
    }

    protected boolean subBind(SimpleBeanAdapter.SubViewHolder subViewHolder) {
        return false;
    }

    public SimpleSubViewBinder(SimpleImageProcessor simpleImageProcessor, JDDisplayImageOptions jDDisplayImageOptions) {
        this.imageProcessor = simpleImageProcessor;
        this.imageOptions = jDDisplayImageOptions;
    }
}
