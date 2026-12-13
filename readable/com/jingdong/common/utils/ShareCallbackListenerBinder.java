package com.jingdong.common.utils;

import android.os.Binder;

/**
 * 逆向注释：`com/jingdong/common/utils/ShareCallbackListenerBinder.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`callbackListener`、`clickCallbackListener`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>clear</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCallbackListener</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getClickCallbackListener</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ShareCallbackListenerBinder extends Binder {
    public ShareUtil.CallbackListener callbackListener;
    public ShareUtil.ClickCallbackListener clickCallbackListener;

    public ShareCallbackListenerBinder(ShareUtil.CallbackListener callbackListener, ShareUtil.ClickCallbackListener clickCallbackListener) {
        this.callbackListener = callbackListener;
        this.clickCallbackListener = clickCallbackListener;
    }

    public void clear() {
        this.callbackListener = null;
        this.clickCallbackListener = null;
    }

    public ShareUtil.CallbackListener getCallbackListener() {
        return this.callbackListener;
    }

    public ShareUtil.ClickCallbackListener getClickCallbackListener() {
        return this.clickCallbackListener;
    }
}
