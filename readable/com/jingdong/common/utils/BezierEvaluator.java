package com.jingdong.common.utils;

import android.animation.TypeEvaluator;
import android.graphics.PointF;

/**
 * 逆向注释：`com/jingdong/common/utils/BezierEvaluator.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>evaluate</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class BezierEvaluator implements TypeEvaluator<PointF> {
    private PointF point1;

    public BezierEvaluator(PointF pointF) {
        this.point1 = pointF;
    }

    @Override // android.animation.TypeEvaluator
    public PointF evaluate(float floatValue11, PointF pointF, PointF pointF2) {
        PointF pointF3 = new PointF();
        float floatValue12 = 1.0f - floatValue11;
        float floatValue13 = pointF.x * floatValue12 * floatValue12;
        PointF pointF4 = this.point1;
        float floatValue14 = (pointF4.x * 2.0f * floatValue11 * floatValue12) + floatValue13;
        float floatValue15 = floatValue11 * floatValue11;
        pointF3.x = (pointF2.x * floatValue15) + floatValue14;
        pointF3.y = (floatValue15 * pointF2.y) + (pointF4.y * 2.0f * floatValue11 * floatValue12) + (pointF.y * floatValue12 * floatValue12);
        return pointF3;
    }
}
