package com.jingdong.jdsdk.mta;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.viewpager2.widget.ViewPager2;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/ExposureVp2Utils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isHalfPercentVisible</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>listen</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ExposureVp2Utils {

    @Keep
    @Deprecated
    public interface VpListener {
        void onFinish(int index, int index12, boolean flag, long value, long value12, float floatValue11, float floatValue12, float floatValue13, float floatValue14, float floatValue15);
    }

    @Deprecated
    public ExposureVp2Utils(ViewPager2 viewPager2, VpListener vpListener) {
    }

    @Deprecated
    public boolean isHalfPercentVisible(int index) {
        return false;
    }

    @Deprecated
    public void listen(Context context, int index, int index12) {
    }
}
