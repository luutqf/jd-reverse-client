package com.jingdong.jdsdk.auraSetting;

import com.jingdong.common.deeplinkhelper.DeepLinkBrowserHistoryHelper;
import com.jingdong.common.jump.JumpUtil;
import java.util.List;
import java.util.Set;
import kotlin.time.DurationKt;
import t4.e;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/**
 * 逆向注释：`com/jingdong/jdsdk/auraSetting/a.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>j</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>k</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>dWrapper</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>dWrapper2</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>d</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>e</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>f</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>g</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getBundleDownloadOrder</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getBundleNameFromBundleId</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getBundleNameFromUpdateID</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getUpdateIdFromBundleName</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>h</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>i</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
class dWrapper3 implements d {

    /* JADX INFO: renamed from: dWrapper, reason: collision with root package name */
    private static a aField;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private dWrapper dWrapperField;

    private dWrapper3() {
    }

    public static synchronized a getJ() {
        try {
            if (aField == null) {
                a aVar = new dWrapper3();
                aField = aVar;
                aVar.k();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return aField;
    }

    private void getK() {
        dWrapper bVar = new dWrapper();
        this.dWrapperField = bVar;
        bVar.l(dWrapper.field40314, DurationKt.MAX_MILLIS);
        this.dWrapperField.l(dWrapper.field40317, DurationKt.MAX_MILLIS);
        this.dWrapperField.l(dWrapper.field40318, 0L);
        this.dWrapperField.k(0, "BUNDLENAME_TOTAL", 1L, "BUNDLE_UPDATE_ID_TOTAL");
        this.dWrapperField.k(41, "com.jingdong.global.bundles.login", 8796093022208L, "login");
        this.dWrapperField.k(16, "com.jingdong.global.bundles.jshop", IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT, "jshop");
        this.dWrapperField.k(21, "com.jingdong.global.bundles.evaluatecenter", 524288L, "evaluatecenter");
        this.dWrapperField.k(12, "com.jingdong.global.bundles.search", 1024L, "search");
        this.dWrapperField.k(26, "com.jingdong.global.bundles.category", 33554432L, "category");
        this.dWrapperField.k(9, "com.jingdong.global.bundles.productdetail", 128L, "productdetail");
        this.dWrapperField.k(45, "com.jingdong.global.bundles.cart", 140737488355328L, "cart");
        this.dWrapperField.k(24, "com.jingdong.global.bundles.browserhistory", 8388608L, DeepLinkBrowserHistoryHelper.HOST_BROWSERHISTORY);
        this.dWrapperField.k(34, "com.jingdong.global.bundles.usermanager", IjkMediaMeta.AV_CH_SURROUND_DIRECT_RIGHT, "usermanager");
        this.dWrapperField.k(39, "com.jingdong.global.bundles.setting", 2199023255552L, "setting");
        this.dWrapperField.k(55, "com.jingdong.global.bundles.settlement", 144115188075855872L, "settlement");
        this.dWrapperField.k(58, "com.jingdong.global.bundles.personal", 1152921504606846976L, "personal");
        this.dWrapperField.k(13, "com.jingdong.global.bundles.scan", 2048L, "scan");
        this.dWrapperField.k(29, "com.jingdong.global.bundles.address", error.MAX_TOTAL_EXTRACTED_BYTES, "address");
        this.dWrapperField.k(18, "com.jingdong.global.bundles.ordercenter", IjkMediaMeta.AV_CH_TOP_BACK_CENTER, "ordercenter");
        this.dWrapperField.k(17, "com.jingdong.global.bundles.mycoupon", IjkMediaMeta.AV_CH_TOP_BACK_LEFT, JumpUtil.VALUE_DES_COUPON);
        this.dWrapperField.k(54, "com.jingdong.global.bundles.push", 72057594037927936L, "push");
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String[] getA() {
        return this.dWrapperField.a();
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long dWrapper(long value) {
        return this.dWrapperField.b(value);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String dWrapper2(long value) {
        return this.dWrapperField.c(value);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getDByLong(long value) {
        return this.dWrapperField.d(value);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public Set<String> getE() {
        return this.dWrapperField.e();
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getF() {
        return this.dWrapperField.f();
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getGByInt(int index) {
        return this.dWrapperField.g(index);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public List<String> getBundleDownloadOrder() {
        return this.dWrapperField.getBundleDownloadOrder();
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String getBundleNameFromBundleId(int index) {
        return this.dWrapperField.getBundleNameFromBundleId(index);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String getBundleNameFromUpdateID(String text) {
        return this.dWrapperField.getBundleNameFromUpdateID(text);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String getUpdateIdFromBundleName(String text) {
        return this.dWrapperField.getUpdateIdFromBundleName(text);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getHByString(String text) {
        return this.dWrapperField.h(text);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getI() {
        return this.dWrapperField.i();
    }
}
