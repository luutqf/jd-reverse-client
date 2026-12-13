package com.jingdong.common.network;

import com.jd.framework.json.anotation.JSONField;
import com.jingdong.common.BaseActivity;
import com.jingdong.jdsdk.auraSetting.AuraBundleConfig;
import java.lang.ref.WeakReference;

/**
 * 逆向注释：`com/jingdong/common/network/BaseParam.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`plugin_version`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>setUpInternalParam</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getActivity</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getIdentifier</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>hasBaseActivity</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setActivity</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setIdentifier</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setUpEncFiled</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class BaseParam {
    private static final String ENCRYPT_FILED = "jdenc_";
    private int identifier;
    private WeakReference<BaseActivity> mActivity;
    public String plugin_version;

    public BaseParam() {
        setUpInternalParam();
    }

    private void setUpInternalParam() {
        this.plugin_version = String.valueOf(AuraBundleConfig.getInstance().getBundleVersionCode("com.jd.lib.setting"));
    }

    @JSONField(serialize = false)
    public BaseActivity getActivity() {
        if (hasBaseActivity()) {
            return this.mActivity.get();
        }
        return null;
    }

    public int getIdentifier() {
        return this.identifier;
    }

    public boolean hasBaseActivity() {
        WeakReference<BaseActivity> weakReference = this.mActivity;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    @JSONField(serialize = false)
    public void setActivity(BaseActivity baseActivity) {
        WeakReference<BaseActivity> weakReference = this.mActivity;
        if (weakReference == null || weakReference.get() == null) {
            this.mActivity = new WeakReference<>(baseActivity);
        }
    }

    public void setIdentifier(int index) {
        this.identifier = index;
    }

    public String setUpEncFiled(String text) {
        return "jdenc_" + text;
    }
}
