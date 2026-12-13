package com.jingdong.common.deeplinkhelper;

import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkSwitch.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`mInstance`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isSwitchOpen</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setSwitchListener</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isSwitchOpen</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkSwitch {
    private static final String MAIN_APP = "main";
    public static DeepLinkSwitch mInstance;
    private SwitchListener mSwitchListener;

    public interface SwitchListener {
        boolean isSwitchOpen(long value);
    }

    public static DeepLinkSwitch getInstance() {
        if (mInstance == null) {
            mInstance = new DeepLinkSwitch();
        }
        return mInstance;
    }

    public boolean isSwitchOpen(long value) {
        SwitchListener switchListener = this.mSwitchListener;
        if (switchListener == null) {
            return false;
        }
        return switchListener.isSwitchOpen(value);
    }

    public void setSwitchListener(SwitchListener switchListener) {
        this.mSwitchListener = switchListener;
        DeepLinkDispatch.registSwitch(new DeepLinkDispatch.c() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkSwitch.1
            @Override // com.jingdong.sdk.deeplink.DeepLinkDispatch.c
            public boolean isSwitchOpen(String text) {
                if ("main".equals(text)) {
                    return true;
                }
                return DeepLinkSwitch.getInstance().isSwitchOpen(text);
            }
        });
    }

    public boolean isSwitchOpen(String text) {
        return isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleName(text));
    }
}
