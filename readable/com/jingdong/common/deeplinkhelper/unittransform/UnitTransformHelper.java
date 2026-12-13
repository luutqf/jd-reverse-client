package com.jingdong.common.deeplinkhelper.unittransform;



/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/unittransform/UnitTransformHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getPhoneOrFlowCharge</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setPhoneOrFlowCharge</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UnitTransformHelper {
    private static UnitTransformHelper unitTransformHelper;
    private IPhoneOrFlowCharge phoneOrFlowCharge;

    private UnitTransformHelper() {
    }

    public static synchronized UnitTransformHelper getInstance() {
        try {
            if (unitTransformHelper == null) {
                unitTransformHelper = new UnitTransformHelper();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return unitTransformHelper;
    }

    public IPhoneOrFlowCharge getPhoneOrFlowCharge() {
        return this.phoneOrFlowCharge;
    }

    public void setPhoneOrFlowCharge(IPhoneOrFlowCharge iPhoneOrFlowCharge) {
        this.phoneOrFlowCharge = iPhoneOrFlowCharge;
    }
}
