package com.jingdong.common.utils;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import com.jd.cashier.app.jdlibcutter.protocol.pair.PairKey;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.lib.un.utils.UnSharedPreferencesUtils;
import com.jingdong.app.mall.bundle.jdattract.utils.MobileConfigUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.search.exceptionreport.ExceptionBuryPointFunctionCode;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/PageRecoverController.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（19 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>buildOpenApp</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getTimer</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onFinish</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onTick</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>isContain</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>pages</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getDispearTime</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getLiveTime</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getPageInfo</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getTouchstone</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>isOpen</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>pageCreate</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>savePageInfo</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setParams</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>startTimer</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>stopTimer</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>toBackground</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>toForeground</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PageRecoverController {
    private static final String[] PAGES = {"com.jd.lib.productdetail.ProductDetailActivity", "com.jd.lib.settlement.fillorder.activity.NewFillOrderActivity"};
    private static final String PAGE_FLAG = "PageRecoverController";
    private static final String SPACE = "mPaaSABTest";
    private static final String SUB_SPACE = "tabbarRecoverConfig";
    private static final int TIME_UNIT = 60000;
    private static volatile PageRecoverController sInstance = null;
    private static final String sourcetype = "NavigationModule_BottomHomepage";
    private String mPageName;
    private String skuId;
    private String storeId;
    private CountDownTimer timer;

    /* JADX INFO: Access modifiers changed from: private */
    public String buildOpenApp() {
        StringBuilder sb2;
        String text2;
        if (!TextUtils.isEmpty(this.skuId) && !TextUtils.isEmpty(this.storeId)) {
            sb2 = new StringBuilder();
            sb2.append("openapp.jdmobile://virtual?params={\"category\":\"jump\",\"des\":\"productDetail\",\"sourceType\":\"NavigationModule_BottomHomepage\",\"skuId\":\"");
            sb2.append(this.skuId);
            sb2.append("\",\"storeId\":\"");
            text2 = this.storeId;
        } else {
            if (TextUtils.isEmpty(this.skuId)) {
                return "";
            }
            sb2 = new StringBuilder();
            sb2.append("openapp.jdmobile://virtual?params={\"category\":\"jump\",\"des\":\"productDetail\",\"sourceType\":\"NavigationModule_BottomHomepage\",\"skuId\":\"");
            text2 = this.skuId;
        }
        sb2.append(text2);
        sb2.append("\"}");
        return sb2.toString();
    }

    public static PageRecoverController getInstance() {
        if (sInstance == null) {
            synchronized (PageRecoverController.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new PageRecoverController();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return sInstance;
    }

    private CountDownTimer getTimer() {
        int index;
        try {
            String liveTime = getLiveTime();
            if (TextUtils.isEmpty(liveTime)) {
                index = 600000;
            } else {
                try {
                    index = Integer.parseInt(liveTime);
                } catch (NumberFormatException unused) {
                    index = 600000;
                }
            }
            CountDownTimer countDownTimer = new CountDownTimer(index, 1000L) { // from class: com.jingdong.common.utils.PageRecoverController.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    OKLog.d(PageRecoverController.class.getSimpleName(), "---------CountDownTimer--------onFinish-");
                    PageRecoverController pageRecoverController = PageRecoverController.this;
                    pageRecoverController.savePageInfo(pageRecoverController.buildOpenApp());
                }

                @Override // android.os.CountDownTimer
                public void onTick(long value) {
                    OKLog.d(PageRecoverController.class.getSimpleName(), "---------CountDownTimer---------" + (value / 1000));
                }
            };
            this.timer = countDownTimer;
            return countDownTimer;
        } catch (Exception unused2) {
            return null;
        }
    }

    private boolean isContain(String text2) {
        OKLog.d(PageRecoverController.class.getSimpleName(), "---------toBackground---------" + text2);
        String[] strArrPages = pages();
        if (strArrPages == null) {
            return false;
        }
        for (String text22 : strArrPages) {
            if (!TextUtils.isEmpty(text22) && !TextUtils.isEmpty(text2) && TextUtils.equals(text22, text2)) {
                return true;
            }
        }
        return false;
    }

    private String[] pages() {
        String config = JDMobileConfig.getInstance().getConfig(SPACE, SUB_SPACE, "pages");
        OKLog.d(PageRecoverController.class.getSimpleName(), "---------toBackground----pages-----" + config);
        if (TextUtils.isEmpty(config)) {
            return null;
        }
        return (String[]) ((JDJSONArray) JDJSON.parse(config)).toArray(new String[0]);
    }

    public long getDispearTime() {
        int index;
        String config = JDMobileConfig.getInstance().getConfig(SPACE, SUB_SPACE, "dispearTime", ExceptionBuryPointFunctionCode.BUSINESS_EXCEPTION_CODE_3000);
        if (TextUtils.isEmpty(config)) {
            index = 3000;
        } else {
            try {
                index = Integer.parseInt(config);
            } catch (NumberFormatException unused) {
                index = 3000;
            }
        }
        return index;
    }

    public String getLiveTime() {
        return JDMobileConfig.getInstance().getConfig(SPACE, SUB_SPACE, "time", MobileConfigUtils.MINUTE_10);
    }

    public String getPageInfo() {
        String string = UnSharedPreferencesUtils.getString(JdSdk.getInstance().getApplicationContext(), PAGE_FLAG, "-100");
        return TextUtils.equals(string, "-100") ? "" : string;
    }

    public String getTouchstone() {
        return JDMobileConfig.getInstance().getConfig(SPACE, SUB_SPACE, PairKey.TOUCHSTONE_EXPIDS, "");
    }

    public boolean isOpen() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig(SPACE, SUB_SPACE, "isOpen", "0"), "1");
    }

    public void pageCreate(String text2) {
    }

    public void savePageInfo(String text2) {
        Context applicationContext = JdSdk.getInstance().getApplicationContext();
        if (TextUtils.isEmpty(text2)) {
            text2 = "-100";
        }
        UnSharedPreferencesUtils.putString(applicationContext, PAGE_FLAG, text2);
    }

    public void setParams(String text2, String text22) {
        if (isOpen()) {
            this.skuId = text2;
            this.storeId = text22;
        }
    }

    public void startTimer() {
        CountDownTimer timer = this.timer;
        if (timer == null) {
            timer = getTimer();
        }
        timer.start();
    }

    public void stopTimer() {
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.timer = null;
        }
    }

    public void toBackground(String text2) {
        if (!isOpen() || !LoginUserBase.hasLogin()) {
            savePageInfo("");
        } else {
            if (!isContain(text2) || TextUtils.isEmpty(text2)) {
                return;
            }
            this.mPageName = text2;
            startTimer();
        }
    }

    public void toForeground(String text2) {
        if (!isOpen() || !LoginUserBase.hasLogin()) {
            savePageInfo("");
            return;
        }
        OKLog.d(PageRecoverController.class.getSimpleName(), "---------toForeground---------" + text2 + "---mPageName--" + this.mPageName);
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(this.mPageName) || !TextUtils.equals(this.mPageName, text2)) {
            return;
        }
        savePageInfo("");
        stopTimer();
    }
}
